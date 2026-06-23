package dena.api.data.model.payments.oneoff.schemas;

import java.util.regex.Matcher;

import dena.api.data.model.payments.oneoff.DN00OneOffPaymentSchemaFormat;
import dena.api.data.model.payments.oneoff.schemas.DN00OneOffPaymentSchemaParts.DN00OneOffPaymentFamily;
import dena.api.data.model.payments.oneoff.schemas.DN00OneOffPaymentSchemaParts.DN00OneOffPaymentIssuerOrg;
import dena.api.data.model.payments.oneoff.schemas.DN00OneOffPaymentSchemaParts.DN00OneOffPaymentKey;
import dena.api.data.model.payments.oneoff.schemas.DN00OneOffPaymentSchemaParts.DN00OneOffPaymentReference;

public record DN00OneOffPaymentSchema524(DN00OneOffPaymentIssuerOrg emisora,
										 DN00OneOffPaymentFamily sufijo,
										 DN00OneOffPaymentReference referencia,
										 DN00OneOffPaymentKey identificador) 
   implements DN00IsOneOffPaymentSchema {
/////////////////////////////////////////////////////////////////////////////////////////
//	
/////////////////////////////////////////////////////////////////////////////////////////	
	@Override
	public String asString() {
		return String.join("",	// no delimiter
						   "90",
						   DN00OneOffPaymentSchemaFormat.F_524.getId(),
						   this.emisora.asString(),
						   this.sufijo.asString(),
						   this.referencia.asString(),
						   this.identificador.asString());
	}
/////////////////////////////////////////////////////////////////////////////////////////
//	PARSE
/////////////////////////////////////////////////////////////////////////////////////////	
	
	public DN00OneOffPaymentSchema524 parse(final String str) {
		Matcher m = DN00OneOffPaymentSchemaFormat.F_524.getPattern().matcher(str);
		if (!m.matches()) throw new IllegalArgumentException("String does not match the expected format for " + DN00OneOffPaymentSchemaFormat.F_524 + ": " + str);
		// TODO Implement parsing logic to extract the components from the string and create a DN00OneOffPaymentFormat501 instance
		throw new UnsupportedOperationException("Parsing logic is not implemented yet");
	}
	@Override
	public boolean isValid(final String str) {
		return DN00OneOffPaymentSchemaFormat.F_524.getPattern()
											.matcher(str)
											.matches();
	}
}
