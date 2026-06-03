package dena.api.data.model.payments;

import r01f.enums.EnumExtended;

public enum DN00PaymentDevice 
 implements EnumExtended<DN00PaymentDevice> {
	WEB_BROWSER,		
	MOBILE_APP,	
	IN_PERSON_FINANCIAL_ENTITY,
	IN_PERSON_OTHER,	
	ATM;
}
