package dena.api.data.model.oids;

import java.util.function.Function;

import dena.api.common.model.oids.data.DN00DataCommonDataIDs.DN00IsDENADataExchangedObjectID;
import dena.api.common.model.oids.data.DN00DataCommonDataIDs.DN00IsDENADataObjectID;
import dena.api.data.model.oids.DN00DataAdministrativePersonRegisterOIDs.DN00AdministrativePersonRegisterOID;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import r01f.annotations.Immutable;
import r01f.objectstreamer.annotations.MarshallType;

@NoArgsConstructor(access=AccessLevel.PRIVATE)
public abstract class DN00DataAdministrativePersonRegisterIDs {
/////////////////////////////////////////////////////////////////////////////////////////
//	BASE INTERFACES
/////////////////////////////////////////////////////////////////////////////////////////
	public interface DN00IsAdministrativePersonRegisterObjectID
		     extends DN00IsDENADataObjectID {
		// just extend
	}
/////////////////////////////////////////////////////////////////////////////////////////
//	ADMINISTRATIVE PERSON REGISTER
//	(spanish "registro de persona": prestacion sujeto a vivienda, ultimas voluntades...)
/////////////////////////////////////////////////////////////////////////////////////////
	@MarshallType(as="administrativePersonRegisterId")
	@Immutable
	public record DN00AdministrativePersonRegisterID(String id)
	   implements DN00IsAdministrativePersonRegisterObjectID,
				  DN00IsDENADataExchangedObjectID<DN00AdministrativePersonRegisterOID> {

		public static DN00AdministrativePersonRegisterID forId(final String id) {
			return new DN00AdministrativePersonRegisterID(id);
		}
		public static DN00AdministrativePersonRegisterID valueOf(final String str) {
			return new DN00AdministrativePersonRegisterID(str);
		}
		@Override
		public String toString() {
			return this.id;
		}
	    public static final Function<CharSequence,DN00AdministrativePersonRegisterID> FROM_STRING_FUNC = str -> DN00AdministrativePersonRegisterID.forId(str.toString());
	}
}
