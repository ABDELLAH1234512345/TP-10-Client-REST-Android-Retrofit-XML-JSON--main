package com.halmaoui.accountclient.entities;

import org.simpleframework.xml.Element;
import org.simpleframework.xml.Root;
import javax.xml.bind.annotation.XmlElement;

/**
 * Represents a bank account in the system.
 * Author: Halmaoui Abdellah
 */
@Root(name = "item", strict = false)
public class Account {

    @Element(name = "id")
    private Long id;

    @Element(name = "solde")
    private double balance;

    @Element(name = "type")
    private String type;

    @Element(name = "dateCreation")
    private String createdAt;

    /**
     * Default constructor for serialization purposes.
     */
    public Account() {
    }

    /**
     * Constructs a new Account with specified details.
     * 
     * @param id        The unique identifier of the account
     * @param balance   The current balance of the account
     * @param type      The type of the account (e.g., COURANT, EPARGNE)
     * @param createdAt The creation date of the account
     */
    public Account(Long id, double balance, String type, String createdAt) {
        this.id = id;
        this.balance = balance;
        this.type = type;
        this.createdAt = createdAt;
    }

    /**
     * Gets the account ID.
     * 
     * @return The unique identifier
     */
    @XmlElement(name = "id")
    public Long getId() {
        return id;
    }

    /**
     * Sets the account ID.
     * 
     * @param id The unique identifier
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Gets the account balance.
     * 
     * @return The balance amount
     */
    @XmlElement(name = "solde")
    public double getBalance() {
        return balance;
    }

    /**
     * Sets the account balance.
     * 
     * @param balance The balance amount
     */
    public void setBalance(double balance) {
        this.balance = balance;
    }

    /**
     * Gets the account type.
     * 
     * @return The type string
     */
    @XmlElement(name = "type")
    public String getType() {
        return type;
    }

    /**
     * Sets the account type.
     * 
     * @param type The type string
     */
    public void setType(String type) {
        this.type = type;
    }

    /**
     * Gets the creation date.
     * 
     * @return The date string
     */
    @XmlElement(name = "dateCreation")
    public String getCreatedAt() {
        return createdAt;
    }

    /**
     * Sets the creation date.
     * 
     * @param createdAt The date string
     */
    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "Account{" +
                "id=" + id +
                ", balance=" + balance +
                ", type='" + type + "'" +
                ", createdAt='" + createdAt + "'" +
                '}';
    }
}
