import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.shouldBe
import io.mockk.clearMocks
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify

class UserServiceTest : FunSpec({
    val userRepository: UserRepository = mockk()
    val target = UserService(userRepository)

    test("createMessage:: when user name is exist then return message"){
        every { userRepository.findName(any())} returns "Kotest"
        val id = 100

        val result = target.createMessage(id)
        result shouldBe "Hello Kotest"

        verify{ userRepository.findName(id) }
    }

    test("createMessage:: when user name is exist then return null"){
        every { userRepository.findName(any())} returns null
        val id = 100

        val result = target.createMessage(id)
        result shouldBe null

        verify{ userRepository.findName(id) }
    }

    test("createMessage:: when id less than 0 then return null"){
        every { userRepository.findName(any())} returns null
        val id = -1
        val result = target.createMessage(id)
        result shouldBe null

        verify(exactly = 0) { userRepository.findName(any()) }
    }

    afterSpec {
        clearMocks(userRepository)
    }

})