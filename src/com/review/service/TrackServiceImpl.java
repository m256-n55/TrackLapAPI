package com.review.service;

import com.review.record.TrackRecord;

import java.util.ArrayList;

public class TrackServiceImpl implements TrackService {

    private ArrayList<TrackRecord> list = new ArrayList<>();

    @Override
    public void addRecord(TrackRecord record) {

        list.add(record);

    }

    @Override
    public void showAllRecords() {

        for (TrackRecord record : list) {
            System.out.println(record);
        }

    }

    @Override
    public void deleteRecord(int id) {

        for (TrackRecord record : list) {
            if (record.getId() == id) {
                list.remove(record);
                break;
            }
        }

    }

    @Override
    public void updateRecord(int id, TrackRecord record) {

        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getId() == id) {
                list.set(i, record);
            }
        }
    }
}
