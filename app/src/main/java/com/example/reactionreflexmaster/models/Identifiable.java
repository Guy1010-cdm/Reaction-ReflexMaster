package com.example.reactionreflexmaster.models;



/// An object with a unique ID.
/// Every database entity implements it, so the generic services and adapters can find items by ID.
public interface Identifiable {
    /// @return the unique ID of this object
    String getId();
}