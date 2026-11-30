package data;

import models.Book;
import org.testng.annotations.DataProvider;
import utils.TestDataReader;

import java.util.List;

public class BookDataProvider {

    @DataProvider(name = "booksData")
    public static Object[][] booksData() {

        List<Book> books = TestDataReader.getBooks();

        return books.stream()
                .map(book -> new Object[]{book})
                .toArray(Object[][]::new);
    }
}