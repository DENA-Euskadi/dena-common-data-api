package dena.api.data.model.schedule;

import dena.api.data.model.oids.DN00DataScheduleIDs.DN00ScheduleItemGeoAdminAreaLevel1ID;
import dena.api.data.model.oids.DN00DataScheduleIDs.DN00ScheduleItemGeoAdminAreaLevel3ID;
import dena.api.data.model.oids.DN00DataScheduleIDs.DN00ScheduleItemGeoCountryID;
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
import r01f.types.contact.ZipCode;

@MarshallType(as="scheduleItemLocation")
@Accessors(prefix="_")
public class DN00ScheduleItemLocation 
  implements DN00IsScheduleDataObject {
	
	private static final long serialVersionUID = -4128001622047412905L;
/////////////////////////////////////////////////////////////////////////////////////////
//	FIELDS
/////////////////////////////////////////////////////////////////////////////////////////
	/**
	 * Country 
	 */
	@MarshallField(as="country")
	@Getter @Setter private DN00ScheduleItemLocationItem<DN00ScheduleItemGeoCountryID> _country;
	/**
	 * Territory
	 */
	@MarshallField(as="administrativeAreaLevel1")
	@Getter @Setter private DN00ScheduleItemLocationItem<DN00ScheduleItemGeoAdminAreaLevel1ID> _administrativeAreaLevel1;
	/**
	 * municipality
	 */
	@MarshallField(as="administrativeAreaLevel3",
				   whenXml=@MarshallFieldAsXml(attr=true))
	@Getter @Setter private DN00ScheduleItemLocationItem<DN00ScheduleItemGeoAdminAreaLevel3ID> _administrativeAreaLevel3;
	/**
	 * ZipCode
	 */
	@MarshallField(as="zipCode",
				   whenXml=@MarshallFieldAsXml(attr=true))
	@Getter @Setter private ZipCode _zipCode;
	/**
	 * Address
	 */
	@MarshallField(as="address",escape=true)
	@Getter @Setter private String _address;
	/**
	 * Directions
	 */
	@MarshallField(as="directionsByLanguage")
	@Getter @Setter private LanguageTexts _directionsByLanguage;
	@MarshallIgnore
	@Getter private final LanguageTextsWrapper<DN00ScheduleItemLocation> _directions = LanguageTextsWrapper.at(this)
																							.wrap(new HasLanguageTexts() {
																										@Override
																										public void set(final LanguageTexts langText) {
																											_directionsByLanguage = langText;
																										}
																										@Override
																										public LanguageTexts get() {
																											return _directionsByLanguage;
																										}
																								  });
/////////////////////////////////////////////////////////////////////////////////////////
//	FLUENT API
/////////////////////////////////////////////////////////////////////////////////////////	
////////// Country
	public DN00ScheduleItemLocation withCountry(final DN00ScheduleItemLocationItem<DN00ScheduleItemGeoCountryID> country) {
		_country = country;
		return this;
	}
	public DN00ScheduleItemLocation withCountry(final DN00ScheduleItemGeoCountryID country) {
		_country = DN00ScheduleItemLocationItem.of(country);
		return this;
	}
////////// Territory
	public DN00ScheduleItemLocation withTerritory(final DN00ScheduleItemLocationItem<DN00ScheduleItemGeoAdminAreaLevel1ID> administrativeAreaLevel1) {
		_administrativeAreaLevel1 = administrativeAreaLevel1;
		return this;
	}
	public DN00ScheduleItemLocation withTerritory(final DN00ScheduleItemGeoAdminAreaLevel1ID administrativeAreaLevel1) {
		_administrativeAreaLevel1 = DN00ScheduleItemLocationItem.of(administrativeAreaLevel1);
		return this;
	}
////////// Municipality
	public DN00ScheduleItemLocation withMunicipality(final DN00ScheduleItemLocationItem<DN00ScheduleItemGeoAdminAreaLevel3ID> administrativeAreaLevel3) {
		_administrativeAreaLevel3 = administrativeAreaLevel3;
		return this;
	}
	public DN00ScheduleItemLocation withMunicipality(final DN00ScheduleItemGeoAdminAreaLevel3ID administrativeAreaLevel3) {
		_administrativeAreaLevel3 = DN00ScheduleItemLocationItem.of(administrativeAreaLevel3);
		return this;
	}
////////// ZipCode
	public DN00ScheduleItemLocation withZipCode(final ZipCode zipCode) {
		_zipCode = zipCode;
		return this;
	}
////////// Address
	public DN00ScheduleItemLocation withAddress(final String address) {
		_address = address;
		return this;
	}
////////// Directions
	public DN00ScheduleItemLocation withDirections(final LanguageTexts directions) {
		_directionsByLanguage = directions;
		return this;
	}
}
