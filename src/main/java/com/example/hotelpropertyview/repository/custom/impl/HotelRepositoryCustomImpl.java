package com.example.hotelpropertyview.repository.custom.impl;

import com.example.hotelpropertyview.dto.request.HotelSearchRequest;
import com.example.hotelpropertyview.model.Hotel;
import com.example.hotelpropertyview.repository.custom.HotelRepositoryCustom;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.*;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class HotelRepositoryCustomImpl implements HotelRepositoryCustom {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<Hotel> findByParams(HotelSearchRequest hotelSearchRequest) {
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();

        CriteriaQuery<Hotel> query = cb.createQuery(Hotel.class);
        Root<Hotel> root = query.from(Hotel.class);

        root.fetch("address", JoinType.LEFT);
        root.fetch("contacts", JoinType.LEFT);

        Predicate[] predicates = buildPredicates(cb, root, hotelSearchRequest);
        query.where(predicates).distinct(true);

        return entityManager.createQuery(query).getResultList();
    }

    private Predicate[] buildPredicates(CriteriaBuilder cb, Root<Hotel> root, HotelSearchRequest request) {
        List<Predicate> predicates = new ArrayList<>();

        if (request.name() != null && !request.name().isBlank()) {
            predicates.add(cb.like(cb.lower(root.get("name")), "%" + request.name().toLowerCase() + "%"));
        }
        if (request.brand() != null && !request.brand().isBlank()) {
            predicates.add(cb.equal(cb.lower(root.get("brand")), request.brand().toLowerCase()));
        }
        if (request.city() != null && !request.city().isBlank()) {
            predicates.add(cb.equal(cb.lower(root.get("address").get("city")), request.city().toLowerCase()));
        }
        if (request.country() != null && !request.country().isBlank()) {
            predicates.add(cb.equal(cb.lower(root.get("address").get("country")), request.country().toLowerCase()));
        }
        if (request.amenity() != null && !request.amenity().isBlank()) {
            predicates.add(cb.equal(cb.lower(root.join("amenities").get("name")), request.amenity().toLowerCase()));
        }

        return predicates.toArray(new Predicate[0]);
    }
}