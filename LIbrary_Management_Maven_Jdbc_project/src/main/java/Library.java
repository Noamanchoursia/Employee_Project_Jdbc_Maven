
public class Library {

	
	int bookid;
	String bookName;
	int BookPrice;
	

	public Library(int bookid, String bookName, int bookPrice) {
		super();
		this.bookid = bookid;
		this.bookName = bookName;
		BookPrice = bookPrice;
	}
	
	@Override
	public String toString() {
		return "Library [bookid=" + bookid + ", bookName=" + bookName + ", BookPrice=" + BookPrice + "]";
	}
	public int getBookid() {
		return bookid;
	}
	public void setBookid(int bookid) {
		this.bookid = bookid;
	}
	public String getBookName() {
		return bookName;
	}
	public void setBookName(String bookName) {
		this.bookName = bookName;
	}
	public int getBookPrice() {
		return BookPrice;
	}
	public void setBookPrice(int bookPrice) {
		BookPrice = bookPrice;
	}
	
	
	
	
	
	
	
}

