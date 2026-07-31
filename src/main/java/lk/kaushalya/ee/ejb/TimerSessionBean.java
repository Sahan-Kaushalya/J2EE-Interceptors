package lk.kaushalya.ee.ejb;

import jakarta.ejb.Schedule;
import jakarta.ejb.Stateless;
import jakarta.interceptor.Interceptors;
import lk.kaushalya.ee.interceptors.TimerInterceptor;

@Stateless
public class TimerSessionBean {

    @Schedule(hour = "*",minute = "20",info = "Report Generation Timer")
    @Interceptors({TimerInterceptor.class})
    public void generateReport(){
        System.out.println("TimerSessionBean: Generating Report");
    }
}
