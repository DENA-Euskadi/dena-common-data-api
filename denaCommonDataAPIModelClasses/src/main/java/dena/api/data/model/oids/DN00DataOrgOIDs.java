package dena.api.data.model.oids;

import dena.api.common.model.oids.data.DN00DataCommonDataOIDs.DN00IsDENADataObjectOID;
import lombok.Getter;
import lombok.NoArgsConstructor;
import r01f.objectstreamer.annotations.MarshallType;

@NoArgsConstructor(access = lombok.AccessLevel.PRIVATE)
public abstract class DN00DataOrgOIDs {
/////////////////////////////////////////////////////////////////////////////////////////
//	BASE INTERFACES
/////////////////////////////////////////////////////////////////////////////////////////
	public interface DN00IsOrgObjectOID
		     extends DN00IsDENADataObjectOID {
		// just extend
	}
/////////////////////////////////////////////////////////////////////////////////////////
//	ORGANIZATION
/////////////////////////////////////////////////////////////////////////////////////////	
	@MarshallType(as="orgUnitOid")
	public record DN00OrgUnitOID(@Getter String id)
	   implements DN00IsOrgObjectOID {

		public static DN00OrgUnitOID forId(final String id) {
			return new DN00OrgUnitOID(id);
		}
		public static DN00OrgUnitOID valueOf(final String str) {
			return new DN00OrgUnitOID(str);
		}
		@Override
		public String toString() {
			return this.asString();
		}
	}
}
