package dena.api.data.model.enrollment;

import java.time.Instant;
import java.time.LocalDateTime;

import dena.api.data.model.DN00DENADataExchangedObjectBase;
import dena.api.data.model.DN00IsDENADataExchangedObject;
import dena.api.data.model.oids.DN00DataPersonEnrollmentIDs.DN00PersonEnrollmentID;
import dena.api.data.model.oids.DN00DataPersonEnrollmentOIDs.DN00PersonEnrollmentOID;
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
import r01f.types.Range;

/**
 * Generic person enrollment exchanged between the origin administration and DENA.
 * Can be used directly or extended with enrollment-specific fields.
 *
 * Spanish "Matriculación".
 */
@MarshallType(as = "personEnrollment")
@Accessors(prefix = "_")
public class DN00PersonEnrollmentBase<SELF_TYPE extends DN00PersonEnrollmentBase<SELF_TYPE>>
     		  extends DN00DENADataExchangedObjectBase<DN00PersonEnrollmentOID,DN00PersonEnrollmentID,
                                             		  SELF_TYPE>
           implements DN00IsPersonEnrollmentDataObject,
             		  DN00IsDENADataExchangedObject {	// it's a "main" DENA data object (data sent by the origin admin)


    private static final long serialVersionUID = 3798396193731545347L;

///////////////////////////////////////////////////////////////////////////////
//  FIELDS
//////////////////////////////////////////////////////////////////////////////
////////// --- Registration date
    /**
     * Enrollment / registration date
     */
    @MarshallField(as="registeredAt",dateFormat=@MarshallDateFormat(use= MarshallField.DateFormat.ISO8601),
                   whenXml=@MarshallFieldAsXml(attr=true))
    @Getter @Setter protected Instant _registeredAt;
    
////////// --- enrollment date range
    /**
     * The enrollment date range (start and end date of the enrollment)
     */
    @MarshallField(as="enrollmentDateRange",dateFormat=@MarshallDateFormat(use= MarshallField.DateFormat.ISO8601),
				   whenXml=@MarshallFieldAsXml(attr=true))
    @Getter @Setter protected Range<LocalDateTime> _enrollmentDateRange;
    
////////// subject by language
    /**
     * Course, by language
     */
    @MarshallField(as="subjectByLanguage")
    @Getter @Setter protected LanguageTexts _subjectByLanguage;

	@MarshallIgnore @SuppressWarnings("unchecked")
    @Getter protected final transient LanguageTextsWrapper<SELF_TYPE> _subject = LanguageTextsWrapper.at((SELF_TYPE)this)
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
////////// --- Institution name by language
    /**
     * Institution name, by language
     */
    @MarshallField(as="institutionNameByLanguage")
    @Getter @Setter protected LanguageTexts _institutionNameByLanguage;

    @SuppressWarnings("unchecked")
	@MarshallIgnore
    @Getter protected final transient LanguageTextsWrapper<SELF_TYPE> _institutionName = LanguageTextsWrapper.at((SELF_TYPE)this)
                                                                                            .wrap(new HasLanguageTexts() {
                                                                                                       @Override
                                                                                                       public LanguageTexts get() {
                                                                                                           return _institutionNameByLanguage;
                                                                                                       }
                                                                                                       @Override
                                                                                                       public void set(final LanguageTexts langTexts) {
                                                                                                           _institutionNameByLanguage = langTexts;
                                                                                                       }
                                                                                                   });
////////// --- State
    /**
     * Current state of the enrollment
     */
    @MarshallField(as = "state")
    @Getter @Setter private DN00PersonEnrollmentState _state;
    
//////////--- Ownership
	/**
	* Ownership of enrollment ( self or legal when the enrollment is about children f.e ) 
	*/
	@MarshallField(as = "ownership")
	@Getter @Setter private DN00PersonEnrollmentOwnership _ownership;
    
/////////////////////////////////////////////////////////////////////////////////////////
//	DISPLAY NAME
/////////////////////////////////////////////////////////////////////////////////////////
    @Override
    public LanguageTexts getDisplayNameByLanguage() {
        // return the FIRST available display name (if any)
        //		1st: the title
        //		2nd: the level
        //		3rd: the institution name
        return _subjectByLanguage != null
                    ? _subjectByLanguage
                    : _institutionNameByLanguage;
    }
}
