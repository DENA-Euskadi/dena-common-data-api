package dena.api.data.model.administrativeservices;

import dena.api.data.model.DN00StateWithDescriptionBase;
import lombok.experimental.Accessors;
import r01f.facets.HasLangDependentDescription;
import r01f.objectstreamer.annotations.MarshallType;

@MarshallType(as="administrativeServiceProcedureRecordState")
@Accessors(prefix="_")
public class DN00AdministrativeServiceProcedureRecordState 
	 extends DN00StateWithDescriptionBase<DN00AdministrativeServiceProcedureRecordStateCode,
	 									  DN00AdministrativeServiceProcedureRecordState>
  implements DN00IsAdministrativeServiceDataObject,
  			 HasLangDependentDescription{
	
	private static final long serialVersionUID = -665457438227142447L;
/////////////////////////////////////////////////////////////////////////////////////////
//	CONSTRUCTORS
/////////////////////////////////////////////////////////////////////////////////////////
	public DN00AdministrativeServiceProcedureRecordState() {
		// default no-args constructor
	}
	public DN00AdministrativeServiceProcedureRecordState(final DN00AdministrativeServiceProcedureRecordStateCode id) {
		super(id);
	}
/////////////////////////////////////////////////////////////////////////////////////////
//   CREATE
/////////////////////////////////////////////////////////////////////////////////////////	
	 public static  DN00AdministrativeServiceProcedureRecordState status(final DN00AdministrativeServiceProcedureRecordStateCode id){
		 return new  DN00AdministrativeServiceProcedureRecordState(id);
	 }
/////////////////////////////////////////////////////////////////////////////////////////
//	
/////////////////////////////////////////////////////////////////////////////////////////	
	public boolean isRegisteredAndPendingToBeOpened() {
		return _stateCode != null 
			&& _stateCode.is(DN00AdministrativeServiceProcedureRecordStateCode.REGISTERED_PENDING_TO_BE_OPENED);
	}
	public boolean isOpened() {
		return _stateCode != null 
			&& _stateCode.is(DN00AdministrativeServiceProcedureRecordStateCode.OPENED);
	}
	public boolean isInProgress() {
		return _stateCode != null 
			&& _stateCode.is(DN00AdministrativeServiceProcedureRecordStateCode.IN_PROGRESS);
	}
	public boolean isPendingInterestedPartyAction() {
		return _stateCode != null 
			&& _stateCode.is(DN00AdministrativeServiceProcedureRecordStateCode.WAITING_FOR_INTERESTED_PARTY_RESPONSE);
	}
	public boolean isPendingOtherOrgAction() {
		return _stateCode != null 
			&& _stateCode.is(DN00AdministrativeServiceProcedureRecordStateCode.WAITING_FOR_OTHER_ORG_WORK);
	}
	public boolean isClosed() {
		return _stateCode != null 
			&& _stateCode.is(DN00AdministrativeServiceProcedureRecordStateCode.CLOSED);
	}
}
