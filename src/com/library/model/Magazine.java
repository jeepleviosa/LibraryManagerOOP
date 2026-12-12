package com.library.model;

// The second subclass Magasin which uses issue number instead of author and genre
public class Magazine extends LibraryItem{
    private int magIssueNum;

    public Magazine(int libItmId, String libItmTitle, int libItmYear, int magIssueNum){
        super(libItmId, libItmTitle, libItmYear);
        setMagIssueNum(magIssueNum);
    }

    //getters

    public int getMagIssueNum(){
        return magIssueNum;
    }

    @Override
    public String getAuthor(){
        return "-";
    }

    @Override
    public String getGenre(){
        return "Magasin";
    }

    //setters to reject invalid outputs
    public void setMagIssueNum(int magIssueNum){
        if(magIssueNum < 1){
            throw new IllegalArgumentException("Issue number must be at least 1. >:(");
        }
        this.magIssueNum = magIssueNum;
    }


    // The magazine version of getDetails()
    @Override
    public String getDetails(){
        String str = "Magazine: " + getLibItmTitle() + "\nIssue #: " + magIssueNum +
                "\nYear: " + getLibItmYear() +"\nStatus: " + getStatus();
        if(isBorrowed()) str += " (by " + getBorrower() + ")";
        return str;
    }

    //the toString() in the magazine class
    @Override
    public String toString(){
        return "Magazine: " + super.toString() + " issue " + magIssueNum;
    }
}
