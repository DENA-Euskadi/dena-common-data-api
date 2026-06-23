package dena.api.data.model.administrativeservices.refs;

import dena.api.data.model.oids.DN00DataAdministrativeServicesIDs.DN00AdministrativeServiceProcedureID;
import dena.api.data.model.oids.DN00DataAdministrativeServicesOIDs.DN00AdministrativeServiceProcedureOID;
import lombok.experimental.Accessors;
import r01f.objectstreamer.annotations.MarshallType;
import r01f.types.url.Url;
import r01f.types.url.UrlCollection;

@MarshallType(as="administrativeServiceProcedureReference")
@Accessors(prefix="_")
public class DN00AdministrativeServiceProcedureReference 
     extends DN00AdministrativeServiceObjectReferenceBase<DN00AdministrativeServiceProcedureOID,DN00AdministrativeServiceProcedureID,
     													  DN00AdministrativeServiceProcedureReference> {

	private static final long serialVersionUID = -8471252019366016033L;

/////////////////////////////////////////////////////////////////////////////////////////
//	CONSTRUCTORS
/////////////////////////////////////////////////////////////////////////////////////////
	public DN00AdministrativeServiceProcedureReference() {
		// default no-args constructor
	}
	public DN00AdministrativeServiceProcedureReference(final DN00AdministrativeServiceProcedureOID oid,final DN00AdministrativeServiceProcedureID id) {
		super(oid,id);
	}
	public DN00AdministrativeServiceProcedureReference(final DN00AdministrativeServiceProcedureOID oid,final DN00AdministrativeServiceProcedureID id,
													   final UrlCollection urls) {
		super(oid,id,
			  urls);
	}
	public DN00AdministrativeServiceProcedureReference(final DN00AdministrativeServiceProcedureOID oid,final DN00AdministrativeServiceProcedureID id,
													   final Url urlES,final Url urlEU) {
		super(oid,id,
			  urlES,urlEU);
	}
}
