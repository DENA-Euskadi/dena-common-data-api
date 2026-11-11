package dena.api.data.model.oids;

import dena.api.common.model.oids.data.DN00DataCommonDataIDs.DN00IsDENADataExchangedObjectID;
import dena.api.common.model.oids.data.DN00DataCommonDataIDs.DN00IsDENADataObjectID;
import dena.api.data.model.oids.DN00DataAdministrativeServicesOIDs.DN00AdministrativeNoticeOID;
import dena.api.data.model.oids.DN00DataAdministrativeServicesOIDs.DN00AdministrativeOfficialRegisterRecordOID;
import dena.api.data.model.oids.DN00DataAdministrativeServicesOIDs.DN00AdministrativeServiceProcedureRecordOID;
import lombok.NoArgsConstructor;
import r01f.objectstreamer.annotations.MarshallType;

@NoArgsConstructor(access = lombok.AccessLevel.PRIVATE)
public abstract class DN00DataAdministrativeServicesIDs {
/////////////////////////////////////////////////////////////////////////////////////////
//	BASE INTERFACES
/////////////////////////////////////////////////////////////////////////////////////////
	public interface DN00IsAdministrativeServicesObjectID
		     extends DN00IsDENADataObjectID {
		// just extend
	}
/////////////////////////////////////////////////////////////////////////////////////////
//	ADMINSTRATIVE SERVICES
/////////////////////////////////////////////////////////////////////////////////////////	
////////// Service
	@MarshallType(as="administrativeServiceId")
	public record DN00AdministrativeServiceID(String id)
	   implements DN00IsAdministrativeServicesObjectID {

		public static DN00AdministrativeServiceID forId(final String id) {
			return new DN00AdministrativeServiceID(id);
		}
		public static DN00AdministrativeServiceID valueOf(final String str) {
			return new DN00AdministrativeServiceID(str);
		}
		@Override
		public String toString() {
			return this.asString();
		}
	}
/////////// Procedure 
	@MarshallType(as="administrativeServiceProcedureId")
	public record DN00AdministrativeServiceProcedureID(String id)
	   implements DN00IsAdministrativeServicesObjectID {

		public static DN00AdministrativeServiceProcedureID forId(final String id) {
			return new DN00AdministrativeServiceProcedureID(id);
		}
		public static DN00AdministrativeServiceProcedureID valueOf(final String str) {
			return new DN00AdministrativeServiceProcedureID(str);
		}
		@Override
		public String toString() {
			return this.asString();
		}
	}
////////// Record (proccedings) = spanish "expediente"
	@MarshallType(as="administrativeServiceProcedureRecordId")
	public record DN00AdministrativeServiceProcedureRecordID(String id)
	   implements DN00IsAdministrativeServicesObjectID,
				  DN00IsDENADataExchangedObjectID<DN00AdministrativeServiceProcedureRecordOID> {

		public static DN00AdministrativeServiceProcedureRecordID forId(final String id) {
			return new DN00AdministrativeServiceProcedureRecordID(id);
		}
		public static DN00AdministrativeServiceProcedureRecordID valueOf(final String str) {
			return new DN00AdministrativeServiceProcedureRecordID(str);
		}
		@Override
		public String toString() {
			return this.asString();
		}
	}
/////////////////////////////////////////////////////////////////////////////////////////
//	Administrative Notice (spanish "notificacion")
/////////////////////////////////////////////////////////////////////////////////////////	
	@MarshallType(as="administrativeNoticeId")
	public record DN00AdministrativeNoticeID(String id)
	   implements DN00IsAdministrativeServicesObjectID,
				  DN00IsDENADataExchangedObjectID<DN00AdministrativeNoticeOID> {

		public static DN00AdministrativeNoticeID forId(final String id) {
			return new DN00AdministrativeNoticeID(id);
		}
		public static DN00AdministrativeNoticeID valueOf(final String str) {
			return new DN00AdministrativeNoticeID(str);
		}
		@Override
		public String toString() {
			return this.asString();
		}
	}
/////////////////////////////////////////////////////////////////////////////////////////
//	OFFICIAL REGISTER (spanish "registro oficial")
/////////////////////////////////////////////////////////////////////////////////////////	
	@MarshallType(as="adminitrativeOfficialRegisterRecordId")
	public record DN00AdministrativeOfficialRegisterRecordID(String id)
	   implements DN00IsAdministrativeServicesObjectID,
				  DN00IsDENADataExchangedObjectID<DN00AdministrativeOfficialRegisterRecordOID> {

		public static DN00AdministrativeOfficialRegisterRecordID forId(final String id) {
			return new DN00AdministrativeOfficialRegisterRecordID(id);
		}
		public static DN00AdministrativeOfficialRegisterRecordID valueOf(final String str) {
			return new DN00AdministrativeOfficialRegisterRecordID(str);
		}
		@Override
		public String toString() {
			return this.asString();
		}
	}
}
