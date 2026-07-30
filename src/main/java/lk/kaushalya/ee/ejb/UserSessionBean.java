package lk.kaushalya.ee.ejb;

import jakarta.ejb.Stateless;
import jakarta.interceptor.Interceptors;
import lk.kaushalya.ee.interceptors.TestInterceptor;

@Stateless
@Interceptors(TestInterceptor.class)
public class UserSessionBean {
    public String doAction(String name , int age){
        System.out.println("UserSessionBean doAction() method started");
        System.out.println("UserSessionBean doAction() --> name: " + name+" age: "+age);
        System.out.println("UserSessionBean doAction() method ended");
        return "Action completed for " + name;
    }
}
