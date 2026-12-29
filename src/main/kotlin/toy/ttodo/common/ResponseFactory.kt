package toy.ttodo.common

import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import toy.ttodo.dto.ApiResponse
import toy.ttodo.exception.ErrorResponse

object ResponseFactory {
    /*fun <T> created(response: T) {
    }*/
    // 200 OK with data
    fun <T> ok(data: T, message: String = "Success"): ResponseEntity<ApiResponse<T>> {
        return ResponseEntity.ok(
            ApiResponse(data)
        )
    }

    // 201 Created
    fun <T> created(data: T, message: String = "Created"): ResponseEntity<ApiResponse<T>> {
        return ResponseEntity.status(HttpStatus.CREATED).body(
            ApiResponse(data)
        )
    }

    // TODO
    fun <T> updated(data: T, message: String = "Updated"): ResponseEntity<ApiResponse<T>> {
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(
            ApiResponse(data)
        )
    }

    // 204 No Content (for deletions/updates with no return body)
    fun noContent(): ResponseEntity<Void> {
        return ResponseEntity.noContent().build()
    }

    // Error responses (4xx, 5xx)
    fun error(
        status: HttpStatus,
        data: ErrorResponse
    ): ResponseEntity<ApiResponse<ErrorResponse>> {
        return ResponseEntity.status(status).body(
            ApiResponse( data)
        )
    }
}