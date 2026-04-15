package com.ownsphere.server.service

import com.ownsphere.server.entity.FileEntity
import com.ownsphere.server.repository.FileRepository
import io.minio.GetPresignedObjectUrlArgs
import io.minio.MinioClient
import io.minio.http.Method
import org.springframework.stereotype.Service
import java.util.*
import java.util.concurrent.TimeUnit

@Service
class FileService(
    private val minioClient: MinioClient,
    private val fileRepository: FileRepository
) {
    fun getAllFiles(): List<FileEntity> {
        return fileRepository.findAll()
    }
    fun generateUploadUrl(fileName: String, userId: String): Map<String, String> {

        val fileId = UUID.randomUUID().toString()
        val objectKey = "uploads/$userId/$fileId-$fileName"

        val uploadUrl = minioClient.getPresignedObjectUrl(
            GetPresignedObjectUrlArgs.builder()
                .method(Method.PUT)
                .bucket("files")
                .`object`(objectKey)
                .expiry(10, TimeUnit.MINUTES)
                .build()
        )

        return mapOf(
            "fileId" to fileId,
            "uploadUrl" to uploadUrl,
            "objectKey" to objectKey
        )
    }

    fun saveFileMetadata(
        fileId: String,
        fileName: String,
        fileType: String,
        fileSize: Long,
        objectKey: String,
        userId: String
    ) {
        val file = FileEntity(
            id = fileId,
            fileName = fileName,
            fileType = fileType,
            fileSize = fileSize,
            objectKey = objectKey,
            userId = userId
        )

        fileRepository.save(file)
    }
}