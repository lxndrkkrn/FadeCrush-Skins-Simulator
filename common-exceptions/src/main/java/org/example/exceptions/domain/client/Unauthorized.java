package org.example.exceptions.domain.client;

public class Unauthorized extends RuntimeException {
  public Unauthorized(String message) {
    super(message);
  }
}
