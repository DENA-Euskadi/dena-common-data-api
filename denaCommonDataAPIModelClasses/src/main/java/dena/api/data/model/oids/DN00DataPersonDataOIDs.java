package dena.api.data.model.oids;

import dena.api.common.model.oids.data.DN00DataCommonDataOIDs.DN00IsDENADataObjectOID;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = lombok.AccessLevel.PRIVATE)
public abstract class DN00DataPersonDataOIDs {
/////////////////////////////////////////////////////////////////////////////////////////
//	BASE INTERFACES
/////////////////////////////////////////////////////////////////////////////////////////
	public interface DN00IsPersonDataObjectOID
		     extends DN00IsDENADataObjectOID {
		// just extend
	}
}