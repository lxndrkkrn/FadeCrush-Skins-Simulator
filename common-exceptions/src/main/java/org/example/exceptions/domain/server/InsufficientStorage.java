package org.example.exceptions.domain.server;

public class InsufficientStorage extends RuntimeException {
  public InsufficientStorage(String message) {
    super(message);
  }
}
