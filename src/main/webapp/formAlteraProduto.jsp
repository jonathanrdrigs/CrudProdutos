<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<c:url value="/alteraProduto" var="linkServletAlteraProduto"/>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Alterar Produto</title>
</head>
<body>
  <h1>Alterar Produto</h1>
  <form action="${linkServletAlteraProduto}" method="post">
    <input type="hidden" name="id" value="${produto.id}"/>
    Nome: <input type="text" name="nome" value="${produto.nome}"/><br/>
    Unidade de Compra: <input type="number" name="unidadeCompra" value="${produto.unidadeCompra}"/><br/>
    Descrição: <input type="text" name="descricao" value="${produto.descricao}"/><br/>
    Qtd Previsto Mês: <input type="number" step="0.01" name="qtdPrevistoMes" value="${produto.qtdPrevistoMes}"/><br/>
    Preço Máx Comprado: <input type="number" step="0.01" name="precoMaxComprado" value="${produto.precoMaxComprado}"/><br/>
    <input type="submit" value="Salvar Alterações"/>
  </form>
  <br/>
  <a href="listaProdutos">Voltar à Lista</a>
</body>
</html>