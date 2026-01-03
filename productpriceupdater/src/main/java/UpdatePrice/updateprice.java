package UpdatePrice;

import jakarta.servlet.ServletException;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet implementation class updateprice
 */
@WebServlet("/updateprice")
public class updateprice extends HttpServlet {
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int productId = Integer.parseInt(request.getParameter("productId"));
        double newPrice = Double.parseDouble(request.getParameter("newPrice"));

        // Simulated database
        double price = 0;
        String productName = "";

        // Simple if-else to check product
        if(productId == 1) {
            productName = "Laptop";
            price = newPrice;
        } else if(productId == 2) {
            productName = "Mobile";
            price = newPrice;
        } else if(productId == 3) {
            productName = "Headphones";
            price = newPrice;
        }

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("<html><body>");

        if(productName.equals("")) {
            out.println("<h3>Product ID not found!</h3>");
        } else {
            out.println("<h3>Product: " + productName + "</h3>");
            out.println("<h3>New Price Updated: ₹" + price + "</h3>");
        }

        out.println("<br><a href='updateproduct.html'>Update Another Product</a>");
        out.println("</body></html>");
    }
}