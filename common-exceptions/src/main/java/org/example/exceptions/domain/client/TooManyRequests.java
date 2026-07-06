package org.example.exceptions.domain.client;

public class TooManyRequests extends RuntimeException {
  public TooManyRequests(String message) {
    super(message);
  }
}
