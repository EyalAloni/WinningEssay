package com.example.winningessay.ui.auth;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.winningessay.firebase.AuthManager;
import com.example.winningessay.model.User;

public class SignUpViewModel extends ViewModel{
    private final MutableLiveData<String> errorMessage = new MutableLiveData<>();
    public LiveData<String> getErrorMessage() {
        return errorMessage;
    }
    private final MutableLiveData<Boolean> isSignUpSuccess = new MutableLiveData<>();
    public LiveData<Boolean> getIsSignUpSuccess() {
        return isSignUpSuccess;
    }


    public void signUp(String name, String email, String password) {
        AuthManager.signUp(email, password, new AuthManager.AuthCallback() {
            @Override
            public void onSuccess() {
                User user = new User(name, email, password);
                // add user to DB
                isSignUpSuccess.setValue(true);

            }

            @Override
            public void onError(String message) {
                errorMessage.setValue(message);
            }
        });
    }
}
