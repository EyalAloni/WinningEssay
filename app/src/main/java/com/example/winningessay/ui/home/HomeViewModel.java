package com.example.winningessay.ui.home;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.winningessay.firebase.AuthManager;
import com.google.firebase.auth.FirebaseUser;

public class HomeViewModel extends ViewModel {

    private final MutableLiveData<Boolean> shouldSendToLogin = new MutableLiveData<>(false);
    public LiveData<Boolean> getShouldSendToLogin() {
        return shouldSendToLogin;
    }
//    public void navigator() {
//        if(!AuthManager.isUserLoggedIn()) {
//            shouldSendToLogin.setValue(true);
//        }
//  }

//   public void consumeShouldSendToLogin() {
//        shouldSendToLogin.setValue(false);
//  }

    public void signOut() {
        AuthManager.signOut();
    }

}
