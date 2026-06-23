package dena.api.data.model;

import dena.api.common.model.oids.orgconfig.DN00OrgConfigIDs.DN00OrgAdminID;
import dena.api.common.model.oids.orgconfig.DN00OrgConfigOIDs.DN00OrgAdminOID;
import dena.api.common.model.oids.person.DN00PersonID;
import dena.api.common.model.oids.person.DN00PersonOIDs.DN00PersonOID;
import dena.api.common.model.refs.orgconfig.DN00OrgAdminRef;
import dena.api.common.model.refs.person.DN00PersonRef;
import r01f.facets.HasLangDependentDisplayName;
import r01f.locale.Language;
import r01f.objectstreamer.annotations.MarshallPolymorphicTypeInfo;
import r01f.types.collections.CollectionItemID;
import r01f.types.url.Url;
import r01f.types.url.UrlCollection;
import r01f.util.types.collections.CollectionUtils;

/**
 * A "main" object exchanged between the origin administration and DENA.
 */
@MarshallPolymorphicTypeInfo(typeIdPropertyName = "type")
public interface DN00IsDENADataExchangedObject
         extends DN00IsDENADataModelObject,
         		 HasLangDependentDisplayName {
/////////////////////////////////////////////////////////////////////////////////////////
//	ORIGIN ADMIN REF (optional; will be completed by DENA CORE if not provided)
/////////////////////////////////////////////////////////////////////////////////////////	
	public DN00OrgAdminRef getOriginAdminRef();
	
	public default DN00OrgAdminOID getOriginAdminOid() {
		return this.getOriginAdminRef() != null ? this.getOriginAdminRef().getOid() : null;
	}
	public default DN00OrgAdminID getOriginAdminId() {
		return this.getOriginAdminRef() != null ? this.getOriginAdminRef().getId() : null;
	}
/////////////////////////////////////////////////////////////////////////////////////////
//	ABOUT PERRSON REF (optional; will be completed by DENA CORE if not provided)
/////////////////////////////////////////////////////////////////////////////////////////	
	public DN00PersonRef getAboutPersonRef();
	
	public default DN00PersonOID getAboutPersonOid() {
		return this.getAboutPersonRef() != null ? this.getAboutPersonRef().getOid() : null;
	}
	public default DN00PersonID getAboutPersonId() {
		return this.getAboutPersonRef() != null ? this.getAboutPersonRef().getId() : null;
	}
/////////////////////////////////////////////////////////////////////////////////////////
//	
/////////////////////////////////////////////////////////////////////////////////////////	
	public UrlCollection getUrls();
	
	public default Url getDefaultUrlIn(final Language lang) {
		return this.getUrl(lang,"default");
	}
	public default Url getUrl(final Language lang,final CollectionItemID itemId,final String tag) {
		if (CollectionUtils.isNullOrEmpty(this.getUrls())) return null;
		return this.getUrls()
				   // items matching the language and the tag
				   .getItemsMatching(item -> lang != null ? lang.is(item.getLanguage()) 
														  : true
										  && itemId != null ? itemId.is(item.getId())
												  			: true
										  && item.hasTag(tag))
				   .stream()
				   .map(item -> item.getUrl())
				   .findFirst()
				   .orElse(null);
	}
	public default Url getUrl(final Language lang,final String tag) {
		return this.getUrl(lang,null,tag);
	}
}
