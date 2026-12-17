package org.example;

public class DraftState implements DocumentState {

    @Override
    public void edit(Document document, String content) {
        document.setContent(content);
    }

    @Override
    public void submit(Document document) {
        document.setState(new InReviewState());
    }

    @Override
    public void approve(Document document) {
        throw new IllegalStateException("Cannot approve a draft document");
    }

    @Override
    public void reject(Document document) {
        throw new IllegalStateException("Cannot reject a draft document");
    }

    @Override
    public void unpublish(Document document) {
        throw new IllegalStateException("Cannot unpublish a draft document");
    }

    @Override
    public DocumentStatus getStatus() {
        return DocumentStatus.DRAFT;
    }
}