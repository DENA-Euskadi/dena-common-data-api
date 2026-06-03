package dena.api.data.model.administrativeservices;

import dena.api.data.model.org.DN00OrgUnitReference;
import dena.api.data.model.org.DN00OrgUnitRole;

/**
 * Objects that depends on a procedure record 
 * 		- payments
 * 		- official registry records
 * 		- administrative notices
 * 		- etc
 */
public interface DN00IsAdministrativeServiceProcedureRecordDependent {
/////////////////////////////////////////////////////////////////////////////////////////
//	
/////////////////////////////////////////////////////////////////////////////////////////	
	public DN00AdmistrativeServiceProcedureRecord getRecord();
/////////////////////////////////////////////////////////////////////////////////////////
//	SERVICE AND PROCEDURE
/////////////////////////////////////////////////////////////////////////////////////////
	public default DN00AdmistrativeService getService() {
		return this.getRecord() != null ? this.getRecord().getService()
									    : null;
	}
	public default DN00AdministrativeServiceProcedure getProcedure() {
		return this.getRecord() != null ? this.getRecord().getProcedure()
									    : null;
	}
/////////////////////////////////////////////////////////////////////////////////////////
//	ORG
/////////////////////////////////////////////////////////////////////////////////////////
	public default DN00OrgUnitReference getOrgUnitWithRole(final DN00OrgUnitRole role) {
		return this.getRecord() != null ? this.getRecord().getOrgUnitWithRole(role)
							   		    : null;
	}
}
