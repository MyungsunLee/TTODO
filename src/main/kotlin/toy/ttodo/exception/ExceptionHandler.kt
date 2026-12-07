package toy.ttodo.exception

import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice
import toy.ttodo.dto.ApiResponse

@RestControllerAdvice
class ExceptionHandler {
    // TODO
    @ExceptionHandler(ApiException::class)
    fun handleException(e: ApiException): ResponseEntity<ErrorResponse> {
        val response = ErrorResponse(e.customEnum);
        return ResponseEntity
        .status(e.customEnum.status)
        .body(response)
    }
}