package edu.course.lab06.software;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;

public final class TaskAnalytics {

    private TaskAnalytics() {
    }

    public static Map<TaskStatus, Integer> countByStatus(List<ProjectTask> tasks) {
        Objects.requireNonNull(tasks, "tasks");
        Map<TaskStatus, Integer> result = new EnumMap<>(TaskStatus.class);
        for (ProjectTask task : tasks) {
            result.merge(task.getStatus(), 1, Integer::sum);
        }
        return result;
    }

    public static Set<String> uniqueCategories(List<ProjectTask> tasks) {
        Objects.requireNonNull(tasks, "tasks");
        Set<String> result = new TreeSet<>();
        for (ProjectTask task : tasks) {
            result.add(task.getCategory());
        }
        return result;
    }

    public static Set<String> uniqueCategoriesInOrder(List<ProjectTask> tasks) {
        Objects.requireNonNull(tasks, "tasks");
        Set<String> result = new LinkedHashSet<>();
        for (ProjectTask task : tasks) {
            result.add(task.getCategory());
        }
        return result;
    }

    public static List<ProjectTask> sortedByEffortAndId(List<ProjectTask> tasks) {
        Objects.requireNonNull(tasks, "tasks");
        List<ProjectTask> copy = new ArrayList<>(tasks);
        copy.sort(Comparator
                .comparingInt(ProjectTask::getEffort)
                .thenComparingLong(ProjectTask::getId));
        return copy;
    }
}