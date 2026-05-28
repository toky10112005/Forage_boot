<%@ page import="java.util.List" %>
<%@ page import="com.example.Forage.model.DemandeModel" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Liste des demandes</title>
    <style>
        body { font-family: Arial, sans-serif; padding: 24px; }
        .success {
            background: #e8fff0;
            border: 1px solid #7ad39f;
            color: #14532d;
            padding: 12px 16px;
            border-radius: 8px;
            margin-bottom: 18px;
        }
        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 16px;
        }
        th, td {
            border: 1px solid #ddd;
            padding: 10px;
            text-align: left;
        }
        th {
            background: #f5f5f5;
        }
    </style>
</head>
<body>
    <h1>Liste des demandes</h1>

    <%
        String successMessage = (String) request.getAttribute("successMessage");
        if (successMessage != null) {
    %>
        <div class="success"><%= successMessage %></div>
    <%
        }
    %>

    <%
        List<DemandeModel> demandes = (List<DemandeModel>) request.getAttribute("demandes");
        if (demandes != null && !demandes.isEmpty()) {
    %>
        <table>
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Référence</th>
                    <th>Personne</th>
                    <th>Date</th>
                    <th>Lieu</th>
                </tr>
            </thead>
            <tbody>
            <%
                for (DemandeModel demande : demandes) {
            %>
                <tr>
                    <td><%= demande.getId() %></td>
                    <td><%= demande.getReference() != null ? demande.getReference() : "" %></td>
                    <td><%= demande.getPersonne() != null ? demande.getPersonne() : "" %></td>
                    <td><%= demande.getDateDemande() != null ? demande.getDateDemande() : "" %></td>
                    <td><%= demande.getLieu() != null ? demande.getLieu() : "" %></td>
                </tr>
            <%
                }
            %>
            </tbody>
        </table>
    <%
        } else {
    %>
        <p>Aucune demande enregistrée.</p>
    <%
        }
    %>
</body>
</html>
