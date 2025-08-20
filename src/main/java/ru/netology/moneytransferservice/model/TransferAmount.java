package ru.netology.moneytransferservice.model;

import lombok.Getter;

@Getter
public class TransferAmount {

    private final Integer value;
    private final String currency;

    public TransferAmount(Integer value, String currency) {
        this.value = value;
        this.currency = currency;
    }

    @Override
    public String toString() {
        return "TransferAmount{" +
                "value=" + value +
                ", currency='" + currency + '\'' +
                '}';
    }
}
