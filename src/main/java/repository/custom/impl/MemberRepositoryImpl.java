package repository.custom.impl;

import model.Member;
import repository.custom.MemberRepository;
import utill.CrudUtil;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MemberRepositoryImpl implements MemberRepository {
    @Override
    public boolean create(Member member) throws SQLException {
            return CrudUtil.execute("INSERT INTO member VALUES(?,?,?,?,?,?,?,?,?)" ,
                    member.getMemberId(),
                    member.getName(),
                    member.getDob(),
                    member.getAddress(),
                    member.getTelephone(),
                    member.getMemType(),
                    member.getRegDate(),
                    member.getExpDate(),
                    member.getMemStatus()

            );

    }

    @Override
    public boolean update(Member member) throws SQLException {

        return CrudUtil.execute("UPDATE member SET  FullName = ? , DOB = ? , Address = ? , Phone = ? , MembershipType = ? , RegistrationDate = ? , ExpiryDate = ? , MemberStatus = ? WHERE MemberId = ?",
                member.getName(),
                member.getDob(),
                member.getAddress(),
                member.getTelephone(),
                member.getMemType(),
                member.getRegDate(),
                member.getExpDate(),
                member.getMemStatus(),
                member.getMemberId()
        );

    }

    @Override
    public boolean deleteById(String memberId) throws SQLException {

        return CrudUtil.execute("DELETE FROM member WHERE MemberId = ?",memberId);

    }

    @Override
    public Member getById(String memId) throws SQLException {

        ResultSet resultSet = CrudUtil.execute("SELECT * FROM member WHERE MemberId = ? ", memId);

        resultSet.next();

        Member member = new Member(
                resultSet.getString(1),
                resultSet.getString(2),
                resultSet.getDate(3).toLocalDate(),
                resultSet.getString(4),
                resultSet.getInt(5),
                resultSet.getString(6),
                resultSet.getDate(7).toLocalDate(),
                resultSet.getDate(8).toLocalDate(),
                resultSet.getString(9)
        );


        return member ;

    }

    @Override
    public List<Member> getAll() throws SQLException {

        ResultSet resultSet = CrudUtil.execute("SELECT * FROM member");

        ArrayList<Member> memberArrayList = new ArrayList<>();

        while(resultSet.next()){

            Member customer = new Member(
                    resultSet.getString(1),
                    resultSet.getString(2),
                    resultSet.getDate(3).toLocalDate(),
                    resultSet.getString(4),
                    resultSet.getInt(5),
                    resultSet.getString(6),
                    resultSet.getDate(7).toLocalDate(),
                    resultSet.getDate(8).toLocalDate(),
                    resultSet.getString(9)
            );

            memberArrayList.add(customer);
        }

        return memberArrayList;

    }

    @Override
    public String getLastMemberId() throws SQLException {

        ResultSet resultSet = CrudUtil.execute("SELECT MemberId FROM member ORDER BY MemberId DESC LIMIT 1;");
        if(resultSet.next()){
            String lastId = resultSet.getString(1);
            return lastId;
        }

        return null;

    }
}
