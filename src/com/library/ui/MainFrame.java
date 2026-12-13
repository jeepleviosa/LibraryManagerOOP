package com.library.ui;

import com.library.model.Book;
import com.library.model.LibraryItem;
import com.library.model.Magazine;
import com.library.services.Library;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.AbstractTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

//This is the main window
public class MainFrame extends JFrame{

    //uses a library to get data
    private final Library library = new Library();
    private final JTextField fieldForSearch = new JTextField(20);
    private final ItemFormPanel form = new ItemFormPanel();
    private final LibraryTableModel model = new LibraryTableModel();
    private final JTable table = new JTable(model);

    public MainFrame(){
        super("-----KASANE TETO'S LIBRARY MANAGEMENT SYSTEM-----"); //window title
        seed(); //some sample books because why not and i liked those


        // this is how the window is set up when :)
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(920,650);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(8,8));

        //resides on top of the program the search bar :)
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.add(new JLabel("Search for title/author: "));
        searchPanel.add(fieldForSearch);
        JButton clearSearch = new JButton("CLEAR");
        searchPanel.add(clearSearch);
        add(searchPanel, BorderLayout.NORTH);

        //this resides on the center, table inside a scroll pane :)
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setRowHeight(24);
        add(new JScrollPane(table), BorderLayout.CENTER);

        //this is the bottom where the fill up form and buttons are gonna be :)
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton addBtn = new JButton("Add");
        JButton updBtn = new JButton("Update");
        JButton delBtn = new JButton("Delete");
        JButton brwBtn = new JButton("Borrow");
        JButton rtnBtn = new JButton("Return");
        JButton clrBtn = new JButton("Clear Form");
        for(JButton b : new JButton[]{addBtn, updBtn, delBtn, brwBtn, rtnBtn, clrBtn}){
            buttons.add(b);
        }

        JPanel south = new JPanel(new BorderLayout(6,6));
        south.setBorder(BorderFactory.createEmptyBorder(4,10,10,10));
        south.add(form, BorderLayout.CENTER);
        south.add(buttons, BorderLayout.SOUTH);
        add(south,BorderLayout.SOUTH);

        //this is the Kasane Teto picture you see in the background :D
        java.net.URL url = MainFrame.class.getResource("tetoris.png");
        if(url != null){
            Image img = new ImageIcon(url).getImage().getScaledInstance(250, -1, Image.SCALE_SMOOTH);
            JLabel whe = new JLabel(new ImageIcon(img), SwingConstants.CENTER);
            south.add(whe, BorderLayout.NORTH);
        }

        //those are the events which connects the buttons to the methods making them work as intended :)
        addBtn.addActionListener(e -> addItem());
        updBtn.addActionListener(e -> updateSelected());
        delBtn.addActionListener(e -> deleteSelected());
        brwBtn.addActionListener(e -> borrowSelected());
        rtnBtn.addActionListener(e -> returnSelected());
        clrBtn.addActionListener(e -> clearForm());
        clearSearch.addActionListener(e -> {fieldForSearch.setText(""); applyFilter();});
        fieldForSearch.addActionListener(e -> applyFilter());

        //The colors used in the program. The color palette is inspired of the song "Fukkireta" :D
        Color bg = new Color(0xFFC6BB);
        Color pane = new Color(0xFFFFFF);
        Color frm = new Color(0XD5838D);
        getContentPane().setBackground(pane);
        searchPanel.setBackground(frm);
        south.setBackground(bg);
        form.setBackground(frm);


