package org.poc.calculator.cleanservicecloudserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.config.server.EnableConfigServer;

@EnableConfigServer
@SpringBootApplication
public class CleanServiceCloudserverApplication {

  public static void main(String[] args) {
    SpringApplication.run(CleanServiceCloudserverApplication.class, args);
  }
}
