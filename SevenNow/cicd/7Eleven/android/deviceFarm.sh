#!/bin/bash
projectArn=arn:aws:devicefarm:us-west-2:127566284696:project:d5ca561d-c8ac-43c9-a6a4-00304c94da68
devicepoolArn=arn:aws:devicefarm:us-west-2:127566284696:devicepool:d5ca561d-c8ac-43c9-a6a4-00304c94da68/0e79e4fc-8a36-47d1-a5e9-10272a5b1925


appFile=7Eleven-uat-release.apk
osType=ANDROID_APP
region=us-west-2
testType=APPIUM_JAVA_TESTNG_TEST_PACKAGE
scheduleTypeRun=APPIUM_JAVA_TESTNG
now=$(date +"%Y/%m/%d_%I-%M-%p")
customName="GIT_ANDROID_7ElevenAPP-$now"


echo "=======/ Parameters Passed /======================"
echo "projectArn is $projectArn"
echo "devicepoolArn is $devicepoolArn"
echo "appFile is $appFile"
echo "osType is $osType"
echo "testType is $testType"
echo "=================================================="

echo "copying app-uat-release.apk file from s3"
aws s3 cp s3://7now-sre-team/DeviceFarm-selenium-zip/7ElevenApp/AndroidTests/7Eleven-uat-release.apk 7Eleven-uat-release.apk
appFile=7Eleven-uat-release.apk

# Create upload request for the app
upload_response=$(aws devicefarm create-upload --project-arn $projectArn --name $appFile --type $osType --region $region --output json)
deviceCreateUpload_arn=$(echo $upload_response | jq -r '.upload.arn')
deviceCreateUpload_url=$(echo $upload_response | jq -r '.upload.url')
echo "deviceCreateUpload_arn is $deviceCreateUpload_arn"
echo "deviceCreateUpload_url is $deviceCreateUpload_url"


echo "Upload your app file using the Amazon S3 presigned URL"
curl -T $appFile $deviceCreateUpload_url --verbose

echo "Checking upload status..."
status=""
while [ "$status" != "SUCCEEDED" ] && [ "$status" != "FAILED" ]; do
  upload_status=$(aws devicefarm get-upload --arn $deviceCreateUpload_arn --region $region --output json)
  status=$(echo $upload_status | jq -r '.upload.status')
  echo "Current upload status: $status"
  sleep 10
done

if [ "$status" = "SUCCEEDED" ]; then
  echo "Upload succeeded."
else
  echo "Upload failed. Status: $status"
  exit 1
fi



echo "copy selenium test zip from s3"
aws s3 cp s3://7now-sre-team/DeviceFarm-selenium-zip/7ElevenApp/AndroidTests/zip-with-dependencies.zip zip-with-dependencies.zip
zipFile=zip-with-dependencies.zip
echo $zipFile


echo "creates upload of Appium Java TestNG test package upload"
#zipTestCreateUpload_url=$(aws devicefarm create-upload --project-arn $projectArn --name $zipFile --type $testType --region $region --output json | jq -r '.[].url')
# read zipTestCreateUpload_arn zipTestCreateUpload_url < <(echo $(aws devicefarm create-upload --project-arn $projectArn --name $zipFile --type $testType --region $region --output json | jq -r '.[].arn, .[].url'))
aws devicefarm create-upload --project-arn $projectArn --name $zipFile --type $testType --region $region --output json >> text1
JSON_FILE=./text1
zipTestCreateUpload_arn=$(jq -r '.upload.arn' < $JSON_FILE)
zipTestCreateUpload_url=$(jq -r '.upload.url' < $JSON_FILE)
export zipTestCreateUpload_arn=$zipTestCreateUpload_arn
export zipTestCreateUpload_url=$zipTestCreateUpload_url
echo "zipTestCreateUpload_arn is $zipTestCreateUpload_arn"
echo "zipTestCreateUpload_url is $zipTestCreateUpload_url"

echo "Upload your test scripts package file using the Amazon S3 presigned URL"
curl -T $zipFile $zipTestCreateUpload_url
echo "sleep 1 1/2 min"
sleep 90




echo "Upload your custom test spec"
# testUpload_arn=arn:aws:devicefarm:us-west-2:127566284696:upload:1b53e475-910b-4df4-91ab-20cecda1abea/05afbcb4-ef08-41d9-a678-bd871f89f805
aws devicefarm get-upload --arn $deviceCreateUpload_arn --region us-west-2 --output json




echo "copy  test yml from s3"
aws s3 cp s3://7now-sre-team/DeviceFarm-selenium-zip/7ElevenApp/AndroidTests/711_Core_TestSpec.yml 711_Core_TestSpec.yml
AndriodTestSpec=711_Core_TestSpec.yml
echo "testFile is $AndriodTestSpec"

echo "creates an upload for an Appium Java TestNG custom test spec:"
# read testSpecCreateUpload_arn testSpecCreateUpload_url < <(echo $(aws devicefarm create-upload --name $iOSTestSpec --type APPIUM_JAVA_TESTNG_TEST_SPEC --project-arn $projectArn --region $region --output json | jq -r '.[].arn, .[].url'))
aws devicefarm create-upload --name $AndriodTestSpec --type APPIUM_JAVA_TESTNG_TEST_SPEC --project-arn $projectArn --region $region --output json >> text2
JSON_FILE=./text2
testSpecCreateUpload_arn=$(jq -r '.upload.arn' < $JSON_FILE)
testSpecCreateUpload_url=$(jq -r '.upload.url' < $JSON_FILE)
export testSpecCreateUpload_arn=$testSpecCreateUpload_arn
export testSpecCreateUpload_url=$testSpecCreateUpload_url
echo "testSpecCreateUpload_arn is $testSpecCreateUpload_arn"
echo "testSpecCreateUpload_url is $testSpecCreateUpload_url"

echo "uses curl to upload an Appium JavaTestNG test spec:"
curl -T 711_Core_TestSpec.yml $testSpecCreateUpload_url
echo "sleep 1 min"
sleep 60

echo "check the status of your test spec upload, run get-upload"
spec_upload_status=$(aws devicefarm get-upload --arn $testSpecCreateUpload_arn --region $region --output json | jq -r '.upload.status')
echo "Test spec upload status: $spec_upload_status"

if [ "$spec_upload_status" != "SUCCEEDED" ]; then
  echo "Test spec upload failed. Status: $spec_upload_status"
  exit 1
fi

# Debugging output for the ARNs
echo "deviceCreateUpload_arn: $deviceCreateUpload_arn"
echo "zipTestCreateUpload_arn: $zipTestCreateUpload_arn"
echo "testSpecCreateUpload_arn: $testSpecCreateUpload_arn"



echo "schedule a run in a standard test environment"
#aws devicefarm schedule-run --project-arn $projectArn --app-arn $deviceCreateUpload_arn --device-pool-arn $devicepoolArn --name $osType-$now --test type=$scheduleTypeRun,testPackageArn=$zipTestCreateUpload_arn
aws devicefarm schedule-run --project-arn $projectArn --app-arn $deviceCreateUpload_arn --device-pool-arn $devicepoolArn --name "$customName" --test testSpecArn=$testSpecCreateUpload_arn,type=APPIUM_JAVA_TESTNG,testPackageArn=$zipTestCreateUpload_arn --region $region --debug






