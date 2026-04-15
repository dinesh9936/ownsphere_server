package com.ownsphere.server.controller

import com.ownsphere.server.entity.FileEntity
import com.ownsphere.server.service.FileService
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/files")
class FileController(
    private val fileService: FileService
) {
    @GetMapping
    fun getAllFiles(): List<FileEntity> {
        return fileService.getAllFiles()
    }
    @PostMapping("/upload-url")
    fun getUploadUrl(@RequestBody request: UploadRequest): Map<String, String> {
        return fileService.generateUploadUrl(request.fileName, request.userId)
    }

    @PostMapping("/save")
    fun saveFile(@RequestBody request: SaveFileRequest) {
        fileService.saveFileMetadata(
            request.fileId,
            request.fileName,
            request.fileType,
            request.fileSize,
            request.objectKey,
            request.userId
        )
    }


}

data class UploadRequest(
    val fileName: String,
    val userId: String
)

data class SaveFileRequest(
    val fileId: String,
    val fileName: String,
    val fileType: String,
    val fileSize: Long,
    val objectKey: String,
    val userId: String
)