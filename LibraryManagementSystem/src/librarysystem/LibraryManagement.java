package librarysystem;

import java.util.*;

class Book
{
    int id;
    String title;
    String author;
    int copies;

    Book(int id,String title,String author,int copies)
    {
        this.id=id;
        this.title=title;
        this.author=author;
        this.copies=copies;
    }
}

class Member
{
    int id;
    String name;
    int borrowed=0;

    Member(int id,String name)
    {
        this.id=id;
        this.name=name;
    }
}

public class LibraryManagement
{

    static ArrayList<Book> books=new ArrayList<>();
    static ArrayList<Member> members=new ArrayList<>();
    static Scanner sc=new Scanner(System.in);

    public static void main(String[] args)
    {

        while(true)
        {
            System.out.println("\n1.Add Book");
            System.out.println("2.Register Member");
            System.out.println("3.Borrow Book");
            System.out.println("4.Return Book");
            System.out.println("5.Search Book");
            System.out.println("6.Display Books");
            System.out.println("7.Exit");

            int choice=sc.nextInt();
            sc.nextLine();

            switch(choice)
            {
                case 1: addBook(); break;
                case 2: registerMember(); break;
                case 3: borrowBook(); break;
                case 4: returnBook(); break;
                case 5: searchBook(); break;
                case 6: displayBooks(); break;
                case 7: System.exit(0);
            }
        }

    }

    static void addBook()
    {
        System.out.print("Enter Book ID: ");
        int id=sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Title: ");
        String title=sc.nextLine();

        System.out.print("Enter Author: ");
        String author=sc.nextLine();

        System.out.print("Enter Copies: ");
        int copies=sc.nextInt();

        books.add(new Book(id,title,author,copies));

        System.out.println("Book Added Successfully");
    }

    static void registerMember()
    {
        System.out.print("Enter Member ID: ");
        int id=sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Member Name: ");
        String name=sc.nextLine();

        members.add(new Member(id,name));

        System.out.println("Member Registered");
    }

    static void borrowBook()
    {
        System.out.print("Enter Member ID: ");
        int mid=sc.nextInt();

        System.out.print("Enter Book ID: ");
        int bid=sc.nextInt();

        Book book=null;

        for(Book b:books)
        {
            if(b.id==bid)
            {
                book=b;
                break;
            }
        }

        if(book==null)
        {
            System.out.println("Book Not Found");
            return;
        }

        if(book.copies>0)
        {
            book.copies--;
            System.out.println("Book Borrowed Successfully");
        }
        else
        {
            System.out.println("Book Not Available");
        }
    }

    static void returnBook()
    {
        System.out.print("Enter Book ID: ");
        int id=sc.nextInt();

        for(Book b:books)
        {
            if(b.id==id)
            {
                b.copies++;
                System.out.println("Book Returned");
                return;
            }
        }

        System.out.println("Book Not Found");
    }

    static void searchBook()
    {
        System.out.print("Enter Title or Author: ");
        String key=sc.nextLine();

        for(Book b:books)
        {
            if(b.title.contains(key) || b.author.contains(key))
            {
                System.out.println(b.id+" "+b.title+" "+b.author+" Copies:"+b.copies);
            }
        }
    }

    static void displayBooks()
    {
        for(Book b:books)
        {
            System.out.println(b.id+" "+b.title+" "+b.author+" Copies:"+b.copies);
        }
    }

}