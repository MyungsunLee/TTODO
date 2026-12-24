package toy.ttodo.exception

import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler
import toy.ttodo.common.ResponseFactory
import toy.ttodo.dto.ApiResponse


@RestControllerAdvice
class ApiExceptionHandler: ResponseEntityExceptionHandler() {

    @ExceptionHandler(ApiException::class)
    fun handleException(e: ApiException): ResponseEntity<ApiResponse<ErrorResponse>> {
        val response = ErrorResponse(e.customEnum);
        return ResponseFactory.error(e.customEnum.status, response)

        /*return ResponseEntity
        .status(e.customEnum.status)
        .body(response)*/
    }

}
