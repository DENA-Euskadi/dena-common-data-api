package dena.api.data.model;

import java.time.Instant;

import dena.api.common.model.refs.orgconfig.DN00OrgAdminRef;
import dena.api.common.model.refs.person.DN00PersonRef;
import dena.api.data.model.oids.DN00DataCommonDataIDs.DN00IsDENADataExchangedObjectID;
import dena.api.data.model.oids.DN00DataCommonDataOIDs.DN00IsDENADataExchangedObjectOID;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import r01f.locale.Language;
import r01f.objectstreamer.annotations.MarshallField;
import r01f.objectstreamer.annotations.MarshallField.MarshallFieldAsXml;
import r01f.types.collections.CollectionItemID;
import r01f.types.url.Url;
import r01f.types.url.UrlCollection;
import r01f.types.url.UrlCollectionItem;

/**
 * Base class for "main" objects exchanged between the origin administration and DENA.
 * 
 * BEWARE!!	It's VERY IMPORTANT that the origin administration provides the last time the data was modified at the origin administration side
 * 			since it's used by DENA CORE to determine the UI status of NEW/UPDATED/UNCHANGED of the [data]
 * 
 * The UI status of NEW/UPDATED/UNCHANGED is determined by comparing:
 * 		- This _lastModifiedAt field received from the [admin]
 * 		- The last time the [data type] was RETRIEVED from the [admin] (it's stored at the [history] table)
 * If the _lastModifiedAt field value is NEWER than the last time the [data type] was RETRIEVED from the [admin], then the UI status is NEW/UPDATED
 * 
 * @param <O>
 * @param <I>
 * @param <SELF_TYPE>
 */
@Accessors(prefix="_")
public abstract class DN00DENADataExchangedObjectBase<O extends DN00IsDENADataExchangedObjectOID,I extends DN00IsDENADataExchangedObjectID<O>,
													  SELF_TYPE extends DN00DENADataExchangedObjectBase<O,I,SELF_TYPE>>
   	       implements DN00IsDENADataExchangedObject {

	private static final long serialVersionUID = -1404705224192825874L;
/////////////////////////////////////////////////////////////////////////////////////////
//	ORIGIN ADMIN REF (optional; will be completed by DENA CORE if not provided)
/////////////////////////////////////////////////////////////////////////////////////////	
	@MarshallField(as="originAdmin")
	@Getter @Setter protected DN00OrgAdminRef _originAdmin;
	
/////////////////////////////////////////////////////////////////////////////////////////
//	ABOUT PERRSON REF (optional; will be completed by DENA CORE if not provided)
/////////////////////////////////////////////////////////////////////////////////////////	
	@MarshallField(as="aboutPerson")
	@Getter @Setter protected DN00PersonRef _aboutPerson;
	
/////////////////////////////////////////////////////////////////////////////////////////
//	ORIGIN ASSIGNED OID & ID
/////////////////////////////////////////////////////////////////////////////////////////	
	@MarshallField(as="oid",
				   whenXml=@MarshallFieldAsXml(attr=true))
	@Getter @Setter protected O _oid;
	
	@MarshallField(as="id",
				   whenXml=@MarshallFieldAsXml(attr=true))
	@Getter @Setter protected I _id;
	
/////////////////////////////////////////////////////////////////////////////////////////
//	URLs
/////////////////////////////////////////////////////////////////////////////////////////	
	@MarshallField(as="urls")
	@Getter @Setter protected UrlCollection _urls;
	
/////////////////////////////////////////////////////////////////////////////////////////
//	LAST CHANGED AT
/////////////////////////////////////////////////////////////////////////////////////////
	/**
	 * The last time the data was modified at the origin administration side
	 * This field is VERY IMPORTANT because it is used by DENA CORE to determine 
	 * the UI status of NEW/UPDATED/UNCHANGED of the [data]
	 * 
	 * The UI status of NEW/UPDATED/UNCHANGED is determined by comparing:
	 * 		- This _lastChangedAt field received from the [admin]
	 * 		- The last time the [data type] was RETRIEVED from the [admin] (it's stored at the [history] table)
	 * If the _lastChangedAt field value is NEWER than the last time the [data type] was RETRIEVED from the [admin], then the UI status is NEW/UPDATED
	 */
	@MarshallField(as="lastChangedAt",
				   whenXml=@MarshallFieldAsXml(attr=true))
	@Getter @Setter protected Instant _lastChangedAt;
/////////////////////////////////////////////////////////////////////////////////////////
//	FLUENT API
/////////////////////////////////////////////////////////////////////////////////////////	
////////// Origin admin ref
	@SuppressWarnings("unchecked")
	public SELF_TYPE withOriginAdmin(final DN00OrgAdminRef originAdminRef) {
		this.setOriginAdmin(originAdminRef);
		return (SELF_TYPE)this;
	}
////////// About person ref
	@SuppressWarnings("unchecked")
	public SELF_TYPE aboutPerson(final DN00PersonRef aboutPersonRef) {
		this.setAboutPerson(aboutPersonRef);
		return (SELF_TYPE)this;
	}
////////// OID & ID
	@SuppressWarnings("unchecked")
	public SELF_TYPE withOid(final O oid) {
		this.setOid(oid);
		return (SELF_TYPE)this;
	}
	@SuppressWarnings("unchecked")
	public SELF_TYPE withId(final I id) {
		this.setId(id);
		return (SELF_TYPE)this;
	}
////////// URLs
	@SuppressWarnings("unchecked")
	public SELF_TYPE withUrls(final UrlCollection urls) {
		this.setUrls(urls);
		return (SELF_TYPE)this;
	}
	public SELF_TYPE withDefaultUrl(final Url url,final Language lang) {
		return this.withUrl(url,lang,"default");
	}
	@SuppressWarnings("unchecked")
	public SELF_TYPE withUrl(final Url url,final Language lang,final String tag) {
		if (this.getUrls() == null) this.setUrls(new UrlCollection());
		this.getUrls()
			.add(UrlCollectionItem.createFor(url)
								  .withTags(tag));
		return (SELF_TYPE)this;
	}
	@SuppressWarnings("unchecked")
	public SELF_TYPE withUrl(final Url url,final CollectionItemID itemId,final Language lang,final String tag) {
		if (this.getUrls() == null) this.setUrls(new UrlCollection());
		this.getUrls()
			.add(UrlCollectionItem.createFor(url)
								  .withId(itemId)
								  .withTags(tag));
		return (SELF_TYPE)this;
	}
}
