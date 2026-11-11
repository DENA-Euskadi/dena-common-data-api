package dena.api.data.retrieve;

import dena.api.common.model.oids.interopconfig.DN00InteropConfigIDs.DN00DataOriginInstanceID;
import dena.api.common.model.refs.interopconfig.DN00DataTypeRef;
import dena.api.common.model.refs.orgconfig.DN00OrgAdminRef;
import dena.api.common.model.refs.person.DN00PersonRef;
import dena.api.data.model.DN00IsDENADataModelObject;
import lombok.Getter;
import r01f.objectstreamer.annotations.MarshallField;
import r01f.objectstreamer.annotations.MarshallType;

/**
 * Request for interoperable data from a data origin.
 */
@MarshallType(as = "dataRetrieveRequest")
public record DN00DataRetrieveRequest(@MarshallField(as = "dataType")
								      @Getter DN00DataTypeRef dataType,
								      
								      @MarshallField(as = "dataOriginInstanceId")
								      @Getter     DN00DataOriginInstanceID dataOriginInstanceId,
								      
								      @MarshallField(as = "admin")    @Getter DN00OrgAdminRef admin,
								     
								      @MarshallField(as = "person")
								      @Getter DN00PersonRef person)
        implements DN00IsDENADataModelObject {

}
