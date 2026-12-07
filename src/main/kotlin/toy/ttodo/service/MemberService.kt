package toy.ttodo.service

import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import toy.ttodo.dto.ApiRequest
import toy.ttodo.dto.ApiResponse
import toy.ttodo.entity.MemberEntity
import toy.ttodo.exception.ApiException
import toy.ttodo.exception.ExceptionEnum
import toy.ttodo.exception.ExceptionHandler
import toy.ttodo.repository.MemberRepository

@Service
@Transactional(readOnly = true)
class MemberService(val memberRepository: MemberRepository) {
    // memberEntity
    // signup, idCheck, nicknameCheck, changePassword
    //

    @Transactional
    fun create(apiRequest: ApiRequest<MemberEntity>): ApiResponse<MemberEntity> {


        var duplication = memberRepository.findById(apiRequest.data.id);
        if(duplication != null) {
            throw ApiException(ExceptionEnum.DUPLICATED_EXCEPTION);
        }
        // apiRequest
        val result = memberRepository.save(apiRequest.data);

        // return ApiResponse(data = apiRequest.data);
        return ApiResponse("", result)
    }
}