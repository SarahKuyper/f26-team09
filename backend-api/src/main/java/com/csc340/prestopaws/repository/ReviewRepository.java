package com.csc340.prestopaws.repository;

import com.csc340.prestopaws.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface ReviewRepository extends JpaRepository<Review, Long> {

    List<Review> findByItemId(Long itemId);

    List<Review> findByProviderId(Long providerId);

    List<Review> findByItem_Provider_IdOrderByIdDesc(Long providerId);

    @Query("SELECT r FROM Review r WHERE r.item.provider.id = :providerId ORDER BY r.id DESC")
    List<Review> findRecentReviewsByProviderId(@Param("providerId") Long providerId);
}