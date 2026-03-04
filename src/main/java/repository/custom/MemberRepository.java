package repository.custom;

import model.Member;
import repository.CrudRepository;

import java.sql.SQLException;
import java.util.List;

public interface MemberRepository extends CrudRepository<Member, String> {
    String getLastMemberId() throws SQLException;


}
