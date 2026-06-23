package dena.api.data.model.administrativeservices;

import lombok.experimental.Accessors;
import r01f.enums.EnumExtended;

@Accessors(prefix="_")
public enum DN00AdministrativeServiceProcedureRecordStateCode
 implements EnumExtended<DN00AdministrativeServiceProcedureRecordStateCode> {
	REGISTERED_PENDING_TO_BE_OPENED,
	OPENED,
	IN_PROGRESS,
	WAITING_FOR_INTERESTED_PARTY_RESPONSE,
	WAITING_FOR_OTHER_ORG_WORK,
	CLOSED;
}
