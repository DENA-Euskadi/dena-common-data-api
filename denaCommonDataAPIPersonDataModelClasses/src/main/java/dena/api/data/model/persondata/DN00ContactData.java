package dena.api.data.model.persondata;

import com.fasterxml.jackson.annotation.JsonFormat;
import dena.api.data.model.oids.DN00DataPersonDataIDs.DN00PartyID;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import r01f.locale.Language;
import r01f.objectstreamer.annotations.MarshallField;
import r01f.objectstreamer.annotations.MarshallType;
import r01f.types.contact.ContactPhone;
import java.time.Instant;

/**
 * Represents the contact information of the party,
 * according to the DENA semantic model.
 */
@Accessors(prefix = "_")
@MarshallType(as = "contactData")
public class DN00ContactData
  implements DN00IsPersonDataObject {

    private static final long serialVersionUID = 1940108742786846910L;

//////////////////////////////////////////////////////////////////////////////
//    FIELDS
//////////////////////////////////////////////////////////////////////////////

    /**
     * ID / National Identification Number (NIF) of the party.
     */
    @MarshallField(as = "partyId")
    @Getter @Setter private DN00PartyID _partyId;

    /**
     * First name of the party.
     */
    @MarshallField(as = "partyName")
    @Getter @Setter private String _partyName;

    /**
     * Surname (last name) of the party.
     */
    @MarshallField(as = "partySurName")
    @Getter @Setter private String _partySurName;

    /**
     * Birthdate of the party.
     */
    @MarshallField(as="birthDate",dateFormat=@MarshallField.MarshallDateFormat(use= MarshallField.DateFormat.ISO8601),
            whenXml=@MarshallField.MarshallFieldAsXml(attr=true))
    @Getter @Setter private Instant _birthDate;

    /**
     * Primary contact phone number.
     */
    @MarshallField(as = "phone")
    @Getter @Setter private ContactPhone _phone;

    /**
     * Secondary or auxiliary contact phone number.
     */
    @MarshallField(as = "phone2")
    @Getter @Setter private ContactPhone _phone2;

    /**
     * Email address of the party.
     */
    @MarshallField(as = "email")
    @Getter @Setter private String _email;

    /**
     * Preferred contact language.
     */
    @MarshallField(as = "contactLanguage")
    @Getter @Setter private Language _contactLanguage;

    /**
     * Preferred contact mode.
     */
    @MarshallField(as = "contactMode")
    @Getter @Setter private DN00ContactType _contactMode;

}