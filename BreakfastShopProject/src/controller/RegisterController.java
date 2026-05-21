
package controller;

import java.io.IOException;

import dao.MemberDao;
import entity.Member;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/RegisterController")
public class RegisterController extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        Member member = new Member();

        member.setName(request.getParameter("name"));
        member.setUsername(request.getParameter("username"));
        member.setPassword(request.getParameter("password"));
        member.setPhone(request.getParameter("phone"));

        MemberDao dao = new MemberDao();

        dao.add(member);

        response.sendRedirect("login.jsp");
    }
}
