package dena.api.data.model.persondata;

import dena.api.data.model.oids.DN00DataPersonDataIDs.DN00PersonDataCountryID;
import dena.api.data.model.oids.DN00DataPersonDataIDs.DN00PersonDataProvinceID;
import dena.api.data.model.oids.DN00DataPersonDataIDs.DN00PersonDataMunicipalityID;
import dena.api.data.model.oids.DN00DataPersonDataIDs.DN00PersonDataLocalityID;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import r01f.locale.HasLanguageTexts;
import r01f.locale.LanguageTexts;
import r01f.locale.LanguageTextsWrapper;
import r01f.objectstreamer.annotations.MarshallField;
import r01f.objectstreamer.annotations.MarshallIgnore;
import r01f.objectstreamer.annotations.MarshallType;

/**
 * Represents the primary address,
 * according to the DENA semantic model.
 */
@Accessors(prefix = "_")
@MarshallType(as = "mainAddress")
public class DN00Address
  implements DN00IsPersonDataObject {

    private static final long serialVersionUID = -5905705345580340713L;

//////////////////////////////////////////////////////////////////////////////
//    FIELDS
//////////////////////////////////////////////////////////////////////////////

    /**
     * Description of the address.
     */
    @MarshallField(as = "addressDescription")
    @Getter @Setter private LanguageTexts _addressDescriptionByLanguage;
    @MarshallIgnore
    @Getter private final LanguageTextsWrapper<DN00Address> _addressDescription = LanguageTextsWrapper.at(this)
                                                                                    .wrap(new HasLanguageTexts() {
                                                                                        @Override
                                                                                        public void set(final LanguageTexts langText) {
                                                                                            _addressDescriptionByLanguage = langText;
                                                                                        }
                                                                                        @Override
                                                                                        public LanguageTexts get() {
                                                                                            return _addressDescriptionByLanguage;
                                                                                        }
                                                                                    });

    /**
     * NORA code identifying the country.
     */
    @MarshallField(as = "countryNoraCode")
    @Getter @Setter private DN00PersonDataCountryID _countryNoraCode;

    /**
     * Country description.
     */
    @MarshallField(as = "countryDesc")
    @Getter @Setter private LanguageTexts _countryDescByLanguage;
    @MarshallIgnore
    @Getter private final LanguageTextsWrapper<DN00Address> _countryDesc = LanguageTextsWrapper.at(this)
                                                                            .wrap(new HasLanguageTexts() {
                                                                                @Override
                                                                                public void set(final LanguageTexts langText) {
                                                                                    _countryDescByLanguage = langText;
                                                                                }
                                                                                @Override
                                                                                public LanguageTexts get() {
                                                                                    return _countryDescByLanguage;
                                                                                }
                                                                            });

    /**
     * NORA code identifying the province.
     */
    @MarshallField(as = "provinceNoraCode")
    @Getter @Setter private DN00PersonDataProvinceID _provinceNoraCode;

    /**
     * Province description.
     */
    @MarshallField(as = "provinceDesc")
    @Getter @Setter private LanguageTexts _provinceDescByLanguage;
    @MarshallIgnore
    @Getter private final LanguageTextsWrapper<DN00Address> _provinceDesc = LanguageTextsWrapper.at(this)
                                                                             .wrap(new HasLanguageTexts() {
                                                                                 @Override
                                                                                 public void set(final LanguageTexts langText) {
                                                                                     _provinceDescByLanguage = langText;
                                                                                 }
                                                                                 @Override
                                                                                 public LanguageTexts get() {
                                                                                     return _provinceDescByLanguage;
                                                                                 }
                                                                             });

    /**
     * NORA code identifying the municipality.
     */
    @MarshallField(as = "municipalityNoraCode")
    @Getter @Setter private DN00PersonDataMunicipalityID _municipalityNoraCode;

    /**
     * Municipality description.
     */
    @MarshallField(as = "municipalityDesc")
    @Getter @Setter private LanguageTexts _municipalityDescByLanguage;
    @MarshallIgnore
    @Getter private final LanguageTextsWrapper<DN00Address> _municipalityDesc = LanguageTextsWrapper.at(this)
                                                                                 .wrap(new HasLanguageTexts() {
                                                                                     @Override
                                                                                     public void set(final LanguageTexts langText) {
                                                                                         _municipalityDescByLanguage = langText;
                                                                                     }
                                                                                     @Override
                                                                                     public LanguageTexts get() {
                                                                                         return _municipalityDescByLanguage;
                                                                                     }
                                                                                 });

    /**
     * NORA code identifying the locality.
     */
    @MarshallField(as = "localityNoraCode")
    @Getter @Setter private DN00PersonDataLocalityID _localityNoraCode;

    /**
     * Locality description.
     */
    @MarshallField(as = "localityDesc")
    @Getter @Setter private LanguageTexts _localityDescByLanguage;
    @MarshallIgnore
    @Getter private final LanguageTextsWrapper<DN00Address> _localityDesc = LanguageTextsWrapper.at(this)
                                                                             .wrap(new HasLanguageTexts() {
                                                                                 @Override
                                                                                 public void set(final LanguageTexts langText) {
                                                                                     _localityDescByLanguage = langText;
                                                                                 }
                                                                                 @Override
                                                                                 public LanguageTexts get() {
                                                                                     return _localityDescByLanguage;
                                                                                 }
                                                                             });

    /**
     * Full postal address.
     */
    @MarshallField(as = "address")
    @Getter @Setter private String _address;

    /**
     * Postal code.
     */
    @MarshallField(as = "postalCode")
    @Getter @Setter private String _postalCode;


}