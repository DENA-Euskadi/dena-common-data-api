package dena.api.data.model.administrativeservices.refs;

import dena.api.data.model.oids.DN00DataAdministrativeServicesIDs.DN00AdministrativeServiceID;
import dena.api.data.model.oids.DN00DataAdministrativeServicesOIDs.DN00AdministrativeServiceOID;
import lombok.experimental.Accessors;
import r01f.objectstreamer.annotations.MarshallType;
import r01f.types.url.Url;
import r01f.types.url.UrlCollection;

@MarshallType(as="administrativeServiceReference")
@Accessors(prefix="_")
public class DN00AdministrativeServiceReference 
     extends DN00AdministrativeServiceObjectReferenceBase<DN00AdministrativeServiceOID,DN00AdministrativeServiceID,
     													  DN00AdministrativeServiceReference> {

	private static final long serialVersionUID = 490930428231681966L;

/////////////////////////////////////////////////////////////////////////////////////////
//	CONSTRUCTORS
/////////////////////////////////////////////////////////////////////////////////////////
	public DN00AdministrativeServiceReference() {
		// default no-args constructor
	}
	public DN00AdministrativeServiceReference(final DN00AdministrativeServiceOID oid,final DN00AdministrativeServiceID id) {
		super(oid,id);
	}
	public DN00AdministrativeServiceReference(final DN00AdministrativeServiceOID oid,final DN00AdministrativeServiceID id,
											  final UrlCollection urls) {
		super(oid,id,
			  urls);
	}
	public DN00AdministrativeServiceReference(final DN00AdministrativeServiceOID oid,final DN00AdministrativeServiceID id,
											  final Url urlES,final Url urlEU) {
		super(oid,id,
			  urlES,urlEU);
	}
}
