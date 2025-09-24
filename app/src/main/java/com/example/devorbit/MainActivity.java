package com.example.devorbit;

import android.app.Dialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class MainActivity extends AppCompatActivity {
    TextView username, Days_left;
    ProgressBar progressBar;
    ImageView menu_icon;
    Dialog dialog,dialog_logout_box;
    String Username = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        getWindow().setNavigationBarColor(getColor(R.color.theme_dark));
        getWindow().setStatusBarColor(getColor(R.color.theme_dark));

        SharedPreferences getSharedPreferences = getSharedPreferences("user", MODE_PRIVATE);
        String user = getSharedPreferences.getString("Username", "none");
        Username = user.split(" ")[0];
        user = user.split(" ")[0] + ",";  // Extract first name
        username = findViewById(R.id.username);
        username.setText(user);
        Days_left = findViewById(R.id.Days_left);
        progressBar = findViewById(R.id.progressbar);
        menu_icon = findViewById(R.id.menu_icon);

        menu_icon.setOnClickListener(new View.OnClickListener() {
            TextView hUser,logout,java;
            LinearLayout cancel_box;
            ImageView close;
            @Override
            public void onClick(View v) {
                dialog = new Dialog(MainActivity.this);
                dialog.setContentView(R.layout.menu_dialog);
                dialog.setCancelable(true);
                dialog.getWindow().setLayout(WindowManager.LayoutParams.MATCH_PARENT,WindowManager.LayoutParams.MATCH_PARENT);
                dialog.getWindow().getAttributes().windowAnimations = androidx.appcompat.R.style.Base_DialogWindowTitle_AppCompat;
                dialog.getWindow().setBackgroundDrawableResource(android.R.drawable.screen_background_light_transparent);
                dialog.show();
                hUser = dialog.findViewById(R.id.hUser);
                close = dialog.findViewById(R.id.close);
                cancel_box = dialog.findViewById(R.id.cancel_box);
                logout = dialog.findViewById(R.id.logout);
                java = dialog.findViewById(R.id.java);
                java.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent intent = new Intent(MainActivity.this, videos.class);
                        startActivity(intent);
                    }
                });

                logout.setOnClickListener(new View.OnClickListener() {
                    Button yes,no;
                    @Override
                    public void onClick(View v) {
                        dialog_logout_box = new Dialog(MainActivity.this);
                        dialog_logout_box.setContentView(R.layout.logout_box);
                        dialog_logout_box.setCancelable(true);
                        dialog_logout_box.getWindow().setLayout(WindowManager.LayoutParams.MATCH_PARENT,WindowManager.LayoutParams.MATCH_PARENT);
                        dialog_logout_box.getWindow().getAttributes().windowAnimations = androidx.appcompat.R.style.Base_DialogWindowTitle_AppCompat;
                        dialog_logout_box.getWindow().setBackgroundDrawableResource(android.R.drawable.screen_background_light_transparent);
                        dialog_logout_box.show();

                        yes = dialog_logout_box.findViewById(R.id.yes);
                        no = dialog_logout_box.findViewById(R.id.no);

                        no.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                dialog_logout_box.dismiss();
                            }
                        });
                        yes.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                SharedPreferences sharedPreferences = getSharedPreferences("user",MODE_PRIVATE);
                                SharedPreferences.Editor editor = sharedPreferences.edit();
                                editor.putString("User","none");
                                editor.apply();
                                Intent intent = new Intent(MainActivity.this,login.class);
                                startActivity(intent);
                                dialog_logout_box.dismiss();
                                dialog.dismiss();
                                finish();
                            }
                        });
                    }
                });

                close.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        dialog.dismiss();
                    }
                });
                cancel_box.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        dialog.dismiss();
                    }
                });
                hUser.setText("Hello "+Username);
            }
        });

        LocalDate currentDate = LocalDate.now();
        LocalDate targetDate = LocalDate.of(currentDate.getYear(), 6, 10);
        if (currentDate.isAfter(targetDate)) {
            targetDate = targetDate.plusYears(1);
        }
        long daysLeft = ChronoUnit.DAYS.between(currentDate, targetDate);
        Days_left.setText(daysLeft + " Days Left");
        int percentage = (int) ((double) (160 - daysLeft) / 160 * 100);
        progressBar.setProgress(100-percentage);
    }
}
