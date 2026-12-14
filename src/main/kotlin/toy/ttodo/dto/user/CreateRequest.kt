package toy.ttodo.dto.user

data class CreateRequest (
    val loginId: String,
    val nickName: String,
    val password: String
)