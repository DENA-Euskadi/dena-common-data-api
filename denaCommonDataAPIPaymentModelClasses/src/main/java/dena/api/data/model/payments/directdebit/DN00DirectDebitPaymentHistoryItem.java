package dena.api.data.model.payments.directdebit;

import java.time.LocalDate;

import r01f.objectstreamer.annotations.MarshallField;
import r01f.objectstreamer.annotations.MarshallField.MarshallFieldAsXml;
import r01f.objectstreamer.annotations.MarshallType;

@MarshallType(as="directDebitPaymentHistoryItem")
public record DN00DirectDebitPaymentHistoryItem(// the charge date
												@MarshallField(as="at",
															   whenXml=@MarshallFieldAsXml(attr=true))
												LocalDate at,
												// the amount
												@MarshallField(as="amountInEuro",
															   whenXml=@MarshallFieldAsXml(attr=true))
												double amountInEuro) {

}
