package lk.kaushalya.ee.ejb;

import jakarta.annotation.PostConstruct;
import jakarta.ejb.Singleton;
import jakarta.ejb.Stateless;
import jakarta.interceptor.Interceptors;
import lk.kaushalya.ee.interceptors.AInterceptor;
import lk.kaushalya.ee.interceptors.TestInterceptor;

@Stateless
@Interceptors({TestInterceptor.class, AInterceptor.class})
public class UserSessionBean {

    @PostConstruct
    public void init(){
        System.out.println("UserSessionBean init() method called");
    }

    public String doAction(String name , int age){
        System.out.println("UserSessionBean doAction() method started");
        System.out.println("UserSessionBean doAction() --> name: " + name+" age: "+age);
        System.out.println("UserSessionBean doAction() method ended");
        return "Action completed for " + name;
    }
}
