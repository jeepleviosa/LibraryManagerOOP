package com.library.model;
import java.time.Year; // for checking current year for valid of the year requirement

public abstract  class LibraryItem implements Borrowable{

    // variables that I need also using encapsulation
    // libItm_ is for labeling for me because I don't have good eyesight and need guidance
    private final int  libItmId;
    private String libItmTitle;
    private int libItmYear;
    private boolean libItmBorrowed;
    private String libItmBorrower = "";


    protected LibraryItem(int libItmId, String libItmTitle, int libItmYear){
        this.libItmId = libItmId;
        setTitle(libItmTitle);
        setYear(libItmYear);
    }

    public static int currentYear(){
        return Year.now().getValue();
    }

    public abstract String getDetails();
    public abstract String getAuthor();
    public abstract String getGenre();


    public int getId(){ return libItmId;}
    public String getTitle(){ return libItmTitle;}
    public int getYear(){ return libItmYear;}
    public String getBorrower(){return libItmBorrower;}

    public void setTitle(String libItmTitle ){
        if(libItmTitle == null || libItmTitle.trim().isEmpty()){
            throw new IllegalArgumentException("The Title can't be empty. >:(");
        }
        this.libItmTitle = libItmTitle.trim();
    }

    public void setYear(int libItmYear){
        if(libItmYear < 1450 || libItmYear > currentYear()){
            throw new IllegalArgumentException("The Year must be between 1450 and " +  currentYear() + ". >:(");
        }
        this.libItmYear = libItmYear;
    }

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

    public String getStatus(){
        return libItmBorrowed ? "Borrowed :(" : "Available :D";
    }

    @Override
    public String toString(){
        return "#" + libItmId + " " + libItmTitle + " (" + libItmYear + ") [" + getStatus() + "]";
    }

}
