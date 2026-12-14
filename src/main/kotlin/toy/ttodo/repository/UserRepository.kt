package toy.ttodo.repository

import org.springframework.data.jpa.repository.JpaRepository
import toy.ttodo.entity.UserEntity

interface UserRepository : JpaRepository<UserEntity, Long> {
    fun findByLoginId(loginId: String): UserEntity?
    fun findByNickname(nickname: String): MutableList<UserEntity>
}