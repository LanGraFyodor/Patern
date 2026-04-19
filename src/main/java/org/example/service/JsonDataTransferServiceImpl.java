package org.example.service;

import com.fasterxml.jackson.core.JsonFactory;
import com.google.inject.Inject;
import org.example.domain.BankAccount;
import org.example.domain.Category;
import org.example.domain.Operation;
import org.example.repository.Repository;
import org.example.service.transfer.JacksonDataTransferService;

import java.util.UUID;

public class JsonDataTransferServiceImpl extends JacksonDataTransferService {
    @Inject
    public JsonDataTransferServiceImpl(
            Repository<BankAccount, UUID> accountRepository,
            Repository<Category, UUID> categoryRepository,
            Repository<Operation, UUID> operationRepository) {
        super(accountRepository, categoryRepository, operationRepository, new JsonFactory(), "json");
    }
}
