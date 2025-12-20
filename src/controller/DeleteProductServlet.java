package controller;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;

public class DeleteProductServlet extends HttpServlet {

    private final ProductDAO dao = new ProductDAOImpl();

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        int id = Integer.parseInt(req.getParameter("id"));
        dao.deleteProduct(id);
        res.getWriter().println("Product Deleted");
    }
}
