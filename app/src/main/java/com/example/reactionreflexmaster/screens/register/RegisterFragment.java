package com.example.reactionreflexmaster.screens.register;

import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;

import com.example.reactionreflexmaster.R;
import com.example.reactionreflexmaster.core.BaseFragment;
import com.example.reactionreflexmaster.models.User;
import com.example.reactionreflexmaster.screens.home.HomeFragment;
import com.example.reactionreflexmaster.screens.login.LoginFragment;
import com.example.reactionreflexmaster.screens.register.RegisterViewModel;
import com.example.reactionreflexmaster.utils.Validator;


public class RegisterFragment extends BaseFragment<RegisterViewModel> {

    EditText etEmail,etPassword,etUsername;

    Button btnRegister;

    public static RegisterFragment newInstance() {
        return new RegisterFragment();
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
        etEmail = view.findViewById(R.id.etRegEmail);
        etUsername = view.findViewById(R.id.etRegUsername);
        etPassword = view.findViewById(R.id.etRegPassword);
        btnRegister = view.findViewById(R.id.btnRegister);

        btnRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                registerUser();
            }
        });
        viewModel.getRegisterSuccess().observe(getViewLifecycleOwner(),new Observer<User>(){
            @Override
            public void onChanged(User user){
                navigationHost.navigateTo(HomeFragment.newInstance(),false);
            }
        });
    }

    @NonNull
    @Override
    protected String getTitle() {
        return "Register";
    }


    private void registerUser() {
        String email = etEmail.getText().toString();
        String password = etPassword.getText().toString();
        String username = etUsername.getText().toString();
        if (!checkInput(email, password, username)) {
            Log.w(TAG, "Register input invalid");
            return;
        }
        Log.d(TAG, "Registering user");
        viewModel.registerUser(email, password, username);
    }


    private boolean checkInput(String email, String password, String username) {
        if (!Validator.isEmailValid(email)) {
            etEmail.setError("Invalid email address");
            etEmail.requestFocus();
            return false;
        }
        if (!Validator.isPasswordValid(password)) {
            etPassword.setError("Password must be at least 6 characters long");
            etPassword.requestFocus();
            return false;
        }
        if (!Validator.isNameValid(username)) {
            etUsername.setError("First name must be at least 3 characters long");
            etUsername.requestFocus();
            return false;
        }
        return true;
    }


}