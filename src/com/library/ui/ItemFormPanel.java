package com.library.ui;

import javax.swing.*;
import java.awt.GridLayout;

// this class is a reusable to hold the input form :)
public class ItemFormPanel extends JPanel {

    //these are the choices of genres for the drop-dowm :D
    private static final String[] GENRES = {"Fiction", "Non-Fiction", "Fantasy", "Sci-Fi"
    , "Mystery", "Biography", "History", "Other"};


    //field for the important stuff to fill out :D
    private final JComboBox<String> typeBox = new JComboBox<>(new String[]{"Book", "Magazine"});
    private final JTextField fieldForTitle = new JTextField();
    private final JTextField fieldForAuthor = new JTextField();
    private final JTextField fieldForYear = new JTextField();
    private final JComboBox<String> boxForGenre = new JComboBox<>(GENRES);
    private final JTextField fieldForIssue = new JTextField();


    public ItemFormPanel(){
        //the layout would be 6 rows , 2 columns, with a  6x6 gap in px suspect to change
        super(new GridLayout(6, 2, 6, 6));
        add(new JLabel("Type:")); add(typeBox);
        add(new JLabel("Title:")); add(fieldForTitle);
        add(new JLabel("Author:")); add(fieldForAuthor);
        add(new JLabel("Year:")); add(fieldForYear);
        add(new JLabel("Genre:")); add(boxForGenre);
        add(new JLabel("Issue #:")); add(fieldForIssue);

        typeBox.addActionListener(e -> updateEnabled());
        updateEnabled();
    }

    /*enables the stuff needed with book having author and genre while the
     magazine only having issue number which should deactivate teh author field and the genre field :) */
    private void updateEnabled(){
        boolean mag = isMagazine();
        fieldForAuthor.setEnabled(!mag);
        boxForGenre.setEnabled(!mag);
        fieldForIssue.setEnabled(!mag);
    }

    //getters to read what on earth the user type :3
    public boolean isMagazine(){
        return "Magazine".equals(typeBox.getSelectedItem());
    }

    public String getTitleText(){
        return  fieldForTitle.getText();
    }

    public String getAuthorText(){
        return  fieldForAuthor.getText();
    }

    public String getYearText(){
        return  fieldForYear.getText().trim();
    }

    public String getGenre(){
        return  (String) boxForGenre.getSelectedItem();
    }

    public String getIssueText(){
        return  fieldForIssue.getText().trim();
    }


    // fills up the form it is used when a table is selected for editing :O
    public void  setValues(String type, String title, String author, String year, String genre, String issue){
        typeBox.setSelectedItem(type);
        fieldForTitle.setText(title);
        fieldForAuthor.setText(author);
        fieldForYear.setText(year);
        if(genre != null) boxForGenre.setSelectedItem(genre);
        fieldForIssue.setText(issue);
    }

    //obviously clears the fields and reset the drop down
    public void clear(){
        typeBox.setSelectedIndex(0);
        fieldForTitle.setText("");
        fieldForAuthor.setText("");
        fieldForYear.setText("");
        boxForGenre.setSelectedIndex(0);
        fieldForIssue.setText("");
    }
}
