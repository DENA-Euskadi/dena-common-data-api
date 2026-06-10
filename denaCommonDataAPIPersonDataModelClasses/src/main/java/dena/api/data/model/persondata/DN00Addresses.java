package dena.api.data.model.persondata;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;
import r01f.objectstreamer.annotations.MarshallField;
import r01f.objectstreamer.annotations.MarshallType;

/**
 * Represents the address information,
 * according to the DENA semantic model.
 */
@NoArgsConstructor
@Accessors(prefix = "_")
@MarshallType(as = "addresses")
public class DN00Addresses
     implements DN00IsPersonDataObject {

//////////////////////////////////////////////////////////////////////////////
//    FIELDS
//////////////////////////////////////////////////////////////////////////////

    /**
     * Primary address.
     */
    @MarshallField(as = "mainAddress")
    @Getter @Setter private DN00Address _mainAddress;

    /**
     * Other addresses.
     */
    @MarshallField(as = "otherAddresses")
    @Getter @Setter private DN00AddressCollection _otherAddresses;

}