package com.pavan;

 public abstract class Plan
	{  
	         protected double rate;  
	         abstract void getRate();  
	         public int unit;
	         public void calculateBill(int units)
	         {  
	              System.out.println(units*rate);  
	         }  
	}  
