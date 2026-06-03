package dena.api.data.model.payments.oneoff.schemas;

import java.util.regex.Matcher;

import dena.api.data.model.payments.oneoff.DN00OneOffPaymentSchemaFormat;
import dena.api.data.model.payments.oneoff.schemas.DN00OneOffPaymentSchemaParts.DN00OneOffPaymentAmount;
import dena.api.data.model.payments.oneoff.schemas.DN00OneOffPaymentSchemaParts.DN00OneOffPaymentControlDigits;

public record DN00OneOffPaymentSchema501(DN00OneOffPaymentSchema501Key claveCobro,
										 DN00OneOffPaymentAmount importe,
										 DN00OneOffPaymentControlDigits referencia) 
   implements DN00IsOneOffPaymentSchema {
/////////////////////////////////////////////////////////////////////////////////////////
//	
/////////////////////////////////////////////////////////////////////////////////////////	
	@Override
	public String asString() {
		return String.join("",	// no delimiter
						   "90",
						   DN00OneOffPaymentSchemaFormat.F_501.getId(),
						   this.claveCobro.asString(),
						   this.importe.asStringLeftPaddedWithZeros(9),
						   this.referencia.asString());
	}
/////////////////////////////////////////////////////////////////////////////////////////
//	PARSE
/////////////////////////////////////////////////////////////////////////////////////////	
	
	public DN00OneOffPaymentSchema501 parse(final String str) {
		Matcher m = DN00OneOffPaymentSchemaFormat.F_501.getPattern().matcher(str);
		if (!m.matches()) throw new IllegalArgumentException("String does not match the expected format for " + DN00OneOffPaymentSchemaFormat.F_501 + ": " + str);
		// TODO Implement parsing logic to extract the components from the string and create a DN00OneOffPaymentFormat501 instance
		throw new UnsupportedOperationException("Parsing logic is not implemented yet");
	}
	@Override
	public boolean isValid(final String str) {
		return DN00OneOffPaymentSchemaFormat.F_501.getPattern()
											.matcher(str)
											.matches();
	}
}
