package com.movievault.model;

import lombok.Data;
import java.util.List;

@Data
public class TMDBResponse {
    private int page;
    private List<TMDBMovie> results;
    private int total_results;
    private int total_pages;
    
    // Explicit getter to fix compilation issues
    public List<TMDBMovie> getResults() {
        return results;
    }
    
    public void setResults(List<TMDBMovie> results) {
        this.results = results;
    }
}
