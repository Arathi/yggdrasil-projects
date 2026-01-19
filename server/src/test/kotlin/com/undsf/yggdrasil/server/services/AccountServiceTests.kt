package com.undsf.yggdrasil.server.services

import com.undsf.yggdrasil.server.Launcher
import com.undsf.yggdrasil.server.domains.Account
import io.github.serpro69.kfaker.Faker
import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.MethodOrderer
import org.junit.jupiter.api.Order
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.TestInstance
import org.junit.jupiter.api.TestMethodOrder
import org.slf4j.LoggerFactory
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import java.util.UUID
import kotlin.random.Random

@SpringBootTest(classes = [Launcher::class])
@TestMethodOrder(MethodOrderer.OrderAnnotation::class)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class AccountServiceTests(
    @Autowired
    val accountSvc: AccountService
) {
    companion object {
        private val logger = LoggerFactory.getLogger(this::class.java)
    }

    private val faker = Faker()
    private val accounts = mutableMapOf<UUID, Account>()

    @Test
    @Order(1)
    fun testCreate() {
        val emailDomains = setOf(
            "gmail.com",
            "outlook.com",
            "hotmail.com",
            "yahoo.com",
            "icloud.com",
            "zoho.com",
            "qq.com",
            "163.com",
            "126.com",
            "sina.com",
            "sohu.com",
            "aliyun.com"
        )
        for (i in 0 until 10) {
            val name = faker.name.name()
                .replace(" ", "")
                .replace("'", "")
                .replace(".", "")
                .lowercase()
            val domain = emailDomains.random()
            val email = "${name}@${domain}"
            val length = Random.nextInt(8, 16)
            val password = faker.random.randomString(
                length = length,
                numericalChars = true,
            )
            val created = accountSvc.create(email, password)
            logger.info("创建账户 {}", created)
            accounts[created.id] = created
        }
    }

    @Test
    @Order(2)
    fun testGetById() {
        val id = accounts.keys.random()
        val account = accountSvc.getById(id)
        Assertions.assertNotNull(account)
        account!!
        logger.info("通过ID获取用户：{}", account)
    }

    @Test
    @Order(3)
    fun testGetByEmail() {
        val exists = accounts.values.random()
        val account = accountSvc.getByEmail(exists.email)
        Assertions.assertNotNull(account)
        account!!
        logger.info("通过邮箱获取用户：{}", account)
    }

    @Test
    @Order(4)
    fun testGetByUsername() {
        val exists = accounts.values.random()
        val account = accountSvc.getByUsername(exists.username)
        Assertions.assertNotNull(account)
        account!!
        logger.info("通过用户名获取用户：{}", account)
    }

    @Test
    @Order(5)
    fun authenticate() {
        //
    }

    @Test
    @Order(6)
    fun convertToUser() {

    }
}