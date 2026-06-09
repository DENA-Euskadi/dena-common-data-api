package dena.api.data.model.administrativeservices;

import dena.api.data.model.DN00IsDENADataModelObject;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import r01f.objectstreamer.annotations.MarshallField;
import r01f.objectstreamer.annotations.MarshallType;

@MarshallType(as = "interested")
@Accessors(prefix="_")
public class DN00AdministrativeServiceInterested
  implements DN00IsDENADataModelObject {

    private static final long serialVersionUID = -448432194882785434L;
/////////////////////////////////////////////////////////////////////////////////////////
//	FIELDS
/////////////////////////////////////////////////////////////////////////////////////////
    /**
     * ID / National Identification Number (NIF) of the party.
     */
    @MarshallField(as = "partyId")
    @Getter @Setter private String _partyId;

    /**
     * First name of the party.
     */
    @MarshallField(as = "partyName")
    @Getter @Setter private String _partyName;
}
