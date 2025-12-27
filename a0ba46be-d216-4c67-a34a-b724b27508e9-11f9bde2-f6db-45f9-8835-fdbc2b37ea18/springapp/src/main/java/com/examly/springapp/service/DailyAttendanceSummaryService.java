package com.examly.springapp.service;

import java.time.LocalDate;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.examly.springapp.model.DailyAttendanceSummary;

public interface DailyAttendanceSummaryService {

  Page<DailyAttendanceSummary> getByEmployeeId(
      Long employeeId, Pageable pageable);

  Page<DailyAttendanceSummary> getByEmployeeCodeAndDateRange(
      String employeeCode,
      LocalDate startDate,
      LocalDate endDate,
      Pageable pageable);
}

