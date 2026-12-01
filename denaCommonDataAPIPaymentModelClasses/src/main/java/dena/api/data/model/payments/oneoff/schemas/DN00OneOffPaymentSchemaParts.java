package dena.api.data.model.payments.oneoff.schemas;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import r01f.objectstreamer.annotations.MarshallPolymorphicTypeInfo;
import r01f.objectstreamer.annotations.MarshallPolymorphicTypeInfo.MarshalTypeInfoIncludeCase;
import r01f.objectstreamer.annotations.MarshallType;
import r01f.oids.OID;
import r01f.types.CanBeRepresentedAsString;
import r01f.types.money.Money;
import r01f.types.money.MoneyBuilder;
import r01f.types.money.MoneyCurrencies;
import r01f.util.types.Numbers;
import r01f.util.types.Strings;

@NoArgsConstructor(access=AccessLevel.PRIVATE)
public abstract class DN00OneOffPaymentSchemaParts {
/////////////////////////////////////////////////////////////////////////////////////////
//	BASE INTERFACES
/////////////////////////////////////////////////////////////////////////////////////////
	@MarshallPolymorphicTypeInfo(includeTypeInfo = MarshalTypeInfoIncludeCase.WHEN_ABSTRACT_OR_INTERFACE)
	public interface DN00IsOneOffPaymentFormatPart<T extends Comparable<T>>
		     extends OID,
		     		//Comparable<DN00IsOneOffPaymentFormatPart<T>>,			     
		     		 CanBeRepresentedAsString {	// do not extend DENAObjectOID (it's not a DENAObject) but just OID
		
		public T id();		
		
		@Override
		public default String asString() {
			return this.toString();
		}		
	}
/////////////////////////////////////////////////////////////////////////////////////////
//	ADMINSTRATIVE SERVICES
/////////////////////////////////////////////////////////////////////////////////////////	
////////// Control Digits
	public record DN00OneOffPaymentControlDigits(String id)
	   implements DN00IsOneOffPaymentFormatPart<String> {

		public static DN00OneOffPaymentControlDigits from(final String id) {
			return new DN00OneOffPaymentControlDigits(id);
		}
		@Override
		public String toString() {
			return this.id;
		}
	}
////////// Org
	@MarshallType(as="issuerOrg")	// entidad emisora (issuer organization)
	public record DN00OneOffPaymentIssuerOrg(String id)
	   implements DN00IsOneOffPaymentFormatPart<String> {

		public static DN00OneOffPaymentIssuerOrg from(final String id) {
			return new DN00OneOffPaymentIssuerOrg(id);
		}
		
	    @Override
		public String toString() {
	        return this.id;
	    }
	}
	@MarshallType(as="receiverOrg")	// entidad tesorera (treasury entity)
	public record DN00OneOffPaymentReceiverOrg(String id)
	   implements DN00IsOneOffPaymentFormatPart<String> {

		public static DN00OneOffPaymentIssuerOrg from(final String id) {
			return new DN00OneOffPaymentIssuerOrg(id);
		}
	    @Override
		public String toString() {
		    return this.id;
	    }
	}
////////// Family (sufijo)
	public record DN00OneOffPaymentFamily(String id)
	   implements DN00IsOneOffPaymentFormatPart<String> {

		public static DN00OneOffPaymentFamily from(final String id) {
			return new DN00OneOffPaymentFamily(id);
		}
		@Override
		public String toString() {
			return this.id;
		}
	}
////////// Subject (tributo)
	public record DN00OneOffPaymentSubject(String id)
	   implements DN00IsOneOffPaymentFormatPart<String> {

		public static DN00OneOffPaymentSubject from(final String id) {
			return new DN00OneOffPaymentSubject(id);
		}
		@Override
		 public String toString() {
			return this.id;
		}
	}
////////// Reference (referencia)
	public record DN00OneOffPaymentReference(String id)
	   implements DN00IsOneOffPaymentFormatPart<String> {

		public static DN00OneOffPaymentReference from(final String id) {
			return new DN00OneOffPaymentReference(id);
		}
		@Override
		public String toString() {
			return this.id;
		}
		
		public static DN00OneOffPaymentReference valueOf(final String id) {
			return new DN00OneOffPaymentReference(id);
		}
		
	}
////////// Identifier (id)
	public record DN00OneOffPaymentKey(String id)
	   implements DN00IsOneOffPaymentFormatPart<String> {

		public static DN00OneOffPaymentKey from(final String id) {
			return new DN00OneOffPaymentKey(id);
		}
		@Override
		public String toString() {
			return this.id;
		}
	}
	 /**
	  *  Note : this is used at  CSB60
	  */
	public record DN00OneOffPaymentReferenceWithControlDigits(DN00OneOffPaymentKey idWithoutControlDigits,
															  DN00OneOffPaymentControlDigits controlDigits)
	   implements DN00IsOneOffPaymentFormatPart<String> {
		
		private static final int REFERENCE_WITH_DCC_LENGTH = 12;
		
		private static final int REFERENCE_FOR_SURCHARGED_WITH_DCC_LENGTH = REFERENCE_WITH_DCC_LENGTH + 2;
		
		DN00OneOffPaymentReferenceWithControlDigits(final DN00OneOffPaymentKey idWithoutControlDigits) {
			this(idWithoutControlDigits,
				  DN00OneOffPaymentReferenceWithControlDigits.computeControlDigits(idWithoutControlDigits));
		}
		@Override
		public String id() {
			return this.idWithoutControlDigits.id() + this.controlDigits.id();
		}
		@Override
		 public String toString() {
			return this.id();
		}
		
		
		public boolean validateControlDigits() {
			return this.controlDigits != null
				&& this.controlDigits.equals(DN00OneOffPaymentReferenceWithControlDigits.computeControlDigits(this.idWithoutControlDigits));
		}
		public static DN00OneOffPaymentControlDigits computeControlDigits(final DN00OneOffPaymentKey idWithoutControlDigits) {
			// TODO: compute control digits
			throw new UnsupportedOperationException("Not implemented yet");
		}
		public static DN00OneOffPaymentReferenceWithControlDigits from(final DN00OneOffPaymentReference fullReference, 
				                                                       final int numberOfControlDigits) {
			if (fullReference == null) {
				throw new IllegalArgumentException("Reference is Null");
			}
			
			if (numberOfControlDigits < 0 || fullReference.asString().length() <= numberOfControlDigits) {
				throw new IllegalArgumentException("not valid number of control digits");
			}		
			int idx = fullReference.asString().length()  - numberOfControlDigits;
			String referenceWithoutDcc = fullReference.asString().substring(0, idx);
			String dcc    = fullReference.asString().substring(idx);	
			return new DN00OneOffPaymentReferenceWithControlDigits(	DN00OneOffPaymentKey.from(referenceWithoutDcc),
				                                                    DN00OneOffPaymentControlDigits.from(dcc)
			);		
			
		}
		/**
		 * Used just at deserializing
		 * @param fullReferenceAsString
		 * @return
		 */
		public static DN00OneOffPaymentReferenceWithControlDigits valueOf(final String fullReferenceAsString) {
			return from(DN00OneOffPaymentReference.from(fullReferenceAsString),
					    fullReferenceAsString.length()== REFERENCE_WITH_DCC_LENGTH ? 2: 4 );
			
		}
		
	}
////////// Bundle (remesa)
	public record DN00OneOffPaymentBundle(String id)
	   implements DN00IsOneOffPaymentFormatPart<String> {

		public static DN00OneOffPaymentBundle from(final String id) {
			return new DN00OneOffPaymentBundle(id);
		}
		@Override
		public String toString() {
			return this.id;
		}
	}
////////// Amount
	public record DN00OneOffPaymentAmount(Long id)
	   implements DN00IsOneOffPaymentFormatPart<Long> {

		public static DN00OneOffPaymentAmount from(final String id) {
			if (!Numbers.isLong(id)) throw new IllegalArgumentException("Amount must be a long value in cents");
			return new DN00OneOffPaymentAmount(Long.parseLong(id));
		}
		public static DN00OneOffPaymentAmount valueOf(final String id) {
			if (!Numbers.isLong(id)) throw new IllegalArgumentException("Amount must be a long value in cents");
			return  from(id);
		}		
		public static DN00OneOffPaymentAmount from(final Money money) {
			return new DN00OneOffPaymentAmount(money.getAmountInCents());
		}
		public static DN00OneOffPaymentAmount fromEuroCents(final long cents) {
			return new DN00OneOffPaymentAmount(cents);
		}
		public static DN00OneOffPaymentAmount fromEuros(final double euros) {
			return new DN00OneOffPaymentAmount((long)(euros * 100));
		}
		@Override
		public String toString() {
			return Long.toString(this.id);
		}
		public String asStringLeftPaddedWithZeros(final int totalLength) {
			return Strings.leftPad(this.toString(),totalLength,'0');
		}
		public long asEuroCents() {
			return this.id;
		}
		public Money asMoneyEuroCents() {
			return MoneyBuilder.create(this.id)
							   .cents()
							   .of(MoneyCurrencies.EUR)
							   .build();
		}
	}
	
////////// Geo Administrative units  
	@MarshallType(as="countryGeoAdministrativeUnitLevel1Id")	// comunidad autónoma (region / autonomous community)
	public record DN00OneOffPaymentGeoAdministrativeUnitLevel1ID(String id)
	   implements DN00IsOneOffPaymentFormatPart<String> {

		public static DN00OneOffPaymentGeoAdministrativeUnitLevel1ID from(final String id) {
			return new DN00OneOffPaymentGeoAdministrativeUnitLevel1ID(id);
		}
		@Override
		public String toString() {
			return this.id;
		}
	}
	@MarshallType(as="countryGeoAdministrativeUnitLevel2Id")	// provincia (province)
	public record DN00OneOffPaymentGeoAdministrativeUnitLevel2ID(String id)
	   implements DN00IsOneOffPaymentFormatPart<String> {

		public static DN00OneOffPaymentGeoAdministrativeUnitLevel2ID from(final String id) {
			return new DN00OneOffPaymentGeoAdministrativeUnitLevel2ID(id);
		}
		@Override
		public String toString() {
			return this.id;
		}
	}
	@MarshallType(as="countryGeoAdministrativeUnitLevel3Id")	// municipality (municipio)
	public record DN00OneOffPaymentGeoAdministrativeUnitLevel3ID(String id)
	   implements DN00IsOneOffPaymentFormatPart<String> {

		public static DN00OneOffPaymentGeoAdministrativeUnitLevel3ID from(final String id) {
			return new DN00OneOffPaymentGeoAdministrativeUnitLevel3ID(id);
		}
		@Override
		public String toString() {
			return this.id;
		}
	}
	public record DN00OneOffPaymentGeoAdministrativeUnits(DN00OneOffPaymentGeoAdministrativeUnitLevel2ID province,
											       		  DN00OneOffPaymentGeoAdministrativeUnitLevel3ID municipality,
											       		  DN00OneOffPaymentControlDigits controlDigits) 
	   implements CanBeRepresentedAsString {		
		
		private static final Pattern ISSUER_PATTERN = Pattern.compile("(\\d{2})(\\d{3})(\\d{1})");
		
		public DN00OneOffPaymentGeoAdministrativeUnits(final DN00OneOffPaymentGeoAdministrativeUnitLevel2ID province,
											    	   final DN00OneOffPaymentGeoAdministrativeUnitLevel3ID municipality) {
			this(province,municipality,
				 DN00OneOffPaymentGeoAdministrativeUnits.computeControlDigits(province,municipality));
		}
		
		public DN00OneOffPaymentIssuerOrg asIssuerOrg() {
			return DN00OneOffPaymentIssuerOrg.from(this.asString());
		}
		
		@Override
		public String asString() {
			return String.join("",	// no separator, just concatenation
							   this.province.asString(),this.municipality.asString(),
							   this.controlDigits.asString());
		}
		
		@Override
		public String toString() {
			return this.asString();
		}
		// Control digits
		public boolean validatesControlDigits() {
			return this.controlDigits != null
				&& this.controlDigits.equals(DN00OneOffPaymentGeoAdministrativeUnits.computeControlDigits(this.province,this.municipality));
		}
		public static DN00OneOffPaymentControlDigits computeControlDigits(final DN00OneOffPaymentGeoAdministrativeUnitLevel2ID province,
											       						  final DN00OneOffPaymentGeoAdministrativeUnitLevel3ID municipality) {
			// TODO compute control digits
			throw new UnsupportedOperationException("Not implemented yet");
		}


		public static DN00OneOffPaymentGeoAdministrativeUnits from(final DN00OneOffPaymentIssuerOrg issuer) {
			Matcher matcher = ISSUER_PATTERN.matcher(issuer.toString());			
			if (!matcher.matches()) {
				throw new IllegalArgumentException(" [DN00OneOffPaymentGeoAdministrativeUnits] Only valid for C60 shcemas"
																+ " Invalid issuser format: " + issuer.asString());
			}
			return new DN00OneOffPaymentGeoAdministrativeUnits(	DN00OneOffPaymentGeoAdministrativeUnitLevel2ID.from(matcher.group(1)),
																DN00OneOffPaymentGeoAdministrativeUnitLevel3ID.from(matcher.group(2)),
																DN00OneOffPaymentControlDigits.from(matcher.group(3))
			);
		}
	}
}
