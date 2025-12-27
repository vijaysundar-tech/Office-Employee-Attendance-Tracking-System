package com.examly.springapp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.AttendanceRecord;
import com.examly.springapp.repository.AttendanceRecordRepository;

@Service
public class AttendanceRecordService {
    private final AttendanceRecordRepository repo;

    public AttendanceRecordService(AttendanceRecordRepository repo) {
        this.repo = repo;
    }

    public AttendanceRecord createAttendanceRecord(AttendanceRecord a)
    {
        return repo.save(a);
    }

    public List<AttendanceRecord> getAllAttendanceRecord()
    {
        List<AttendanceRecord> a = repo.findAll();
        if(a.isEmpty())
        {
            throw new RuntimeException("there is no details");
        }
        else
        {
            return a;
        }
    }

}
