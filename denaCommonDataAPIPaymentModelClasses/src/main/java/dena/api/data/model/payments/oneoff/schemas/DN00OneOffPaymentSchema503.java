package dena.api.data.model.payments.oneoff.schemas;

import java.util.regex.Matcher;

import dena.api.data.model.payments.oneoff.DN00OneOffPaymentSchemaFormat;
import dena.api.data.model.payments.oneoff.schemas.DN00OneOffPaymentSchemaParts.DN00OneOffPaymentAmount;
import dena.api.data.model.payments.oneoff.schemas.DN00OneOffPaymentSchemaParts.DN00OneOffPaymentGeoAdministrativeUnits;
import dena.api.data.model.payments.oneoff.schemas.DN00OneOffPaymentSchemaParts.DN00OneOffPaymentReferenceWithControlDigits;

public record DN00OneOffPaymentSchema503(DN00OneOffPaymentGeoAdministrativeUnits emisora,
										 DN00OneOffPaymentReferenceWithControlDigits referencia,
										 DN00OneOffPaymentSchema502Key identificacion,
										 DN00OneOffPaymentAmount importe) 
   implements DN00IsOneOffPaymentSchema {
/////////////////////////////////////////////////////////////////////////////////////////
//	CAN BE REPRESENTED AS STRING
/////////////////////////////////////////////////////////////////////////////////////////	
	@Override
	public String asString() {
		return String.join("",	// no separator, just concatenation
						   "90",
						   DN00OneOffPaymentSchemaFormat.F_503.getId(),
						   this.emisora.asString(),this.referencia.asString(),this.identificacion.asString(),
						   this.importe.asStringLeftPaddedWithZeros(9));
	}
/////////////////////////////////////////////////////////////////////////////////////////
//	PARSE
/////////////////////////////////////////////////////////////////////////////////////////	
	
	public DN00OneOffPaymentSchema503 parse(final String str) {
		Matcher m = DN00OneOffPaymentSchemaFormat.F_503.getPattern().matcher(str);
		if (!m.matches()) throw new IllegalArgumentException("String does not match the expected format for " + DN00OneOffPaymentSchemaFormat.F_503 + ": " + str);
		// TODO Implement parsing logic to extract the components from the string and create a DN00OneOffPaymentFormat501 instance
		throw new UnsupportedOperationException("Parsing logic is not implemented yet");
	}
	@Override
	public boolean isValid(final String str) {
		return DN00OneOffPaymentSchemaFormat.F_503.getPattern()
											.matcher(str)
											.matches();
	}	
}
