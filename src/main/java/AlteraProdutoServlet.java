/*
 * Aluno: Jonathan Rodrigues Feitosa
 * Prontuário: CB3030822
 * Matéria: CBTSWE1 – ADS 571
 */
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/alteraProduto")
public class AlteraProdutoServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id                 = Integer.parseInt(request.getParameter("id"));
        String nome            = request.getParameter("nome");
        int unidadeCompra      = Integer.parseInt(request.getParameter("unidadeCompra"));
        String descricao       = request.getParameter("descricao");
        double qtdPrevistoMes  = Double.parseDouble(request.getParameter("qtdPrevistoMes"));
        double precoMaxComprado = Double.parseDouble(request.getParameter("precoMaxComprado"));

        Banco banco = new Banco();
        Produto produto = banco.buscaProdutoPeloId(id);
        produto.setNome(nome);
        produto.setUnidadeCompra(unidadeCompra);
        produto.setDescricao(descricao);
        produto.setQtdPrevistoMes(qtdPrevistoMes);
        produto.setPrecoMaxComprado(precoMaxComprado);

        response.sendRedirect("listaProdutos");
    }
}