<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Document</title>
</head>
<body>
    <%if (request.getParameter("error") != null) {%>
        <p style="color: red;"><%= request.getParameter("error") %></p>
    <%} %>

    <h1>Bienvenue sur la page d'accueil</h1>
    <form action="/employee/login" method="post">
        <h3>joda ampidirina</h3>
        <label for="username">Username:</label>
        <input type="text" id="username" name="username" required>
        <button type="submit">Login</button>
    </form>
</body>
</html>