package dena.api.data.model.persondata;

import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import r01f.enums.EnumExtended;
import r01f.objectstreamer.annotations.MarshallType;


/**
 * Contact mode according to the DENA semantic contact data model.
 */
@NoArgsConstructor
@Accessors(prefix = "_")
@MarshallType(as = "contactMode")
public enum DN00ContactType
 implements EnumExtended<DN00ContactType> {

    POSTAL,
    ELECTRONIC;

}