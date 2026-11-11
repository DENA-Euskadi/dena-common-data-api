package dena.api.data.model.administrativeservices;

import dena.api.data.model.administrativeservices.refs.DN00AdministrativeServiceReference;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import r01f.facets.HasLangDependentName;
import r01f.locale.LanguageTexts;
import r01f.locale.LanguageTextsWrapper;
import r01f.objectstreamer.annotations.MarshallField;

@Accessors(prefix="_")
public class DN00AdmistrativeService
  	 extends DN00AdmistrativeServiceObjectBase<DN00AdmistrativeService>  
  implements HasLangDependentName {

	 private static final long serialVersionUID = 5412999584974046557L;

/////////////////////////////////////////////////////////////////////////////////////////
//	FIELDS
/////////////////////////////////////////////////////////////////////////////////////////
////////// ---  Service refs
	 /**
	 * Reference in the origin administration
	 */
	@MarshallField(as="originRef")
	@Getter @Setter protected DN00AdministrativeServiceReference _originRef;
	/**
	 * Reference in a future common [service catalog] (when available)
	 */
	@MarshallField(as="DENARef")
	@Getter @Setter protected DN00AdministrativeServiceReference _DENARef;
	/**
	 * Id in the AGE common [service catalog]
	 */
	@MarshallField(as="SIARef")
	@Getter @Setter protected DN00AdministrativeServiceReference _serviceSIARef;
	
////////// --- Name
	@MarshallField(as="nameByLanguage",escape=true)
	@Getter @Setter private LanguageTexts _nameByLanguage;
	
	@Getter private final transient LanguageTextsWrapper<DN00AdmistrativeService> _name = LanguageTextsWrapper.atHasLangDependentNamedFacet(this);
}
