package org.example.exceptions.domain.client;

public class NotFound extends RuntimeException {
  public NotFound(String message) {
    super(message);
  }
}
