
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
        <title>Add Tank</title>
    </head>
    <body>
        <div class="container-fluid container-md">

            <%@include file="header.jsp"%>

            <h2 class="mt-4">Add a New Tank</h2>

            <% if (request.getAttribute("errorMessage") != null) {%>
                <div class="alert alert-danger">
                    <%= request.getAttribute("errorMessage")%>
                </div>
            <% }%>

            <form action="${pageContext.request.contextPath}/addTank" method="POST">

                <!-- General Tank Information -->
                <h4 class="mt-4">Tank Information</h4>

                <div class="mb-3">
                    <label class="form-label">Tank Name</label>
                    <input type="text" name="tankName"
                           class="form-control" maxlength="40" required>
                </div>

                <div class="row">
                    <div class="col-md-6 mb-3">
                        <label class="form-label">Service Start Date</label>
                        <input type="date" name="serviceDateBegin"
                               class="form-control" required>
                    </div>

                    <div class="col-md-6 mb-3">
                        <label class="form-label">Service End Date</label>
                        <input type="date" name="serviceDateEnd"
                               class="form-control">
                    </div>
                </div>

                <div class="mb-3">
                    <label class="form-label">Country</label>
                    <select name="countryName" class="form-select" required>
                        <option value="">Select a country</option>
                        <option>United States</option>
                        <option>Germany</option>
                        <option>Russia</option>
                        <option>United Kingdom</option>
                        <option>France</option>
                        <option>China</option>
                        <option>South Korea</option>
                        <option>Israel</option>
                        <option>Turkey</option>
                    </select>
                </div>

                <div class="row">
                    <div class="col-md-6 mb-3">
                        <label class="form-label">Amount Produced</label>
                        <input type="number" name="amountProduced"
                               class="form-control" min="0" required>
                    </div>

                    <div class="col-md-6 mb-3">
                        <label class="form-label">Crew Size</label>
                        <input type="number" name="amountOfCrew"
                               class="form-control" min="0" max="255" required>
                    </div>
                </div>

                <div class="mb-3">
                    <label class="form-label">Tank Class</label>
                    <select name="tankClass" class="form-select" required>
                        <option value="">Select a class</option>
                        <option>Light</option>
                        <option>Medium</option>
                        <option>Heavy</option>
                        <option>Main Battle</option>
                        <option>Light/Recon</option>
                        <option>Infantry Fighting</option>
                        <option>Mobile Gun System</option>
                    </select>
                </div>

                <!-- Mobility Specifications -->
                <hr>
                <h4 class="mt-4">Mobility Specifications</h4>

                <div class="mb-3">
                    <label class="form-label">Engine Name</label>
                    <input type="text" name="engineName"
                           class="form-control" maxlength="100" required>
                </div>

                <div class="row">
                    <div class="col-md-6 mb-3">
                        <label class="form-label">Horsepower</label>
                        <input type="number" name="horsepower"
                               class="form-control" min="0" max="65535" required>
                    </div>

                    <div class="col-md-6 mb-3">
                        <label class="form-label">Maximum Speed (MPH)</label>
                        <input type="number" name="maxSpeedMPH"
                               class="form-control" min="0" max="65535" required>
                    </div>
                </div>

                <!-- Primary Cannon Specifications -->
                <hr>
                <h4 class="mt-4">Primary Cannon Specifications</h4>

                <div class="mb-3">
                    <label class="form-label">Weapon Name</label>
                    <input type="text" name="weaponName"
                           class="form-control" maxlength="30" required>
                </div>

                <div class="row">
                    <div class="col-md-6 mb-3">
                        <label class="form-label">Weapon Caliber (mm)</label>
                        <input type="number" name="weaponCaliber"
                               class="form-control" min="0" max="65535" required>
                    </div>

                    <div class="col-md-6 mb-3">
                        <label class="form-label">Fire Rate (Rounds/Minute)</label>
                        <input type="number" name="fireRate"
                               class="form-control" min="0" max="65535" required>
                    </div>
                </div>

                <button type="submit" class="btn btn-primary mb-4">
                    Add Tank
                </button>

                <a href="${pageContext.request.contextPath}/tanks"
                   class="btn btn-secondary mb-4">
                    Cancel
                </a>

            </form>

            <%@include file="footer.jsp"%>

        </div>
    </body>
</html>
