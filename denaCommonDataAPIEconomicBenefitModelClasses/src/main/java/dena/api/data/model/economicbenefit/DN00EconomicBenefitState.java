package dena.api.data.model.economicbenefit;

import dena.api.data.model.DN00StateWithDescriptionBase;
import lombok.experimental.Accessors;
import r01f.objectstreamer.annotations.MarshallType;

@MarshallType(as="economicBenefitState")
@Accessors(prefix="_")
public class DN00EconomicBenefitState
	 extends DN00StateWithDescriptionBase<DN00EconomicBenefitStateCode,
	 									  DN00EconomicBenefitState>
  implements DN00IsEconomicBenefitDataObject {
	
	private static final long serialVersionUID = 5593121765498012270L;
/////////////////////////////////////////////////////////////////////////////////////////
//	CONSTRUCTOR & BUILDER
/////////////////////////////////////////////////////////////////////////////////////////
	public DN00EconomicBenefitState() {
		// default no-args constructor
	}
	public DN00EconomicBenefitState(final DN00EconomicBenefitStateCode code) {
		super(code);
	}
/////////////////////////////////////////////////////////////////////////////////////////
//	
/////////////////////////////////////////////////////////////////////////////////////////	
	public boolean isRequested() {
		return _stateCode != null 
			&& _stateCode.is(DN00EconomicBenefitStateCode.REQUESTED);
	}
	public boolean isGranted() {
		return _stateCode != null 
			&& _stateCode.is(DN00EconomicBenefitStateCode.GRANTED);
	}
	public boolean isPaid() {
		return _stateCode != null 
			&& _stateCode.is(DN00EconomicBenefitStateCode.PAID);
	}
	public boolean isRejected() {
		return _stateCode != null 
			&& _stateCode.is(DN00EconomicBenefitStateCode.REJECTED);
	}
}
