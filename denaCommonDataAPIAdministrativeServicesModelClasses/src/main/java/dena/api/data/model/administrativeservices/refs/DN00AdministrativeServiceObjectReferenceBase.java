package dena.api.data.model.administrativeservices.refs;

import dena.api.data.model.administrativeservices.DN00IsAdministrativeServiceDataObject;
import dena.api.data.model.oids.DN00DataAdministrativeServicesIDs.DN00IsAdministrativeServicesObjectID;
import dena.api.data.model.oids.DN00DataAdministrativeServicesOIDs.DN00IsAdministrativeServiceObjectOID;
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

@Accessors(prefix="_")
public abstract class DN00AdministrativeServiceObjectReferenceBase<O extends DN00IsAdministrativeServiceObjectOID,I extends DN00IsAdministrativeServicesObjectID,
																   SELF_TYPE extends DN00AdministrativeServiceObjectReferenceBase<O,I,SELF_TYPE>> 
  		   implements DN00IsAdministrativeServiceDataObject {

	private static final long serialVersionUID = 6144038624999589945L;
	
/////////////////////////////////////////////////////////////////////////////////////////
//	FIELDS
/////////////////////////////////////////////////////////////////////////////////////////
	/**
	 * Oid: a unique object identifier (when available)
	 */
	@MarshallField(as="oid",
				   whenXml=@MarshallFieldAsXml(attr=true))
	@Getter @Setter private O _oid;
	/**
	 * Id: a business identifier (when available) 
	 */
	@MarshallField(as="id",
				   whenXml=@MarshallFieldAsXml(attr=true))
	@Getter @Setter private I _id;
	/**
	 * The urls in es|eu|en... 
	 */
	@MarshallField(as="urls")
	@Getter @Setter private UrlCollection _urls;
/////////////////////////////////////////////////////////////////////////////////////////
//	CONSTRUCTORS
/////////////////////////////////////////////////////////////////////////////////////////
	protected DN00AdministrativeServiceObjectReferenceBase() {
		// default no-args constructor
	}
	protected DN00AdministrativeServiceObjectReferenceBase(final O oid,final I id) {
		_oid = oid;
		_id = id;
	}
	protected DN00AdministrativeServiceObjectReferenceBase(final O oid,final I id,
														   final UrlCollection urls) {
		this(oid,id);
		_urls = urls;
	}
	protected DN00AdministrativeServiceObjectReferenceBase(final O oid,final I id,
														   final Url urlES,final Url urlEU) {
		this(oid,id,
			 UrlCollection.create()
						  .addItems(UrlCollectionItem.createFor(urlES,Language.SPANISH),
								    UrlCollectionItem.createFor(urlEU,Language.BASQUE)));
	}
/////////////////////////////////////////////////////////////////////////////////////////
//	
/////////////////////////////////////////////////////////////////////////////////////////	
	@SuppressWarnings("unchecked")
	public SELF_TYPE withUrl(final Url url,
							 final Language lang) {
		if (_urls == null) _urls = new UrlCollection();
		_urls.addItems(UrlCollectionItem.createFor(url,lang));
		return (SELF_TYPE)this;
	}
	public Url getUrlWith(final Language lang) {
		if (_urls == null) return null;
		return _urls.getUrlWith(lang);
	}
	public Url getUrlWith(final CollectionItemID itemId,final Language lang) {
		if (_urls == null) return null;
		return _urls.getUrlWithWith(itemId,lang);
	}
}
