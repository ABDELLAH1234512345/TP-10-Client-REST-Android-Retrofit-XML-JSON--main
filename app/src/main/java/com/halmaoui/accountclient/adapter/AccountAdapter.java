package com.halmaoui.accountclient.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.halmaoui.accountclient.R;
import com.halmaoui.accountclient.entities.Account;

import java.util.ArrayList;
import java.util.List;

/**
 * Adapter for displaying account items in a RecyclerView.
 * Author: Halmaoui Abdellah
 */
public class AccountAdapter extends RecyclerView.Adapter<AccountAdapter.AccountViewHolder> {

    /**
     * Interface for handling account deletion clicks.
     */
    public interface OnDeleteClickListener {
        void onDeleteClick(Account account);
    }

    /**
     * Interface for handling account update clicks.
     */
    public interface OnUpdateClickListener {
        void onUpdateClick(Account account);
    }

    private List<Account> accounts;
    private OnDeleteClickListener onDeleteClickListener;
    private OnUpdateClickListener onUpdateClickListener;

    /**
     * Constructor for AccountAdapter.
     * 
     * @param onDeleteClickListener Listener for delete actions
     * @param onUpdateClickListener Listener for update actions
     */
    public AccountAdapter(OnDeleteClickListener onDeleteClickListener, OnUpdateClickListener onUpdateClickListener) {
        this.accounts = new ArrayList<>();
        this.onDeleteClickListener = onDeleteClickListener;
        this.onUpdateClickListener = onUpdateClickListener;
    }

    @NonNull
    @Override
    public AccountViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_compte, parent, false);
        return new AccountViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AccountViewHolder holder, int position) {
        Account account = accounts.get(position);
        holder.bind(account);
    }

    @Override
    public int getItemCount() {
        return accounts.size();
    }

    /**
     * Updates the data displayed by the adapter.
     * 
     * @param newAccounts The new list of accounts
     */
    public void updateData(List<Account> newAccounts) {
        this.accounts.clear();
        this.accounts.addAll(newAccounts);
        notifyDataSetChanged();
    }

    /**
     * ViewHolder for account items.
     */
    class AccountViewHolder extends RecyclerView.ViewHolder {
        private TextView idTextView, balanceTextView, typeTextView, dateTextView;
        private View deleteButton, editButton;

        public AccountViewHolder(@NonNull View itemView) {
            super(itemView);
            idTextView = itemView.findViewById(R.id.tvId);
            balanceTextView = itemView.findViewById(R.id.tvSolde);
            typeTextView = itemView.findViewById(R.id.tvType);
            dateTextView = itemView.findViewById(R.id.tvDate);
            deleteButton = itemView.findViewById(R.id.btnDelete);
            editButton = itemView.findViewById(R.id.btnEdit);
        }

        /**
         * Binds account data to the view holder.
         * 
         * @param account The account object
         */
        public void bind(Account account) {
            if (account == null)
                return;

            idTextView.setText("ID: " + (account.getId() != null ? account.getId() : "N/A"));
            balanceTextView.setText(String.format("Balance: %.2f", account.getBalance()));
            typeTextView.setText("Type: " + (account.getType() != null ? account.getType() : "N/A"));
            dateTextView.setText("Date: " + (account.getCreatedAt() != null ? account.getCreatedAt() : "N/A"));

            deleteButton.setOnClickListener(v -> {
                if (onDeleteClickListener != null) {
                    onDeleteClickListener.onDeleteClick(account);
                }
            });
            editButton.setOnClickListener(v -> {
                if (onUpdateClickListener != null) {
                    onUpdateClickListener.onUpdateClick(account);
                }
            });
        }
    }
}
