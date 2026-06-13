import java.util.Scanner;
import java.util.InputMismatchException;
import java.util.regex.*;
import java.util.ArrayList;

class Book {
    private int ID;
    private String title;
    private String authorName;
    private int quantity;

    public void setID(int ID){
        this.ID = ID;
    }

    public int getID() {
        return this.ID;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getTitle() {
        return this.title;
    }

    public void setAuthorName(String authorName) {
        this.authorName = authorName;
    }

    public String getAuthorName() {
        return this.authorName;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getQuantity() {
        return this.quantity;
    }


    Book(int ID, String title, String authorName,int quantity){
        setID(ID);
        setTitle(title);
        setAuthorName(authorName);
        setQuantity(quantity);
    }
}

class Library {
    ArrayList<Book> Book_List = new ArrayList<>();

    //---Menu---
    public void displayMenu() {
        System.out.println();

        //LMS Border Styling
        int limit;
        for (int i = 1; i <= 5; i++) {
            if (i == 1 || i == 5) {
                limit = 73;
            } else {
                limit = 24;
            }
            for (int j = 1; j <= limit; j++) {
                System.out.print("🔸");
            }
            if (i > 1 && i < 5) {
                if (i % 2 == 0) {
                    for (int k = 1; k <= 48; k++) {
                        System.out.print(" ");
                    }
                } else {
                    System.out.print("            LIBRARY MANAGEMENT SYSTEM 📚        ");
                }
                for (int j = 1; j <= limit; j++) {
                    System.out.print("🔸");
                }
            }

            System.out.println();
        }
        System.out.println();

        //Menu Heading
        System.out.println("-------------------------------------");
        System.out.println("               [Menu]                ");
        System.out.println("-------------------------------------");
        System.out.println("1. Add Book ➕");
        System.out.println("2. Remove Book ➖");
        System.out.println("3. Search Book 🔍");
        System.out.println("4. View All Books 📓");
        System.out.println("0. Exit ️🏃‍♂️");
        System.out.println();
        System.out.print("Enter Choice: ");
    }

    public void addBook(int ID, String title, String authorName, int quantity) {
        if (Book_List.isEmpty()) {
            Book b = new Book(ID, title, authorName, quantity);
            Book_List.add(b);
            System.out.println("Book added successfully! ✅");
        } else {
            Book book;
            boolean Already_Existed = false;
            for (int i = 0; i < Book_List.size(); i++) {
                book = Book_List.get(i);
                if (book.getID() == ID) {
                    Already_Existed = true;
                    break;
                }
            }
            if (!Already_Existed) {
                Book b = new Book(ID, title, authorName, quantity);
                Book_List.add(b);
                System.out.println("Book added successfully! ✅");
            } else {
                System.out.println("This ID cannot be accepted since it has been already used ❗");
            }
        }
    }


    public void removeBook(int ID){
        if(Book_List.isEmpty()){
            System.out.println("Removal didn't happen! (Library is Empty) 🤷‍♀️");
        }else{
            Book book;
            boolean exist = false;
            for(int i=0; i< Book_List.size(); i++){
                book = Book_List.get(i);
                if(book.getID() == ID){
                    exist = true;
                    Book_List.remove(book);
                    System.out.println("Book removed successfully! ✅");
                    break;
                }
            }
            if(!exist){
                System.out.println("Book with ID '" + ID + "' doesn't exist in the library. 🤷‍♀️");
            }
        }
    }


    public void searchBook(int ID) {
        if (Book_List.isEmpty()) {
            System.out.println("Not Found! 🙁");
        } else {
            Book book;
            boolean found = false;
            for (int i = 0; i < Book_List.size(); i++) {
                book = Book_List.get(i);
                if (book.getID() == ID) {
                    found = true;
                    System.out.println("Available! 😊");
                    System.out.println("Title: " + book.getTitle());
                    System.out.println("AuthorName: " + book.getAuthorName());
                    System.out.println("Quantity: " + book.getQuantity());
                    break;
                }
            }
            if(!found){
                System.out.println("Not Found! 🙁");
            }
        }
    }


    public void viewAllBooks(){
        if(Book_List.isEmpty()){
            System.out.println("Oops, Library is empty! 🙁");
        }else{
            System.out.println("Sr.      ID       Title");
            Book book;
        for(int i=0; i< Book_List.size(); i++){
            book = Book_List.get(i);
            System.out.println(i+1 + ".       " + book.getID() + "      " + book.getTitle() + " (Author: " + book.getAuthorName() + ", Quantity: " +book.getQuantity() + ")");
        }
        }
    }
}


                        public class LibraryManagementSystem{
                            public static void main(String[] args) {
                                Scanner sc = new Scanner(System.in);
                                Library library = new Library();

                                int userInput = -1 ;
                                do {
                                    library.displayMenu();
                                    //"Type" mismatch exception handling
                                    try {
                                        userInput = sc.nextInt();
                                        System.out.println();
                                    } catch (InputMismatchException e) {
                                        System.out.println("Oops, error occurred! ❌ Input is out of bounds or not a number. Try Again. \n");
                                        sc.next(); //required to clear invalid input from scanner.
                                        continue;
                                    }

                                    if (userInput >= 0 && userInput <= 4) {
                                        switch (userInput) {
                                            case 1: //Add Book
                                                System.out.println("-------------------------------------------------------------------------------------------------------------------------------------------");
                                                System.out.println("                                                     Adding Book (Enter Book Details) 📄                                                   ");
                                                System.out.println("-------------------------------------------------------------------------------------------------------------------------------------------");
                                                System.out.println("1. ID  [Must exists in the range ---> '100-999'] \n");
                                                System.out.println("2. Title  [like 'Fundamentals of Programming'] \n");
                                                System.out.println("3. Author Name  [Enter a valid name (up to 3 words separated by a single space). Each word must start with a capital letter followed by lowercase letters, using letters only.\n" +
                                                        "Examples: ✅ Anjlee Kumari, ✅ Muhammad Ali Jinnah, ❌ anjlee kumari, ❌ ANJLEE KUMARI, ❌ Anjlee123 \n");
                                                System.out.println("4. Quantity  [Must exists in the range ---> '1-12'] \n");
                                                System.out.println();


                                                //ID input - Validation - Exception Handling
                                                int ID = 0;
                                                boolean ID_Error;
                                                int counter = 0;
                                                do {
                                                    counter++;
                                                    int ID_Attempt = 0;
                                                    do {
                                                        ID_Attempt++;
                                                        ID_Error = false;
                                                        System.out.print("1. ID: ");
                                                        try {
                                                            ID = sc.nextInt();
                                                            sc.nextLine();
                                                        } catch (InputMismatchException e) {
                                                            ID_Error = true;
                                                            System.out.println("Oops, error occurred! ❌ Input is out of bounds or not a number. Try Again. \n");
                                                            sc.nextLine(); //to clear invalid input from scanner & no new line release
                                                        }
                                                    } while (ID_Error && ID_Attempt < 3);
                                                    if (ID_Error) {
                                                        break;
                                                    }
                                                    if (!(ID >= 100 && ID <= 999)) { //when ID is out of a given range.
                                                        System.out.println("Invalid ID (Out of Range) ❌ Try Again.");
                                                    }
                                                }while(!(ID >= 100 && ID <= 999) && counter<2);

                                                if(ID_Error || !(ID >= 100 && ID <= 999)){
                                                    System.out.println("NO MORE ATTEMPTS LEFT! 🙁 Try Again Later.");
                                                    continue;
                                                }


                                                // Title Input
                                                System.out.print("2. Title: ");
                                                String title = sc.nextLine();


                                                //Author Name Input
                                                String authorName;
                                                String Author_Name_Regex = "^[A-Z][a-z]{2,}( [A-Z][a-z]*)?( [A-Z][a-z]*)?$";
                                                Pattern p1 = Pattern.compile(Author_Name_Regex);
                                                int Author_Name_attempt = 0;
                                                boolean invalidName;
                                                do {
                                                    Author_Name_attempt++;
                                                    invalidName = false;
                                                    System.out.print("3. Author Name: ");
                                                    authorName = sc.nextLine();
                                                    Matcher m1 = p1.matcher(authorName);
                                                    if (!m1.matches()) {
                                                        invalidName = true;
                                                        System.out.println("Invalid Name! ❌ Kindly follow the given instructions.");
                                                    }
                                                } while (invalidName && Author_Name_attempt < 3);

                                                if (invalidName) {
                                                    System.out.println("NO MORE ATTEMPTS LEFT! 🙁 Try Again Later.");
                                                    continue;
                                                }


                                                //Quantity Input
                                                int quantity = 0;
                                                int count = 0;
                                                boolean Error_Occurred;
                                                do {
                                                    count++;
                                                    int Quantity_Attempt = 0;
                                                    do {
                                                        System.out.print("4. Quantity: ");
                                                        Quantity_Attempt++;
                                                        Error_Occurred = false;
                                                        try {
                                                            quantity = sc.nextInt();
                                                            sc.nextLine();
                                                        } catch (InputMismatchException e) {
                                                            Error_Occurred = true;
                                                            System.out.println("Oops, error occurred! ❌ Input is out of bounds or not a number. Try Again. \n");
                                                            sc.nextLine(); //clears invalid input and also doesn't leave a new line
                                                        }
                                                    } while (Error_Occurred && Quantity_Attempt < 3);
                                                    if(Error_Occurred){
                                                        break;
                                                    }
                                                    if(!(quantity >= 1 && quantity <= 12)){
                                                        System.out.println("Invalid Input! (Quantity Out of Range) ❌ Try Again.");
                                                    }
                                                }while(!(quantity >= 1 && quantity <= 12) && count < 2);

                                                if(Error_Occurred || !(quantity >= 1 && quantity <= 12)){
                                                System.out.println("NO MORE ATTEMPTS LEFT! 🙁 Try Again Later.");
                                                continue;
                                            }
                                                library.addBook(ID, title, authorName, quantity);
                                                break;


                                            case 2: //Remove Book
                                                System.out.println("-------------------------------------");
                                                System.out.println("            Removing Book            ");
                                                System.out.println("-------------------------------------");
                                                System.out.print("ID: ");
                                                try{
                                                    library.removeBook(sc.nextInt());
                                                }catch(InputMismatchException e){
                                                    System.out.println("Oops, error occurred! ❌ Input is out of bounds or not a number. \n");
                                                }
                                                break;


                                            case 3: //Search Book
                                                System.out.println("-------------------------------------");
                                                System.out.println("           Searching Book            ");
                                                System.out.println("-------------------------------------");
                                                System.out.print("ID: ");
                                                try{
                                                    library.searchBook(sc.nextInt());
                                                }catch(InputMismatchException e){
                                                    System.out.println();
                                                    System.out.println("Oops, error occurred! ❌ Input is out of bounds or not a number. \n");
                                                }
                                                break;


                                            case 4: //View All Books
                                                System.out.println("-----------------------------------------------------------------------------------------");
                                                System.out.println("                                      View All Books                                     ");
                                                System.out.println("-----------------------------------------------------------------------------------------");
                                                library.viewAllBooks();
                                                break;

                                            default: //exit
                                                System.out.println("Bye! Bye! 😪");
                                        }
                                    }else{
                                        System.out.println("Invalid Input. ❌");
                                        continue;
                                    }
                                }while(userInput != 0);
                            }
                        }