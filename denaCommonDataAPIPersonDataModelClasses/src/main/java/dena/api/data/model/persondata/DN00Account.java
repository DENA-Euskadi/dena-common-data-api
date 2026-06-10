package dena.api.data.model.persondata;

import dena.api.data.model.oids.DN00DataPersonDataIDs.DN00AccountID;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import r01f.objectstreamer.annotations.MarshallField;
import r01f.objectstreamer.annotations.MarshallType;

/**
 * Represents the bank account number,
 * according to the DENA semantic model.
 */
@Accessors(prefix = "_")
@MarshallType(as = "account")
public class DN00Account
  implements DN00IsPersonDataObject {
	
	private static final long serialVersionUID = -4128001622047412908L;

//////////////////////////////////////////////////////////////////////////////
//    FIELDS
//////////////////////////////////////////////////////////////////////////////

    /**
     * Identifier of the account. It can be an IBAN if the account uses an IBAN format,
     * or another code if a non‑IBAN identifier is used.
     */
    @MarshallField(as = "accountId")
    @Getter @Setter private DN00AccountID _accountId;

    /**
     * Type of identifier used for the account.
     */
    @MarshallField(as = "idType")
    @Getter @Setter private DN00IdType _idType;


}