package model.TM.Book;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@AllArgsConstructor
@NoArgsConstructor
@Data
@ToString

public class BookTM {
    String title;
    String isbn;
    String author;
    String category;
    String publisher;
    int bookCount;
}
