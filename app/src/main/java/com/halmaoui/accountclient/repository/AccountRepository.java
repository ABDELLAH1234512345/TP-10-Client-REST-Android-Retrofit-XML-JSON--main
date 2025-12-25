package com.halmaoui.accountclient.repository;

import com.halmaoui.accountclient.api.AccountService;
import com.halmaoui.accountclient.entities.Account;
import com.halmaoui.accountclient.entities.AccountList;
import com.halmaoui.accountclient.config.RetrofitClient;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Repository class for managing account data operations.
 * Author: Halmaoui Abdellah
 */
public class AccountRepository {
    private AccountService accountService;
    private String dataFormat;

    /**
     * Initializes the repository with a specific serialization format.
     * 
     * @param converterType "JSON" or "XML"
     */
    public AccountRepository(String converterType) {
        accountService = RetrofitClient.getClient(converterType).create(AccountService.class);
        this.dataFormat = converterType;
    }

    /**
     * Fetches all accounts from the service.
     * 
     * @param callback Callback to handle the list of accounts
     */
    public void getAllAccounts(Callback<List<Account>> callback) {
        if ("JSON".equals(dataFormat)) {
            Call<List<Account>> call = accountService.getAllAccountsJson();
            call.enqueue(callback);
        } else {
            Call<AccountList> call = accountService.getAllAccountsXml();
            call.enqueue(new Callback<AccountList>() {
                @Override
                public void onResponse(Call<AccountList> call, Response<AccountList> response) {
                    if (response.isSuccessful() && response.body() != null) {
                        List<Account> accounts = response.body().getAccounts();
                        callback.onResponse(null, Response.success(accounts));
                    }
                }

                @Override
                public void onFailure(Call<AccountList> call, Throwable t) {
                    callback.onFailure(null, t);
                }
            });
        }
    }

    /**
     * Fetches a specific account by ID.
     * 
     * @param id       The account ID
     * @param callback Callback to handle the account
     */
    public void getAccountById(Long id, Callback<Account> callback) {
        Call<Account> call = accountService.getAccountById(id);
        call.enqueue(callback);
    }

    /**
     * Adds a new account.
     * 
     * @param account  The account to add
     * @param callback Callback to handle the response
     */
    public void addAccount(Account account, Callback<Account> callback) {
        Call<Account> call = accountService.addAccount(account);
        call.enqueue(callback);
    }

    /**
     * Updates an existing account.
     * 
     * @param id       The account ID
     * @param account  The updated account data
     * @param callback Callback to handle the response
     */
    public void updateAccount(Long id, Account account, Callback<Account> callback) {
        Call<Account> call = accountService.updateAccount(id, account);
        call.enqueue(callback);
    }

    /**
     * Deletes an account.
     * 
     * @param id       The account ID
     * @param callback Callback to handle the response
     */
    public void deleteAccount(Long id, Callback<Void> callback) {
        Call<Void> call = accountService.deleteAccount(id);
        call.enqueue(callback);
    }
}
