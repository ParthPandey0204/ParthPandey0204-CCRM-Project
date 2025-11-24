package edu.ccrm.service;

import java.io.IOException;
import java.util.List;

public interface Persistable<T> {
    void save(T entity) throws IOException;
    void saveAll(List<T> entities) throws IOException;
    T findById(String id);
    List<T> findAll();
    void deleteById(String id);
    boolean exists(String id);
    
    // Default method example (Diamond problem resolution)
    default void backup() throws IOException {
        System.out.println("Creating backup for " + getClass().getSimpleName());
    }
}