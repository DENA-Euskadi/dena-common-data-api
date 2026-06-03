package dena.api.data.model.payments.directdebit;

import java.time.LocalDate;

import dena.api.data.model.DN00IsDENADataModelObject;
import dena.api.data.model.payments.DN00PaymentMedium;
import dena.api.data.model.payments.DN00PaymentMediumHint;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import r01f.objectstreamer.annotations.MarshallField;
import r01f.objectstreamer.annotations.MarshallField.MarshallFieldAsXml;
import r01f.objectstreamer.annotations.MarshallType;
import r01f.types.datetime.TimeFrequency;

@MarshallType(as="directDebitData")
@Accessors(prefix="_")
public class DN00DirectDebitData 
  implements DN00IsDENADataModelObject {

	private static final long serialVersionUID = -2187785893086058344L;	
/////////////////////////////////////////////////////////////////////////////////////////
//	FIELDS
/////////////////////////////////////////////////////////////////////////////////////////
	/**
	 * When the direct debit was set
	 */
	@MarshallField(as="startDate",
				   whenXml=@MarshallFieldAsXml(attr=true))
	@Getter @Setter private LocalDate _setAt;
	/**
	 * When the direct debit expires (if any)
	 * (if null the direct debit is valid until revoked)
	 */
	@MarshallField(as="expiresAt",
				   whenXml=@MarshallFieldAsXml(attr=true))
	@Getter @Setter private LocalDate _expiresAt;
	/**
	 * The frequency of the direct debit (weekly, monthly, etc)
	 */
	@MarshallField(as="frequency",
				   whenXml=@MarshallFieldAsXml(attr=true))	
	@Getter @Setter private TimeFrequency _frequency;
	/**
	 * The medium of the direct debit (bank transfer, credit card, etc)
	 */
	@MarshallField(as="medium",
				   whenXml=@MarshallFieldAsXml(attr=true))
	@Getter @Setter private DN00PaymentMedium _medium;
	/**
	 * A "hint" of the direct debit (e.g. the last 4 digits of the credit card, the bank account number, etc)
	 * This is just a hint for the user, it doesn't have to be the actual bank account number or credit card number
	 */
	@MarshallField(as="mediumHint",
				   whenXml=@MarshallFieldAsXml(attr=true))
	@Getter @Setter private DN00PaymentMediumHint _mediumHint;
}
