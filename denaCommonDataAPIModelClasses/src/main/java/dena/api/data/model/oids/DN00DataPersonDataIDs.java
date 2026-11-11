package dena.api.data.model.oids;

import dena.api.common.model.oids.data.DN00DataCommonDataIDs.DN00IsDENADataObjectID;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = lombok.AccessLevel.PRIVATE)
public abstract class DN00DataPersonDataIDs {
/////////////////////////////////////////////////////////////////////////////////////////
//	BASE INTERFACES
/////////////////////////////////////////////////////////////////////////////////////////
	public interface DN00IsPersonDataObjectID
		     extends DN00IsDENADataObjectID {
		// just extend
	}
/////////////////////////////////////////////////////////////////////////////////////////
//	PERSON DATA COLLECTION ITEM ID
/////////////////////////////////////////////////////////////////////////////////////////	
	public record DN00PersonDataItemID(String id)
	   implements DN00IsPersonDataObjectID {

		public static DN00PersonDataItemID named(final String id) {
			return new DN00PersonDataItemID(id);
		}
		public static DN00PersonDataItemID forId(final String id) {
			return new DN00PersonDataItemID(id);
		}
		public static DN00PersonDataItemID valueOf(final String str) {
			return new DN00PersonDataItemID(str);
		}
		@Override
		public String toString() {
			return this.asString();
		}
	}
}