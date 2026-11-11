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
public abstract class DN00DataEconomicBenefitOIDs {
/////////////////////////////////////////////////////////////////////////////////////////
//	BASE INTERFACES
/////////////////////////////////////////////////////////////////////////////////////////
	public interface DN00IsEconomicBenefitObjectOID
		     extends DN00IsDENADataObjectOID {
		// just extend
	}
/////////////////////////////////////////////////////////////////////////////////////////
//	ECONOMIC BENEFIT (spanish "prestacion")
/////////////////////////////////////////////////////////////////////////////////////////
	@MarshallType(as="economicBenefitOid")
	@Immutable
	public record DN00EconomicBenefitOID(@Getter String id)
	   implements DN00IsEconomicBenefitObjectOID,
				  DN00IsDENADataExchangedObjectOID {

		public static DN00EconomicBenefitOID forId(final String id) {
			return new DN00EconomicBenefitOID(id);
		}
		public static DN00EconomicBenefitOID valueOf(final String str) {
			return new DN00EconomicBenefitOID(str);
		}
		@Override
		public String toString() {
			return this.id;
		}
	    public static final Function<CharSequence,DN00EconomicBenefitOID> FROM_STRING_FUNC = str -> DN00EconomicBenefitOID.forId(str.toString());
	}
}
