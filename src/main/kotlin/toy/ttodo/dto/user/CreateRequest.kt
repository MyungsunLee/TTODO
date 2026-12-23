package toy.ttodo.dto.user

data class CreateRequest (
    val loginId: String,
    val nickname: String,
    val password: String
)