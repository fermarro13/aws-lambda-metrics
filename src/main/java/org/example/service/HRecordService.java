package org.example.service;

import org.example.repository.HRecordRepository;

public class HRecordService {

    private final HRecordRepository hRecordRepository = new HRecordRepository();

    public void createMetric(String heartRate) {
        if (heartRate == null || heartRate.isBlank()) {
            throw new RuntimeException("Heart rate is required");
        }
        hRecordRepository.save(heartRate);
    }
}
