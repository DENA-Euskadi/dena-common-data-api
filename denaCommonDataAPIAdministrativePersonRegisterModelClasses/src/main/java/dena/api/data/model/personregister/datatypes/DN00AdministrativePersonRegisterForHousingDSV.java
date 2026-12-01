package dena.api.data.model.personregister.datatypes;

import dena.api.data.model.personregister.DN00AdministrativePersonRegisterEntryBase;
import lombok.experimental.Accessors;
import r01f.objectstreamer.annotations.MarshallType;

/**
 * Administrative person register for the housing subjective right (DSV).
 *
 * Spanish "Registro Derecho Subjetivo Vivienda".
 */
@MarshallType(as = "administrativePersonRegisterForHousingDSV")
@Accessors(prefix = "_")
public class DN00AdministrativePersonRegisterForHousingDSV
	 extends DN00AdministrativePersonRegisterEntryBase<DN00AdministrativePersonRegisterForHousingDSV> {

	private static final long serialVersionUID = -978835222758657484L;

}
