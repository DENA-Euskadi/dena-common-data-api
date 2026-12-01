package dena.api.data.model.payments;

import java.time.Instant;
import java.time.LocalDate;

import dena.api.data.model.DN00IsDENADataModelObject;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import r01f.objectstreamer.annotations.MarshallField;
import r01f.objectstreamer.annotations.MarshallField.MarshallFieldAsXml;
import r01f.objectstreamer.annotations.MarshallType;

@MarshallType(as="paymentDates")
@Accessors(prefix="_")
public class DN00PaymentDates  
  implements DN00IsDENADataModelObject {	// it's a "main" DENA data object (data sent by the origin admin)

	private static final long serialVersionUID = -7510049615553696416L;
/////////////////////////////////////////////////////////////////////////////////////////
//	FIELDS
/////////////////////////////////////////////////////////////////////////////////////////	 
	/**
	 * The due date	
	 * 		- one off payment: the date when the payment must be done
	 * 		- direct debit: the date when the payment will be done 
	 */
	@MarshallField(as="dueDate",
				   whenXml=@MarshallFieldAsXml(attr=true))
	@Getter @Setter private LocalDate _dueDate;
	/**
	 * The due date	
	 * 		- one off payment: the date when the payment with surcharge must be done
	 */
	@MarshallField(as="surchargeDueDate",
				   whenXml=@MarshallFieldAsXml(attr=true))
	@Getter @Setter private LocalDate _surchargeDueDate;
	/**
	 * The due date	
	 * TODO: for what??
	 */
	@MarshallField(as="surchargedAt",
				   whenXml=@MarshallFieldAsXml(attr=true))
	@Getter @Setter private LocalDate _surchargedAt;
	/**
	 * The payment issued date.
	 */
	@MarshallField(as="issuedAt",
			whenXml=@MarshallFieldAsXml(attr=true))
	@Getter @Setter private Instant _issuedAt;
	/**
	 * The payment date (if any)
	 */
	@MarshallField(as="paidAt",
				   whenXml=@MarshallFieldAsXml(attr=true))
	@Getter @Setter private Instant _paidAt;

}
