package dena.api.data.model.payments.oneoff.schemas;

import java.time.LocalDate;
import java.util.regex.Matcher;

import dena.api.data.model.payments.oneoff.DN00OneOffPaymentSchemaFormat;
import dena.api.data.model.payments.oneoff.schemas.DN00OneOffPaymentSchemaParts.DN00OneOffPaymentAmount;
import dena.api.data.model.payments.oneoff.schemas.DN00OneOffPaymentSchemaParts.DN00OneOffPaymentFamily;
import dena.api.data.model.payments.oneoff.schemas.DN00OneOffPaymentSchemaParts.DN00OneOffPaymentIssuerOrg;
import dena.api.data.model.payments.oneoff.schemas.DN00OneOffPaymentSchemaParts.DN00OneOffPaymentKey;
import dena.api.data.model.payments.oneoff.schemas.DN00OneOffPaymentSchemaParts.DN00OneOffPaymentReceiverOrg;
import dena.api.data.model.payments.oneoff.schemas.DN00OneOffPaymentSchemaParts.DN00OneOffPaymentReference;
import r01f.util.types.datetime.DateTimeMarshaller;

public record DN00OneOffPaymentSchema529(DN00OneOffPaymentReceiverOrg entidadTesorera,
										 LocalDate fechaLimitePago,
										 DN00OneOffPaymentIssuerOrg emisora,
										 DN00OneOffPaymentFamily sufijo,
										 DN00OneOffPaymentReference referencia,
										 DN00OneOffPaymentKey identificador,
										 DN00OneOffPaymentAmount importe) 
   implements DN00IsOneOffPaymentSchema {
/////////////////////////////////////////////////////////////////////////////////////////
//	
/////////////////////////////////////////////////////////////////////////////////////////	
	@Override
	public String asString() {
		return String.join("",	// no delimiter
						   "90",
						   DN00OneOffPaymentSchemaFormat.F_529.getId(),
						   this.entidadTesorera.asString(),
						   DateTimeMarshaller.forMarshalling(this.fechaLimitePago)
						   					 .asStringUsingPattern("ddMMYYYY",null),
						   this.emisora.asString(),
						   this.sufijo.asString(),
						   this.referencia.asString(),
						   this.identificador.asString(),
						   this.importe.asStringLeftPaddedWithZeros(8));
	}
/////////////////////////////////////////////////////////////////////////////////////////
//	PARSE
/////////////////////////////////////////////////////////////////////////////////////////	
	
	public DN00OneOffPaymentSchema529 parse(final String str) {
		Matcher m = DN00OneOffPaymentSchemaFormat.F_529.getPattern().matcher(str);
		if (!m.matches()) throw new IllegalArgumentException("String does not match the expected format for " + DN00OneOffPaymentSchemaFormat.F_529 + ": " + str);
		// TODO Implement parsing logic to extract the components from the string and create a DN00OneOffPaymentFormat501 instance
		throw new UnsupportedOperationException("Parsing logic is not implemented yet");
	}
	@Override
	public boolean isValid(final String str) {
		return DN00OneOffPaymentSchemaFormat.F_529.getPattern()
											.matcher(str)
											.matches();
	}
}
