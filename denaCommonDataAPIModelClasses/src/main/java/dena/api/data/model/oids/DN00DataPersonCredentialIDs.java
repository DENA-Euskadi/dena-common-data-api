package dena.api.data.model.oids;

import java.util.function.Function;

import dena.api.common.model.oids.data.DN00DataCommonDataIDs.DN00IsDENADataExchangedObjectID;
import dena.api.common.model.oids.data.DN00DataCommonDataIDs.DN00IsDENADataObjectID;
import dena.api.data.model.oids.DN00DataPersonCredentialOIDs.DN00PersonCredentialOID;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import r01f.annotations.Immutable;
import r01f.objectstreamer.annotations.MarshallType;

@NoArgsConstructor(access=AccessLevel.PRIVATE)
public abstract class DN00DataPersonCredentialIDs {
/////////////////////////////////////////////////////////////////////////////////////////
//	BASE INTERFACES
/////////////////////////////////////////////////////////////////////////////////////////
	public interface DN00IsPersonCredentialObjectID
		     extends DN00IsDENADataObjectID {
		// just extend
	}
/////////////////////////////////////////////////////////////////////////////////////////
//	PERSON CREDENTIAL (licences/cards: gazte txartela, fishing licences...)
/////////////////////////////////////////////////////////////////////////////////////////
	@MarshallType(as="personCredentialId")
	@Immutable
	public record DN00PersonCredentialID(String id)
	   implements DN00IsPersonCredentialObjectID,
				  DN00IsDENADataExchangedObjectID<DN00PersonCredentialOID> {

		public static DN00PersonCredentialID forId(final String id) {
			return new DN00PersonCredentialID(id);
		}
		public static DN00PersonCredentialID valueOf(final String str) {
			return new DN00PersonCredentialID(str);
		}
		@Override
		public String toString() {
			return this.id;
		}
	    public static final Function<CharSequence,DN00PersonCredentialID> FROM_STRING_FUNC = str -> DN00PersonCredentialID.forId(str.toString());
	}
}