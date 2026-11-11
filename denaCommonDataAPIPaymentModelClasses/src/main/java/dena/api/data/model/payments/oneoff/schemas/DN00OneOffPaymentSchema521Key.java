package dena.api.data.model.payments.oneoff.schemas;

import java.time.LocalDate;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import dena.api.data.model.payments.oneoff.DN00OneOffPaymentSchemaFormat;
import dena.api.data.model.payments.oneoff.schemas.DN00OneOffPaymentSchemaParts.DN00OneOffPaymentKey;
import dena.api.data.model.payments.oneoff.schemas.DN00OneOffPaymentSchemaParts.DN00OneOffPaymentSubject;
import lombok.extern.slf4j.Slf4j;
import r01f.types.CanBeRepresentedAsString;
import r01f.types.datetime.DayOfYear;
import r01f.types.datetime.Year;

@Slf4j
public record DN00OneOffPaymentSchema521Key(DN00OneOffPaymentSubject tax,
	    									Year                     accrualPeriod,
	    									LocalDate                julianDueDate
	) implements CanBeRepresentedAsString {
	
	  private static final Pattern KEY_PATTERN = Pattern.compile("(\\d{1})(\\d{3})(\\d{2})(\\d{1})(\\d{3})");
    /////////////////////////////////////////////////////////////////////////////////////////
    // ALTERNATIVE CONSTRUCTOR
    /////////////////////////////////////////////////////////////////////////////////////////	    // Altenative constructor
		public DN00OneOffPaymentSchema521Key( DN00OneOffPaymentSubject tax,
										      Year                     accrualPeriod,   // Ej: 26 // accrualYear (ejercicio de devengo)
										      Year                     dueDateYear,    //        Ej: 6 (Año de la fecha límite)
										      DayOfYear                julianDueDateDay  // Ej: Objeto con el día juliano 201
	    ) {	        
			this( tax,
				 accrualPeriod, 
			     DayOfYear.toLocalDate(julianDueDateDay,accrualPeriod,dueDateYear));
	    }
	   /////////////////////////////////////////////////////////////////////////////////////////
	   // 
	   /////////////////////////////////////////////////////////////////////////////////////////
	    public static  DN00OneOffPaymentSchema521Key from(final String keyAsString) {
	    	Matcher matcher = KEY_PATTERN.matcher(keyAsString.toString());			
			if (!matcher.matches()) {
				throw new IllegalArgumentException("String FOR IDENTIFIER  does not match the expected format for " + DN00OneOffPaymentSchemaFormat.F_521 + ": " + keyAsString);
			}
			String discriminantePeriodo = matcher.group(1);
			if (discriminantePeriodo.equalsIgnoreCase("1")) {
				log.warn("\"String FOR IDENTIFIER  does not match the expected 1 , could be a non standard format");
			}
			return new DN00OneOffPaymentSchema521Key(	DN00OneOffPaymentSubject.from(matcher.group(2)),
					                                    Year.from(matcher.group(3)),
					                                    Year.from(matcher.group(4)), 
					                                    DayOfYear.from(matcher.group(5))
			);
	    }
	    
	    public DN00OneOffPaymentKey asPaymentKey() {
	    	return DN00OneOffPaymentKey.from(this.asString());
	    }
	    
	    @Override
	    public String asString() {
	        return String.join("", //
	                           "1",
	                           this.tax.asString(),
	                           this.accrualPeriod.asStringInCentury(), // Últimos 2 dígitos (ej: "26")
	                           Year.of(this.julianDueDate.getYear()).asStringInDecade(), // Último dígito (ej: "6")
	                           DayOfYear.of(this.julianDueDate).asStringLeftPaddedWithZero() // 3 dígitos (ej: "201")
	        );
	    }	   
	    
	}