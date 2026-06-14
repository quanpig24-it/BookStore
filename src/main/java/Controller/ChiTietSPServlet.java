package Controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import dao.SanPhamDAO;
import model.SanPham;

@WebServlet("/chi-tiet")
public class ChiTietSPServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private SanPhamDAO spDAO = new SanPhamDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String maSPStr = request.getParameter("maSP");
        
        try {
            if (maSPStr != null) {
                int maSP = Integer.parseInt(maSPStr);
                SanPham sp = spDAO.selectById(new SanPham(maSP, "", 0, "", "", 0, 0, "", null, null));

                if (sp != null) {
                    request.setAttribute("sp", sp);
                    request.getRequestDispatcher("chitietsanpham.jsp").forward(request, response);
                    return; 
                }
            }
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }
        
        response.sendRedirect("index.jsp");
    }
}