package controller;

import dao.ProfileDAO;
import model.ProfileBean;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/ProfileServlet")
public class ProfileServlet extends HttpServlet {

    private final ProfileDAO dao = new ProfileDAO();

    // Form submissions (POST): add, update or delete
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String action = request.getParameter("action");
        if (action == null) {
            action = "add";
        }

        try {
            if ("update".equals(action)) {
                updateProfile(request, response);
            } else if ("delete".equals(action)) {
                dao.deleteProfile(trim(request.getParameter("id")));
                response.sendRedirect(request.getContextPath()
                        + "/ProfileServlet?action=list&msg=deleted");
            } else {
                addProfile(request, response);
            }
        } catch (SQLException e) {
            request.setAttribute("error", "Database error: " + e.getMessage());
            request.getRequestDispatcher("index.jsp").forward(request, response);
        } catch (ClassNotFoundException e) {
            throw new ServletException(e);
        }
    }

    // Links (GET): list, search, view one, or open the edit form
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String action = request.getParameter("action");
        if (action == null) {
            action = "list";
        }

        try {
            if ("view".equals(action)) {
                ProfileBean profile = dao.getProfile(request.getParameter("id"));
                request.setAttribute("profile", profile);
                request.getRequestDispatcher("profile.jsp").forward(request, response);

            } else if ("edit".equals(action)) {
                ProfileBean profile = dao.getProfile(request.getParameter("id"));
                request.setAttribute("profile", profile);
                if (profile == null) {
                    request.getRequestDispatcher("profile.jsp").forward(request, response);
                } else {
                    request.getRequestDispatcher("editProfile.jsp").forward(request, response);
                }

            } else if ("search".equals(action)) {
                String keyword = trim(request.getParameter("keyword"));
                List<ProfileBean> profiles = keyword.isEmpty()
                        ? dao.getAllProfiles()
                        : dao.searchProfiles(keyword);
                request.setAttribute("profiles", profiles);
                request.setAttribute("keyword", keyword);
                request.getRequestDispatcher("viewProfiles.jsp").forward(request, response);

            } else {
                List<ProfileBean> profiles = dao.getAllProfiles();
                request.setAttribute("profiles", profiles);
                request.getRequestDispatcher("viewProfiles.jsp").forward(request, response);
            }
        } catch (SQLException | ClassNotFoundException e) {
            throw new ServletException(e);
        }
    }

    // Add a new profile
    private void addProfile(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException, SQLException, ClassNotFoundException {
        ProfileBean profile = readForm(request);

        if (profile.getStudentID().isEmpty() || profile.getName().isEmpty()) {
            request.setAttribute("error", "Student ID and Name are required.");
            request.getRequestDispatcher("index.jsp").forward(request, response);
            return;
        }

        try {
            dao.insertProfile(profile);
            request.setAttribute("profile", profile);
            request.getRequestDispatcher("profile.jsp").forward(request, response);
        } catch (SQLException e) {
            // SQLState 23505 = duplicate primary key in Derby
            if ("23505".equals(e.getSQLState())) {
                request.setAttribute("error", "Student ID " + profile.getStudentID() + " already exists.");
            } else {
                request.setAttribute("error", "Database error: " + e.getMessage());
            }
            request.getRequestDispatcher("index.jsp").forward(request, response);
        }
    }

    // Save changes to an existing profile
    private void updateProfile(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException, SQLException, ClassNotFoundException {
        ProfileBean profile = readForm(request);

        if (profile.getName().isEmpty()) {
            request.setAttribute("error", "Name is required.");
            request.setAttribute("profile", profile);
            request.getRequestDispatcher("editProfile.jsp").forward(request, response);
            return;
        }

        dao.updateProfile(profile);
        request.setAttribute("profile", profile);
        request.getRequestDispatcher("profile.jsp").forward(request, response);
    }

    // Build a ProfileBean from the submitted form fields
    private ProfileBean readForm(HttpServletRequest request) {
        return new ProfileBean(
                trim(request.getParameter("studentID")),
                trim(request.getParameter("name")),
                trim(request.getParameter("programme")),
                trim(request.getParameter("email")),
                trim(request.getParameter("hobbies")),
                trim(request.getParameter("introduction")));
    }

    private String trim(String s) {
        return s == null ? "" : s.trim();
    }
}