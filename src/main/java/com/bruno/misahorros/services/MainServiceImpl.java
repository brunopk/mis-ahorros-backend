package com.bruno.misahorros.services;

import com.bruno.misahorros.dto.PingDto;
import org.springframework.stereotype.Service;

@Service
public class MainServiceImpl implements MainService {

  @Override
  public PingDto ping() {
    return new PingDto("ok");
  }
}
