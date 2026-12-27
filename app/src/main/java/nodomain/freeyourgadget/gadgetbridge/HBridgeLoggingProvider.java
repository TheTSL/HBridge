// SPDX-License-Identifier: AGPL-3.0-or-later

package nodomain.freeyourgadget.gadgetbridge;

import org.slf4j.ILoggerFactory;
import org.slf4j.IMarkerFactory;
import org.slf4j.Logger;
import org.slf4j.helpers.BasicMarkerFactory;
import org.slf4j.spi.MDCAdapter;
import org.slf4j.spi.SLF4JServiceProvider;

import ch.qos.logback.classic.Level;
import ch.qos.logback.classic.LoggerContext;
import ch.qos.logback.classic.android.LogcatAppender;
import ch.qos.logback.classic.encoder.PatternLayoutEncoder;
import ch.qos.logback.classic.util.LogbackMDCAdapter;

/** Programmatic logging configuration without APK resource discovery. */
public final class HBridgeLoggingProvider implements SLF4JServiceProvider {
    private LoggerContext context;
    private IMarkerFactory markerFactory;
    private MDCAdapter mdcAdapter;

    @Override
    public void initialize() {
        final long started = android.os.SystemClock.elapsedRealtime();
        context = new LoggerContext();
        context.setName("default");
        markerFactory = new BasicMarkerFactory();
        mdcAdapter = new LogbackMDCAdapter();

        final PatternLayoutEncoder tagEncoder = new PatternLayoutEncoder();
        tagEncoder.setContext(context);
        tagEncoder.setPattern("%logger{80}");
        tagEncoder.start();

        final PatternLayoutEncoder encoder = new PatternLayoutEncoder();
        encoder.setContext(context);
        encoder.setPattern("%msg");
        encoder.start();

        final LogcatAppender appender = new LogcatAppender();
        appender.setContext(context);
        appender.setName("STDOUT");
        appender.setTagEncoder(tagEncoder);
        appender.setEncoder(encoder);
        appender.start();

        final ch.qos.logback.classic.Logger root = context.getLogger(Logger.ROOT_LOGGER_NAME);
        root.setLevel(Level.DEBUG);
        root.addAppender(appender);
        context.start();
        android.util.Log.i("HBridgeStartup", "Programmatic Logback initialized in " + (android.os.SystemClock.elapsedRealtime() - started) + " ms");
    }

    @Override
    public ILoggerFactory getLoggerFactory() { return context; }

    @Override
    public IMarkerFactory getMarkerFactory() { return markerFactory; }

    @Override
    public MDCAdapter getMDCAdapter() { return mdcAdapter; }

    @Override
    public String getRequestedApiVersion() { return "2.0.99"; }
}
