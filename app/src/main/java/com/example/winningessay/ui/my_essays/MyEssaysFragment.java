package com.example.winningessay.ui.my_essays;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.winningessay.R;
import com.example.winningessay.databinding.FragmentMyEssaysBinding;
import com.example.winningessay.model.EssayItem;

import java.util.ArrayList;

public class MyEssaysFragment extends Fragment {

    private FragmentMyEssaysBinding binding;
    private MyEssaysViewModel viewModel;

    public MyEssaysFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        binding = FragmentMyEssaysBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        viewModel = new ViewModelProvider(this).get(MyEssaysViewModel.class);

        MyEssaysAdapter adapter = new MyEssaysAdapter(new ArrayList<>(), item -> {
            navigateMyEssaysToEssay(item);
        });

        binding.recyclerViewMyEssays.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.recyclerViewMyEssays.setAdapter(adapter);

        // האזנה לנתונים מה-ViewModel ועדכון ה-Adapter כשהם מגיעים
        viewModel.getEssays().observe(getViewLifecycleOwner(), essayItems -> {
            adapter.setEssayItems(essayItems);
        });

        // בקשת טעינת הנתונים
        viewModel.loadEssays();
    }

    public void navigateMyEssaysToEssay(EssayItem item) {
        Bundle bundle = new Bundle();
        bundle.putString("essayId", item.getEssayId());
        if(getView() == null) return;
        Navigation.findNavController(getView()).navigate(R.id.action_myEssaysFragment_to_essayFragment, bundle);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}