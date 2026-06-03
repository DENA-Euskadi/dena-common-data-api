package dena.api.data.model.payments.oneoff.schemas;

import java.time.LocalDate;
import java.util.regex.Matcher;

import dena.api.data.model.payments.oneoff.DN00OneOffPaymentSchemaFormat;
import dena.api.data.model.payments.oneoff.schemas.DN00OneOffPaymentSchemaParts.DN00OneOffPaymentAmount;
import dena.api.data.model.payments.oneoff.schemas.DN00OneOffPaymentSchemaParts.DN00OneOffPaymentGeoAdministrativeUnits;
import dena.api.data.model.payments.oneoff.schemas.DN00OneOffPaymentSchemaParts.DN00OneOffPaymentReceiverOrg;
import dena.api.data.model.payments.oneoff.schemas.DN00OneOffPaymentSchemaParts.DN00OneOffPaymentReferenceWithControlDigits;
import r01f.util.types.datetime.DateTimeMarshaller;

public record DN00OneOffPaymentSchema508(DN00OneOffPaymentReceiverOrg entidadTesorera,
										 LocalDate fechaLimitePago,
										 DN00OneOffPaymentGeoAdministrativeUnits emisora,
										 DN00OneOffPaymentReferenceWithControlDigits referencia,
										 DN00OneOffPaymentSchema508Key identificacion,
										 DN00OneOffPaymentAmount importe) 
   implements DN00IsOneOffPaymentSchema {
/////////////////////////////////////////////////////////////////////////////////////////
//	CAN BE REPRESENTED AS STRING
/////////////////////////////////////////////////////////////////////////////////////////	
	@Override
	public String asString() {
		return String.join("",	// no separator, just concatenation
						   "90",
						   DN00OneOffPaymentSchemaFormat.F_508.getId(),
						   this.entidadTesorera.asString(),
						   DateTimeMarshaller.forMarshalling(this.fechaLimitePago)
						   					 .asStringUsingPattern("ddMMYYYY",null),
						   this.emisora.asString(),
						   this.referencia.asString(),
						   this.identificacion.asString(),
						   this.importe.asStringLeftPaddedWithZeros(8));
	}
/////////////////////////////////////////////////////////////////////////////////////////
//	PARSE
/////////////////////////////////////////////////////////////////////////////////////////	
	
	public DN00OneOffPaymentSchema508 parse(final String str) {
		Matcher m = DN00OneOffPaymentSchemaFormat.F_508.getPattern().matcher(str);
		if (!m.matches()) throw new IllegalArgumentException("String does not match the expected format for " + DN00OneOffPaymentSchemaFormat.F_508 + ": " + str);
		// TODO Implement parsing logic to extract the components from the string and create a DN00OneOffPaymentFormat501 instance
		throw new UnsupportedOperationException("Parsing logic is not implemented yet");
	}
	@Override
	public boolean isValid(final String str) {
		return DN00OneOffPaymentSchemaFormat.F_508.getPattern()
											.matcher(str)
											.matches();
	}
}
