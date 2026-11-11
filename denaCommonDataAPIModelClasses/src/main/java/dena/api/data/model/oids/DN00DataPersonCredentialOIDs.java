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
public abstract class DN00DataPersonCredentialOIDs {
/////////////////////////////////////////////////////////////////////////////////////////
//	BASE INTERFACES
/////////////////////////////////////////////////////////////////////////////////////////
	public interface DN00IsPersonCredentialObjectOID
		     extends DN00IsDENADataObjectOID {
		// just extend
	}
/////////////////////////////////////////////////////////////////////////////////////////
//	PERSON CREDENTIAL (licences/cards: gazte txartela, fishing licences...)
/////////////////////////////////////////////////////////////////////////////////////////
	@MarshallType(as="personCredentialOid")
	@Immutable
	public record DN00PersonCredentialOID(@Getter String id)
	   implements DN00IsPersonCredentialObjectOID,
				  DN00IsDENADataExchangedObjectOID {

		public static DN00PersonCredentialOID forId(final String id) {
			return new DN00PersonCredentialOID(id);
		}
		public static DN00PersonCredentialOID valueOf(final String str) {
			return new DN00PersonCredentialOID(str);
		}
		@Override
		public String toString() {
			return this.id;
		}
	    public static final Function<CharSequence,DN00PersonCredentialOID> FROM_STRING_FUNC = str -> DN00PersonCredentialOID.forId(str.toString());
	}
}