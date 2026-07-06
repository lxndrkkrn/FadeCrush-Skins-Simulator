package org.example.exceptions.domain.client;

public class Locked extends RuntimeException {
  public Locked(String message) {
    super(message);
  }
}
