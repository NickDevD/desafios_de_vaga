package com.nickdev.devitau.dto;

import java.util.DoubleSummaryStatistics;

public class StatisticResponse {
    private Long count;
    private Double sum;
    private Double avg;
    private Double max;
    private Double min;

    public StatisticResponse(DoubleSummaryStatistics status){
        this.count = status.getCount();
        this.sum = status.getSum();
        this.avg = status.getAverage();
        this.max = status.getMax();
        this.min = status.getMin();
    }

    public Long getCount() {
        return count;
    }

    public Double getSum() {
        return sum;
    }

    public Double getAvg() {
        return avg;
    }

    public Double getMax() {
        return max;
    }

    public Double getMin() {
        return min;
    }
}
