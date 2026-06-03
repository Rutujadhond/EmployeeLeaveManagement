package org.tech.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpServletRequest;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import dbConnection.DBconnection;

@WebServlet("/pending")
public class pending extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        out.println("""

<!DOCTYPE html>
<html lang="en">

<head>

<meta charset="UTF-8">

<meta name="viewport"
content="width=device-width, initial-scale=1.0">

<title>Pending Leaves</title>

<link rel="stylesheet"
href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css">

<style>

*{
margin:0;
padding:0;
box-sizing:border-box;
font-family:Arial,sans-serif;
}

body{
background:#f4f6fb;
padding:40px;
}

.heading{
display:flex;
justify-content:space-between;
align-items:center;
margin-bottom:30px;
}

.heading h1{
font-size:38px;
color:#16233b;
}

.back-btn{
background:black;
color:white;
padding:10px 20px;
text-decoration:none;
border-radius:6px;
font-weight:bold;
}

.back-btn:hover{
background:#333;
}

table{
width:100%;
border-collapse:collapse;
background:white;
border-radius:12px;
overflow:hidden;
box-shadow:0 4px 12px rgba(0,0,0,0.1);
}

th{
background:#16233b;
color:white;
padding:18px;
text-align:left;
}

td{
padding:15px;
border-bottom:1px solid #ddd;
}

tr:hover{
background:#f9fafb;
}

.pending{
color:orange;
font-weight:bold;
}

.no-data{
text-align:center;
font-size:22px;
margin-top:40px;
color:red;
}

</style>

</head>

<body>

<div class="heading">

<h1>Pending Leave Requests</h1>

<a href="admin.html" class="back-btn">
Back
</a>

</div>

<table>

<tr>

<th>ID</th>
<th>Leave Type</th>
<th>From Date</th>
<th>To Date</th>
<th>Reason</th>
<th>Status</th>

</tr>

""");

        try {

            Connection con = DBconnection.getConnection();

            PreparedStatement ps = con.prepareStatement(

                    "SELECT * FROM leaves WHERE LOWER(status)='pending'"

            );

            ResultSet rs = ps.executeQuery();

            boolean found = false;

            while (rs.next()) {

                found = true;

                out.println("""

<tr>

<td>
""" + rs.getInt("id") + """
</td>

<td>
""" + rs.getString("leave_type") + """
</td>

<td>
""" + rs.getDate("from_date") + """
</td>

<td>
""" + rs.getDate("to_date") + """
</td>

<td>
""" + rs.getString("reason") + """
</td>

<td class='pending'>
""" + rs.getString("status") + """
</td>

</tr>

""");
            }

            if (!found) {

                out.println("""

<tr>

<td colspan='6'
style='text-align:center;
padding:30px;
font-size:22px;
color:red;'>

No Pending Leaves Found

</td>

</tr>

""");
            }

        } catch (Exception e) {

            out.println("""

<h2 style='color:red;'>

Exception Occurred :

</h2>

<pre>

""" + e + """

</pre>

""");

            e.printStackTrace();
        }

        out.println("""

</table>

</body>

</html>

""");
    }
}