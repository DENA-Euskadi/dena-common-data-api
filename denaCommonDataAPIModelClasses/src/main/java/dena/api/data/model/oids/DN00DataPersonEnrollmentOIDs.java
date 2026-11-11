package dena.api.data.model.oids;

import java.util.function.Function;

import dena.api.common.model.oids.data.DN00DataCommonDataOIDs.DN00IsDENADataExchangedObjectOID;
import dena.api.common.model.oids.data.DN00DataCommonDataOIDs.DN00IsDENADataObjectOID;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import r01f.annotations.Immutable;
import r01f.objectstreamer.annotations.MarshallType;

@NoArgsConstructor(access=AccessLevel.PRIVATE)
public abstract class DN00DataPersonEnrollmentOIDs {
/////////////////////////////////////////////////////////////////////////////////////////
//	BASE INTERFACES
/////////////////////////////////////////////////////////////////////////////////////////
	public interface DN00IsPersonEnrollmentObjectOID
		     extends DN00IsDENADataObjectOID {
		// just extend
	}
/////////////////////////////////////////////////////////////////////////////////////////
//	PERSON ENROLLMENT (spanish "matriculacion")
/////////////////////////////////////////////////////////////////////////////////////////
	@MarshallType(as="personEnrollmentOid")
	@Immutable
	public record DN00PersonEnrollmentOID(@Getter String id)
	   implements DN00IsPersonEnrollmentObjectOID,
				  DN00IsDENADataExchangedObjectOID {

		public static DN00PersonEnrollmentOID forId(final String id) {
			return new DN00PersonEnrollmentOID(id);
		}
		public static DN00PersonEnrollmentOID valueOf(final String str) {
			return new DN00PersonEnrollmentOID(str);
		}
		@Override
		public String toString() {
			return this.id;
		}
	    public static final Function<CharSequence,DN00PersonEnrollmentOID> FROM_STRING_FUNC = str -> DN00PersonEnrollmentOID.forId(str.toString());
	}
}
