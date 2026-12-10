package com.coldchain.storage.platform.u202421823.eb7793u202421823.Shared.Infrastructure.persistence.jpa.configuration.strategy;

import io.github.encryptorcode.pluralize.Pluralize;
import org.hibernate.boot.model.naming.Identifier;
import org.hibernate.boot.model.naming.PhysicalNamingStrategy;
import org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;

import java.util.Locale;

public class SnakeCaseWithPluralizedTablePhysicalNamingStrategy implements PhysicalNamingStrategy {

    @Override
    public Identifier toPhysicalCatalogName(Identifier logicalName, JdbcEnvironment jdbcEnvironment) {
        return toSnakeCase(logicalName);
    }

    @Override
    public Identifier toPhysicalSchemaName(Identifier logicalName, JdbcEnvironment jdbcEnvironment) {
        return toSnakeCase(logicalName);
    }

    @Override
    public Identifier toPhysicalTableName(Identifier logicalName, JdbcEnvironment jdbcEnvironment) {
        return toSnakeCase(toPlural(stripEntitySuffix(logicalName)));
    }

    @Override
    public Identifier toPhysicalSequenceName(Identifier logicalName, JdbcEnvironment jdbcEnvironment) {
        return toSnakeCase(logicalName);
    }

    @Override
    public Identifier toPhysicalColumnName(Identifier logicalName, JdbcEnvironment jdbcEnvironment) {
        return toSnakeCase(logicalName);
    }

    private Identifier stripEntitySuffix(Identifier identifier) {
        if (identifier == null || identifier.getText() == null) {
            return identifier;
        }
        String text = identifier.getText();
        if (text.endsWith("PersistenceEntity") && text.length() > "PersistenceEntity".length()) {
            text = text.substring(0, text.length() - "PersistenceEntity".length());
        } else if (text.endsWith("Entity") && text.length() > "Entity".length()) {
            text = text.substring(0, text.length() - "Entity".length());
        }
        return Identifier.toIdentifier(text, identifier.isQuoted());
    }

    private Identifier toSnakeCase(Identifier identifier) {
        if (identifier == null || identifier.getText() == null) {
            return identifier;
        }
        String snake = identifier.getText()
                .replaceAll("([A-Z]+)([A-Z][a-z])", "$1_$2")
                .replaceAll("([a-z0-9])([A-Z])", "$1_$2")
                .toLowerCase(Locale.ROOT);
        return Identifier.toIdentifier(snake, identifier.isQuoted());
    }

    private Identifier toPlural(Identifier identifier) {
        if (identifier == null || identifier.getText() == null || identifier.getText().isBlank()) {
            return identifier;
        }
        String snake = toSnakeCase(identifier).getText();
        int lastUnderscore = snake.lastIndexOf('_');
        String prefix = lastUnderscore >= 0 ? snake.substring(0, lastUnderscore + 1) : "";
        String lastWord = lastUnderscore >= 0 ? snake.substring(lastUnderscore + 1) : snake;
        String pluralLastWord = Pluralize.plural(lastWord);
        return Identifier.toIdentifier(prefix + pluralLastWord, identifier.isQuoted());
    }
}
