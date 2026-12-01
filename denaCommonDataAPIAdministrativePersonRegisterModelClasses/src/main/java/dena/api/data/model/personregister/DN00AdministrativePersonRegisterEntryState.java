package dena.api.data.model.personregister;

import dena.api.data.model.DN00StateWithDescriptionBase;
import lombok.experimental.Accessors;
import r01f.locale.LanguageTexts;
import r01f.objectstreamer.annotations.MarshallType;

@MarshallType(as="administrativePersonRegisterEntryState")
@Accessors(prefix="_")
public class DN00AdministrativePersonRegisterEntryState
	 extends DN00StateWithDescriptionBase<DN00AdministrativePersonRegisterStateCode,
	 									  DN00AdministrativePersonRegisterEntryState>
  implements DN00IsAdministrativePersonRegisterDataObject {
	
	private static final long serialVersionUID = 3865182290711945560L;
/////////////////////////////////////////////////////////////////////////////////////////
//	CONSTRUCTOR & BUILDER
/////////////////////////////////////////////////////////////////////////////////////////
	public DN00AdministrativePersonRegisterEntryState() {
		// default no-args constructor
	}
	public DN00AdministrativePersonRegisterEntryState(final DN00AdministrativePersonRegisterStateCode code) {
		super(code);
	}
	public DN00AdministrativePersonRegisterEntryState(final DN00AdministrativePersonRegisterStateCode code,
													  final LanguageTexts texts) {
		super(code, texts);
	}
/////////////////////////////////////////////////////////////////////////////////////////
//	
/////////////////////////////////////////////////////////////////////////////////////////	
	public boolean isRegistered() {
		return _stateCode != null 
			&& _stateCode.is(DN00AdministrativePersonRegisterStateCode.REGISTERED);
	}
	public boolean isActive() {
		return _stateCode != null 
			&& _stateCode.is(DN00AdministrativePersonRegisterStateCode.ACTIVE);
	}
	public boolean isExpired() {
		return _stateCode != null 
			&& _stateCode.is(DN00AdministrativePersonRegisterStateCode.EXPIRED);
	}
	public boolean isCancelled() {
		return _stateCode != null 
			&& _stateCode.is(DN00AdministrativePersonRegisterStateCode.CANCELLED);
	}
}
