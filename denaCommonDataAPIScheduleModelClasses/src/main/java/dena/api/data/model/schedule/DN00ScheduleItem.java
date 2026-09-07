package dena.api.data.model.schedule;

import java.time.Instant;
import java.time.LocalDateTime;

import dena.api.data.model.DN00DENADataExchangedObjectBase;
import dena.api.data.model.DN00IsDENADataExchangedObject;
import dena.api.data.model.oids.DN00DataScheduleIDs.DN00ScheduleItemID;
import dena.api.data.model.oids.DN00DataScheduleOIDs.DN00ScheduleItemOID;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import r01f.locale.HasLanguageTexts;
import r01f.locale.LanguageTexts;
import r01f.locale.LanguageTextsWrapper;
import r01f.objectstreamer.annotations.MarshallField;
import r01f.objectstreamer.annotations.MarshallField.MarshallFieldAsXml;
import r01f.objectstreamer.annotations.MarshallIgnore;
import r01f.objectstreamer.annotations.MarshallType;
import r01f.types.datetime.DayOfMonth;
import r01f.types.datetime.HourOfDay;
import r01f.types.datetime.MinuteOfHour;
import r01f.types.datetime.MonthOfYear;
import r01f.types.datetime.Year;

@MarshallType(as = "scheduleItem")
@Accessors(prefix="_")
public class DN00ScheduleItem  
	 extends DN00DENADataExchangedObjectBase<DN00ScheduleItemOID,DN00ScheduleItemID,
	 										 DN00ScheduleItem>
  implements DN00IsScheduleDataObject,
  			 DN00IsDENADataExchangedObject {
	
	private static final long serialVersionUID = 4215986993539476021L;
/////////////////////////////////////////////////////////////////////////////////////////
//	FIELDS
/////////////////////////////////////////////////////////////////////////////////////////
////////// Date
	@MarshallField(as="year",
				   whenXml=@MarshallFieldAsXml(attr=true))
	@Getter @Setter private Year _year;

	@MarshallField(as="monthOfYear",
				   whenXml=@MarshallFieldAsXml(attr=true))
	@Getter @Setter private MonthOfYear _monthOfYear;
	
	@MarshallField(as="dayOfMonth",
				   whenXml=@MarshallFieldAsXml(attr=true))
	@Getter @Setter private DayOfMonth _dayOfMonth;
	
////////// Time
	@MarshallField(as="hourOfDay",
				   whenXml=@MarshallFieldAsXml(attr=true))
	@Getter @Setter private HourOfDay _hourOfDay;	
	
	@MarshallField(as="minuteOfHour",
				   whenXml=@MarshallFieldAsXml(attr=true))
	@Getter @Setter private MinuteOfHour _minuteOfHour;
	
////////// Duration minutes (0 if milestone)
	@MarshallField(as="durationMinutes",
				   whenXml=@MarshallFieldAsXml(attr=true))
	@Getter @Setter private int _durationMinutes;
	
////////// Priority
	@MarshallField(as="priority",
				   whenXml=@MarshallFieldAsXml(attr=true))
	@Getter @Setter private DN00ScheduleItemPriority _priority;
	
////////// Subject & details
	@MarshallField(as="subject",
				   whenXml=@MarshallFieldAsXml(attr=true))
	@Getter @Setter private LanguageTexts _subjectByLanguage;
	@MarshallIgnore
	@Getter private final LanguageTextsWrapper<DN00ScheduleItem> _subject = LanguageTextsWrapper.at(this)
																				.wrap(new HasLanguageTexts() {
																							@Override
																							public LanguageTexts get() {
																								return _subjectByLanguage;
																							}
																							@Override
																							public void set(final LanguageTexts langText) {
																								_subjectByLanguage = langText;
																							}
																					  });
	@MarshallField(as="details",
				   whenXml=@MarshallFieldAsXml(attr=true))
	@Getter @Setter private LanguageTexts _detailsByLanguage;
	@MarshallIgnore
	@Getter private final LanguageTextsWrapper<DN00ScheduleItem> _details = LanguageTextsWrapper.at(this)
																				.wrap(new HasLanguageTexts() {
																							@Override
																							public LanguageTexts get() {
																								return _detailsByLanguage;
																							}
																							@Override
																							public void set(final LanguageTexts langText) {
																								_detailsByLanguage = langText;
																							}
																					  });
////////// Location	
	@MarshallField(as="location")
	@Getter @Setter private DN00ScheduleItemLocation _location;
/////////////////////////////////////////////////////////////////////////////////////////
//	
/////////////////////////////////////////////////////////////////////////////////////////
	public void setAt(final LocalDateTime at) {
		this.setYear(Year.of(at));
		this.setMonthOfYear(MonthOfYear.of(at));
		this.setDayOfMonth(DayOfMonth.of(at));
		this.setHourOfDay(HourOfDay.of(at));
		this.setMinuteOfHour(MinuteOfHour.of(at));
	}
	public void setAt(final Instant at) {
		this.setYear(Year.of(at));
		this.setMonthOfYear(MonthOfYear.of(at));
		this.setDayOfMonth(DayOfMonth.of(at));
		this.setHourOfDay(HourOfDay.of(at));
		this.setMinuteOfHour(MinuteOfHour.of(at));
	}
/////////////////////////////////////////////////////////////////////////////////////////
//	
/////////////////////////////////////////////////////////////////////////////////////////	
	public boolean isMilestone() {
		return this.getDurationMinutes() == 0;
	}
/////////////////////////////////////////////////////////////////////////////////////////
//	DISPLAY NAME
/////////////////////////////////////////////////////////////////////////////////////////
	@Override
    public LanguageTexts getDisplayNameByLanguage() {
	     return _subjectByLanguage;
    }
}
