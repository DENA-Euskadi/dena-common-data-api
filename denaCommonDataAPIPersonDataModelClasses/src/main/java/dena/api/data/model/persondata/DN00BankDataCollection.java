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
 * Represents a collection of bank data,
 * according to the DENA semantic model.
 */
@NoArgsConstructor
@Accessors(prefix = "_")
@MarshallType(as = "bankDataCollection")
public class DN00BankDataCollection
     implements DN00IsPersonDataObject {

//////////////////////////////////////////////////////////////////////////////
//    FIELDS
//////////////////////////////////////////////////////////////////////////////

    /**
     * List of bank data.
     */
    @MarshallField(as = "bankData")
    @Getter @Setter private List<DN00BankData> _bankData = new ArrayList<>();
}