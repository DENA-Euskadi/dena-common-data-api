package dena.api.data.model.persondata.medical;

import dena.api.data.model.oids.DN00DataPersonDataIDs.DN00IsPersonDataObjectID;
import lombok.NoArgsConstructor;
import r01f.objectstreamer.annotations.MarshallType;

@NoArgsConstructor(access = lombok.AccessLevel.PRIVATE)
public abstract class DN00PersonMedicalIDs {
/////////////////////////////////////////////////////////////////////////////////////////
//	TIS 
/////////////////////////////////////////////////////////////////////////////////////////
	@MarshallType(as="personDataId")
	public record DN00PersonMedicalInsuranceID(String id)
	   implements DN00IsPersonDataObjectID {

		public static DN00PersonMedicalInsuranceID forId(final String id) {
			return new DN00PersonMedicalInsuranceID(id);
		}
		public static DN00PersonMedicalInsuranceID valueOf(final String str) {
			return new DN00PersonMedicalInsuranceID(str);
		}
		@Override
		public String toString() {
			return this.asString();
		}
	}
/////////////////////////////////////////////////////////////////////////////////////////
//	TIS = Tarjeta individual sanitaria	
/////////////////////////////////////////////////////////////////////////////////////////	
	@MarshallType(as="personMedicalPassId")
	public record DN00PersonMedicalPassID(String id)
	   implements DN00IsPersonDataObjectID {

		public static DN00PersonMedicalInsuranceID forId(final String id) {
			return new DN00PersonMedicalInsuranceID(id);
		}
		public static DN00PersonMedicalInsuranceID valueOf(final String str) {
			return new DN00PersonMedicalInsuranceID(str);
		}
		@Override
		public String toString() {
			return this.asString();
		}
	}
}
