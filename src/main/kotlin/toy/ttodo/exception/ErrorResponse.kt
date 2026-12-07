package toy.ttodo.exception

import com.fasterxml.jackson.annotation.JsonProperty
import org.springframework.http.HttpStatus

data class ErrorResponse(

    @field:JsonProperty("status")
    private var status: HttpStatus,

    @field:JsonProperty("message")
    private var message: String,

    @field:JsonProperty("code")
    private var code: String
) {
    constructor(exceptionEnum: ExceptionEnum)
            : this(exceptionEnum.status
                , exceptionEnum.message
                , exceptionEnum.code) {

    }
}