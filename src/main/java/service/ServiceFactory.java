package service;

import service.custom.impl.BookServiceImpl;
import service.custom.impl.MemberServiceImpl;
import utill.ServiceType;

public class ServiceFactory {

    private static ServiceFactory instance;

    private ServiceFactory(){}

    public static ServiceFactory getInstance(){
        return instance == null ? instance = new ServiceFactory() : instance ;
    }

    public <T extends SuperService>T getServiceType(ServiceType serviceType){

        switch (serviceType){
            case MEMBER:
                return (T) new MemberServiceImpl();
            case BOOK:
                return (T) new BookServiceImpl();
            default:
                return null;
        }
    }
}
