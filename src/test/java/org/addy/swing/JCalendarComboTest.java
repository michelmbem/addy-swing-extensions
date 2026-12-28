package org.addy.swing;

import java.time.LocalDate;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class JCalendarComboTest {

	private static final LocalDate DATE = LocalDate.of(2026, 5, 1);

	@Test
	void sameDateCanBeSetAgainAfterNull() {
		JCalendarCombo calendarCombo = new JCalendarCombo(DATE);

		calendarCombo.setSelectedDate(null);
		Assertions.assertNull(calendarCombo.getSelectedDate());

		calendarCombo.setSelectedDate(DATE);
		Assertions.assertEquals(DATE, calendarCombo.getSelectedDate());
	}

	@Test
	void sameDateCanBePickedInTheCalendarAfterNull() {
		JCalendarCombo calendarCombo = new JCalendarCombo(DATE);
		calendarCombo.setSelectedDate(null);

		calendarCombo.getCalendar().setSelectedDate(DATE);
		Assertions.assertEquals(DATE, calendarCombo.getSelectedDate());
	}

	@Test
	void clearingTheCalendarClearsTheSelectedDate() {
		JCalendarCombo calendarCombo = new JCalendarCombo();
		calendarCombo.getCalendar().setSelectedDate(DATE);

		calendarCombo.getCalendar().setSelectedDate(null);
		Assertions.assertNull(calendarCombo.getSelectedDate());
	}

	@Test
	void spinnerStaysDisabledWhenADateIsSet() {
		JCalendarCombo calendarCombo = new JCalendarCombo(DATE);
		calendarCombo.setEnabled(false);

		for (LocalDate date : new LocalDate[] { DATE, DATE.plusDays(1) }) {
			calendarCombo.setSelectedDate(null);
			calendarCombo.setSelectedDate(date);
			Assertions.assertFalse(calendarCombo.getSpinner().isEnabled());
		}
	}
}
