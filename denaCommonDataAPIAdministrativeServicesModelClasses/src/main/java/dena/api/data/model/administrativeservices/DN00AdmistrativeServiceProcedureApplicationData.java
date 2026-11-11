package dena.api.data.model.administrativeservices;

import java.time.Instant;

import dena.api.data.model.oids.DN00DataAdministrativeLedgerIDs.DN00AdministrativeLedgerID;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import r01f.objectstreamer.annotations.MarshallField;
import r01f.objectstreamer.annotations.MarshallField.MarshallFieldAsXml;
import r01f.objectstreamer.annotations.MarshallType;

@MarshallType(as = "administrativeServiceProcedureApplicationData")
@Accessors(prefix="_")
public class DN00AdmistrativeServiceProcedureApplicationData
  implements DN00IsAdministrativeServiceDataObject {	
    	 
	 private static final long serialVersionUID = 6406250343316852787L;
/////////////////////////////////////////////////////////////////////////////////////////
//	FIELDS
/////////////////////////////////////////////////////////////////////////////////////////
	/**
	 * Application submission date.
	 */
	@MarshallField(as="date",
				   whenXml=@MarshallFieldAsXml(attr=true))
	@Getter @Setter protected Instant _applicationDate;
	/**
	 * Registration number assigned by the ledger to the application (if any)
	 */
	@MarshallField(as="ledgerId",
				   whenXml=@MarshallFieldAsXml(attr=true))
	@Getter @Setter protected DN00AdministrativeLedgerID _ledgerId;
}
