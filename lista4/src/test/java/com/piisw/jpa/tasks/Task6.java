package com.piisw.jpa.tasks;

import com.piisw.jpa.entities.*;
import com.piisw.jpa.repositories.EventRepository;
import org.hibernate.Session;
import org.hibernate.stat.Statistics;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.time.LocalDateTime;
import java.util.List;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

@DataJpaTest
class Task6 {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private EventRepository eventRepository;

    private Statistics statistics;

    @BeforeEach
    void setUp() {
        Session session = entityManager.getEntityManager().unwrap(Session.class);
        statistics = session.getSessionFactory().getStatistics();
        statistics.setStatisticsEnabled(true);
        statistics.clear();
    }

    @Test
    void shouldFetchEventsWithCommentsAndFollowersByUserId_inOneEfficientQuery() {
        Server server = new Server("TestServer", "1.2.3.4");
        entityManager.persist(server);

        RequestEvent event1 = createEvent(server, "Event 1");
        RequestEvent event2 = createEvent(server, "Event 2");
        entityManager.persist(event1);
        entityManager.persist(event2);

        entityManager.persist(createComment(event1, "C1"));
        entityManager.persist(createComment(event1, "C2"));
        entityManager.persist(createComment(event2, "C3"));

        entityManager.persist(createFollower(event1, "testUser"));
        entityManager.persist(createFollower(event1, "testUser"));
        entityManager.persist(createFollower(event2, "otherUser"));

        entityManager.flush();
        entityManager.clear();

        statistics.clear();

        List<Event> result =
                eventRepository.findEventsWithDetailsByFollowerUserId("testUser");

        assertThat(result, hasSize(1));

        Event event = result.get(0);

        assertThat(event.getDescription(), is("Event 1"));
        assertThat(event.getTime(), notNullValue());
        assertThat(event.isAnalysisRequired(), is(false));

        assertThat(event.getComments(), hasSize(2));
        assertThat(
                event.getComments().stream().map(Comment::getContent).toList(),
                containsInAnyOrder("C1", "C2")
        );

        assertThat(event.getFollowers(), hasSize(2));
        assertThat(
                event.getFollowers().stream()
                        .allMatch(f -> f.getSubscriptionDate() != null),
                is(true)
        );

        long queries = statistics.getPrepareStatementCount();

        assertThat(
                "N+1 detected",
                queries,
                lessThanOrEqualTo(2L)
        );
    }


    private RequestEvent createEvent(Server server, String desc) {
        RequestEvent e = new RequestEvent();
        e.setTime(LocalDateTime.now());
        e.setDuration(100);
        e.setMethod(HttpMethod.GET);
        e.setDescription(desc);
        e.setAnalysisRequired(false);
        e.setServer(server);
        return e;
    }

    private Comment createComment(Event event, String content) {
        Comment c = new Comment();
        c.setContent(content);
        c.setEvent(event);
        return c;
    }

    private Follower createFollower(Event event, String userId) {
        Follower f = new Follower();
        f.setUserId(userId);
        f.setSubscriptionDate(LocalDateTime.now());
        f.setEvent(event);
        return f;
    }
}