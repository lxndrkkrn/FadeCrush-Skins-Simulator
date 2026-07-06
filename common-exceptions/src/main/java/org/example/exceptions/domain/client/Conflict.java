package org.example.exceptions.domain.client;

public class Conflict extends RuntimeException {
  public Conflict(String message) {
    super(message);
  }
}
