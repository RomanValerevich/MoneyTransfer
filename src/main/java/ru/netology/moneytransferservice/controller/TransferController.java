package ru.netology.moneytransferservice.controller;

import org.springframework.web.bind.annotation.*;
import ru.netology.moneytransferservice.model.ConfirmOperationModel;
import ru.netology.moneytransferservice.model.TransferModel;
import ru.netology.moneytransferservice.model.TransferResponse;
import ru.netology.moneytransferservice.service.TransferService;


@CrossOrigin("https://serp-ya.github.io/")
@RestController
@RequestMapping(path = {"/"})
public class TransferController {

    private final TransferService service;

    public TransferController(TransferService service) {
        this.service = service;
    }

    @PostMapping("/transfer")
    public TransferResponse postTransfer(@RequestBody TransferModel transferModel) {
        return  service.postTransfer(transferModel);
    }

    @PostMapping("/confirmOperation")
    public TransferResponse postConfirmOperation(@RequestBody ConfirmOperationModel confirmOperation) {
        return  service.postConfirmOperation(confirmOperation);
    }

}
