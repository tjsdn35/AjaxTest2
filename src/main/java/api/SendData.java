package api;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/SendData")
public class SendData extends HttpServlet {
	private static final long serialVersionUID = 1L;

	// /SendData?name=태훈이&age=22
	protected void doGet(
			HttpServletRequest request, 
			HttpServletResponse response) 
					throws ServletException, IOException {
		
		request.setCharacterEncoding("UTF-8");
		String  name = request.getParameter("name");
		int     age  = Integer.parseInt(request.getParameter("age"));
		
		response.setContentType("text/html;charset=\"UTF-8\"");
		PrintWriter out = response.getWriter();
		String   html  = "<meta charset='UTF-8'>";
		html          += "<h2>서블릿입니다</h2>";
		html          += "<p>이름:" + name + "</p>";  
		html          += "<p>나이:" + age + "</p>";  
		out.print( html );		
		out.close();
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}
}






