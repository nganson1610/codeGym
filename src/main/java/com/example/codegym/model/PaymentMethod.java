package com.example.codegym.model;

public class PaymentMethod {
    private  int id;
    private  String paymentName;
    public  PaymentMethod(){

    }

    public  int getId(){
        return  this.id;
    }
    public  void  setId(int id){
        this.id = id;
    }
    public  String getPaymentName(){
        return  this.paymentName;
    }
    public  void  setPaymentName(String paymentName){
        this.paymentName = paymentName;
    }
}
