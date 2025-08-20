package ru.netology.moneytransferservice.log;

import ru.netology.moneytransferservice.model.ConfirmOperationModel;
import ru.netology.moneytransferservice.model.TransferModel;

public interface LoggerInterface {
    String logTransferModel(TransferModel model, Integer amount, double commissionOfTheBank, String stringUuid);
    String logConfirmOperation(ConfirmOperationModel confirmOperationModel, String stringUuid);
    String logError(String stringUuid);
}
