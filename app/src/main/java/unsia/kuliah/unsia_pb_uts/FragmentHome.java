package unsia.kuliah.unsia_pb_uts;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class FragmentHome extends Fragment {

    private String username = "Member";
    private String status = "Member";

    public static FragmentHome newInstance(String username, String status) {
        FragmentHome fragment = new FragmentHome();
        Bundle args = new Bundle();
        args.putString("USERNAME", username);
        args.putString("STATUS", status);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            username = getArguments().getString("USERNAME", "Member");
            status = getArguments().getString("STATUS", "Member");
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        TextView tvWelcomeName = view.findViewById(R.id.tvWelcomeName);
        TextView tvSubGreeting = view.findViewById(R.id.tvSubGreeting);
        TextView tvStatusRole = view.findViewById(R.id.tvStatusRole);
        TextView tvAccessBadge = view.findViewById(R.id.tvAccessBadge);
        TextView tvSummaryTitle = view.findViewById(R.id.tvSummaryTitle);
        TextView tvSummaryContent = view.findViewById(R.id.tvSummaryContent);
        TextView tvGridTitle = view.findViewById(R.id.tvGridTitle);
        TextView tvFitur1 = view.findViewById(R.id.tvFitur1);
        TextView tvFitur2 = view.findViewById(R.id.tvFitur2);
        TextView tvFitur3 = view.findViewById(R.id.tvFitur3);
        TextView tvFitur4 = view.findViewById(R.id.tvFitur4);
        TextView tvFitur5 = view.findViewById(R.id.tvFitur5);
        TextView tvFitur6 = view.findViewById(R.id.tvFitur6);
        TextView tvNoteTitle = view.findViewById(R.id.tvNoteTitle);
        TextView tvNoteContent = view.findViewById(R.id.tvNoteContent);

        tvStatusRole.setText(status);

        if (status.equalsIgnoreCase("Admin")) {
            // Tampilan Admin
            tvWelcomeName.setText("Eksekutif Guild");
            tvSubGreeting.setText("Anda berhasil login");
            tvAccessBadge.setText("Akses Penuh");
            tvAccessBadge.setBackgroundResource(R.drawable.bg_badge_admin);
            tvSummaryTitle.setText("Ringkasan Guild");
            tvSummaryContent.setText("1,420 Total Hunter | 18 Pending Verifikasi | 2 Event Quest Aktif");
            tvGridTitle.setText("Fitur yang tersedia");

            tvFitur1.setText("Kelola Hunter");
            tvFitur2.setText("Verifikasi Hunter");
            tvFitur3.setText("Distribusi GP");
            tvFitur4.setText("Event Quest");
            tvFitur5.setText("Laporan Guild");
            tvFitur6.setText("Pengaturan App");

            tvNoteTitle.setText("Catatan untuk Member");
            tvNoteContent.setText("Beberapa fitur tidak dapat diakses oleh Member. Hubungi Admin untuk informasi lebih lanjut.");
        } else {
            // Tampilan User/Member
            tvWelcomeName.setText(username);
            tvSubGreeting.setText("Hunter Rank: HR 80");
            tvAccessBadge.setText("Akses Terbatas");
            tvAccessBadge.setBackgroundResource(R.drawable.bg_badge_user);
            tvSummaryTitle.setText("Statistik Karakter");
            tvSummaryContent.setText("HR 80 | 142 Hunt Selesai | 128 Jam Main | 12,450 Guild Points (GP)");
            tvGridTitle.setText("Fitur Hunter");

            tvFitur1.setText("Kartu Hunter");
            tvFitur2.setText("Statistik Karakter");
            tvFitur3.setText("Quest & Berburu");
            tvFitur4.setText("Hadiah Guild");
            tvFitur5.setText("Senjata & Armor");
            tvFitur6.setText("Bantuan Guild");

            tvNoteTitle.setText("Catatan Member");
            tvNoteContent.setText("Selesaikan Event Quest untuk mengumpulkan Guild Point (GP) dan tukarkan hadiah.");
        }

        // Listener klik kartu fitur
        setCardClick(view.findViewById(R.id.cardFitur1), tvFitur1.getText().toString());
        setCardClick(view.findViewById(R.id.cardFitur2), tvFitur2.getText().toString());
        setCardClick(view.findViewById(R.id.cardFitur3), tvFitur3.getText().toString());
        setCardClick(view.findViewById(R.id.cardFitur4), tvFitur4.getText().toString());
        setCardClick(view.findViewById(R.id.cardFitur5), tvFitur5.getText().toString());
        setCardClick(view.findViewById(R.id.cardFitur6), tvFitur6.getText().toString());

        return view;
    }

    private void setCardClick(View card, String featureName) {
        card.setOnClickListener(v ->
                Toast.makeText(getContext(), "Membuka fitur: " + featureName, Toast.LENGTH_SHORT).show()
        );
    }
}
