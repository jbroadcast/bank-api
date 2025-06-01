package org.javadev.bankapi.mapper;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;

import java.util.Collection;
import java.util.List;

interface Mappable<E, D> {

    E toEntity(D dto);

    Collection<E> toEntities(Collection<D> dtos);

    D toDTO(E entity);

    Collection<D> toDTOs(Collection<E> entities);

    default Page<D> toDTOPage(Page<E> entityPage) {
        List<D> dtos = entityPage.getContent().stream()
            .map(this::toDTO)
            .toList();

        return new PageImpl<>(dtos, entityPage.getPageable(), entityPage.getTotalElements());
    }

}