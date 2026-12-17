
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>
    <title>Change Password - EMS</title>
    <meta name="viewport" content="width=device-width, initial-scale=1">

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">

    <style>
        body {
            background: #f4f6fb;
            font-family: Arial, sans-serif;
        }

        .container-box {
            max-width: 500px;
            background: white;
            margin: 70px auto;
            padding: 30px;
            border-radius: 12px;
            box-shadow: 0 3px 15px rgba(0,0,0,0.08);
        }

        h2 {
            color: #5145cd;
            text-align: center;
            margin-bottom: 25px;
        }

        .form-label {
            font-weight: 600;
        }

        .btn-primary {
            background: #5145cd;
            border: none;
        }
    </style>
</head>

<body>

<div class="container-box">

    <h2>Change Password</h2>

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

    <form action="${pageContext.request.contextPath}/employee/change-password"
          method="post">

        <div class="mb-3">
            <label class="form-label">Current Password</label>

            <input type="password"
                   name="currentPassword"
                   class="form-control"
                   placeholder="Enter current password"
                   required>
        </div>

        <div class="mb-3">
            <label class="form-label">New Password</label>

            <input type="password"
                   name="newPassword"
                   class="form-control"
                   placeholder="Enter new password"
                   minlength="6"
                   required>
        </div>

        <div class="mb-3">
            <label class="form-label">Confirm New Password</label>

            <input type="password"
                   name="confirmPassword"
                   class="form-control"
                   placeholder="Confirm new password"
                   minlength="6"
                   required>
        </div>

        <div class="d-flex gap-2 justify-content-center">

            <button type="submit" class="btn btn-primary px-4">
                Change Password
            </button>

            <a href="${pageContext.request.contextPath}/employee/dashboard"
               class="btn btn-secondary px-4">
                Cancel
            </a>

        </div>

    </form>

</div>

</body>
</html>
