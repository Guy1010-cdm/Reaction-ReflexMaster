package com.example.reactionreflexmaster.screens.register;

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
import com.example.reactionreflexmaster.screens.register.RegisterViewModel;


public class RegisterFragment extends BaseFragment<RegisterViewModel> {

    public static com.example.reactionreflexmaster.screens.register.RegisterFragment newInstance(){
        return new com.example.reactionreflexmaster.screens.register.RegisterFragment();
    }


    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_register, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view ,@Nullable Bundle savedInstanceState) {
        super.onViewCreated(view ,savedInstanceState);
        viewModel = getViewModel(RegisterViewModel.class);
        // TODO: Use the ViewModel
    }

    @NonNull
    @Override
    protected String getTitle() {
        return "";
    }


}