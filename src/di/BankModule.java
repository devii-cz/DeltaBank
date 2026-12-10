package di;

import account.AccountService;
import account.BankAccountService;
import account.serialization.BankAccountGsonSerializer;
import account.serialization.BankAccountSerializer;
import account.serialization.BankAccountXmlSerializer;
import com.coreoz.wisp.Scheduler;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.name.Names;
import currency.Currency;
import currency.CurrencyConverter;
import currency.FixedRateCurrencyConverter;
import currency.MoneyPrinter;
import notifier.EmailNotifierService;
import notifier.NotifierService;

public class BankModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(NotifierService.class).to(EmailNotifierService.class);
        bind(AccountService.class).to(BankAccountService.class);
        bind(CurrencyConverter.class).to(FixedRateCurrencyConverter.class);

        bind(BankAccountSerializer.class)
                .annotatedWith(Names.named("json"))
                .to(BankAccountGsonSerializer.class);
        bind(BankAccountSerializer.class)
                .annotatedWith(Names.named("xml"))
                .to(BankAccountXmlSerializer.class);
    }

    @Provides
    @Singleton
    MoneyPrinter provideMoneyPrinter(CurrencyConverter currencyConverter) {
        return new MoneyPrinter(currencyConverter, Currency.EUR);
    }

    @Provides
    @Singleton
    Scheduler provideScheduler() {
        return new Scheduler();
    }
}
