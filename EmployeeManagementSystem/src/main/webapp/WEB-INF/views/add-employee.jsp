
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>
    <title>Add Employee - EMS</title>
    <meta name="viewport" content="width=device-width, initial-scale=1">

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">

    <style>
        body {
            background: #f4f6fb;
            font-family: Arial, sans-serif;
        }

        .container-box {
            max-width: 750px;
            background: white;
            margin: 40px auto;
            padding: 30px;
            border-radius: 12px;
            box-shadow: 0 3px 15px rgba(0,0,0,0.08);
        }

        h2 {
            color: #5145cd;
            margin-bottom: 25px;
            text-align: center;
        }

        .form-label {
            font-weight: 600;
        }

        .btn-primary {
            background: #5145cd;
            border: none;
        }

        .btn-primary:hover {
            background: #4035a8;
        }
    </style>
</head>

<body>

<div class="container-box">

    <h2>Add New Employee</h2>

    <% if (request.getAttribute("error") != null) { %>
        <div class="alert alert-danger">
            <%= request.getAttribute("error") %>
        </div>
    <% } %>

    <form action="${pageContext.request.contextPath}/admin/add-employee"
          method="post">

        <div class="row">

            <div class="col-md-6 mb-3">
                <label class="form-label">Employee Name</label>
                <input type="text"
                       name="employeeName"
                       class="form-control"
                       placeholder="Enter employee name"
                       required>
            </div>

            <div class="col-md-6 mb-3">
                <label class="form-label">Email</label>
                <input type="email"
                       name="email"
                       class="form-control"
                       placeholder="Enter email"
                       required>
            </div>

            <div class="col-md-6 mb-3">
                <label class="form-label">Password</label>
                <input type="password"
                       name="password"
                       class="form-control"
                       placeholder="Create login password"
                       minlength="6"
                       required>
            </div>

            <div class="col-md-6 mb-3">
                <label class="form-label">Department</label>
                <input type="text"
                       name="department"
                       class="form-control"
                       placeholder="Enter department"
                       required>
            </div>

            <div class="col-md-6 mb-3">
                <label class="form-label">Designation</label>
                <input type="text"
                       name="designation"
                       class="form-control"
                       placeholder="Enter designation"
                       required>
            </div>

            <div class="col-md-6 mb-3">
                <label class="form-label">Salary</label>
                <input type="number"
                       name="salary"
                       class="form-control"
                       placeholder="Enter salary"
                       min="0"
                       step="0.01"
                       required>
            </div>

            <div class="col-md-6 mb-3">
                <label class="form-label">Contact</label>
                <input type="text"
                       name="contact"
                       class="form-control"
                       placeholder="Enter contact number"
                       maxlength="15"
                       required>
            </div>

            <div class="col-md-6 mb-3">
                <label class="form-label">Joining Date</label>
                <input type="date"
                       name="joiningDate"
                       class="form-control"
                       required>
            </div>

            <div class="col-12 mb-3">
                <label class="form-label">Address</label>
                <textarea name="address"
                          class="form-control"
                          rows="3"
                          placeholder="Enter address"></textarea>
            </div>

        </div>

        <div class="d-flex gap-2 justify-content-center">

            <button type="submit" class="btn btn-primary px-4">
                Add Employee
            </button>

            <a href="${pageContext.request.contextPath}/admin/dashboard"
               class="btn btn-secondary px-4">
                Cancel
            </a>

        </div>

    </form>

</div>

</body>
</html>
