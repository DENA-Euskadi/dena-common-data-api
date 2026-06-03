package dena.api.data.model.payments.oneoff;

import java.util.Collection;
import java.util.EnumSet;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import dena.api.data.model.oids.DN00DataFinancialIDs.DN00PaymentID;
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
@RequiredArgsConstructor(access = AccessLevel.PROTECTED)
public enum DN00OneOffPaymentSchemaFormat 
 implements EnumExtended<DN00OneOffPaymentSchemaFormat>, 
			HasLangDependentNamedFacet {
	// GROUP A - ADMINISTRACION LOCAL – TRIBUTOS
	F_501("501",
		  DN00OneOffPaymentSchemaGroup.GROUP_A_ADMINISTRACION_LOCAL,
		  LanguageTextsBuilder.createMapBacked()
					  		  .returningWhenLangTextMissing("no name defined for this language")
					  		  .addForLang(Language.SPANISH,"Formato 501: Tributos y otros ingresos administración local")
					  		  .addForLang(Language.BASQUE,"[eu] Formato 501: Tributos y otros ingresos  administración local")
					  		  .build(),
					  		  Pattern.compile("^" +
					  				  			"90" + 
					  				  			"501" +
					  				  			// clave de cobro: 18 dígitos
						  				  			"(\\d{2})" +	// [1] - provincia
						  				  			"(\\d{3})" +	// [2] - municipio
						  				  			"(\\d{1})" +	// [3] - ejercio
						  				  			"(\\d{1})" +	// [4] - remesa
						  				  			"(\\d{2})" +	// [5] - tributo
						  				  			"(\\d{7})" +	// [6] - notificacion
						  				  			"(\\d{2})" +  	// [7] - digitos de control
						  				  		"(\\d{9})" + 		// [8] - importe
						  				  		"(\\d{2})" + 		// [9] - digitos de control	
					  				  		  "$")),
	F_502("502",
		  DN00OneOffPaymentSchemaGroup.GROUP_A_ADMINISTRACION_LOCAL,
		  LanguageTextsBuilder.createMapBacked()
					  		  .returningWhenLangTextMissing("no name defined for this language")
					  		  .addForLang(Language.SPANISH,"Formato 502: Tributos y otros ingresos  administración local (modalidad 1)")
					  		  .addForLang(Language.BASQUE,"[eu] Formato 503: Tributos y otros ingresos  administración local (modalidad 1)")
					  		  .build(),
					  		  Pattern.compile("^" +
					  				  			"90" + 
					  				  			"502" +
					  				  			// emisora: 6 dígitos
						  				  			"(\\d{2})" +	// [1] - provincia
						  				  			"(\\d{3})" +	// [2] - municipio
						  				  			"(\\d{1})" +	// [3] - digito de control
						  				  		// identificacion: 7 digitos
						  				  			"(\\d{3})" +	// [4] - tributo
						  				  			"(\\d{2})" +	// [5] - ejercicio
						  				  			"(\\d{2})" +	// [6] - remesa
						  				  		"(\\d{8})" + 		// [7] - importe
					  				  		  "$")),
	F_503("503",
		  DN00OneOffPaymentSchemaGroup.GROUP_A_ADMINISTRACION_LOCAL,
		  LanguageTextsBuilder.createMapBacked()
					  		  .returningWhenLangTextMissing("no name defined for this language")
					  		  .addForLang(Language.SPANISH,"Formato 503: Multas administración local")
					  		  .addForLang(Language.BASQUE,"[eu] Formato 503: Multas administración local")
					  		  .build(),
					  		  Pattern.compile("^" +
					  				  			"90" + 
					  				  			"503" +
					  				  			// clave de cobro: 18 dígitos
						  				  			"(\\d{2})" +	// [1] - provincia
						  				  			"(\\d{3})" +	// [2] - municipio
						  				  			"(\\d{1})" +	// [3] - ejercio
						  				  			"(\\d{1})" +	// [4] - remesa
						  				  			"(\\d{2})" +	// [5] - tributo
						  				  			"(\\d{7})" +	// [6] - notificacion
						  				  			"(\\d{2})" +  	// [7] - digitos de control
						  				  		"(\\d{9})" + 		// [8] - importe
						  				  		"(\\d{2})" + 		// [9] - digitos de control	
					  				  		  "$")),
	F_508("508",
		  DN00OneOffPaymentSchemaGroup.GROUP_A_ADMINISTRACION_LOCAL,
		  LanguageTextsBuilder.createMapBacked()
					  		  .returningWhenLangTextMissing("no name defined for this language")
					  		  .addForLang(Language.SPANISH,"Formato 508: Tributos y otros ingresos  administración local (formato largo)")
					  		  .addForLang(Language.BASQUE,"[eu] Formato 508: Tributos y otros ingresos  administración local (formato largo)")
					  		  .build(),
					  		  Pattern.compile("^" +
					  				  			"90" + 
					  				  			"508" +
						  				  		"(\\d{4})" +		// [1] - entidad tesorera
						  				  		"(\\d{6})" +		// [2] - fecha limite de pago
					  				  			// emisora: 6 dígitos
						  				  			"(\\d{2})" +	// [3] - provincia
						  				  			"(\\d{3})" +	// [4] - municipio
						  				  			"(\\d{1})" +  	// [5] - digitos de control
					  				  			// referencia: 12 dígitos
						  				  			"(\\d{10})" +	// [6] - identificacion
						  				  			"(\\d{2})" +	// [7] - digitos de control
					  				  			// identificacion: 7 dígitos
						  				  			"(\\d{2})" +	// [8] - tributo
						  				  			"(\\d{2})" +	// [9] - ejercicio
						  				  			"(\\d{3})" +	// [10] - remesa
						  				  		"(\\d{8})" + 		// [11] - importe
					  				  		  "$")),
	F_521("521",
		  DN00OneOffPaymentSchemaGroup.GROUP_A_ADMINISTRACION_LOCAL,
		  LanguageTextsBuilder.createMapBacked()
					  		  .returningWhenLangTextMissing("no name defined for this language")
					  		  .addForLang(Language.SPANISH,"Formato 521: Tributos administración local (modalidad 2 - sin recargo)")
					  		  .addForLang(Language.BASQUE,"[eu] Formato 521: Tributos administración local (modalidad 2 - sin recargo)")
					  		  .build(),
					  		  Pattern.compile("^" +
					  				  			"90" + 
					  				  			"521" +
					  				  			// emisora: 6 dígitos
						  				  			"(\\d{2})" +	// [1] - provincia
						  				  			"(\\d{3})" +	// [2] - municipio
						  				  			"(\\d{1})" +  	// [3] - digitos de control
					  				  			// referencia: 12 dígitos
						  				  			"(\\d{10})" +	// [4] - identificacion
						  				  			"(\\d{2})" +	// [5] - digitos de control
					  				  			// identificacion: 10 dígitos
						  				  			    "1" +        // Discriminador 521
						  				  			"(\\d{3})" +	// [6] - tributo
						  				  			"(\\d{2})" +	// [7] - ejercicio devento
						  				  			"(\\d{1})" +	// [8] - año de la fecha limite
						  				  			"(\\d{3})" +	// [9] - fecha juliana limite de pago
						  				  		"(\\d{8})" + 		// [10] - importe
						  				  	    "(\\d{1})" +    //     [11] - dígito de control (el '0' final)
					  				  		  "$")),
	
	
	
	
	F_522("522",
		  DN00OneOffPaymentSchemaGroup.GROUP_A_ADMINISTRACION_LOCAL,
		  LanguageTextsBuilder.createMapBacked()
					  		  .returningWhenLangTextMissing("no name defined for this language")
					  		  .addForLang(Language.SPANISH,"Formato 522: Tributos administración local (modalidad 2 - con recargo)")
					  		  .addForLang(Language.BASQUE,"[eu] Formato 522: Tributos administración local (modalidad 2 - con recargo)")
					  		  .build(),
					  		  Pattern.compile("^" +
					  				  			"90" + 
					  				  			"522" +
					  				  			// emisora: 6 dígitos
						  				  			"(\\d{2})" +	// [1] - provincia
						  				  			"(\\d{3})" +	// [2] - municipio
						  				  			"(\\d{1})" +  	// [3] - digitos de control
					  				  			// referencia: 14 dígitos
						  				  			"(\\d{10})" +	// [4] - identificacion
						  				  			"(\\d{2})" +	// [5] - digitos de control importe SIN recargo
						  				  			"(\\d{2})" +	// [6] - digitos de control importe CON recargo
					  				  			// identificacion SIN recargo: 9 dígitos
					  				  	               // "5" +        // Discriminador 521
						  				  			"(\\d{3})" +	// [7] - tributo
						  				  			"(\\d{2})" +	// [8] - ejercicio devento
						  				  			"(\\d{1})" +	// [9] - año de la fecha limite
						  				  			"(\\d{3})" +	// [10] - fecha juliana limite de pago
						  				  		    "(\\d{8})" + //   [11] importe SIN recargo
					  				  			// identificacion CON recargo: 9 dígitos
					  				  	              //  "9" +        // Discriminador 521
					  				  	    
						  				  			"(\\d{1})" +	// [12] - año de la fecha limite
						  				  			"(\\d{3})" +	// [13] - fecha juliana limite de pago
						  				  		    "(\\d{8})" + //   [14] importe CON recargo
					  				  		  "$")),
	F_523("523",
		  DN00OneOffPaymentSchemaGroup.GROUP_A_ADMINISTRACION_LOCAL,
		  LanguageTextsBuilder.createMapBacked()
					  		  .returningWhenLangTextMissing("no name defined for this language")
					  		  .addForLang(Language.SPANISH,"Formato 523: Tributos administración local (modalidad 3)")
					  		  .addForLang(Language.BASQUE,"[eu] Formato 501: Tributos administración local (modalidad 3)")
					  		  .build(),
					  		  Pattern.compile("^" +
					  				  			"90" + 
					  				  			"523" +
					  				  			// emisora: 6 dígitos
						  				  			"(\\d{2})" +	// [1] - provincia
						  				  			"(\\d{3})" +	// [2] - municipio
						  				  			"(\\d{1})" +  	// [3] - digitos de control
					  				  			// numero de justificante: 13 dígitos
						  				  			"(\\d{3})" +	// [4] - tributo
						  				  			"(\\d{1})" +	// [5] - indicador de datos a capturar
						  				  			"(\\d{8})" +	// [6] - numero secuencial
						  				  			"(\\d{1})" +	// [7] - digito de control
					  				  		  "$")),
	// GROUP E - COBROS VENTANILLA 57
	F_507("507",
		  DN00OneOffPaymentSchemaGroup.GROUP_E_COBROS_VENTANILLA_57,
		  LanguageTextsBuilder.createMapBacked()
					  		  .returningWhenLangTextMissing("no name defined for this language")
					  		  .addForLang(Language.SPANISH,"Formato 507: Cobros por ventanilla y autoservicio")
					  		  .addForLang(Language.BASQUE,"[eu] Formato 507: Cobros por ventanilla y autoservicio")
					  		  .build(),
					  		  Pattern.compile("^" +
					  				  			"90" +
					  				  			"507" +
					  				  			"(\\d{8})" +	// [1] - emisor
					  				  			"(\\d{3})" +	// [2] - sufijo
					  				  			"(\\d{13})" +	// [3] - referencia
					  				  			"(\\d{6})" +	// [4] - identificador
					  				  			"(\\d{10})" + 	// [5] - importe
					  				  		    "(\\d{1})" +    // [6] - dígito de control (el '0' final)
					  				  		  "$")),
	F_514("514",
		  DN00OneOffPaymentSchemaGroup.GROUP_E_COBROS_VENTANILLA_57,
		  LanguageTextsBuilder.createMapBacked()
					  		  .returningWhenLangTextMissing("no name defined for this language")
					  		  .addForLang(Language.SPANISH,"Formato 514: Cobros por ventanilla y autoservicio (sin identificacion / sin importe)")
					  		  .addForLang(Language.BASQUE,"[eu] Formato 514: Cobros por ventanilla y autoservicio (sin identificacion / sin importe)")
					  		  .build(),
					  		  Pattern.compile("^" +
					  				  			"90" +
					  				  			"514" +
					  				  			"(\\d{8})" +	// [1] - emisor
					  				  			"(\\d{3})" +	// [2] - sufijo
					  				  			"(\\d{13})" +	// [3] - referencia
					  				  		  "$")),
	F_515("515",
		  DN00OneOffPaymentSchemaGroup.GROUP_E_COBROS_VENTANILLA_57,
		  LanguageTextsBuilder.createMapBacked()
					  		  .returningWhenLangTextMissing("no name defined for this language")
					  		  .addForLang(Language.SPANISH,"Formato 514: Cobros por ventanilla y autoservicio (sin identificacion / sin importe) / con entidad tesorera / con fecha límite de pago")
					  		  .addForLang(Language.BASQUE,"[eu] Formato 514: Cobros por ventanilla y autoservicio (sin identificacion / sin importe) / con entidad tesorera / con fecha límite de pago")
					  		  .build(),
					  		  Pattern.compile("^" +
					  				  			"90" +
					  				  			"515" +
					  				  			"(\\d{4})" +	// [1] - entidad tesorera
					  				  			"(\\d{6})" +	// [2] - fecha limite de pago
					  				  			"(\\d{8})" +	// [3] - emisora
					  				  			"(\\d{3})" +	// [4] - sufijo
					  				  			"(\\d{13})" + 	// [5] - referencia
					  				  		  "$")),
	F_524("524",
		  DN00OneOffPaymentSchemaGroup.GROUP_E_COBROS_VENTANILLA_57,
		  LanguageTextsBuilder.createMapBacked()
					  		  .returningWhenLangTextMissing("no name defined for this language")
					  		  .addForLang(Language.SPANISH,"Formato 524: Cobros por ventanilla y autoservicio (sin importe)")
					  		  .addForLang(Language.BASQUE,"[eu] Formato 524: Cobros por ventanilla y autoservicio (sin importe)")
					  		  .build(),
					  		  Pattern.compile("^" +
					  				  			"90" +
					  				  			"524" +
					  				  			"(\\d{8})" +	// [1] - emisor
					  				  			"(\\d{3})" +	// [2] - sufijo
					  				  			"(\\d{13})" +	// [3] - referencia
					  				  			"(\\d{6})" +	// [4] - identificador
					  				  		  "$")),
	F_525("525",
		  DN00OneOffPaymentSchemaGroup.GROUP_E_COBROS_VENTANILLA_57,
		  LanguageTextsBuilder.createMapBacked()
					  		  .returningWhenLangTextMissing("no name defined for this language")
					  		  .addForLang(Language.SPANISH,"Formato 525: Cobros por ventanilla y autoservicio (sin importe / con entidad tesorera / con fecha límite de pago)")
					  		  .addForLang(Language.BASQUE,"[eu] Formato 525: Cobros por ventanilla y autoservicio (sin importe / con entidad tesorera / con fecha límite de pago)")
					  		  .build(),
					  		  Pattern.compile("^" +
					  				  			"90" +
					  				  			"525" +
					  				  			"(\\d{4})" +	// [1] - entidad tesorera
					  				  			"(\\d{6})" +	// [2] - fecha limite de pago
					  				  			"(\\d{8})" +	// [3] - emisora
					  				  			"(\\d{3})" +	// [4] - sufijo
					  				  			"(\\d{13})" + 	// [5] - referencia
					  				  			"(\\d{6})" + 	// [6] - identificacion
					  				  		  "$")),
	F_528("528",
		  DN00OneOffPaymentSchemaGroup.GROUP_E_COBROS_VENTANILLA_57,
		  LanguageTextsBuilder.createMapBacked()
					  		  .returningWhenLangTextMissing("no name defined for this language")
					  		  .addForLang(Language.SPANISH,"Formato 528: Cobros por ventanilla y autoservicio (con fecha límite de pago)")
					  		  .addForLang(Language.BASQUE,"[eu] Formato 528: Cobros por ventanilla y autoservicio (con fecha límite de pago)")
					  		  .build(),
					  		  Pattern.compile("^" +
					  				  			"90" +
					  				  			"528" +
					  				  			"(\\d{8})" +	// [1] - emisor
					  				  			"(\\d{3})" +	// [2] - sufijo
					  				  			"(\\d{13})" +	// [3] - referencia
					  				  			"(\\d{6})" +	// [4] - identificador
					  				  			"(\\d{10})" + 	// [5] - importe
					  				  			"(\\d{6})" + 	// [6] - fecha límite de pago (año, mes, día)
					  				  		  "$")),
	F_529("529",
		  DN00OneOffPaymentSchemaGroup.GROUP_E_COBROS_VENTANILLA_57,
		  LanguageTextsBuilder.createMapBacked()
					  		  .returningWhenLangTextMissing("no name defined for this language")
					  		  .addForLang(Language.SPANISH,"Formato 529: Cobros por ventanilla y autoservicio (con entidad tesorera / con fecha límite de pago)")
					  		  .addForLang(Language.BASQUE,"[eu] Formato 529: Cobros por ventanilla y autoservicio (con entidad tesorera / con fecha límite de pago)")
					  		  .build(),
					  		  Pattern.compile("^" +
					  				  			"90" +
					  				  			"529" +
					  				  			"(\\d{4})" +	// [1] - entidad tesorera
					  				  			"(\\d{6})" +	// [2] - fecha limite de pago
					  				  			"(\\d{8})" +	// [3] - emisora
					  				  			"(\\d{3})" +	// [4] - sufijo
					  				  			"(\\d{13})" + 	// [5] - referencia
					  				  			"(\\d{6})" + 	// [6] - identificacion
					  				  			"(\\d{8})" + 	// [7] - importe
					  				  		  "$"));
	
	@Getter private final String _id;
	@Getter private final DN00OneOffPaymentSchemaGroup _schema;
	
	@Getter private final  LanguageTexts _nameByLanguage;
	@Getter private final  LanguageTextsWrapper<DN00OneOffPaymentSchemaFormat> _name = LanguageTextsWrapper.atHasLangDependentNamedFacet(this);
		
	@Getter private final Pattern _pattern;
	
	public boolean matches(final DN00PaymentID id) {
		return this.matches(id.asString());
	}
	public boolean matches(final String idStr) {
		return _pattern.matcher(idStr)
						.matches();
	}
	
/////////////////////////////////////////////////////////////////////////////////////////
//	
/////////////////////////////////////////////////////////////////////////////////////////	
	public Collection<DN00OneOffPaymentSchemaFormat> getWithSchema(final DN00OneOffPaymentSchemaGroup schema) {
		return EnumSet.allOf(DN00OneOffPaymentSchemaFormat.class)
					  .stream()
					  .filter(f -> f.getSchema().is(schema))
					  .collect(Collectors.toList());
	}
	public static DN00OneOffPaymentSchemaFormat from(final DN00PaymentID id) {
		return EnumSet.allOf(DN00OneOffPaymentSchemaFormat.class)
					  .stream()
					  .filter(f -> f.matches(id))
					  .findFirst()
					  .orElseThrow(() -> new IllegalArgumentException("no format found for id: " + id));
	}
}
