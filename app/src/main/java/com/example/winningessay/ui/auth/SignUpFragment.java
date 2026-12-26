package com.example.winningessay.ui.auth;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.example.winningessay.R;
import com.example.winningessay.databinding.FragmentSignUpBinding;

public class SignUpFragment extends Fragment {

    private FragmentSignUpBinding binding;
    private AuthViewModel viewModel;

    public SignUpFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        binding = FragmentSignUpBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        viewModel = new ViewModelProvider(this).get(AuthViewModel.class);

        viewModel.getErrorMessage().observe(getViewLifecycleOwner(), message -> {
            if(message != null && !message.isEmpty()) {
                viewModel.consumeOnError();
                Toast.makeText(getContext(), message, Toast.LENGTH_LONG).show(); // change
            }
        });

        viewModel.getShouldNavigateHome().observe(getViewLifecycleOwner(), shouldNavigate -> {
            if(shouldNavigate) {
                viewModel.consumeShouldNavigateHome();
                Navigation.findNavController(view).navigate(R.id.action_signUpFragment_to_homeFragment);
            }
        });

        viewModel.getIsLoading().observe(getViewLifecycleOwner(), isLoading -> {
            binding.btnSignUp.setEnabled(!isLoading);
        });

        binding.btnSignUp.setOnClickListener(v -> {
            String input_name = binding.nameFieldSignUp.getText().toString();
            String input_email = binding.emailFieldSignUp.getText().toString();
            String input_password = binding.passwordFieldSignUp.getText().toString();
            viewModel.signUp(input_name, input_email, input_password);
        });

        binding.btnNavigateToLoginSignUp.setOnClickListener(v -> {
            Navigation.findNavController(view).navigate(R.id.action_signUpFragment_to_loginFragment);
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}