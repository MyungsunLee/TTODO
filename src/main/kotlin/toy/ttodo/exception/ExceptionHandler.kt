package toy.ttodo.exception

import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ExceptionHandler
import toy.ttodo.common.ResponseFactory
import toy.ttodo.dto.ApiResponse

@ExceptionHandler(ApiException::class)
    fun handleException(e: ApiException): ResponseEntity<ApiResponse<ErrorResponse>> {
        val response = ErrorResponse(e.customEnum);
        return ResponseFactory.error(e.customEnum.status, response)

        /*return ResponseEntity
        .status(e.customEnum.status)
        .body(response)*/
    }