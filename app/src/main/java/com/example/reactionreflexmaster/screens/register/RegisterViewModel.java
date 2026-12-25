package com.example.reactionreflexmaster.screens.register;

import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.reactionreflexmaster.core.BaseViewModel;
import com.example.reactionreflexmaster.models.User;
import com.example.reactionreflexmaster.services.ICrudService;

public class RegisterViewModel extends BaseViewModel {
    // TODO: Implement the ViewModel

    private final MutableLiveData<User> _registerSuccess = new MutableLiveData<>();

    /**
     * Gets the LiveData for successful login events.
     *
     * @return the LiveData containing the logged-in user
     */
    public LiveData<User> getRegisterSuccess() {
        return _registerSuccess;
    }

    /**
     * Attempts to log in a user with the provided email and password.
     *
     * @param email    the user's email address
     * @param password the user's password
     */
    public void registerUser(String email, String password, String username) {
        String id = databaseService.getUserService().generateId();
        User user = new User(id, email, password, username, false);
        databaseService.getUserService().create(user, new ICrudService.DatabaseCallback<Void>() {
            @Override
            public void onCompleted(Void object) {
                _registerSuccess.postValue(user);
            }

            @Override
            public void onFailed(Exception e) {
                postError("ahhhhhhhhh!");
            }
        });
    }
}