package model.TM.Book;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@AllArgsConstructor
@NoArgsConstructor
@Data
@ToString

public class BookUpdateTM {
    String title;
    String isbn;
    String author;
    String category;
    String publisher;
    String copyId;
    String condition;
    int noOfCopies;
    String available;


}
