package com.ownsphere.server.repository

import com.ownsphere.server.entity.FileEntity
import org.springframework.data.jpa.repository.JpaRepository

interface FileRepository : JpaRepository<FileEntity, String>