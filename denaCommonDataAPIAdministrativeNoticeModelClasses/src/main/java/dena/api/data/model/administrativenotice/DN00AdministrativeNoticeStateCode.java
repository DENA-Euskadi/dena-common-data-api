package dena.api.data.model.administrativenotice;

import lombok.experimental.Accessors;
import r01f.enums.EnumExtended;

@Accessors(prefix="_")
public enum DN00AdministrativeNoticeStateCode
 implements EnumExtended<DN00AdministrativeNoticeStateCode> {
    /**
     * Notification has been issued but not yet read.
     * (once read it can be either acknowledged or rejected by the recipient)
     */
    PENDING_TO_BE_READ_BY_DESTINATION,
    /**
     * Notification has been read by the recipient.
     */
    ACKNOWLEDGED_BY_DESTINATION,
    /**
     * Notification has been explicitly rejected.
     */
    REJECTED_BY_DESTINATION,
    /**
     * Notification has expired.
     */
    EXPIRED,
    /**
     * Notification has been cancelled.
     */
    CANCELLED_BY_ISSUER,
    /**
     * Notification has been removed.
     */
    DELETED_BY_ISSUER;
/////////////////////////////////////////////////////////////////////////////////////////
//	
/////////////////////////////////////////////////////////////////////////////////////////	
	public boolean isPendingToBeReadByDestination() {
		return this == PENDING_TO_BE_READ_BY_DESTINATION;
	}
	public boolean isAcknowledgedByDestination() {
		return this == ACKNOWLEDGED_BY_DESTINATION;
	}
	public boolean isRejectedByDestination() {
		return this == REJECTED_BY_DESTINATION;
	}
	public boolean isReadByDestination() {
		return this == ACKNOWLEDGED_BY_DESTINATION
			|| this == REJECTED_BY_DESTINATION;
	}
	public boolean isExpired() {
		return this == EXPIRED;
	}
	public boolean isCancelledByIssuer() {
		return this == CANCELLED_BY_ISSUER;
	}
	public boolean isDeletedByIssuer() {
		return this == DELETED_BY_ISSUER;
	}
}
