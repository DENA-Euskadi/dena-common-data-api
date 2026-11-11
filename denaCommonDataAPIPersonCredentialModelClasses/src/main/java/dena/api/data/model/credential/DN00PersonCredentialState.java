package dena.api.data.model.credential;

import dena.api.data.model.DN00StateWithDescriptionBase;
import lombok.experimental.Accessors;
import r01f.objectstreamer.annotations.MarshallType;

@MarshallType(as="personCredentialState")
@Accessors(prefix="_")
public class DN00PersonCredentialState
	 extends DN00StateWithDescriptionBase<DN00PersonCredentialStateCode,
	 									  DN00PersonCredentialState>
  implements DN00IsPersonCredentialDataObject {
	
	private static final long serialVersionUID = -4120771994839126628L;
/////////////////////////////////////////////////////////////////////////////////////////
//	CONSTRUCTOR & BUILDER
/////////////////////////////////////////////////////////////////////////////////////////
	public DN00PersonCredentialState() {
		// default no-args constructor
	}
	public DN00PersonCredentialState(final DN00PersonCredentialStateCode code) {
		super(code);
	}
/////////////////////////////////////////////////////////////////////////////////////////
//	
/////////////////////////////////////////////////////////////////////////////////////////	
	public boolean isValid() {
		return _stateCode != null 
			&& _stateCode.is(DN00PersonCredentialStateCode.VALID);
	}
	public boolean isExpired() {
		return _stateCode != null 
			&& _stateCode.is(DN00PersonCredentialStateCode.EXPIRED);
	}
}
