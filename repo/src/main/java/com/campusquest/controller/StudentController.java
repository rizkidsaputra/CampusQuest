package com.campusquest.controller;
import com.campusquest.model.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;

public class StudentController extends BaseController {
    @Override protected void doGet(HttpServletRequest r,HttpServletResponse s) throws IOException,ServletException {
        String path=r.getServletPath();
        try {
            switch(path) {
                case "/students" -> {
                    requireAsdos(r);
                    r.setAttribute("students",app().listStudents(actor(r)));
                    render(r,s,"students");
                }
                case "/progress" -> {
                    User user=app().getUser(actor(r));
                    int studentId=user instanceof Asdos ? id(r,"studentId") : actor(r);
                    loadStudent(r,studentId);
                    render(r,s,"progress");
                }
                default -> s.sendError(404);
            }
        } catch(RuntimeException ex) { handleError(r,s,ex); }
    }
}
