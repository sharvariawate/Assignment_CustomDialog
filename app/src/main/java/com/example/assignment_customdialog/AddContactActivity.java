package com.example.assignment_customdialog;

import android.app.Dialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.DialogFragment;

import org.jetbrains.annotations.Nullable;

public class AddContactActivity extends DialogFragment {

    private EditText etName, etPhone;
    private OnContactAddedListener listener;


    public interface OnContactAddedListener {
        void onContactAdded(String name, String phone);
    }


    public void setListener(OnContactAddedListener listener) {
        this.listener = listener;
    }

    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {

        View view = LayoutInflater.from(getActivity())
                .inflate(R.layout.dialog_addcontact, null);

        etName = view.findViewById(R.id.etName);
        etPhone = view.findViewById(R.id.etPhone);
        Button btnSave = view.findViewById(R.id.btnSave);
        Button btnCancel = view.findViewById(R.id.btnCancel);

        Dialog dialog = new Dialog(getActivity());
        dialog.setContentView(view);


        btnSave.setOnClickListener(v -> {

            String name = etName.getText().toString().trim();
            String phone = etPhone.getText().toString().trim();


            if (TextUtils.isEmpty(name) || TextUtils.isEmpty(phone)) {
                Toast.makeText(getActivity(), "Fields cannot be empty", Toast.LENGTH_SHORT).show();
                return;
            }

            if (phone.length() < 10) {
                Toast.makeText(getActivity(), "Invalid phone number", Toast.LENGTH_SHORT).show();
                return;
            }

            // 🔁 Send data back using callback
            if (listener != null) {
                listener.onContactAdded(name, phone);
            }

            dismiss();
        });


        btnCancel.setOnClickListener(v -> dismiss());

        return dialog;
    }
}

