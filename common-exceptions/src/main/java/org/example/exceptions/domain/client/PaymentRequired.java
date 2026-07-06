package org.example.exceptions.domain.client;

public class PaymentRequired extends RuntimeException {
  public PaymentRequired(String message) {
    super(message);
  }
}
