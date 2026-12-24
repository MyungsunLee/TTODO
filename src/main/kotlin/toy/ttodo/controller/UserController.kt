package toy.ttodo.controller

import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import toy.ttodo.common.ResponseFactory
import toy.ttodo.dto.ApiRequest
import toy.ttodo.dto.ApiResponse
import toy.ttodo.dto.retCode
import toy.ttodo.dto.user.CreateRequest
import toy.ttodo.service.UserService

@RestController
@RequestMapping(value = ["/member"])
class UserController(private val userService: UserService) {

    @PostMapping(value = ["/create"])
    fun create(@RequestBody apiRequest: ApiRequest<CreateRequest>):ResponseEntity<ApiResponse<Long>> {
        val createdUser = userService.create(apiRequest)
        return ResponseFactory.created(createdUser.id!!)
    }
}