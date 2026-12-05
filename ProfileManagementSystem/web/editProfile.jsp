<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1">
        <title>Edit Profile</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/style.css">
    </head>
    <body>
        <header>
            <h1>Profile Management System</h1>
        </header>
        <nav>
            <a href="${pageContext.request.contextPath}/index.jsp">Add Profile</a>
            <a href="${pageContext.request.contextPath}/ProfileServlet?action=list">View All Profiles</a>
        </nav>

        <div class="container">
            <div class="card">
                <h2>Edit Profile</h2>

                <c:if test="${not empty error}">
                    <div class="error"><c:out value="${error}"/></div>
                </c:if>

                <form action="${pageContext.request.contextPath}/ProfileServlet" method="post">
                    <input type="hidden" name="action" value="update">

                    <label for="studentID">Student ID</label>
                    <input type="text" id="studentID" name="studentID"
                           value="<c:out value='${profile.studentID}'/>" readonly>

                    <label for="name">Full Name *</label>
                    <input type="text" id="name" name="name" maxlength="100"
                           value="<c:out value='${profile.name}'/>" required>

                    <label for="programme">Programme</label>
                    <input type="text" id="programme" name="programme" maxlength="100"
                           value="<c:out value='${profile.programme}'/>">

                    <label for="email">Email</label>
                    <input type="email" id="email" name="email" maxlength="100"
                           value="<c:out value='${profile.email}'/>">

                    <label for="hobbies">Hobbies</label>
                    <input type="text" id="hobbies" name="hobbies" maxlength="255"
                           value="<c:out value='${profile.hobbies}'/>">

                    <label for="introduction">Short Introduction</label>
                    <textarea id="introduction" name="introduction" maxlength="500"><c:out value="${profile.introduction}"/></textarea>

                    <button type="submit" class="btn">Save Changes</button>
                    <a class="btn btn-danger"
                       href="${pageContext.request.contextPath}/ProfileServlet?action=list">Cancel</a>
                </form>
            </div>
        </div>
    </body>
</html>