package dena.api.data.model.personregister.datatypes;

import java.time.Instant;

import dena.api.data.model.personregister.DN00AdministrativePersonRegisterEntryBase;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import r01f.objectstreamer.annotations.MarshallField;
import r01f.objectstreamer.annotations.MarshallField.MarshallDateFormat;
import r01f.objectstreamer.annotations.MarshallField.MarshallFieldAsXml;
import r01f.objectstreamer.annotations.MarshallType;

/**
 * Administrative person register for the next PEV revision notice.
 *
 * Spanish "Próxima revisión PEV (AVISO)".
 *
 * Reuses the common register fields (registryNumber, state...) from the base and
 * adds the revision window (start/end dates).
 */
@MarshallType(as = "administrativePersonRegisterForRevisionPEV")
@Accessors(prefix = "_")
public class DN00AdministrativePersonRegisterForRevisionPEV
	 extends DN00AdministrativePersonRegisterEntryBase<DN00AdministrativePersonRegisterForRevisionPEV> {

	private static final long serialVersionUID = 6624920145577301188L;
///////////////////////////////////////////////////////////////////////////////
//       FIELDS
//////////////////////////////////////////////////////////////////////////////
////////// Revision window
    /**
     * Revision start date
     */
    @MarshallField(as="startDate",dateFormat=@MarshallDateFormat(use= MarshallField.DateFormat.ISO8601),
    			   whenXml=@MarshallFieldAsXml(attr=true))
    @Getter @Setter private Instant _startDate;
    /**
     * Revision end date
     */
    @MarshallField(as="endDate",dateFormat=@MarshallDateFormat(use= MarshallField.DateFormat.ISO8601),
    			   whenXml=@MarshallFieldAsXml(attr=true))
    @Getter @Setter private Instant _endDate;
}
