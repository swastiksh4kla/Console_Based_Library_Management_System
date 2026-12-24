import java.util.Scanner;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.InputMismatchException;


public class LibrarySystem {

    //For Adding Member details in a file
    static void saveMembers(ArrayList<Member> members){ 
        try{
            BufferedWriter bw = new BufferedWriter(new FileWriter("member.txt"));
            for(Member m: members){
                String type = (m instanceof StudentMem)?"S":"T";    //to check whether member is student or teacher
                bw.write(m.getMemberId()+","+m.getName()+","+m.getPhone()+","+type);
                bw.newLine();
            }
            bw.close();
        }   catch(IOException e){
            System.out.println("File Save Error!");
        }
    }

    //For Reading member details from a  file
    static void loadMembers(ArrayList<Member> members){
        try{
            BufferedReader br = new BufferedReader(new FileReader("member.txt"));
            String line;
            while((line=br.readLine()) != null){
                String[] parts = line.split(",");
                int id = Integer.parseInt(parts[0]);
                String name = parts[1];
                String phone = parts[2];
                String type = parts[3];

                if(type.equals("S")){
                    members.add(new StudentMem(id, name, phone));
                }
                else{
                    members.add(new TeacherMem(id, name, phone));
                }
            }
            br.close();;
        }   catch(IOException e){
            System.out.println("No previous members found!");
        }
    }

    //For Writing Book details in a file
    static void saveBooks(ArrayList<Book> books){  
        try{
            BufferedWriter bw = new BufferedWriter(new FileWriter("books.txt"));
            for(Book b: books){
                bw.write(b.getId()+","+b.getTitle()+","+b.getAuthor()+","+b.getQuantity());
                bw.newLine();
            }
            bw.close();
        }   catch(IOException e){
            System.out.println("File Save Error!");
        }
    }

    //For Reading Book details from a file
    static void loadBooks(ArrayList<Book> books){
        try{
            BufferedReader br = new BufferedReader(new FileReader("books.txt"));
            String line;
            while((line=br.readLine()) != null){
                String[] parts = line.split(",");
                int id = Integer.parseInt(parts[0]);
                String title = parts[1];
                String author = parts[2];
                int quantity = Integer.parseInt(parts[3]);
                books.add(new Book(id, title, author, quantity));
            }
            br.close();
        }   catch(IOException e){
            System.out.println("No previous data found!");
        }
    }

