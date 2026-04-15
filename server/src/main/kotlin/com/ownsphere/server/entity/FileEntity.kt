package com.ownsphere.server.entity

import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.time.LocalDateTime

@Entity
@Table(name = "files")
data class FileEntity(

    @Id
    val id: String,

    val fileName: String,
    val fileType: String,
    val fileSize: Long,
    val objectKey: String,
    val userId: String,
    val isPublic: Boolean = false,

    val createdAt: LocalDateTime = LocalDateTime.now()
)