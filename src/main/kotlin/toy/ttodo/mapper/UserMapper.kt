package toy.ttodo.mapper

import org.mapstruct.Mapper
import org.mapstruct.Mapping
import toy.ttodo.dto.user.CreateRequest
import toy.ttodo.entity.UserEntity

@Mapper(
    componentModel = "spring",
    uses = [PasswordMapper::class]
)
interface UserMapper {
    @Mapping(
        target = "passwordHash",
        source = "password",
        qualifiedByName = ["encodePassword"]
    )
    fun createMapper(createRequest: CreateRequest): UserEntity;

    fun createMapper(
        request: CreateRequest,
        passwordHash: String
    ): UserEntity
}