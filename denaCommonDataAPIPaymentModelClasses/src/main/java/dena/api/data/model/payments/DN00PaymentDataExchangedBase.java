package dena.api.data.model.payments;

import java.util.Collection;

import dena.api.data.model.DN00DENADataExchangedObjectBase;
import dena.api.data.model.administrativeservices.DN00AdmistrativeServiceProcedureRecord;
import dena.api.data.model.administrativeservices.DN00IsAdministrativeServiceProcedureRecordDependent;
import dena.api.data.model.oids.DN00DataFinancialIDs.DN00PaymentID;
import dena.api.data.model.oids.DN00DataFinancialOIDs.DN00PaymentOID;
import dena.api.data.model.org.DN00OrgUnitReferenceWithRole;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import r01f.locale.HasLanguageTexts;
import r01f.locale.Language;
import r01f.locale.LanguageTexts;
import r01f.locale.LanguageTextsWrapper;
import r01f.objectstreamer.annotations.MarshallField;
import r01f.objectstreamer.annotations.MarshallField.MarshallFieldAsXml;
import r01f.types.payments.PaymentType;
import r01f.types.url.Url;

/**
 * Shared payment fields; only specialized payment models can be instantiated.
 */
@Accessors(prefix="_")
public abstract class DN00PaymentDataExchangedBase<SELF_TYPE extends DN00PaymentDataExchangedBase<SELF_TYPE>>
  			  extends DN00DENADataExchangedObjectBase<DN00PaymentOID,DN00PaymentID,
  			  										  SELF_TYPE>
 		   implements DN00IsAdministrativeServiceProcedureRecordDependent,	// payments usually belongs to a procedure record
 		   			  DN00IsPaymentDataObject {
	
	private static final long serialVersionUID = -8845657388082898102L;
/////////////////////////////////////////////////////////////////////////////////////////
//	FIELDS
/////////////////////////////////////////////////////////////////////////////////////////	 
////////// Service, procedure and record where this record belongs to
	/**
	 * The procedure record where this record belongs to
	 * (the record contains information about the service and procedure)
	 */
	@MarshallField(as="record")
	@Getter @Setter protected DN00AdmistrativeServiceProcedureRecord _record;
	
////////// Org units
	/**
	 * Org units participating in the administrative service 
	 */
	@MarshallField(as="participatingOrgUnits",
				   whenXml=@MarshallFieldAsXml(collectionElementName="unit"))
	@Getter @Setter protected Collection<DN00OrgUnitReferenceWithRole> _participatingOrgUnits;
	
////////// Payment
	/**
	 * Payment type (one off payment, direct debit, etc)
	 */
	@MarshallField(as="paymentType",
				   whenXml=@MarshallFieldAsXml(attr=true))
	@Getter @Setter protected PaymentType _paymentType;
	/**
	 * Payment subject
	 */
	@MarshallField(as="paymentSubjectByLanguage",escape=true)
	@Getter @Setter private LanguageTexts _paymentSubjectByLanguage;
	
    @SuppressWarnings("unchecked")    
    @Getter private final transient LanguageTextsWrapper<SELF_TYPE> _paymentSubject = LanguageTextsWrapper.at((SELF_TYPE)this)
																											.wrap(new HasLanguageTexts() {
																														@Override
																														public void set(final LanguageTexts value) {
																															_paymentSubjectByLanguage = value;
																														}
																														@Override
																														public LanguageTexts get() {
																															return _paymentSubjectByLanguage;
																														}
																												  });
/////////////////////////////////////////////////////////////////////////////////////////
//	CONSTRUCTORS
/////////////////////////////////////////////////////////////////////////////////////////	
	public DN00PaymentDataExchangedBase() {
		// default constructor
	}
	public DN00PaymentDataExchangedBase(final PaymentType paymentType) {
		_paymentType = paymentType;
	}
/////////////////////////////////////////////////////////////////////////////////////////
//	DISPLAY NAME
/////////////////////////////////////////////////////////////////////////////////////////
	@Override
	public LanguageTexts getDisplayNameByLanguage() {
		// return the FIRST available display name (if any)
		//		1st: the payment subject
		//		2st: the record description
		//  	3nd: the procedure name
		//  	4rd: the service name
		return _paymentSubjectByLanguage != null
					? _paymentSubjectByLanguage
					: _record != null 
							? _record.getDisplayNameByLanguage()
							: null;
	}
/////////////////////////////////////////////////////////////////////////////////////////
//	urls
/////////////////////////////////////////////////////////////////////////////////////////	
////////// Payment
	public SELF_TYPE withPaymentUrl(final Url url,final Language lang) {
		return this.withUrl(url,lang,"payment");
	}
	public Url getPaymentUrlIn(final Language lang) {
		return this.getUrl(lang,"payment");
	}
////////// Receipt
	public SELF_TYPE withReceiptUrl(final Url url,final Language lang) {
		return this.withUrl(url,lang,"payment-receipt");
	}
	public Url getReceiptUrlIn(final Language lang) {
		return this.getUrl(lang,"payment-receipt");
	}
}
