package ru.netology.moneytransferservice.repository;

import ru.netology.moneytransferservice.model.TransferModel;

public interface TransferRepositoryInterface {
    int getOperationId();
    void addTransfer(String id, TransferModel transferRequest);
    void addCode(String id, String code);
    TransferModel removeTransfer(String id);
    String removeCode(String id);
}
