package com.campusquest.controller;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;

public class SubmissionController extends BaseController {
    @Override protected void doGet(HttpServletRequest r,HttpServletResponse s) throws IOException,ServletException {
        if(!r.getServletPath().equals("/submissions")) { s.sendError(404); return; }
        try {
            requireAsdos(r);
            r.setAttribute("submissions",app().listSubmissions(actor(r)));
            render(r,s,"submissions");
        } catch(RuntimeException ex) { handleError(r,s,ex); }
    }
    @Override protected void doPost(HttpServletRequest r,HttpServletResponse s) throws IOException,ServletException {
        String path=r.getServletPath();
        try {
            switch(path) {
                case "/quest/start" -> {
                    int q=id(r,"id");
                    app().startQuest(actor(r),q);
                    flashAndRedirect(r,s,"Perubahan berhasil disimpan.","/quest?id="+q);
                }
                case "/quest/submit" -> {
                    int q=id(r,"id");
                    app().submit(actor(r),q,input(r,"url"));
                    flashAndRedirect(r,s,"Perubahan berhasil disimpan.","/quest?id="+q);
                }
                case "/grade" -> {
                    requireAsdos(r);
                    int score;
                    try { score=Integer.parseInt(input(r,"score")); }
                    catch(NumberFormatException ex) { throw new IllegalArgumentException("Nilai harus berupa bilangan bulat 0–100."); }
                    app().grade(actor(r),id(r,"studentId"),id(r,"questId"),score);
                    flashAndRedirect(r,s,"Perubahan berhasil disimpan.","/submissions");
                }
                default -> s.sendError(404);
            }
        } catch(RuntimeException ex) { handleError(r,s,ex); }
    }
}
