package com.review.record;


public class PracticeRecord extends TrackRecord{

    private int tirePressure;
    private String todaysGoal;


    public PracticeRecord(String date, String modelName, String circuitName) {
        super(date, modelName, circuitName);
        this.tirePressure = tirePressure;
        this.todaysGoal = todaysGoal;
    }
}
