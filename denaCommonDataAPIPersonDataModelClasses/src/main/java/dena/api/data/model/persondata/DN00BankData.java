package dena.api.data.model.persondata;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import r01f.objectstreamer.annotations.MarshallField;
import r01f.objectstreamer.annotations.MarshallType;

/**
 * Represents the bank information,
 * according to the DENA semantic model.
 */
@Accessors(prefix = "_")
@MarshallType(as = "bankData")
public class DN00BankData
  implements DN00IsPersonDataObject {
	
	private static final long serialVersionUID = -4128001622047412909L;

//////////////////////////////////////////////////////////////////////////////
//    FIELDS
//////////////////////////////////////////////////////////////////////////////

    /**
     * Bank account number.
     */
    @MarshallField(as = "account")
    @Getter @Setter private DN00Account _account;

    /**
     * Bank entity associated with the account.
     */
    @MarshallField(as = "entity")
    @Getter @Setter private String _entity;


}