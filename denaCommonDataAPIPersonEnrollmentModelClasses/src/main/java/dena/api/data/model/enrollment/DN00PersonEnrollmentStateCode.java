package dena.api.data.model.enrollment;

import lombok.experimental.Accessors;
import r01f.enums.EnumExtended;

@Accessors(prefix="_")
public enum DN00PersonEnrollmentStateCode
 implements EnumExtended<DN00PersonEnrollmentStateCode> {
    ENROLLED,
    CANCELLED;
}
