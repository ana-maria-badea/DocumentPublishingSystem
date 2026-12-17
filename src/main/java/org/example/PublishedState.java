package org.example;

public class PublishedState implements DocumentState {

    @Override
    public void edit(Document document, String content) {
        throw new IllegalStateException("Cannot edit a published document");
    }

    @Override
    public void submit(Document document) {
        throw new IllegalStateException("Document is already published");
    }

    @Override
    public void approve(Document document) {
        throw new IllegalStateException("Document is already approved");
    }

    @Override
    public void reject(Document document) {
        throw new IllegalStateException("Cannot reject a published document");
    }

    @Override
    public void unpublish(Document document) {
        document.setState(new DraftState());
    }

    @Override
    public DocumentStatus getStatus() {
        return DocumentStatus.PUBLISHED;
    }
}