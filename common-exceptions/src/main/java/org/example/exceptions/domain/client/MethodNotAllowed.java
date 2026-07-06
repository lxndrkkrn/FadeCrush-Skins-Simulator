package org.example.exceptions.domain.client;

public class MethodNotAllowed extends RuntimeException {
  public MethodNotAllowed(String message) {
    super(message);
  }
}
