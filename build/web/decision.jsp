<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Pregunta</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <h2>Pregunta:</h2>
    <h3>${pregunta}</h3>

    <form action="ArbolDecisionServlet" method="post">
        <button type="submit" name="respuesta" value="si">Sí</button>
        <button type="submit" name="respuesta" value="no">No</button>
    </form>
</body>
</html>
