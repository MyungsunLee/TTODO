package toy.ttodo.mapper

import org.mapstruct.Named
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Component

@Component
class PasswordMapper(
    private val passwordEncoder: PasswordEncoder
) {
    @Named("encodePassword")
    fun encode(password: String): String? {
        return passwordEncoder.encode(password)
    }
}