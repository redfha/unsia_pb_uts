package unsia.kuliah.unsia_pb_uts;

import android.content.Intent;
import android.os.Bundle;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    private static final String TAG = LoginActivity.class.getSimpleName();

    private EditText etUsername, etPassword;
    private ImageView ivTogglePassword;
    private Spinner spStatus;
    private Button btnLogin, btnReset;
    private TextView tvToRegister;

    private boolean isPasswordVisible = false;

    // User dan password hardcoded
    private static final String ADMIN_USER = "admin";
    private static final String ADMIN_PASS = "elderdragon";
    private static final String HUNTER_USER = "hunter";
    private static final String HUNTER_PASS = "rathian";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // Inisialisasi View
        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        ivTogglePassword = findViewById(R.id.ivTogglePassword);
        spStatus = findViewById(R.id.spStatus);
        btnLogin = findViewById(R.id.btnLogin);
        btnReset = findViewById(R.id.btnReset);
        tvToRegister = findViewById(R.id.tvToRegister);

        // Setup isi Spinner Status (Status Admin / Member)
        String[] statusList = {"Pilih status", "Admin", "Member"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                statusList
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spStatus.setAdapter(adapter);

        // Fitur Show/Hide Password
        ivTogglePassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (isPasswordVisible) {
                    etPassword.setTransformationMethod(PasswordTransformationMethod.getInstance());
                    isPasswordVisible = false;
                } else {
                    etPassword.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                    isPasswordVisible = true;
                }
                etPassword.setSelection(etPassword.getText().length());
            }
        });

        // Aksi Tombol Login
        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prosesLogin();
            }
        });

        // Aksi Tombol Reset
        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                etUsername.setText("");
                etPassword.setText("");
                spStatus.setSelection(0);
                etUsername.requestFocus();
                Toast.makeText(LoginActivity.this, "Form telah direset", Toast.LENGTH_SHORT).show();
            }
        });

        // Aksi Link "Buat disini" menuju RegisterActivity
        tvToRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                 Intent intent = new Intent(LoginActivity.this, RegisterActivity.class);
                 startActivity(intent);
            }
        });
    }

    private void prosesLogin() {
        String username = etUsername.getText().toString().trim();
        String password = etPassword.getText().toString().trim();
        String status = spStatus.getSelectedItem().toString();

        // Validasi input kosong
        if (username.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Username dan password wajib diisi!", Toast.LENGTH_SHORT).show();
            return;
        }

        if (status.equals("Pilih status")) {
            Toast.makeText(this, "Silakan pilih status (Admin/Member)!", Toast.LENGTH_SHORT).show();
            return;
        }

        // Validasi user dan password sesuai status
        boolean isLoginValid = false;
        if (status.equals("Admin") && username.equals(ADMIN_USER) && password.equals(ADMIN_PASS)) {
            isLoginValid = true;
        } else if (status.equals("Member") && username.equals(HUNTER_USER) && password.equals(HUNTER_PASS)) {
            isLoginValid = true;
        }

        if (isLoginValid) {
            Toast.makeText(this, "Login Berhasil! Selamat datang, " + username + " (" + status + ")", Toast.LENGTH_LONG).show();
             Intent intent = new Intent(LoginActivity.this, DashboardActivity.class);
             intent.putExtra("EXTRA_USERNAME", username);
             intent.putExtra("EXTRA_STATUS", status);
             startActivity(intent);
             finish();
        } else {
            Log.d(TAG, "Login gagal untuk: " + username);
            Toast.makeText(this, "Username, password, atau status tidak cocok!", Toast.LENGTH_SHORT).show();
        }
    }
}
