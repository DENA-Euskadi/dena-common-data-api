package dena.api.data.model.personregister.datatypes;

import dena.api.data.model.personregister.DN00AdministrativePersonRegisterEntryBase;
import lombok.experimental.Accessors;
import r01f.objectstreamer.annotations.MarshallType;

/**
 * Administrative person register for the housing finantial assistance (PEV).
 *
 * Spanish "Registro Prestación Económica Vivienda".
 */
@MarshallType(as = "administrativePersonRegisterForHousingPEV")
@Accessors(prefix = "_")
public class DN00AdministrativePersonRegisterForHousingPEV
	 extends DN00AdministrativePersonRegisterEntryBase<DN00AdministrativePersonRegisterForHousingPEV> {

	private static final long serialVersionUID = -4457731221985690012L;
}
