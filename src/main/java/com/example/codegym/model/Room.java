package com.example.codegym.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

public class Room {
    private  int stt;
    private  int id;
    private  String  hireFullName;
    private  String mobile;
    private LocalDate startDate;
    private  int paymentId;
    private  String note;
    private  String paymentName;
    public  Room(){
    }
    public  int getId(){
        return  id;
    }
    public  void  setId(int id){
        this.id = id;
    }

    public  int getStt(){
        return  this.stt;
    }
    public  void  setStt(int stt){
        this.stt = stt;
    }

    public  String getHireFullName(){
        return  hireFullName;
    }
    public  void  setHireFullName(String hireFullName){
        this.hireFullName = hireFullName;
    }
    public  String getMobile(){
        return  mobile;
    }
    public  void  setMobile(String mobile){
        this.mobile = mobile;
    }

    public  LocalDate getStartDate(){
        return  startDate;
    }
    public  void  setStartDate(LocalDate startDate){
        this.startDate = startDate;
    }

    public  String getNote(){
        return  this.note;
    }
    public  void  setNote(String note){
        this.note = note;
    }

    public  int getPaymentId(){
        return  paymentId;
    }
    public  void  setPaymentId(int paymentId){
        this.paymentId = paymentId;
    }

    public  String getPaymentName(){
        return  this.paymentName;
    }
    public  void  setPaymentName(String paymentName){
        this.paymentName = paymentName;
    }
}
