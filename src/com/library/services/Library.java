package com.library.services;

import com.library.model.LibraryItem;
import java.util.ArrayList;
import java.util.List;


// this class manages the data ;]
// the GUI asks for it as well ;D
public class Library {
    private final ArrayList<LibraryItem> libItems  = new ArrayList<>();
    private int nextID = 1;

    //gives out a unique ID per iteration
    public int nextID(){
        return nextID++;
    }

    //functions to add and remove items :o
    public void add(LibraryItem libItem){
        libItems.add(libItem);
    }

    public void remove(LibraryItem libItem){
        libItems.remove(libItem);
    }

    //linear searching using the libItmId variable returns null otherwise :}
    public LibraryItem findbyID(int libItmId){
        for(LibraryItem i : libItems) if(i.getLibItmId() == libItmId) return i;
        return null;
    }



    public List<LibraryItem> search(String query){
        List<LibraryItem> res = new ArrayList<>();
        String que = query == null ? "" : query.trim().toLowerCase();
        for(LibraryItem i : libItems){
            if(que.isEmpty()
                    || i.getLibItmTitle().toLowerCase().contains(que)
                    || i.getAuthor().toLowerCase().contains(que)){
                res.add(i);
            }
        }
        return res;
    }

    public int size(){
        return libItems.size();
    }

}
