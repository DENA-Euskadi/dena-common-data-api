package dena.api.data.model.administrativeservices;

import java.time.Instant;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import r01f.locale.LanguageTexts;
import r01f.objectstreamer.annotations.MarshallField;
import r01f.objectstreamer.annotations.MarshallField.MarshallFieldAsXml;
import r01f.objectstreamer.annotations.MarshallType;

@MarshallType(as = "administrativeServiceProcedureRecordData")
@Accessors(prefix="_")
public class DN00AdmistrativeServiceProcedureRecordData
  implements DN00IsAdministrativeServiceDataObject {	
    	 
	private static final long serialVersionUID = 4673099466317908286L;

/////////////////////////////////////////////////////////////////////////////////////////
//	FIELDS
/////////////////////////////////////////////////////////////////////////////////////////
	/**
	 * The record creation date
	 */
	@MarshallField(as="createdAt",
				   whenXml=@MarshallFieldAsXml(attr=true))
	@Getter @Setter protected Instant _createdAt;
		
	/**
	 * The record open date
	 */
	@MarshallField(as="openedAt",
				   whenXml=@MarshallFieldAsXml(attr=true))
	@Getter @Setter protected Instant _openedAt;
	
	/**
	 * The record last modified date
	 */
	@MarshallField(as="lastModifiedAt",
				   whenXml=@MarshallFieldAsXml(attr=true))
	@Getter @Setter protected Instant _lastModifiedAt;
		
	/**
	 * The state 
	 */
	@MarshallField(as="state")
	@Getter @Setter protected DN00AdministrativeServiceProcedureRecordState _state;
	/**
	 * The interested party (the person who is the subject of the procedure)
	 */
	@MarshallField(as="interestedParty")
	@Getter @Setter protected DN00AdministrativeServiceInterestedParty _interestedParty;
	
/////////////////////////////////////////////////////////////////////////////////////////
//	
/////////////////////////////////////////////////////////////////////////////////////////	
	public LanguageTexts getStateDescriptionByLanguage() {
		return this.getState() != null ? this.getState()
											 .getDescriptionByLanguage()
									   : null;
	}
}
