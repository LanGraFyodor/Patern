package org.example.config;

import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.TypeLiteral;
import org.example.domain.BankAccount;
import org.example.domain.Category;
import org.example.domain.Operation;
import org.example.repository.InMemoryBankAccountRepository;
import org.example.repository.InMemoryCategoryRepository;
import org.example.repository.InMemoryOperationRepository;
import org.example.repository.Repository;
import org.example.service.AnalyticsService;
import org.example.service.AnalyticsServiceImpl;
import org.example.service.DataTransferService;
import org.example.service.FinanceService;
import org.example.service.FinanceServiceImpl;
import org.example.service.FinanceServiceStatisticsDecorator;
import org.example.service.JsonDataTransferServiceImpl;

import java.util.UUID;

public class FinanceModule extends AbstractModule {
    @Override
    protected void configure() {
        bind(new TypeLiteral<Repository<BankAccount, UUID>>() {
        }).to(InMemoryBankAccountRepository.class).in(Singleton.class);
        bind(new TypeLiteral<Repository<Category, UUID>>() {
        }).to(InMemoryCategoryRepository.class).in(Singleton.class);
        bind(new TypeLiteral<Repository<Operation, UUID>>() {
        }).to(InMemoryOperationRepository.class).in(Singleton.class);

        bind(AnalyticsService.class).to(AnalyticsServiceImpl.class).in(Singleton.class);
        bind(DataTransferService.class).to(JsonDataTransferServiceImpl.class).in(Singleton.class);
    }

    @Provides
    @Singleton
    FinanceService provideFinanceService(
            Repository<BankAccount, UUID> accountRepository,
            Repository<Category, UUID> categoryRepository,
            Repository<Operation, UUID> operationRepository) {

        FinanceService baseService = new FinanceServiceImpl(accountRepository, categoryRepository, operationRepository);
        return new FinanceServiceStatisticsDecorator(baseService); // Decorate the service
    }
}
