package org.example.exceptions.domain.server;

public class ServiceUnavailable extends RuntimeException {
  public ServiceUnavailable(String message) {
    super(message);
  }
}
