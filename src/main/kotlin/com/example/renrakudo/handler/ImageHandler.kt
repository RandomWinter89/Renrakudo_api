package com.example.renrakudo.handler

import com.cloudinary.Cloudinary
import com.cloudinary.utils.ObjectUtils
import org.springframework.stereotype.Service
import org.springframework.web.multipart.MultipartFile
import java.io.OutputStream

@Service
class ImageHandler(
    private val cloudinary: Cloudinary
) {
    fun uploadImage(file: MultipartFile): String {
        val result = cloudinary
            .uploader()
            .upload(file.bytes, ObjectUtils.emptyMap())
        return result["secure_url"] as String
    }

    fun removeImage(publicId: String): String {
        val result = cloudinary
            .uploader()
            .destroy(publicId, ObjectUtils.emptyMap());

        return result["secure_url"] as String
    }

}