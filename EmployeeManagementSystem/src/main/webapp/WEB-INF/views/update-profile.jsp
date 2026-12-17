
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>
    <title>Update Profile - EMS</title>
    <meta name="viewport" content="width=device-width, initial-scale=1">

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">

    <style>
        body {
            background: #f4f6fb;
            font-family: Arial, sans-serif;
        }

        .container-box {
            max-width: 650px;
            background: white;
            margin: 50px auto;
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

    <h2>Update My Profile</h2>

    <% if (request.getAttribute("error") != null) { %>
        <div class="alert alert-danger">
            <%= request.getAttribute("error") %>
        </div>
    <% } %>

    <form action="${pageContext.request.contextPath}/employee/update-profile"
          method="post">

        <div class="mb-3">
            <label class="form-label">Employee Name</label>

            <input type="text"
                   name="employeeName"
                   class="form-control"
                   value="${employee.employeeName}"
                   required>
        </div>

        <div class="mb-3">
            <label class="form-label">Contact Number</label>

            <input type="text"
                   name="contact"
                   class="form-control"
                   value="${employee.contact}"
                   maxlength="15"
                   required>
        </div>

        <div class="mb-3">
            <label class="form-label">Address</label>

            <textarea name="address"
                      class="form-control"
                      rows="4">${employee.address}</textarea>
        </div>

        <div class="d-flex gap-2 justify-content-center">

            <button type="submit" class="btn btn-primary px-4">
                Save Changes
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
