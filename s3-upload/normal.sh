#!/bin/bash
set -e

echo "==============================="
echo "      S3 UPLOAD: NORMAL RUN    "
echo "==============================="

# Load persisted IPA_PATH
if [ -f ipa_env.sh ]; then
  source ipa_env.sh
fi

if [ -z "$IPA_PATH_2" ] || [ ! -f "$IPA_PATH_2" ]; then
  echo "ERROR: IPA file missing: $IPA_PATH_2"
  exit 1
fi

# Original IPA filename
IPA_FILENAME=$(basename "$IPA_PATH_2")

# ===== GET IPA SOURCE UPLOAD DATE FROM S3 =====
SOURCE_KEY="${IOS_IPA_S3_PATH#s3://7now-sre-team/}"
UPLOAD_TS=$(aws s3api head-object \
  --bucket "$S3_BUCKET" \
  --key "$SOURCE_KEY" \
  --query "LastModified" --output text)
UPLOAD_DATE=$(date -d "$UPLOAD_TS" +"%B %d, %Y")

echo "Source IPA upload date (from S3 metadata): $UPLOAD_DATE"

# Folder name will use IPA + upload date
IPA_FOLDER_NAME="${IPA_FILENAME}_${UPLOAD_DATE// /_}"

# MODULE is now directly passed from the pipeline stage (CI_MODULE)
echo "Using CI_MODULE: $CI_MODULE"

# Release folder next month
CURRENT_MONTH=$(date +%m)
CURRENT_YEAR=$(date +%Y)
NEXT_MONTH=$((10#$CURRENT_MONTH + 1))
NEXT_YEAR=$CURRENT_YEAR
[ "$NEXT_MONTH" -eq 13 ] && NEXT_MONTH=1 && NEXT_YEAR=$((CURRENT_YEAR+1))
NEXT_MONTH_NAME=$(date -d "${NEXT_YEAR}-${NEXT_MONTH}-01" +%b)
RELEASE_FOLDER="${NEXT_MONTH_NAME}_Major_Release"

CURRENT_DATE=$(date +%m-%d-%y)

BASE="s3://${S3_BUCKET}/MobileQE-Automation/${RELEASE_FOLDER}/Speedway/iOS/${IPA_FOLDER_NAME}"
MODULE_FOLDER="${BASE}/${CURRENT_DATE}/${CI_MODULE}"

S3_ARTIFACTS="${MODULE_FOLDER}/Artifacts"
S3_BS="${MODULE_FOLDER}/Browserstack-Reports"

# Upload IPA into folder named by IPA + upload date
IPA_DEST="${BASE}/${IPA_FOLDER_NAME}"

echo "S3 IPA PATH: $IPA_DEST"
if aws s3 ls "$IPA_DEST" >/dev/null 2>&1; then
  echo "IPA already exists in S3. Skipping upload."
else
  aws s3 cp "$IPA_PATH_2" "$IPA_DEST"
fi

# Upload artifacts
if [ -d target ]; then
  aws s3 cp target/ "$S3_ARTIFACTS/" --recursive
fi

# Upload BrowserStack reports
if [ -d browserstack-reports ]; then
  aws s3 cp browserstack-reports/ "$S3_BS/" --recursive
else
  echo "Dummy BrowserStack" > browserstack_dummy.txt
  aws s3 cp browserstack_dummy.txt "$S3_BS/dummy.txt"
fi

echo "NORMAL RUN UPLOAD COMPLETE."
