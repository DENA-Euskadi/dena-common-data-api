package dena.api.data.model.oids;

import java.util.function.Function;

import dena.api.common.model.oids.data.DN00DataCommonDataIDs.DN00IsDENADataExchangedObjectID;
import dena.api.common.model.oids.data.DN00DataCommonDataIDs.DN00IsDENADataObjectID;
import dena.api.data.model.oids.DN00DataFinancialOIDs.DN00PaymentOID;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import r01f.annotations.Immutable;
import r01f.objectstreamer.annotations.MarshallType;

@NoArgsConstructor(access=AccessLevel.PRIVATE)
public abstract class DN00DataFinancialIDs {
/////////////////////////////////////////////////////////////////////////////////////////
//	BASE INTERFACES
/////////////////////////////////////////////////////////////////////////////////////////
	public interface DN00IsFinancialObjectID
		     extends DN00IsDENADataObjectID {
		// just extend
	}
/////////////////////////////////////////////////////////////////////////////////////////
//	PAYMENT
/////////////////////////////////////////////////////////////////////////////////////////
	@MarshallType(as="paymentId")
	@Immutable
	public record DN00PaymentID(String id)
	   implements DN00IsFinancialObjectID,
				  DN00IsDENADataExchangedObjectID<DN00PaymentOID> {
		
		public static DN00PaymentID valueOf(final String s) {
			return new DN00PaymentID(s);
		}
		public static DN00PaymentID forId(final String id) {
			return new DN00PaymentID(id);
		}
		@Override
		public String toString() {
			return this.id;
		}
	    public static final Function<CharSequence,DN00PaymentID> FROM_STRING_FUNC = str -> DN00PaymentID.forId(str.toString());
	}
}
