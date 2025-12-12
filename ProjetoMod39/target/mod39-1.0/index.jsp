<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Cadastro de Pessoa</title>
</head>
<body>
<h2>Cadastro de Pessoa</h2>

<!-- O action deve apontar para o servlet EXACTAMENTE como no @WebServlet -->
<form action="<%= request.getContextPath() %>/pessoa" method="post">
    Nome: <input type="text" name="nome" required />

    <button type="submit">Salvar</button>
</form>

</body>
</html>
