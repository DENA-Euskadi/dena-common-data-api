package dena.api.data.model.payments;

import r01f.enums.EnumExtended;

public enum DN00PaymentMedium 
 implements EnumExtended<DN00PaymentMedium> {
	PAYMENT_CARD,		// tarjeta de crédito/débito
	ACCOUNT_TRANSFER,	// transferencia bancaria
	BIZUM,				// bizum
	CASH,				// metalico
	DIRECT_DEBIT;		// domiciliación bancaria
}
