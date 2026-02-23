package com.example.hotelpropertyview.repository;

import com.example.hotelpropertyview.dto.HistogramEntry;
import com.example.hotelpropertyview.model.Hotel;
import com.example.hotelpropertyview.repository.custom.HotelRepositoryCustom;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface HotelRepository extends JpaRepository<Hotel, Long>, HotelRepositoryCustom {
    @EntityGraph(attributePaths = {"address", "contacts"})
    @Query("SELECT h FROM Hotel h")
    List<Hotel> findAllWithDetails();

    @EntityGraph(attributePaths = {
            "address",
            "contacts",
            "arrivalTime",
            "amenities"
    })
    Optional<Hotel> findDetailedById(Long id);

    @Query("SELECT new com.example.hotelpropertyview.dto.HistogramEntry(h.brand, COUNT(h)) " +
            "FROM Hotel h WHERE h.brand IS NOT NULL GROUP BY h.brand")
    List<HistogramEntry> countByBrand();

    @Query("SELECT new com.example.hotelpropertyview.dto.HistogramEntry(h.address.city, COUNT(h)) " +
            "FROM Hotel h GROUP BY h.address.city")
    List<HistogramEntry> countByCity();

    @Query("SELECT new com.example.hotelpropertyview.dto.HistogramEntry(h.address.country, COUNT(h)) " +
            "FROM Hotel h GROUP BY h.address.country")
    List<HistogramEntry> countByCountry();

    @Query("SELECT new com.example.hotelpropertyview.dto.HistogramEntry(a.name, COUNT(h)) " +
            "FROM Hotel h JOIN h.amenities a GROUP BY a.name")
    List<HistogramEntry> countByAmenities();
}
