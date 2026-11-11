package dena.api.data.model.ledger;

import java.time.Instant;

import dena.api.data.model.DN00DENADataExchangedObjectBase;
import dena.api.data.model.DN00IsDENADataExchangedObject;
import dena.api.data.model.administrativeservices.DN00AdmistrativeServiceProcedureRecord;
import dena.api.data.model.administrativeservices.DN00IsAdministrativeServiceProcedureRecordDependent;
import dena.api.data.model.oids.DN00DataAdministrativeLedgerIDs.DN00AdministrativeLedgerID;
import dena.api.data.model.oids.DN00DataAdministrativeLedgerOIDs.DN00AdministrativeLedgerOID;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import r01f.locale.HasLanguageTexts;
import r01f.locale.LanguageTexts;
import r01f.locale.LanguageTextsWrapper;
import r01f.objectstreamer.annotations.MarshallField;
import r01f.objectstreamer.annotations.MarshallField.MarshallDateFormat;
import r01f.objectstreamer.annotations.MarshallField.MarshallFieldAsXml;
import r01f.objectstreamer.annotations.MarshallIgnore;
import r01f.objectstreamer.annotations.MarshallType;

/**
 * An administrative ledger entry (entry/exit register) exchanged between the origin administration and DENA.
 *
 * Spanish "Registro de Entradas/Salidas".
 */
@MarshallType(as = "administrativeLedger")
@Accessors(prefix = "_")
public class DN00AdministrativeLedger
	 extends DN00DENADataExchangedObjectBase<DN00AdministrativeLedgerOID,DN00AdministrativeLedgerID,
											 DN00AdministrativeLedger>
  implements DN00IsAdministrativeLedgerDataObject,
  			 DN00IsAdministrativeServiceProcedureRecordDependent,	// administrative notices usually belongs to a procedure record
     		 DN00IsDENADataExchangedObject {	// it's a "main" DENA data object (data sent by the origin admin)

	private static final long serialVersionUID = -8471125540229103882L;
/////////////////////////////////////////////////////////////////////////////////////////
//	FIELDS
/////////////////////////////////////////////////////////////////////////////////////////
	
//////////////////////////////////////////////////////////////////////////////
// NOTE: the ledger registry number is the object identifier and is modeled by the
//       typed _id inherited from DN00DENADataExchangedObjectBase (DN00AdministrativeLedgerID),
//       following the canonical pattern of DN00AdministrativeOfficialRegisterRecord.
//////////////////////////////////////////////////////////////////////////////
////////// --- Record (expediente) where this [ledger record] belongs to (if any)
	/**
	 * Record (expediente) where this [administrative notice] belongs to (if any)
	 */
	@MarshallField(as="record")
	@Getter @Setter protected DN00AdmistrativeServiceProcedureRecord _record;
	
////////// --- Ledger data
    /**
     * Ledger register date - Date/time of the entry/exit register.
     */
    @MarshallField(as="registeredAt",dateFormat=@MarshallDateFormat(use= MarshallField.DateFormat.ISO8601),
    			   whenXml=@MarshallFieldAsXml(attr=true))
    @Getter @Setter private Instant _registeredAt;
    
    /**
     * Direction of the ledger entry (entry / exit)
     */
    @MarshallField(as = "entryDirection")
    @Getter @Setter private DN00AdministrativeLedgerEntryDirection _entryDirection;

    /**
     * Subject of the ledger record, by language
     */
    @MarshallField(as="subjectByLanguage")
    @Getter @Setter private LanguageTexts _subjectByLanguage;

    @MarshallIgnore
    @Getter private final LanguageTextsWrapper<DN00AdministrativeLedger> _subject = LanguageTextsWrapper.at(this)
		    																				.wrap(new HasLanguageTexts() {
			    																					  	@Override
																										public LanguageTexts get() {
																											return _subjectByLanguage;
																										}
			    																					  	@Override
																										public void set(final LanguageTexts langTexts) {
			    																					  		_subjectByLanguage = langTexts;
			    																					  	}
																								  });
/////////////////////////////////////////////////////////////////////////////////////////
//	
/////////////////////////////////////////////////////////////////////////////////////////
    /**
     * The id of the ledger record (entry/exit register)
     * @return
     */
    public DN00AdministrativeLedgerID getRegisteredLedgerId() {
		return this.getId();
	}
/////////////////////////////////////////////////////////////////////////////////////////
//	DISPLAY NAME
/////////////////////////////////////////////////////////////////////////////////////////
	@Override
	public LanguageTexts getDisplayNameByLanguage() {
		// return the ledger subject (if any)
		return _subjectByLanguage;
	}
}
