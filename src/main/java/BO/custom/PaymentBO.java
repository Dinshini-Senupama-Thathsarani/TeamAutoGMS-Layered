package BO.custom;

import BO.SuperBO;
import dto.PaymentDTO;
import java.util.List;

public interface PaymentBO extends SuperBO {
    boolean savePayment(PaymentDTO dto) throws Exception;
    boolean updatePayment(PaymentDTO dto) throws Exception;
    boolean deletePayment(int id) throws Exception;
    PaymentDTO searchPayment(int id) throws Exception;
    List<PaymentDTO> getAllPayments() throws Exception;
}
