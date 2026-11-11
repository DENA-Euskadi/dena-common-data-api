package dena.api.data.model.persondata;

import dena.api.data.model.oids.DN00DataPersonDataIDs.DN00PersonDataItemID;
import lombok.experimental.Accessors;
import r01f.objectstreamer.annotations.MarshallType;
import r01f.types.finantial.FinantialIDs.BankAccountID;

@MarshallType(as = "personDataItemForBankAccount")
@Accessors(prefix = "_")
public class DN00PersonDataItemForBankAccount 
	 extends DN00PersonDataItemBase<BankAccountID> {

	 private static final long serialVersionUID = 6038057022927896462L;
/////////////////////////////////////////////////////////////////////////////////////////
//	CONSTRUCTORS
/////////////////////////////////////////////////////////////////////////////////////////
	public DN00PersonDataItemForBankAccount() {
		super();
	}
	public DN00PersonDataItemForBankAccount(final DN00PersonDataItemID id,final BankAccountID data) {
		super(id,data);
	}
	public DN00PersonDataItemForBankAccount(final DN00PersonDataItemID id) {
		super(id);
	}
}
