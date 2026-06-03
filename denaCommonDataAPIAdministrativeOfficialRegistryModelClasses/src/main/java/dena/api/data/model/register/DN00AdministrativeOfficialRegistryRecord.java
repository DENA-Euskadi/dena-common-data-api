package dena.api.data.model.register;

import java.time.Instant;

import dena.api.data.model.DN00DENADataExchangedObjectBase;
import dena.api.data.model.DN00IsDENADataExchangedObject;
import dena.api.data.model.administrativeservices.DN00AdmistrativeServiceProcedureRecord;
import dena.api.data.model.administrativeservices.DN00IsAdministrativeServiceProcedureRecordDependent;
import dena.api.data.model.oids.DN00DataAdministrativeServicesIDs.DN00AdministrativeOfficialRegistryRecordID;
import dena.api.data.model.oids.DN00DataAdministrativeServicesOIDs.DN00AdministrativeOfficialRegistryRecordOID;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import r01f.locale.HasLanguageTexts;
import r01f.locale.LanguageTexts;
import r01f.locale.LanguageTextsWrapper;
import r01f.objectstreamer.annotations.MarshallField;
import r01f.objectstreamer.annotations.MarshallField.MarshallDateFormat;
import r01f.objectstreamer.annotations.MarshallField.MarshallFieldAsXml;
import r01f.objectstreamer.annotations.MarshallIgnore;
import r01f.objectstreamer.annotations.MarshallType;

@MarshallType(as = "administrativeOfficialRegistryRecord")
@Accessors(prefix = "_")
public class DN00AdministrativeOfficialRegistryRecord
	 extends DN00DENADataExchangedObjectBase<DN00AdministrativeOfficialRegistryRecordOID,DN00AdministrativeOfficialRegistryRecordID,
										 	 DN00AdministrativeOfficialRegistryRecord>
  implements DN00IsAdministrativeOfficialRegistryDataObject,
  			 DN00IsAdministrativeServiceProcedureRecordDependent,	// administrative official registry records usually belongs to a procedure record
     		 DN00IsDENADataExchangedObject {

	         private static final long serialVersionUID = -3024441616157777455L;
///////////////////////////////////////////////////////////////////////////////
//       FIELDS
//////////////////////////////////////////////////////////////////////////////
////////// Service and procedure and record where this record belongs to
	/**
	 * The procedure record where this record belongs to
	 */
	@MarshallField(as="procedureRecord")
	@Getter @Setter protected DN00AdmistrativeServiceProcedureRecord _record;
	
////////// Date
    /**
     * Administrative register date - Date/time of register creation.
     */
    @MarshallField(as="registeredAt",dateFormat=@MarshallDateFormat(use= MarshallField.DateFormat.ISO8601),
    			   whenXml=@MarshallFieldAsXml(attr=true))
    @Getter @Setter private Instant _registeredAt;
    
////////// Description by language
    /**
     * Subject of the register record, by language
     */
    @MarshallField(as="subjectByLanguage")
    @Getter @Setter private LanguageTexts _subjectByLanguage;
    
    @MarshallIgnore
    @Getter private final LanguageTextsWrapper<DN00AdministrativeOfficialRegistryRecord> _subject = LanguageTextsWrapper.at(this)
    																									.wrap(new HasLanguageTexts() {
	    																										  	@Override
																													public LanguageTexts get() {
																														return _subjectByLanguage;
																													}
	    																										  	@Override
																													public void set(final LanguageTexts langTexts) {
	    																										  		_subjectByLanguage = langTexts;
	    																										  	}
																											  });
////////// State
    /**
     * Current state of the administrative file.
     */
    @MarshallField(as = "state")
    @Getter @Setter private DN00AdministrativeOfficialRegistryRecordState _state;
    
/////////////////////////////////////////////////////////////////////////////////////////
//	DISPLAY NAME
/////////////////////////////////////////////////////////////////////////////////////////
	@Override
	public LanguageTexts getDisplayNameByLanguage() {
		// return the FIRST available display name (if any)
		//		1st: the registry record subject
		//		2st: the record  description
		//  	3nd: the procedure name
		//  	4rd: the service name
		return _subjectByLanguage != null
					? _subjectByLanguage
					: _record != null 
							? _record.getDisplayNameByLanguage()
							: null;
	}

}