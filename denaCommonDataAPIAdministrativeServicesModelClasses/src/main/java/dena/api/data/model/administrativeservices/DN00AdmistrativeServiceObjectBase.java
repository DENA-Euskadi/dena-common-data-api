package dena.api.data.model.administrativeservices;

import java.util.ArrayList;
import java.util.Collection;

import dena.api.data.model.org.DN00HasParticipatingOrgUnits;
import dena.api.data.model.org.DN00OrgUnitReference;
import dena.api.data.model.org.DN00OrgUnitReferenceWithRole;
import dena.api.data.model.org.DN00OrgUnitRole;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import r01f.facets.HasLangDependentDisplayName;
import r01f.facets.LangDependentNamed.HasLangDependentNamedFacet;
import r01f.locale.Language;
import r01f.locale.LanguageTexts;
import r01f.locale.LanguageTextsWrapper;
import r01f.objectstreamer.annotations.MarshallField;
import r01f.objectstreamer.annotations.MarshallField.MarshallFieldAsXml;
import r01f.objectstreamer.annotations.MarshallIgnore;
import r01f.types.collections.CollectionItemID;
import r01f.types.url.Url;
import r01f.types.url.UrlCollection;

@Accessors(prefix="_")
public abstract class DN00AdmistrativeServiceObjectBase<SELF_TYPE extends DN00AdmistrativeServiceObjectBase<SELF_TYPE>>
           implements DN00IsAdministrativeServiceDataObject,
           			  DN00HasParticipatingOrgUnits,
           			  HasLangDependentNamedFacet, 
           			  HasLangDependentDisplayName  {

	 private static final long serialVersionUID = 5412999584974046557L;

/////////////////////////////////////////////////////////////////////////////////////////
//	FIELDS
/////////////////////////////////////////////////////////////////////////////////////////
	
////////// Service Name	
	/**
	 * Name by language 
	 */
	@MarshallField(as="serviceNameByLanguage")
	@Getter @Setter protected LanguageTexts _nameByLanguage;
	@MarshallIgnore
	@SuppressWarnings("unchecked")
	@Getter protected final LanguageTextsWrapper<SELF_TYPE> _name = LanguageTextsWrapper.atHasLangDependentNamedFacet((SELF_TYPE)this);
	
////////// Urls	
	/**
	 * The URLS at the service catalog
	 */
	@MarshallField(as="serviceUrls")
	@Getter @Setter protected UrlCollection _urls;
	
////////// Org units
	/**
	 * Org units participating in the administrative service 
	 */
	@MarshallField(as="participatingOrgUnits",
				   whenXml=@MarshallFieldAsXml(collectionElementName="unit"))
	@Getter @Setter protected Collection<DN00OrgUnitReferenceWithRole> _participatingOrgUnits;
/////////////////////////////////////////////////////////////////////////////////////////
//	ORG UNITS
/////////////////////////////////////////////////////////////////////////////////////////	
	@SuppressWarnings("unchecked")
	public SELF_TYPE addParticipatingOrgUnit(final DN00OrgUnitReference unit,final DN00OrgUnitRole role) {
		if (unit == null || role == null) throw new IllegalArgumentException("Both unit and role are required");
		if (_participatingOrgUnits == null) _participatingOrgUnits = new ArrayList<>();
		_participatingOrgUnits.add(new DN00OrgUnitReferenceWithRole(unit,role));
		return (SELF_TYPE)this;
	} 
/////////////////////////////////////////////////////////////////////////////////////////
//	DISPLAY NAME
/////////////////////////////////////////////////////////////////////////////////////////	
	@Override
	public LanguageTexts getDisplayNameByLanguage() {
		return _nameByLanguage != null ? _nameByLanguage
									   : null;
	}	
/////////////////////////////////////////////////////////////////////////////////////////
//	URLS
/////////////////////////////////////////////////////////////////////////////////////////
	/**
	 * Return the url with the given collection item id in the given language
	 * @param itemId
	 * @param lang
	 * @return
	 */
	public Url getUrlCatalog(final CollectionItemID itemId,final Language lang) {
		return this.getUrls() != null
					? this.getUrls()
						  .getUrlWithWith(itemId,lang)
					: null;
	}
}
