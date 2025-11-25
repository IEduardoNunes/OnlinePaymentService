package model.services;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import model.entities.Contract;
import model.entities.Installment;

public class ContractService {

	private OnlinePaymentService onlinePaymentService;
	
	DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");

	public ContractService(OnlinePaymentService onlinePaymentService) {
		this.onlinePaymentService = onlinePaymentService;
	}

	public OnlinePaymentService getOnlinePaymentService() {
		return onlinePaymentService;
	}

	public void setOnlinePaymentService(OnlinePaymentService onlinePaymentService) {
		this.onlinePaymentService = onlinePaymentService;
	}
	
	public void processContract(Contract contract, Integer months) {
		Double basicQuota = contract.getTotalValue() / months;
		
		for (int i = 1; i<= months; i++) {
			LocalDate date = contract.getDate().plusMonths(i);
			
			Double interest = onlinePaymentService.interest(basicQuota, i);
			Double paymentFee = onlinePaymentService.paymentFee(basicQuota + interest);
			
			Double quota = basicQuota + interest + paymentFee;
			contract.getInstallment().add(new Installment(date, quota));
		}
	}
}
