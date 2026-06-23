package dena.api.data.model.oids;

import java.util.Collection;
import java.util.EnumSet;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import dena.api.data.model.oids.DN00DataCommonDataIDs.DN00IsDENADataExchangedObjectID;
import dena.api.data.model.oids.DN00DataCommonDataIDs.DN00IsDENADataObjectID;
import dena.api.data.model.oids.DN00DataFinancialOIDs.DN00PaymentOID;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.experimental.Accessors;
import r01f.annotations.Immutable;
import r01f.crypto.MOD10;
import r01f.crypto.MOD97;
import r01f.locale.Country;
import r01f.objectstreamer.annotations.MarshallField;
import r01f.objectstreamer.annotations.MarshallField.MarshallFieldAsXml;
import r01f.objectstreamer.annotations.MarshallType;
import r01f.util.types.Numbers;
import r01f.util.types.Strings;

@NoArgsConstructor(access=AccessLevel.PRIVATE)
public abstract class DN00DataFinancialIDs {
/////////////////////////////////////////////////////////////////////////////////////////
//	BASE INTERFACES
/////////////////////////////////////////////////////////////////////////////////////////
	public interface DN00IsFinancialObjectID
		     extends DN00IsDENADataObjectID {
		// just extend
	}
/////////////////////////////////////////////////////////////////////////////////////////
//	PAYMENT
/////////////////////////////////////////////////////////////////////////////////////////
	@MarshallType(as="paymentId")
	@Immutable
	public record DN00PaymentID(String id)
	   implements DN00IsFinancialObjectID,
				  DN00IsDENADataExchangedObjectID<DN00PaymentOID> {
		
		public static DN00PaymentID valueOf(final String s) {
			return new DN00PaymentID(s);
		}
		public static DN00PaymentID forId(final String id) {
			return new DN00PaymentID(id);
		}
		@Override
		public String toString() {
			return this.id;
		}
	    public static final Function<CharSequence,DN00PaymentID> FROM_STRING_FUNC = str -> DN00PaymentID.forId(str.toString());
	}
	@MarshallType(as="paymentProcessorId")
	@Immutable
	public record DN00PaymentProcessorID(String id)
	   implements DN00IsFinancialObjectID {
		
		public static DN00PaymentProcessorID valueOf(final String s) {
			return new DN00PaymentProcessorID(s);
		}
		public static DN00PaymentProcessorID forId(final String id) {
			return new DN00PaymentProcessorID(id);
		}
		@Override
		public String toString() {
			return this.id;
		}
	    public static final Function<CharSequence,DN00PaymentProcessorID> FROM_STRING_FUNC = str -> DN00PaymentProcessorID.forId(str.toString());
	}
	@MarshallType(as="paymentTransactionId")
	@Immutable
	public record DN00PaymentTransactionID(String id)
	   implements DN00IsFinancialObjectID {
		
		public static DN00PaymentTransactionID valueOf(final String s) {
			return new DN00PaymentTransactionID(s);
		}
		public static DN00PaymentTransactionID forId(final String id) {
			return new DN00PaymentTransactionID(id);
		}
		@Override
		public String toString() {
			return this.id;
		}
	    public static final Function<CharSequence,DN00PaymentTransactionID> FROM_STRING_FUNC = str -> DN00PaymentTransactionID.forId(str.toString());
	}	
/////////////////////////////////////////////////////////////////////////////////////////
//	BANK
/////////////////////////////////////////////////////////////////////////////////////////	
////////// Bank
	@MarshallType(as="bankId")
	@Immutable
	public record DN00BankID(String id)
	   implements DN00IsFinancialObjectID {
		
		public static DN00BankID valueOf(final String s) {
			return new DN00BankID(s);
		}
		public static DN00BankID forId(final String id) {
			return new DN00BankID(id);
		}
		@Override
		public String toString() {
			return this.id;
		}
	    public static final Function<CharSequence,DN00BankID> FROM_STRING_FUNC = str -> DN00BankID.forId(str.toString());
	}
////////// Bank Account
	@MarshallType(as="bankAccountId")
	@Immutable
	public record DN00BankAccountID(String id)
	   implements DN00IsFinancialObjectID {
		
		public static DN00BankAccountID from(final String s) {
			return new DN00BankAccountID(s);
		}
		public static DN00BankAccountID valueOf(final String s) {
			return new DN00BankAccountID(s);
		}
		public static DN00BankAccountID forId(final String id) {
			return new DN00BankAccountID(id);
		}
		@Override
		public String toString() {
			return this.id;
		}
	    public static final Function<CharSequence,DN00BankAccountID> FROM_STRING_FUNC = str -> DN00BankAccountID.forId(str.toString());
	
	    public boolean isValidIBAN() {
	    	return DN00IBANParts.isValidIBAN(this.id);
	    }
	    public String asIBANString() {
	    	return DN00BankAccountID.asIBANString(this.id);
	    }
	    public DN00IBANParts getIBANParts() {
	    	return DN00IBANParts.parse(this.id);
	    }
	    /**
	     * Formats a raw IBAN string into groups of four separated by spaces.
	     * Example: "DE12345678901234567890" -> "DE12 3456 7890 1234 5678 90"
	     *
	     * @param iban The raw IBAN string (with or without existing spaces)
	     * @return A formatted IBAN string
	     */
	    public static String asIBANString(final String iban) {
	        // [1] - Remove any existing whitespace to start with a clean string
	        String cleanIban = iban.replace(" ","");
	        StringBuilder formatted = new StringBuilder();
	
	        // [2] - Loop through the string and insert a space every 4 characters
	        for (int i = 0; i < cleanIban.length(); i++) {
	            if (i > 0 && i % 4 == 0) {
	                formatted.append(" ");
	            }
	            formatted.append(cleanIban.charAt(i));
	        }
	        return formatted.toString()
	        				.toUpperCase();
	    }
		public static DN00BankAccountID[] TEST_IBANs = new DN00BankAccountID[] {
															    // Spanish IBANs
															    new DN00BankAccountID("ES9121000418450200051332"),
															
															    // German IBANs
															    new DN00BankAccountID("DE89370400440532013000"),
															
															    // French IBANs
															    new DN00BankAccountID("FR1420041010050500013M02606"),
															
															    // Italian IBANs
															    new DN00BankAccountID("IT60X0542811101000000123456"),
															
															    // Belgian IBANs
															    new DN00BankAccountID("BE68539007547034"),
															
															    // Netherlands IBANs
															    new DN00BankAccountID("NL91ABNA0417164300"),
															
															    // Portuguese IBANs
															    new DN00BankAccountID("PT50000201231234567890154"),
															
															    // Austrian IBANs
															    new DN00BankAccountID("AT611904300234573201"),
															
															    // Irish IBANs
															    new DN00BankAccountID("IE29AIBK93115212345678"),
															
															    // Finnish IBANs
															    new DN00BankAccountID("FI2112345600000785"),
															
															    // Greek IBANs
															    new DN00BankAccountID("GR1601101250000000012300695")
														};
	}
    /**
     * An IBAN (International Bank Account Number) is like:
     * number of digits | meaning
     * -----------------+-----------------------------------------------
     * 2 letters (upper)| country code (ES | EN | FR | DE...)
     * 2 numbers        | check digits (MOD-97 of the rest of the IBAN
     * (variable length)| Bank identifier (depends on the country)
     * (variable length)| BBAN (basic bank account) -the account number-
     */
	@MarshallType(as="ibanParts")
	public record DN00IBANParts(@MarshallField(as="country",whenXml=@MarshallFieldAsXml(attr=true))
							    Country country,
							    @MarshallField(as="checkCode",whenXml=@MarshallFieldAsXml(attr=true))
								int checkCode,
								@MarshallField(as="bankId",whenXml=@MarshallFieldAsXml(attr=true))
								DN00BankID bankID,
								@MarshallField(as="account",whenXml=@MarshallFieldAsXml(attr=true))
								String accountNumber) {
		public static DN00IBANParts parse(final String iban) {
	        // [1] - Remove any existing whitespace to start with a clean string
	        String cleanIban = iban.replace(" ","");
	        
	        String countryCode = null;
	        String checkCodeStr = null;
	        String bankIdStr = null;
	        String accountNumberStr = null;
	        Matcher m = IBAN_PATTERN.matcher(cleanIban);
	        if (m.find()) {
	        	countryCode = m.group(1);
	        	checkCodeStr = m.group(2);
	        	bankIdStr = m.group(3);
	        	accountNumberStr = m.group(4);
	        } else {
	        	throw new IllegalArgumentException("iban=" + iban + " is NOT valid: does not match the IBAN format");
	        }
	        
	        if (!Country.canBeFromISO3166Alpha1Code(countryCode)) throw new IllegalArgumentException("iban=" + iban + " is NOT valid: the country code=" + countryCode + " is NOT valid!");
	        if (!Numbers.isInteger(checkCodeStr)) throw new IllegalArgumentException("iban " + iban + " is NOT valid: the check code=" + checkCodeStr + " is NOT valid!");
	        if (Strings.isNullOrEmpty(bankIdStr)) throw new IllegalArgumentException("iban=" + iban + " is NOT valid: the bank code=" + bankIdStr + " is NOT valid");
	        if (Strings.isNullOrEmpty(accountNumberStr)) throw new IllegalArgumentException("iban=" + iban + " is NOT valid: the account number='" + accountNumberStr + "' is NOT valid");
	        
	        return new DN00IBANParts(Country.fromISO3166Alpah1Code(countryCode),
	        						 Integer.parseInt(checkCodeStr),
	        						 DN00BankID.forId(bankIdStr),
	        						 accountNumberStr);
		}
		public static boolean isValidIBAN(final String iban) {
			boolean validFormat = Strings.isNOTNullOrEmpty(iban)
							   && IBAN_PATTERN.matcher(iban.replace(" ",""))
										   	  .matches();
			if (!validFormat) return false;
			try {
				DN00IBANParts ibanParts = DN00IBANParts.parse(iban);
				// try to compute the check code and compare with the one in the IBAN
				String ibanToValidate = String.format("%s00%s%s",	// the "00" is a placeholder for the check code to be computed
													  ibanParts.country.getIso3166_2(),
													  ibanParts.bankID,
													  ibanParts.accountNumber);
				int computedCheckCode = DN00IBANParts.computeCheckDigitsForIBAN(ibanToValidate);
				return computedCheckCode == ibanParts.checkCode;
			} catch (IllegalArgumentException e) {
				return false;
			}
		}
	    /**
	     * The IBAN standard (ISO 7064) requires a specific rearrangement before the MOD-97 computing
	     * 	- IBAN Logic: the first 4 characters must be moved to the end of the string.
		 *  - General Logic: processes the string from left to right exactly as it is typed.
		 * To get the same result when validating an IBAN generated with this routing
		 * the iban number has to be rearranged
		 * 
	     * IMPORTANT:
	     *   - VALIDATION OF AN EXISTING IBAN: The result of MOD-97 must be 1
	     *   - GENERATION OF CHECK DIGITS OF AN IBAN: set the check digits to 00, perform the calculation
	     * @param iban
	     * @return
	     */
	    public static int computeCheckDigitsForIBAN(final String iban) {
	    	// Step 1: Rearrange for IBAN standard
			String rearranged = iban.substring(4) + 	// the part after the first 4 characters
								iban.substring(0, 4);	// the first 4 characters (country code + check digits=00)
			
			// Step 2: Use the General Routine
			//		   The standard ISO 7064 formula to generate the digits is:
			//		  	 checkDigits = 98 - (MOD-97 of the rearranged IBAN with check digits set to 00)
			return 98 - MOD97.computeMod97(rearranged);
	    }
	}
	public static final Pattern IBAN_PATTERN = Pattern.compile("^" + 
	        									  			   "([A-Z]{2})" + 			// country code
	        									  			   "([0-9]{2})" + 			// check digits
	        									  			   "([A-Z0-9]{4})" + 		// bban (bankid)
	        									  			   "([0-9]{7}[A-Z0-9]{0,16})" +	// account number 
															   "$");
/////////////////////////////////////////////////////////////////////////////////////////
//	CARDS
/////////////////////////////////////////////////////////////////////////////////////////	
	@MarshallType(as="paymentCardId")
	@Immutable
	public record DN00PaymentCardID(String id)
       implements DN00IsFinancialObjectID {
		
		public static DN00PaymentCardID valueOf(final String s) {
			return new DN00PaymentCardID(s);
		}
		public static DN00PaymentCardID forId(final String id) {
			return new DN00PaymentCardID(id);
		}
	    public static final Function<CharSequence,DN00PaymentCardID> FROM_STRING_FUNC = str -> DN00PaymentCardID.forId(str.toString());
	    
	    
	    @Override
		public boolean isValid() {
	    	return Strings.isNOTNullOrEmpty(this.id())
	    		&& this.getCardType() != null
	    		&& MOD10.checkMod10(this.asStringSanitized());
	    }
	    public String asStringSanitized() {
	    	return DN00PaymentCardID.sanitizeCardNumber(this.id());
	    }
	    public DN00PaymentCardType getCardType() {
	    	return DN00PaymentCardType.detectCardTypeOf(this)
    								  .orElse(null);
	    }
	    public static String sanitizeCardNumber(final String cardNumber) {
	    	return Strings.isNullOrEmpty(cardNumber) ? cardNumber 
	    											 : cardNumber.trim()
																 .replaceAll("\\D","");	// Remove any non-digit characters (spaces, hyphens)
	    }
	}
	@Accessors(prefix="_")
	@RequiredArgsConstructor(access=AccessLevel.PRIVATE)
	public enum DN00PaymentCardType {
		VISA(List.of(Pattern.compile("^4[0-9]{12}(?:[0-9]{3})?$"))), 		 		// starts with 4, length 13 or 16
		MASTERCARD(List.of(Pattern.compile("^5[1-5][0-9]{14}$"))), 			 		// starts with 51-55, length 16
		DISCOVER(List.of(Pattern.compile("^6(?:011|5[0-9]{2})[0-9]{12}$"))), 		// starts with 6011 or 65, length 16
		AMEX(List.of(Pattern.compile("^3[47][0-9]{13}$"))), 						// starts with 34 or 37, length 15
		JCB(List.of(Pattern.compile("^(?:2131|1800|35\\d{3})\\d{11}$"))), 			// starts with 2131, 1800, or 35 followed by 3 digits, length 15 or 16
		DINERS_CLUB(List.of(Pattern.compile("^3(?:0[0-5]|[68][0-9])[0-9]{11}$")));	// starts with 300-305, 36, or 38, length 14
		
		@Getter private final Collection<Pattern> _matchingPatterns;
		
		public static Optional<DN00PaymentCardType> detectCardTypeOf(final DN00PaymentCardID cardNumber) {
			return EnumSet.allOf(DN00PaymentCardType.class)
						  .stream()
						  .filter(type -> type.getMatchingPatterns().stream()
								 			  .anyMatch(pattern -> pattern.matcher(cardNumber.asStringSanitized())
								 					  					  .matches()))
						  .findFirst();
		}
	}
}
