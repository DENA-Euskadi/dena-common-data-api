package dena.api.data.model.credential;

import java.time.Instant;

import dena.api.data.model.DN00DENADataExchangedObjectBase;
import dena.api.data.model.DN00IsDENADataExchangedObject;
import dena.api.data.model.administrativeservices.DN00AdmistrativeServiceProcedureRecord;
import dena.api.data.model.administrativeservices.DN00IsAdministrativeServiceProcedureRecordDependent;
import dena.api.data.model.oids.DN00DataPersonCredentialIDs.DN00PersonCredentialID;
import dena.api.data.model.oids.DN00DataPersonCredentialOIDs.DN00PersonCredentialOID;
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

/**
 * A person credential 
 *
 * Used by data types like:
 * 		- gazte txartela
 * 		- fishing licences
 */
@MarshallType(as = "personCredential")
@Accessors(prefix = "_")
public class DN00PersonCredential
     extends DN00DENADataExchangedObjectBase<DN00PersonCredentialOID,DN00PersonCredentialID,
		DN00PersonCredential>
  implements DN00IsPersonCredentialDataObject,
             DN00IsAdministrativeServiceProcedureRecordDependent,
     		 DN00IsDENADataExchangedObject {	// it's a "main" DENA data object (data sent by the origin admin)

	         private static final long serialVersionUID = 8012396421770452311L;
///////////////////////////////////////////////////////////////////////////////
//       FIELDS
//////////////////////////////////////////////////////////////////////////////
//       NOTE: the license/card number (spanish "numero de carnet") is the object identifier
//             and is modeled by the typed _id inherited from DN00DENADataExchangedObjectBase
//             (DN00PersonCredentialID), following the canonical pattern of
//             DN00AdministrativeOfficialRegisterRecord.
//////////////////////////////////////////////////////////////////////////////

////////// --- Record (expediente) where this [administrative notice] belongs to (if any)
	/**
	 * Record (expediente) where this [administrative notice] belongs to (if any)
	 */
	@MarshallField(as="record")
	@Getter @Setter protected DN00AdmistrativeServiceProcedureRecord _record;
	         
////////// Title by language
    /**
     * Credential subject
     */
    @MarshallField(as="subjectByLanguage")
    @Getter @Setter private LanguageTexts _subjectByLanguage;

    @MarshallIgnore
    @Getter private final LanguageTextsWrapper<DN00PersonCredential> _subject = LanguageTextsWrapper.at(this)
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
////////// Dates
    /**
    * Issue date of the credential
     */
    @MarshallField(as="issuedAt",dateFormat=@MarshallDateFormat(use= MarshallField.DateFormat.ISO8601),
    			   whenXml=@MarshallFieldAsXml(attr=true))
    @Getter @Setter private Instant _issuedAt;
    /**
    * Expiration date of the credential
     */
    @MarshallField(as="expiresAt",dateFormat=@MarshallDateFormat(use= MarshallField.DateFormat.ISO8601),
    			   whenXml=@MarshallFieldAsXml(attr=true))
    @Getter @Setter private Instant _expiresAt;

////////// State
    /**
    * Current state of the credential (valid / expired)
     */
    @MarshallField(as = "state")
    @Getter @Setter private DN00PersonCredentialState _state;

/////////////////////////////////////////////////////////////////////////////////////////
//	DISPLAY NAME
/////////////////////////////////////////////////////////////////////////////////////////
	@Override
	public LanguageTexts getDisplayNameByLanguage() {
		// return the pass title (if any)
		return _subjectByLanguage;
	}
}
