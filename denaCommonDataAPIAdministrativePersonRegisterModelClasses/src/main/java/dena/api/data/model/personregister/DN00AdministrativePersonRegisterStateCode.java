package dena.api.data.model.personregister;

import lombok.experimental.Accessors;
import r01f.enums.EnumExtended;

@Accessors(prefix="_")
public enum DN00AdministrativePersonRegisterStateCode
 implements EnumExtended<DN00AdministrativePersonRegisterStateCode> {
    REGISTERED,
    ACTIVE,
    EXPIRED,
    CANCELLED;
}
