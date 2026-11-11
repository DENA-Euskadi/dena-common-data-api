package dena.api.data.model.oids;

import java.util.function.Function;

import dena.api.common.model.oids.data.DN00DataCommonDataOIDs.DN00IsDENADataExchangedObjectOID;
import dena.api.common.model.oids.data.DN00DataCommonDataOIDs.DN00IsDENADataObjectOID;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import r01f.annotations.Immutable;
import r01f.objectstreamer.annotations.MarshallType;

@NoArgsConstructor(access=AccessLevel.PRIVATE)
public abstract class DN00DataFinancialOIDs {
/////////////////////////////////////////////////////////////////////////////////////////
//	BASE INTERFACES
/////////////////////////////////////////////////////////////////////////////////////////
	public interface DN00IsFinancialObjectOID
		     extends DN00IsDENADataObjectOID {
		// just extend
	}
/////////////////////////////////////////////////////////////////////////////////////////
//	PAYMENT
/////////////////////////////////////////////////////////////////////////////////////////
	@MarshallType(as="paymentOid")
	@Immutable
	public record DN00PaymentOID(@Getter String id)
	   implements DN00IsFinancialObjectOID,
				  DN00IsDENADataExchangedObjectOID {
		
		public static DN00PaymentOID valueOf(final String s) {
			return new DN00PaymentOID(s);
		}
		public static DN00PaymentOID forId(final String id) {
			return new DN00PaymentOID(id);
		}
		@Override
		public String toString() {
			return this.id;
		}
	    public static final Function<CharSequence,DN00PaymentOID> FROM_STRING_FUNC = str -> DN00PaymentOID.forId(str.toString());
	}
}
