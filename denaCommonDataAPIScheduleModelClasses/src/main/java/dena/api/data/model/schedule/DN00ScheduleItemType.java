package dena.api.data.model.schedule;

import r01f.enums.EnumExtended;

public enum DN00ScheduleItemType 
 implements EnumExtended<DN00ScheduleItemType> {
	REMINDER,
	IN_PERSON_APPOINTMENT,
	PHONE_CALL_APPOINTMENT,
	VIDEO_CALL_APPOINTMENT,
	CHAT_APPOINTMENT;
}
