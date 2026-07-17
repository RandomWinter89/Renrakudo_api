package com.example.renrakudo.dto.request

import org.springframework.web.multipart.MultipartFile
import java.util.UUID

data class UploadAvatarRequest(
    var user_id : UUID,
    var fileName: String = "",
    var fileContent: MultipartFile,
    var fileSize: Int = 0,
    var fileType: String = "",
)
