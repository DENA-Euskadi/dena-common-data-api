package dena.api.data.model.payments.oneoff;

import java.time.Instant;

import dena.api.data.model.DN00IsDENADataModelObject;
import dena.api.data.model.oids.DN00DataFinancialIDs.DN00PaymentProcessorID;
import dena.api.data.model.oids.DN00DataFinancialIDs.DN00PaymentTransactionID;
import dena.api.data.model.payments.DN00PaymentDevice;
import dena.api.data.model.payments.DN00PaymentMedium;
import dena.api.data.model.payments.DN00PaymentStateCode;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import r01f.locale.HasLanguageTexts;
import r01f.locale.LanguageTexts;
import r01f.locale.LanguageTextsWrapper;
import r01f.objectstreamer.annotations.MarshallField;
import r01f.objectstreamer.annotations.MarshallField.MarshallFieldAsXml;
import r01f.objectstreamer.annotations.MarshallIgnore;
import r01f.objectstreamer.annotations.MarshallType;

@MarshallType(as="oneOffPaymentData")
@Accessors(prefix="_")
public class DN00OneOffPaymentData 
  implements DN00IsDENADataModelObject {
	
	private static final long serialVersionUID = -1025130359043443297L;
	
	
/////////////////////////////////////////////////////////////////////////////////////////
//	FIELDS
/////////////////////////////////////////////////////////////////////////////////////////
////////// Status
	/**
	 * The status code (pending, completed, failed, cancelled)
	 */
	@MarshallField(as="forStatus",
				   whenXml=@MarshallFieldAsXml(attr=true))
	@Getter @Setter private DN00PaymentStateCode _code;
	/**
	 * When
	 */
	 @MarshallField(as="at",
				   whenXml=@MarshallFieldAsXml(attr=true))
	@Getter @Setter private Instant _at;
	 
////////// Medium & device
	/**
	 * The medium (card, transfer, bizum, cash, direct debit) used to pay the one-off payment
	 */
	@MarshallField(as="medium",
				   whenXml=@MarshallFieldAsXml(attr=true))
	@Getter @Setter private DN00PaymentMedium _medium;
	/**
	 * The device (web browser, mobile app, in person...) 
	 */
	@MarshallField(as="device",
				   whenXml=@MarshallFieldAsXml(attr=true))
	@Getter @Setter private DN00PaymentDevice _device;
	
////////// Transaction ID
	/**
	 * The payment processor entity (bank / stripe / paypal / etc) that has processed the payment
	 */
	@MarshallField(as="paymentProcessorId",
				   whenXml=@MarshallFieldAsXml(attr=true))
	@Getter @Setter private DN00PaymentProcessorID _paymentProcessorId; 
	/**
	 * The transaction ID at the financial entity 
	 */
	@MarshallField(as="paymentProcessorTransactionId",
				   whenXml=@MarshallFieldAsXml(attr=true))
	@Getter @Setter private DN00PaymentTransactionID _paymentProcessorTransactionId;
	
////////// Message (for error status)
	@MarshallField(as="messageByLang",escape=true)
	@Getter @Setter private LanguageTexts _messageByLang;
	
	@MarshallIgnore
	@Getter private final LanguageTextsWrapper<DN00OneOffPaymentData> _messageByLangWrapper = LanguageTextsWrapper.at(this)
																										    .wrap(new HasLanguageTexts() {
																														@Override
																														public LanguageTexts get() {
																															return _messageByLang;
																														}
																														@Override
																														public void set(final LanguageTexts langTexts) {
																															_messageByLang = langTexts;
																														}
																												  });
/////////////////////////////////////////////////////////////////////////////////////////
//	CONSTRUCTOR
/////////////////////////////////////////////////////////////////////////////////////////	
	public DN00OneOffPaymentData() {
		// default no-args constructor
	}
	public DN00OneOffPaymentData(final DN00PaymentStateCode code) {
		_code = code;
	}
	public static DN00OneOffPaymentData createCompletedSuccessfully() {
		return new DN00OneOffPaymentData(DN00PaymentStateCode.COMPLETED);
	}
	public static DN00OneOffPaymentData createPending() {
		return new DN00OneOffPaymentData(DN00PaymentStateCode.PENDING);
	}
	public static DN00OneOffPaymentData createRejectedByPaymentProcessor() {
		return new DN00OneOffPaymentData(DN00PaymentStateCode.REJECTED_BY_PAYMENT_PROCESSOR);
	}
	public static DN00OneOffPaymentData createCancelledByIssuer() {
		return new DN00OneOffPaymentData(DN00PaymentStateCode.CANCELLED_BY_ISSUER);
	}
	public static DN00OneOffPaymentData createWithErrorWhenProcessingPayment() {
		return new DN00OneOffPaymentData(DN00PaymentStateCode.ERROR_WHEN_PROCESSING_PAYMENT);
	}
/////////////////////////////////////////////////////////////////////////////////////////
//	FLUENT API
/////////////////////////////////////////////////////////////////////////////////////////	
	public DN00OneOffPaymentData withCode(final DN00PaymentStateCode code) {
		this.setCode(code);
		return this;
	}
	public DN00OneOffPaymentData withMedium(final DN00PaymentMedium medium) {
		this.setMedium(medium);
		return this;
	}
	public DN00OneOffPaymentData withDevice(final DN00PaymentDevice device) {
		this.setDevice(device);
		return this;
	}
	public DN00OneOffPaymentData withPaymentProcessorId(final DN00PaymentProcessorID paymentProcessorId) {
		this.setPaymentProcessorId(paymentProcessorId);
		return this;
	}
	public DN00OneOffPaymentData withPaymentProcessorTransactionId(final DN00PaymentTransactionID paymentProcessorTransactionId) {
		this.setPaymentProcessorTransactionId(paymentProcessorTransactionId);
		return this;
	}
	public DN00OneOffPaymentData withMessageByLang(final LanguageTexts messageByLang) {
		this.setMessageByLang(messageByLang);
		return this;
	}
}
