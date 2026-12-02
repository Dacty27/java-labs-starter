package edu.course.lab06.repository;

import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;

class InMemoryRepositoryTest {

    @Test
    void saveAndFind() {
        Repository<Long, String> repo = new InMemoryRepository<>();
        repo.save(1L, "one");
        repo.save(2L, "two");

        assertEquals(Optional.of("one"), repo.findById(1L));
        assertEquals(2, repo.size());
    }

    @Test
    void findAllPreservesInsertionOrder() {
        Repository<Long, String> repo = new InMemoryRepository<>();
        repo.save(30L, "c");
        repo.save(10L, "a");
        repo.save(20L, "b");

        assertEquals(List.of("c", "a", "b"), repo.findAll());
    }

    @Test
    void saveWithSameIdOverwrites() {
        Repository<Long, String> repo = new InMemoryRepository<>();
        repo.save(1L, "old");
        repo.save(1L, "new");
        assertEquals(1, repo.size());
        assertEquals(Optional.of("new"), repo.findById(1L));
    }

    @Test
    void deleteById() {
        Repository<Long, String> repo = new InMemoryRepository<>();
        repo.save(1L, "x");
        assertTrue(repo.deleteById(1L));
        assertFalse(repo.deleteById(1L));
        assertTrue(repo.isEmpty());
    }

    @Test
    void worksWithTwoKeyTypes() {
        Repository<String, Integer> byName = new InMemoryRepository<>();
        byName.save("age", 30);
        assertEquals(Optional.of(30), byName.findById("age"));

        Repository<Long, ProjectTaskStub> byId = new InMemoryRepository<>();
        byId.save(7L, new ProjectTaskStub(7L));
        assertEquals(7L, byId.findById(7L).orElseThrow().id());
    }

    private record ProjectTaskStub(long id) {
    }
}