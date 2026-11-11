package dena.api.data.model.persondata;

import dena.api.data.model.oids.DN00DataPersonDataIDs.DN00PersonDataItemID;
import r01f.objectstreamer.annotations.MarshallType;
import r01f.types.contact.ContactInfo;

@MarshallType(as = "personDataItemForContact")
public class DN00PersonDataItemForContact 
	 extends DN00PersonDataItemBase<ContactInfo> {

	 private static final long serialVersionUID = 9134275352429699298L;
/////////////////////////////////////////////////////////////////////////////////////////
//	CONSTRUCTOR
/////////////////////////////////////////////////////////////////////////////////////////
	public DN00PersonDataItemForContact() {
		super();
	}
	public DN00PersonDataItemForContact(final DN00PersonDataItemID id,final ContactInfo data) {
		super(id,data);
	}
	public DN00PersonDataItemForContact(final DN00PersonDataItemID id) {
		super(id);
	}
}
