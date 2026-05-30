package com.act.intern.employeedirectory.shared.domain;

import java.time.Instant;
import java.util.UUID;

/**
 * Base interface for all domain events.
 * Domain events represent something that happened in the domain that domain experts care about.
 */
public interface DomainEvent {
    
    /**
     * Unique identifier for this event instance.
     */
    String getEventId();
    
    /**
     * Timestamp when the event occurred.
     */
    Instant getOccurredOn();
    
    /**
     * Type of the event (e.g., "EmployeeCreated", "DepartmentUpdated").
     */
    String getEventType();
    
    /**
     * Base implementation providing common event functionality.
     */
    abstract class AbstractDomainEvent implements DomainEvent {
        private final String eventId;
        private final Instant occurredOn;
        
        protected AbstractDomainEvent() {
            this.eventId = UUID.randomUUID().toString();
            this.occurredOn = Instant.now();
        }
        
        @Override
        public String getEventId() {
            return eventId;
        }
        
        @Override
        public Instant getOccurredOn() {
            return occurredOn;
        }
    }
}
