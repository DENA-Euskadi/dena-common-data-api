package dena.api.data.model.economicbenefit;

import java.time.Instant;

import dena.api.data.model.DN00DENADataExchangedObjectBase;
import dena.api.data.model.DN00IsDENADataExchangedObject;
import dena.api.data.model.administrativeservices.DN00AdmistrativeServiceProcedureRecord;
import dena.api.data.model.administrativeservices.DN00IsAdministrativeServiceProcedureRecordDependent;
import dena.api.data.model.oids.DN00DataEconomicBenefitIDs.DN00EconomicBenefitID;
import dena.api.data.model.oids.DN00DataEconomicBenefitOIDs.DN00EconomicBenefitOID;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import r01f.locale.LanguageTexts;
import r01f.objectstreamer.annotations.MarshallField;
import r01f.objectstreamer.annotations.MarshallField.MarshallDateFormat;
import r01f.objectstreamer.annotations.MarshallField.MarshallFieldAsXml;
import r01f.objectstreamer.annotations.MarshallType;
import r01f.types.money.Money;
import r01f.types.payments.PaymentMedium;
import r01f.types.payments.PaymentMediumHint;

/**
 * An economic benefit / payment made to a person, exchanged between the origin administration and DENA.
 *
 * Used by data types like:
 * 		- PEV payments made (vivienda)
 * 		- economic benefits (prestaciones)
 */
@MarshallType(as="economicBenefit")
@Accessors(prefix="_")
public class DN00EconomicBenefit
	 extends DN00DENADataExchangedObjectBase<DN00EconomicBenefitOID,DN00EconomicBenefitID,
											 DN00EconomicBenefit>
  implements DN00IsEconomicBenefitDataObject,
  			 DN00IsAdministrativeServiceProcedureRecordDependent,
			 DN00IsDENADataExchangedObject {	// it's a "main" DENA data object (data sent by the origin admin)

	private static final long serialVersionUID = -6629348455120730711L;
/////////////////////////////////////////////////////////////////////////////////////////
//	FIELDS
/////////////////////////////////////////////////////////////////////////////////////////	
////////// --- Record (expediente) where this [administrative notice] belongs to (if any)
	/**
	 * Record (expediente) where this [administrative notice] belongs to (if any)
	 */
	@MarshallField(as="record")
	@Getter @Setter protected DN00AdmistrativeServiceProcedureRecord _record;
	
////////// --- Benefit data 
	////////// Amount
	/**
	 * The amount of the economic benefit / payment
	 */
	@MarshallField(as="amount")
	@Getter @Setter private Money _amount;
	/**
	 * Payment ordered date (if any)
	 */
	@MarshallField(as="paymentOrderedAt",dateFormat=@MarshallDateFormat(use=MarshallField.DateFormat.ISO8601),
				   whenXml=@MarshallFieldAsXml(attr=true))
	@Getter @Setter private Instant _paymentOrderedAt;
	
	/**
	 * Current state of the economic benefit
	 */
	@MarshallField(as="state")
	@Getter @Setter private DN00EconomicBenefitState _state;
	/**
	 * The payment method used (bank transfer, credit card, etc)
	 */
	@MarshallField(as="medium",
				   whenXml=@MarshallFieldAsXml(attr=true))
	@Getter @Setter private PaymentMedium _medium;
	/**
	 * A "hint" of the payment method used (e.g. the last 4 digits of the credit card, the bank account number, etc)
	 * This is just a hint for the user, it doesn't have to be the actual bank account number or credit card number
	 */
	@MarshallField(as="mediumHint",
				   whenXml=@MarshallFieldAsXml(attr=true))
	@Getter @Setter private PaymentMediumHint _mediumHint;
/////////////////////////////////////////////////////////////////////////////////////////
//	METHODS
/////////////////////////////////////////////////////////////////////////////////////////
	public long getAmountInEuroCents() {
		return _amount != null ? _amount.getAmountInCents()
							   : 0;
	}
/////////////////////////////////////////////////////////////////////////////////////////
//	DISPLAY NAME
/////////////////////////////////////////////////////////////////////////////////////////
	@Override
	public LanguageTexts getDisplayNameByLanguage() {
		// return the state description (if any)
		return _state != null ? _state.getDescriptionByLanguage()
							  : null;
	}
}
