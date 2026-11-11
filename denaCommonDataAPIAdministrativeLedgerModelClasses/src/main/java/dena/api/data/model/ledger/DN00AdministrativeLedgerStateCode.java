package dena.api.data.model.ledger;

import lombok.experimental.Accessors;
import r01f.enums.EnumExtended;

@Accessors(prefix="_")
public enum DN00AdministrativeLedgerStateCode
 implements EnumExtended<DN00AdministrativeLedgerStateCode> {
    ENTRY,
    EXIT;
}
