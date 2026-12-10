package com.coldchain.storage.platform.u202421823.eb7793u202421823.Shared.Application.result;

import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

@NullMarked
public record ApplicationError(
        String code,
        String message,
        @Nullable String details) {

    public ApplicationError(String code, String message) {
        this(code, message, null);
    }

    public static ApplicationError validationError(String fieldOrConcept, String reason) {
        return new ApplicationError(
                "VALIDATION_ERROR",
                "Validation failed: %s".formatted(fieldOrConcept),
                reason);
    }

    public static ApplicationError notFound(String resourceType, String identifier) {
        return new ApplicationError(
                "%s_NOT_FOUND".formatted(resourceType.toUpperCase()),
                "%s not found: %s".formatted(resourceType, identifier),
                null);
    }

    public static ApplicationError businessRuleViolation(String rule, String reason) {
        return new ApplicationError(
                "BUSINESS_RULE_VIOLATION",
                "Business rule violation: %s".formatted(rule),
                reason);
    }


    public static ApplicationError specificBusinessRuleViolation(String ruleCode, String reason) {
        return new ApplicationError(
                "%s_BUSINESS_RULE".formatted(ruleCode.toUpperCase()),
                reason,
                reason);
    }


    public static ApplicationError conflict(String resource, String reason) {
        return new ApplicationError(
                "%s_CONFLICT".formatted(resource.toUpperCase()),
                "Conflict with %s".formatted(resource),
                reason);
    }

    public static ApplicationError concurrencyConflict(String resource, String reason) {
        return new ApplicationError(
                "CONCURRENCY_CONFLICT",
                "Concurrency conflict with %s".formatted(resource),
                reason);
    }

    public static ApplicationError unexpected(String context, String reason) {
        return new ApplicationError(
                "UNEXPECTED_ERROR",
                "Unexpected error in %s".formatted(context),
                reason);
    }
}
