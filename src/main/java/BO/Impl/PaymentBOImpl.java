package BO.impl;

import BO.custom.PaymentBO;
import dao.DAOFactory;
import dao.custom.PaymentDAO;
import dto.PaymentDTO;
import entity.Payment;
import java.util.ArrayList;
import java.util.List;

public class PaymentBOImpl implements PaymentBO {

    private final PaymentDAO paymentDAO =
            (PaymentDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.PAYMENT);

    private Payment toEntity(PaymentDTO dto) {
        return new Payment(dto.getPaymentId(), dto.getInvoiceId(), dto.getPaymentDate(),
                dto.getPaymentMethod(), dto.getAmount(), dto.getPaymentStatus());
    }

    private PaymentDTO toDTO(Payment p) {
        return new PaymentDTO(p.getPaymentId(), p.getInvoiceId(), p.getPaymentDate(),
                p.getPaymentMethod(), p.getAmount(), p.getPaymentStatus());
    }

    @Override
    public boolean savePayment(PaymentDTO dto) throws Exception {
        return paymentDAO.save(toEntity(dto));
    }

    @Override
    public boolean updatePayment(PaymentDTO dto) throws Exception {
        return paymentDAO.update(toEntity(dto));
    }

    @Override
    public boolean deletePayment(int id) throws Exception {
        return paymentDAO.delete(id);
    }

    @Override
    public PaymentDTO searchPayment(int id) throws Exception {
        Payment p = paymentDAO.search(id);
        return p == null ? null : toDTO(p);
    }

    @Override
    public List<PaymentDTO> getAllPayments() throws Exception {
        List<PaymentDTO> dtoList = new ArrayList<>();
        for (Payment p : paymentDAO.getAll()) dtoList.add(toDTO(p));
        return dtoList;
    }
}
