package com.example.hotelpropertyview.repository.custom.impl;

import com.example.hotelpropertyview.dto.request.HotelSearchRequest;
import com.example.hotelpropertyview.model.Hotel;
import com.example.hotelpropertyview.repository.custom.HotelRepositoryCustom;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class HotelRepositoryCustomImpl implements HotelRepositoryCustom {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public Page<Hotel> findByParams(HotelSearchRequest hotelSearchRequest, Pageable pageable) {
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();

        CriteriaQuery<Hotel> query = cb.createQuery(Hotel.class);
        Root<Hotel> root = query.from(Hotel.class);

        root.fetch("address", JoinType.LEFT);
        root.fetch("contacts", JoinType.LEFT);

        Predicate[] predicates = buildPredicates(cb, root, hotelSearchRequest);
        query.where(predicates).distinct(true);

        TypedQuery<Hotel> typedQuery = entityManager.createQuery(query);
        typedQuery.setFirstResult((int) pageable.getOffset());
        typedQuery.setMaxResults(pageable.getPageSize());

        List<Hotel> resultList = typedQuery.getResultList();

        CriteriaQuery<Long> countQuery = cb.createQuery(Long.class);
        Root<Hotel> countRoot = countQuery.from(Hotel.class);

        Predicate[] countPredicates = buildPredicates(cb, countRoot, hotelSearchRequest);
        countQuery.select(cb.countDistinct(countRoot)).where(countPredicates);
        Long total = entityManager.createQuery(countQuery).getSingleResult();

        return new PageImpl<>(resultList, pageable, total);
    }

    private Predicate[] buildPredicates(CriteriaBuilder cb, Root<Hotel> root, HotelSearchRequest request) {
        List<Predicate> predicates = new ArrayList<>();

        if (request.name() != null && !request.name().isBlank()) {
            predicates.add(cb.like(cb.lower(root.get("name")), "%" + request.name().toLowerCase() + "%"));
        }
        if (request.brand() != null && !request.brand().isBlank()) {
            predicates.add(cb.equal(root.get("brand"), request.brand()));
        }
        if (request.city() != null && !request.city().isBlank()) {
            predicates.add(cb.equal(root.get("address").get("city"), request.city()));
        }
        if (request.country() != null && !request.country().isBlank()) {
            predicates.add(cb.equal(root.get("address").get("country"), request.country()));
        }
        if (request.amenity() != null && !request.amenity().isBlank()) {
            predicates.add(cb.equal(root.join("amenities").get("name"), request.amenity()));
        }

        return predicates.toArray(new Predicate[0]);
    }
}