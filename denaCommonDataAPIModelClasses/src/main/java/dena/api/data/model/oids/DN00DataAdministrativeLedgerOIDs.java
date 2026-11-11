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
public abstract class DN00DataAdministrativeLedgerOIDs {
/////////////////////////////////////////////////////////////////////////////////////////
//	BASE INTERFACES
/////////////////////////////////////////////////////////////////////////////////////////
	public interface DN00IsAdministrativeLedgerObjectOID
		     extends DN00IsDENADataObjectOID {
		// just extend
	}
/////////////////////////////////////////////////////////////////////////////////////////
//	ADMINISTRATIVE LEDGER (spanish "registro de entradas/salidas")
/////////////////////////////////////////////////////////////////////////////////////////
	@MarshallType(as="administrativeLedgerOid")
	@Immutable
	public record DN00AdministrativeLedgerOID(@Getter String id)
	   implements DN00IsAdministrativeLedgerObjectOID,
				  DN00IsDENADataExchangedObjectOID {

		public static DN00AdministrativeLedgerOID forId(final String id) {
			return new DN00AdministrativeLedgerOID(id);
		}
		public static DN00AdministrativeLedgerOID valueOf(final String str) {
			return new DN00AdministrativeLedgerOID(str);
		}
		@Override
		public String toString() {
			return this.id;
		}
	    public static final Function<CharSequence,DN00AdministrativeLedgerOID> FROM_STRING_FUNC = str -> DN00AdministrativeLedgerOID.forId(str.toString());
	}
}
