package unsia.kuliah.unsia_pb_uts;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class DashboardActivity extends AppCompatActivity {

    private String username;
    private String status;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        // Ambil data dari LoginActivity
        username = getIntent().getStringExtra("EXTRA_USERNAME");
        status = getIntent().getStringExtra("EXTRA_STATUS");

        if (username == null) username = "Member";
        if (status == null) status = "Member";

        // Tombol Logout kembali ke LoginActivity
        Button btnLogout = findViewById(R.id.btnLogout);
        btnLogout.setOnClickListener(v -> {
            Intent intent = new Intent(DashboardActivity.this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });

        // Setup Bottom Navigation
        BottomNavigationView bottomNav = findViewById(R.id.bottomNavigation);
        bottomNav.setOnItemSelectedListener(item -> {
            Fragment selectedFragment = null;
            int id = item.getItemId();

            if (id == R.id.nav_menu1) {
                selectedFragment = FragmentHome.newInstance(username, status);
            } else if (id == R.id.nav_menu2) {
                selectedFragment = new FragmentQuest();
            } else if (id == R.id.nav_menu3) {
                selectedFragment = FragmentProfile.newInstance(username, status);
            }

            if (selectedFragment != null) {
                getSupportFragmentManager().beginTransaction()
                        .replace(R.id.fragmentContainer, selectedFragment)
                        .commit();
            }
            return true;
        });

        // Tampilkan Menu HOME secara default saat pertama kali dibuka
        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragmentContainer, FragmentHome.newInstance(username, status))
                    .commit();
        }
    }
}
