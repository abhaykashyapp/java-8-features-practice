package LambdaExpression.LearnComparator;

import java.util.ArrayList;
import java.util.List;

public class BookDAO {


public List<Books> getBooks(){

    List<Books> books = new ArrayList();

    books.add(new Books(120,"Neelotpal",210));
    books.add(new Books(323,"Ruskin Bond",120));
    books.add(new Books(542,"George s. calson",320));
    books.add(new Books(220,"Sadhguru",180));



   return books;

}


}
