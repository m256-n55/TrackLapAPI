package com.review.service;

import com.review.record.TrackRecord;

public interface TrackService {

    void addRecord(TrackRecord record);
    void showAllRecords();
    void deleteRecord(int id);
    void updateRecord(int id, TrackRecord record);



}
