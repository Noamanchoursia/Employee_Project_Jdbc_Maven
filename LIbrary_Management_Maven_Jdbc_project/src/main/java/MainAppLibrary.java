import java.util.ArrayList;

public class MainAppLibrary {
	
	public static void main(String[] args) {
		
		
		System.out.println("welcome to library");
		LibraryCrudOp op = new LibraryCrudOp();
		
		
		
		
		 ArrayList<Library> bookList = new ArrayList<>();

	        bookList.add(new Library(1, "Java", 500));
	        bookList.add(new Library(2, "Python", 450));
	        bookList.add(new Library(3, "C++", 400));
	        bookList.add(new Library(4, "Data Structure", 650));
	        bookList.add(new Library(5, "DBMS", 550));
	        bookList.add(new Library(6, "Operating System", 700));
	        bookList.add(new Library(7, "Computer Network", 600));
	        bookList.add(new Library(8, "Spring Boot", 800));
	        bookList.add(new Library(9, "ReactJS", 750));
	        bookList.add(new Library(10, "Machine Learning", 900));

		
		op.insertData(100 ,"jai javan ",500);
		
	     
		
//		op.updateDataByID(1, "naman");
		
		
		
	}
}
