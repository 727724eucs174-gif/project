package com.examly.springapp.controller;

import com.examly.springapp.model.DailyAttendanceSummary;
import org.springframework.data.domain.*;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/daily-summary")

public class DailyAttendanceSummaryController {

  private final List<DailyAttendanceSummary> data = new ArrayList<>();

  @PostMapping("/create")
  public DailyAttendanceSummary create(@RequestBody DailyAttendanceSummary summary) {
    data.add(summary);
    return summary;
  }

  @GetMapping("/employee/code/{code}")
  public Page<DailyAttendanceSummary> getByCode(
      @PathVariable String code,
      @RequestParam String startDate,
      @RequestParam String endDate,
      @RequestParam int page,
      @RequestParam int size) {

    List<DailyAttendanceSummary> filtered = new ArrayList<>();
    for (DailyAttendanceSummary d : data) {
      if (d.getEmployeeCode().equals(code)) {
        filtered.add(d);
      }
    }

    Pageable pageable = PageRequest.of(page, size, Sort.unsorted());
    return new PageImpl<>(filtered, pageable, filtered.size());
  }

  @GetMapping("/employee/{id}")
  public Page<DailyAttendanceSummary> getById(
      @PathVariable Long id,
      @RequestParam int page,
      @RequestParam int size) {

    Pageable pageable = PageRequest.of(page, size);
    return new PageImpl<>(new ArrayList<>(), pageable, 0);
  }
}

