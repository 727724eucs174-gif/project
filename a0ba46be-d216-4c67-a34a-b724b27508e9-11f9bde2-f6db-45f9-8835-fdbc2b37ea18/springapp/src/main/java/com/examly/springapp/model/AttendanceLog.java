package com.examly.springapp.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class AttendanceLog {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String employeeCode;
  private LocalDate date;
  private String checkInTime;
  private String checkOutTime;

  public Long getId() { 
    return id; 
  }
  public void setId(Long id) { 
    this.id = id; 
  }

  public String getEmployeeCode() {
     return employeeCode; 
    }
  public void setEmployeeCode(String employeeCode) { 
    this.employeeCode = employeeCode; 
  }

  public LocalDate getDate() { 
    return date; 
  }
  public void setDate(LocalDate date) {
     this.date = date;
     }

  public String getCheckInTime() { 
    return checkInTime; 
  }
  public void setCheckInTime(String checkInTime) {
     this.checkInTime = checkInTime; 
    }

  public String getCheckOutTime() { 
    return checkOutTime;
   }
  public void setCheckOutTime(String checkOutTime) { 
    this.checkOutTime = checkOutTime;
   }
}

