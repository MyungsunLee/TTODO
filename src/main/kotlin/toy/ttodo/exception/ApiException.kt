package toy.ttodo.exception

import org.springframework.http.HttpStatus

class ApiException (
    val customEnum: ExceptionEnum
) : RuntimeException(customEnum.message)
