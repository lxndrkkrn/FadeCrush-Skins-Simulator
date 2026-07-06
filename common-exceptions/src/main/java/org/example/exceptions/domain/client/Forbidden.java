package org.example.exceptions.domain.client;

public class Forbidden extends RuntimeException {
  public Forbidden(String message) {
    super(message);
  }
}
