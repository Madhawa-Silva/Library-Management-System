package service.custom.impl;

import model.Member;
import repository.RepositoryFactory;
import repository.custom.MemberRepository;
import service.custom.MemberService;
import utill.RepositoryType;

import java.sql.SQLException;
import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;

public class MemberServiceImpl implements MemberService {

    MemberRepository memberRepository = RepositoryFactory.getInstance().getRepositoryType(RepositoryType.MEMBER);

    @Override
    public boolean addMember(Member member) throws SQLException {
        return memberRepository.create(member);
    }

    @Override
    public boolean deleteMember(String id) throws SQLException {
        return memberRepository.deleteById(id);
    }

    @Override
    public Member searchMemberById(String id) throws SQLException {
        return memberRepository.getById(id);
    }

    @Override
    public List<Member> getAll() throws SQLException {
        return memberRepository.getAll();
    }

    public int getAge(LocalDate dob){
        LocalDate currentDate = LocalDate.now();

        if(dob!=null){
            int years = Period.between(dob , currentDate).getYears();
            return years;
        }
        return 0;
    }

    public String getLastMemberId() throws SQLException {
        return memberRepository.getLastMemberId();
    }

    public String generateMemberId() throws SQLException {
        String lastMemberId = getLastMemberId();

        if(lastMemberId == null || lastMemberId.isEmpty()){
            return "M001";
        }

        int id = Integer.parseInt(lastMemberId.substring(1));
        id++;

        String newMemberId = String.format("M%03d",id);
        return  newMemberId;

    }

    @Override
    public boolean update(Member updatedMember) throws SQLException {
        return memberRepository.update(updatedMember);
    }

    @Override
    public List<String> getAllCustomerId() throws SQLException {
        List<Member> all = getAll();

        ArrayList<String> idList = new ArrayList<>();

        for(Member member: all){
            idList.add(member.getMemberId());

        }

        return idList;
    }


}
