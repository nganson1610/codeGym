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
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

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

    private void findByKeyword(HttpServletRequest request,
                             HttpServletResponse response)
            throws ServletException, IOException,SQLException {
        try{
            String keyword = request.getParameter("keyword");
            List<Room> rooms = roomRepository.findByKeyword(keyword);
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

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String action = request.getParameter("action");
        try{
            if(action != null && action.equals("delete")){
                deleteRoom(request,response);
            } else if (action.equals("search")) {
                findByKeyword(request,response);
                request.setAttribute(
                        "contentPage",
                        "/WEB-INF/views/room-list.jsp"
                );
                request.getRequestDispatcher(
                        "/WEB-INF/views/layout/main.jsp"
                ).forward(request, response);
            } else{
                List<String> messages = ValidateRoom(request);
                if(messages.size() > 0){
                    String result = String.join("</br>", messages);
                    request.setAttribute("errorMessage", messages);
                    request.getSession().setAttribute(   "errorMessage",    messages   );
                    response.sendRedirect(
                            request.getContextPath() + "/room?action=create"
                    );
//                    request.setAttribute(
//                            "contentPage",
//                            "/WEB-INF/views/create.jsp"
//                    );
//
//                    request.getRequestDispatcher(
//                            "/WEB-INF/views/layout/main.jsp"
//                    ).forward(request, response);
//                    return;
                }
                else {
                    createRoom(request, response);
                }
            }
        }
        catch (Exception ex){

        }
    }
    private  List<String> ValidateRoom(HttpServletRequest request){
        String hireFullName = request.getParameter("hireFullName");
        String mobile = request.getParameter("mobile");
        String start_date = request.getParameter("start_date");
        String paymentId = request.getParameter("paymentId");
        String note = request.getParameter("note");

        List<String> messages = new ArrayList<>();
        if(hireFullName == null){
            messages.add("Họ tên nguười thuê không được phép để trống");
        }else if (hireFullName.length() < 5 || hireFullName.length() > 50){
            messages.add("Số ký tự Họ tên người thuê nằm trong khoảng 5 đến 50 ký tự");
        } else if (!isValidInput(hireFullName)) {
            messages.add("Họ tên không được chứa ký tự đặc biệt");
        }

        if(mobile == null){
            messages.add("Số điện thoại không được để trống.");
        }
        else if(mobile.length() > 10){
            messages.add("Số điện thoại không được lơn hơn 10 ký tự.");
        }
        else if(!isValidPhone(mobile)){
            messages.add("Số điện thoại không đúng định dạng");
        }
        LocalDate date = LocalDate.parse(start_date);
        LocalDate currentDate = LocalDate.now();
        if(date.isBefore(currentDate)){
            messages.add("Ngày bắt đầu không được trước ngày hiện tại");
        }
        if(note == null){
            messages.add("Ghi chú không được phép để trống");
        }else if(note.length() > 200){
            messages.add("Ghi chú không vượt quá 200 ký tự");
        }


        return  messages;
    }
    private void createRoom(HttpServletRequest request,
                                HttpServletResponse response)
            throws ServletException, IOException {

        String hireFullName = request.getParameter("hireFullName");
        String mobile = request.getParameter("mobile");
        String start_date = request.getParameter("start_date");
        String paymentId = request.getParameter("paymentId");
        String note = request.getParameter("note");

        Room room = new Room();
        room.setHireFullName(hireFullName);
        room.setMobile(mobile);
        room.setPaymentId(Integer.parseInt(paymentId));
        room.setNote(note);
        //java.sql.Date startDate = java.sql.Date.valueOf(start_date);
        LocalDate date = LocalDate.parse(start_date);
        room.setStartDate(date);
        try {
            roomRepository.create(room);

            request.getSession().setAttribute(
                    "successMessage",
                    "Thêm danh mục thành công!"
            );

            response.sendRedirect(
                    request.getContextPath() + "/room"
            );

        } catch (NumberFormatException e) {



        } catch (IllegalArgumentException e) {

        } catch (SQLException e) {
            throw new ServletException(
                    "Lỗi database khi thêm Category", e
            );
        }
    }
    private   boolean isValidInput(String value) {
        if (value == null || value.trim().isEmpty()) {
            return false;
        }
        String regex = "^[\\p{L}]+(?:\\s+[\\p{L}]+)*$";
        return value.matches(regex);
    }


    public static boolean isValidPhone(String phone) {
        Pattern PHONE_PATTERN =
                Pattern.compile("^(0|\\\\+84)(3|5|7|8|9)[0-9]{8}$");
        if (phone == null || phone.trim().isEmpty()) {
            return false;
        }
        String regex = "^(0|\\+84)(3|5|7|8|9)[0-9]{8}$";
        return phone.matches(regex);
    }

    private void deleteRoom(HttpServletRequest request,
                            HttpServletResponse response)
            throws ServletException, IOException {

        String deleteRoomId = request.getParameter("deleteRoomId");
        List<String> ids =  Arrays.asList(deleteRoomId.split(";"));

        try {
            for (String id : ids){
                if(!id.isBlank() && !id.contains(";")){
                    roomRepository.delete(Integer.parseInt(id));
                }
            }
            request.getSession().setAttribute(
                    "successMessage",
                    "Xóa phòng thannh công!"
            );
            response.sendRedirect(
                    request.getContextPath() + "/room"
            );

        } catch (NumberFormatException e) {
        } catch (IllegalArgumentException e) {

        } catch (SQLException e) {
            throw new ServletException(
                    "Lỗi database khi thêm Category", e
            );
        }
    }
}
