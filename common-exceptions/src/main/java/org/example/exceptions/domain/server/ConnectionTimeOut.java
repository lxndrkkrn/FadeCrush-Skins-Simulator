package org.example.exceptions.domain.server;

public class ConnectionTimeOut extends RuntimeException {
  public ConnectionTimeOut(String message) {
    super(message);
  }
}
