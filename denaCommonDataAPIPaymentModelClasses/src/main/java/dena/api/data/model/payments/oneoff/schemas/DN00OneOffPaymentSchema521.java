package dena.api.data.model.payments.oneoff.schemas;

import java.util.regex.Matcher;

import dena.api.data.model.oids.DN00DataFinancialIDs.DN00PaymentID;
import dena.api.data.model.payments.oneoff.DN00OneOffPaymentSchemaFormat;
import dena.api.data.model.payments.oneoff.schemas.DN00OneOffPaymentSchemaParts.DN00OneOffPaymentAmount;
import dena.api.data.model.payments.oneoff.schemas.DN00OneOffPaymentSchemaParts.DN00OneOffPaymentControlDigits;
import dena.api.data.model.payments.oneoff.schemas.DN00OneOffPaymentSchemaParts.DN00OneOffPaymentGeoAdministrativeUnitLevel2ID;
import dena.api.data.model.payments.oneoff.schemas.DN00OneOffPaymentSchemaParts.DN00OneOffPaymentGeoAdministrativeUnitLevel3ID;
import dena.api.data.model.payments.oneoff.schemas.DN00OneOffPaymentSchemaParts.DN00OneOffPaymentGeoAdministrativeUnits;
import dena.api.data.model.payments.oneoff.schemas.DN00OneOffPaymentSchemaParts.DN00OneOffPaymentIssuerOrg;
import dena.api.data.model.payments.oneoff.schemas.DN00OneOffPaymentSchemaParts.DN00OneOffPaymentKey;
import dena.api.data.model.payments.oneoff.schemas.DN00OneOffPaymentSchemaParts.DN00OneOffPaymentReference;
import dena.api.data.model.payments.oneoff.schemas.DN00OneOffPaymentSchemaParts.DN00OneOffPaymentReferenceWithControlDigits;
import dena.api.data.model.payments.oneoff.schemas.DN00OneOffPaymentSchemaParts.DN00OneOffPaymentSubject;
import r01f.types.datetime.DayOfYear;
import r01f.types.datetime.Year;

public record DN00OneOffPaymentSchema521(DN00OneOffPaymentGeoAdministrativeUnits     emisora,
										 DN00OneOffPaymentReferenceWithControlDigits referencia,
										 DN00OneOffPaymentSchema521Key               identificacion,
										 DN00OneOffPaymentAmount importe) 
   implements DN00IsOneOffPaymentSchema{
/////////////////////////////////////////////////////////////////////////////////////////
// ALTERNATIVE CONSTRUCTORS
/////////////////////////////////////////////////////////////////////////////////////////
	public DN00OneOffPaymentSchema521 ( DN00OneOffPaymentIssuerOrg  emisora,	
			                            DN00OneOffPaymentReference  referencia,
									    DN00OneOffPaymentKey        identificacion,
									    DN00OneOffPaymentAmount     importe) {
	
		this (DN00OneOffPaymentGeoAdministrativeUnits.from(emisora), 
			  DN00OneOffPaymentReferenceWithControlDigits.from(referencia,
					                                           2),//number of digits of control
			  DN00OneOffPaymentSchema521Key.from(identificacion.asString()),				
			  importe);		
	}	
		
/////////////////////////////////////////////////////////////////////////////////////////
//	
/////////////////////////////////////////////////////////////////////////////////////////	
	@Override
	public String asString() {
		return String.join("",	// no delimiter
						   "90",
						   DN00OneOffPaymentSchemaFormat.F_521.getId(),
						   this.emisora.asString(),
						   this.referencia.asString(),
						   this.identificacion.asString(),
						   this.importe.asStringLeftPaddedWithZeros(8),
				           "0"); //Parity Digit);
	}
/////////////////////////////////////////////////////////////////////////////////////////
//	PARSE
/////////////////////////////////////////////////////////////////////////////////////////
	public static DN00OneOffPaymentSchema521 parse(final DN00PaymentID id) {
		return parse(id.asString());
	}
	public static DN00OneOffPaymentSchema521 parse(final String str) {		
		Matcher matcher = DN00OneOffPaymentSchemaFormat.F_521.getPattern().matcher(str);
		if (!matcher.matches()) throw new IllegalArgumentException("String does not match the expected format for " + DN00OneOffPaymentSchemaFormat.F_521 + ": " + str);
	
		return new DN00OneOffPaymentSchema521(   new DN00OneOffPaymentGeoAdministrativeUnits ( DN00OneOffPaymentGeoAdministrativeUnitLevel2ID.from(matcher.group(1)),
				                                                                               DN00OneOffPaymentGeoAdministrativeUnitLevel3ID.from(matcher.group(2)),
				                                                                               DN00OneOffPaymentControlDigits.from(matcher.group(3))
				                                                                              ),				
				                                 new DN00OneOffPaymentReferenceWithControlDigits(DN00OneOffPaymentKey.from(matcher.group(4)),
                                                                                                 DN00OneOffPaymentControlDigits.from(matcher.group(5))
                                                                                                 ), 				
				                                 new  DN00OneOffPaymentSchema521Key(DN00OneOffPaymentSubject.from(matcher.group(6)),
							                     		                            Year.from(matcher.group(7)), //decade, fe.26
							                     		                            Year.from(matcher.group(8)),  //last  year
							                     		                            DayOfYear.fromString(matcher.group(9))
                     		                                                         ),
				                                 DN00OneOffPaymentAmount.from(matcher.group(10))); 
	}
	
	@Override
	public boolean isValid(final String str) {
		return DN00OneOffPaymentSchemaFormat.F_521.getPattern()
											.matcher(str)
											.matches();
	}
}
