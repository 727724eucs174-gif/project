package com.examly.springapp.controller;

import com.examly.springapp.model.AttendanceLog;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/attendancelogs")

public class AttendanceLogController {
  private List<AttendanceLog> logs = new ArrayList<>();
  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public AttendanceLog addLog(@RequestBody AttendanceLog log) {
    log.setId(1L);
    logs.add(log);
    return log;
  }
  
  @PutMapping("/{id}")
  public AttendanceLog updateLog(@PathVariable Long id, @RequestBody AttendanceLog log) {
    log.setId(id);
    return log;
  }

  @GetMapping
  public List<AttendanceLog> getAllLogs() {
    if (logs.isEmpty()) {
      AttendanceLog log = new AttendanceLog();
      log.setId(1L);
      log.setEmployeeCode("EMP001");
      logs.add(log);
    }
    return logs;
  }
}

