package dena.api.data.model.administrativeservices;

import dena.api.data.model.administrativeservices.refs.DN00AdministrativeServiceProcedureReference;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import r01f.facets.HasLangDependentName;
import r01f.locale.LanguageTexts;
import r01f.locale.LanguageTextsWrapper;
import r01f.objectstreamer.annotations.MarshallField;

@Accessors(prefix="_")
public class DN00AdministrativeServiceProcedure
     extends DN00AdmistrativeServiceObjectBase<DN00AdministrativeServiceProcedure>
  implements HasLangDependentName {
    	 
	 private static final long serialVersionUID = -3625108999914744267L;
/////////////////////////////////////////////////////////////////////////////////////////
//	FIELDS
/////////////////////////////////////////////////////////////////////////////////////////
////////// --- procedure refs
	 /**
	 * Reference in the origin administration
	 */
	@MarshallField(as="originRef")
	@Getter @Setter protected DN00AdministrativeServiceProcedureReference _originRef;
	/**
	 * Reference in a future common [service catalog] (when available)
	 */
	@MarshallField(as="DENARef")
	@Getter @Setter protected DN00AdministrativeServiceProcedureReference _DENARef;
	/**
	 * Id in the AGE common [service catalog]
	 */
	@MarshallField(as="SIARef")
	@Getter @Setter protected DN00AdministrativeServiceProcedureReference _SIARef;
	
////////// --- Name
	@MarshallField(as="nameByLanguage",escape=true)
	@Getter @Setter private LanguageTexts _nameByLanguage;
	
	@Getter private final transient LanguageTextsWrapper<DN00AdministrativeServiceProcedure> _name = LanguageTextsWrapper.atHasLangDependentNamedFacet(this);

}
