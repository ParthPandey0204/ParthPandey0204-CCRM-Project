package edu.ccrm.domain;

public class MaxCreditLimitExceededException extends RuntimeException {
    private String studentId;
    private int currentCredits;
    private int maxAllowedCredits;
    
    public MaxCreditLimitExceededException(String studentId, int currentCredits, int maxAllowedCredits) {
        super(String.format("Student %s has %d credits, exceeding maximum allowed %d credits", 
                          studentId, currentCredits, maxAllowedCredits));
        this.studentId = studentId;
        this.currentCredits = currentCredits;
        this.maxAllowedCredits = maxAllowedCredits;
    }
    
    public String getStudentId() { return studentId; }
    public int getCurrentCredits() { return currentCredits; }
    public int getMaxAllowedCredits() { return maxAllowedCredits; }
}