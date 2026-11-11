package dena.api.data.model.persondata.medical;

import java.util.Set;

import dena.api.data.model.persondata.DN00PersonData;
import dena.api.data.model.persondata.DN00PersonDataCategory;
import dena.api.data.model.persondata.medical.DN00PersonMedicalIDs.DN00PersonMedicalInsuranceID;
import dena.api.data.model.persondata.medical.DN00PersonMedicalIDs.DN00PersonMedicalPassID;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import r01f.objectstreamer.annotations.MarshallField;
import r01f.objectstreamer.annotations.MarshallField.MarshallFieldAsXml;
import r01f.objectstreamer.annotations.MarshallType;
import r01f.types.contact.PersonFullName;
import r01f.types.geo.GeoPosition;

/**
 * Personal data specialized with medical care information.
 */
@MarshallType(as = "personMedicalData")
@Accessors(prefix = "_")
public class DN00PersonMedicalData 
	extends DN00PersonData {

	private static final long serialVersionUID = -2227788234453389741L;
/////////////////////////////////////////////////////////////////////////////////////////
//	IDs
/////////////////////////////////////////////////////////////////////////////////////////
	/**
	 * TIS = Tarjeta individual sanitaria
	 */
	@MarshallField(as="medicalPassId",
				   whenXml=@MarshallFieldAsXml(attr=true))
	@Getter @Setter private DN00PersonMedicalPassID _medicalPassId;
	/**
	 * insurance ID
	 */
	@MarshallField(as="medicalInsuranceId",
				   whenXml=@MarshallFieldAsXml(attr=true))
	@Getter @Setter private DN00PersonMedicalInsuranceID _medicalInsuranceId;
/////////////////////////////////////////////////////////////////////////////////////////
//	DOCTOR
/////////////////////////////////////////////////////////////////////////////////////////	
	/**
	 * The full name of the doctor assigned to this person
	 */
	@MarshallField(as="doctorFullName")
	@Getter @Setter private PersonFullName _doctorFullName;
	/**
	 * the medical center geo position (if any)
	 */
	@MarshallField(as="medicalCenterGeoPosition")
	@Getter @Setter private GeoPosition _medicalCenterGeoPosition;

	/**
	 * Returns the common data categories together with medical care.
	 */
	@Override
	public Set<DN00PersonDataCategory> getDataCategories() {
		Set<DN00PersonDataCategory> categories = super.getDataCategories();
		categories.add(DN00PersonDataCategory.MEDICAL_CARE);
		return categories;
	}
}
