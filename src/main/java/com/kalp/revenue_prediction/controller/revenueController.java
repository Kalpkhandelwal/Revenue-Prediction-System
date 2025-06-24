package com.kalp.revenue_prediction.controller;

import com.kalp.revenue_prediction.model.revenue;
import com.kalp.revenue_prediction.service.revenueService;
import com.kalp.revenue_prediction.dto.predictionresponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/revenues")
@CrossOrigin(origins = "*")
public class revenueController {

    @Autowired
    private revenueService revenueService;

    // POST: Add new revenue
    @PostMapping
    public revenue addRevenue(@RequestBody revenue revenue) {
        return revenueService.saveRevenue(revenue);
    }

    // GET: All revenue entries
    @GetMapping
    public List<revenue> getAllRevenues() {
        return revenueService.getAllRevenues();
    }

    // GET: Revenue by ID
    @GetMapping("/{id}")
    public Optional<revenue> getRevenueById(@PathVariable Long id) {
        return revenueService.getRevenueById(id);
    }


    // GET: Predict next year's revenue
    @GetMapping("/predict")
    public predictionresponse predictRevenue() {
        return revenueService.predictNextYearRevenue();
    }

    @DeleteMapping("/clear")
public String deleteAllRevenues() {
    revenueService.deleteAllRevenues();
    return "All revenue entries deleted successfully.";
}

}
