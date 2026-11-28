package org.phylospec.validation;

import java.util.Locale;

/**
 * One statistic of one logged column, compared either with a known value or across engines.
 *
 * <p>Written in a manifest as {@code check.<column>.<statistic> = <value>}, where the value is a
 * number (the known answer) or {@code cross-engine}.</p>
 *
 * @param expected the known answer, or {@code null} to compare the engines with each other
 */
public record Check(String column, Statistic statistic, Double expected) {

    public enum Statistic { MEAN, VARIANCE }

    static final String CROSS_ENGINE = "cross-engine";

    /** Parses {@code <column>.<statistic>} and its value. A column name may itself contain dots. */
    static Check parse(String columnAndStatistic, String value) {
        int dot = columnAndStatistic.lastIndexOf('.');
        if (dot <= 0) {
            throw new IllegalArgumentException(
                    "Expected check.<column>.<statistic>, got check." + columnAndStatistic);
        }
        String column = columnAndStatistic.substring(0, dot);
        String statisticName = columnAndStatistic.substring(dot + 1);

        Statistic statistic;
        try {
            statistic = Statistic.valueOf(statisticName.toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(
                    "Unknown statistic '" + statisticName + "' in check." + columnAndStatistic
                            + "; use mean or variance.");
        }

        String trimmed = value.strip();
        Double expected = trimmed.equals(CROSS_ENGINE) ? null : Double.valueOf(trimmed);
        return new Check(column, statistic, expected);
    }

    boolean isCrossEngine() {
        return expected == null;
    }
}
