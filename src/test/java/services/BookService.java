package services;

import config.ConfigReader;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import models.Book;

import static io.restassured.RestAssured.given;

public class BookService {

    private final RequestSpecification requestSpecification;

    public BookService() {

        requestSpecification = new RequestSpecBuilder()
                .setBaseUri(ConfigReader.getProperty("base.url"))
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .build();
    }

    // GET: Retrieve all books
    public Response getAllBooks() {

        return given()
                .spec(requestSpecification)
                .when()
                .get(ConfigReader.getProperty("books.endpoint"));
    }

    // GET: Retrieve a book by ID
    public Response getBookById(int bookId) {

        return given()
                .spec(requestSpecification)
                .pathParam("id", bookId)
                .when()
                .get(ConfigReader.getProperty("books.endpoint") + "/{id}");
    }

    // POST: Create a new book
    public Response createBook(Book book) {

        return given()
                .spec(requestSpecification)
                .body(book)
                .when()
                .post(ConfigReader.getProperty("books.endpoint"));
    }

    // PUT: Update an existing book
    public Response updateBook(int bookId, Book book) {

        return given()
                .spec(requestSpecification)
                .pathParam("id", bookId)
                .body(book)
                .when()
                .put(ConfigReader.getProperty("books.endpoint") + "/{id}");
    }

    // DELETE: Delete a book
    public Response deleteBook(int bookId) {

        return given()
                .spec(requestSpecification)
                .pathParam("id", bookId)
                .when()
                .delete(ConfigReader.getProperty("books.endpoint") + "/{id}");
    }
}