package api;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/DataServer")
public class Data extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(
			HttpServletRequest request, 
			HttpServletResponse response) 
					throws ServletException, IOException {
		String  data = "{\r\n"
				+ "  \"dataList\" : [\r\n"
				+ "	  {\r\n"
				+ "	     \"name\"     : \"강호순\",\r\n"
				+ "	     \"language\" : \"Java\",\r\n"
				+ "	     \"age\"      : 34\r\n"
				+ "	  },\r\n"
				+ "	  {\r\n"
				+ "	     \"name\"     : \"유재돌\",\r\n"
				+ "	     \"language\" : \"javascript\",\r\n"
				+ "	     \"age\"      : 277\r\n"
				+ "	  },\r\n"
				+ "	  {\r\n"
				+ "	     \"name\"     : \"신동엽\",\r\n"
				+ "	     \"language\" : \"Spring\",\r\n"
				+ "	     \"age\"      : 36\r\n"
				+ "	  },\r\n"
				+ "	  {\r\n"
				+ "	     \"name\"     : \"서장훈\",\r\n"
				+ "	     \"language\" : \"Oracle\",\r\n"
				+ "	     \"age\"      : 33\r\n"
				+ "	  }\r\n"
				+ "	]\r\n"
				+ "}";
		
		
		
		response.setContentType("text/html; charset=\"UTF-8\"");
		PrintWriter  out  = response.getWriter();		
		out.print(data);
		out.close();
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}






