import java.util.HashMap;
import java.util.Map;

public class Library {


    private Map<Integer, Book> books = new HashMap<>();
    private Map<Integer, Member> members = new HashMap<>();

    public void addBook(Book book) {
        books.put(book.getId(), book);
        System.out.println("Book added successfully!");
    }

    public void addMember(Member member) {
        members.put(member.getMemberid(), member);
        System.out.println("Member added successfully!");
    }

    public void showBooks() {
        if (books.isEmpty()) {
            System.out.println(" No books available.");
            return;
        }
        for (Book book : books.values()) {
            System.out.println(book);
        }
    }

    public void showMembers() {
        if (members.isEmpty()) {
            System.out.println(" No members registered.");
            return;
        }
        for (Member member : members.values()) {
            System.out.println(member);
        }
    }

    public void borrowBook(int bookId, int memberId) {
        Book book = books.get(bookId);
        Member member = members.get(memberId);

        if (book == null) {
            System.out.println(" Book not found!");
            return;
        }
        if (member == null) {
            System.out.println(" Member not found!");
            return;
        }
        if (!book.isAvailable()) {
            System.out.println(" Book is already borrowed!");
            return;
        }

        book.setAvailable(false);
        member.borrowBook(book);
        System.out.println(  member.getMembername() + " borrowed \"" + book.getTitle() + "\"");
    }

    public void returnBook(int bookId, int memberId) {
        Book book = books.get(bookId);
        Member member = members.get(memberId);

        if (book == null || member == null) {
            System.out.println(" Invalid book or member ID!");
            return;
        }

        book.setAvailable(true);
        member.returnBook(book);
        System.out.println(member.getMembername()+ " returned \"" + book.getTitle() + "\"");
    }
}

