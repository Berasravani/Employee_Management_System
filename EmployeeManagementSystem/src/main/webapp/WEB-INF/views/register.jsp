
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>
    <title>EMS - Employee Registration</title>
    <meta name="viewport" content="width=device-width, initial-scale=1">

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">

    <style>
        body {
            background: #f1f3f8;
            font-family: Arial, sans-serif;
            padding: 30px 15px;
        }

        .register-card {
            max-width: 750px;
            margin: auto;
            background: white;
            padding: 30px;
            border-radius: 12px;
            box-shadow: 0 5px 20px rgba(0,0,0,0.1);
        }

        h2 {
            text-align: center;
            color: #5145cd;
            margin-bottom: 25px;
        }

        .form-control {
            padding: 10px;
        }

        .register-btn {
            width: 100%;
            padding: 12px;
            background: #5145cd;
            color: white;
            border: none;
            border-radius: 7px;
        }

        .register-btn:hover {
            background: #3d32a5;
        }
    </style>
</head>

<body>

<div class="register-card">

    <h2>Employee Registration</h2>

    <% if (request.getAttribute("error") != null) { %>
        <div class="alert alert-danger">
            <%= request.getAttribute("error") %>
        </div>
    <% } %>

    <% if (request.getAttribute("success") != null) { %>
        <div class="alert alert-success">
            <%= request.getAttribute("success") %>
        </div>
    <% } %>

    <form action="<%= request.getContextPath() %>/register"
          method="post">

        <div class="row">

            <div class="col-md-6 mb-3">
                <label>Employee Name</label>
                <input type="text" name="employeeName"
                       class="form-control" required>
            </div>

            <div class="col-md-6 mb-3">
                <label>Email</label>
                <input type="email" name="email"
                       class="form-control" required>
            </div>

            <div class="col-md-6 mb-3">
                <label>Password</label>
                <input type="password" name="password"
                       class="form-control"
                       minlength="6" required>
            </div>

            <div class="col-md-6 mb-3">
                <label>Department</label>
                <input type="text" name="department"
                       class="form-control" required>
            </div>

            <div class="col-md-6 mb-3">
                <label>Designation</label>
                <input type="text" name="designation"
                       class="form-control" required>
            </div>

            <div class="col-md-6 mb-3">
                <label>Salary</label>
                <input type="number" name="salary"
                       class="form-control"
                       min="0" step="0.01" required>
            </div>

            <div class="col-md-6 mb-3">
                <label>Contact</label>
                <input type="tel" name="contact"
                       class="form-control"
                       maxlength="15" required>
            </div>

            <div class="col-md-6 mb-3">
                <label>Joining Date</label>
                <input type="date" name="joiningDate"
                       class="form-control">
            </div>

            <div class="col-12 mb-3">
                <label>Address</label>
                <textarea name="address"
                          class="form-control"
                          rows="3"></textarea>
            </div>

        </div>

        <button type="submit" class="register-btn">
            Register Employee
        </button>

    </form>

    <p class="text-center mt-3">
        Already registered?
        <a href="<%= request.getContextPath() %>/login">
            Login Here
        </a>
    </p>

</div>

</body>
</html>
