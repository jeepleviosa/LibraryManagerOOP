package com.library.model;

public interface Borrowable {
    void borrow(String brrwName);
    void returnItem();
    boolean isBorrowed();
}

//interface for objects that are considered borrowable should be simple to implement :)

