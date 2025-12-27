package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AttendanceController {

    @RequestMapping("/attendance/{attendanceId}")
    public String  attendance(@PathVariable Long attendanceId){
        return "Attendance";
    }
}
