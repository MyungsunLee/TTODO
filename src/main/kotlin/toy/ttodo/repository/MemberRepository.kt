package toy.ttodo.repository

import org.springframework.data.jpa.repository.JpaRepository
import toy.ttodo.entity.MemberEntity
import java.util.*

interface MemberRepository : JpaRepository<MemberEntity, Long> {
    fun findByNicknameAndDeletedAtIsNotNull(nickname: String): MutableList<MemberEntity>
}