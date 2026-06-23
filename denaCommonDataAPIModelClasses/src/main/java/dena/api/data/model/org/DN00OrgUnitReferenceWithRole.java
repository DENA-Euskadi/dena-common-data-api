package dena.api.data.model.org;

import dena.api.data.model.DN00IsDENADataModelObject;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import r01f.objectstreamer.annotations.MarshallField;
import r01f.objectstreamer.annotations.MarshallField.MarshallFieldAsXml;
import r01f.objectstreamer.annotations.MarshallType;

@MarshallType(as="orgUnitReferenceWithRole")
@Accessors(prefix="_")
public class DN00OrgUnitReferenceWithRole 
  implements DN00IsDENADataModelObject {
	
	private static final long serialVersionUID = 6451123053758544350L;
/////////////////////////////////////////////////////////////////////////////////////////
//	FIELDS	
/////////////////////////////////////////////////////////////////////////////////////////	
////////// Org Unit
	@MarshallField(as="orgUnit")
	@Getter @Setter private DN00OrgUnitReference _orgUnit;
////////// Role
	@MarshallField(as="role",
				   whenXml=@MarshallFieldAsXml(attr=true))
	@Getter @Setter private DN00OrgUnitRole _role;
/////////////////////////////////////////////////////////////////////////////////////////
//	CONSTRUCTOR
/////////////////////////////////////////////////////////////////////////////////////////	
	public DN00OrgUnitReferenceWithRole() {
		// default no-args constructor
	}
	public DN00OrgUnitReferenceWithRole(final DN00OrgUnitReference unit,final DN00OrgUnitRole role) {
		if (unit == null || role == null) throw new IllegalArgumentException("Both unit and role are required");
		_orgUnit = unit;
		_role = role;
	}
}
