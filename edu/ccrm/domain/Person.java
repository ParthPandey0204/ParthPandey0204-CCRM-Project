package edu.ccrm.domain;

import java.time.LocalDate;
import java.util.Objects;

public abstract class Person {
    protected String id;
    protected String fullName;
    protected String email;
    protected LocalDate registrationDate;
    protected boolean isActive;
    
    // Static nested class for Name (immutable)
    public static final class Name {
        private final String firstName;
        private final String lastName;
        
        public Name(String firstName, String lastName) {
            this.firstName = Objects.requireNonNull(firstName, "First name cannot be null");
            this.lastName = Objects.requireNonNull(lastName, "Last name cannot be null");
        }
        
        public String getFirstName() {
            return firstName;
        }
        
        public String getLastName() {
            return lastName;
        }
        
        public String getFullName() {
            return firstName + " " + lastName;
        }
        
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            Name name = (Name) obj;
            return Objects.equals(firstName, name.firstName) && 
                   Objects.equals(lastName, name.lastName);
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(firstName, lastName);
        }
        
        @Override
        public String toString() {
            return getFullName();
        }
    }
    
    public Person(String id, String fullName, String email) {
        this.id = Objects.requireNonNull(id, "ID cannot be null");
        this.fullName = Objects.requireNonNull(fullName, "Full name cannot be null");
        this.email = Objects.requireNonNull(email, "Email cannot be null");
        this.registrationDate = LocalDate.now();
        this.isActive = true;
    }
    
    // Abstract methods
    public abstract String getRole();
    public abstract void displayProfile();
    
    // Getters and setters
    public String getId() { return id; }
    
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { 
        this.fullName = Objects.requireNonNull(fullName, "Full name cannot be null");
    }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { 
        this.email = Objects.requireNonNull(email, "Email cannot be null");
    }
    
    public LocalDate getRegistrationDate() { return registrationDate; }
    
    public boolean isActive() { return isActive; }
    public void setActive(boolean active) { this.isActive = active; }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Person person = (Person) obj;
        return Objects.equals(id, person.id);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
    
    @Override
    public String toString() {
        return String.format("%s{id='%s', name='%s', email='%s', active=%s}", 
                           getRole(), id, fullName, email, isActive);
    }
}