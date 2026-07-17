package com.example.renrakudo.handler

import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.security.crypto.password.PasswordEncoder
import kotlin.test.*

@SpringBootTest
class UserServiceTest {

    @Autowired
    lateinit var passwordEncoder: PasswordEncoder

    @Test
    fun `hashed password should not equal plaintext`() {
        val plain = "mySecret123"
        val hashed = passwordEncoder.encode(plain)
        assertNotEquals(plain, hashed)
    }

    @Test
    fun `correct password should match hash`() {
        val plain = "mySecret123"
        val hashed = passwordEncoder.encode(plain)
        assertTrue(passwordEncoder.matches(plain, hashed))
    }

    @Test
    fun `wrong password should not match`() {
        val hashed = passwordEncoder.encode("mySecret123")
        assertFalse(passwordEncoder.matches("yourSecret123", hashed))
    }
}