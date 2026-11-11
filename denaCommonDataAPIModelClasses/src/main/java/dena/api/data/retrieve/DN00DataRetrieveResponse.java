package dena.api.data.retrieve;

import java.util.Collection;

import dena.api.data.model.DN00IsDENADataExchangedObject;
import dena.api.data.model.DN00IsDENADataModelObject;
import lombok.Getter;
import r01f.objectstreamer.annotations.MarshallField;
import r01f.objectstreamer.annotations.MarshallField.MarshallFieldAsXml;
import r01f.objectstreamer.annotations.MarshallType;

/**
 * Interoperable data returned by a data origin.
 */
@MarshallType(as = "dataRetrieveFromAdminResponse")
public record DN00DataRetrieveResponse<D extends DN00IsDENADataExchangedObject>(@MarshallField(as = "dataItems", 
                                                                                               whenXml = @MarshallFieldAsXml(collectionElementName = "dataItem"))
																		        @Getter	  Collection<D> dataItems)
	  implements DN00IsDENADataModelObject {
}
