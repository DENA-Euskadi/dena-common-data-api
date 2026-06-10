package dena.api.data.model.persondata;

import dena.api.data.model.DN00DENADataExchangedObjectBase;
import dena.api.data.model.DN00IsDENADataExchangedObject;
import dena.api.data.model.oids.DN00DataPersonDataIDs.DN00PersonDataID;
import dena.api.data.model.oids.DN00DataPersonDataOIDs.DN00PersonDataOID;
import dena.api.data.model.org.DN00OrgUnitReference;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;
import r01f.locale.LanguageTexts;
import r01f.objectstreamer.annotations.MarshallField;
import r01f.objectstreamer.annotations.MarshallType;

@NoArgsConstructor
@Accessors(prefix = "_")
@MarshallType(as = "personData")
public class DN00PersonData
     extends DN00DENADataExchangedObjectBase<DN00PersonDataOID, DN00PersonDataID, DN00PersonData>
     implements DN00IsPersonDataObject,
                DN00IsDENADataExchangedObject {

    private static final long serialVersionUID = 2949410409725810058L;

//////////////////////////////////////////////////////////////////////////////
//    FIELDS
//////////////////////////////////////////////////////////////////////////////

    /**
     * Contact information.
     */
    @MarshallField(as = "contactData")
    @Getter @Setter private DN00ContactData _contactData;

    /**
     * Address information.
     */
    @MarshallField(as = "addresses")
    @Getter @Setter private DN00Addresses _addresses;

    /**
     * Bank information.
     */
    @MarshallField(as = "bankDataCollection")
    @Getter @Setter private DN00BankDataCollection _bankDataCollection;

    @MarshallField(as = "orgUnit")
    @Getter @Setter private DN00OrgUnitReference _orgUnit;

//////////////////////////////////////////////////////////////////////////////
//  DISPLAY NAME
//////////////////////////////////////////////////////////////////////////////
    @Override
    public LanguageTexts getDisplayNameByLanguage() { return null; }
}