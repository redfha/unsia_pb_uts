package unsia.kuliah.unsia_pb_uts;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class FragmentProfile extends Fragment {

    private String username = "Member";
    private String status = "Member";

    public static FragmentProfile newInstance(String username, String status) {
        FragmentProfile fragment = new FragmentProfile();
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
        View view = inflater.inflate(R.layout.fragment_profile, container, false);
        TextView tvProfileName = view.findViewById(R.id.tvProfileName);
        TextView tvProfileStatus = view.findViewById(R.id.tvProfileStatus);

        tvProfileName.setText(username);
        tvProfileStatus.setText("Status: " + status);
        return view;
    }
}