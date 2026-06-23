package dena.api.data.model;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.experimental.Accessors;
import r01f.enums.EnumExtended;

/**
 * Enumerable of data types available in the DENA data model.
 * Used to identify the kind of data being requested or exchanged
 * between DENA and the administrations via the retrieveData endpoint.
 */
@Accessors(prefix="_")
@RequiredArgsConstructor(access=AccessLevel.PRIVATE)
public enum DN00DataTypeEnum
 implements EnumExtended<DN00DataTypeEnum> {
	ADMINISTRATIVE_NOTICE("administrativeNotice"),
	ADMINISTRATIVE_RECORD("administrativeServiceProcedureRecord"),
	ADMINISTRATIVE_REGISTER("administrativeOfficialRegisterRecord"),
	PAYMENT_ONE_OFF_PAYMENT("oneOffPayment"),
	PAYMENT_DIRECT_DEBIT_PAYMENT("directDebitPayment"),
	SCHEDULE("scheduleItem"),
	PERSON_DATA("personData");

/////////////////////////////////////////////////////////////////////////////////////////
//	FIELDS
/////////////////////////////////////////////////////////////////////////////////////////
	@Getter private final String _marshallTypeId;

/////////////////////////////////////////////////////////////////////////////////////////
//	METHODS
/////////////////////////////////////////////////////////////////////////////////////////
	public static DN00DataTypeEnum fromMarshallTypeId(final String typeId) {
		if (typeId == null) return null;
		for (DN00DataTypeEnum dt : DN00DataTypeEnum.values()) {
			if (dt.getMarshallTypeId().equals(typeId)) return dt;
		}
		return null;
	}
}
