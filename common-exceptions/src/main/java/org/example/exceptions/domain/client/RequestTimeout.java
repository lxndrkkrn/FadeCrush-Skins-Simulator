package org.example.exceptions.domain.client;

public class RequestTimeout extends RuntimeException {
  public RequestTimeout(String message) {
    super(message);
  }
}
