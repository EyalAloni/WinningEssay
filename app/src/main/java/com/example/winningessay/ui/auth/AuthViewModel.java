package com.example.winningessay.ui.auth;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.winningessay.firebase.AuthManager;
import com.example.winningessay.model.User;
import com.google.firebase.auth.FirebaseUser;

public class AuthViewModel extends ViewModel{
    private final MutableLiveData<String> errorMessage = new MutableLiveData<>();
    public LiveData<String> getErrorMessage() {
        return errorMessage;
    }
    private final MutableLiveData<Boolean> shouldNavigateHome = new MutableLiveData<>(false);
    public LiveData<Boolean> getShouldNavigateHome() {
        return shouldNavigateHome;
    }
    private final MutableLiveData<Boolean> isLoading = new MutableLiveData<>(false);
    public LiveData<Boolean> getIsLoading() {
        return isLoading;
    }

    public void signUp(String name, String email, String password) {
        if (email == null || email.trim().isEmpty() || password == null || password.isEmpty()) {
            errorMessage.setValue("נא למלא אימייל וסיסמה");
            return;
        }
        if(Boolean.TRUE.equals(isLoading.getValue())) {
            return;
        }
        isLoading.setValue(true);
        AuthManager.signUp(email, password, new AuthManager.AuthCallback() {
            @Override
            public void onSuccess() {
                //User user = new User(name, email, password);
                // add user to DB with DatabaseManager
                // should check if async is ok, or completely remove "isLoading"
                isLoading.setValue(false);
                shouldNavigateHome.setValue(true);
            }

            @Override
            public void onError(String message) {
                isLoading.setValue(false);
                errorMessage.setValue(message);
            }
        });
    }

    public void login(String email, String password) {
        if (email == null || email.trim().isEmpty() || password == null || password.isEmpty()) {
            errorMessage.setValue("נא למלא אימייל וסיסמה");
            return;
        }
        if(Boolean.TRUE.equals(isLoading.getValue())) {
            return;
        }
        isLoading.setValue(true);
        AuthManager.login(email, password, new AuthManager.AuthCallback() {
            @Override
            public void onSuccess() {
                isLoading.setValue(false);
                shouldNavigateHome.setValue(true);
            }

            @Override
            public void onError(String message) {
                isLoading.setValue(false);
                errorMessage.setValue(message);
            }
        });
    }

    public void consumeShouldNavigateHome() {
        shouldNavigateHome.setValue(false);
    }

    public void consumeOnError() {
        errorMessage.setValue(null);
    }
}
