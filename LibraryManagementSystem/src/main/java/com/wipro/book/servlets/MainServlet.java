package com.wipro.book.servlets;

import java.io.IOException;

import com.wipro.book.bean.BookBean;
import com.wipro.book.dao.AuthorDAO;
import com.wipro.book.service.Administrator;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/MainServlet")
public class MainServlet extends HttpServlet { 

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String operation = request.getParameter("operation");

        if ("AddBook".equals(operation)) {
            String result = addBook(request);

            if ("SUCCESS".equals(result)) {
                response.sendRedirect("menu.html");
            } else if ("INVALID".equals(result)) {
                response.sendRedirect("Invalid.html");
            } else {
                response.sendRedirect("failure.html");
            }
        }
    }

    private String addBook(HttpServletRequest request) {

        BookBean bookBean = new BookBean();

        
        
        bookBean.setIsbn(request.getParameter("isbn"));
        bookBean.setBookName(request.getParameter("bookName"));

        try {
            float cost = Float.parseFloat(request.getParameter("cost"));
            bookBean.setCost(cost);
        } catch (Exception e) {
            return "INVALID";
        }

        String bookType = request.getParameter("bookType");
        if (bookType == null || bookType.isEmpty()) {
            return "INVALID";
        }
        bookBean.setBookType(bookType.charAt(0));

        String authorName = request.getParameter("authorName");
        AuthorDAO authorDAO = new AuthorDAO();
        bookBean.setAuthor(authorDAO.getAuthor(authorName));

        Administrator admin = new Administrator();
        return ((Administrator) admin).addBook(bookBean);
    }
}

