package com.library.model;


//The use of Inheritance, as Book inherits from Library Item abstract class
public class Book extends LibraryItem{
    private String bkAuthor;
    private String bkGenre;


    //the super runs the LibraryItem Constructor first :-}
    public Book(int libItmId, String libItmTitle, String bkAuthor, int libItmYear, String bkGenre){
        super(libItmId, libItmTitle, libItmYear);
        setBkAuthor(bkAuthor);
        setBkGenre(bkGenre);
    }


    // use the methods that are declared in the LibraryItem abstract class
    @Override
    public String getAuthor(){
        return bkAuthor;
    }

    @Override
    public String getGenre(){
        return bkGenre;
    }

    //setters to reject the invalid / empty values :(
    public void setBkAuthor(String bkAuthor){
        if(bkAuthor == null || bkAuthor.trim().isEmpty()){
            throw new IllegalArgumentException("The Author can't be empty. >:(");
        }
        this.bkAuthor = bkAuthor.trim();
    }

    public void setBkGenre(String bkGenre){
        if(bkGenre == null || bkGenre.trim().isEmpty()){
            throw new IllegalArgumentException("The Book Genre can't be empty. >:(");
        }
        this.bkGenre = bkGenre.trim();
    }

    //Using Polymorphism so this the Book version of the getDetails() method
    //There is a magazine version of this later which runs depends on what is need for a magazine :)
    @Override
    public String getDetails(){
        String str = "Book: " + getLibItmTitle() + "\nAuthor: " + bkAuthor + "\nYear: " + getLibItmYear()
                + "\nGenre: " + bkGenre + "\nStatus: " + getStatus();
        if(isBorrowed()) str += " (by " + getBorrower() + ")";
        return str;
    }

    // the toString() but it is for the book :D
    @Override
    public String toString() {
        return "Book " + super.toString() + " by" + bkAuthor;
    }
}
