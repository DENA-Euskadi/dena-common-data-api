package dena.api.data.model.oids;

import java.util.function.Function;

import dena.api.common.model.oids.data.DN00DataCommonDataIDs.DN00IsDENADataExchangedObjectID;
import dena.api.common.model.oids.data.DN00DataCommonDataIDs.DN00IsDENADataObjectID;
import dena.api.data.model.oids.DN00DataPersonEnrollmentOIDs.DN00PersonEnrollmentOID;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import r01f.annotations.Immutable;
import r01f.objectstreamer.annotations.MarshallType;

@NoArgsConstructor(access=AccessLevel.PRIVATE)
public abstract class DN00DataPersonEnrollmentIDs {
/////////////////////////////////////////////////////////////////////////////////////////
//	BASE INTERFACES
/////////////////////////////////////////////////////////////////////////////////////////
	public interface DN00IsPersonEnrollmentObjectID
		     extends DN00IsDENADataObjectID {
		// just extend
	}
/////////////////////////////////////////////////////////////////////////////////////////
//	PERSON ENROLLMENT (spanish "matriculacion")
/////////////////////////////////////////////////////////////////////////////////////////
	@MarshallType(as="personEnrollmentId")
	@Immutable
	public record DN00PersonEnrollmentID(String id)
	   implements DN00IsPersonEnrollmentObjectID,
				  DN00IsDENADataExchangedObjectID<DN00PersonEnrollmentOID> {

		public static DN00PersonEnrollmentID forId(final String id) {
			return new DN00PersonEnrollmentID(id);
		}
		public static DN00PersonEnrollmentID valueOf(final String str) {
			return new DN00PersonEnrollmentID(str);
		}
		@Override
		public String toString() {
			return this.id;
		}
	    public static final Function<CharSequence,DN00PersonEnrollmentID> FROM_STRING_FUNC = str -> DN00PersonEnrollmentID.forId(str.toString());
	}
}
