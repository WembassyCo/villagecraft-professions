#!/bin/sh

# Gradle wrapper script for VillageCraft
# This downloads and runs Gradle automatically

APP_HOME="$(cd "$(dirname "$0")" && pwd)"

# Gradle version
GRADLE_VERSION="8.5"
GRADLE_URL="https://services.gradle.org/distributions/gradle-${GRADLE_VERSION}-bin.zip"

# Cache directory
GRADLE_USER_HOME="${HOME}/.gradle"
WRAPPER_JAR="${APP_HOME}/gradle/wrapper/gradle-wrapper.jar"

# Create wrapper directory
mkdir -p "${APP_HOME}/gradle/wrapper"

# Download wrapper if not exists
if [ ! -f "${WRAPPER_JAR}" ]; then
    echo "Downloading Gradle wrapper..."
    mkdir -p "${APP_HOME}/gradle/wrapper"
    curl -L -o "${WRAPPER_JAR}.tmp" "https://raw.githubusercontent.com/gradle/gradle/v${GRADLE_VERSION}/gradle/wrapper/gradle-wrapper.jar" 2>/dev/null || \
    curl -L -o "${WRAPPER_JAR}.tmp" "https://raw.githubusercontent.com/gradle/gradle/master/gradle/wrapper/gradle-wrapper.jar" 2>/dev/null
    
    if [ -f "${WRAPPER_JAR}.tmp" ]; then
        mv "${WRAPPER_JAR}.tmp" "${WRAPPER_JAR}"
    else
        echo "Failed to download wrapper. Please install Gradle manually."
        exit 1
    fi
fi

# Run with gradle if available
if command -v gradle >/dev/null 2>&1; then
    exec gradle "$@"
fi

# Otherwise try to use system Java to run wrapper
if command -v java >/dev/null 2>&1; then
    exec java -cp "${WRAPPER_JAR}" org.gradle.wrapper.GradleWrapperMain "$@"
else
    echo "Neither Gradle nor Java found. Please install Java 17+."
    exit 1
fi
