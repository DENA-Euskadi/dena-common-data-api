package dena.api.data.model.payments.directdebit;

import r01f.enums.EnumExtended;

/**
 * Direct debit status enum.
 */
public enum DN00DirectDebitStatus
 implements EnumExtended<DN00DirectDebitStatus> {

    /**
     * Active direct debit.
     */
    ACTIVE,
    /**
     * Canceled direct debit.
     */
    CANCELED,
    /**
     * Expired direct debit.
     */
    EXPIRED;

}
