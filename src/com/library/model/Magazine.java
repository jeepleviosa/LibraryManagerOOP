package com.library.model;

// The second subclass Magasin which uses issue number instead of author and genre
public class Magazine extends LibraryItem{
    private String magAuthor;
    private String magGenre;
    private int magIssueNum;

    public Magazine(int libItmId, String libItmTitle, int libItmYear, int magIssueNum){
        super(libItmId, libItmTitle, libItmYear);
        setMagAuthor(magAuthor);
        setMagGenre(magGenre);
        setMagIssueNum(magIssueNum);
    }

    //getters
    @Override
    public String getAuthor(){
        return magAuthor;
    }

    @Override
    public String getGenre(){
        return magGenre;
    }
    public int getMagIssueNum(){
        return magIssueNum;
    }

    //setters to reject invalid outputs
    public void setMagAuthor(String magAuthor){
        if(magAuthor == null || magAuthor.trim().isEmpty()){
            throw new IllegalArgumentException("The Author can't be empty. >:(");
        }
        this.magAuthor = magAuthor.trim();
    }

    public void setMagGenre(String magGenre){
        if(magGenre == null || magGenre.trim().isEmpty()){
            throw new IllegalArgumentException("The Book Genre can't be empty. >:(");
        }
        this.magGenre = magGenre.trim();
    }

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
