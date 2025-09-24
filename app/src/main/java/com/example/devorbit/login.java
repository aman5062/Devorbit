package com.example.devorbit;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.Query;
import com.google.firebase.database.ValueEventListener;

import java.util.Objects;

public class login extends AppCompatActivity {
    EditText emailInput, passwordInput;
    Button loginButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        SharedPreferences getSharedPreferences = getSharedPreferences("user",MODE_PRIVATE);
        String user = getSharedPreferences.getString("User","none");
        if(user.equals("active")){
            Intent intent = new Intent(login.this,MainActivity.class);
            startActivity(intent);
            finish();
        }
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        getWindow().setNavigationBarColor(getColor(R.color.theme_dark));
        getWindow().setStatusBarColor(getColor(R.color.theme_color));

        emailInput = findViewById(R.id.emailInput);
        passwordInput = findViewById(R.id.passwordInput);
        loginButton = findViewById(R.id.loginButton);

        loginButton.setOnClickListener(v -> {
            if (!ValidateEmail() | !ValidatePassword()) {
            } else {
                userCheck();
            }
        });
    }

    public Boolean ValidateEmail() {
        String val = emailInput.getText().toString();
        if (val.isEmpty()) {
            emailInput.setError("Email can't be empty");
            return false;
        } else {
            emailInput.setError(null);
            return true;
        }
    }

    public Boolean ValidatePassword() {
        String val = passwordInput.getText().toString();
        if (val.isEmpty()) {
            passwordInput.setError("Password can't be empty");
            return false;
        } else {
            passwordInput.setError(null);
            return true;
        }
    }

    public void userCheck() {
        String Email = emailInput.getText().toString().trim();
        String Password = passwordInput.getText().toString().trim();

        String encodedEmail = encodeEmail(Email);

        DatabaseReference reference = FirebaseDatabase.getInstance().getReference("users");
        Query checkUserDatabase = reference.child(encodedEmail);

        checkUserDatabase.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.exists()) {
                    String passwordFromDb = snapshot.child("password").getValue(String.class);
                    String Username = snapshot.child("name").getValue(String.class);

                    if (passwordFromDb != null && passwordFromDb.equals(Password)) {
                        SharedPreferences sharedPreferences = getSharedPreferences("user",MODE_PRIVATE);
                        SharedPreferences.Editor editor = sharedPreferences.edit();
                        editor.putString("Email",Email);
                        editor.putString("Username",Username);
                        editor.apply();
                        SharedPreferences.Editor editor2 = sharedPreferences.edit();
                        editor2.putString("User","active");
                        editor2.apply();
                        Intent intent = new Intent(login.this, MainActivity.class);
                        startActivity(intent);
                        finish();
                    } else {
                        passwordInput.setError("Invalid Credentials !!!");
                        passwordInput.requestFocus();
                    }
                } else {
                    emailInput.setError("Invalid Credentials !!!");
                    emailInput.requestFocus();
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
            }
        });
    }


    private String encodeEmail(String email) {
        return email.replace(".", ",");
    }


    public void signuppage(View view) {
        Intent intent = new Intent(login.this, signup.class);
        startActivity(intent);
    }
}
