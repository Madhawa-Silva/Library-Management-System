package model.TM.Book;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Data
@ToString

public class RentalCart {
    String copyId;
    String title;
    String category;
    String author;
    String isbn;
    LocalDate dueDate;
}

