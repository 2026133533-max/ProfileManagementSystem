<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1">
        <title>All Profiles</title>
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
                <h2>All Profiles (<c:out value="${profiles.size()}"/>)</h2>

                <c:if test="${param.msg == 'deleted'}">
                    <div class="success">Profile deleted successfully.</div>
                </c:if>

                <form class="search-bar" action="${pageContext.request.contextPath}/ProfileServlet" method="get">
                    <input type="hidden" name="action" value="search">
                    <input type="text" name="keyword" placeholder="Search by Student ID, name or programme"
                           value="<c:out value='${keyword}'/>">
                    <button type="submit" class="btn">Search</button>
                </form>

                <c:if test="${not empty keyword}">
                    <p>Results for "<c:out value="${keyword}"/>" &ndash;
                        <a href="${pageContext.request.contextPath}/ProfileServlet?action=list">clear search</a></p>
                </c:if>

                <c:choose>
                    <c:when test="${empty profiles}">
                        <p>No profiles found. <a href="${pageContext.request.contextPath}/index.jsp">Add one now</a>.</p>
                    </c:when>
                    <c:otherwise>
                        <div class="table-wrap">
                            <table>
                                <thead>
                                    <tr>
                                        <th>Student ID</th>
                                        <th>Name</th>
                                        <th>Programme</th>
                                        <th>Email</th>
                                        <th>Action</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <c:forEach var="p" items="${profiles}">
                                        <tr>
                                            <td><c:out value="${p.studentID}"/></td>
                                            <td><c:out value="${p.name}"/></td>
                                            <td><c:out value="${p.programme}"/></td>
                                            <td><c:out value="${p.email}"/></td>
                                            <td>
                                                <a class="btn btn-small"
                                                   href="${pageContext.request.contextPath}/ProfileServlet?action=view&id=${p.studentID}">View</a>
                                                <a class="btn btn-small"
                                                   href="${pageContext.request.contextPath}/ProfileServlet?action=edit&id=${p.studentID}">Edit</a>
                                                <form action="${pageContext.request.contextPath}/ProfileServlet" method="post"
                                                      style="display:inline"
                                                      onsubmit="return confirm('Delete this profile?');">
                                                    <input type="hidden" name="action" value="delete">
                                                    <input type="hidden" name="id" value="<c:out value='${p.studentID}'/>">
                                                    <button type="submit" class="btn btn-small btn-danger">Delete</button>
                                                </form>
                                            </td>
                                        </tr>
                                    </c:forEach>
                                </tbody>
                            </table>
                        </div>
                    </c:otherwise>
                </c:choose>
            </div>
        </div>
    </body>
</html>