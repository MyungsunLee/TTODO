package toy.ttodo.service

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import toy.ttodo.dto.ApiRequest
import toy.ttodo.dto.ApiResponse
import toy.ttodo.dto.user.CreateRequest
import toy.ttodo.entity.UserEntity
import toy.ttodo.exception.ApiException
import toy.ttodo.exception.ExceptionEnum
import toy.ttodo.mapper.UserMapper
import toy.ttodo.repository.UserRepository

@Service
@Transactional(readOnly = true)
class UserService(val userRepository: UserRepository, val userMapper: UserMapper) {
    // memberEntity
    // signup, idCheck, nicknameCheck, changePassword

    @Transactional
    fun create(apiRequest: ApiRequest<CreateRequest>): UserEntity {

        var duplication = userRepository.findByLoginId(apiRequest.data.loginId)
        if(duplication != null) {
            throw ApiException(ExceptionEnum.DUPLICATED_EXCEPTION);
        }
        // 비밀번호 hashing process
        // var hashedPassword = BCryptPasswordEncoder().encode(apiRequest.data.password);
        // val hashedPassword = passwordEncoder.encode(request.password)
        // val user = userMapper.createMapper(apiRequest.data);

        // return userRepository.save(userMapper.createMapper(apiRequest.data));
        return userRepository.save(userMapper.createMapper(apiRequest.data));
    }
}