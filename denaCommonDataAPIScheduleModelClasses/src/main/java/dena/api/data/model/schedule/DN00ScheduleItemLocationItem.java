package dena.api.data.model.schedule;

import dena.api.data.model.oids.DN00DataScheduleIDs.DN00IsScheduleItemGeoID;
import r01f.objectstreamer.annotations.MarshallField;
import r01f.objectstreamer.annotations.MarshallField.MarshallFieldAsXml;
import r01f.objectstreamer.annotations.MarshallType;

@MarshallType(as="scheduleItemLocationItem")
public record DN00ScheduleItemLocationItem<I extends DN00IsScheduleItemGeoID>(// identifier
																			  @MarshallField(as="id",
																							 whenXml=@MarshallFieldAsXml(attr=true))
																			  I id,
																			  // official name
																			  @MarshallField(as="name",escape=true,
																					  		 whenXml=@MarshallFieldAsXml(asParentElementValue=true))
																			  String name) {
	public DN00ScheduleItemLocationItem(final I id) {
		this(id,
			 null);
	}
	public DN00ScheduleItemLocationItem(final String officialName) {
		this(null,
			 officialName);
	}
	public static <I extends DN00IsScheduleItemGeoID> DN00ScheduleItemLocationItem<I> of(final I id) {
		return new DN00ScheduleItemLocationItem<>(id);
	}
}
