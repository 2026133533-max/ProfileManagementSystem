<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1">
        <title>Profile</title>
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
                <c:choose>
                    <c:when test="${empty profile}">
                        <h2>Profile Not Found</h2>
                        <div class="error">No profile exists with that Student ID.</div>
                    </c:when>
                    <c:otherwise>
                        <h2>Student Profile</h2>

                        <c:if test="${pageContext.request.method == 'POST'}">
                            <div class="success">Profile saved successfully!</div>
                        </c:if>

                        <p class="detail"><span>Student ID</span><c:out value="${profile.studentID}"/></p>
                        <p class="detail"><span>Name</span><c:out value="${profile.name}"/></p>
                        <p class="detail"><span>Programme</span><c:out value="${profile.programme}"/></p>
                        <p class="detail"><span>Email</span><c:out value="${profile.email}"/></p>
                        <p class="detail"><span>Hobbies</span><c:out value="${profile.hobbies}"/></p>
                        <p class="detail"><span>Introduction</span><c:out value="${profile.introduction}"/></p>
                    </c:otherwise>
                </c:choose>
            </div>
        </div>
    </body>
</html>