
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.sql.Statement;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.sql.SQLException;

@WebServlet(urlPatterns = {"/tanks", "/addTank"})
public class DatabaseServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        List<String[]> tanks = new ArrayList<>();

        String sqlSel = "SELECT TankName, CountryName FROM tanks";

        try (Connection connection
                = DatabaseConnection.getConnection(); PreparedStatement statement
                = connection.prepareStatement(sqlSel); ResultSet results = statement.executeQuery()) {

            while (results.next()) {

                String tankName = results.getString("TankName");
                String countryName = results.getString("CountryName");

                tanks.add(new String[]{tankName, countryName});
            }

        } catch (Exception e) {
            throw new ServletException(e);
        }

        request.setAttribute("tanks", tanks);

        request.getRequestDispatcher("/index.jsp")
                .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        // Retrieve general tank information
        String tankName = request.getParameter("tankName");
        String serviceDateBegin = request.getParameter("serviceDateBegin");
        String serviceDateEnd = request.getParameter("serviceDateEnd");
        String countryName = request.getParameter("countryName");
        String tankClass = request.getParameter("tankClass");

        // Retrieve mobility specifications
        String engineName = request.getParameter("engineName");

        // Retrieve cannon specifications
        String weaponName = request.getParameter("weaponName");

        try {

            // Convert numeric form values
            int amountProduced = Integer.parseInt(request.getParameter("amountProduced"));
            int amountOfCrew = Integer.parseInt(request.getParameter("amountOfCrew"));

            int horsepower = Integer.parseInt(request.getParameter("horsepower"));
            int maxSpeedMPH = Integer.parseInt(request.getParameter("maxSpeedMPH"));

            int weaponCaliber = Integer.parseInt(request.getParameter("weaponCaliber"));
            int fireRate = Integer.parseInt(request.getParameter("fireRate"));

            // Validate numeric ranges
            if (amountProduced < 0
                    || amountOfCrew < 0 || amountOfCrew > 255
                    || horsepower < 0 || horsepower > 65535
                    || maxSpeedMPH < 0 || maxSpeedMPH > 65535
                    || weaponCaliber < 0 || weaponCaliber > 65535
                    || fireRate < 0 || fireRate > 65535) {

                throw new IllegalArgumentException("One or more numeric values are out of range.");
            }

            // Convert dates
            java.sql.Date beginDate = java.sql.Date.valueOf(serviceDateBegin);

            java.sql.Date endDate = null;

            if (serviceDateEnd != null && !serviceDateEnd.isEmpty()) {
                endDate = java.sql.Date.valueOf(serviceDateEnd);
            }

            if (endDate != null && endDate.before(beginDate)) {
                throw new IllegalArgumentException("Service end date cannot be before the start date.");
            }

            // Check required text fields
            if (tankName == null || tankName.trim().isEmpty()
                    || countryName == null || countryName.trim().isEmpty()
                    || tankClass == null || tankClass.trim().isEmpty()
                    || engineName == null || engineName.trim().isEmpty()
                    || weaponName == null || weaponName.trim().isEmpty()) {

                throw new IllegalArgumentException("Please fill out all required fields.");
            }

            // Connect to database
            try (Connection connection = DatabaseConnection.getConnection()) {

                // Begin transaction
                connection.setAutoCommit(false);

                try {

                    // 1. Insert tank information
                    String tankSQL = "INSERT INTO tanks "
                            + "(TankName, ServiceDateBegin, ServiceDateEnd, "
                            + "CountryName, AmountProduced, Class, AmountOfCrew) "
                            + "VALUES (?, ?, ?, ?, ?, ?, ?)";

                    int tankID;

                    try (PreparedStatement statement = connection.prepareStatement(
                            tankSQL, Statement.RETURN_GENERATED_KEYS)) {

                        statement.setString(1, tankName.trim());
                        statement.setDate(2, beginDate);
                        statement.setDate(3, endDate);
                        statement.setString(4, countryName);
                        statement.setInt(5, amountProduced);
                        statement.setString(6, tankClass);
                        statement.setInt(7, amountOfCrew);

                        statement.executeUpdate();

                        // Retrieve automatically generated TankID
                        try (ResultSet keys = statement.getGeneratedKeys()) {

                            if (!keys.next()) {
                                throw new SQLException("Failed to retrieve generated TankID.");
                            }

                            tankID = keys.getInt(1);
                        }
                    }

                    // 2. Insert mobility specifications
                    String mobilitySQL = "INSERT INTO mobilitySpec "
                            + "(TankID, EngineName, Horsepower, MaxSpeedMPH) "
                            + "VALUES (?, ?, ?, ?)";

                    try (PreparedStatement statement = connection.prepareStatement(mobilitySQL)) {

                        statement.setInt(1, tankID);
                        statement.setString(2, engineName.trim());
                        statement.setInt(3, horsepower);
                        statement.setInt(4, maxSpeedMPH);

                        statement.executeUpdate();
                    }

                    // 3. Insert primary cannon specifications
                    String cannonSQL = "INSERT INTO primaryCannon "
                            + "(TankID, WeaponName, WeaponCaliber, FireRate) "
                            + "VALUES (?, ?, ?, ?)";

                    try (PreparedStatement statement = connection.prepareStatement(cannonSQL)) {

                        statement.setInt(1, tankID);
                        statement.setString(2, weaponName.trim());
                        statement.setInt(3, weaponCaliber);
                        statement.setInt(4, fireRate);

                        statement.executeUpdate();
                    }

                    // All three inserts succeeded
                    connection.commit();

                } catch (SQLException e) {

                    // Undo changes if any insert fails
                    try {
                        connection.rollback();
                    } catch (SQLException rollbackError) {
                        e.addSuppressed(rollbackError);
                    }

                    throw e;
                }
            }

        } catch (IllegalArgumentException e) {

            request.setAttribute("errorMessage", e.getMessage());

            request.getRequestDispatcher("/addTank.jsp")
                    .forward(request, response);

            return;

        } catch (Exception e) {

            getServletContext().log("Error adding tank to database", e);

            request.setAttribute("errorMessage",
                    "An error occurred while adding the tank. Please try again.");

            request.getRequestDispatcher("/addTank.jsp")
                    .forward(request, response);

            return;
        }

        // Return to tank list after successful insertion
        response.sendRedirect(request.getContextPath() + "/tanks?added=true");
    }

}
