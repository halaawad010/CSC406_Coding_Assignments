
// Name: Hala Awad, ID: 0621038, Email: hhawad@cn.edu

import java.util.*;

class Book {
    private int id;
    private String title;
    private String author;
    private boolean isAvailable;

    public Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isAvailable = true;
    }

    public boolean borrowBook() {
        if (isAvailable) {
            isAvailable = false;
            return true;
        }
        return false;
    }

    public void returnBook() {
        isAvailable = true;
    }

    public String getTitle() {
        return title;
    }
}

class Member {
    private int memberId;
    private String name;
    private String email;
    private List<Book> borrowedBooks;

    public Member(int memberId, String name, String email) {
        this.memberId = memberId;
        this.name = name;
        this.email = email;
        this.borrowedBooks = new ArrayList<>();
    }

    public boolean borrowBook(Book book) {
        if (book.borrowBook()) {
            borrowedBooks.add(book);
            return true;
        }
        return false;
    }

    public boolean returnBook(Book book) {
        if (borrowedBooks.remove(book)) {
            book.returnBook();
            return true;
        }
        return false;
    }
}

class Library {
    private List<Book> books;
    private List<Member> members;

    public Library() {
        books = new ArrayList<>();
        members = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void registerMember(Member member) {
        members.add(member);
    }

    public boolean loanBook(Book book, Member member) {
        return member.borrowBook(book);
    }
}

public class LibraryManagementSystem {
    public static void main(String[] args) {
        Library library = new Library();

        Book book1 = new Book(1, "The Secret", "Rhonda Byrne");
        Member member1 = new Member(1, "Hala", "hhawad@cn.edu");

        library.addBook(book1);
        library.registerMember(member1);


        if (library.loanBook(book1, member1)) {
            System.out.println(member1.getName() + " borrowed " + book1.getTitle());
        } else {
            System.out.println("Failed to borrow the book.");
        }
    }
}
