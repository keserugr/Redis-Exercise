package com.keserugr.redisexercise.service.mapper;

import com.keserugr.redisexercise.domain.Authority;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import org.springframework.stereotype.Component;

import java.util.Set;

/**
 * Mapper for the entity Authority and its DTO AuthorityDto.
 */
@Component
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface AuthorityMapper {

    /*@Mapping(target = "value", expression = "java(return this.getName())")
    String authorityToAuthorityDto(Authority authority);

    @Mapping(target = "this", source = "value")
    Authority authorityStringToAuthority(String authority);*/

    Set<String> mapToString(Set<Authority> authorities);

    Set<Authority> mapToAuthorities(Set<String> authorities);


    default Authority authorityFromValue(String name) {
        if (name == null) {
            return null;
        }
        Authority authority = new Authority();
        authority.setName(name);
        return authority;
    }

    default String authorityStringFromAuthority(Authority authority) {
        if (authority == null) {
            return null;
        }
        return authority.getName();
    }

}
