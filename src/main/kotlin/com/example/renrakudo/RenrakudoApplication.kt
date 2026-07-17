package com.example.renrakudo

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class RenrakudoApplication

fun main(args: Array<String>) {
    runApplication<RenrakudoApplication>(*args)
	println("🚀 Application started at http://localhost:8080")
}