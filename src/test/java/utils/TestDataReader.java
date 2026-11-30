package utils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import models.Book;

import java.io.InputStream;
import java.util.List;

public class TestDataReader {

    private static final ObjectMapper objectMapper =
            new ObjectMapper();

    public static List<Book> getBooks() {

        try (InputStream input = TestDataReader.class
                .getClassLoader()
                .getResourceAsStream("testdata/books.json")) {

            if (input == null) {
                throw new RuntimeException(
                        "books.json file not found!"
                );
            }

            return objectMapper.readValue(
                    input,
                    new TypeReference<>() {}
            );

        } catch (Exception e) {

            throw new RuntimeException(
                    "Failed to read test data", e
            );
        }
    }
}