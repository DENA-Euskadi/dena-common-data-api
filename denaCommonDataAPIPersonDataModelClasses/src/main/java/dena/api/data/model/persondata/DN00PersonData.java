package dena.api.data.model.persondata;

import java.util.HashSet;
import java.util.Set;

import dena.api.data.model.DN00DENADataExchangedNOTIdentifiedObject;
import dena.api.data.model.DN00IsDENADataExchangedObject;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import r01f.objectstreamer.annotations.MarshallField;
import r01f.objectstreamer.annotations.MarshallType;


@MarshallType(as = "personData")
@Accessors(prefix = "_")
public class DN00PersonData
     extends DN00DENADataExchangedNOTIdentifiedObject<DN00PersonData>
  implements DN00IsPersonDataObject,
             DN00IsDENADataExchangedObject {

    private static final long serialVersionUID = 2949410409725810058L;
//////////////////////////////////////////////////////////////////////////////
// 	FIELDS
//////////////////////////////////////////////////////////////////////////////
    /**
     * Contact information.
     */
    @MarshallField(as = "contactData")
    @Getter @Setter private DN00PersonDataCollection<DN00PersonDataItemForContact> _contactData;
    /**
     * Bank account information.
     */
    @MarshallField(as = "bankAccountData")
    @Getter @Setter private DN00PersonDataCollection<DN00PersonDataItemForBankAccount> _bankAccountData;    
/////////////////////////////////////////////////////////////////////////////////////////
//	
/////////////////////////////////////////////////////////////////////////////////////////
    public Set<DN00PersonDataCategory> getDataCategories() {
		Set<DN00PersonDataCategory> outDataCategories = new HashSet<>();
		if (_contactData != null) outDataCategories.add(_contactData.getDataCategory());
		return outDataCategories;
	}
/////////////////////////////////////////////////////////////////////////////////////////
//
/////////////////////////////////////////////////////////////////////////////////////////
    public void addBankAccountItem(final DN00PersonDataItemForBankAccount item) {
    	 if (_bankAccountData == null) 
    		 _bankAccountData = new  DN00PersonDataCollection<>(DN00PersonDataCategory.BANK_ACCOUNT);
    	_bankAccountData.addItem(item);
    }
    
    public void addContactItem(final DN00PersonDataItemForContact item) {
   	 if (_contactData == null) 
   		_contactData = new  DN00PersonDataCollection<>(DN00PersonDataCategory.CONTACT);
   	  _contactData.addItem(item);
   }  
}