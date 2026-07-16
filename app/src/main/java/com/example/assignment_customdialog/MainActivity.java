package com.example.assignment_customdialog;

import android.os.Bundle;import android.widget.Button;import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity

        implements AddContactActivity.OnContactAddedListener {

    private TextView tvContacts;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnAddContact = findViewById(R.id.btnAdd);
        tvContacts = findViewById(R.id.txtContact);

        btnAddContact.setOnClickListener(v -> {
            AddContactActivity dialog = new AddContactActivity();
            dialog.setListener(this); // 🔗 attach callback
            dialog.show(getSupportFragmentManager(), "AddContactDialog");
        });
    }
    @Override
    public void onContactAdded(String name, String phone) {
        String existing = tvContacts.getText().toString();

        String newContact = "\nName: " + name + "\nPhone: " + phone + "\n";

        tvContacts.setText(existing + newContact);
    }
}
