package service;

import service.custom.RentalService;
import service.custom.impl.BookServiceImpl;
import service.custom.impl.MemberServiceImpl;
import service.custom.impl.RentalServiceImpl;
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
            case RENTAL:
                return (T) new RentalServiceImpl();
            default:
                return null;
        }
    }
}
