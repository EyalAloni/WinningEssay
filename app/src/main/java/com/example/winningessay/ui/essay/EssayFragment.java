package com.example.winningessay.ui.essay;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.winningessay.databinding.FragmentEssayBinding;
import com.example.winningessay.ui.auth.AuthViewModel;

public class EssayFragment extends Fragment {

    private FragmentEssayBinding binding;
    private EssayViewModel viewModel;

    public EssayFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        binding = FragmentEssayBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        viewModel = new ViewModelProvider(this).get(EssayViewModel.class);

        if (getArguments() != null) {
            String essayId = getArguments().getString("essayId");
            if (essayId != null) {
                viewModel.loadEssayPayload(essayId);
            }
        }

        // האזנה לתוכן המלא כשהוא חוזר מה-Repository
        viewModel.getEssayPayload().observe(getViewLifecycleOwner(), payload -> {
            // הצגת התוכן במסך (למשל: binding.tvEssayContent.setText(payload);)
        });

    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}