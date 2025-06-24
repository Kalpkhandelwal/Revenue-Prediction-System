package com.kalp.revenue_prediction.dto;

public class predictionresponse {
    private int predictedYear;
    private double predictedRevenue;

    public predictionresponse(int predictedYear, double predictedRevenue) {
        this.predictedYear = predictedYear;
        this.predictedRevenue = predictedRevenue;
    }

    public int getPredictedYear() {
        return predictedYear;
    }

    public double getPredictedRevenue() {
        return predictedRevenue;
    }
}
