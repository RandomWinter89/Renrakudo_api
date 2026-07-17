package com.example.renrakudo.exception

import com.example.renrakudo.model.enumerator.ErrorType

class AppException(val errorType: ErrorType, val detail: String) : RuntimeException(detail)