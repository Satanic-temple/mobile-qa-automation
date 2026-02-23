#!/bin/bash

set -e

STAGE_NAME=$1
PROPERTIES_FILE="./src/main/resources/config/data.properties"

if [[ ! -f "$PROPERTIES_FILE" ]]; then
  echo "Error: $PROPERTIES_FILE not found!"
  exit 1

fi

echo "Updating $PROPERTIES_FILE for stage: $STAGE_NAME"

sed -i "s/^browserstack=.*/browserstack=true/" "$PROPERTIES_FILE"

case "$STAGE_NAME" in
  maven-build-step-7Now-android)
    sed -i "s/^platform=.*/platform=android/" "$PROPERTIES_FILE"
    sed -i "s/^test.app=.*/test.app=7Now/" "$PROPERTIES_FILE"
    ;;

  maven-build-step-7Now-iOS)
    sed -i "s/^platform=.*/platform=iOS/" "$PROPERTIES_FILE"
        sed -i "s/^test.app=.*/test.app=7Now/" "$PROPERTIES_FILE"
        ;;

  maven-build-step-7Eleven-android)
      sed -i "s/^platform=.*/platform=android/" "$PROPERTIES_FILE"
      sed -i "s/^test.app=.*/test.app=7Eleven/" "$PROPERTIES_FILE"
      ;;

  maven-build-step-Speedway-android)
      sed -i "s/^platform=.*/platform=Android/" "$PROPERTIES_FILE"
      sed -i "s/^test.app=.*/test.app=SPW/" "$PROPERTIES_FILE"
      ;;

    maven-build-step-Speedway-iOS)
      sed -i "s/^platform=.*/platform=iOS/" "$PROPERTIES_FILE"
          sed -i "s/^test.app=.*/test.app=SPW/" "$PROPERTIES_FILE"
          ;;

  maven-build-step-7Eleven-iOS)
      sed -i "s/^platform=.*/platform=iOS/" "$PROPERTIES_FILE"
          sed -i "s/^test.app=.*/test.app=7Eleven/" "$PROPERTIES_FILE"
          ;;
        *)

          echo "Error: Unknown stage '$STAGE_NAME'"
          exit 1
          ;;
      esac

      echo "Updated $PROPERTIES_FILE Successfully!"
      echo "Final $PROPERTIES_FILE"
      cat "$PROPERTIES_FILE"

