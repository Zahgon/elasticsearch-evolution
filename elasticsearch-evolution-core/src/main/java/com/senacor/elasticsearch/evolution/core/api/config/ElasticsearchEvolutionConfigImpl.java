package com.senacor.elasticsearch.evolution.core.api.config;

import com.senacor.elasticsearch.evolution.core.ElasticsearchEvolution;
import com.senacor.elasticsearch.evolution.core.api.migration.MigrationVersion;
import com.senacor.elasticsearch.evolution.core.api.migration.java.ClassProvider;
import com.senacor.elasticsearch.evolution.core.api.migration.java.JavaMigration;
import com.senacor.elasticsearch.evolution.rest.abstraction.EvolutionRestClient;
import lombok.Getter;
import lombok.NonNull;
import org.springframework.boot.context.properties.ConfigurationProperties;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.*;
import static com.senacor.elasticsearch.evolution.core.internal.utils.AssertionUtils.*;
import static java.util.Objects.requireNonNull;

/**
 * Configuration Properties for ElasticsearchEvolution
 *
 * @author Andreas Keefer
 */
@ConfigurationProperties(prefix = "spring.elasticsearch.evolution")
public class ElasticsearchEvolutionConfigImpl implements ElasticsearchEvolutionConfig {

    /**
     * Whether to enable elasticsearch-evolution.
     */
    @Getter
    private boolean enabled = true;

    /**
     * Locations of migrations. Supported is
     * <ul>
     *     <li><code>classpath:some/path</code>: point to a package on the classpath and may contain both SQL and Java-based migrations</li>
     *     <li><code>file:/some/path</code>: point to a directory on the filesystem and may only contain SQL migrations</li>
     * </ul>
     * The location is scanned recursive.
     * <p>
     * NOTE: all scripts in all locations / subdirectories will be flatted and only the version number will be used to
     * order them.
     */
    @Getter
    private List<String> locations = new ArrayList<>(Collections.singletonList("classpath:es/migration"));

    /**
     * Encoding of migration files.
     */
    @Getter
    private Charset encoding = StandardCharsets.UTF_8;

    /**
     * Line separator, used only temporary between reading raw migration file line-by-line and parsing it later.
     * <p>
     * NOTE: Only needed for backward compatibility / checksum stability!
     * <p>
     * Should be one of
     * - '\n' (LF - Linux/Unix/OS X)
     * - '\r' (CR - Classic MAC OS)
     * - '\r\n' (CRLF - Windows)
     */
    @Getter
    private String lineSeparator = "\n";

    /**
     * This content type will be used as default if no contentType header is specified in the header section of a migration script.
     * If no charset is defined, the {@link #encoding} charset is used.
     */
    @Getter
    private String defaultContentType = "application/json; charset=UTF-8";

    /**
     * File name prefix for ES migrations.
     */
    @Getter
    private String esMigrationPrefix = "V";

    /**
     * File name suffix(es) for ES migrations.
     */
    @Getter
    private List<String> esMigrationSuffixes = new ArrayList<>(Collections.singleton(".http"));

    /**
     * Placeholders and their replacements to apply to migration scripts.
     */
    @Getter
    private Map<String, String> placeholders = new HashMap<>();

    /**
     * Prefix of placeholders in migration scripts.
     */
    @Getter
    private String placeholderPrefix = "${";

    /**
     * Suffix of placeholders in migration scripts.
     */
    @Getter
    private String placeholderSuffix = "}";

    /**
     * Perform placeholder replacement in migration scripts.
     */
    @Getter
    private boolean placeholderReplacement = true;

    /**
     * Name of the history index that will be used by elasticsearch-evolution.
     */
    @Getter
    private String historyIndex = "es_evolution";

    /**
     * The maximum query size while validating already executed scripts.
     * This query size have to be higher than the total count of your migration scripts.
     */
    @Getter
    private int historyMaxQuerySize = 1_000;

    /**
     * Whether to fail when a previously applied migration script has been modified after it was applied.
     */
    @Getter
    private boolean validateOnMigrate = true;

    /**
     * Whether to remove a trailing newline in migration scripts.
     * <p>
     * NOTE: This is only needed for backward compatibility / checksum stability!
     */
    @Getter
    private boolean trimTrailingNewlineInMigrations = false;

    /**
     * version to use as a baseline.
     * The baseline version will be the first one applied, the versions below will be ignored.
     */
    @Getter
    private String baselineVersion = "1.0";

    /**
     * Allows migrations to be run “out of order”.
     * <p>
     * If you already have versions 1.0 and 3.0 applied, and now a version 2.0 is found,
     * it will be applied too instead of being rejected.
     */
    @Getter
    private boolean outOfOrder = false;

    @Getter
    @NonNull
    private List<JavaMigration> javaMigrations = new ArrayList<>();

    @Getter
    private ClassProvider<JavaMigration> javaMigrationClassProvider;

    /**
     * Loads this configuration into a new ElasticsearchEvolution instance.
     *
     * @param restClient REST client to interact with Elasticsearch
     * @return The new fully-configured ElasticsearchEvolution instance.
     */
    public ElasticsearchEvolution load(EvolutionRestClient<?> restClient) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Validate this Configuration
     *
     * @return this instance, if validation was successful, otherwise a RuntimeException
     * @throws IllegalStateException if validation failed
     * @throws NullPointerException  if validation failed
     */
    @Override
    public ElasticsearchEvolutionConfig validate() throws IllegalStateException, NullPointerException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ElasticsearchEvolutionConfigImpl setEnabled(boolean enabled) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ElasticsearchEvolutionConfigImpl setLocations(List<String> locations) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ElasticsearchEvolutionConfigImpl setEncoding(Charset encoding) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ElasticsearchEvolutionConfigImpl setLineSeparator(String lineSeparator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ElasticsearchEvolutionConfigImpl setDefaultContentType(String defaultContentType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ElasticsearchEvolutionConfigImpl setHistoryIndex(String historyIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ElasticsearchEvolutionConfigImpl setPlaceholders(Map<String, String> placeholders) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ElasticsearchEvolutionConfigImpl setPlaceholderPrefix(String placeholderPrefix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ElasticsearchEvolutionConfigImpl setPlaceholderSuffix(String placeholderSuffix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ElasticsearchEvolutionConfigImpl setPlaceholderReplacement(boolean placeholderReplacement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ElasticsearchEvolutionConfigImpl setEsMigrationPrefix(String esMigrationPrefix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ElasticsearchEvolutionConfigImpl setEsMigrationSuffixes(List<String> esMigrationSuffixes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ElasticsearchEvolutionConfigImpl setHistoryMaxQuerySize(int historyMaxQuerySize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ElasticsearchEvolutionConfigImpl setValidateOnMigrate(boolean validateOnMigrate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ElasticsearchEvolutionConfigImpl setTrimTrailingNewlineInMigrations(boolean trimTrailingNewlineInMigrations) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ElasticsearchEvolutionConfigImpl setBaselineVersion(String baselineVersion) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ElasticsearchEvolutionConfigImpl setOutOfOrder(boolean outOfOrder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ElasticsearchEvolutionConfigImpl setJavaMigrations(@NonNull List<JavaMigration> javaMigrations) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ElasticsearchEvolutionConfigImpl setJavaMigrationClassProvider(ClassProvider<JavaMigration> javaMigrationClassProvider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
