package com.library;

import com.library.model.Book;
import com.library.model.LibraryItem;
import com.library.model.Magazine;
import com.library.services.Library;

// disregard this I only wanted to know if the functions are working before doing the GUI :)
public class TestRUN {
    public static void main(String[] args){
        Library lib = new Library();

        Book b1 = new Book(lib.nextID(),"Twilight", "Stephenie Meyer", 2005, "Romance");
        Book b2 = new Book(lib.nextID(),"No Longer Human", "Osamu Dazai", 1948, "Fiction");
        Magazine m1 = new Magazine(lib.nextID(), "Vouge", 2022, 1);
        lib.add(b1);
        lib.add(b2);
        lib.add(m1);
        System.out.println("Size after adds (should be 3 or else hays balik nasad): " +  lib.size());

        System.out.println("Search for 'twilight' (should be the size of 1): " + lib.search("twilight").size());
        System.out.println("Search for 'dazai' (should be the size of 1 , and matches author): " + lib.search("dazai").size());
        System.out.println("Search for '' (should be the size of 3): " + lib.search("").size());
        System.out.println("Search for 'zenless zone zero' (should be the size of 0): " + lib.search("zenless zone zero").size());

        for(LibraryItem libItem : lib.search("")){
            System.out.println("---" + libItem.getDetails());
        }

        b1.borrow("Ruthy");
        System.out.println("is it borrowed? (should be true): " + b1.isBorrowed() + " by " + b1.getBorrower());
        b1.returnItem();
        System.out.println("is it borrowed after return? (should be false)" + b1.isBorrowed());

        lib.remove(b2);
        System.out.println("Size after remove (should be 2): " + lib.size());

        expectError("empty na title", () -> new Book(99,"", "A", 2000, "fiction"));
        expectError("empty na author", () -> new Book(99,"T", "", 2000, "fiction"));
        expectError("hoy na tiguwang", () -> new Book(99,"T", "A", 1000, "fiction"));
        expectError("hoy time traveler", () -> new Book(99,"T", "A", 3000, "fiction"));
        expectError("way borrower", () -> b1.borrow("  "));
        expectError("return when not borrowed", () -> b1.returnItem());
        expectError("setYear invalid", () ->b1.setLibItmYear(1200));
    }

    private static void expectError(String name, Runnable action){
        try {
            action.run();
            System.out.println("FAIL: " + name + " (no expection)");
        } catch (IllegalArgumentException | IllegalStateException e){
            System.out.println("PASS: " + name + " -> " + e.getMessage());
        }
    }
}
