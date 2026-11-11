package dena.api.data.model.oids;

import dena.api.common.model.oids.data.DN00DataCommonDataIDs.DN00IsDENADataObjectID;
import lombok.NoArgsConstructor;
import r01f.objectstreamer.annotations.MarshallType;

@NoArgsConstructor(access = lombok.AccessLevel.PRIVATE)
public abstract class DN00DataOrgIDs {
/////////////////////////////////////////////////////////////////////////////////////////
//	BASE INTERFACES
/////////////////////////////////////////////////////////////////////////////////////////
	public interface DN00IsOrgObjectID
		     extends DN00IsDENADataObjectID {
		// just extend
	}
/////////////////////////////////////////////////////////////////////////////////////////
//	ORGANIZATION
/////////////////////////////////////////////////////////////////////////////////////////	
	@MarshallType(as="orgUnitId")
	public record DN00OrgUnitID(String id)
	   implements DN00IsOrgObjectID {

		public static DN00OrgUnitID forId(final String id) {
			return new DN00OrgUnitID(id);
		}
		public static DN00OrgUnitID valueOf(final String str) {
			return new DN00OrgUnitID(str);
		}
		@Override
		public String toString() {
			return this.asString();
		}
	}
}
