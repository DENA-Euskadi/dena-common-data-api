package dena.api.data.model.oids;

import dena.api.common.model.oids.DN00CommonIDs.DN00IsDENAObjectID;
import dena.api.data.model.oids.DN00DataCommonDataOIDs.DN00IsDENADataExchangedObjectOID;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = lombok.AccessLevel.PRIVATE)
public abstract class DN00DataCommonDataIDs {
/////////////////////////////////////////////////////////////////////////////////////////
//	BASE INTERFACES
/////////////////////////////////////////////////////////////////////////////////////////
	public interface DN00IsDENADataObjectID
		     extends DN00IsDENAObjectID {
		// just extend
	}
	public interface DN00IsDENADataExchangedObjectID<O extends DN00IsDENADataExchangedObjectOID>	// id always has to be associated to an OID
		     extends DN00IsDENADataObjectID {
		// just extend
	}
}
