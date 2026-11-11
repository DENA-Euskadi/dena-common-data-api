package dena.api.data.model.enrollment.academic;

import dena.api.data.model.enrollment.DN00PersonEnrollmentBase;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import r01f.locale.HasLanguageTexts;
import r01f.locale.LanguageTexts;
import r01f.locale.LanguageTextsWrapper;
import r01f.objectstreamer.annotations.MarshallField;
import r01f.objectstreamer.annotations.MarshallField.MarshallFieldAsXml;
import r01f.objectstreamer.annotations.MarshallIgnore;
import r01f.objectstreamer.annotations.MarshallType;
import r01f.types.datetime.Year;

/**
 * A person enrollment (school enrollment) exchanged between the origin administration and DENA.
 *
 * Spanish "Matriculación".
 */
@MarshallType(as = "personAcademicEnrollment")
@Accessors(prefix = "_")
public class DN00PersonAcademicEnrollment
     extends DN00PersonEnrollmentBase<DN00PersonAcademicEnrollment> {	

    private static final long serialVersionUID = -3390145562018847700L;
///////////////////////////////////////////////////////////////////////////////
//       FIELDS
//////////////////////////////////////////////////////////////////////////////
////////// --- Academic year & level
    /**
     * Academic year
     */
    @MarshallField(as="academicYear",
                   whenXml=@MarshallFieldAsXml(attr=true))
    @Getter @Setter private Year _academicYear;
    /**
     * Academic level,
     */
    @MarshallField(as="levelByLanguage")
    @Getter @Setter private LanguageTexts _levelByLanguage;

    @MarshallIgnore
    @Getter private final transient LanguageTextsWrapper<DN00PersonAcademicEnrollment> _level = LanguageTextsWrapper.at(this)
	                                                                                                  	.wrap(new HasLanguageTexts() {
		                                                                                                            @Override
		                                                                                                            public LanguageTexts get() {
		                                                                                                                return _levelByLanguage;
		                                                                                                            }
		                                                                                                            @Override
		                                                                                                            public void set(final LanguageTexts langTexts) {
		                                                                                                                _levelByLanguage = langTexts;
		                                                                                                            }
	                                                                                                          });

/////////////////////////////////////////////////////////////////////////////////////////
//	DISPLAY NAME
/////////////////////////////////////////////////////////////////////////////////////////
    @Override
    public LanguageTexts getDisplayNameByLanguage() {
        // return the FIRST available display name (if any)
        //		1st: the title
        //		2nd: the level
        //		3rd: the institution name
        return super.getDisplayNameByLanguage() != null
                    ? super.getDisplayNameByLanguage()
                    : _levelByLanguage;
    }
}
