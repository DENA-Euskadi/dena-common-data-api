package dena.api.data.model.oids;

import dena.api.common.model.oids.data.DN00DataCommonDataIDs.DN00IsDENADataExchangedObjectID;
import dena.api.common.model.oids.data.DN00DataCommonDataIDs.DN00IsDENADataObjectID;
import dena.api.data.model.oids.DN00DataScheduleOIDs.DN00ScheduleItemOID;
import lombok.NoArgsConstructor;
import r01f.objectstreamer.annotations.MarshallType;

@NoArgsConstructor(access = lombok.AccessLevel.PRIVATE)
public abstract class DN00DataScheduleIDs {
/////////////////////////////////////////////////////////////////////////////////////////
//	BASE INTERFACES
/////////////////////////////////////////////////////////////////////////////////////////
	public interface DN00IsScheduleObjectID
		     extends DN00IsDENADataObjectID {
		// just extend
	}
	public interface DN00IsScheduleItemGeoID
		     extends DN00IsScheduleObjectID {
		// just extend
	}
/////////////////////////////////////////////////////////////////////////////////////////
//	ORGANIZATION
/////////////////////////////////////////////////////////////////////////////////////////	
	@MarshallType(as="scheduleItemId")
	public record DN00ScheduleItemID(String id)
	   implements DN00IsScheduleObjectID,
				  DN00IsDENADataExchangedObjectID<DN00ScheduleItemOID> {

		public static DN00ScheduleItemID forId(final String id) {
			return new DN00ScheduleItemID(id);
		}
		public static DN00ScheduleItemID valueOf(final String str) {
			return new DN00ScheduleItemID(str);
		}
		@Override
		public String toString() {
			return this.asString();
		}
	}
/////////////////////////////////////////////////////////////////////////////////////////
//	LOCATIONS
/////////////////////////////////////////////////////////////////////////////////////////	
/////////////////////////////////////////////////////////////////////////////////////////
// Level    |Technical Term (ISO/Google) |Common Names (Examples)
// ---------+----------------------------+-----------------------
// Level 0  |Country                     |Country
// 			|							 |Nation
// 			|							 |Sovereign State
// ---------+----------------------------+-----------------------
// Level 1  |Administrative Area Level 1 |State
// 			|							 |Province
// 			|							 |Region
// 			|							 |Territory
// 			|							 |Land
// ---------+----------------------------+-----------------------
// Level 2  |Administrative Area Level 2 |County
// 		    |							 |Department
// 			|							 |District 
// 			|							 |Prefecture
// ---------+----------------------------+-----------------------
// Level 3  |Administrative Area Level 3 |Municipality
// 			|							 |City
// 			|							 |Town
// 			|							 |Commune
// 			|							 |Borough
// ---------+----------------------------+-----------------------
// Sub-Local|Sublocality / Neighborhood  |Ward
// 			|							 |Quarter
// 			|							 |Neighborhood
// 			|							 |Suburb
/////////////////////////////////////////////////////////////////////////////////////////
	@MarshallType(as="scheduleItemGeoCountryId")
	public record DN00ScheduleItemGeoCountryID(String id)
	   implements DN00IsScheduleItemGeoID {

		public static DN00ScheduleItemGeoCountryID forId(final String id) {
			return new DN00ScheduleItemGeoCountryID(id);
		}
		public static DN00ScheduleItemGeoCountryID valueOf(final String str) {
			return new DN00ScheduleItemGeoCountryID(str);
		}
		@Override
		public String toString() {
			return this.asString();
		}
	}
	@MarshallType(as="scheduleItemGeoAdminAreaLevel1Id")
	public record DN00ScheduleItemGeoAdminAreaLevel1ID(String id)
	   implements DN00IsScheduleItemGeoID {

		public static DN00ScheduleItemGeoAdminAreaLevel1ID forId(final String id) {
			return new DN00ScheduleItemGeoAdminAreaLevel1ID(id);
		}
		public static DN00ScheduleItemGeoAdminAreaLevel1ID valueOf(final String str) {
			return new DN00ScheduleItemGeoAdminAreaLevel1ID(str);
		}
		@Override
		public String toString() {
			return this.asString();
		}
	}
	@MarshallType(as="scheduleItemGeoAdminAreaLevel2Id")
	public record DN00ScheduleItemGeoAdminAreaLevel2ID(String id)
	   implements DN00IsScheduleItemGeoID {

		public static DN00ScheduleItemGeoAdminAreaLevel2ID forId(final String id) {
			return new DN00ScheduleItemGeoAdminAreaLevel2ID(id);
		}
		public static DN00ScheduleItemGeoAdminAreaLevel2ID valueOf(final String str) {
			return new DN00ScheduleItemGeoAdminAreaLevel2ID(str);
		}
		@Override
		public String toString() {
			return this.asString();
		}
	}
	@MarshallType(as="scheduleItemGeoAdminAreaLevel3yId")
	public record DN00ScheduleItemGeoAdminAreaLevel3ID(String id)
	   implements DN00IsScheduleItemGeoID {

		public static DN00ScheduleItemGeoAdminAreaLevel3ID forId(final String id) {
			return new DN00ScheduleItemGeoAdminAreaLevel3ID(id);
		}
		public static DN00ScheduleItemGeoAdminAreaLevel3ID valueOf(final String str) {
			return new DN00ScheduleItemGeoAdminAreaLevel3ID(str);
		}
		@Override
		public String toString() {
			return this.asString();
		}
	}
}
