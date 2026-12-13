# Library Manager OOP Final Project

Name: John Paul M. Lariosa
Section: G8
Course: BSIT - 2

A Java Swing app made for managing a small library of books and magazines as well.

## Features
- A table of all items showing the title, author, genre, and its status(whether Available or Not)
- Capability to add either a book or a magazine, chosen with the Type drop-down
- Ability to edit or delete the selected row and it even asks for your confirmation
- To borrow a book or a magazine
- Input validation: title and author cannot be empty, the year must be a whole
  number from 1450 to the current year, and errors show in dialogs. Bad input
  never crashes the program.
- Double-click a row to see the item's full details

## How to run
Requires JDK 17 or newer.

**IntelliJ:** open the project, then run com.library.Main.

**Terimal:**
mkdir out
javac -d out $(find src -name "*.java")
java -cp out com.library.Main

**PowerShell:** 
mkdir out
javac -d out (Get-ChildItem -Recurse src -Filter *.java).FullName
java -cp out com.library.Main

## Reflection

This project despite the short timeframe was actually quite fulfilling, I learned a lot from this project and proud of the result despite it looking quite amateurish in nature. I think the hardest part for me is doing the GUI as it is quite long and I am very unfamiliar with it, the many things I can possibly do in the MainFrame class is really overwhelming. Also keeping the GUI and the data separate was stress-inducing to me,it was needed for the Library class to own the ArrayList, so I made the table model ask Library for its rows every time it redraws. Getting it to work took a long while to understand and making it work was a achievement. Lastly hoping that bad input dont crash the program was tricky. Thankfully it worked. :)

This is where I used each OOP principle:
- Abstraction: LibraryItem is abstract and declares getDetails(),
  getAuthor() and getGenre(), so Book and Magazine must write their own versions.
- Inheritance: Book and Magazine extend LibraryItem and reuse its id, title,
  year and borrowing code.
- Encapsulation: every field is private, and setters like setTitle() and
  setYear() throw an exception for invalid values, so an item can never hold bad
  data.
- Polymorphism: when a row is double-clicked, MainFrame calls getDetails() on
  a LibraryItem reference, and Java runs the Book or Magazine version.
- Interface: Borrowable defines borrow(), returnItem() and isBorrowed(), and
  LibraryItem implements it.
- Separation of concerns: Library manages the list, the model classes hold
  the rules, and the ui package only shows data and collects input.

I learned a lot about OOP and how it works but not on a high level, I still think my ability is not good at all but that can improve in the future. I know about the four principles of OOP and how it works somewhat so that is a start. So anyways, Merry Christmas Sir! :)
  

