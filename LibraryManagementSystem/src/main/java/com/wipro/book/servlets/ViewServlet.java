package com.wipro.book.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;

import com.wipro.book.bean.BookBean;

@WebServlet("/ViewServlet")
public class ViewServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession();
        BookBean bookBean = (BookBean) session.getAttribute("book");

        out.print("<html><body>");

        if (bookBean != null) {
            out.print("<h2>Book Details</h2>");
            out.print("Book Title: " + bookBean.getBookName() + "<br>");
            out.print("Author Name: " + bookBean.getAuthor().getAuthorCode() + "<br>");
            out.print("ISBN: " + bookBean.getIsbn() + "<br>");
            out.print("Book Type: " + bookBean.getBookType() + "<br>");
            out.print("Cost: " + bookBean.getCost() + "<br>");
        }

        out.print("</body></html>");
    }
}