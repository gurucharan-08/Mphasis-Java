package com.mphasis.myfirsthibernate.main;

import java.time.LocalDate;

import com.mphasis.myfirsthibernate.DAO.PaymentDAO;
import com.mphasis.myfirsthibernate.model.CardPayment;
import com.mphasis.myfirsthibernate.model.Payment;
import com.mphasis.myfirsthibernate.model.UPIPayment;

public class MainPayment {
	
	public static void main(String[] args) {
		
		PaymentDAO pd=new PaymentDAO();
		Payment p1=new Payment();
		p1.setId("P1");
		p1.setAmount(1000);
		
		pd.save(p1);
		
		UPIPayment p2 = new UPIPayment();
		p2.setId("P2");
		p2.setUpiid("abc-hdfc@gpay");
		
		p2.setPaymentapp("GPAY");
		p2.setAmount(2000);
		pd.save(p2);
		CardPayment p3=new CardPayment();
		p3.setId("P3");
		p3.setCardno("123456789");
		p3.setExpiry(LocalDate.parse("2029-02-21"));
		p3.setAmount(3000);
		pd.save(p3);
	}

	

}
