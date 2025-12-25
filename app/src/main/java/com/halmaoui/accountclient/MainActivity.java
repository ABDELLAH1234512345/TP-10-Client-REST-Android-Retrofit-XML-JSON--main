package com.halmaoui.accountclient;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.halmaoui.accountclient.adapter.AccountAdapter;
import com.halmaoui.accountclient.entities.Account;
import com.halmaoui.accountclient.repository.AccountRepository;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Main Activity of the application, managing the account list display and user
 * interactions.
 * Author: Halmaoui Abdellah
 */
public class MainActivity extends AppCompatActivity
        implements AccountAdapter.OnDeleteClickListener, AccountAdapter.OnUpdateClickListener {
    private RecyclerView accountsRecyclerView;
    private AccountAdapter accountAdapter;
    private RadioGroup serializationFormatGroup;
    private FloatingActionButton addAccountButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initializeViews();
        configureRecyclerView();
        configureFormatSelection();
        configureAddButton();

        refreshAccountData("JSON");
    }

    private void initializeViews() {
        accountsRecyclerView = findViewById(R.id.recyclerView);
        serializationFormatGroup = findViewById(R.id.formatGroup);
        addAccountButton = findViewById(R.id.fabAdd);
    }

    private void configureRecyclerView() {
        accountsRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        accountAdapter = new AccountAdapter(this, this);
        accountsRecyclerView.setAdapter(accountAdapter);
    }

    private void configureFormatSelection() {
        serializationFormatGroup.setOnCheckedChangeListener((group, checkedId) -> {
            String format = checkedId == R.id.radioJson ? "JSON" : "XML";
            refreshAccountData(format);
        });
    }

    private void configureAddButton() {
        addAccountButton.setOnClickListener(v -> displayAddAccountDialog());
    }

    private void displayAddAccountDialog() {
        AlertDialog.Builder dialogBuilder = new AlertDialog.Builder(MainActivity.this);
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_add_compte, null);

        EditText balanceInput = dialogView.findViewById(R.id.etSolde);
        RadioGroup accountTypeGroup = dialogView.findViewById(R.id.typeGroup);

        dialogBuilder.setView(dialogView)
                .setTitle("Add New Account")
                .setPositiveButton("Add", (dialog, which) -> {
                    String balanceStr = balanceInput.getText().toString();
                    String accountType = accountTypeGroup.getCheckedRadioButtonId() == R.id.radioCourant
                            ? "COURANT"
                            : "EPARGNE";

                    String currentDate = fetchCurrentDate();
                    Account newAccount = new Account(null, Double.parseDouble(balanceStr), accountType, currentDate);
                    performAddAccount(newAccount);
                })
                .setNegativeButton("Cancel", null);

        dialogBuilder.create().show();
    }

    private String fetchCurrentDate() {
        Calendar calendar = Calendar.getInstance();
        SimpleDateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        return dateFormatter.format(calendar.getTime());
    }

    private void performAddAccount(Account account) {
        AccountRepository repository = new AccountRepository("JSON");
        repository.addAccount(account, new Callback<Account>() {
            @Override
            public void onResponse(Call<Account> call, Response<Account> response) {
                if (response.isSuccessful()) {
                    displayToast("Account successfully added");
                    refreshAccountData("JSON");
                }
            }

            @Override
            public void onFailure(Call<Account> call, Throwable t) {
                displayToast("Error adding account");
            }
        });
    }

    private void refreshAccountData(String format) {
        AccountRepository repository = new AccountRepository(format);
        repository.getAllAccounts(new Callback<List<Account>>() {
            @Override
            public void onResponse(Call<List<Account>> call, Response<List<Account>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<Account> accounts = response.body();
                    runOnUiThread(() -> accountAdapter.updateData(accounts));
                }
            }

            @Override
            public void onFailure(Call<List<Account>> call, Throwable t) {
                displayToast("Data fetch error: " + t.getMessage());
            }
        });
    }

    @Override
    public void onUpdateClick(Account account) {
        displayUpdateAccountDialog(account);
    }

    private void displayUpdateAccountDialog(Account account) {
        AlertDialog.Builder dialogBuilder = new AlertDialog.Builder(MainActivity.this);
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_add_compte, null);

        EditText balanceInput = dialogView.findViewById(R.id.etSolde);
        RadioGroup accountTypeGroup = dialogView.findViewById(R.id.typeGroup);

        balanceInput.setText(String.valueOf(account.getBalance()));
        if ("COURANT".equalsIgnoreCase(account.getType())) {
            accountTypeGroup.check(R.id.radioCourant);
        } else if ("EPARGNE".equalsIgnoreCase(account.getType())) {
            accountTypeGroup.check(R.id.radioEpargne);
        }

        dialogBuilder.setView(dialogView)
                .setTitle("Modify Account")
                .setPositiveButton("Update", (dialog, which) -> {
                    String balanceStr = balanceInput.getText().toString();
                    String accountType = accountTypeGroup.getCheckedRadioButtonId() == R.id.radioCourant
                            ? "COURANT"
                            : "EPARGNE";
                    account.setBalance(Double.parseDouble(balanceStr));
                    account.setType(accountType);
                    performUpdateAccount(account);
                })
                .setNegativeButton("Cancel", null);

        dialogBuilder.create().show();
    }

    private void performUpdateAccount(Account account) {
        AccountRepository repository = new AccountRepository("JSON");
        repository.updateAccount(account.getId(), account, new Callback<Account>() {
            @Override
            public void onResponse(Call<Account> call, Response<Account> response) {
                if (response.isSuccessful()) {
                    displayToast("Account successfully modified");
                    refreshAccountData("JSON");
                }
            }

            @Override
            public void onFailure(Call<Account> call, Throwable t) {
                displayToast("Error updating account");
            }
        });
    }

    @Override
    public void onDeleteClick(Account account) {
        displayDeleteConfirmation(account);
    }

    private void displayDeleteConfirmation(Account account) {
        new AlertDialog.Builder(this)
                .setTitle("Confirm Deletion")
                .setMessage("Are you sure you want to delete this account?")
                .setPositiveButton("Yes", (dialog, which) -> performDeleteAccount(account))
                .setNegativeButton("No", null)
                .show();
    }

    private void performDeleteAccount(Account account) {
        AccountRepository repository = new AccountRepository("JSON");
        repository.deleteAccount(account.getId(), new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (response.isSuccessful()) {
                    displayToast("Account deleted");
                    refreshAccountData("JSON");
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                displayToast("Error deleting account");
            }
        });
    }

    private void displayToast(String message) {
        runOnUiThread(() -> Toast.makeText(MainActivity.this, message, Toast.LENGTH_LONG).show());
    }
}