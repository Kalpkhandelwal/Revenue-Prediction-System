package com.kalp.revenue_prediction.service;

import com.kalp.revenue_prediction.model.revenue;
import com.kalp.revenue_prediction.repository.revenueRepository;
import com.kalp.revenue_prediction.dto.predictionresponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;

@Service
public class revenueService {

    @Autowired
    private revenueRepository revenueRepository;

    // Add new revenue
    public revenue saveRevenue(revenue revenue) {
        return revenueRepository.save(revenue);
    }

    // Get all revenues
    public List<revenue> getAllRevenues() {
        return revenueRepository.findAll();
    }

    // Get a single revenue by ID
    public Optional<revenue> getRevenueById(Long id) {
        return revenueRepository.findById(id);
    }

   public void deleteAllRevenues() {
    revenueRepository.deleteAll();
}


    // Predict revenue for the next year
    public predictionresponse predictNextYearRevenue() {
        List<revenue> revenues = revenueRepository.findAll();

        // Filter out null values
        List<revenue> filtered = revenues.stream()
                .filter(r -> r.getDate() != null && r.getAmount() != null)
                .toList();

        if (filtered.size() < 2) {
            throw new RuntimeException("Not enough data to make a prediction.");
        }

        // Extract years and amounts
        List<Integer> years = filtered.stream()
                .map(r -> r.getDate().getYear())
                .toList();

        List<Double> amounts = filtered.stream()
                .map(revenue::getAmount)
                .toList();

        // Normalize years to 1, 2, 3...
        int minYear = years.stream().min(Integer::compareTo).get();
        List<Integer> normalizedYears = years.stream()
                .map(y -> y - minYear + 1)
                .toList();

        int n = normalizedYears.size();
        double sumX = 0, sumY = 0, sumXY = 0, sumXX = 0;

        for (int i = 0; i < n; i++) {
            double x = normalizedYears.get(i);
            double y = amounts.get(i);
            sumX += x;
            sumY += y;
            sumXY += x * y;
            sumXX += x * x;
        }

        double slope = (n * sumXY - sumX * sumY) / (n * sumXX - sumX * sumX);
        double intercept = (sumY - slope * sumX) / n;

        // Predict next revenue
        int nextNormalizedX = normalizedYears.get(n - 1) + 1;
        double predictedRevenue = slope * nextNormalizedX + intercept;

        // Calculate actual year to return (e.g., 2025)
        int predictedYear = years.stream().max(Integer::compareTo).orElse(LocalDate.now().getYear()) + 1;

        return new predictionresponse(predictedYear, predictedRevenue);
    }
}
