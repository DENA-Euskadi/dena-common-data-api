package dena.api.data.model.register;

import dena.api.data.model.DN00StateWithDescriptionBase;
import lombok.experimental.Accessors;
import r01f.objectstreamer.annotations.MarshallType;

@MarshallType(as="administrativeOfficialRegistryRecordState")
@Accessors(prefix="_")
public class DN00AdministrativeOfficialRegistryRecordState 
	 extends DN00StateWithDescriptionBase<DN00AdministrativeOfficialRegistryRecordStateCode>
  implements DN00IsAdministrativeOfficialRegistryDataObject {
	
	private static final long serialVersionUID = -768686177099305558L;
/////////////////////////////////////////////////////////////////////////////////////////
//	CONSTRUCTOR & BUILDER
/////////////////////////////////////////////////////////////////////////////////////////
	public DN00AdministrativeOfficialRegistryRecordState() {
		// default no-args constructor
	}
	public DN00AdministrativeOfficialRegistryRecordState(final DN00AdministrativeOfficialRegistryRecordStateCode code) {
		super(code);
	}
/////////////////////////////////////////////////////////////////////////////////////////
//	
/////////////////////////////////////////////////////////////////////////////////////////	
	public boolean isPresented() {
		return _stateCode != null 
			&& _stateCode.is(DN00AdministrativeOfficialRegistryRecordStateCode.PRESENTED);
	}
	public boolean isReceivedFromOtherOrgUnit() {
		return _stateCode != null 
			&& _stateCode.is(DN00AdministrativeOfficialRegistryRecordStateCode.RECEIVED_FROM_OTHER_ORG_UNIT);
	}
	public boolean isTransferedFromOtherOrgUnit() {
		return _stateCode != null 
			&& _stateCode.is(DN00AdministrativeOfficialRegistryRecordStateCode.TRANSFERRED_FROM_OTHER_ORG_UNIT);
	}
}
