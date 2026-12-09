package com.bruno.misahorros.controllers;

import com.bruno.misahorros.dto.PingDto;
import com.bruno.misahorros.services.MainService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MainController {

  private final MainService mainService;

  public MainController(MainService mainService) {
    this.mainService = mainService;
  }

  @GetMapping("/ping")
  public ResponseEntity<PingDto> ping() {
    return new ResponseEntity<>(mainService.ping(), HttpStatus.OK);
  }
}
