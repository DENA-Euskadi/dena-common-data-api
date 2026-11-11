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
public abstract class DN00DataAdministrativePersonRegisterOIDs {
/////////////////////////////////////////////////////////////////////////////////////////
//	BASE INTERFACES
/////////////////////////////////////////////////////////////////////////////////////////
	public interface DN00IsAdministrativePersonRegisterObjectOID
		     extends DN00IsDENADataObjectOID {
		// just extend
	}
/////////////////////////////////////////////////////////////////////////////////////////
//	ADMINISTRATIVE PERSON REGISTER
//	(spanish "registro de persona": prestacion sujeto a vivienda, ultimas voluntades...)
/////////////////////////////////////////////////////////////////////////////////////////
	@MarshallType(as="administrativePersonRegisterOid")
	@Immutable
	public record DN00AdministrativePersonRegisterOID(@Getter String id)
	   implements DN00IsAdministrativePersonRegisterObjectOID,
				  DN00IsDENADataExchangedObjectOID {

		public static DN00AdministrativePersonRegisterOID forId(final String id) {
			return new DN00AdministrativePersonRegisterOID(id);
		}
		public static DN00AdministrativePersonRegisterOID valueOf(final String str) {
			return new DN00AdministrativePersonRegisterOID(str);
		}
		@Override
		public String toString() {
			return this.id;
		}
	    public static final Function<CharSequence,DN00AdministrativePersonRegisterOID> FROM_STRING_FUNC = str -> DN00AdministrativePersonRegisterOID.forId(str.toString());
	}
}
