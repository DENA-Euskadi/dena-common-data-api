package dena.api.data.model.org;

import java.util.Collection;
import java.util.List;

import r01f.locale.LanguageTexts;
import r01f.util.types.collections.CollectionUtils;

public interface DN00HasParticipatingOrgUnits {
/////////////////////////////////////////////////////////////////////////////////////////
//	
/////////////////////////////////////////////////////////////////////////////////////////	
	public Collection<DN00OrgUnitReferenceWithRole> getParticipatingOrgUnits();
/////////////////////////////////////////////////////////////////////////////////////////
//	DEFAULT METHODS
/////////////////////////////////////////////////////////////////////////////////////////	
	public default boolean hasParticipatingOrgUnits() {
		return CollectionUtils.hasData(this.getParticipatingOrgUnits());
	}
	public default DN00OrgUnitReference getParticipatingOrgUnitWithRole(final DN00OrgUnitRole role) {
		if (CollectionUtils.isNullOrEmpty(this.getParticipatingOrgUnits())) return null;
		DN00OrgUnitReferenceWithRole orgUnit = this.getParticipatingOrgUnits()
												   .stream()
											   	   .filter(pou -> pou.getRole().is(role))
											   	   .findFirst()								   	 
											   	   .orElse(null);
		return orgUnit != null ? orgUnit.getOrgUnit() : null;
	}
	public default DN00OrgUnitReference getFirstPaticipatingOrgUnitMatchingAnyOfRoles(final Collection<DN00OrgUnitRole> roles) {
		if (CollectionUtils.isNullOrEmpty(this.getParticipatingOrgUnits())) return null;
		DN00OrgUnitReferenceWithRole orgUnit = this.getParticipatingOrgUnits()
												   .stream()
											   	   .filter(pou -> pou.getRole().isIn(roles))
											   	   .findFirst()								   	 
											   	   .orElse(null);
		return orgUnit != null ? orgUnit.getOrgUnit() : null;
	}
	public default DN00OrgUnitReference getFirstParticipatingOrgUnit() {
		if (CollectionUtils.isNullOrEmpty(this.getParticipatingOrgUnits())) return null;
		return this.getParticipatingOrgUnits()
				   .stream()
				   .findFirst()
				   .map(p -> p.getOrgUnit())
				   .orElse(null);
	}
	public default LanguageTexts getOrgUnitDisplayName() {
		// return the FIRST org unit name (if any)
		return this.getParticipatingOrgUnits() != null 
					? this.getParticipatingOrgUnits()
						  .stream()
						  .findFirst()																	 
						  .map(p -> p.getOrgUnit()
								 	 .getNameByLanguage())
						 .orElse(null)
					 : null;
	}
/////////////////////////////////////////////////////////////////////////////////////////
//	UTIL
/////////////////////////////////////////////////////////////////////////////////////////
	/**
	 * Given a list of [org units] tries to find the first one with the given role
	 * @param hasOrgUnitsList
	 * @param role
	 * @return
	 */
	public static DN00OrgUnitReference getOrgUnitWithRoleWithin(final List<? extends DN00HasParticipatingOrgUnits> hasOrgUnitsList,
																final DN00OrgUnitRole role) {
		if (CollectionUtils.isNullOrEmpty(hasOrgUnitsList)) return null;
		return hasOrgUnitsList.stream()
							  .filter(hou -> hou.hasParticipatingOrgUnits())
							  .map(hou -> hou.getParticipatingOrgUnitWithRole(role))
							  .filter(ounit -> ounit != null)
							  .findFirst()
							  .orElse(null);
	}
	/**
	 * Given a list of [org units] tries to find the first one with any of the given roles
	 * @param orgUnits
	 * @return
	 */
	public static DN00OrgUnitReference getOrgUnitWithRoleWithin(final List<DN00OrgUnitWithRoleFilter<? extends DN00HasParticipatingOrgUnits>> orgUnits) {
		if (CollectionUtils.isNullOrEmpty(orgUnits)) return null;
		return orgUnits.stream()
					   .filter(p -> p.hasOrgUnits.hasParticipatingOrgUnits())
					   .map(p -> {
						   		DN00OrgUnitReference out = null;
						   		if (p.roles != null) {
						   			// if the list of roles is provided, try to find an org unit with any of those roles
					  				out = p.hasOrgUnits.getFirstPaticipatingOrgUnitMatchingAnyOfRoles(p.roles);
						   		} else {
					  				// if no roles are given, try to find any org unit
					  				out = p.hasOrgUnits.getFirstParticipatingOrgUnit();
						   		}
						   		if (out == null 
						   		 && p.returnAnyOrgIfNoMathingRole 
						   		 && p.hasOrgUnits.hasParticipatingOrgUnits()) {
						   			// if no org unit with the given roles is found, but the flag 'returnAnyOrgIfNoMathingRole' is true, return any org unit
						   			return p.hasOrgUnits.getFirstParticipatingOrgUnit();
						   		}
						   		return out;
					   		})
					   .filter(ounit -> ounit != null)
					   .findFirst()
					   .orElse(null);
	}
	public record DN00OrgUnitWithRoleFilter<T extends DN00HasParticipatingOrgUnits>(T hasOrgUnits,
																					List<DN00OrgUnitRole> roles,
																					boolean returnAnyOrgIfNoMathingRole) {
		public DN00OrgUnitWithRoleFilter(final T hasOrgUnits,final DN00OrgUnitRole... roles) {
			this(hasOrgUnits,
			     roles != null ? List.of(roles) : null,
			     true);
		}
		public DN00OrgUnitWithRoleFilter(final T hasOrgUnits) {
			this(hasOrgUnits,
				 (List<DN00OrgUnitRole>)null,
				 true);
		}
		public static <T extends DN00HasParticipatingOrgUnits> DN00OrgUnitWithRoleFilter<T> of(final T hasOrgUnits,final List<DN00OrgUnitRole> roles) {
			return new DN00OrgUnitWithRoleFilter<>(hasOrgUnits,roles,true);
		}
		public static <T extends DN00HasParticipatingOrgUnits> DN00OrgUnitWithRoleFilter<T> of(final T hasOrgUnits,final DN00OrgUnitRole... roles) {
			return new DN00OrgUnitWithRoleFilter<>(hasOrgUnits,roles);
		}
		public static <T extends DN00HasParticipatingOrgUnits> DN00OrgUnitWithRoleFilter<T> of(final T hasOrgUnits) {
			return new DN00OrgUnitWithRoleFilter<>(hasOrgUnits);
		}
	}
}
