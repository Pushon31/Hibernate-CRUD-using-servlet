/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.samstheboss.newhibernate.servlet;

import com.samstheboss.newhibernate.Dao.StudentDao;
import com.samstheboss.newhibernate.entity.Student;
import jakarta.servlet.ServletConfig;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.Date;

/**
 *
 * @author Pushon31
 */
@WebServlet(name = "StudentServlet", urlPatterns = {"/students", "/students/*"})

public class StudentServlet extends HttpServlet {

    private StudentDao studentDao;

    @Override
    public void init() throws ServletException {
        studentDao = new StudentDao();
    }

 @Override
protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    String action = req.getPathInfo(); // "/new", "/edit", "/delete", null
    if (action == null) action = "/";  // default

    switch (action) {
        case "/new":
            showNewForm(req, resp);
            break;
        case "/edit":
            showEditForm(req, resp);
            break;
        case "/delete":
            delete(req, resp);
            break;
        default:
            list(req, resp);
            break;
    }
}


@Override
protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    String action = req.getPathInfo(); // "/insert" or "/update"
    if(action == null) action = "/";

    switch(action) {
        case "/insert":
            insert(req, resp);
            break;
        case "/update":
            update(req, resp);
            break;
        default:
            resp.sendRedirect(req.getContextPath() + "/students");
            break;
    }
}


    private void list(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setAttribute("students", studentDao.findAll());
        req.getRequestDispatcher("/WEB-INF/views/student-list.jsp").forward(req, resp);
    }

    private void showNewForm(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setAttribute("student", new Student());
        req.setAttribute("action", "insert");
        req.getRequestDispatcher("/WEB-INF/views/student-form.jsp").forward(req, resp);
    }

private void showEditForm(HttpServletRequest req, HttpServletResponse resp) 
        throws ServletException, IOException {
    try {
        int id = Integer.parseInt(req.getParameter("id"));
        Student student = studentDao.findById(id);

        if (student != null) {
            req.setAttribute("student", student);
            req.setAttribute("action", "update");
            req.getRequestDispatcher("/WEB-INF/views/student-form.jsp")
               .forward(req, resp);
        } else {
            resp.sendRedirect(req.getContextPath() + "/students");
        }
    } catch (NumberFormatException e) {
        resp.sendRedirect(req.getContextPath() + "/students");
    }
}


private void insert(HttpServletRequest req, HttpServletResponse resp) 
        throws ServletException, IOException {

    try {
       
        String name = req.getParameter("name");
        String email = req.getParameter("email");
        String address = req.getParameter("address");
        String phone = req.getParameter("phone");

     
        String dobStr = req.getParameter("dob"); 
        Date dob = new SimpleDateFormat("yyyy-MM-dd").parse(dobStr);

        double cgpa = Double.parseDouble(req.getParameter("cgpa"));
        boolean isActive = Boolean.parseBoolean(req.getParameter("isActive"));

        LocalDate createdAt = LocalDate.now();

        Student student = new Student(name, email, address, phone, dob, cgpa, isActive, createdAt);

        studentDao.save(student);

        resp.sendRedirect(req.getContextPath() + "/students");

    } catch (Exception e) {
        e.printStackTrace();
        req.setAttribute("errorMessage", "Error inserting student: " + e.getMessage());
        req.getRequestDispatcher("/WEB-INF/views/student-form.jsp").forward(req, resp);
    }
}

private void update(HttpServletRequest req, HttpServletResponse resp) 
        throws ServletException, IOException {

    try {
        int id = Integer.parseInt(req.getParameter("id"));
        String name = req.getParameter("name");
        String email = req.getParameter("email");
        String address = req.getParameter("address");
        String phone = req.getParameter("phone");
        Date dob = new SimpleDateFormat("yyyy-MM-dd").parse(req.getParameter("dob"));
        double cgpa = Double.parseDouble(req.getParameter("cgpa"));
        boolean isActive = Boolean.parseBoolean(req.getParameter("isActive"));

        LocalDate createdAt = LocalDate.parse(req.getParameter("createdAt")); // যদি form এ থাকে

        Student student = new Student(name, email, address, phone, dob, cgpa, isActive, createdAt);
        student.setId(id);

        studentDao.update(student);

        resp.sendRedirect(req.getContextPath() + "/students");

    } catch (Exception e) {
        e.printStackTrace();
        req.setAttribute("errorMessage", "Error updating student: " + e.getMessage());
        req.getRequestDispatcher("/WEB-INF/views/student-form.jsp").forward(req, resp);
    }
}

private void delete(HttpServletRequest req, HttpServletResponse resp) 
        throws ServletException, IOException {
    
    try {
        int id = Integer.parseInt(req.getParameter("id"));

       
        studentDao.delete(id);

        resp.sendRedirect(req.getContextPath() + "/students");

    } catch (Exception e) {
        e.printStackTrace();
        resp.sendRedirect(req.getContextPath() + "/students");
    }
}


}
