package tw.brad.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

import java.io.IOException;
import java.io.PrintWriter;

@MultipartConfig(
	location = "C:\\Users\\User\\eclipse-workspace\\BradWeb\\src\\main\\webapp\\upload"
		)
@WebServlet("/Brad12")
public class Brad12 extends HttpServlet {
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		resp.getWriter().append("Served at: ").append(req.getContextPath());

	}
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
		request.setCharacterEncoding("UTF-8");
		
		Part part = request.getPart("upload");
//		request.getParts(); //多檔上傳

		String name = part.getName();
		String sname = part.getSubmittedFileName();
		long len = part.getSize();
		System.out.printf("%s:%s:%d", name, sname, len);
		if (len > 0) {
			part.write(sname); //保留原檔案(不常用)
		}
		
		response.setContentType("text/html; charset=UTF=8");
		PrintWriter out = response.getWriter();
		
		response.flushBuffer();
	}

}
