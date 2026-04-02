package com.klu;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringmvcdemoS06Application {

  public static void main(String[] args) {
    SpringApplication.run(SpringmvcdemoS06Application.class, args);
    System.out.println("tomcat webserver is running on port 8081");
  }

}