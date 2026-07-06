package org.example.exceptions.domain.client;

public class BadRequest extends RuntimeException {
  public BadRequest(String message) {
    super(message);
  }
}
