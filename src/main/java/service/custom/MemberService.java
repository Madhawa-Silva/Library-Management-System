package service.custom;

import model.Member;
import service.SuperService;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.Locale;

public interface MemberService extends SuperService {
    boolean addMember(Member member) throws SQLException;
    boolean deleteMember(String id) throws SQLException;
    Member searchMemberById(String id) throws SQLException;
    List<Member> getAll() throws SQLException;
    public int getAge(LocalDate dob);
    String generateMemberId() throws SQLException;
    boolean update(Member updatedMember) throws SQLException;

    List<String> getAllCustomerId() throws SQLException;
}
