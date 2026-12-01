package edu.course.lab06.software;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.*;

class TaskAnalyticsTest {
    private final ProjectTask t1 = new ProjectTask(3, "A", "backend", TaskStatus.TODO, 5);
    private final ProjectTask t2 = new ProjectTask(1, "B", "frontend", TaskStatus.DONE, 2);
    private final ProjectTask t3 = new ProjectTask(2, "C", "backend", TaskStatus.TODO, 2);
    private final ProjectTask t4 = new ProjectTask(4, "D", "devops", TaskStatus.IN_PROGRESS, 8);

    private final List<ProjectTask> tasks = List.of(t1, t2, t3, t4);

    @Test
    void countsByStatus() {
        Map<TaskStatus, Integer> counts = TaskAnalytics.countByStatus(tasks);
        assertEquals(2, counts.get(TaskStatus.TODO));
        assertEquals(1, counts.get(TaskStatus.DONE));
        assertEquals(1, counts.get(TaskStatus.IN_PROGRESS));
    }

    @Test
    void uniqueCategoriesAreSortedAndDistinct() {
        Set<String> categories = TaskAnalytics.uniqueCategories(tasks);
        assertEquals(Set.of("backend", "devops", "frontend"), categories);
        assertEquals(List.of("backend", "devops", "frontend"), List.copyOf(categories));
    }

    @Test
    void uniqueCategoriesKeepFirstAppearanceOrder() {
        List<String> ordered = List.copyOf(TaskAnalytics.uniqueCategoriesInOrder(tasks));
        assertEquals(List.of("backend", "frontend", "devops"), ordered);
    }

    @Test
    void sortedListIsNewAndOrderedByEffortThenId() {
        List<ProjectTask> source = new ArrayList<>(tasks);
        List<ProjectTask> sorted = TaskAnalytics.sortedByEffortAndId(source);

        assertNotSame(source, sorted);
        assertEquals(tasks, source, "исходный список не должен меняться");
        assertEquals(List.of(t2, t3, t1, t4), sorted);
    }

    @Test
    void equalEffortFallsBackToId() {
        ProjectTask a = new ProjectTask(10, "X", "c", TaskStatus.TODO, 3);
        ProjectTask b = new ProjectTask(2, "Y", "c", TaskStatus.TODO, 3);
        List<ProjectTask> sorted = TaskAnalytics.sortedByEffortAndId(List.of(a, b));
        assertEquals(List.of(b, a), sorted);
    }
}