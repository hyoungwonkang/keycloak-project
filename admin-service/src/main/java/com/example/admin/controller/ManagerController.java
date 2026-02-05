package com.example.manager.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admin")
public class ManagerController {

  @GetMapping("/system")
  public String getSystemInfo() {
    return "Secure System Info (Access Granted for Admin)";
  }
}