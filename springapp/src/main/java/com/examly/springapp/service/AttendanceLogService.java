package com.examly.springapp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.AttendanceLog;
import com.examly.springapp.repository.AttendanceLogRepository;

@Service
public class AttendanceLogService {
    private final AttendanceLogRepository repo;

    public AttendanceLogService(AttendanceLogRepository repo)
    {
        this.repo = repo;
    }

    public AttendanceLog createAttendanceLog(AttendanceLog a)
    {
        return repo.save(a);
    }

    public AttendanceLog updateAttendanceLog(Long id,AttendanceLog uAttendanceLog)
    {
        AttendanceLog eAttendanceLog = repo.findById(id).orElseThrow(()->new RuntimeException("there is no id"));
        eAttendanceLog.setEmployeeCode(uAttendanceLog.getEmployeeCode());
        eAttendanceLog.setDate(uAttendanceLog.getDate());
        eAttendanceLog.setCheckInTime(uAttendanceLog.getCheckInTime());
        eAttendanceLog.setCheckOutTime(uAttendanceLog.getCheckOutTime());
        return repo.save(eAttendanceLog);
    }

    public List<AttendanceLog> getAllAttendanceLog()
    {
        List<AttendanceLog> a = repo.findAll();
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
