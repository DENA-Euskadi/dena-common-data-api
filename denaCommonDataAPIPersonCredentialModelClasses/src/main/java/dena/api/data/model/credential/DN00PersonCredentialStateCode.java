package dena.api.data.model.credential;

import lombok.experimental.Accessors;
import r01f.enums.EnumExtended;

@Accessors(prefix="_")
public enum DN00PersonCredentialStateCode
 implements EnumExtended<DN00PersonCredentialStateCode> {
    VALID,
    EXPIRED;
}
