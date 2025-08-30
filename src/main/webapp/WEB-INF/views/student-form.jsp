<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Student Form</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css">
</head>
<body>
<div class="container mt-4">
    <h2>${action == 'update' ? 'Edit Student' : 'Add New Student'}</h2>

    <c:if test="${not empty errorMessage}">
        <div class="alert alert-danger">${errorMessage}</div>
    </c:if>

    <form method="post" action="${pageContext.request.contextPath}/students/${action}">
        <input type="hidden" name="id" value="${student != null ? student.id : ''}">
        <input type="hidden" name="createdAt" value="${student != null ? student.createdAt : ''}">

        <div class="mb-3">
            <label class="form-label">Name</label>
            <input type="text" name="name" class="form-control" value="${student != null ? student.name : ''}" required>
        </div>

        <div class="mb-3">
            <label class="form-label">Email</label>
            <input type="email" name="email" class="form-control" value="${student != null ? student.email : ''}" required>
        </div>

        <div class="mb-3">
            <label class="form-label">Phone</label>
            <input type="text" name="phone" class="form-control" value="${student != null ? student.phone : ''}" required>
        </div>

        <div class="mb-3">
            <label class="form-label">Address</label>
            <input type="text" name="address" class="form-control" value="${student != null ? student.address : ''}" required>
        </div>

        <div class="mb-3">
            <label class="form-label">Date of Birth</label>
            <input type="date" name="dob" class="form-control"
                   value="${student != null ? student.dob : ''}" required>
        </div>

        <div class="mb-3">
            <label class="form-label">CGPA</label>
            <input type="number" step="0.01" name="cgpa" class="form-control"
                   value="${student != null ? student.cgpa : ''}" required>
        </div>

        <div class="mb-3 form-check">
            <input type="checkbox" name="isActive" class="form-check-input"
                   ${student != null && student.isActive ? 'checked' : ''}>
            <label class="form-check-label">Active</label>
        </div>

        <button type="submit" class="btn btn-success">${action == 'update' ? 'Update' : 'Add'}</button>
        <a href="${pageContext.request.contextPath}/students" class="btn btn-secondary">Cancel</a>
    </form>
</div>
</body>
</html>
