package com.example.winningessay.firebase;

import com.google.firebase.auth.FirebaseAuth;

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
                        String err = task.getException() != null
                                ? task.getException().getMessage()
                                : "שגיאה בהרשמה";
                        callback.onError(err);
                    }
                });
    }
}
