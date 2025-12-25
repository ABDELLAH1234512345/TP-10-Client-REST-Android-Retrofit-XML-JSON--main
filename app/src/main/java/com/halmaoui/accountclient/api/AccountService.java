package com.halmaoui.accountclient.api;

import com.halmaoui.accountclient.entities.Account;
import com.halmaoui.accountclient.entities.AccountList;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;

/**
 * Interface defining the API endpoints for account operations.
 * Author: Halmaoui Abdellah
 */
public interface AccountService {

    /**
     * Retrieves all accounts in JSON format.
     * 
     * @return A call returning a list of accounts
     */
    @GET("api/comptes")
    @Headers("Accept: application/json")
    Call<List<Account>> getAllAccountsJson();

    /**
     * Retrieves all accounts in XML format.
     * 
     * @return A call returning an AccountList wrapper
     */
    @GET("api/comptes")
    @Headers("Accept: application/xml")
    Call<AccountList> getAllAccountsXml();

    /**
     * Retrieves a single account by its ID.
     * 
     * @param id The account ID
     * @return A call returning the specified account
     */
    @GET("api/comptes/{id}")
    Call<Account> getAccountById(@Path("id") Long id);

    /**
     * Adds a new account to the system.
     * 
     * @param account The account to add
     * @return A call returning the added account
     */
    @POST("api/comptes")
    Call<Account> addAccount(@Body Account account);

    /**
     * Updates an existing account's information.
     * 
     * @param id      The ID of the account to update
     * @param account The updated account data
     * @return A call returning the updated account
     */
    @PUT("api/comptes/{id}")
    Call<Account> updateAccount(@Path("id") Long id, @Body Account account);

    /**
     * Deletes an account from the system.
     * 
     * @param id The ID of the account to delete
     * @return A call representing the completion of the deletion
     */
    @DELETE("api/comptes/{id}")
    Call<Void> deleteAccount(@Path("id") Long id);
}
