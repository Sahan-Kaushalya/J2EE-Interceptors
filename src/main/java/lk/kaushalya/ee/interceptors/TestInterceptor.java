package lk.kaushalya.ee.interceptors;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import jakarta.interceptor.AroundConstruct;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.InvocationContext;

import java.lang.reflect.Constructor;

public class TestInterceptor {


    public TestInterceptor(){
        System.out.println("TestInterceptor constructor called.......");
    }

    @PostConstruct
    public void init(InvocationContext ic)throws Exception {
        System.out.println("TestInterceptor init() method called.......");
        ic.proceed();
    }

    @AroundConstruct
    public void construct(InvocationContext ic)throws Exception {
        System.out.println("TestInterceptor AroundConstruct() method called.......");
        ic.proceed();
        System.out.println("Target object initialized."+ic.getTarget());
//        Constructor<?> constructor = ic.getConstructor();
//        System.out.println("Constructor: " + constructor.getName());
    }


    @AroundInvoke
    public Object m(InvocationContext ic) throws Exception {
        System.out.println("TestInterceptor m() method started.......");
        Object[] parameters = ic.getParameters();
        for (Object parameter : parameters) {
            System.out.println("Parameter: " + parameter);
        }
        parameters[0] ="Ishara";
        Object process = ic.proceed();
        System.out.println("TestInterceptor m() method ended.......");
        return process;
    }

    @PreDestroy
    public void destroy(){
        System.out.println("TestInterceptor destroy() method called.......");
    }


//    @AroundInvoke
//    public Object abs(InvocationContext ic) throws Exception {
//        System.out.println("TestInterceptor abs() method started.......");
//        Object process = ic.proceed();
//        System.out.println("TestInterceptor abs() method ended.......");
//        return process;
//    }

}
