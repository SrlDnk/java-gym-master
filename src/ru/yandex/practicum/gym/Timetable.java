package ru.yandex.practicum.gym;

import java.util.*;

public class Timetable {

    private Map<DayOfWeek, TreeMap<TimeOfDay, List<TrainingSession>>> timetable;

    public Timetable() {
        timetable = new HashMap<>();
        for (DayOfWeek day : DayOfWeek.values()) {
            timetable.put(day, new TreeMap<TimeOfDay, List<TrainingSession>>());
        }
    }

    public void addNewTrainingSession(TrainingSession trainingSession) {
        DayOfWeek day = trainingSession.getDayOfWeek();
        TimeOfDay time = trainingSession.getTimeOfDay();
        TreeMap<TimeOfDay, List<TrainingSession>> dayMap = timetable.get(day);
        if (!dayMap.containsKey(time)) {
            dayMap.put(time, new ArrayList<TrainingSession>());
        }
        dayMap.get(time).add(trainingSession);
    }

    public List<TrainingSession> getTrainingSessionsForDay(DayOfWeek dayOfWeek) {
        TreeMap<TimeOfDay, List<TrainingSession>> dayMap = timetable.get(dayOfWeek);
        List<TrainingSession> result = new ArrayList<TrainingSession>();
        for (TimeOfDay time : dayMap.navigableKeySet()) {
            result.addAll(dayMap.get(time));
        }
        return result;
    }

    public List<TrainingSession> getTrainingSessionsForDayAndTime(DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {
        TreeMap<TimeOfDay, List<TrainingSession>> dayMap = timetable.get(dayOfWeek);
        if (dayMap.containsKey(timeOfDay)) {
            return new ArrayList<TrainingSession>(dayMap.get(timeOfDay));
        }
        return new ArrayList<TrainingSession>();
    }

    public List<CounterOfTrainings> getCountByCoaches() {
        Map<Coach, Integer> counter = new HashMap<Coach, Integer>();
        for (DayOfWeek day : timetable.keySet()) {
            TreeMap<TimeOfDay, List<TrainingSession>> dayMap = timetable.get(day);
            for (TimeOfDay time : dayMap.keySet()) {
                for (TrainingSession session : dayMap.get(time)) {
                    Coach coach = session.getCoach();
                    if (!counter.containsKey(coach)) {
                        counter.put(coach, 0);
                    }
                    counter.put(coach, counter.get(coach) + 1);
                }
            }
        }

        List<CounterOfTrainings> result = new ArrayList<CounterOfTrainings>();
        for (Coach coach : counter.keySet()) {
            result.add(new CounterOfTrainings(coach, counter.get(coach)));
        }

        for (int i = 0; i < result.size(); i++) {
            for (int j = i + 1; j < result.size(); j++) {
                if (result.get(i).getCount() < result.get(j).getCount()) {
                    CounterOfTrainings temp = result.get(i);
                    result.set(i, result.get(j));
                    result.set(j, temp);
                }
            }
        }
        return result;
    }
}
