<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<c:url value="/novoProduto" var="linkServletNovoProduto"/>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Novo Produto</title>
</head>
<body>
  <h1>Cadastrar Novo Produto</h1>
  <form action="${linkServletNovoProduto}" method="post">
    Nome: <input type="text" name="nome"/><br/>
    Unidade de Compra: <input type="number" name="unidadeCompra"/><br/>
    Descrição: <input type="text" name="descricao"/><br/>
    Qtd Previsto Mês: <input type="number" step="0.01" name="qtdPrevistoMes"/><br/>
    Preço Máx Comprado: <input type="number" step="0.01" name="precoMaxComprado"/><br/>
    <input type="submit" value="Salvar"/>
  </form>
  <br/>
  <a href="index.html">Voltar ao Menu</a>
</body>
</html>