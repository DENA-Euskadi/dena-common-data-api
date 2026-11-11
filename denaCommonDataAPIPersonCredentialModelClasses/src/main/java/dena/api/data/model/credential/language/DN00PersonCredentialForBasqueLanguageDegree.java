package dena.api.data.model.credential.language;

import dena.api.data.model.credential.DN00PersonCredential;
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

/**
 * A culture degree / title ("Kultura: titulos") exchanged between the origin administration and DENA.
 *
 * It is a {@link DN00PersonCredential} (so it reuses licenseNumber, title, issueDate, expirationDate, state)
 * extended with the degree-specific information: the degree code (e.g. CEFR: B1, B2, C1...) and the
 * certifying entity (HABE, Hezkuntza...).
 */
@MarshallType(as = "personCredentialForBasqueLanguageDegree")
@Accessors(prefix = "_")
public class DN00PersonCredentialForBasqueLanguageDegree
	 extends DN00PersonCredential {

	private static final long serialVersionUID = -2290114874501230068L;
///////////////////////////////////////////////////////////////////////////////
//       FIELDS
//////////////////////////////////////////////////////////////////////////////
////////// Degree code
    /**
     * Degree code (e.g. CEFR code: B1, B2, C1...)
     */
    @MarshallField(as="CEFRTier",
    			   whenXml=@MarshallFieldAsXml(attr=true))
    @Getter @Setter private DN00LanguageDegreeCEFRTier _CEFRTier;

////////// Certifying entity by language
    /**
     * Entity that issues the degree (HABE, Hezkuntza...), by language
     */
    @MarshallField(as="certifyingEntityByLanguage")
    @Getter @Setter private LanguageTexts _certifyingEntityByLanguage;

    @MarshallIgnore
    @Getter private final transient LanguageTextsWrapper<DN00PersonCredentialForBasqueLanguageDegree> _certifyingEntity = LanguageTextsWrapper.at(this)
										    																			.wrap(new HasLanguageTexts() {
											    																				  	@Override
																																	public LanguageTexts get() {
																																		return _certifyingEntityByLanguage;
																																	}
											    																				  	@Override
																																	public void set(final LanguageTexts langTexts) {
											    																				  		_certifyingEntityByLanguage = langTexts;
											    																				  	}
																															  });
}
