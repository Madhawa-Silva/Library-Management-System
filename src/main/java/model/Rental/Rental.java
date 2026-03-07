package model.Rental;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString

public class Rental {
    String rentalId;
    String memId;
    String bookCopyId;
    LocalDate issueDate;
    LocalDate dueDate;
    LocalDate returnDate;
    String rentalStatus;
}
