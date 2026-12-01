package dena.api.data.model.payments.oneoff.schemas;

import java.time.DateTimeException;
import java.time.LocalDate;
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


public record DN00OneOffPaymentSchema522(DN00OneOffPaymentGeoAdministrativeUnits     issuer,
										 DN00OneOffPaymentReferenceWithControlDigits reference,
										 DN00OneOffPaymentSchema522KeyWhenOnTime     identificationWithoutSurcharge,
										 DN00OneOffPaymentAmount                     amountWithoutSurcharge,
										 DN00OneOffPaymentSchema522KeyWhenSurcharged identificationWithSurcharge,
										 DN00OneOffPaymentAmount                     amountWithSurcharge) 
   implements DN00IsOneOffPaymentSchema {
/////////////////////////////////////////////////////////////////////////////////////////
//	ALTERNATIVE CONSTRUCTORS
/////////////////////////////////////////////////////////////////////////////////////////	
	public DN00OneOffPaymentSchema522 ( DN00OneOffPaymentIssuerOrg  issuer,
									    DN00OneOffPaymentReference  reference,
									    DN00OneOffPaymentKey        identificationWithoutSurcharge,
									    DN00OneOffPaymentAmount     amountWithoutSurcharge,
									    DN00OneOffPaymentKey        identificationWithSurcharge,
									    DN00OneOffPaymentAmount     amountWithSurcharge
									    
										) {
		
		this (DN00OneOffPaymentGeoAdministrativeUnits.from(issuer), 
		     DN00OneOffPaymentReferenceWithControlDigits.from(reference,
		                                                      4),//number of digits of control
		     DN00OneOffPaymentSchema522KeyWhenOnTime.from(identificationWithoutSurcharge.asString()),
		     amountWithoutSurcharge,
		     DN00OneOffPaymentSchema522KeyWhenSurcharged.from(identificationWithSurcharge.asString()),
		     amountWithSurcharge
			);		
		
			
  }
/////////////////////////////////////////////////////////////////////////////////////////
//	
/////////////////////////////////////////////////////////////////////////////////////////	
	@Override
	public String asString() {
		return String.join("",	// no delimiter
						   "90",
						   DN00OneOffPaymentSchemaFormat.F_522.getId(),
						   this.issuer.asString(),
						   this.reference.asString(),
						   this.identificationWithoutSurcharge.asString(),
						   this.amountWithoutSurcharge.asStringLeftPaddedWithZeros(8),
						   this.identificationWithSurcharge.asString(),
						   this.amountWithSurcharge.asStringLeftPaddedWithZeros(8));
	}
/////////////////////////////////////////////////////////////////////////////////////////
//	PARSE
/////////////////////////////////////////////////////////////////////////////////////////
	public static DN00OneOffPaymentSchema522 parse(final DN00PaymentID id) {
		return parse(id.asString());
	}
	public static DN00OneOffPaymentSchema522 parse(final String str) {		
		Matcher matcher = DN00OneOffPaymentSchemaFormat.F_522.getPattern().matcher(str);
		if (!matcher.matches()) throw new IllegalArgumentException("String does not match the expected format for " + DN00OneOffPaymentSchemaFormat.F_522 + ": " + str);
		
		// [The issuer]
		DN00OneOffPaymentGeoAdministrativeUnits emisora = new DN00OneOffPaymentGeoAdministrativeUnits ( DN00OneOffPaymentGeoAdministrativeUnitLevel2ID.from(matcher.group(1)),
										                                                                DN00OneOffPaymentGeoAdministrativeUnitLevel3ID.from(matcher.group(2)),
										                                                                DN00OneOffPaymentControlDigits.from(matcher.group(3))										                                                                
																									);
		// [The refererene]
	     DN00OneOffPaymentReferenceWithControlDigits referencia = 
	    		 new DN00OneOffPaymentReferenceWithControlDigits(DN00OneOffPaymentKey.from(matcher.group(4)),
                                                                  DN00OneOffPaymentControlDigits.from(matcher.group(5)
                                                                                                            +
                                                                                                      matcher.group(6)
                                                                                                           )
                                                                );
		 
		 System.out.println( " referencia = " + referencia);
		 
	     DN00OneOffPaymentSchema522KeyWhenOnTime  identificadorSINRecargo =  new  DN00OneOffPaymentSchema522KeyWhenOnTime(DN00OneOffPaymentSubject.from(matcher.group(7)),
																					                                      Year.from(matcher.group(8)), //decade, fe.26
																					                                      Year.from(matcher.group(9)),  //last  year
																					                                      DayOfYear.fromString(matcher.group(10)));
		 System.out.println( " identificadorSINRecargo = " + identificadorSINRecargo.toString());
		 
		 DN00OneOffPaymentAmount importeSINRecargo =    DN00OneOffPaymentAmount.from(matcher.group(11));		 
		 System.out.println( " importeSINRecargo = " + importeSINRecargo);
		 
		 
		 System.out.println( " matcher.group(12) = " + matcher.group(12));
		 System.out.println( " matcher.group(13) = " + matcher.group(13));
			
		 
		 
		 DN00OneOffPaymentSchema522KeyWhenSurcharged  identificadorConRecargo =  new  DN00OneOffPaymentSchema522KeyWhenSurcharged(identificadorSINRecargo.accrualPeriod(),
																												                  Year.from(matcher.group(12)),  //last  year
																												                  DayOfYear.fromString(matcher.group(13)));
		 DN00OneOffPaymentAmount importeConRecargo =    DN00OneOffPaymentAmount.from(matcher.group(14));
		 
		
	
		 return new DN00OneOffPaymentSchema522(emisora,
				                              referencia,
				                              identificadorSINRecargo, importeSINRecargo, 
				                              identificadorConRecargo, importeConRecargo);
	}
	
	
	@Override
	public boolean isValid(final String str) {
		return DN00OneOffPaymentSchemaFormat.F_522.getPattern()
											.matcher(str)
											.matches();
	}
/////////////////////////////////////////////////////////////////////////////////////////
//SUPPORT METHODS
/////////////////////////////////////////////////////////////////////////////////////////
	public LocalDate getDueDate() {
		try {
			// Formato:
			// DTTTEE A JJJ
			// 1039122065
			//       ^ ^^^
			//       | |
			//       | +--- día juliano
			//       +----- último dígito del año límite
			int ejercicio = Integer.parseInt(this.identificationWithoutSurcharge.asString().substring(4, 6));
			int ultimoDigitoAnio = Character.digit(this.identificationWithoutSurcharge.asString().charAt(6), 10);
			int diaJuliano = Integer.parseInt(this.identificationWithoutSurcharge.asString().substring(7, 10));
			
			// Reconstruimos el año del ejercicio.
			// Ejemplo: 12 -> 2012
			int anioEjercicio = 2000 + ejercicio;
			
			// La fecha límite puede estar en otra década respecto al ejercicio.
			int decada = (anioEjercicio / 10) * 10;
			int anioLimite = decada + ultimoDigitoAnio;
			
			// Si queda antes del ejercicio, corresponde a la década siguiente.
			if (anioLimite < anioEjercicio) {
				anioLimite += 10;
			}
			
			return LocalDate.ofYearDay(anioLimite, diaJuliano);
		} catch (NumberFormatException | DateTimeException e) {
			return null;
		}
	}
	public LocalDate getSurchargeDueDate() {
		try {
			int ejercicio = Integer.parseInt(this.identificationWithoutSurcharge.asString().substring(4, 6));
			int ultimoDigitoAnio = Character.digit(this.identificationWithSurcharge.asString().charAt(6), 10);
			int diaJuliano = Integer.parseInt(this.identificationWithSurcharge.asString().substring(7, 10));
			
			// Reconstruimos el año del ejercicio.
			// Ejemplo: 12 -> 2012
			int anioEjercicio = 2000 + ejercicio;
			
			// La fecha límite puede estar en otra década respecto al ejercicio.
			int decada = (anioEjercicio / 10) * 10;
			int anioLimite = decada + ultimoDigitoAnio;
			
			// Si queda antes del ejercicio, corresponde a la década siguiente.
			if (anioLimite < anioEjercicio) {
				anioLimite += 10;
			}
			
			return LocalDate.ofYearDay(anioLimite, diaJuliano);
		} catch (NumberFormatException | DateTimeException e) {
			return null;
		}
	}
}
