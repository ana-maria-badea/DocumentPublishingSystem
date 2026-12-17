package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DocumentTest {

    @Test
    void newDocumentStartsInDraft() {
        Document doc = new Document("Title", "Original");

        assertEquals(DocumentStatus.DRAFT, doc.getStatus());
        assertEquals("Title", doc.getTitle());
        assertEquals("Original", doc.getContent());
    }

    // Draft state

    @Test
    void editDraft() {
        Document doc = new Document("Title", "Original");

        doc.edit("Updated");

        assertEquals(DocumentStatus.DRAFT, doc.getStatus());
        assertEquals("Updated", doc.getContent());
    }

    @Test
    void submitDraft() {
        Document doc = new Document("Title", "Original");

        doc.submit();

        assertEquals(DocumentStatus.IN_REVIEW, doc.getStatus());
        assertEquals("Original", doc.getContent());
    }

    @Test
    void approveDraft() {
        Document doc = new Document("Title", "Original");

        assertThrows(IllegalStateException.class, doc::approve);

        assertEquals(DocumentStatus.DRAFT, doc.getStatus());
        assertEquals("Title", doc.getTitle());
        assertEquals("Original", doc.getContent());
    }

    @Test
    void rejectDraft() {
        Document doc = new Document("Title", "Original");

        assertThrows(IllegalStateException.class, doc::reject);

        assertEquals(DocumentStatus.DRAFT, doc.getStatus());
        assertEquals("Title", doc.getTitle());
        assertEquals("Original", doc.getContent());
    }

    @Test
    void unpublishDraft() {
        Document doc = new Document("Title", "Original");

        assertThrows(IllegalStateException.class, doc::unpublish);

        assertEquals(DocumentStatus.DRAFT, doc.getStatus());
        assertEquals("Title", doc.getTitle());
        assertEquals("Original", doc.getContent());
    }

    // InReview state

    @Test
    void editInReview() {
        Document doc = new Document("Title", "Original");
        doc.submit();

        assertThrows(IllegalStateException.class,
                () -> doc.edit("Updated"));

        assertEquals(DocumentStatus.IN_REVIEW, doc.getStatus());
        assertEquals("Title", doc.getTitle());
        assertEquals("Original", doc.getContent());
    }

    @Test
    void submitInReview() {
        Document doc = new Document("Title", "Original");
        doc.submit();

        assertThrows(IllegalStateException.class, doc::submit);

        assertEquals(DocumentStatus.IN_REVIEW, doc.getStatus());
        assertEquals("Title", doc.getTitle());
        assertEquals("Original", doc.getContent());
    }

    @Test
    void approveInReview() {
        Document doc = new Document("Title", "Original");
        doc.submit();

        doc.approve();

        assertEquals(DocumentStatus.PUBLISHED, doc.getStatus());
        assertEquals("Original", doc.getContent());
    }

    @Test
    void rejectInReview() {
        Document doc = new Document("Title", "Original");
        doc.submit();

        doc.reject();

        assertEquals(DocumentStatus.DRAFT, doc.getStatus());
        assertEquals("Original", doc.getContent());
    }

    @Test
    void unpublishInReview() {
        Document doc = new Document("Title", "Original");
        doc.submit();

        assertThrows(IllegalStateException.class, doc::unpublish);

        assertEquals(DocumentStatus.IN_REVIEW, doc.getStatus());
        assertEquals("Title", doc.getTitle());
        assertEquals("Original", doc.getContent());
    }

    // Published state

    @Test
    void editPublished() {
        Document doc = new Document("Title", "Original");
        doc.submit();
        doc.approve();

        assertThrows(IllegalStateException.class,
                () -> doc.edit("Updated"));

        assertEquals(DocumentStatus.PUBLISHED, doc.getStatus());
        assertEquals("Title", doc.getTitle());
        assertEquals("Original", doc.getContent());
    }

    @Test
    void submitPublished() {
        Document doc = new Document("Title", "Original");
        doc.submit();
        doc.approve();

        assertThrows(IllegalStateException.class, doc::submit);

        assertEquals(DocumentStatus.PUBLISHED, doc.getStatus());
        assertEquals("Title", doc.getTitle());
        assertEquals("Original", doc.getContent());
    }

    @Test
    void approvePublished() {
        Document doc = new Document("Title", "Original");
        doc.submit();
        doc.approve();

        assertThrows(IllegalStateException.class, doc::approve);

        assertEquals(DocumentStatus.PUBLISHED, doc.getStatus());
        assertEquals("Title", doc.getTitle());
        assertEquals("Original", doc.getContent());
    }

    @Test
    void rejectPublished() {
        Document doc = new Document("Title", "Original");
        doc.submit();
        doc.approve();

        assertThrows(IllegalStateException.class, doc::reject);

        assertEquals(DocumentStatus.PUBLISHED, doc.getStatus());
        assertEquals("Title", doc.getTitle());
        assertEquals("Original", doc.getContent());
    }

    @Test
    void unpublishPublished() {
        Document doc = new Document("Title", "Original");
        doc.submit();
        doc.approve();

        doc.unpublish();

        assertEquals(DocumentStatus.DRAFT, doc.getStatus());
        assertEquals("Original", doc.getContent());
    }

    // Additional tests

    @Test
    void completePublishingCycle() {
        Document doc = new Document("Title", "Version 1");

        doc.edit("Version 2");
        doc.submit();
        assertEquals(DocumentStatus.IN_REVIEW, doc.getStatus());

        doc.reject();
        assertEquals(DocumentStatus.DRAFT, doc.getStatus());

        doc.edit("Version 3");
        doc.submit();
        doc.approve();

        assertEquals(DocumentStatus.PUBLISHED, doc.getStatus());
        assertEquals("Version 3", doc.getContent());

        doc.unpublish();
        assertEquals(DocumentStatus.DRAFT, doc.getStatus());
        assertEquals("Version 3", doc.getContent());

        doc.edit("Version 4");
        assertEquals("Version 4", doc.getContent());
        assertEquals("Title", doc.getTitle());
    }

    @Test
    void independentDocuments() {
        Document doc1 = new Document("First", "Content 1");
        Document doc2 = new Document("Second", "Content 2");

        doc1.submit();
        doc1.approve();

        doc2.edit("Updated content");

        assertEquals(DocumentStatus.PUBLISHED, doc1.getStatus());
        assertEquals(DocumentStatus.DRAFT, doc2.getStatus());

        assertEquals("Content 1", doc1.getContent());
        assertEquals("Updated content", doc2.getContent());
    }
}