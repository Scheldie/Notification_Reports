package com.example.notification.security;

import java.util.UUID;

public interface OwnershipStrategy {
    boolean isOwner(UUID userId, UUID resourceId);
    ResourceType supports();
}
