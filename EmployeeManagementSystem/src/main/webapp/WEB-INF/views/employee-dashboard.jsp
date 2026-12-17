
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>
    <title>EMS - Employee Dashboard</title>
    <meta name="viewport" content="width=device-width, initial-scale=1">

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">

    <style>
        body {
            background: #f4f6fb;
            font-family: Arial, sans-serif;
        }

        .navbar {
            background: #5145cd;
            padding: 15px 30px;
        }

        .navbar-brand {
            color: white;
            font-weight: bold;
        }

        .navbar-brand:hover {
            color: white;
        }

        .dashboard {
            max-width: 900px;
            margin: 40px auto;
            padding: 15px;
        }

        .profile-card {
            background: white;
            padding: 30px;
            border-radius: 12px;
            box-shadow: 0 3px 15px rgba(0,0,0,0.08);
        }

        .profile-card h3 {
            color: #5145cd;
            margin-bottom: 25px;
        }

        .detail {
            padding: 13px 5px;
            border-bottom: 1px solid #eee;
        }

        .detail strong {
            color: #444;
        }

        .actions {
            margin-top: 25px;
            display: flex;
            gap: 12px;
            flex-wrap: wrap;
        }
    </style>
</head>

<body>

<nav class="navbar">
    <div class="container-fluid">

        <a class="navbar-brand" href="#">
            Employee Management System
        </a>

        <a href="${pageContext.request.contextPath}/logout"
           class="btn btn-light">
            Logout
        </a>

    </div>
</nav>

<div class="dashboard">

    <div class="profile-card">

        <h3>Welcome, ${employee.employeeName}!</h3>

        <p class="text-muted">
            Here you can view your personal and employment details.
        </p>

        <hr>

        <div class="detail">
            <strong>Employee ID:</strong>
            ${employee.employeeId}
        </div>

        <div class="detail">
            <strong>Employee Name:</strong>
            ${employee.employeeName}
        </div>

        <div class="detail">
            <strong>Email:</strong>
            ${employee.email}
        </div>

        <div class="detail">
            <strong>Department:</strong>
            ${employee.department}
        </div>

        <div class="detail">
            <strong>Designation:</strong>
            ${employee.designation}
        </div>

        <div class="detail">
            <strong>Salary:</strong>
            ₹${employee.salary}
        </div>

        <div class="detail">
            <strong>Contact:</strong>
            ${employee.contact}
        </div>

        <div class="detail">
            <strong>Address:</strong>
            ${employee.address}
        </div>

        <div class="detail">
            <strong>Joining Date:</strong>
            ${employee.joiningDate}
        </div>

        <div class="actions">

            <a href="${pageContext.request.contextPath}/employee/update-profile"
               class="btn btn-primary">
                Update Profile
            </a>

            <a href="${pageContext.request.contextPath}/employee/change-password"
               class="btn btn-warning">
                Change Password
            </a>

        </div>

    </div>

</div>

</body>
</html>
