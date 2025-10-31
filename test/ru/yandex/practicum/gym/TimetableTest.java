package ru.yandex.practicum.gym;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.*;

public class TimetableTest {

    @Test
    void testGetTrainingSessionsForDaySingleSession() {
        Timetable timetable = new Timetable();
        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession session = new TrainingSession(
                group,
                coach,
                DayOfWeek.MONDAY,
                new TimeOfDay(13, 0)
        );

        timetable.addNewTrainingSession(session);

        TreeMap<TimeOfDay, List<TrainingSession>> mondayMap = timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY);
        TreeMap<TimeOfDay, List<TrainingSession>> tuesdayMap = timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY);

        List<TrainingSession> mondayList = new ArrayList<>();
        for (List<TrainingSession> list : mondayMap.values()) {
            mondayList.addAll(list);
        }

        Assertions.assertEquals(1, mondayList.size());
        Assertions.assertTrue(tuesdayMap.isEmpty());
    }

    @Test
    void testGetTrainingSessionsForDayMultipleSessions() {
        Timetable timetable = new Timetable();
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        Group group1 = new Group("Детская акробатика", Age.CHILD, 60);
        Group group2 = new Group("Взрослая акробатика", Age.ADULT, 90);

        TrainingSession s1 = new TrainingSession(group1, coach, DayOfWeek.THURSDAY, new TimeOfDay(13, 0));
        TrainingSession s2 = new TrainingSession(group2, coach, DayOfWeek.THURSDAY, new TimeOfDay(20, 0));

        timetable.addNewTrainingSession(s1);
        timetable.addNewTrainingSession(s2);

        TreeMap<TimeOfDay, List<TrainingSession>> thursdayMap = timetable.getTrainingSessionsForDay(DayOfWeek.THURSDAY);

        List<TrainingSession> thursdayList = new ArrayList<>();
        for (List<TrainingSession> list : thursdayMap.values()) {
            thursdayList.addAll(list);
        }

        Assertions.assertEquals(2, thursdayList.size());
        Assertions.assertEquals(s1, thursdayList.get(0)); // 13:00
        Assertions.assertEquals(s2, thursdayList.get(1)); // 20:00
    }

    @Test
    void testGetTrainingSessionsForDayAndTime() {
        Timetable timetable = new Timetable();
        Group group = new Group("Акробатика", Age.CHILD, 60);
        Coach coach = new Coach("Петров", "Иван", "Сергеевич");

        TrainingSession s1 = new TrainingSession(group, coach, DayOfWeek.MONDAY, new TimeOfDay(13, 0));
        timetable.addNewTrainingSession(s1);

        Assertions.assertEquals(1,
                timetable.getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY, new TimeOfDay(13, 0)).size());
        Assertions.assertTrue(
                timetable.getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY, new TimeOfDay(14, 0)).isEmpty());
    }

    @Test
    void testGetCountByCoaches() {
        Timetable timetable = new Timetable();

        Coach c1 = new Coach("Иванов", "Петр", "Андреевич");
        Coach c2 = new Coach("Смирнов", "Василий", "Кириллович");

        Group g1 = new Group("Детская", Age.CHILD, 60);
        Group g2 = new Group("Взрослая", Age.ADULT, 90);

        timetable.addNewTrainingSession(new TrainingSession(g1, c1, DayOfWeek.MONDAY, new TimeOfDay(10, 0)));
        timetable.addNewTrainingSession(new TrainingSession(g1, c1, DayOfWeek.WEDNESDAY, new TimeOfDay(10, 0)));
        timetable.addNewTrainingSession(new TrainingSession(g2, c2, DayOfWeek.TUESDAY, new TimeOfDay(15, 0)));

        List<CounterOfTrainings> list = timetable.getCountByCoaches();

        Assertions.assertEquals(2, list.size());
        Assertions.assertEquals(c1, list.get(0).getCoach());
        Assertions.assertTrue(list.get(0).getCount() >= list.get(1).getCount());
    }
}