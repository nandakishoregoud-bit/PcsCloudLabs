package com.dao;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import database.DBUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/scheduleFromOldestServlet")
public class ScheduleFromOldestServlet extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	    String course = req.getParameter("course");
	    String scheduleDate = req.getParameter("scheduleDate");
	    String[] selectedIds = req.getParameterValues("selectedIds");

	    if (selectedIds == null || selectedIds.length == 0) {
	        resp.getWriter().println("No demos selected for scheduling.");
	        return;
	    }

	    try (Connection conn = DBUtil.getConnection()) {
	        String updateSql = "UPDATE demo SET isSchedule = true, ScheduleDate = ? WHERE demoId = ?";
	        PreparedStatement updateStmt = conn.prepareStatement(updateSql);

	        for (String idStr : selectedIds) {
	            int demoId = Integer.parseInt(idStr);
	            updateStmt.setString(1, scheduleDate);
	            updateStmt.setInt(2, demoId);
	            updateStmt.addBatch();
	        }

	        updateStmt.executeBatch();

	        resp.sendRedirect("unscheduledDemosServlet");

	    } catch (Exception e) {
	        e.printStackTrace();
	        resp.getWriter().println("Error scheduling demos.");
	    }
	}

}