        //Filters in live time while you are typing :)
        fieldForSearch.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                applyFilter();
            }
            @Override
            public void removeUpdate(DocumentEvent e) {
                applyFilter();
            }
            @Override
            public void changedUpdate(DocumentEvent e) {
                applyFilter();
            }
        });

        // when a row is selected the values should be copied into the form for editing purposes :)
        table.getSelectionModel().addListSelectionListener(e->{
            if(!e.getValueIsAdjusting()) fillFromFormSelection();
        });


        //the double click to show details :)
        //runs both versions of getDetails() (Book and Magazine) :)
        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if(e.getClickCount() == 2){
                    LibraryItem item = selectedItem();
                    if(item == null)
                        JOptionPane.showMessageDialog(MainFrame.this, item.getDetails(),
                                "Item Details", JOptionPane.INFORMATION_MESSAGE);
                }
            }
        });

    }


    //the actions you do are below :o

    //The way to add stuff. It reads the form, validates it, creates a Book or Magazine, stores it and refreshes :)
    private void addItem(){
        try {
            int year = parseYear();
            if(form.isMagazine()){
                library.add(new Magazine(library.nextID(),form.getTitleText(), year, parseIssue()));
            } else {
                library.add(new Book(library.nextID(), form.getTitleText(), form.getAuthorText(), year, form.getGenre()));

            }
            refresh();
            clearForm();
        } catch(IllegalArgumentException ex){
            error(ex.getMessage());
        }
    }

    //updates the selected item it goes by its type so a book can't turn into a magazine and vice versa :)
    private void updateSelected(){
        LibraryItem item = selectedItem();
        if(item == null){
            error("Select a row to edit first. :(");
            return;
        }
        try {
            int year = parseYear();
            if(item instanceof Book){
                Book b = (Book) item;

                new Book(0, form.getTitleText(), form.getAuthorText(), year, form.getGenre());
                b.setLibItmTitle(form.getTitleText());
                b.setBkAuthor(form.getAuthorText());
                b.setLibItmYear(year);
                b.setBkGenre(form.getGenre());
            } else if (item instanceof Magazine){
                Magazine m = (Magazine) item;
                int issue = parseIssue();
                new Magazine(0, form.getTitleText(), year, issue);
                m.setLibItmTitle(form.getTitleText());
                m.setLibItmYear(year);
                m.setMagIssueNum(issue);
            }
            refresh();
        } catch (IllegalArgumentException ex){
            error(ex.getMessage());
        }
    }

    //confirm with the user to delete the selected item from the Library :)
    private void deleteSelected(){
        LibraryItem item = selectedItem();
        if(item == null){
            error("Select a row to delete first: ");
            return;
        }
        int choice = JOptionPane.showConfirmDialog(this, "Delete \""+ item.getLibItmTitle() + "\"?", "Confirm Delete",
                JOptionPane.YES_NO_CANCEL_OPTION, JOptionPane.WARNING_MESSAGE);
        if(choice == JOptionPane.YES_OPTION){
            library.remove(item);
            refresh();
            clearForm();
        }
    }

    //borrows the selected, asks for a name, then calls borrow from the Borrowable interface so yea :)
    private void borrowSelected(){
        LibraryItem item = selectedItem();
        if(item == null){
            error("Select a row first. :)");
            return;
        }
        if(item.isBorrowed()) {
            error("This item has already been borrowed by + " + item.getBorrower() + ".");
            return;
        }
            String name = JOptionPane.showInputDialog(this, "Borrower's name:", "Borrow",
                    JOptionPane.QUESTION_MESSAGE);
            if(name == null){
                return;
            }
            try{
                item.borrow(name);
                refresh();
            } catch (IllegalArgumentException | IllegalStateException ex){
                error(ex.getMessage());
            }
    }


    //returns the selected item making it available again(yay) :D
    private void returnSelected() {
        LibraryItem item = selectedItem();
        if(item == null){
            error("Select a row first :(");
            return;
        }
        try{
            item.returnItem();
            refresh();
        } catch (IllegalArgumentException | IllegalStateException ex){
            error(ex.getMessage());
        }
    }


    //Some Helper Functions Below

    //parse year text into an  :)
    private int parseYear(){
        try {
            return Integer.parseInt(form.getYearText());
        } catch (NumberFormatException ex){
            throw new IllegalArgumentException("Year must be whole number and between 1450 and " + LibraryItem.currentYear() + ". >:(");
        }
    }

    //the same with parseYear() but with the issue number instead :)
    private int parseIssue(){
        try {
            return Integer.parseInt(form.getIssueText());
        } catch (NumberFormatException ex){
            throw new IllegalArgumentException("Issue must be whole number and at least 1. >:(");
        }
    }

    //this function finds which item is selected :I
    private LibraryItem selectedItem() {
        int row = table.getSelectedRow();
        return row < 0 ? null : model.itemAt(row);
    }

    //copies the selected row into the form while switching the type box to match :P
    private void fillFromFormSelection() {
        LibraryItem item = selectedItem();
        if(item == null){
            return;
        }
        if(item instanceof Book){
            form.setValues("Book", item.getLibItmTitle(), item.getAuthor(),
                    String.valueOf(item.getLibItmYear()), item.getGenre(), " ");
        } else if(item instanceof Magazine){
            form.setValues("Magazine", item.getLibItmTitle(), " ",
                    String.valueOf(item.getLibItmYear()), null, String.valueOf(((Magazine) item).getMagIssueNum()));
        }
    }

    //clears the thing :)
    private void clearForm(){
        form.clear();
        table.clearSelection();
    }

    //tells the table model to filter which text :T
    private void applyFilter(){
        model.setFilter(fieldForSearch.getText());
    }

    //tells the table that the data change so it refreshes :O
    private void refresh() {
        model.fireTableDataChanged();
    }

    //the error dialog in a nutshell :)
    private void error(String msg){
        JOptionPane.showMessageDialog(this, msg, "Error", JOptionPane.ERROR_MESSAGE);
    }

    //some sample books to experiment on and to show it is really working :D
    private void seed(){
        library.add(new Book(library.nextID(),"Twilight", "Stephenie Meyer", 2005, "Fiction"));
        library.add(new Book(library.nextID(),"Project Hail Mary", "Andy Weir", 2021, "Sci-Fi"));
        library.add(new Book(library.nextID(),"Percy Jackson: The Lightning Thief", "Rick Riordan", 2005, "Fantasy"));
        library.add(new Magazine(library.nextID(), "Vogue", 2023, 7));
    }

    //an inner class the feeds data to the JTable :O
    private class LibraryTableModel extends AbstractTableModel{
        private final String[] cols = {"Title", "Author", "Year", "Genre", "Status"};
        private String filter = "";

        void setFilter(String f){
            filter = f == null ? "" : f;
            fireTableDataChanged();
        }

        // shows where the item is at using the same filter list as the table :3
        LibraryItem itemAt(int row){
            List<LibraryItem> view = library.search(filter);
            return row >= 0 && row < view.size() ? view.get(row) : null;
        }

        //returns the counts(rows and cols) and name(col only) :O
        @Override
        public int getRowCount(){
            return library.search(filter).size();
        }

        @Override
        public int getColumnCount(){
            return cols.length;
        }

        @Override
        public String getColumnName(int c){
            return cols[c];
        }

        //is called every visible cell :)
        @Override
        public Object getValueAt(int row, int col){
            LibraryItem i = itemAt(row);
            if(i == null){
                return "";
            }
            switch(col){
                case 0: return i.getLibItmTitle();
                case 1: return i.getAuthor();
                case 2: return i.getLibItmYear();
                case 3: return i.getGenre();
                default: return i.isBorrowed() ? "Borrowed (" + i.getBorrower() + ")" : "Available";

            }
        }

    }


}
