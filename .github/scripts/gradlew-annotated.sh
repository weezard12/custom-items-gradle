#!/bin/sh
# Runs ./gradlew with the given arguments. When Gradle fails, its error summary is
# repeated as a workflow annotation, so the cause shows on the run's summary page and
# in the check run without opening the full log.
log=$(mktemp)
./gradlew "$@" > "$log" 2>&1
status=$?
cat "$log"
if [ "$status" -ne 0 ]; then
    summary=$(grep -E -A15 'What went wrong|error:|Could not|FAILED' "$log" | head -n 60 \
        | awk 'BEGIN { ORS = "" } { gsub(/%/, "%25"); gsub(/\r/, "%0D"); print $0 "%0A" }')
    echo "::error title=./gradlew $*::$summary"
fi
rm -f "$log"
exit "$status"
