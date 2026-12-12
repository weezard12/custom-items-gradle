#!/bin/sh
# Runs ./gradlew for a build-releases job.
#
# - Maven Central is read through a mirror (.github/gradle/maven-central-mirror.gradle),
#   because repo.maven.apache.org rate-limits the jobs when they start together.
# - When Gradle fails, its error summary is repeated as a workflow annotation, so the
#   cause shows on the run's summary page without opening the full log.
log=$(mktemp)
./gradlew --init-script .github/gradle/maven-central-mirror.gradle "$@" > "$log" 2>&1
status=$?
cat "$log"
if [ "$status" -ne 0 ]; then
    summary=$(grep -E -A15 'What went wrong|error:|Could not|FAILED' "$log" | head -n 60 \
        | awk 'BEGIN { ORS = "" } { gsub(/%/, "%25"); gsub(/\r/, "%0D"); print $0 "%0A" }')
    echo "::error title=./gradlew $*::$summary"
fi
rm -f "$log"
exit "$status"
