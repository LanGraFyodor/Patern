package org.example.service.transfer;

import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
import com.google.inject.Inject;
import org.example.domain.BankAccount;
import org.example.domain.Category;
import org.example.domain.Operation;
import org.example.repository.Repository;

import java.util.UUID;

public class YamlDataTransferServiceImpl extends JacksonDataTransferService {
    @Inject
    public YamlDataTransferServiceImpl(
            Repository<BankAccount, UUID> accountRepository,
            Repository<Category, UUID> categoryRepository,
            Repository<Operation, UUID> operationRepository) {
        super(accountRepository, categoryRepository, operationRepository, new YAMLFactory(), "yaml");
    }
}
