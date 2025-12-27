package com.examly.springapp.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.examly.springapp.model.AttendanceRecord;


import com.examly.springapp.service.AttendanceRecordService;

@RestController
@RequestMapping("/attendance-records")
public class AttendanceRecordController {
    private final AttendanceRecordService service;

    public AttendanceRecordController(AttendanceRecordService service)
    {
        this.service = service;
    }

    @PostMapping()
    public ResponseEntity<AttendanceRecord> createAttendanceRecord(@RequestBody AttendanceRecord records)
    {
        try{
            AttendanceRecord a = service.createAttendanceRecord(records);
            return ResponseEntity.status(HttpStatus.CREATED).body(a);
        }
        catch(RuntimeException e)
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        catch(Exception e)
        {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping()
    public ResponseEntity<List<AttendanceRecord>> getAllAttendanceRecord()
    {
        try{
            List<AttendanceRecord> a = service.getAllAttendanceRecord();
            return ResponseEntity.status(HttpStatus.OK).body(a);
        }
        catch(RuntimeException e)
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        catch(Exception e)
        {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}
