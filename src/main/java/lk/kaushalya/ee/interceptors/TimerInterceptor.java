package lk.kaushalya.ee.interceptors;

import jakarta.ejb.Timer;
import jakarta.interceptor.AroundTimeout;
import jakarta.interceptor.InvocationContext;

public class TimerInterceptor {

    @AroundTimeout
    public Object aroundTimeout(InvocationContext ic)throws Exception{
        System.out.println("TimerInterceptor: Around Timeout Start");
        Timer timer = (Timer) ic.getTimer();
        System.out.println("TimerInterceptor: Timer Info: " + timer.getInfo());
        System.out.println("TimerInterceptor: Next Fire Time: " + timer.getNextTimeout());
        return ic.proceed();
    }
}
