import java.util.ArrayList;
import java.util.List;

public class Member {
    private int memberid;
    private String membername;
    private List<Book> books=new ArrayList<Book>();

    public Member(int memberid, String membername) {
        this.memberid = memberid;
        this.membername = membername;
    }

    public int getMemberid() {
        return memberid;
    }
    public String getMembername() {
        return membername;
    }

    public void borrowBook(Book book) {
        books.add(book);
    }

    public void returnBook(Book book) {
        books.remove(book);
    }

    @Override
    public String toString() {
        return memberid + " - " + membername + " | Books borrowed: " + books.size();
    }
}




