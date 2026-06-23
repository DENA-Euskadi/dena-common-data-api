package dena.api.data.model.register;

import dena.api.data.model.DN00StateWithDescriptionBase;
import lombok.experimental.Accessors;
import r01f.objectstreamer.annotations.MarshallType;

@MarshallType(as="administrativeOfficialRegisterRecordState")
@Accessors(prefix="_")
public class DN00AdministrativeOfficialRegisterRecordState
	 extends DN00StateWithDescriptionBase<DN00AdministrativeOfficialRegisterRecordStateCode>
  implements DN00IsAdministrativeOfficialRegisterDataObject {
	
	private static final long serialVersionUID = -768686177099305558L;
/////////////////////////////////////////////////////////////////////////////////////////
//	CONSTRUCTOR & BUILDER
/////////////////////////////////////////////////////////////////////////////////////////
	public DN00AdministrativeOfficialRegisterRecordState() {
		// default no-args constructor
	}
	public DN00AdministrativeOfficialRegisterRecordState(final DN00AdministrativeOfficialRegisterRecordStateCode code) {
		super(code);
	}
/////////////////////////////////////////////////////////////////////////////////////////
//	
/////////////////////////////////////////////////////////////////////////////////////////	
	public boolean isPresented() {
		return _stateCode != null 
			&& _stateCode.is(DN00AdministrativeOfficialRegisterRecordStateCode.PRESENTED);
	}
	public boolean isReceivedFromOtherOrgUnit() {
		return _stateCode != null 
			&& _stateCode.is(DN00AdministrativeOfficialRegisterRecordStateCode.RECEIVED_FROM_OTHER_ORG_UNIT);
	}
	public boolean isTransferedFromOtherOrgUnit() {
		return _stateCode != null 
			&& _stateCode.is(DN00AdministrativeOfficialRegisterRecordStateCode.TRANSFERRED_FROM_OTHER_ORG_UNIT);
	}
}
