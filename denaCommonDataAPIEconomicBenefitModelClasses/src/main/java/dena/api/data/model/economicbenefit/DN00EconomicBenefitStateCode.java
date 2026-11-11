package dena.api.data.model.economicbenefit;

import lombok.experimental.Accessors;
import r01f.enums.EnumExtended;

@Accessors(prefix="_")
public enum DN00EconomicBenefitStateCode
 implements EnumExtended<DN00EconomicBenefitStateCode> {
    REQUESTED,
    GRANTED,
    PAID,
    REJECTED;
}
