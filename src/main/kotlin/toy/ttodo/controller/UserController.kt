package toy.ttodo.controller

import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.PatchMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import toy.ttodo.common.ResponseFactory
import toy.ttodo.dto.ApiRequest
import toy.ttodo.dto.ApiResponse
import toy.ttodo.dto.retCode
import toy.ttodo.dto.user.CreateRequest
import toy.ttodo.dto.user.UpdateRequest
import toy.ttodo.service.UserService

@RestController
@RequestMapping(value = ["/members"])
class UserController(private val userService: UserService) {

    @PostMapping
    fun create(@RequestBody apiRequest: ApiRequest<CreateRequest>):ResponseEntity<ApiResponse<Long>> {
        val createdUser = userService.create(apiRequest)
        return ResponseFactory.created(createdUser.id!!)
    }

    /**
     *
     */
    @PatchMapping
    fun patch(@RequestBody apiRequest: ApiRequest<UpdateRequest>): ResponseEntity<ApiResponse<Long>> {
        // user session에서 id 값 가져와서 넣어줘야함
        // val user = userService.read()
        TODO("not completed")
        // return ResponseFactory.updated(null);
    }
}