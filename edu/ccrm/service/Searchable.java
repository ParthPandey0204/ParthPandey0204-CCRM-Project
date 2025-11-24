package edu.ccrm.service;

import java.util.List;
import java.util.function.Predicate;

public interface Searchable<T> {
    List<T> search(Predicate<T> criteria);
    List<T> findByName(String name);
    
    // Default method for common search functionality
    default List<T> searchActive() {
        return search(entity -> {
            // This will be overridden by implementing classes
            return true;
        });
    }
}