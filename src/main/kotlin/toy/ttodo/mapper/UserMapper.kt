package toy.ttodo.mapper

import org.mapstruct.Mapper
import org.mapstruct.Mapping
import toy.ttodo.dto.user.CreateRequest
import toy.ttodo.entity.UserEntity

@Mapper(componentModel = "spring")
interface UserMapper {
    fun createMapper(createRequest: CreateRequest): UserEntity;
}