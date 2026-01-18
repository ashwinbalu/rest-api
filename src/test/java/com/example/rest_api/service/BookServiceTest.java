package com.example.rest_api.service;

import com.example.rest_api.model.Book;
import com.example.rest_api.repository.BookRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class BookServiceTest {

    @Mock
    private BookRepository bookRepository;

    @Test
    void testGetBookById() {
        // Arrange
        BookService service = new BookService(bookRepository);
        Book book = new Book("Title", "Author", "ISBN");
        when(bookRepository.findById(anyLong())).thenReturn(Optional.of(book));

        // Act
        Optional<Book> result = service.getBookById(1L);

        // Assert
        assertTrue(result.isPresent(), "Expected book to be present");
        assertSame(book, result.get(), "Expected the stubbed book to be returned");
    }

    @Test
    void testGetAllBooks() {
        BookService service = new BookService(bookRepository);
        Book book = new Book("Title", "Author", "ISBN");

        when(bookRepository.findAll()).thenReturn(java.util.List.of(book));

        assertEquals(1, service.getAllBooks().size());
    }

    @Test
    void testCreateBook() {
        // Arrange
        BookService service = new BookService(bookRepository);
        Book input = new Book("Title", "Author", "ISBN");
        Book saved = new Book("Title", "Author", "ISBN");
        saved.setId(100L);
        when(bookRepository.save(input)).thenReturn(saved);

        // Act
        Book result = service.createBook(input);

        // Assert
        assertSame(saved, result, "Expected the saved book instance to be returned");
        verify(bookRepository).save(input);
    }

    @Test
    void testDeleteBook_Success() {
        // Arrange
        BookService service = new BookService(bookRepository);
        Long id = 1L;
        when(bookRepository.existsById(id)).thenReturn(true);

        // Act
        service.deleteBook(id);

        // Assert
        verify(bookRepository).existsById(id);
        verify(bookRepository).deleteById(id);
    }

    @Test
    void testDeleteBook_NotFound() {
        // Arrange
        BookService service = new BookService(bookRepository);
        Long id = 99L;
        when(bookRepository.existsById(id)).thenReturn(false);

        // Act + Assert
        RuntimeException ex = assertThrows(RuntimeException.class, () -> service.deleteBook(id));
        assertTrue(ex.getMessage().contains("Book not found with id: " + id));
        verify(bookRepository).existsById(id);
        verify(bookRepository, never()).deleteById(id);
    }

}
