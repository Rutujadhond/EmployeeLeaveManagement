<%@ page import="java.sql.*" %>

<%
ResultSet rs = (ResultSet) request.getAttribute("data");

/* COUNTERS */

int totalLeaves = 0;
int pendingLeaves = 0;
int approvedLeaves = 0;
int rejectedLeaves = 0;
%>

<!DOCTYPE html>
<html lang="en">

<head>

<meta charset="UTF-8">

<meta name="viewport"
	content="width=device-width, initial-scale=1.0">

<title>Employee Dashboard</title>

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
	display:flex;
	background:#eef2f7;
	min-height:100vh;
}

/* SIDEBAR */

.sidebar{
	width:260px;
	min-height:100vh;
	background:linear-gradient(to bottom,#16233b,#0f172a);
	padding:30px 20px;
	position:fixed;
	left:0;
	top:0;
}

.sidebar h1{
	color:white;
	text-align:center;
	margin-bottom:40px;
	font-size:36px;
}

.sidebar a{
	display:block;
	color:white;
	text-decoration:none;
	padding:15px 18px;
	margin-bottom:12px;
	border-radius:10px;
	font-size:17px;
	transition:0.3s;
}

.sidebar a i{
	margin-right:10px;
}

.sidebar a:hover{
	background:rgba(255,255,255,0.1);
	padding-left:24px;
}

/* MAIN */

.main{
	margin-left:260px;
	width:calc(100% - 260px);
	padding:30px;
}

/* TOPBAR */

.topbar{
	background:white;
	padding:25px 30px;
	border-radius:18px;
	display:flex;
	justify-content:space-between;
	align-items:center;
	box-shadow:0 4px 12px rgba(0,0,0,0.08);
}

.topbar h2{
	font-size:35px;
	color:#16233b;
}

/* CARDS */

.cards{
	display:grid;
	grid-template-columns:repeat(4,1fr);
	gap:20px;
	margin-top:25px;
}

.card{
	background:white;
	padding:30px;
	border-radius:18px;
	box-shadow:0 4px 12px rgba(0,0,0,0.08);
	transition:0.3s;
}

.card:hover{
	transform:translateY(-5px);
}

.card h3{
	color:#6b7280;
	margin-bottom:15px;
	font-size:20px;
}

.card h1{
	font-size:42px;
	color:#16233b;
}

/* TABLE SECTION */

.table-section{
	background:white;
	margin-top:30px;
	padding:30px;
	border-radius:18px;
	box-shadow:0 4px 12px rgba(0,0,0,0.08);
	overflow-x:auto;
}

.table-section h2{
	margin-bottom:20px;
	color:#16233b;
}

/* TABLE */

table{
	width:100%;
	border-collapse:collapse;
}

table th{
	background:#16233b;
	color:white;
	padding:16px;
	text-align:center;
}

table td{
	padding:14px;
	border-bottom:1px solid #ddd;
	text-align:center;
}

table tr:hover{
	background:#f9fafb;
}

/* STATUS */

.pending{
	color:#d97706;
	font-weight:bold;
}

.approved{
	color:#16a34a;
	font-weight:bold;
}

.rejected{
	color:#dc2626;
	font-weight:bold;
}

/* BUTTONS */

.btn{
	padding:8px 14px;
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

/* RESPONSIVE */

@media(max-width:900px){

	.cards{
		grid-template-columns:1fr;
	}

	.sidebar{
		width:220px;
	}

	.main{
		margin-left:220px;
		width:calc(100% - 220px);
	}
}

</style>

</head>

<body>

<!-- SIDEBAR -->

<div class="sidebar">

	<h1>Employee</h1>

	<a href="#">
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

<!-- MAIN -->

<div class="main">

	<!-- TOPBAR -->

	<div class="topbar">

		<h2>Employee Dashboard</h2>

		<h3>Welcome Employee</h3>

	</div>

	<%
	
	/* COUNT LEAVES */

	while(rs.next()){

		totalLeaves++;

		String status = rs.getString("status");

		if(status.equalsIgnoreCase("Pending")){

			pendingLeaves++;

		}else if(status.equalsIgnoreCase("Approved")){

			approvedLeaves++;

		}else{

			rejectedLeaves++;

		}
	}

	/* RESET RESULTSET */

	rs.beforeFirst();

	%>

	<!-- CARDS -->

	<div class="cards">

		<div class="card">

			<h3>Total Leaves</h3>

			<h1><%= totalLeaves %></h1>

		</div>

		<div class="card">

			<h3>Pending Leaves</h3>

			<h1><%= pendingLeaves %></h1>

		</div>

		<div class="card">

			<h3>Approved Leaves</h3>

			<h1><%= approvedLeaves %></h1>

		</div>

		<div class="card">

			<h3>Rejected Leaves</h3>

			<h1><%= rejectedLeaves %></h1>

		</div>

	</div>

	<!-- TABLE -->

	<div class="table-section">

		<h2>My Leave Records</h2>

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

</div>

</body>

</html>