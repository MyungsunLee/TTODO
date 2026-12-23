package toy.ttodo.entity

import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import toy.ttodo.common.BaseTimeEntity

@Entity
// @EntityListeners(AuditingEntityListener::class)
@Table(name = "users")
class UserEntity (
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,
    var loginId: String?,
    var nickname: String,
    var passwordHash: String
) : BaseTimeEntity()