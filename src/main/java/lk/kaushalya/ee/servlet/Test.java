package lk.kaushalya.ee.servlet;

import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lk.kaushalya.ee.ejb.UserSessionBean;

import java.io.IOException;

@WebServlet("/test")
public class Test extends HttpServlet {

    @EJB
    private UserSessionBean userSessionBean;
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("Test servlet service() method called.......");
        String result = userSessionBean.doAction("Sahan Kaushalya",22);
        System.out.println("Test servlet service() method ended.......");
        System.out.println("Result: " + result);
        System.out.println("===================================================");
    }
}
