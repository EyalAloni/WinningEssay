package com.example.winningessay.ui.my_essays;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.winningessay.model.EssayItem;

import java.util.List;

public class MyEssaysViewModel extends ViewModel {
    private final MutableLiveData<List<EssayItem>> essays = new MutableLiveData<>();
    public LiveData<List<EssayItem>> getEssays() {
        return essays;
    }

    public void loadEssays() {
        // טעינת הנתונים מה-Repository ועדכון
        // essays.setValue(fetchedList);
    }

    public String getEssayPayload(String essayId) {
        // שליפת התוכן של החיבור, או שצריך לעשות את זה בEssayFragment - המסך שאליו עוברים
        return null;
    }
}
