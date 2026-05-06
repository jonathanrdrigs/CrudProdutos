<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Lista de Produtos</title>
</head>
<body>
  <h1>Lista de Produtos</h1>
  <a href="formNovoProduto.jsp">Novo Produto</a> |
  <a href="index.html">Menu</a>
  <br/><br/>
  <table border="1" cellpadding="6">
    <tr>
      <th>ID</th>
      <th>Nome</th>
      <th>Unid. Compra</th>
      <th>Descrição</th>
      <th>Qtd Previsto Mês</th>
      <th>Preço Máx</th>
      <th>Editar</th>
      <th>Remover</th>
    </tr>
    <c:forEach items="${produtos}" var="produto">
      <tr>
        <td>${produto.id}</td>
        <td>${produto.nome}</td>
        <td>${produto.unidadeCompra}</td>
        <td>${produto.descricao}</td>
        <td>${produto.qtdPrevistoMes}</td>
        <td>${produto.precoMaxComprado}</td>
        <td><a href="/CrudProdutos/mostraProduto?id=${produto.id}">editar</a></td>
        <td><a href="/CrudProdutos/removeProduto?id=${produto.id}">remover</a></td>
      </tr>
    </c:forEach>
  </table>
</body>
</html>