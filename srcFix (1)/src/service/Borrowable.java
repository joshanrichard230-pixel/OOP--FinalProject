package service;

public interface Borrowable {
    boolean isAvailable();
    void borrowOne();
    void returnOne();
}
