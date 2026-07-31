package lk.kaushalya.ee.interceptors;

import jakarta.annotation.PostConstruct;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.InvocationContext;

public class AInterceptor {

    @PostConstruct
    public void init(InvocationContext ic)throws Exception {
        System.out.println("AInterceptor init() method called.......");
        ic.proceed();
    }

    @AroundInvoke
    public Object m(InvocationContext ic) throws Exception {
        System.out.println("AInterceptor m() method started.......");
        Object process = ic.proceed();
        System.out.println("AInterceptor m() method ended.......");
        return process;
    }

}
