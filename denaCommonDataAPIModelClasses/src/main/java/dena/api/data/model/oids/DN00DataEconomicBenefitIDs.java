package dena.api.data.model.oids;

import java.util.function.Function;

import dena.api.common.model.oids.data.DN00DataCommonDataIDs.DN00IsDENADataExchangedObjectID;
import dena.api.common.model.oids.data.DN00DataCommonDataIDs.DN00IsDENADataObjectID;
import dena.api.data.model.oids.DN00DataEconomicBenefitOIDs.DN00EconomicBenefitOID;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import r01f.annotations.Immutable;
import r01f.objectstreamer.annotations.MarshallType;

@NoArgsConstructor(access=AccessLevel.PRIVATE)
public abstract class DN00DataEconomicBenefitIDs {
/////////////////////////////////////////////////////////////////////////////////////////
//	BASE INTERFACES
/////////////////////////////////////////////////////////////////////////////////////////
	public interface DN00IsEconomicBenefitObjectID
		     extends DN00IsDENADataObjectID {
		// just extend
	}
/////////////////////////////////////////////////////////////////////////////////////////
//	ECONOMIC BENEFIT (spanish "prestacion")
/////////////////////////////////////////////////////////////////////////////////////////
	@MarshallType(as="economicBenefitId")
	@Immutable
	public record DN00EconomicBenefitID(String id)
	   implements DN00IsEconomicBenefitObjectID,
				  DN00IsDENADataExchangedObjectID<DN00EconomicBenefitOID> {

		public static DN00EconomicBenefitID forId(final String id) {
			return new DN00EconomicBenefitID(id);
		}
		public static DN00EconomicBenefitID valueOf(final String str) {
			return new DN00EconomicBenefitID(str);
		}
		@Override
		public String toString() {
			return this.id;
		}
	    public static final Function<CharSequence,DN00EconomicBenefitID> FROM_STRING_FUNC = str -> DN00EconomicBenefitID.forId(str.toString());
	}
}
