package com.dao;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import com.dao.pojo.Demo;

import database.DBUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/bookfordemoServlet")
public class BookForDemoSrvlet extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		String name = req.getParameter("name");
		String email = req.getParameter("email");
		String number = req.getParameter("number");
		String address = req.getParameter("address");
		String course = req.getParameter("course");
		
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
		String formattedDate = LocalDateTime.now().format(formatter);
		
		if(name !=null && email!=null && number !=null &&
				address !=null && course !=null) {
		Connection connection = null;
		try {
			//Step-1 and Step-2
			connection = DBUtil.getConnection();
			
			
			/*
			 * String sql = "SELECT * FROM user WHERE email = ?"; PreparedStatement pst =
			 * connection.prepareStatement(sql); pst.setString(1, email);
			 * 
			 * ResultSet rs = pst.executeQuery();
			 */
			
			
				
				String sql1 = "INSERT INTO demo (name ,Email ,mobile ,Course,address,date) VALUES (?, ?, ?, ?, ?, ?)";
				PreparedStatement stml = connection.prepareStatement(sql1);
				stml.setString(1, name);
				stml.setString(2, email);
				stml.setString(3, number);
				stml.setString(4, course);
				stml.setString(5, address);
				stml.setString(6, formattedDate);
				
				int noOfRows = stml.executeUpdate();
				if(noOfRows > 0) {
					
					Demo newdemo = new Demo();
					newdemo.setName(name);
					newdemo.setEmail(email);
					newdemo.setNumber(number);
					newdemo.setCourse(course);
					newdemo.setAddress(address);
					
					String success = EmailUtil.sendemail(email, newdemo);
					req.getSession().setAttribute("emailmessage", success);
					req.getSession().setAttribute("demomessage", "You succussfully registered for Demo class");
					req.getSession().setAttribute("demomessagecolor", "green");
					resp.sendRedirect("index.jsp");
				}
			
		} catch (Exception e) {
			e.printStackTrace(); // For debugging, replace with logger in real projects
            req.getSession().setAttribute("demomessage", "An error occurred while booking your demo. Please try again later.");
            req.getSession().setAttribute("demomessagecolor", "red");
            resp.sendRedirect("index.jsp");
		}finally {
			DBUtil.closeConnection(connection);
		}
		
	}else {
		
		req.getSession().setAttribute("demomessage", "All fields are required!");
		req.getSession().setAttribute("demomessagecolor", "red");
        resp.sendRedirect("demobook.jsp");
		
	}
	
}
}


// interface -> class        ---->  implements
// interface -> interface    ---->   extends
// class  -> class           ---->   extends