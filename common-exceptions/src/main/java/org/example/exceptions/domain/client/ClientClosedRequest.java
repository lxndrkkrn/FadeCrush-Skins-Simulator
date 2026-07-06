package org.example.exceptions.domain.client;

public class ClientClosedRequest extends RuntimeException {
  public ClientClosedRequest(String message) {
    super(message);
  }
}
