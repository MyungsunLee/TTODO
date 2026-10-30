package toy.ttodo.dto

data class ApiResponse <T>(
    var code : String? = null,
    var message: String? = null,
    var data : T?
)