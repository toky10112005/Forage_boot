<%@ page import="java.util.List" %>
<%@ page import="com.example.Forage.model.RegionModel" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Formulaire de Demande</title>
</head>
<body>
    <h1>Demande de forage</h1>
    <form action="/demande/create" method="post">
        <label for="lieu">Lieu:</label>
        <input type="text" id="lieu" name="lieu" required><br><br>

        <label for="personne">Personne:</label>
        <input type="text" id="personne" name="personne" required><br><br>

        <label for="date">Date:</label>
        <input type="date" id="date" name="date" required><br><br>

        <label for="region">Region:</label>
        <select id="region" name="region" required>
            <option value="">--Selectionner un Région--</option>
            <%
            List<RegionModel> regions = (List<RegionModel>) request.getAttribute("regions");
            if (regions != null) {
            for (RegionModel region : regions) {
            %>
                <option value="<%= region.getId() %>"><%= region.getLibelle() %></option>
            <%
            }
            }
            %>
        </select><br><br>

        <label for="district">District:</label>
        <select name="district" id="district">
            <option value=""></option>
        </select><br><br>

        <label for="commune">Commune:</label>
        <select name="commune" id="commune">
            <option value=""></option>
        </select><br><br>

        <button type="submit">Soumettre la demande</button>
    </form>

    <script>
        window.APP_CONTEXT = "${pageContext.request.contextPath}";
    </script>
    <script src="${pageContext.request.contextPath}/js/demande.js"></script>
</body>
</html>