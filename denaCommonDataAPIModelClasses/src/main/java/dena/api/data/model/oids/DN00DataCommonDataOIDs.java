package dena.api.data.model.oids;

import dena.api.common.model.oids.DN00CommonOIDs.DN00IsDENAObjectOID;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = lombok.AccessLevel.PRIVATE)
public abstract class DN00DataCommonDataOIDs {
/////////////////////////////////////////////////////////////////////////////////////////
//	BASE INTERFACES
/////////////////////////////////////////////////////////////////////////////////////////
	public interface DN00IsDENADataObjectOID
		     extends DN00IsDENAObjectOID {
		// just extend
	}
	public interface DN00IsDENADataExchangedObjectOID
		     extends DN00IsDENADataObjectOID {
		// just extend
	}
}
