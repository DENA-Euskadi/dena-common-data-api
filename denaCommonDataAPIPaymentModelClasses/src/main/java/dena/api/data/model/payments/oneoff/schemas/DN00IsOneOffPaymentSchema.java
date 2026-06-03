package dena.api.data.model.payments.oneoff.schemas;

import dena.api.data.model.oids.DN00DataFinancialIDs.DN00PaymentID;
import r01f.types.CanBeRepresentedAsString;

public interface DN00IsOneOffPaymentSchema
    // <SELF_TYPE extends DN00IsOneOffPaymentSchema<SELF_TYPE>> 
		 extends CanBeRepresentedAsString {
/////////////////////////////////////////////////////////////////////////////////////////
//	
/////////////////////////////////////////////////////////////////////////////////////////	
	public default DN00PaymentID paymentId() {
		return DN00PaymentID.forId(this.asString());
	}
	
	public boolean isValid(final String str);
}
