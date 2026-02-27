package service.custom.impl;

import model.Member;
import repository.RepositoryFactory;
import repository.custom.MemberRepository;
import service.custom.MemberService;
import utill.RepositoryType;

import java.time.LocalDate;
import java.time.Period;
import java.util.List;

public class MemberServiceImpl implements MemberService {

    MemberRepository memberRepository = RepositoryFactory.getInstance().getRepositoryType(RepositoryType.MEMBER);

    @Override
    public boolean addMember(Member member) {
        return memberRepository.create(member);
    }

    @Override
    public boolean deleteMember(String id) {
        return memberRepository.deleteById(id);
    }

    @Override
    public Member searchMemberById(String id) {
        return memberRepository.getById(id);
    }

    @Override
    public List<Member> getAll() {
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
}
