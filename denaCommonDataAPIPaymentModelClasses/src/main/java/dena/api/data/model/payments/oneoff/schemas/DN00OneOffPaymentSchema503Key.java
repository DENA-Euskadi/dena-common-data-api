package dena.api.data.model.payments.oneoff.schemas;

import dena.api.data.model.payments.oneoff.schemas.DN00OneOffPaymentSchemaParts.DN00OneOffPaymentBundle;
import dena.api.data.model.payments.oneoff.schemas.DN00OneOffPaymentSchemaParts.DN00OneOffPaymentControlDigits;
import dena.api.data.model.payments.oneoff.schemas.DN00OneOffPaymentSchemaParts.DN00OneOffPaymentGeoAdministrativeUnitLevel2ID;
import dena.api.data.model.payments.oneoff.schemas.DN00OneOffPaymentSchemaParts.DN00OneOffPaymentGeoAdministrativeUnitLevel3ID;
import dena.api.data.model.payments.oneoff.schemas.DN00OneOffPaymentSchemaParts.DN00OneOffPaymentKey;
import dena.api.data.model.payments.oneoff.schemas.DN00OneOffPaymentSchemaParts.DN00OneOffPaymentSubject;
import r01f.types.CanBeRepresentedAsString;
import r01f.types.datetime.Year;

public record DN00OneOffPaymentSchema503Key(DN00OneOffPaymentGeoAdministrativeUnitLevel2ID provincia,
											DN00OneOffPaymentGeoAdministrativeUnitLevel3ID municipio,
											Year ejercicio,
											DN00OneOffPaymentBundle bundle,
											DN00OneOffPaymentSubject tributo,
											DN00OneOffPaymentKey notificacion,
											DN00OneOffPaymentControlDigits digitosControl) 
   implements CanBeRepresentedAsString {
/////////////////////////////////////////////////////////////////////////////////////////
//	CONSTRUCTOR
/////////////////////////////////////////////////////////////////////////////////////////
	public DN00OneOffPaymentSchema503Key(final DN00OneOffPaymentGeoAdministrativeUnitLevel2ID provincia,
										 final DN00OneOffPaymentGeoAdministrativeUnitLevel3ID municipio,
										 final Year ejercicio,
										 final DN00OneOffPaymentBundle bundle,
										 final DN00OneOffPaymentSubject tributo,
										 final DN00OneOffPaymentKey notificacion) {
		this(provincia,municipio,
			 ejercicio,bundle,tributo,notificacion,
			 DN00OneOffPaymentSchema503Key.controlDigitsOf(provincia,municipio,
					 									   ejercicio,bundle,tributo,notificacion));
				
	}
/////////////////////////////////////////////////////////////////////////////////////////
//	AS STRING
/////////////////////////////////////////////////////////////////////////////////////////	
	@Override
	public String asString() {
		return String.join("",	// no separator, just concatenation
						   this.provincia.asString(),this.municipio.asString(),
						   this.ejercicio.asStringInDecade(),	// only the last digit of the year
						   this.bundle.asString(),
						   this.tributo.asString(),
						   this.notificacion.asString(),
						   this.digitosControl.asString());
	}
/////////////////////////////////////////////////////////////////////////////////////////
//	CONTROL DIGITS
/////////////////////////////////////////////////////////////////////////////////////////	
	public boolean validatesControlDigits() {
		return this.digitosControl != null 
			&& this.digitosControl.equals(DN00OneOffPaymentSchema503Key.controlDigitsOf(this.provincia,this.municipio,
																							 this.ejercicio,this.bundle,this.tributo,this.notificacion));
	}
	public static DN00OneOffPaymentControlDigits controlDigitsOf(final DN00OneOffPaymentGeoAdministrativeUnitLevel2ID provincia,
											  					 final DN00OneOffPaymentGeoAdministrativeUnitLevel3ID municipio,
											  					 final Year ejercicio,
											  					 final DN00OneOffPaymentBundle bundle,
											  					 final DN00OneOffPaymentSubject tributo,
											  					 final DN00OneOffPaymentKey notificacion) {
		// TODO compute control digits 
		throw new UnsupportedOperationException("Not implemented yet!");
	}
}
