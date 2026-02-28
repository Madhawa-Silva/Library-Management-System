package service.custom;

import model.Member;
import service.SuperService;

import java.time.LocalDate;
import java.util.List;
import java.util.Locale;

public interface MemberService extends SuperService {
    boolean addMember(Member member);
    boolean deleteMember(String id);
    Member searchMemberById(String id);
    List<Member> getAll();
    public int getAge(LocalDate dob);
    String generateMemberId();
}
