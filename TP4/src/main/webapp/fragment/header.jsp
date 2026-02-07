<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title><c:out value="${title}" /></title> <%-- affiche le titre même s'il est null, corrigé pour W3C --%>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/horner-history.css">
</head>
<body>
<header>
    <h1>Bienvenue sur le site de Maden</h1>
</header>
