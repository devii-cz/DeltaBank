package person;

import com.google.inject.Inject;
import com.google.inject.Singleton;

import java.util.ArrayList;
import java.util.List;

@Singleton
public class AccountHolderService {

    private final List<AccountHolder> accountHolders = new ArrayList<>();
    private final AccountHolderFactory accountHolderFactory;

    @Inject
    public AccountHolderService(AccountHolderFactory accountHolderFactory) {
        this.accountHolderFactory = accountHolderFactory;
    }

    public AccountHolder createAccountHolder(String name, String lastName) {
        AccountHolder holder = accountHolderFactory.newAccountHolder(name, lastName);
        accountHolders.add(holder);

        return holder;
    }

    public List<AccountHolder> getAccountHolders() {
        return accountHolders;
    }
}
