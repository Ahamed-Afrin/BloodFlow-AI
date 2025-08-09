package net.blood.jsp.jdbc.servlet;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import net.blood.jsp.jdbc.dao.NgoDao;
import net.blood.jsp.jdbc.dao.NgoRequestDao;
import net.blood.jsp.jdbc.dao.TrustScoreDao;
import net.blood.jsp.jdbc.model.Ngo;
import net.blood.jsp.jdbc.model.NgoRequest;
import net.blood.jsp.jdbc.model.TrustScoreLog;

@WebServlet("/admin")
public class AdminServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private NgoDao ngoDao;
    private NgoRequestDao requestDao;
    private TrustScoreDao trustScoreDao;

    public void init() {
        ngoDao = new NgoDao();
        requestDao = new NgoRequestDao();
        trustScoreDao = new TrustScoreDao();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        // Check if action is null and set a default action
        if (action == null) {
            action = "list"; // Default action to list NGOs
        }

        try {
            switch (action) {
                case "new":
                    showNewForm(request, response);
                    break;
                case "insert":
                    insertNgo(request, response);
                    break;
                case "delete":
                    deleteNgo(request, response);
                    break;
                case "edit":
                    showEditForm(request, response);
                    break;
                case "update":
                    updateNgo(request, response);
                    break;
                case "viewRequests":
                    viewRequests(request, response);
                    break;
                case "viewTrustScores":
                    viewTrustScores(request, response);
                    break;
                default:
                    listNgos(request, response);
                    break;
            }
        } catch (SQLException ex) {
            throw new ServletException(ex);
        }
    }

    private void listNgos(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException, ServletException {
        List<Ngo> listNgos = ngoDao.selectAllNgos();
        request.setAttribute("listNgos", listNgos);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/index.jsp");
        dispatcher.forward(request, response);
    }

    private void showNewForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/ngo-form.jsp");
        dispatcher.forward(request, response);
    }

    private void showEditForm(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        Ngo existingNgo = ngoDao.selectNgo(id);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/ngo-form.jsp");
        request.setAttribute("ngo", existingNgo);
        dispatcher.forward(request, response);
    }

    private void insertNgo(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String address = request.getParameter("address");
        String registrationNumber = request.getParameter("registrationNumber");

        Ngo newNgo = new Ngo(0, name, email, phone, address, registrationNumber);
        ngoDao.insertNgo(newNgo);
        response.sendRedirect("admin");
    }

    private void updateNgo(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String address = request.getParameter("address");
        String registrationNumber = request.getParameter("registrationNumber");

        Ngo ngo = new Ngo(id, name, email, phone, address, registrationNumber);
        ngoDao.updateNgo(ngo);
        response.sendRedirect("admin");
    }

    private void deleteNgo(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        ngoDao.deleteNgo(id);
        response.sendRedirect("admin");
    }

    private void viewRequests(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {
        List<NgoRequest> requests = requestDao.selectAllRequests();
        request.setAttribute("requests", requests);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/admin-requests.jsp");
        dispatcher.forward(request, response);
    }

    private void viewTrustScores(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {
        List<TrustScoreLog> trustScores = trustScoreDao.getAllTrustScores();
        request.setAttribute("trustScores", trustScores);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/admin-trust-scores.jsp");
        dispatcher.forward(request, response);
    }
}
