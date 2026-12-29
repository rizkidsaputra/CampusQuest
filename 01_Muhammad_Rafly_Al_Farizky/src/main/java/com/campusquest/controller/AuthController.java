package com.campusquest.controller;
import com.campusquest.exception.*;
import com.campusquest.model.User;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.UUID;

public class AuthController extends BaseController {
    @Override protected void doGet(HttpServletRequest r,HttpServletResponse s) throws IOException,ServletException {
        String path=r.getServletPath();
        if(!path.equals("/login")) { s.sendError(404); return; }
        try {
            if(r.getSession().getAttribute("userId")!=null) redirect(r,s,"/dashboard");
            else render(r,s,"login");
        } catch(RuntimeException ex) { handleError(r,s,ex); }
    }
    @Override protected void doPost(HttpServletRequest r,HttpServletResponse s) throws IOException,ServletException {
        String path=r.getServletPath();
        try {
            if(path.equals("/login")) {
                User user=app().authenticate(input(r,"username"),input(r,"password"));
                r.getSession().invalidate();
                HttpSession session=r.getSession(true);
                session.setAttribute("userId",user.getId());
                session.setAttribute("role",user.getRole().name());
                session.setAttribute("csrf",UUID.randomUUID().toString());
                redirect(r,s,"/dashboard");
            } else if(path.equals("/logout")) {
                Object savedTheme=r.getSession().getAttribute("theme");
                r.getSession().invalidate();
                if("dark".equals(savedTheme) || "light".equals(savedTheme)) {
                    r.getSession(true).setAttribute("theme",savedTheme);
                }
                redirect(r,s,"/login");
            } else if(path.equals("/theme")) {
                String requested=r.getParameter("mode");
                String nextTheme;
                if("dark".equals(requested) || "light".equals(requested)) {
                    nextTheme=requested;
                } else {
                    nextTheme="dark".equals(resolveTheme(r)) ? "light" : "dark";
                }
                r.getSession().setAttribute("theme",nextTheme);
                Cookie cookie=new Cookie(THEME_COOKIE,nextTheme);
                cookie.setHttpOnly(true);
                cookie.setPath(r.getContextPath().isEmpty() ? "/" : r.getContextPath());
                cookie.setMaxAge(365*24*60*60);
                s.addCookie(cookie);
                redirect(r,s,safeNext(r));
            } else {
                s.sendError(404);
            }
        } catch(UnauthorizedException ex) {
            r.setAttribute("error","Username atau password salah.");
            s.setStatus(401);
            render(r,s,"login");
        } catch(IllegalArgumentException ex) {
            r.setAttribute("error",ex.getMessage());
            s.setStatus(400);
            render(r,s,"login");
        } catch(DataAccessException ex) {
            handleError(r,s,ex);
        }
    }
    private String safeNext(HttpServletRequest r) {
        String fallback=r.getSession().getAttribute("userId")!=null ? "/dashboard" : "/login";
        String next=r.getParameter("next");
        if(next==null || !next.startsWith("/") || next.startsWith("//")
            || next.contains("://") || next.contains("\\") || next.contains("\r") || next.contains("\n")) {
            return fallback;
        }
        return next;
    }
}
