package dena.api.data.model.ledger;

import dena.api.data.model.DN00StateWithDescriptionBase;
import lombok.experimental.Accessors;
import r01f.objectstreamer.annotations.MarshallType;

@MarshallType(as="administrativeLedgerEntryDirection")
@Accessors(prefix="_")
public class DN00AdministrativeLedgerEntryDirection
	 extends DN00StateWithDescriptionBase<DN00AdministrativeLedgerStateCode,
	 									  DN00AdministrativeLedgerEntryDirection>
  implements DN00IsAdministrativeLedgerDataObject {
	
	private static final long serialVersionUID = -1922457883290148471L;
/////////////////////////////////////////////////////////////////////////////////////////
//	CONSTRUCTOR & BUILDER
/////////////////////////////////////////////////////////////////////////////////////////
	public DN00AdministrativeLedgerEntryDirection() {
		// default no-args constructor
	}
	public DN00AdministrativeLedgerEntryDirection(final DN00AdministrativeLedgerStateCode code) {
		super(code);
	}
/////////////////////////////////////////////////////////////////////////////////////////
//	
/////////////////////////////////////////////////////////////////////////////////////////	
	public boolean isEntry() {
		return _stateCode != null 
			&& _stateCode.is(DN00AdministrativeLedgerStateCode.ENTRY);
	}
	public boolean isExit() {
		return _stateCode != null 
			&& _stateCode.is(DN00AdministrativeLedgerStateCode.EXIT);
	}
}
