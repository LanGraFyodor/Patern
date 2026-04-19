package org.example.config;

import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.TypeLiteral;
import org.example.domain.BankAccount;
import org.example.domain.Category;
import org.example.domain.Operation;
import org.example.facade.AnalyticsFacade;
import org.example.facade.BankAccountFacade;
import org.example.facade.CategoryFacade;
import org.example.facade.OperationFacade;
import org.example.factory.BankAccountFactory;
import org.example.factory.CategoryFactory;
import org.example.factory.DefaultBankAccountFactory;
import org.example.factory.DefaultCategoryFactory;
import org.example.factory.DefaultOperationFactory;
import org.example.factory.OperationFactory;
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
import org.example.service.transfer.CsvDataTransferServiceImpl;
import org.example.service.transfer.DataTransferFacade;
import org.example.service.transfer.YamlDataTransferServiceImpl;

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
        bind(BankAccountFactory.class).to(DefaultBankAccountFactory.class).in(Singleton.class);
        bind(CategoryFactory.class).to(DefaultCategoryFactory.class).in(Singleton.class);
        bind(OperationFactory.class).to(DefaultOperationFactory.class).in(Singleton.class);
        bind(BankAccountFacade.class).in(Singleton.class);
        bind(CategoryFacade.class).in(Singleton.class);
        bind(OperationFacade.class).in(Singleton.class);
        bind(AnalyticsFacade.class).in(Singleton.class);
    }

    @Provides
    @Singleton
    FinanceService provideFinanceService(
            Repository<BankAccount, UUID> accountRepository,
            Repository<Category, UUID> categoryRepository,
            Repository<Operation, UUID> operationRepository,
            BankAccountFactory bankAccountFactory,
            CategoryFactory categoryFactory,
            OperationFactory operationFactory) {

        FinanceService baseService = new FinanceServiceImpl(accountRepository, categoryRepository, operationRepository,
                bankAccountFactory, categoryFactory, operationFactory);
        return new FinanceServiceStatisticsDecorator(baseService);
    }

    @Provides
    @Singleton
    DataTransferFacade provideDataTransferFacade(
            Repository<BankAccount, UUID> accountRepository,
            Repository<Category, UUID> categoryRepository,
            Repository<Operation, UUID> operationRepository) {
        return new DataTransferFacade(
                new JsonDataTransferServiceImpl(accountRepository, categoryRepository, operationRepository),
                new YamlDataTransferServiceImpl(accountRepository, categoryRepository, operationRepository),
                new CsvDataTransferServiceImpl(accountRepository, categoryRepository, operationRepository));
    }
}
