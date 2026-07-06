package org.example.exceptions.domain.server;

public class GatewayTimeout extends RuntimeException {
  public GatewayTimeout(String message) {
    super(message);
  }
}
