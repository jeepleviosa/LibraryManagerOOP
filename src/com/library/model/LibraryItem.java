package com.library.model;
import java.time.Year; // for checking current year for valid of the year requirement

//Abstraction, using an abstract class :)
//holds important stuff like the id, title and other things
public abstract  class LibraryItem implements Borrowable{

    //Encapsulation, privating variables that I need :)
    // libItm_ is for labeling for me because I don't have good eyesight and need guidance
    private final int  libItmId;
    private String libItmTitle;
    private int libItmYear;
    private boolean libItmBorrowed;
    private String libItmBorrower = "";

    //only subclass can call this this ;D
    protected LibraryItem(int libItmId, String libItmTitle, int libItmYear){
        this.libItmId = libItmId;
        setLibItmTitle(libItmTitle);
        setLibItmYear(libItmYear);
    }

    //used for validation using the current year and java.time.Year
    public static int currentYear(){
        return Year.now().getValue();
    }

    // abstract methods and to use polymorphism for later :>
    public abstract String getDetails();
    public abstract String getAuthor();
    public abstract String getGenre();


    // getters just some getters for important variables for the other classes to inherit and use :]
    public int getLibItmId(){ return libItmId;}
    public String getLibItmTitle(){ return libItmTitle;}
    public int getLibItmYear(){ return libItmYear;}
    public String getBorrower(){return libItmBorrower;}

    //setters to reject invalid values by throwing exceptions
    public void setLibItmTitle(String libItmTitle ){
        if(libItmTitle == null || libItmTitle.trim().isEmpty()){
            throw new IllegalArgumentException("The Title can't be empty. >:(");
        }
        this.libItmTitle = libItmTitle.trim();
    }

    public void setLibItmYear(int libItmYear){
        if(libItmYear < 1450 || libItmYear > currentYear()){
            throw new IllegalArgumentException("The Year must be between 1450 and " +  currentYear() + ". >:(");
        }
        this.libItmYear = libItmYear;
    }

    //using the borrowable interface so that the later classes Book and Magazine can inherit and use.. :]
    @Override
    public void borrow(String brrwName){
        if(libItmBorrowed){
            throw new IllegalStateException("The item is already borrowed :I");
        }
        if(brrwName == null || brrwName.trim().isEmpty()){
            throw new IllegalArgumentException("The borrower's name can't be empty. >:(");
        }
        libItmBorrowed = true;
        libItmBorrower = brrwName.trim();
    }

    @Override
    public void returnItem(){
        if(!libItmBorrowed){
            throw new IllegalStateException("The item is not borrowed :I");
        }
        libItmBorrowed = false;
        libItmBorrower = "";
    }

    @Override
    public boolean isBorrowed(){
        return libItmBorrowed;
    }

    //show the status
    public String getStatus(){
        return libItmBorrowed ? "Borrowed :(" : "Available :D";
    }

    //prints the objects to string into something readable
    @Override
    public String toString(){
        return "#" + libItmId + " " + libItmTitle + " (" + libItmYear + ") [" + getStatus() + "]";
    }

}
