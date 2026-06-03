package dena.api.data.model.administrativenotice;

import r01f.enums.EnumExtended;

/**
 * Notification type according to the DENA semantic notification model.
 */
public enum DN00AdministrativeNoticeType
 implements EnumExtended<DN00AdministrativeNoticeType> {
    /**
     * Formal administrative official notice.
     */
    OFFICIAL_NOTICE,
    /**
     * Administrative communication.
     */
    COMMUNICATION;
/////////////////////////////////////////////////////////////////////////////////////////
//	
/////////////////////////////////////////////////////////////////////////////////////////
	public boolean isOfficialNotice() {
		return this == OFFICIAL_NOTICE;
	}
	public boolean isCommunication() {
		return this == COMMUNICATION;
	}
}