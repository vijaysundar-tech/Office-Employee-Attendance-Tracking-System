package com.examly.springapp.service;


import java.time.LocalDate;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.DailyAttendanceSummary;
import com.examly.springapp.repository.DailyAttendanceSummaryRepository;

@Service
public class DailyAttendanceSummaryService {
    private final DailyAttendanceSummaryRepository repo;

    public DailyAttendanceSummaryService(DailyAttendanceSummaryRepository repo) {
        this.repo = repo;
    }

    public DailyAttendanceSummary createDailyAttendanceSummary(DailyAttendanceSummary a)
    {
        return repo.save(a);
    }

    public Page<DailyAttendanceSummary> getAllSummaries(Pageable pageable) {
        return repo.findAll(pageable);
    }


    public Page<DailyAttendanceSummary> getByEmployeeCodeAndDateRange(String empCode,String startDate,String endDate,Pageable pageable) {
        return repo.findByEmployeeCodeAndDateBetween(empCode,LocalDate.parse(startDate),LocalDate.parse(endDate),pageable);
    }
    
}
