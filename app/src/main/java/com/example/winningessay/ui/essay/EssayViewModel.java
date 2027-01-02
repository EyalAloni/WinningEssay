package com.example.winningessay.ui.essay;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class EssayViewModel extends ViewModel {
    private final MutableLiveData<String> essayPayload = new MutableLiveData<>();
    public LiveData<String> getEssayPayload() {
        return essayPayload;
    }

    public void loadEssayPayload(String essayId) {
        // גישה למסד באמצעות מודל מתאים, עדכון שessayPayload
    }
}
