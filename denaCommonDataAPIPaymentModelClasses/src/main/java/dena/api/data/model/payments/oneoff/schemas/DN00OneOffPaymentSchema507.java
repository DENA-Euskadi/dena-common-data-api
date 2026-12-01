package dena.api.data.model.payments.oneoff.schemas;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.regex.Matcher;

import dena.api.data.model.oids.DN00DataFinancialIDs.DN00PaymentID;
import dena.api.data.model.payments.oneoff.DN00OneOffPaymentSchemaFormat;
import dena.api.data.model.payments.oneoff.schemas.DN00OneOffPaymentSchemaParts.DN00OneOffPaymentAmount;
import dena.api.data.model.payments.oneoff.schemas.DN00OneOffPaymentSchemaParts.DN00OneOffPaymentFamily;
import dena.api.data.model.payments.oneoff.schemas.DN00OneOffPaymentSchemaParts.DN00OneOffPaymentIssuerOrg;
import dena.api.data.model.payments.oneoff.schemas.DN00OneOffPaymentSchemaParts.DN00OneOffPaymentKey;
import dena.api.data.model.payments.oneoff.schemas.DN00OneOffPaymentSchemaParts.DN00OneOffPaymentReference;
import r01f.objectstreamer.annotations.MarshallType;

@MarshallType(as="schema", typeId = "schema507")
public record DN00OneOffPaymentSchema507(   DN00OneOffPaymentIssuerOrg  issuer,
										    DN00OneOffPaymentFamily     suffix,
										    DN00OneOffPaymentReference  reference,
										    DN00OneOffPaymentKey        identification,
										    DN00OneOffPaymentAmount     amount) 
   implements DN00IsOneOffPaymentSchema {
	
	private static final DateTimeFormatter FECHA_LIMITE_FORMAT = DateTimeFormatter.ofPattern("ddMMuu")
																				  .withResolverStyle(ResolverStyle.STRICT);
	
/////////////////////////////////////////////////////////////////////////////////////////
//	
/////////////////////////////////////////////////////////////////////////////////////////	
	@Override
	public String asString() {
		return String.join("",	// no delimiter
						   "90",
						   DN00OneOffPaymentSchemaFormat.F_507.getId(),
						   this.issuer.asString(),
						   this.suffix.asString(),
						   this.reference.asString(),
						   this.identification.asString(),
						   this.amount.asStringLeftPaddedWithZeros(10),
						   "0"); //Parity Digit
	}
/////////////////////////////////////////////////////////////////////////////////////////
//	PARSE
/////////////////////////////////////////////////////////////////////////////////////////
	public static DN00OneOffPaymentSchema507 parse(final DN00PaymentID id) {
		return parse(id.asString());
	}
	public static DN00OneOffPaymentSchema507 parse(final String str) {
		Matcher matcher = DN00OneOffPaymentSchemaFormat.F_507.getPattern().matcher(str);
		if (!matcher.matches()) throw new IllegalArgumentException("String does not match the expected format for " + DN00OneOffPaymentSchemaFormat.F_507 + ": " + str);
		return new DN00OneOffPaymentSchema507(   DN00OneOffPaymentIssuerOrg.from(matcher.group(1)),
									             DN00OneOffPaymentFamily.from(matcher.group(2)),                 
									             DN00OneOffPaymentReference.from(matcher.group(3)),                 
									             DN00OneOffPaymentKey.from(matcher.group(4)),
									             DN00OneOffPaymentAmount.from(matcher.group(5)) 
	        );
	}
/////////////////////////////////////////////////////////////////////////////////////////
// IS VALID
/////////////////////////////////////////////////////////////////////////////////////////
	@Override
	public boolean isValid(final String str) {
		return DN00OneOffPaymentSchemaFormat.F_507.getPattern()
											.matcher(str)
											.matches();
	}
	
/////////////////////////////////////////////////////////////////////////////////////////
// SUPPORT METHODS
/////////////////////////////////////////////////////////////////////////////////////////
	public LocalDate getDueDate() {
		// En formato 507, solo se interpreta como fecha cuando el sufijo es >= 500
		if (!this.suffix.asString().matches("\\d{3}") || Integer.parseInt(this.suffix.asString()) < 500) {
			return null;
		}
		// La identificación debe ser DDMMAA
		if (!this.identification.asString().matches("\\d{6}")) {
			return null;
		}
		try {
			return LocalDate.parse(this.identification.asString(), FECHA_LIMITE_FORMAT);
		} catch (DateTimeParseException e) {
			return null;
		}
	}
	
}
