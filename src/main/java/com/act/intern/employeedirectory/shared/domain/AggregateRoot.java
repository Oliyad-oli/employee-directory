package com.act.intern.employeedirectory.shared.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Base class for all Aggregate Roots in the domain.
 * Aggregates are clusters of domain objects that can be treated as a single unit.
 * The aggregate root is the only member of the aggregate that outside objects are allowed to hold references to.
 */
public abstract class AggregateRoot<ID> {
    
    private final List<DomainEvent> domainEvents = new ArrayList<>();
    
    /**
     * Register a domain event that occurred within this aggregate.
     * Events will be published after the aggregate is successfully persisted.
     */
    protected void registerEvent(DomainEvent event) {
        this.domainEvents.add(event);
    }
    
    /**
     * Get all domain events that have been registered.
     * This method is typically called by the infrastructure layer to publish events.
     */
    public List<DomainEvent> getDomainEvents() {
        return Collections.unmodifiableList(domainEvents);
    }
    
    /**
     * Clear all domain events.
     * This method should be called after events have been published.
     */
    public void clearDomainEvents() {
        this.domainEvents.clear();
    }
    
    /**
     * Get the unique identifier of this aggregate root.
     */
    public abstract ID getId();
}
