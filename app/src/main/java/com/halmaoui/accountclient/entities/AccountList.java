package com.halmaoui.accountclient.entities;

import org.simpleframework.xml.ElementList;
import org.simpleframework.xml.Root;
import java.util.List;

/**
 * Wrapper class for a list of accounts, used for XML serialization.
 * Author: Halmaoui Abdellah
 */
@Root(name = "List", strict = false)
public class AccountList {

    @ElementList(inline = true, entry = "item")
    private List<Account> accounts;

    /**
     * Gets the list of accounts.
     * 
     * @return The list of accounts
     */
    public List<Account> getAccounts() {
        return accounts;
    }

    /**
     * Sets the list of accounts.
     * 
     * @param accounts The list of accounts to set
     */
    public void setAccounts(List<Account> accounts) {
        this.accounts = accounts;
    }
}
