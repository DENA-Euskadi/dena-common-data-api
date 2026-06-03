package dena.api.data.model;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import r01f.enums.EnumExtended;
import r01f.facets.HasLangDependentDescription;
import r01f.locale.LanguageTexts;
import r01f.locale.LanguageTextsWrapper;
import r01f.objectstreamer.annotations.MarshallField;
import r01f.objectstreamer.annotations.MarshallField.MarshallFieldAsXml;
import r01f.objectstreamer.annotations.MarshallIgnore;

@Accessors(prefix="_")
public abstract class DN00StateWithDescriptionBase<C extends Enum<C> & EnumExtended<C>> 
           implements DN00IsDENADataModelObject,
  			 		  HasLangDependentDescription{
	
	private static final long serialVersionUID = 7529737897863272138L;
/////////////////////////////////////////////////////////////////////////////////////////
//	FIELDS
/////////////////////////////////////////////////////////////////////////////////////////
	/**
	 * The record state code
	 */
	@MarshallField(as="stateCode",
				   whenXml=@MarshallFieldAsXml(attr=true))
	@Getter @Setter protected C _stateCode;
	/**
	 * The record state description
	 */
	@MarshallField(as="description")
	@Getter @Setter protected LanguageTexts _descriptionByLanguage;
	@MarshallIgnore
	@Getter protected final LanguageTextsWrapper<DN00StateWithDescriptionBase> _description = LanguageTextsWrapper.atHasLangDependentDescriptionFacet(this);
/////////////////////////////////////////////////////////////////////////////////////////
//	CONSTRUCTOR & BUILDER
/////////////////////////////////////////////////////////////////////////////////////////	
	protected DN00StateWithDescriptionBase() {
		// default no-args constructor
	}
	protected DN00StateWithDescriptionBase(final C code) {
		this();
		_stateCode = code;
	}
}
