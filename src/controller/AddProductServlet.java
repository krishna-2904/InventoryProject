package controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;

public class AddProductServlet extends HttpServlet {

    private final ProductDAO dao = new ProductDAOImpl();

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        String name = req.getParameter("name");
        double price = Double.parseDouble(req.getParameter("price"));
        int qty = Integer.parseInt(req.getParameter("quantity"));
        String type = req.getParameter("type");

        Product p;
        if ("Perishable".equalsIgnoreCase(type)) {
            String expiry = req.getParameter("expiryDate");
            p = new PerishableProduct(0, name, price, qty, expiry);
        } else {
            p = new GeneralProduct(0, name, price, qty);
        }

        dao.addProduct(p);
        res.getWriter().println("Product Added Successfully");
    }
}
