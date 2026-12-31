package toy.ttodo.config

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.FetchType
import jakarta.persistence.OneToOne
import org.springframework.data.jpa.repository.JpaRepository
import toy.ttodo.common.BaseTimeEntity
import java.time.LocalDateTime
import java.util.Optional

@Entity
class RefreshToken(
    // @Enumerated(EnumType.STRING)
    // val role: Role,
    @Column(nullable = false)
    val token: String,
    @Column(nullable = false)
    val expireAt: LocalDateTime,
    // @OneToOne(fetch = FetchType.LAZY)
    // val account: Account, // 추가 필요
    @Column(nullable = false)
    val accessToken: String,
    @Column(nullable = false)
    val accessTokenExpireAt: LocalDateTime
    ): BaseTimeEntity(){
}

interface RefreshTokenRepository: JpaRepository<RefreshToken, Long>{
    fun existsByAccountId(accountId: Long) : Boolean
    fun findByAccountId(accountId: Long): RefreshToken?
    fun deleteByAccountId(accountId: Long)
    fun findByAccessToken(accessToken: String): RefreshToken?
}