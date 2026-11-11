package dena.api.data.model.administrativeservices;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import r01f.objectstreamer.annotations.MarshallField;
import r01f.objectstreamer.annotations.MarshallType;
import r01f.types.contact.PersonID;

@MarshallType(as = "interested")
@Accessors(prefix="_")
public class DN00AdministrativeServiceInterestedParty
  implements DN00IsAdministrativeServiceDataObject {

    private static final long serialVersionUID = -448432194882785434L;
/////////////////////////////////////////////////////////////////////////////////////////
//	FIELDS
/////////////////////////////////////////////////////////////////////////////////////////
    /**
     * ID / National Identification Number (NIF) of the party.
     */
    @MarshallField(as = "personId")
    @Getter @Setter private PersonID _personId;

    /**
     * First name of the party.
     */
    @MarshallField(as = "displayName")
    @Getter @Setter private String _displayName;
}
