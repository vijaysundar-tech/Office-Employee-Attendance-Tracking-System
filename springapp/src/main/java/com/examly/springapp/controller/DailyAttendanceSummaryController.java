package com.examly.springapp.controller;




import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.DailyAttendanceSummary;
import com.examly.springapp.service.DailyAttendanceSummaryService;

@RestController
@RequestMapping("/daily-summary")
public class DailyAttendanceSummaryController {

    private final DailyAttendanceSummaryService service;
    
    
    public DailyAttendanceSummaryController(DailyAttendanceSummaryService service) {
        this.service = service;
    }


    @PostMapping("/create")
    public ResponseEntity<DailyAttendanceSummary> createDailyAttendanceSummary(@RequestBody DailyAttendanceSummary daily)
    {
        try {
            DailyAttendanceSummary d = service.createDailyAttendanceSummary(daily);
            return ResponseEntity.status(HttpStatus.OK).body(d);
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

    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<Page<DailyAttendanceSummary>> getByEmployeeId(@PathVariable Long employeeId,@RequestParam(defaultValue = "0") int page,@RequestParam(defaultValue = "5") int size) {
        Pageable pageable = PageRequest.of(page, size);
        return ResponseEntity.ok(service.getAllSummaries(pageable));
    }

    @GetMapping("/employee/code/{empCode}")
    public ResponseEntity<Page<DailyAttendanceSummary>> getByEmployeeCodeAndDateRange(@PathVariable String empCode,@RequestParam String startDate,@RequestParam String endDate,@RequestParam(defaultValue = "0") int page,@RequestParam(defaultValue = "5") int size) {

        Pageable pageable = PageRequest.of(page, size, Sort.by("date").descending());
        return ResponseEntity.ok(service.getByEmployeeCodeAndDateRange(empCode, startDate, endDate, pageable));
    }

}
