package org.tech.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import dbConnection.DBconnection;

@WebServlet("/RegistrationController")
public class RegistrationController extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String role = request.getParameter("role");

        try {

            Connection conn =
                    DBconnection.getConnection();

            // CHECK EMAIL EXISTS
            String checkQuery =
                    "select * from users where email=?";

            PreparedStatement checkStmt =
                    conn.prepareStatement(checkQuery);

            checkStmt.setString(1, email);

            ResultSet rs =
                    checkStmt.executeQuery();

            // USER ALREADY EXISTS
            if (rs.next()) {

                response.sendRedirect(
                    "Register.html?msg=exists"
                );

            } else {

                // INSERT USER
                String insertQuery =
                    "insert into users(name,email,password,role) values(?,?,?,?)";

                PreparedStatement stmt =
                        conn.prepareStatement(insertQuery);

                stmt.setString(1, name);
                stmt.setString(2, email);
                stmt.setString(3, password);
                stmt.setString(4, role);

                int i = stmt.executeUpdate();

                if (i > 0) {

                    response.sendRedirect(
                        "login.html"
                    );

                } else {

                    response.sendRedirect(
                        "register.html?msg=fail"
                    );
                }
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}