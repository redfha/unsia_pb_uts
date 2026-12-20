package unsia.kuliah.unsia_pb_uts;

import android.os.Bundle;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
public class RegisterActivity extends AppCompatActivity {

    private EditText etRegUsername, etRegPassword;
    private ImageView ivRegTogglePassword;
    private Spinner spRegStatus;
    private Button btnRegister, btnRegReset;
    private TextView tvToLogin;

    private boolean isPasswordVisible = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        // Inisialisasi View
        etRegUsername = findViewById(R.id.etRegUsername);
        etRegPassword = findViewById(R.id.etRegPassword);
        ivRegTogglePassword = findViewById(R.id.ivRegTogglePassword);
        spRegStatus = findViewById(R.id.spRegStatus);
        btnRegister = findViewById(R.id.btnRegister);
        btnRegReset = findViewById(R.id.btnRegReset);
        tvToLogin = findViewById(R.id.tvToLogin);

        // Setup Spinner Status (Admin atau Mbmer)
        String[] statusList = {"Pilih status", "Admin", "Member"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                statusList
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spRegStatus.setAdapter(adapter);

        // Fitur Show/Hide Password
        ivRegTogglePassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (isPasswordVisible) {
                    etRegPassword.setTransformationMethod(PasswordTransformationMethod.getInstance());
                    isPasswordVisible = false;
                } else {
                    etRegPassword.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                    isPasswordVisible = true;
                }
                etRegPassword.setSelection(etRegPassword.getText().length());
            }
        });

        // Tombol Register
        btnRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(RegisterActivity.this, "Tidak terjadi apa-apa ", Toast.LENGTH_SHORT).show();
            }
        });

        // Tombol Reset
        btnRegReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                etRegUsername.setText("");
                etRegPassword.setText("");
                spRegStatus.setSelection(0);
                etRegUsername.requestFocus();
                Toast.makeText(RegisterActivity.this, "Form register direset", Toast.LENGTH_SHORT).show();
            }
        });

        // Link "Masuk disini" untuk kembali ke LoginActivity
        tvToLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}
