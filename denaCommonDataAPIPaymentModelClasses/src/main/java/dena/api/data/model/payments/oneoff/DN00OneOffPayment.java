package dena.api.data.model.payments.oneoff;

import dena.api.data.model.payments.DN00PaymentDataExchangedBase;
import dena.api.data.model.payments.DN00PaymentDates;
import dena.api.data.model.payments.oneoff.schemas.DN00IsOneOffPaymentSchema;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import r01f.objectstreamer.annotations.MarshallField;
import r01f.objectstreamer.annotations.MarshallField.MarshallFieldAsXml;
import r01f.objectstreamer.annotations.MarshallType;
import r01f.types.money.Money;

@MarshallType(as="oneOffPayment", typeId = "payment")
@Accessors(prefix="_")
public class DN00OneOffPayment 
	 extends DN00PaymentDataExchangedBase<DN00OneOffPayment> {	// it's a "main" DENA data object (data sent by the origin admin)

	 private static final long serialVersionUID = 7651689121786520600L;
/////////////////////////////////////////////////////////////////////////////////////////
//	FIELDS
/////////////////////////////////////////////////////////////////////////////////////////	 
   
	 /**
	 * Payment Format
	 */
	@MarshallField(as="format",
			       whenXml=@MarshallFieldAsXml(attr=true))
    @Getter @Setter private DN00OneOffPaymentSchemaFormat _format;
	
	
	@MarshallField(as="schema")
	@Getter @Setter private DN00IsOneOffPaymentSchema _schema;
	 /**
	 * Payment dates
	 */
	@MarshallField(as="paymentDates")
	@Getter @Setter private DN00PaymentDates _paymentDates;
	/**
	 * Payment amount
	 */
	@MarshallField(as="amount")
	@Getter @Setter private Money _amount;
	/**
	 * Payment amount if surcharged
	 */
	@MarshallField(as="amountIfSurcharged")
	@Getter @Setter private Money _amountIfSurcharged;
	/**
	 * Payment data
	 */
	@MarshallField(as="data")
	@Getter @Setter private DN00OneOffPaymentData _data;
/////////////////////////////////////////////////////////////////////////////////////////
//	METHODS
/////////////////////////////////////////////////////////////////////////////////////////
////////// Amount
	public long getAmountInEuroCents() {
		return _amount.getAmountInCents();
	}
	public long getAmountIfSurchargedCents() {
		return  _amountIfSurcharged.getAmountInCents();
	}
	public DN00OneOffPaymentSchemaFormat getPaymentFormat() {
		return _id != null ? DN00OneOffPaymentSchemaFormat.from(_id) 
						   : null;
	}
}
