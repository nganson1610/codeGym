package com.example.codegym.controller;

import com.example.codegym.model.Room;
import com.example.codegym.repository.RoomRepository;
import com.example.codegym.repository.RoomRepositoryImpl;
import jakarta.servlet.Servlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/room")
public class RoomServlet extends HttpServlet {
    private RoomRepository roomRepository;

    @Override
    public void init(){
        roomRepository = new RoomRepositoryImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String action = request.getParameter("action");

        try{
            if(action != null && action.equals("create")){
                showCreateForm(request,response);
            }
            else{
                listAllRoom(request,response);
                request.setAttribute(
                        "contentPage",
                        "/WEB-INF/views/room-list.jsp"
                );
                request.getRequestDispatcher(
                        "/WEB-INF/views/layout/main.jsp"
                ).forward(request, response);
            }

        }
        catch (IllegalArgumentException e) {
            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    e.getMessage()
            );

        } catch (RuntimeException e) {
            log("Load all room error", e);

            response.sendError(
                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR
            );
        }
       catch (SQLException e){
            log("Load room list error", e);
        }
    }

    private void listAllRoom(HttpServletRequest request,
                                HttpServletResponse response)
            throws ServletException, IOException,SQLException {
        try{

            List<Room> rooms = roomRepository.getAll();
            request.setAttribute("rooms",rooms);
        }
        catch (Exception ex)
        {

        }
    }
    private void showCreateForm(HttpServletRequest request,
                                HttpServletResponse response)
            throws ServletException, IOException {

        try {
            request.setAttribute(
                    "paymentMethods", roomRepository.getAllPaymentMethod() );

            request.setAttribute(
                    "contentPage",
                    "/WEB-INF/views/create.jsp"
            );
            request.getRequestDispatcher(
                    "/WEB-INF/views/layout/main.jsp"
            ).forward(request, response);


        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}
