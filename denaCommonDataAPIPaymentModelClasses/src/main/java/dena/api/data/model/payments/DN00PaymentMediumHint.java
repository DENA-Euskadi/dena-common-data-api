package dena.api.data.model.payments;

import dena.api.data.model.DN00IsDENADataModelObject;
import dena.api.data.model.oids.DN00DataFinancialIDs.DN00BankAccountID;
import dena.api.data.model.oids.DN00DataFinancialIDs.DN00PaymentCardID;
import r01f.objectstreamer.annotations.MarshallType;

/**
 * A hint of the payment medium (e.g. the last 4 digits of the credit card, the bank account number, etc)
 * This is just a hint for the user, it doesn't have to be the actual bank account number or credit card number
 */
@MarshallType(as="paymentMediumHint")
public record DN00PaymentMediumHint(String hint)
   implements DN00IsDENADataModelObject {
	
	public DN00PaymentMediumHint(final DN00BankAccountID bankAccountId) {
		this(bankAccountId != null 
					? String.format("%s ***** %s",
									bankAccountId.getIBANParts()
												 .bankID(),
									bankAccountId.asString()
								  			 	 .substring(bankAccountId.asString().length()-6))	// last 6 digits of the bank account number (e.g. "******123456")
 				    : null);	
	}
	public DN00PaymentMediumHint(final DN00PaymentCardID paymentCardId) {
		this(paymentCardId != null 
					? String.format("%s ***** %s",
									paymentCardId.getCardType(),
									paymentCardId.asString()
								  			     .substring(paymentCardId.asString().length()-4))	// last 4 digits of the payment card number (e.g. "******123456")
 				    : null);	
	}
}
