package dena.api.data.model.administrativeservices;

import java.time.Instant;
import java.util.List;

import dena.api.data.model.DN00DENADataExchangedObjectBase;
import dena.api.data.model.DN00IsDENADataExchangedObject;
import dena.api.data.model.oids.DN00DataAdministrativeServicesIDs.DN00AdministrativeServiceProcedureRecordID;
import dena.api.data.model.oids.DN00DataAdministrativeServicesOIDs.DN00AdministrativeServiceProcedureRecordOID;
import dena.api.data.model.org.DN00HasParticipatingOrgUnits;
import dena.api.data.model.org.DN00OrgUnitReference;
import dena.api.data.model.org.DN00OrgUnitRole;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import r01f.facets.HasLangDependentDescription;
import r01f.locale.LanguageTexts;
import r01f.locale.LanguageTextsWrapper;
import r01f.objectstreamer.annotations.MarshallField;
import r01f.objectstreamer.annotations.MarshallField.MarshallFieldAsXml;
import r01f.objectstreamer.annotations.MarshallType;

@MarshallType(as = "administrativeServiceProcedureRecord")
@Accessors(prefix="_")
public class DN00AdmistrativeServiceProcedureRecord
  	 extends DN00DENADataExchangedObjectBase<DN00AdministrativeServiceProcedureRecordOID,DN00AdministrativeServiceProcedureRecordID,
  	 										 DN00AdmistrativeServiceProcedureRecord>
  implements DN00IsAdministrativeServiceDataObject,
  			 HasLangDependentDescription,
  			 DN00IsDENADataExchangedObject {	// it's a "main" DENA data object (data sent by the origin admin)
    	 
	 private static final long serialVersionUID = 6406250343316852787L;
/////////////////////////////////////////////////////////////////////////////////////////
//	FIELDS
/////////////////////////////////////////////////////////////////////////////////////////
////////// Service and procedure where this record belongs to
	/**
	 * The service where this record belongs to
	 */
	@MarshallField(as="service")
	@Getter @Setter protected DN00AdmistrativeService _service; 
	/**
	 * The procedure where this record belongs to
	 */
	@MarshallField(as="procedure")
	@Getter @Setter protected DN00AdministrativeServiceProcedure _procedure;	

////////// Dates
	/**
	 * The record creation date
	 */
	@MarshallField(as="createdAt",
				   whenXml=@MarshallFieldAsXml(attr=true))
	@Getter @Setter protected Instant _createdAt;	
	/**
	 * The last update	
	 */
	@MarshallField(as="lastUpdatedAt",
				   whenXml=@MarshallFieldAsXml(attr=true))
	@Getter @Setter protected Instant _lastUpdatedAt;
	/**
	 * Application submission date.
	 */
	@MarshallField(as="applicationDate",
			whenXml=@MarshallFieldAsXml(attr=true))
	@Getter @Setter protected Instant _applicationDate;

////////// RegNumber
	@MarshallField(as="regNumber")
	@Getter @Setter protected String _regNumber;
	
////////// State
	@MarshallField(as="state")
	@Getter @Setter protected DN00AdministrativeServiceProcedureRecordState _state;

////////// Interested
	@MarshallField(as="interested")
	@Getter @Setter protected DN00AdministrativeServiceInterested _interested;
	
////////// Description
	@MarshallField(as="descriptionByLanguage",escape=true)
	@Getter @Setter private LanguageTexts _descriptionByLanguage;
	
	@Getter private final transient LanguageTextsWrapper<DN00AdmistrativeServiceProcedureRecord> _description = LanguageTextsWrapper.atHasLangDependentDescriptionFacet(this);

/////////////////////////////////////////////////////////////////////////////////////////
//	ORG
/////////////////////////////////////////////////////////////////////////////////////////
////////// Issuer
	public DN00OrgUnitReference getOrgUnitWithRole(final DN00OrgUnitRole role) {
		// [1] - try to get the issuer org unit from the record state
		// [2] - try to get the issuer org unit from the procedure
		// [3] - try to get the issuer org unit from the service
		return DN00HasParticipatingOrgUnits.getOrgUnitWithRoleWithin(List.of(_procedure,_service),
																	 role);
	}
/////////////////////////////////////////////////////////////////////////////////////////
//	DISPLAY NAME
/////////////////////////////////////////////////////////////////////////////////////////	
	@Override
	public LanguageTexts getDisplayNameByLanguage() {
		// return the FIRST available display name (if any)
		//		1st: the record description
		//  	2nd: the procedure name
		//  	3rd: the service name
		return this.getDescriptionByLanguage() != null 
					? this.getService() != null ? this.getService().getNameByLanguage() 
												: null
					: this.getProcedure() != null ? this.getProcedure().getNameByLanguage() 
					: null;
	}
	public LanguageTexts getStateDescriptionByLanguage() {
		return this.getState() != null ? this.getState().getDescriptionByLanguage()
									   : null;
	}
}
