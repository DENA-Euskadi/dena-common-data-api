package dena.api.data.model.oids;

import dena.api.data.model.oids.DN00DataCommonDataOIDs.DN00IsDENADataExchangedObjectOID;
import dena.api.data.model.oids.DN00DataCommonDataOIDs.DN00IsDENADataObjectOID;
import lombok.NoArgsConstructor;
import r01f.objectstreamer.annotations.MarshallType;

@NoArgsConstructor(access = lombok.AccessLevel.PRIVATE)
public abstract class DN00DataAdministrativeServicesOIDs {
/////////////////////////////////////////////////////////////////////////////////////////
//	BASE INTERFACES
/////////////////////////////////////////////////////////////////////////////////////////
	public interface DN00IsAdministrativeServiceObjectOID
		     extends DN00IsDENADataObjectOID {
		// just extend
	}
/////////////////////////////////////////////////////////////////////////////////////////
//	ADMINSTRATIVE SERVICES
/////////////////////////////////////////////////////////////////////////////////////////	
////////// Service
	@MarshallType(as="administrativeServiceOid")
	public record DN00AdministrativeServiceOID(String id)
	   implements DN00IsAdministrativeServiceObjectOID {

		public static DN00AdministrativeServiceOID forId(final String id) {
			return new DN00AdministrativeServiceOID(id);
		}
		public static DN00AdministrativeServiceOID valueOf(final String str) {
			return new DN00AdministrativeServiceOID(str);
		}
		@Override
		public String toString() {
			return this.asString();
		}
	}
/////////// Procedure 
	@MarshallType(as="administrativeServiceProcedureOid")
	public record DN00AdministrativeServiceProcedureOID(String id)
	   implements DN00IsAdministrativeServiceObjectOID {

		public static DN00AdministrativeServiceProcedureOID forId(final String id) {
			return new DN00AdministrativeServiceProcedureOID(id);
		}
		public static DN00AdministrativeServiceProcedureOID valueOf(final String str) {
			return new DN00AdministrativeServiceProcedureOID(str);
		}
		@Override
		public String toString() {
			return this.asString();
		}
	}
////////// Record (proccedings) = spanish "expediente"
	@MarshallType(as="administrativeServiceProcedureRecordOid")
	public record DN00AdministrativeServiceProcedureRecordOID(String id)
	   implements DN00IsAdministrativeServiceObjectOID,
				  DN00IsDENADataExchangedObjectOID {

		public static DN00AdministrativeServiceProcedureRecordOID forId(final String id) {
			return new DN00AdministrativeServiceProcedureRecordOID(id);
		}
		public static DN00AdministrativeServiceProcedureRecordOID valueOf(final String str) {
			return new DN00AdministrativeServiceProcedureRecordOID(str);
		}
		@Override
		public String toString() {
			return this.asString();
		}
	}
/////////////////////////////////////////////////////////////////////////////////////////
//	Notice (spanish "notificacion")
/////////////////////////////////////////////////////////////////////////////////////////	
	@MarshallType(as="administrativeNoticeOid")
	public record DN00AdministrativeNoticeOID(String id)
	   implements DN00IsAdministrativeServiceObjectOID,
				  DN00IsDENADataExchangedObjectOID {

		public static DN00AdministrativeNoticeOID forId(final String id) {
			return new DN00AdministrativeNoticeOID(id);
		}
		public static DN00AdministrativeNoticeOID valueOf(final String str) {
			return new DN00AdministrativeNoticeOID(str);
		}
		@Override
		public String toString() {
			return this.asString();
		}
	}
/////////////////////////////////////////////////////////////////////////////////////////
//	OFFICIAL REGISTRY (spanish "registro oficial")
/////////////////////////////////////////////////////////////////////////////////////////	
	@MarshallType(as="adminitrativeOfficialRegistryRecordOid")
	public record DN00AdministrativeOfficialRegistryRecordOID(String id)
	   implements DN00IsAdministrativeServiceObjectOID,
				  DN00IsDENADataExchangedObjectOID{

		public static DN00AdministrativeOfficialRegistryRecordOID forId(final String id) {
			return new DN00AdministrativeOfficialRegistryRecordOID(id);
		}
		public static DN00AdministrativeOfficialRegistryRecordOID valueOf(final String str) {
			return new DN00AdministrativeOfficialRegistryRecordOID(str);
		}
		@Override
		public String toString() {
			return this.asString();
		}
	}
}
