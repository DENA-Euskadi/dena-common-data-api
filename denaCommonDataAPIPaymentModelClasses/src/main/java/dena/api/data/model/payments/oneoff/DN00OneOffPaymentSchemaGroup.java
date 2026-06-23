package dena.api.data.model.payments.oneoff;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.experimental.Accessors;
import r01f.enums.EnumExtended;
import r01f.facets.LangDependentNamed.HasLangDependentNamedFacet;
import r01f.locale.Language;
import r01f.locale.LanguageTexts;
import r01f.locale.LanguageTextsWrapper;
import r01f.locale.services.LanguageTextsBuilder;

@Accessors(prefix="_")
@RequiredArgsConstructor(access = AccessLevel.PRIVATE)
public enum DN00OneOffPaymentSchemaGroup
 implements EnumExtended<DN00OneOffPaymentSchemaGroup>, 
			HasLangDependentNamedFacet {
	GROUP_A_ADMINISTRACION_LOCAL(LanguageTextsBuilder.createMapBacked()
													 .returningWhenLangTextMissing("no name defined for this language")
													 .addForLang(Language.SPANISH,"Administración Local – Tributos")
													 .addForLang(Language.BASQUE,"[eu] Administración Local – Tributos")
													 .build()),
	GROUP_B_COMUNIDADES_AUTONOMAS(LanguageTextsBuilder.createMapBacked()
													  .returningWhenLangTextMissing("no name defined for this language")
													  .addForLang(Language.SPANISH,"Comunidades Autónomas - Impuestos")
													  .addForLang(Language.BASQUE,"[eu] Comunidades Autónomas - Impuestos")
													  .build()),
	GROUP_C_AEAT(LanguageTextsBuilder.createMapBacked()
									 .returningWhenLangTextMissing("no name defined for this language")
									 .addForLang(Language.SPANISH,"Agencia Estatal de la Administracion Tributaria")
									 .addForLang(Language.BASQUE,"[eu] Agencia Estatal de la Administracion Tributaria")
									 .build()),
	GROUP_D_TGSS(LanguageTextsBuilder.createMapBacked()
									 .returningWhenLangTextMissing("no name defined for this language")
									 .addForLang(Language.SPANISH,"Tesoreria General de la Seguridad Social")
									 .addForLang(Language.BASQUE,"[eu] Tesoreria General de la Seguridad Social")
									 .build()),
	GROUP_E_COBROS_VENTANILLA_57(LanguageTextsBuilder.createMapBacked()
													 .returningWhenLangTextMissing("no name defined for this language")
													 .addForLang(Language.SPANISH,"Cobros por Venanilla")
													 .addForLang(Language.BASQUE,"[eu] Cobros por Ventanilla")
													 .build()),
	GROUP_F_VARIOS(LanguageTextsBuilder.createMapBacked()
								.returningWhenLangTextMissing("no name defined for this language")
								.addForLang(Language.SPANISH,"Varios")
								.addForLang(Language.BASQUE,"[eu] Varios")
								.build()),
	GROUP_G_JUEGOS(LanguageTextsBuilder.createMapBacked()
									   .returningWhenLangTextMissing("no name defined for this language")
									   .addForLang(Language.SPANISH,"Juegos (LAE, ONCE...")
									   .addForLang(Language.BASQUE,"[eu] Juegos (LAE, ONCE...")
									   .build()),
	GROUP_H_CHEQUES(LanguageTextsBuilder.createMapBacked()
										.returningWhenLangTextMissing("no name defined for this language")
										.addForLang(Language.SPANISH,"Cheques")
										.addForLang(Language.BASQUE,"[eu] Cheques")
										.build()),
	GROUP_I_CUSTOM(LanguageTextsBuilder.createMapBacked()
									   .returningWhenLangTextMissing("no name defined for this language")
									   .addForLang(Language.SPANISH,"Custom (free for use by financial entities)")
									   .addForLang(Language.BASQUE,"[eu] Custom (free for use by financial entities)")
									   .build());
	
	@Getter private final LanguageTexts _nameByLanguage;
	

	@Getter private final transient LanguageTextsWrapper<DN00OneOffPaymentSchemaGroup> _name = LanguageTextsWrapper.atHasLangDependentNamedFacet(this);

}
