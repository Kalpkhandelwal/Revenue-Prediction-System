package com.kalp.revenue_prediction.repository;

import com.kalp.revenue_prediction.model.revenue;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface revenueRepository extends JpaRepository<revenue, Long> {
    // You can define custom queries here if needed later
}
