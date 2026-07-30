package lk.kaushalya.ee.interceptors;

import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.InvocationContext;

public class TestInterceptor {

    @AroundInvoke
    public Object m(InvocationContext ic) throws Exception {
        System.out.println("TestInterceptor m() method started.......");
        Object process = ic.proceed();
        System.out.println("TestInterceptor m() method ended.......");
        return process;
    }
}
