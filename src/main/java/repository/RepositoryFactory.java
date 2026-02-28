package repository;

import repository.custom.impl.BookRepositoryImpl;
import repository.custom.impl.MemberRepositoryImpl;
import utill.RepositoryType;

public class RepositoryFactory {

    private static RepositoryFactory instance;

    private RepositoryFactory(){}

    public static RepositoryFactory getInstance(){
        return instance == null ? instance = new RepositoryFactory() : instance;
    }

    public <T extends SuperRepository>T getRepositoryType(RepositoryType repositoryType){

        switch (repositoryType){
            case MEMBER:
                return (T) new MemberRepositoryImpl();
            case BOOK:
                return (T) new BookRepositoryImpl();
            default:
                return null;
        }
    }
}
