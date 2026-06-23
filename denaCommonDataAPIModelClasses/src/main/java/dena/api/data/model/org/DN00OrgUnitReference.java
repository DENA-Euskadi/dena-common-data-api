package dena.api.data.model.org;

import dena.api.common.model.oids.orgconfig.DN00OrgConfigIDs.DN00DIR3OrgID;
import dena.api.data.model.DN00IsDENADataModelObject;
import dena.api.data.model.oids.DN00DataOrgIDs.DN00OrgUnitID;
import dena.api.data.model.oids.DN00DataOrgOIDs.DN00OrgUnitOID;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import r01f.facets.LangDependentNamed.HasLangDependentNamedFacet;
import r01f.locale.LanguageTexts;
import r01f.locale.LanguageTextsWrapper;
import r01f.objectstreamer.annotations.MarshallField;
import r01f.objectstreamer.annotations.MarshallField.MarshallFieldAsXml;
import r01f.objectstreamer.annotations.MarshallIgnore;
import r01f.objectstreamer.annotations.MarshallType;
import r01f.types.url.UrlCollection;

@MarshallType(as="orgUnitReference")
@Accessors(prefix="_")
public class DN00OrgUnitReference 
  implements DN00IsDENADataModelObject,
  			 HasLangDependentNamedFacet {
	
	private static final long serialVersionUID = 6772173558182606943L;

/////////////////////////////////////////////////////////////////////////////////////////
//	FIELDS
/////////////////////////////////////////////////////////////////////////////////////////
////////// OIDs & IDs
	@MarshallField(as="oid",
				   whenXml=@MarshallFieldAsXml(attr=true))
	@Getter @Setter private DN00OrgUnitOID _orgUnitOid;
	
	@MarshallField(as="id",
				   whenXml=@MarshallFieldAsXml(attr=true))
	@Getter @Setter private DN00OrgUnitID _orgUnitId;
	
	@MarshallField(as="dir3Id",
				   whenXml=@MarshallFieldAsXml(attr=true))		
	@Getter @Setter private DN00DIR3OrgID _dir3Id;
////////// Display name
	@MarshallField(as="displayNameByLanguage")
	@Getter @Setter private LanguageTexts _nameByLanguage;
	@MarshallIgnore
	@Getter private final LanguageTextsWrapper<DN00OrgUnitReference> _name = LanguageTextsWrapper.atHasLangDependentNamedFacet(this);
////////// Urls
	/**
	 * The urls in es|eu|en... 
	 */
	@MarshallField(as="urls")
	@Getter @Setter private UrlCollection _urls;
}
