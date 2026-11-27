package com.example.reactionreflexmaster.screens.home;

import androidx.lifecycle.ViewModelProvider;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.example.reactionreflexmaster.R;
import com.example.reactionreflexmaster.core.BaseFragment;
import com.example.reactionreflexmaster.screens.home.HomeViewModel;

public class HomeFragment extends BaseFragment<HomeViewModel> {

    public static com.example.reactionreflexmaster.screens.home.HomeFragment newInstance() {
        return new com.example.reactionreflexmaster.screens.home.HomeFragment();
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_login, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view ,@Nullable Bundle savedInstanceState) {
        super.onViewCreated(view ,savedInstanceState);
        viewModel = getViewModel(HomeViewModel.class);
        // TODO: Use the ViewModel
    }

    @NonNull
    @Override
    protected String getTitle() {
        return "";
    }

    @Override
    protected boolean shouldShowBackButton() {
        return false;
    }
}