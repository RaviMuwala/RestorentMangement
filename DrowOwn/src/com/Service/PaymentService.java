package com.Service;


import com.dao.PaymentDao;
import com.model.Payment;

public class PaymentService {
    private PaymentDao paymentDAO;

    public PaymentService(PaymentDao paymentDAO) {
        this.paymentDAO = paymentDAO;
    }

    public void makePayment(Payment payment) throws Exception {
        if (payment.getMode() == null || payment.getMode().isEmpty()) {
            throw new Exception("Payment mode cannot be empty");
        }
        paymentDAO.savePayment(payment);
    }

    public Payment getPaymentByOrderId(int orderId) throws Exception {
        return paymentDAO.getPaymentByOrderId(orderId);
    }
}
