package tests;

import base.BaseTest;
import data.BookDataProvider;
import io.restassured.response.Response;
import models.Book;
import org.testng.Assert;
import org.testng.annotations.Test;
import services.BookService;

public class BookApiTest extends BaseTest {

    private final BookService bookService = new BookService();

    // Test 1: Retrieve all books
    @Test
    public void verifyGetAllBooks() {

        Response response = bookService.getAllBooks();

        Assert.assertEquals(response.statusCode(), 200);

        Assert.assertFalse(response.jsonPath().getList("$").isEmpty(), "Books list should not be empty");
    }

    // Test 2: Create books using external test data
    @Test(dataProvider = "booksData",
            dataProviderClass = BookDataProvider.class)
    public void verifyCreateBook(Book book) {

        Response response = bookService.createBook(book);

        Assert.assertEquals(response.statusCode(), 200);

        Assert.assertEquals(
                response.jsonPath().getInt("id"),
                book.getId()
        );

        Assert.assertEquals(
                response.jsonPath().getString("title"),
                book.getTitle()
        );
    }


    // Test 3: Retrieve a book using an invalid ID
    @Test
    public void verifyGetBookWithInvalidId() {

        Response response = bookService.getBookById(999999);

        Assert.assertEquals(
                response.statusCode(),
                404,
                "Expected 404 when requesting a non-existing book"
        );
    }

    @Test
    public void verifyUpdateBook() {

        int bookId = 101;

        Book updatedBook = new Book(
                bookId,
                "Updated Book Title",
                "Updated Book Description",
                500,
                "Updated Book Excerpt",
                "2026-11-30T12:00:00Z"
        );

        Response response = bookService.updateBook(bookId, updatedBook);

        Assert.assertEquals(response.statusCode(), 200);

        Assert.assertEquals(response.jsonPath().getInt("id"), bookId);

        Assert.assertEquals(
                response.jsonPath().getString("title"),
                updatedBook.getTitle()
        );

        Assert.assertEquals(
                response.jsonPath().getString("description"),
                updatedBook.getDescription()
        );

        Assert.assertEquals(
                response.jsonPath().getInt("pageCount"),
                updatedBook.getPageCount()
        );
    }

    @Test
    public void verifyDeleteBook() {

        int bookId = 102;

        Response response = bookService.deleteBook(bookId);

        Assert.assertEquals(response.statusCode(), 200);
    }

}