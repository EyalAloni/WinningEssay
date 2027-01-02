package com.example.winningessay.firebase;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class AuthManager {
    public static FirebaseAuth refAuth = FirebaseAuth.getInstance();

    public interface AuthCallback {
        void onSuccess();
        void onError(String message);
    }

    public static void signUp(String email, String password, AuthCallback callback) {
        refAuth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        callback.onSuccess();
                    } else {
                        String err = task.getException() != null ? task.getException().getMessage() : "שגיאה בהרשמה";
                        callback.onError(err);
                    }
                });
    }

    public static void login(String email, String password, AuthCallback callback) {
        refAuth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(task -> {
                        if (task.isSuccessful()) {
                            callback.onSuccess();
                        } else {
                            String err = task.getException() != null ? task.getException().getMessage() : "שגיאה בכניסה";
                            callback.onError(err);
                        }
                });
    }

    public static boolean isUserLoggedIn() {
        return refAuth.getCurrentUser() != null;
    }

    public static void signOut() {
        refAuth.signOut();
    }
}
