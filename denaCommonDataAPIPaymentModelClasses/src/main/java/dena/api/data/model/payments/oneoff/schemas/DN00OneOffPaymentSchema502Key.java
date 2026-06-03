package dena.api.data.model.payments.oneoff.schemas;

import dena.api.data.model.payments.oneoff.schemas.DN00OneOffPaymentSchemaParts.DN00OneOffPaymentBundle;
import dena.api.data.model.payments.oneoff.schemas.DN00OneOffPaymentSchemaParts.DN00OneOffPaymentSubject;
import r01f.types.CanBeRepresentedAsString;
import r01f.types.datetime.Year;

public record DN00OneOffPaymentSchema502Key(DN00OneOffPaymentSubject tributo,
										    Year ejercicio,
										    DN00OneOffPaymentBundle bundle) 
   implements CanBeRepresentedAsString {
/////////////////////////////////////////////////////////////////////////////////////////
//	
/////////////////////////////////////////////////////////////////////////////////////////	
	@Override
	public String asString() {
		return String.join("",	// no separator, just concatenation
						   this.tributo.asString(),
						   this.ejercicio.asStringInCentury(),	// last TWO digits of the year
						   this.bundle.asString());
	}
}
