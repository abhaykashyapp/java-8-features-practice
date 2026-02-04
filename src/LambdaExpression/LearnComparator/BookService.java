package LambdaExpression.LearnComparator;


import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class BookService {



    public List<Books> getBoosInOrder(){

        List <Books> books = new BookDAO().getBooks();
        Collections.sort(books, (b1, b2) -> b1.getName().compareTo(b2.getName()));
return  books;
    }

    static void main(String[] args) {

BookService bookList = new BookService();
        System.out.println(bookList.getBoosInOrder());
    }
}

