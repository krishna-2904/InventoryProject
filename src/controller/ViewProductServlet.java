package controller;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

public class ViewProductServlet extends HttpServlet {

    private final ProductDAO dao = new ProductDAOImpl();

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        List<Product> list = dao.getAllProducts();
        res.setContentType("text/html");

        var out = res.getWriter();
        out.println("<h2>Inventory</h2>");
        for (Product p : list) {
            out.println(p.getId() + " " + p.getName() + " " +
                        p.getPrice() + " " + p.getQuantity() + "<br>");
        }
    }
}
