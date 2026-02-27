package model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString

public class Member {
        String memberId;
        String name;
        LocalDate dob;
        String address;
        int telephone;
        String memType;
        LocalDate regDate;
        LocalDate expDate;
        String memStatus;

}
