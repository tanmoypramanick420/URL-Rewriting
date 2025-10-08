package com.tp.backend;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/servlet2")
public class Servlet2 extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		service(req, resp);
	}
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		service(req, resp);
	}
	@Override
	protected void service(HttpServletRequest arg0, HttpServletResponse arg1) throws ServletException, IOException {
		arg1.setContentType("text/html");
		PrintWriter out = arg1.getWriter();
		String name = arg0.getParameter("name");
		String phn = arg0.getParameter("phone");
		out.println("<h1 style=\"color: red\">Servlet 2</h1>");
		out.println("<h5>Name : "+name+"</h5>");
		out.println("<h5>Phone No. : "+phn+"</h5>");
		out.println("<a href=\"servlet1\"><button>Servlet 1</button></a>");
	}
}
