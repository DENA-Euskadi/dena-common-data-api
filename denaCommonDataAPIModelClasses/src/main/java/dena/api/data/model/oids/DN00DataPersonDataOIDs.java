package dena.api.data.model.oids;

import dena.api.data.model.oids.DN00DataCommonDataOIDs.DN00IsDENADataExchangedObjectOID;
import dena.api.data.model.oids.DN00DataCommonDataOIDs.DN00IsDENADataObjectOID;
import lombok.Getter;
import lombok.NoArgsConstructor;
import r01f.objectstreamer.annotations.MarshallType;

@NoArgsConstructor(access = lombok.AccessLevel.PRIVATE)
public abstract class DN00DataPersonDataOIDs {
/////////////////////////////////////////////////////////////////////////////////////////
//	BASE INTERFACES
/////////////////////////////////////////////////////////////////////////////////////////
	public interface DN00IsPersonDataObjectOID
		     extends DN00IsDENADataObjectOID {
		// just extend
	}
/////////////////////////////////////////////////////////////////////////////////////////
//	PERSON DATA
/////////////////////////////////////////////////////////////////////////////////////////	
	@MarshallType(as="personDataOid")
	public record DN00PersonDataOID(@Getter String id)
	   implements DN00IsPersonDataObjectOID,
		      DN00IsDENADataExchangedObjectOID {

		public static DN00PersonDataOID forId(final String id) {
			return new DN00PersonDataOID(id);
		}
		public static DN00PersonDataOID valueOf(final String str) {
			return new DN00PersonDataOID(str);
		}
		@Override
		public String toString() {
			return this.asString();
		}
	}
	@MarshallType(as="contactDataOid")
	public record DN00ContactDataOID(@Getter String id)
	   implements DN00IsPersonDataObjectOID,
		      DN00IsDENADataExchangedObjectOID {

		public static DN00ContactDataOID forId(final String id) {
			return new DN00ContactDataOID(id);
		}
		public static DN00ContactDataOID valueOf(final String str) {
			return new DN00ContactDataOID(str);
		}
		@Override
		public String toString() {
			return this.asString();
		}
	}
	@MarshallType(as="addressOid")
	public record DN00AddressOID(@Getter String id)
	   implements DN00IsPersonDataObjectOID,
		      DN00IsDENADataExchangedObjectOID {

		public static DN00AddressOID forId(final String id) {
			return new DN00AddressOID(id);
		}
		public static DN00AddressOID valueOf(final String str) {
			return new DN00AddressOID(str);
		}
		@Override
		public String toString() {
			return this.asString();
		}
	}
	@MarshallType(as="bankDataOid")
	public record DN00BankDataOID(@Getter String id)
	   implements DN00IsPersonDataObjectOID,
		      DN00IsDENADataExchangedObjectOID {

		public static DN00BankDataOID forId(final String id) {
			return new DN00BankDataOID(id);
		}
		public static DN00BankDataOID valueOf(final String str) {
			return new DN00BankDataOID(str);
		}
		@Override
		public String toString() {
			return this.asString();
		}
	}
	@MarshallType(as="accountOid")
	public record DN00AccountOID(@Getter String id)
	   implements DN00IsPersonDataObjectOID,
		      DN00IsDENADataExchangedObjectOID {

		public static DN00AccountOID forId(final String id) {
			return new DN00AccountOID(id);
		}
		public static DN00AccountOID valueOf(final String str) {
			return new DN00AccountOID(str);
		}
		@Override
		public String toString() {
			return this.asString();
		}
	}
}