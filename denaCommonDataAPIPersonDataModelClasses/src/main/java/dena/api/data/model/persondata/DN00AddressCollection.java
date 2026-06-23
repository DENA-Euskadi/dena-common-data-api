package dena.api.data.model.persondata;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;
import r01f.objectstreamer.annotations.MarshallField;
import r01f.objectstreamer.annotations.MarshallType;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents the other addresses,
 * according to the DENA semantic model.
 */
@NoArgsConstructor
@Accessors(prefix = "_")
@MarshallType(as = "otherAddresses")
public class DN00AddressCollection
     implements DN00IsPersonDataObject {

//////////////////////////////////////////////////////////////////////////////
//    FIELDS
//////////////////////////////////////////////////////////////////////////////

    /**
     * List of addresses.
     */

    @MarshallField(as = "addresses")
    @Getter @Setter private List<DN00Address> _addresses = new ArrayList<>();
}