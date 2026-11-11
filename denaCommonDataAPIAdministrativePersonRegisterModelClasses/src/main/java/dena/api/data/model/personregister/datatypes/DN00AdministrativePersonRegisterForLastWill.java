package dena.api.data.model.personregister.datatypes;

import dena.api.data.model.personregister.DN00AdministrativePersonRegisterEntryBase;
import lombok.experimental.Accessors;
import r01f.objectstreamer.annotations.MarshallType;

/**
 * Administrative person register for the last will register.
 *
 * Spanish "Registro de Últimas Voluntades".
 */
@MarshallType(as = "administrativePersonRegisterForLastWill")
@Accessors(prefix = "_")
public class DN00AdministrativePersonRegisterForLastWill
	 extends DN00AdministrativePersonRegisterEntryBase<DN00AdministrativePersonRegisterForLastWill> {

	private static final long serialVersionUID = 7729103441285690245L;
}
