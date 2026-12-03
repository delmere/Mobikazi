# MobiKazi - SPI 2304 Practical Project One

The app is complete. No code needs to be written or changed.
Choose ONE of the two ways below to get it running.

Login details:   Username: admin    Password: 1234   (type 1234 again in Confirm Password)

-------------------------------------------------------------------------------
OPTION A - Android Studio (runs on the emulator or your phone via USB)
-------------------------------------------------------------------------------
1. Install Android Studio: https://developer.android.com/studio
2. Unzip this file.
3. Android Studio -> File -> Open -> select the "MobiKazi" folder
   (the folder that contains settings.gradle).
4. Wait for the Gradle sync to finish (needs internet the first time; can take
   a few minutes). If asked to upgrade anything, you can click "Don't remind me".
5. Device Manager -> Create Device -> Pixel -> pick any system image -> Finish.
6. Press the green Run button. The app opens on the Login screen.

   To make an installable APK file instead:
   Build -> Build App Bundle(s) / APK(s) -> Build APK(s) -> click "locate".
   Copy app-debug.apk to an Android phone and open it to install.

-------------------------------------------------------------------------------
OPTION B - Get an APK with no Android Studio (GitHub builds it for you)
-------------------------------------------------------------------------------
1. Create a free account at https://github.com and click "New repository".
   Name it MobiKazi, tick "Add a README", click Create.
2. Click "Add file" -> "Upload files" and drag in ALL the contents of the
   unzipped MobiKazi folder (app, gradle, build.gradle, settings.gradle,
   gradle.properties, gradlew, gradlew.bat). Click "Commit changes".
3. The builder file is in a hidden folder that some computers won't drag.
   If you do not see a ".github" folder in your repository, add it by hand:
   "Add file" -> "Create new file", name it exactly
       .github/workflows/build-apk.yml
   and paste in the contents of that file from this zip. Commit.
4. Open the "Actions" tab. A build called "Build MobiKazi APK" runs
   (about 3-5 minutes). When it shows a green tick, click it, scroll to
   "Artifacts" and download "MobiKazi-APK".
5. Unzip it, copy app-debug.apk to an Android phone and open it.
   Allow "Install unknown apps" when the phone asks.

-------------------------------------------------------------------------------
App flow
-------------------------------------------------------------------------------
Login -> Job Application Form (Name, Phone, Address, Education) -> Submit ->
"Welcome to Mkazi" screen with the entered details -> "Proceed to
Questionnaire" (Intent) -> Questionnaire (Gender, Age, Languages + Other).

-------------------------------------------------------------------------------
Screenshots to submit
-------------------------------------------------------------------------------
Code:  app/src/main/java/com/example/mobikazi/ (4 .java files)
       app/src/main/res/layout/ (4 .xml files)
       app/src/main/AndroidManifest.xml
App:   one screenshot of each of the 4 screens while running.
