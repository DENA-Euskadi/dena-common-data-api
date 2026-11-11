package dena.api.data.model.persondata;

import dena.api.data.model.oids.DN00DataPersonDataIDs.DN00PersonDataItemID;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import r01f.objectstreamer.annotations.MarshallField;
import r01f.objectstreamer.annotations.MarshallField.MarshallFieldAsXml;

@Accessors(prefix = "_")
abstract class DN00PersonDataItemBase<T> 
    implements DN00IsPersonDataItem {

	private static final long serialVersionUID = -4321018102659494838L;
/////////////////////////////////////////////////////////////////////////////////////////
//	FIELDS
/////////////////////////////////////////////////////////////////////////////////////////
////////// --- BASIC FIELDS	
	/**
	 * The item ID
	 */
	@MarshallField(as = "id",
				   whenXml=@MarshallFieldAsXml(attr=true))
	@Getter @Setter private DN00PersonDataItemID _id;
	/**
	 * The data
	 */
	@MarshallField(as = "data")
	@Getter @Setter private T _data;
	
////////// --- OTHER FIELDS
	/**
	 * Person data scope (when individual, when self employed, when third party employed, when public servant, etc)
	 */
	@MarshallField(as = "scope",
				   whenXml=@MarshallFieldAsXml(attr=true))
	@Getter @Setter private DN00PersonDataScope _scope;
/////////////////////////////////////////////////////////////////////////////////////////
//	CONSTRUCTOR
/////////////////////////////////////////////////////////////////////////////////////////	
	public DN00PersonDataItemBase() {
		super();
	}
	public DN00PersonDataItemBase(final DN00PersonDataItemID id,final T data) {
		super();
		_id = id;
		_data = data;
	}
	public DN00PersonDataItemBase(final DN00PersonDataItemID id) {
		super();
		_id = id;
	}
}
