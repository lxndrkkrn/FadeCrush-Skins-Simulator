package org.example.exceptions.domain.server;

public class BadGateway extends RuntimeException {
  public BadGateway(String message) {
    super(message);
  }
}
