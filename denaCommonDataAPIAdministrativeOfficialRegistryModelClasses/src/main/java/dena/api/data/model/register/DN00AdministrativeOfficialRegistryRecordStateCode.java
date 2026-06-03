package dena.api.data.model.register;

import lombok.experimental.Accessors;
import r01f.enums.EnumExtended;

@Accessors(prefix="_")
public enum DN00AdministrativeOfficialRegistryRecordStateCode
 implements EnumExtended<DN00AdministrativeOfficialRegistryRecordStateCode> {
    PRESENTED,
    RECEIVED_FROM_OTHER_ORG_UNIT,
    TRANSFERRED_FROM_OTHER_ORG_UNIT;
}
