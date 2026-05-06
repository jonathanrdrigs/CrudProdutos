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

@WebServlet("/removeProduto")
public class RemoveProdutoServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.valueOf(request.getParameter("id"));

        Banco banco = new Banco();
        banco.removeProduto(id);

        response.sendRedirect("listaProdutos");
    }
}