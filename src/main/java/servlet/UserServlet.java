/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package servlet;

import dao.UserDAO;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.User;

/**
 *
 * @author PC
 */
@WebServlet(name = "UserServlet", urlPatterns = {"/UserServlet"})
public class UserServlet extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        String action = request.getParameter("action");
        if (action == null) {
            action = "form";
        }
        switch (action) {
            case "form":
                showForm(response);
                break;
            case "insert":
                insertUser(response, request);
                break;
            case "list":
                showList(response);
                break;
            case "edit":
                showEdit(response, request);
                break;
            case "update":
                updateUser(response, request);
                break;
            case "delete":
                deleteUser(response, request);
                break;
            default:
                showForm(response);
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

    private void showForm(HttpServletResponse response) {
        PrintWriter out = null;
        try {
            out = response.getWriter();
            out.println("<!DOCTYPE html>\n"
                    + "<html>\n"
                    + "<head>\n"
                    + "    <title>Insert title here</title>\n"
                    + "</head>\n"
                    + "<body>\n"
                    + "    <h1>Add New User</h1>\n"
                    + "    <form action=\"UserServlet?action=insert\" method=\"post\">\n"
                    + "        <label>Name:</label>\n"
                    + "        <input type=\"text\" name=\"name\"><br><br>\n"
                    + "\n"
                    + "        <label>Password:</label>\n"
                    + "        <input type=\"password\" name=\"password\"><br><br>\n"
                    + "\n"
                    + "        <label>Email:</label>\n"
                    + "        <input type=\"email\" name=\"email\"><br><br>\n"
                    + "\n"
                    + "        <label>Country:</label>\n"
                    + "        <select name=\"country\">\n"
                    + "            <option value=\"Vietnam\" selected>Vietnam</option>\n"
                    + "            <option value=\"USA\">USA</option>\n"
                    + "            <option value=\"UK\">Nga</option>\n"
                    + "        </select><br><br>\n"
                    + "\n"
                    + "        <input type=\"submit\" value=\"Save\">\n"
                    + "    </form>\n"
                    + "    <br>\n"
                    + "    <a href=\"UserServlet?action=list\">View Users</a>\n"
                    + "</body>\n"
                    + "</html>\n"
                    + "");
        } catch (IOException ex) {
            System.getLogger(UserServlet.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    private void insertUser(HttpServletResponse response, HttpServletRequest request) {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            String name = request.getParameter("name");
            String password = request.getParameter("password");
            String email = request.getParameter("email");
            String country = request.getParameter("country");

            User user = new User(name, password, email, country);

            UserDAO dao = new UserDAO();
            dao.insertUser(user);

            out.println("<script type='text/javascript'>");
            out.println("alert('Record successfully saved!');");
            out.println("window.location.href='UserServlet?action=form';");
            out.println("</script>");

        } catch (IOException ex) {
            System.getLogger(UserServlet.class.getName())
                    .log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    private void showList(HttpServletResponse response) {
        PrintWriter out = null;
        try {
            UserDAO dao = new UserDAO();
            List<User> list = dao.selectAllUsers();

            out = response.getWriter();
            out.println("<!DOCTYPE html>\n"
                    + "<html>\n"
                    + "<head>\n"
                    + "    <meta charset=\"UTF-8\">\n"
                    + "    <title>Users List</title>\n"
                    + "</head>\n"
                    + "<body>\n"
                    + "    <a href=\"UserServlet?action=form\">Add New User</a>\n"
                    + "    <h2>Users List</h2>\n"
                    + "    <br><br>\n"
                    + "    <table border=\"1\" cellpadding=\"5\" cellspacing=\"0\">\n"
                    + "        <tr>\n"
                    + "            <th>Id</th>\n"
                    + "            <th>Name</th>\n"
                    + "            <th>Password</th>\n"
                    + "            <th>Email</th>\n"
                    + "            <th>Country</th>\n"
                    + "            <th>Edit</th>\n"
                    + "            <th>Delete</th>\n"
                    + "        </tr>\n");

            for (User u : list) {
                out.println("<tr>"
                        + "<td>" + u.getId() + "</td>"
                        + "<td>" + u.getName() + "</td>"
                        + "<td>" + u.getPassword() + "</td>"
                        + "<td>" + u.getEmail() + "</td>"
                        + "<td>" + u.getCountry() + "</td>"
                        + "<td><a href='UserServlet?action=edit&id=" + u.getId() + "'>Edit</a></td>"
                        + "<td><a href='UserServlet?action=delete&id=" + u.getId() + "' "
                        + "onclick=\"return confirm('Are you sure you want to delete user with id=" + u.getId() + "?');\">Delete</a></td>"
                        + "</tr>");
            }

            out.println("    </table>\n"
                    + "</body>\n"
                    + "</html>");
        } catch (IOException ex) {
            System.getLogger(UserServlet.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    private void showEdit(HttpServletResponse response, HttpServletRequest request) {
        PrintWriter out = null;
        try {
            response.setContentType("text/html;charset=UTF-8");

            int id = Integer.parseInt(request.getParameter("id"));
            UserDAO dao = new UserDAO();
            User user = dao.selectUser(id);

            out = response.getWriter();
            out.println("<!DOCTYPE html>\n"
                    + "<html>\n"
                    + "<head>\n"
                    + "    <meta charset=\"UTF-8\">\n"
                    + "    <title>Edit User</title>\n"
                    + "</head>\n"
                    + "<body>\n"
                    + "    <h1>Edit User</h1>\n"
                    + "    <form action='UserServlet' method='post'>\n"
                    + "        <input type='hidden' name='action' value='update'>\n"
                    + "        <label>Id:</label>\n"
                    + "        <input type='text' name='id' value='" + user.getId() + "' readonly><br><br>\n"
                    + "\n"
                    + "        <label>Name:</label>\n"
                    + "        <input type='text' name='name' value='" + user.getName() + "'><br><br>\n"
                    + "\n"
                    + "        <label>Password:</label>\n"
                    + "        <input type='password' name='password' value='" + user.getPassword() + "'><br><br>\n"
                    + "\n"
                    + "        <label>Email:</label>\n"
                    + "        <input type='email' name='email' value='" + user.getEmail() + "'><br><br>\n"
                    + "\n"
                    + "        <label>Country:</label>\n"
                    + "        <select name='country'>\n"
                    + "            <option value='Vietnam'" + (user.getCountry().equals("Vietnam") ? " selected" : "") + ">Vietnam</option>\n"
                    + "            <option value='USA'" + (user.getCountry().equals("USA") ? " selected" : "") + ">USA</option>\n"
                    + "            <option value='UK'" + (user.getCountry().equals("UK") ? " selected" : "") + ">UK</option>\n"
                    + "        </select><br><br>\n"
                    + "\n"
                    + "        <input type='submit' value='Update'>\n"
                    + "    </form>\n"
                    + "\n"
                    + "    <br>\n"
                    + "    <a href='UserServlet?action=list'>View Users</a>\n"
                    + "</body>\n"
                    + "</html>");
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private void updateUser(HttpServletResponse response, HttpServletRequest request) {
        try {
            response.setContentType("text/html;charset=UTF-8");
            PrintWriter out = response.getWriter();

            // Lấy dữ liệu từ form sửa
            int id = Integer.parseInt(request.getParameter("id"));
            String name = request.getParameter("name");
            String password = request.getParameter("password");
            String email = request.getParameter("email");
            String country = request.getParameter("country");

            // Cập nhật vào DB
            User user = new User(id, name, password, email, country);
            UserDAO dao = new UserDAO();
            dao.updateUser(user);

            // Hiển thị alert và chuyển hướng về list
            out.println("<script type='text/javascript'>");
            out.println("alert('Record successfully updated!');");
            out.println("window.location.href = 'UserServlet?action=list';");
            out.println("</script>");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void deleteUser(HttpServletResponse response, HttpServletRequest request) {
        try {
            response.setContentType("text/html;charset=UTF-8");
            PrintWriter out = response.getWriter();

            int id = Integer.parseInt(request.getParameter("id"));

            UserDAO dao = new UserDAO();
            boolean success = dao.deleteUser(id);

            if (success) {
                out.println("<script type='text/javascript'>");
                out.println("alert('Deleted successfully!');");
                out.println("window.location.href = 'UserServlet?action=list';");
                out.println("</script>");
            } else {
                out.println("<script type='text/javascript'>");
                out.println("alert('Delete failed!');");
                out.println("window.location.href = 'UserServlet?action=list';");
                out.println("</script>");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
