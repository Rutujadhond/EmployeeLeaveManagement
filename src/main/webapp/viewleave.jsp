<%@ page import="java.sql.*" %>

<!DOCTYPE html>
<html lang="en">

<head>

<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">

<title>View Leaves</title>

<style>

*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family:Arial;
}

body{
    background:#f4f5f7;
    padding:30px;
}

/* SIDEBAR */

.sidebar {
	width: 260px;
	min-height: 100vh;
	background: linear-gradient(to bottom, #16233b, #0f172a);
	color: white;
	padding: 30px 20px;
	position: fixed;
	left: 0;
	top: 0;
}

.sidebar h1 {
	margin-bottom: 40px;
	font-size: 38px;
	text-align: center;
	letter-spacing: 1px;
	color:white;
}

.sidebar a {
	display: block;
	color: white;
	text-decoration: none;
	padding: 16px 18px;
	margin-bottom: 12px;
	font-size: 17px;
	border-radius: 10px;
	transition: 0.3s;
}

.sidebar a i {
	margin-right: 12px;
}

.sidebar a:hover {
	background: rgba(255, 255, 255, 0.1);
	padding-left: 24px;
}
.main-content{
    margin-left:300px;
    padding:30px;
    width:calc(100% - 300px);
}

table{
    width:100%;
    border-collapse:collapse;
    background:white;
    border-radius:10px;
    overflow:hidden;
    box-shadow:0 4px 10px rgba(0,0,0,0.1);
}

.btn{
    padding:8px 14px;
    border:none;
    border-radius:5px;
    text-decoration:none;
    color:white;
    font-size:14px;
    margin-right:5px;
}

.edit{
    background:#3498db;
}

.delete{
    background:#e74c3c;
}

.edit:hover{
    background:#2980b9;
}

.delete:hover{
    background:#c0392b;
}
h1{
    margin-bottom:20px;
    color:#16233b;
}

table{
    width:100%;
    border-collapse:collapse;
    background:white;
}

th{
    background:#16233b;
    color:white;
    padding:15px;
}

td{
    padding:14px;
    border-bottom:1px solid #ddd;
    text-align:center;
}

tr:hover{
    background:#f1f1f1;
}

.pending{
    color:orange;
    font-weight:bold;
}


.approved{
    color:green;
    font-weight:bold;
}

.rejected{
    color:red;
    font-weight:bold;
}

.btn{
    padding:8px 14px;
    border:none;
    border-radius:5px;
    text-decoration:none;
    color:white;
    font-size:14px;
}

.edit{
    background:#3498db;
}

.delete{
    background:#e74c3c;
}

</style>

</head>

<body>

<!-- SIDEBAR -->

<div class="sidebar">

    <h1>Employee</h1>

    <a href="emp.html">
        <i class="fa-solid fa-gauge"></i>
        Dashboard
    </a>

    <a href="applyLeave.html">
        <i class="fa-solid fa-file-circle-plus"></i>
        Apply Leave
    </a>

    <a href="viewLeaveserv">
        <i class="fa-solid fa-eye"></i>
        View Leave
    </a>

    <a href="logoutServ">
        <i class="fa-solid fa-right-from-bracket"></i>
        Logout
    </a>

</div>

<!-- MAIN CONTENT -->

<div class="main-content">

    <h1>My Leave Records</h1>

    <table>

        <tr>
            <th>Leave Type</th>
            <th>From Date</th>
            <th>To Date</th>
            <th>Reason</th>
            <th>Status</th>
            <th>Actions</th>
        </tr>

        <%

        ResultSet rs =
            (ResultSet) request.getAttribute("data");

        while(rs.next()){

        %>

        <tr>

            <td>
                <%= rs.getString("leave_type") %>
            </td>

            <td>
                <%= rs.getString("from_date") %>
            </td>

            <td>
                <%= rs.getString("to_date") %>
            </td>

            <td>
                <%= rs.getString("reason") %>
            </td>

            <td>

            <%

            String status =
                rs.getString("status");

            if(status.equalsIgnoreCase("Pending")){

            %>

                <span class="pending">
                    Pending
                </span>

            <%

            }else if(status.equalsIgnoreCase("Approved")){

            %>

                <span class="approved">
                    Approved
                </span>

            <%

            }else{

            %>

                <span class="rejected">
                    Rejected
                </span>

            <%

            }

            %>

            </td>

            <td>

                <a href="editServ?id=<%= rs.getInt("id") %>"
                   class="btn edit">

                   Edit

                </a>

                <a href="deleteLeaveServ?id=<%= rs.getInt("id") %>"
                   class="btn delete">

                   Delete

                </a>

            </td>

        </tr>

        <%

        }

        %>

    </table>

</div>

</body>

</body>

</html>