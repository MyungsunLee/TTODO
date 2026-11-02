package toy.ttodo.controller

import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import toy.ttodo.dto.ApiResponse
import toy.ttodo.dto.retCode
import toy.ttodo.dto.member.CreateRequest


@RestController
@RequestMapping(value = ["/memer"])
class MemerController {


    @PostMapping(value = ["/create"])
    fun create(signupRequest: CreateRequest): ApiResponse<retCode> {
        // 성공 실패 여부를 response 타입으로 만들어야 하나?

        // return ApiResponse<retCode>(code = "", message = "", data = null);
        return ApiResponse<retCode>("", "",null);
    }


}