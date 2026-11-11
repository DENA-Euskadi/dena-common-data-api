package dena.api.data.model.payments.oneoff.schemas;

import java.time.LocalDate;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import dena.api.data.model.payments.oneoff.DN00OneOffPaymentSchemaFormat;
import lombok.extern.slf4j.Slf4j;
import r01f.types.CanBeRepresentedAsString;
import r01f.types.datetime.DayOfYear;
import r01f.types.datetime.Year;

@Slf4j
public record DN00OneOffPaymentSchema522KeyWhenSurcharged(LocalDate julianDueDateWithSurcharge) 
	implements CanBeRepresentedAsString {
/////////////////////////////////////////////////////////////////////////////////////////
	private static final Pattern KEY_PATTERN = Pattern.compile("(\\d{1})(\\d{3})(\\d{2})(\\d{1})(\\d{3})");
	
/////////////////////////////////////////////////////////////////////////////////////////	

	
	public DN00OneOffPaymentSchema522KeyWhenSurcharged(   Year accrualPeriod,       // Ej: 26 // ejercicio devengo
										                  Year dueDateYear, //      Ej: 6 (Año de la fecha límite)
										                  DayOfYear julianDueDateDay    // Ej: Objeto con el día juliano 201
   ) {	        
		this( 
		      DayOfYear.toLocalDate(julianDueDateDay,accrualPeriod,dueDateYear));
	}
	
	
	public static  DN00OneOffPaymentSchema522KeyWhenSurcharged from(final String keyAsString) {
    	Matcher matcher = KEY_PATTERN.matcher(keyAsString.toString());			
		if (!matcher.matches()) {
			throw new IllegalArgumentException("String FOR IDENTIFIER  does not match the expected format for " + DN00OneOffPaymentSchemaFormat.F_521 + ": " + keyAsString);
		}
		String discriminantePeriodo = matcher.group(1);
		if (discriminantePeriodo.equalsIgnoreCase("9")) {
			log.warn("\"String FOR IDENTIFIER  does not match the expected 9 , could be a non standard format");
		}
		return new DN00OneOffPaymentSchema522KeyWhenSurcharged(Year.from(matcher.group(3)),
				                                    		   Year.from(matcher.group(4)), 
				                                    		   DayOfYear.from(matcher.group(5))
		);
 }	 
	 	   
	
	
	@Override
	public String asString() {
		return String.join("",	// no separator, just concatenation
						   Year.of(this.julianDueDateWithSurcharge.getYear()).asStringInDecade(),	// only the last digit of the year
						   DayOfYear.of(this.julianDueDateWithSurcharge).asStringLeftPaddedWithZero());	// day of year with 3 digits
	}
}
