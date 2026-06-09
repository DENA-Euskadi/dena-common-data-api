package dena.api.data.model.payments.directdebit;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;

import dena.api.data.model.payments.DN00PaymentDataExchangedBase;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import r01f.objectstreamer.annotations.MarshallField;
import r01f.objectstreamer.annotations.MarshallField.MarshallFieldAsXml;
import r01f.objectstreamer.annotations.MarshallType;

@MarshallType(as="directDebitPayment")
@Accessors(prefix="_")
public class DN00DirectDebitPayment 
	 extends DN00PaymentDataExchangedBase<DN00DirectDebitPayment> {	// it's a "main" DENA data object (data sent by the origin admin)

	 private static final long serialVersionUID = 7651689121786520600L;
/////////////////////////////////////////////////////////////////////////////////////////
//	FIELDS
/////////////////////////////////////////////////////////////////////////////////////////	 
	/**
	 * Data about the direct debit (when it was set, when it expires, the medium, the frequency, etc)
	 */
	@MarshallField(as="directDebitData")
	@Getter @Setter private DN00DirectDebitData _directDebitData;
	/**
	 * Next charge at
	 */
	@MarshallField(as="nextChargeAt",
				   whenXml=@MarshallFieldAsXml(attr=true))
	@Getter @Setter private LocalDate _nextChargeAt;
	/**
	 * Next charge amount in euros
	 */
	@MarshallField(as="nextChargeAmountInEuro",
				   whenXml=@MarshallFieldAsXml(attr=true))
	@Getter @Setter private double _nextChargeAmountInEuro;
	/**
	 * History of the direct debit charges
	 */
	@MarshallField(as="history",
				   whenXml=@MarshallFieldAsXml(collectionElementName="item"))
	@Getter @Setter private Collection<DN00DirectDebitPaymentHistoryItem> _history;
	/**
	 * Direct debit status (ACTIVE, CANCELED, EXPIRED).
	 */
	@MarshallField(as="paymentStatus")
	@Getter @Setter private DN00DirectDebitStatus _paymentStatus;
/////////////////////////////////////////////////////////////////////////////////////////
//	METHODS
/////////////////////////////////////////////////////////////////////////////////////////
////////// Amount
	public long getNextChargeAmountInEuroCents() {
		return (long)(this.getNextChargeAmountInEuro() * 100);
	}
	public long getNextChargeAmountInEuroIfSurchargedCents() {
		return (long)(this.getNextChargeAmountInEuro() * 100);
	}
////////// History
	public DN00DirectDebitPayment addHistoryItem(final DN00DirectDebitPaymentHistoryItem item) {
		if (item == null) return this;	// ignore nulls
		if (this.getHistory() == null) this.setHistory(new ArrayList<>());
		this.getHistory().add(item);
		return this;
	}
}
