package dena.api.data.model.persondata;

import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import r01f.enums.EnumExtended;
import r01f.objectstreamer.annotations.MarshallType;


/**
 * Identifier of id type according to the DENA semantic contact data model.
 */
@NoArgsConstructor
@Accessors(prefix = "_")
@MarshallType(as = "idType")
public enum DN00IdType
 implements EnumExtended<DN00IdType> {

    IBAN,
    CUSTOM;

}