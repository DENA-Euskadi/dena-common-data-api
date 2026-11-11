package dena.api.data.model.enrollment;

import dena.api.data.model.DN00StateWithDescriptionBase;
import lombok.experimental.Accessors;
import r01f.objectstreamer.annotations.MarshallType;

@MarshallType(as="personEnrollmentState")
@Accessors(prefix="_")
public class DN00PersonEnrollmentState
	 extends DN00StateWithDescriptionBase<DN00PersonEnrollmentStateCode,
	 									  DN00PersonEnrollmentState>
  implements DN00IsPersonEnrollmentDataObject {
	
	private static final long serialVersionUID = -221045398761203350L;
/////////////////////////////////////////////////////////////////////////////////////////
//	CONSTRUCTOR & BUILDER
/////////////////////////////////////////////////////////////////////////////////////////
	public DN00PersonEnrollmentState() {
		// default no-args constructor
	}
	public DN00PersonEnrollmentState(final DN00PersonEnrollmentStateCode code) {
		super(code);
	}
/////////////////////////////////////////////////////////////////////////////////////////
//	
/////////////////////////////////////////////////////////////////////////////////////////	
	public boolean isEnrolled() {
		return _stateCode != null 
			&& _stateCode.is(DN00PersonEnrollmentStateCode.ENROLLED);
	}
	public boolean isCancelled() {
		return _stateCode != null 
			&& _stateCode.is(DN00PersonEnrollmentStateCode.CANCELLED);
	}
}
