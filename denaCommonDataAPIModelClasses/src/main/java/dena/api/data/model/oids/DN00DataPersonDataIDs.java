package dena.api.data.model.oids;

import dena.api.data.model.oids.DN00DataCommonDataIDs.DN00IsDENADataExchangedObjectID;
import dena.api.data.model.oids.DN00DataCommonDataIDs.DN00IsDENADataObjectID;
import dena.api.data.model.oids.DN00DataPersonDataOIDs.DN00PersonDataOID;
import dena.api.data.model.oids.DN00DataPersonDataOIDs.DN00ContactDataOID;
import dena.api.data.model.oids.DN00DataPersonDataOIDs.DN00AddressOID;
import dena.api.data.model.oids.DN00DataPersonDataOIDs.DN00BankDataOID;
import dena.api.data.model.oids.DN00DataPersonDataOIDs.DN00AccountOID;
import lombok.NoArgsConstructor;
import r01f.objectstreamer.annotations.MarshallType;

@NoArgsConstructor(access = lombok.AccessLevel.PRIVATE)
public abstract class DN00DataPersonDataIDs {
/////////////////////////////////////////////////////////////////////////////////////////
//	BASE INTERFACES
/////////////////////////////////////////////////////////////////////////////////////////
	public interface DN00IsPersonDataObjectID
		     extends DN00IsDENADataObjectID {
		// just extend
	}
	public interface DN00IsPartyID
		     extends DN00IsPersonDataObjectID {
		// just extend
	}
	public interface DN00IsPersonDataLocationID
		     extends DN00IsPersonDataObjectID {
		// just extend
	}
/////////////////////////////////////////////////////////////////////////////////////////
//	PARTY IDs
/////////////////////////////////////////////////////////////////////////////////////////	
	@MarshallType(as="partyId")
	public record DN00PartyID(String id)
	   implements DN00IsPartyID {

		public static DN00PartyID forId(final String id) {
			return new DN00PartyID(id);
		}
		public static DN00PartyID valueOf(final String str) {
			return new DN00PartyID(str);
		}
		@Override
		public String toString() {
			return this.asString();
		}
	}
/////////////////////////////////////////////////////////////////////////////////////////
//	PERSON DATA
/////////////////////////////////////////////////////////////////////////////////////////	
	@MarshallType(as="personDataId")
	public record DN00PersonDataID(String id)
	   implements DN00IsPersonDataObjectID,
		      DN00IsDENADataExchangedObjectID<DN00PersonDataOID> {

		public static DN00PersonDataID forId(final String id) {
			return new DN00PersonDataID(id);
		}
		public static DN00PersonDataID valueOf(final String str) {
			return new DN00PersonDataID(str);
		}
		@Override
		public String toString() {
			return this.asString();
		}
	}
	@MarshallType(as="contactDataId")
	public record DN00ContactDataID(String id)
	   implements DN00IsPersonDataObjectID,
		      DN00IsDENADataExchangedObjectID<DN00ContactDataOID> {

		public static DN00ContactDataID forId(final String id) {
			return new DN00ContactDataID(id);
		}
		public static DN00ContactDataID valueOf(final String str) {
			return new DN00ContactDataID(str);
		}
		@Override
		public String toString() {
			return this.asString();
		}
	}
	@MarshallType(as="addressId")
	public record DN00AddressID(String id)
	   implements DN00IsPersonDataObjectID,
		      DN00IsDENADataExchangedObjectID<DN00AddressOID> {

		public static DN00AddressID forId(final String id) {
			return new DN00AddressID(id);
		}
		public static DN00AddressID valueOf(final String str) {
			return new DN00AddressID(str);
		}
		@Override
		public String toString() {
			return this.asString();
		}
	}
	@MarshallType(as="bankDataId")
	public record DN00BankDataID(String id)
	   implements DN00IsPersonDataObjectID,
		      DN00IsDENADataExchangedObjectID<DN00BankDataOID> {

		public static DN00BankDataID forId(final String id) {
			return new DN00BankDataID(id);
		}
		public static DN00BankDataID valueOf(final String str) {
			return new DN00BankDataID(str);
		}
		@Override
		public String toString() {
			return this.asString();
		}
	}
	@MarshallType(as="accountId")
	public record DN00AccountID(String id)
	   implements DN00IsPersonDataObjectID,
		      DN00IsDENADataExchangedObjectID<DN00AccountOID> {

		public static DN00AccountID forId(final String id) {
			return new DN00AccountID(id);
		}
		public static DN00AccountID valueOf(final String str) {
			return new DN00AccountID(str);
		}
		@Override
		public String toString() {
			return this.asString();
		}
	}
/////////////////////////////////////////////////////////////////////////////////////////
//	LOCATION IDs (NORA Codes)
/////////////////////////////////////////////////////////////////////////////////////////
	@MarshallType(as="personDataCountryId")
	public record DN00PersonDataCountryID(String id)
	   implements DN00IsPersonDataLocationID {

		public static DN00PersonDataCountryID forId(final String id) {
			return new DN00PersonDataCountryID(id);
		}
		public static DN00PersonDataCountryID valueOf(final String str) {
			return new DN00PersonDataCountryID(str);
		}
		@Override
		public String toString() {
			return this.asString();
		}
	}
	@MarshallType(as="personDataProvinceId")
	public record DN00PersonDataProvinceID(String id)
	   implements DN00IsPersonDataLocationID {

		public static DN00PersonDataProvinceID forId(final String id) {
			return new DN00PersonDataProvinceID(id);
		}
		public static DN00PersonDataProvinceID valueOf(final String str) {
			return new DN00PersonDataProvinceID(str);
		}
		@Override
		public String toString() {
			return this.asString();
		}
	}
	@MarshallType(as="personDataMunicipalityId")
	public record DN00PersonDataMunicipalityID(String id)
	   implements DN00IsPersonDataLocationID {

		public static DN00PersonDataMunicipalityID forId(final String id) {
			return new DN00PersonDataMunicipalityID(id);
		}
		public static DN00PersonDataMunicipalityID valueOf(final String str) {
			return new DN00PersonDataMunicipalityID(str);
		}
		@Override
		public String toString() {
			return this.asString();
		}
	}
	@MarshallType(as="personDataLocalityId")
	public record DN00PersonDataLocalityID(String id)
	   implements DN00IsPersonDataLocationID {

		public static DN00PersonDataLocalityID forId(final String id) {
			return new DN00PersonDataLocalityID(id);
		}
		public static DN00PersonDataLocalityID valueOf(final String str) {
			return new DN00PersonDataLocalityID(str);
		}
		@Override
		public String toString() {
			return this.asString();
		}
	}
}