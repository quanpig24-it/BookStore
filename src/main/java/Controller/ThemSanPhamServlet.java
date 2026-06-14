package Controller;

import java.io.File;
import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

import dao.SanPhamDAO;
import model.SanPham;
import model.TacGia;
import model.TheLoai;

@WebServlet("/themSanPham")
@MultipartConfig(
    fileSizeThreshold = 1024 * 1024,
    maxFileSize = 1024 * 1024 * 10,
    maxRequestSize = 1024 * 1024 * 50
)
public class ThemSanPhamServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        try {

            String tenSP = request.getParameter("tenSP");
            double gia = Double.parseDouble(request.getParameter("gia"));
            String moTa = request.getParameter("moTa");

            int soLuong = Integer.parseInt(request.getParameter("soLuong"));
            int namXuatBan = Integer.parseInt(request.getParameter("namXuatBan"));
            String nhaXuatBan = request.getParameter("nhaXuatBan");

            int maTL = Integer.parseInt(request.getParameter("maTL"));
            int maTG = Integer.parseInt(request.getParameter("maTG"));

            // Upload ảnh
            Part filePart = request.getPart("anh");

            String fileName = System.currentTimeMillis() + "_"
                    + filePart.getSubmittedFileName();

            String uploadPath = getServletContext()
                    .getRealPath("/img");

            File uploadDir = new File(uploadPath);

            if (!uploadDir.exists()) {
                uploadDir.mkdirs();
            }

            filePart.write(uploadPath + File.separator + fileName);

            // Đường dẫn lưu DB
            String anh = "img/" + fileName;

            SanPham sp = new SanPham(
                    0,
                    tenSP,
                    gia,
                    anh,
                    moTa,
                    soLuong,
                    namXuatBan,
                    nhaXuatBan,
                    new TheLoai(maTL, ""),
                    new TacGia(maTG, "", null, "", "")
            );

            SanPhamDAO spDAO = new SanPhamDAO();
            spDAO.insert(sp);

            response.sendRedirect(
                    request.getContextPath()
                    + "/quanLySanPham.jsp?success=true");

        } catch (Exception e) {
            e.printStackTrace();

            response.sendRedirect(
                    request.getContextPath()
                    + "/themSanPham.jsp?error=true");
        }
    }
}