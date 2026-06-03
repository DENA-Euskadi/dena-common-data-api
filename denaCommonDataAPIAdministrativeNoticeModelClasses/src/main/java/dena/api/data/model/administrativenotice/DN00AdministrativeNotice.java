package dena.api.data.model.administrativenotice;

import java.time.Instant;

import dena.api.data.model.DN00DENADataExchangedObjectBase;
import dena.api.data.model.DN00IsDENADataExchangedObject;
import dena.api.data.model.administrativeservices.DN00AdmistrativeServiceProcedureRecord;
import dena.api.data.model.administrativeservices.DN00IsAdministrativeServiceProcedureRecordDependent;
import dena.api.data.model.oids.DN00DataAdministrativeServicesIDs.DN00AdministrativeNoticeID;
import dena.api.data.model.oids.DN00DataAdministrativeServicesOIDs.DN00AdministrativeNoticeOID;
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

@MarshallType(as = "administrativeNotice")
@Accessors(prefix = "_")
public class DN00AdministrativeNotice
 	 extends DN00DENADataExchangedObjectBase<DN00AdministrativeNoticeOID,DN00AdministrativeNoticeID,
 										     DN00AdministrativeNotice>
  implements DN00IsAdministrativeNoticeDataObject,
  			 DN00IsAdministrativeServiceProcedureRecordDependent,	// administrative notices usually belongs to a procedure record
     		 DN00IsDENADataExchangedObject {

	private static final long serialVersionUID = -3024441616157777455L;
///////////////////////////////////////////////////////////////////////////////
//	FIELDS
//////////////////////////////////////////////////////////////////////////////
////////// Service and procedure and record where this record belongs to
	/**
	 * The procedure record where this record belongs to
	 */
	@MarshallField(as="procedureRecord")
	@Getter @Setter protected DN00AdmistrativeServiceProcedureRecord _record;
	
////////// Type
	/**
	 * The type of the notice
	 */
	@MarshallField(as="type")
	@Getter @Setter private DN00AdministrativeNoticeType _type;
	
////////// Dates
    /**
     * Date when the notice was issued
     */
    @MarshallField(as="issuedAt",dateFormat=@MarshallDateFormat(use= MarshallField.DateFormat.ISO8601),
    			   whenXml=@MarshallFieldAsXml(attr=true))
    @Getter @Setter private Instant _issuedAt;
    /**
     * Date when the notice was readed (acknowledged or rejected) by the recipient
     */
    @MarshallField(as="readedAt",dateFormat=@MarshallDateFormat(use= MarshallField.DateFormat.ISO8601),
    			   whenXml=@MarshallFieldAsXml(attr=true))
    @Getter @Setter private Instant _readedAt;
    
////////// State
    /**
     * The state of the notice
     */
    @MarshallField(as="state",
    			   whenXml=@MarshallFieldAsXml(attr=true))
    @Getter @Setter private DN00AdministrativeNoticeStateCode _state;
    
////////// Description by language
    /**
     * Description - Subject or description of the procedure.
     */
    @MarshallField(as="actSubjectByLanguage")
    @Getter @Setter private LanguageTexts _actSubjectByLanguage;
	@MarshallIgnore
    @Getter private final LanguageTextsWrapper<DN00AdministrativeNotice> _actSubject = LanguageTextsWrapper.at(this)
																							 .wrap(new HasLanguageTexts() {
																										@Override
																										public LanguageTexts get() {
																											return _actSubjectByLanguage;
																										}
																										@Override
																										public void set(final LanguageTexts langTexts) {
																											_actSubjectByLanguage = langTexts;
																										}
																							 		});
/////////////////////////////////////////////////////////////////////////////////////////
//	DISPLAY NAME
/////////////////////////////////////////////////////////////////////////////////////////
	@Override
	public LanguageTexts getDisplayNameByLanguage() {
		// return the FIRST available display name (if any)
		//		1st: the notified act subject
		//		2st: the record description
		//  	3nd: the procedure name
		//  	4rd: the service name
		return _actSubjectByLanguage != null
					? _actSubjectByLanguage
					: _record != null 
							? _record.getDisplayNameByLanguage()
							: null;
	}
}