    public static void main(String[] args) {
        ArrayList<Book> books = new ArrayList<>();  //Storing books in ArrayList to reduce object creation
        loadBooks(books);
        ArrayList<Member> members = new ArrayList<>();
        loadMembers(members);

       Scanner sc = new Scanner(System.in);
       int choice=0;

       do{
        System.out.println("\n===LIBRARY SYSTEM===\n");
        System.out.println("1. Add Book");
        System.out.println("2. Show All Books");
        System.out.println("3. Add Member ");
        System.out.println("4. Show Members");
        System.out.println("5. Issue Book");
        System.out.println("6. Return Book");
        System.out.println("7. Search Book");
        System.out.println("8. Exit");
        System.out.println("Enter your choice: ");
        try{
            choice=sc.nextInt();
        }   catch(InputMismatchException e){
            System.out.println("Invalid Input! Please Enter a number.");
            sc.nextLine();
            continue;   //to skip current iteration because of wrong input
        }

        switch(choice){
            case 1: //Add Book
                try{
                    System.out.println("Enter Id: ");
                    int id = sc.nextInt();
                    sc.nextLine();  //to skip leftover Enter from nextInt(), so that next nextLine() can take input properly
                    System.out.println("Enter Title: ");
                    String title = sc.nextLine();
                    System.out.println("Enter Author: ");
                    String author = sc.nextLine();
                    System.out.println("Enter Quantity: ");
                    int quantity = sc.nextInt();

                    books.add(new Book(id, title, author, quantity));
                    saveBooks(books);
                    System.out.println("Book added Successfully!");
                }   catch(InputMismatchException e){
                    System.out.println("Wrong Input!");
                    sc.nextLine();
                }
                break;
            
            case 2: //Show all Books
                if(books.isEmpty()) System.out.println("No book available");
                else{
                    for(Book b: books){
                    b.display();
                    }
                }
                break;

            case 3: //Add Member
                try{
                    System.out.println("Enter member id: ");
                    int memberId = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Enter name: ");
                    String name = sc.nextLine();
                    System.out.println("Enter Phone number: ");
                    String phone = sc.nextLine();
                    System.out.println("1. Student      2. Teacher");   
                    System.out.println("Enter Member Type(1 or 2): ");  //Member type means Student or Teacher
                    int type = sc.nextInt();
                    if(type==1){
                        members.add(new StudentMem(memberId, name, phone));
                        saveMembers(members);
                        System.out.println("Member Added as a Student Successfully");
                    }
                    else{
                        members.add(new TeacherMem(memberId, name, phone));
                        saveMembers(members);;
                        System.out.println("Member Added as a Teacher Successfully");
                    }
                }   catch(InputMismatchException e){
                    System.out.println("Wrong Input!");
                    sc.nextLine();
                }
                break;
            
            case 4: //Show Members
                if(members.isEmpty())   System.out.println("No member available!");
                else{
                    for(Member m:members){
                        m.displayMember();
                    }
                }
                break;

            case 5: //Issue Book
                try{
                    System.out.println("Enter Book Id: ");
                    int bookId = sc.nextInt();
                    System.out.println("Enter Member Id: ");
                    int memId = sc.nextInt();

                    Book foundBook = null;
                    for(Book b: books){
                        if(b.getId()==bookId){
                            foundBook = b;
                            break;
                        }
                    }

                    Member foundMember = null;
                    for(Member m: members){
                        if(m.getMemberId()==memId){
                            foundMember = m;
                            break;
                        }
                    }

                    if(foundBook==null)    System.out.println("Book not found");
                    else if(foundMember==null)    System.out.println("Member not found");
                    else if(foundBook.getQuantity()==0)    System.out.println("Book out of Stock");
                    else{
                        foundBook.issueBook();
                        saveBooks(books);
                        System.out.println("Book issued Successfully...");
                    }
                }   catch(InputMismatchException e){
                    System.out.println("Wrong Input!");
                    sc.nextLine();
                }
                break;

            case 6: //Return Book
                try{
                    System.out.println("Enter return Id: ");
                    int returnId = sc.nextInt();
                    System.out.println("Enter Member Id: ");
                    int retMem = sc.nextInt();
                    System.out.println("Enter Late days: ");
                    int days = sc.nextInt();

                    Book returnBook = null;
                    for(Book b:books){
                        if(b.getId()==returnId){
                            returnBook = b;
                            break;
                        }
                    }
                    if(returnBook==null)    System.out.println("Book not found");
                    else{
                        returnBook.returnBook();
                        saveBooks(books);
                        System.out.println("Book Returned Successfully...");

                        for(Member m:members){
                            if(m.getMemberId()==retMem){
                                //here, java will decide at runtime whether teacher is returning or student to calculate fine
                                System.out.println("Fine: Rs. "+m.calculateFine(days));
                                break;
                            }
                        }
                    }
                    
                }   catch(InputMismatchException e){
                    System.out.println("Wrong Input!");
                    sc.nextLine();
                }
                break;

            case 7: //Search for a Book
                sc.nextLine();
                System.out.println("Enter Title to search a Book: ");
                String searchTitle = sc.nextLine();
                
                boolean found = false;
                for(Book b:books){
                    if(b.getTitle().equalsIgnoreCase(searchTitle)){
                        b.display();
                        found=true;
                    }
                }
                if(!found)  System.out.println("No book Found!");
                break;

            case 8: //Exit
                System.out.println("Thankyou!");
                break;

            default:
                System.out.println("Invalid choice!");
        }
       }while(choice!=8);
       sc.close();
    }
}
