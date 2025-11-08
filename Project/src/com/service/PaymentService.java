package com.service;

import java.sql.Connection;

import com.dao.ConnectionUtil;
import com.dao.PaymentDao;
import com.model.Payment;

public class PaymentService {
    private PaymentDao paymentDAO;
    public PaymentService(PaymentDao paymentDAO) { this.paymentDAO = paymentDAO; }

    public void makePayment(Payment payment) throws Exception {
        if (payment.getMode() == null || payment.getMode().trim().isEmpty()) throw new Exception("Payment mode cannot be empty");
        try (Connection con = ConnectionUtil.getConnection()) {
            paymentDAO.savePayment(con, payment);
        } catch (Exception e) {
            throw new Exception("Failed to make payment: " + e.getMessage(), e);
        }
    }

    public Payment getPaymentByOrderId(int orderId) throws Exception {
        try (Connection con = ConnectionUtil.getConnection()) {
            return paymentDAO.getPaymentByOrderId(con, orderId);
        } catch (Exception e) {
            throw new Exception("Error fetching payment: " + e.getMessage(), e);
        }
    }
}
