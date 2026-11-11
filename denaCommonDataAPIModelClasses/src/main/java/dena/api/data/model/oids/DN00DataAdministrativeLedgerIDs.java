package dena.api.data.model.oids;

import java.util.function.Function;

import dena.api.common.model.oids.data.DN00DataCommonDataIDs.DN00IsDENADataExchangedObjectID;
import dena.api.common.model.oids.data.DN00DataCommonDataIDs.DN00IsDENADataObjectID;
import dena.api.data.model.oids.DN00DataAdministrativeLedgerOIDs.DN00AdministrativeLedgerOID;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import r01f.annotations.Immutable;
import r01f.objectstreamer.annotations.MarshallType;

@NoArgsConstructor(access=AccessLevel.PRIVATE)
public abstract class DN00DataAdministrativeLedgerIDs {
/////////////////////////////////////////////////////////////////////////////////////////
//	BASE INTERFACES
/////////////////////////////////////////////////////////////////////////////////////////
	public interface DN00IsAdministrativeLedgerObjectID
		     extends DN00IsDENADataObjectID {
		// just extend
	}
/////////////////////////////////////////////////////////////////////////////////////////
//	ADMINISTRATIVE LEDGER (spanish "registro de entradas/salidas")
/////////////////////////////////////////////////////////////////////////////////////////
	@MarshallType(as="administrativeLedgerId")
	@Immutable
	public record DN00AdministrativeLedgerID(String id)
	   implements DN00IsAdministrativeLedgerObjectID,
				  DN00IsDENADataExchangedObjectID<DN00AdministrativeLedgerOID> {

		public static DN00AdministrativeLedgerID forId(final String id) {
			return new DN00AdministrativeLedgerID(id);
		}
		public static DN00AdministrativeLedgerID valueOf(final String str) {
			return new DN00AdministrativeLedgerID(str);
		}
		@Override
		public String toString() {
			return this.id;
		}
	    public static final Function<CharSequence,DN00AdministrativeLedgerID> FROM_STRING_FUNC = str -> DN00AdministrativeLedgerID.forId(str.toString());
	}
}
