package com.review.record;

public abstract class TrackRecord {

    private String date, modelName, circuitName;
    private double bestLap;
    private int id;
    public TrackRecord(String date, String modelName, String circuitName) {
        super();
        this.date = date;
        this.modelName = modelName;
        this.circuitName = circuitName;
        this.bestLap = Double.MAX_VALUE;


    }

    public int getId() {
        return id;
    }


}
