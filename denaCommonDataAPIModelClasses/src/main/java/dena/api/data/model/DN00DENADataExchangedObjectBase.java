package dena.api.data.model;

import dena.api.common.model.oids.data.DN00DataCommonDataIDs.DN00IsDENADataExchangedObjectID;
import dena.api.common.model.oids.data.DN00DataCommonDataOIDs.DN00IsDENADataExchangedObjectOID;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import r01f.objectstreamer.annotations.MarshallField;
import r01f.objectstreamer.annotations.MarshallField.MarshallFieldAsXml;

/**
 * Base class for "main" objects exchanged between the origin administration and DENA.
 * 
 * BEWARE!!	It's VERY IMPORTANT that the origin administration provides the last time the data was modified at the origin administration side
 * 			since it's used by DENA CORE to determine the UI status of NEW/UPDATED/UNCHANGED of the [data]
 * 
 * The UI status of NEW/UPDATED/UNCHANGED is determined by comparing:
 * 		- This _lastModifiedAt field received from the [admin]
 * 		- The last time the [data type] was RETRIEVED from the [admin] (it's stored at the [history] table)
 * If the _lastModifiedAt field value is NEWER than the last time the [data type] was RETRIEVED from the [admin], then the UI status is NEW/UPDATED
 * 
 * @param <O>
 * @param <I>
 * @param <SELF_TYPE>
 */
@Accessors(prefix="_")
public abstract class DN00DENADataExchangedObjectBase<O extends DN00IsDENADataExchangedObjectOID,I extends DN00IsDENADataExchangedObjectID<O>,
													  SELF_TYPE extends DN00DENADataExchangedObjectBase<O,I,SELF_TYPE>>
			  extends DN00DENADataExchangedNOTIdentifiedObject<SELF_TYPE>
   	       implements DN00IsDENADataExchangedObject {

	private static final long serialVersionUID = -1404705224192825874L;
/////////////////////////////////////////////////////////////////////////////////////////
//	ORIGIN ASSIGNED OID & ID
/////////////////////////////////////////////////////////////////////////////////////////	
	@MarshallField(as="oid",
				   whenXml=@MarshallFieldAsXml(attr=true))
	@Getter @Setter protected O _oid;
	
	@MarshallField(as="id",
				   whenXml=@MarshallFieldAsXml(attr=true))
	@Getter @Setter protected I _id;
/////////////////////////////////////////////////////////////////////////////////////////
//	FLUENT API
/////////////////////////////////////////////////////////////////////////////////////////	
////////// OID & ID
	@SuppressWarnings("unchecked")
	public SELF_TYPE withOid(final O oid) {
		this.setOid(oid);
		return (SELF_TYPE)this;
	}
	@SuppressWarnings("unchecked")
	public SELF_TYPE withId(final I id) {
		this.setId(id);
		return (SELF_TYPE)this;
	}
}
