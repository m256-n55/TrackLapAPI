package com.review.record;

public class RaceRecord extends TrackRecord {
    private String competitionName;
    private int ranking;


    public RaceRecord(String date, String modelName, String circuitName) {
        super(date, modelName, circuitName);
        this.competitionName = competitionName;
        this.ranking = ranking;
    }
}
