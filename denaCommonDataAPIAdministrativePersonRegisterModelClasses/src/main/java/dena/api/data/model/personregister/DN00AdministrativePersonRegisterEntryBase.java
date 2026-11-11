package dena.api.data.model.personregister;

import java.time.Instant;

import dena.api.data.model.DN00DENADataExchangedObjectBase;
import dena.api.data.model.DN00IsDENADataExchangedObject;
import dena.api.data.model.oids.DN00DataAdministrativePersonRegisterIDs.DN00AdministrativePersonRegisterID;
import dena.api.data.model.oids.DN00DataAdministrativePersonRegisterOIDs.DN00AdministrativePersonRegisterOID;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import r01f.locale.LanguageTexts;
import r01f.objectstreamer.annotations.MarshallField;
import r01f.objectstreamer.annotations.MarshallField.MarshallDateFormat;
import r01f.objectstreamer.annotations.MarshallField.MarshallFieldAsXml;
import r01f.objectstreamer.annotations.MarshallType;

/**
 * Generic administrative person register entry exchanged between the origin
 * administration and DENA. Can be used directly for generic entries or extended
 * for specialized register data.
 *
 * Used by data types like (as {@code DN00AdministrativePersonRegisterForXXXXX}
 * subclasses): - Registro Prestación Sujeto a Vivienda - Registro de Últimas
 * Voluntades - ...
 *
 * @param <SELF_TYPE> the concrete subclass type (for the fluent API)
 */
@MarshallType(as = "administrativePersonRegister")
@Accessors(prefix = "_")
public class DN00AdministrativePersonRegisterEntryBase<SELF_TYPE extends DN00AdministrativePersonRegisterEntryBase<SELF_TYPE>>
        extends DN00DENADataExchangedObjectBase<DN00AdministrativePersonRegisterOID, DN00AdministrativePersonRegisterID, SELF_TYPE>
        implements DN00IsAdministrativePersonRegisterDataObject,
        DN00IsDENADataExchangedObject {	// it's a "main" DENA data object (data sent by the origin admin)

    private static final long serialVersionUID = -2013515597661600449L;
    /////////////////////////////////////////////////////////////////////////////////////////
//	FIELDS
/////////////////////////////////////////////////////////////////////////////////////////

/////////////////////////////////////////////////////////////////////////////////////////
// NOTE: the register number (spanish "numero de registro" / "codigo del expediente")
//       is the object identifier and is modeled by the typed _id inherited from
//       DN00DENADataExchangedObjectBase (DN00AdministrativePersonRegisterID),
//       following the canonical pattern of DN00AdministrativeOfficialRegisterRecord.
//////////////////////////////////////////////////////////////////////////////
////////// --- DATES
	/**
	 * Register date
	 */
	@MarshallField(as = "registeredAt", dateFormat = @MarshallDateFormat(use = MarshallField.DateFormat.ISO8601),
            whenXml = @MarshallFieldAsXml(attr = true))
    @Getter
    @Setter
    protected Instant _registeredAt;
    /**
     * Register expiration date
     */
    @MarshallField(as = "expiresAt", dateFormat = @MarshallDateFormat(use = MarshallField.DateFormat.ISO8601),
            whenXml = @MarshallFieldAsXml(attr = true))
    @Getter
    @Setter
    protected Instant _expiresAt;
    /**
     * Current state of the register
     */
    @MarshallField(as = "state")
    @Getter
    @Setter
    protected DN00AdministrativePersonRegisterEntryState _state;

    /////////////////////////////////////////////////////////////////////////////////////////
//	
/////////////////////////////////////////////////////////////////////////////////////////
	public DN00AdministrativePersonRegisterID getEntryId() {
        return this.getId();
    }

    /////////////////////////////////////////////////////////////////////////////////////////
//	DISPLAY NAME
/////////////////////////////////////////////////////////////////////////////////////////
	@Override
    public LanguageTexts getDisplayNameByLanguage() {
        // return the state description (if any)
        return _state != null ? _state.getDescriptionByLanguage()
                : null;
    }
}
