package dena.api.data.model.oids;

import dena.api.common.model.oids.data.DN00DataCommonDataOIDs.DN00IsDENADataExchangedObjectOID;
import dena.api.common.model.oids.data.DN00DataCommonDataOIDs.DN00IsDENADataObjectOID;
import lombok.Getter;
import lombok.NoArgsConstructor;
import r01f.objectstreamer.annotations.MarshallType;

@NoArgsConstructor(access = lombok.AccessLevel.PRIVATE)
public abstract class DN00DataScheduleOIDs {
/////////////////////////////////////////////////////////////////////////////////////////
//	BASE INTERFACES
/////////////////////////////////////////////////////////////////////////////////////////
	public interface DN00IsScheduleObjectOID
		     extends DN00IsDENADataObjectOID {
		// just extend
	}
/////////////////////////////////////////////////////////////////////////////////////////
//	ORGANIZATION
/////////////////////////////////////////////////////////////////////////////////////////	
	@MarshallType(as="schecduleItemOid")
	public record DN00ScheduleItemOID(@Getter String id)
	   implements DN00IsScheduleObjectOID,
				  DN00IsDENADataExchangedObjectOID {

		public static DN00ScheduleItemOID forId(final String id) {
			return new DN00ScheduleItemOID(id);
		}
		public static DN00ScheduleItemOID valueOf(final String str) {
			return new DN00ScheduleItemOID(str);
		}
		@Override
		public String toString() {
			return this.asString();
		}
	}
}
