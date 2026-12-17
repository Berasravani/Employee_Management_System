
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <title>EMS - Admin Dashboard</title>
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
            padding: 30px;
        }

        .dashboard-header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            flex-wrap: wrap;
            gap: 15px;
            margin-bottom: 25px;
        }

        .dashboard-header h2 {
            color: #333;
        }

        .stats-card {
            background: white;
            padding: 22px;
            border-radius: 10px;
            box-shadow: 0 3px 12px rgba(0,0,0,0.07);
            margin-bottom: 25px;
        }

        .table-container {
            background: white;
            padding: 20px;
            border-radius: 10px;
            box-shadow: 0 3px 12px rgba(0,0,0,0.07);
        }

        .table th {
            background: #5145cd;
            color: white;
            white-space: nowrap;
        }

        .table td {
            vertical-align: middle;
        }

        .search-form {
            display: flex;
            gap: 10px;
            margin-bottom: 20px;
        }

        @media(max-width: 768px) {
            .dashboard {
                padding: 15px;
            }

            .search-form {
                flex-direction: column;
            }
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

    <div class="dashboard-header">

        <div>
            <h2>Admin Dashboard</h2>
            <p class="text-muted">Manage your employees here.</p>
        </div>

        <a href="${pageContext.request.contextPath}/admin/add-employee"
           class="btn btn-primary">
            + Add Employee
        </a>

    </div>

    <c:if test="${param.success == 'added'}">
        <div class="alert alert-success">
            Employee added successfully!
        </div>
    </c:if>

    <c:if test="${param.success == 'updated'}">
        <div class="alert alert-success">
            Employee updated successfully!
        </div>
    </c:if>

    <c:if test="${param.success == 'deleted'}">
        <div class="alert alert-success">
            Employee deleted successfully!
        </div>
    </c:if>

    <c:if test="${param.error != null}">
        <div class="alert alert-danger">
            Unable to complete the requested operation.
        </div>
    </c:if>

    <div class="stats-card">
        <h5>Total Employees</h5>
        <h2 class="text-primary">
            ${employees.size()}
        </h2>
    </div>

    <div class="table-container">

        <h4 class="mb-3">Employee Details</h4>

        <form action="${pageContext.request.contextPath}/admin/search-employee"
              method="get"
              class="search-form">

            <input type="text"
                   name="keyword"
                   class="form-control"
                   placeholder="Search by name, email, department..."
                   value="${param.keyword}">

            <button type="submit" class="btn btn-primary">
                Search
            </button>

            <a href="${pageContext.request.contextPath}/admin/dashboard"
               class="btn btn-secondary">
                Clear
            </a>

        </form>

        <div class="table-responsive">

            <table class="table table-bordered table-hover">

                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Name</th>
                        <th>Email</th>
                        <th>Department</th>
                        <th>Designation</th>
                        <th>Salary</th>
                        <th>Contact</th>
                        <th>Address</th>
                        <th>Actions</th>
                    </tr>
                </thead>

                <tbody>

                    <c:forEach var="emp" items="${employees}">

                        <tr>
                            <td>${emp.employeeId}</td>
                            <td>${emp.employeeName}</td>
                            <td>${emp.email}</td>
                            <td>${emp.department}</td>
                            <td>${emp.designation}</td>
                            <td>${emp.salary}</td>
                            <td>${emp.contact}</td>
                            <td>${emp.address}</td>

                            <td>

                                <a href="${pageContext.request.contextPath}/admin/edit-employee?id=${emp.employeeId}"
                                   class="btn btn-sm btn-warning mb-1">
                                    Edit
                                </a>

                                <form action="${pageContext.request.contextPath}/admin/delete-employee"
                                      method="post"
                                      style="display:inline;">

                                    <input type="hidden"
                                           name="id"
                                           value="${emp.employeeId}">

                                    <button type="submit"
                                            class="btn btn-sm btn-danger mb-1"
                                            onclick="return confirm('Are you sure you want to delete this employee?');">
                                        Delete
                                    </button>

                                </form>

                            </td>
                        </tr>

                    </c:forEach>

                    <c:if test="${empty employees}">
                        <tr>
                            <td colspan="9" class="text-center">
                                No employees found.
                            </td>
                        </tr>
                    </c:if>

                </tbody>

            </table>

        </div>

    </div>

</div>

</body>
</html>
