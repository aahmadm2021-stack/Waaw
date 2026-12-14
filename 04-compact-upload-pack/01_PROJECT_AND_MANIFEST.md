# Flat Upload Pack — Project Config & Manifest (com.bufallobill.pikatburungributmerdu)

## 1. Entry Points Summary
- **Package ID**: `com.bufallobill.pikatburungributmerdu`
- **Launcher Activity**: `com.wanxing.module_login.ui.activity.LaunchActivity`
- **App Theme**: `@style/AppTheme`
- **Activities (107)**: `com.wanxing.module_login.ui.activity.LaunchActivity`, `com.android.billingclient.api.ProxyBillingActivity`, `com.android.billingclient.api.ProxyBillingActivityV2`, `com.blankj.utilcode.util.UtilsTransActivity`, `com.example.common.view.PreviewBannerImageActivity`, `com.example.common.view.PreviewImageActivity`, `com.example.common.view.web.H5WebActivity`, `com.example.common.view.web.WebActivity`, `com.just.agentweb.AgentActionFragment`, `com.luck.picture.lib.basic.PictureSelectorSupporterActivity`, `com.luck.picture.lib.basic.PictureSelectorTransparentActivity`, `com.pairip.licensecheck.LicenseActivity`, `com.sahooz.library.countrypicker.PickActivity`, `com.showroom.ui.activity.ShowRoomListActivity`, `com.showroom.ui.activity.ShowRoomPreviewActivity`, `com.showroom.ui.activity.ShowRoomSettlementActivity`, `com.showroom.ui.activity.setting.ShowRoomAdminSetActivity`, `com.showroom.ui.activity.setting.ShowRoomBlackListActivity`, `com.showroom.ui.activity.setting.ShowRoomSettingActivity`, `com.voiceroom.ui.activity.AgencyDiamondEarningsActivity`, `com.voiceroom.ui.activity.AgencyEditActivity`, `com.voiceroom.ui.activity.AgencyReviewActivity`, `com.voiceroom.ui.activity.AgencyRoomListActivity`, `com.voiceroom.ui.activity.AgencySettlementDetailsActivity`, `com.voiceroom.ui.activity.AgencySettlementRecordActivity`

## 2. `AndroidManifest.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<manifest
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:versionCode="1000451"
    android:versionName="1.4.5.1"
    android:compileSdkVersion="36"
    android:compileSdkVersionCodename="16"
    android:requiredSplitTypes="base__abi,base__density"
    android:splitTypes=""
    package="com.bufallobill.pikatburungributmerdu"
    platformBuildVersionCode="36"
    platformBuildVersionName="16">
  <uses-sdk android:minSdkVersion="24" android:targetSdkVersion="36" />
  <uses-permission android:name="android.permission.INTERNET" />
  <uses-permission android:name="android.permission.ACCESS_NETWORK_STATE" />
  <uses-permission android:name="android.permission.ACCESS_WIFI_STATE" />
  <uses-permission android:name="android.permission.CHANGE_WIFI_STATE" />
  <uses-permission android:name="android.permission.READ_EXTERNAL_STORAGE" android:maxSdkVersion="32" />
  <uses-permission android:name="android.permission.WRITE_EXTERNAL_STORAGE" android:maxSdkVersion="28" />
  <uses-permission android:name="android.permission.READ_MEDIA_AUDIO" />
  <uses-permission android:name="android.permission.CAMERA" />
  <uses-permission android:name="android.permission.RECORD_AUDIO" />
  <uses-permission android:name="android.permission.READ_PHONE_STATE" />
  <uses-permission android:name="android.permission.FLASHLIGHT" />
  <uses-permission android:name="android.permission.VIBRATE" />
  <uses-permission android:name="android.permission.FOREGROUND_SERVICE" />
  <uses-permission android:name="com.netease.nim.demo.permission.RECEIVE_MSG" />
  <uses-permission android:name="android.permission.ACCESS_WIFI_STATE" />
  <uses-permission android:name="android.permission.RECORD_AUDIO" />
  <uses-permission android:name="android.permission.INTERNET" />
  <uses-permission android:name="android.permission.ACCESS_NETWORK_STATE" />
  <uses-permission android:name="android.permission.CAMERA" />
  <uses-permission android:name="android.permission.BLUETOOTH" />
  <uses-permission android:name="android.permission.BLUETOOTH_CONNECT" />
  <uses-permission android:name="android.permission.MODIFY_AUDIO_SETTINGS" />
  <uses-permission android:name="android.permission.READ_PHONE_STATE" />
  <uses-permission android:name="com.google.android.gms.permission.AD_ID" />
  <uses-feature android:glEsVersion="0x20000" android:required="true" />
  <uses-feature android:name="android.hardware.camera" />
  <uses-feature android:name="android.hardware.camera.autofocus" android:required="false" />
  <uses-feature android:name="android.hardware.screen.portrait" android:required="false" />
  <uses-feature android:name="android.hardware.wifi" android:required="false" />
  <queries>
    <intent>
      <action android:name="android.media.action.IMAGE_CAPTURE" />
    </intent>
    <intent>
      <action android:name="android.intent.action.VIEW" />
      <category android:name="android.intent.category.BROWSABLE" />
      <data android:scheme="https" />
    </intent>
    <package android:name="com.facebook.katana" />
    <intent>
      <action android:name="com.android.vending.billing.InAppBillingService.BIND" />
    </intent>
    <intent>
      <action android:name="com.google.android.apps.play.billingtestcompanion.BillingOverrideService.BIND" />
    </intent>
    <intent>
      <action android:name="android.media.browse.MediaBrowserService" />
    </intent>
  </queries>
  <uses-permission android:name="android.permission.FOREGROUND_SERVICE_MICROPHONE" />
  <uses-permission android:name="android.permission.FOREGROUND_SERVICE_MEDIA_PLAYBACK" />
  <uses-permission android:name="android.permission.WAKE_LOCK" />
  <uses-permission android:name="android.permission.REORDER_TASKS" />
  <uses-permission android:name="android.permission.SYSTEM_ALERT_WINDOW" />
  <uses-permission android:name="android.permission.CHANGE_NETWORK_STATE" />
  <uses-permission android:name="android.permission.POST_NOTIFICATIONS" />
  <uses-permission android:name="com.google.android.c2dm.permission.RECEIVE" />
  <uses-permission android:name="com.android.vending.BILLING" />
  <uses-permission android:name="com.google.android.finsky.permission.BIND_GET_INSTALL_REFERRER_SERVICE" />
  <permission android:name="com.bufallobill.pikatburungributmerdu.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION" android:protectionLevel="0x2" />
  <uses-permission android:name="com.bufallobill.pikatburungributmerdu.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION" />
  <application
      android:name="com.pairip.application.Application"
      android:theme="@style/AppTheme"
      android:label="waaw"
      android:icon="@mipmap/ic_launcher"
      android:allowBackup="true"
      android:supportsRtl="true"
      android:extractNativeLibs="false"
      android:usesCleartextTraffic="true"
      android:networkSecurityConfig="@xml/network_security_config"
      android:roundIcon="@mipmap/ic_launcher_round"
      android:appComponentFactory="androidx.core.app.CoreComponentFactory"
      android:pageSizeCompat="32">
    <property android:name="android.window.PROPERTY_COMPAT_ALLOW_RESTRICTED_RESIZABILITY" android:value="true" />
    <service
        android:name="com.google.android.gms.metadata.ModuleDependencies"
        android:enabled="false"
        android:exported="false">
      <intent-filter>
        <action android:name="com.google.android.gms.metadata.MODULE_DEPENDENCIES" />
      </intent-filter>
      <meta-data android:name="photopicker_activity:0:required" android:value="" />
    </service>
    <provider
        android:name="androidx.core.content.FileProvider"
        android:exported="false"
        android:authorities="com.bufallobill.pikatburungributmerdu.media.fileprovider"
        android:grantUriPermissions="true">
      <meta-data android:name="android.support.FILE_PROVIDER_PATHS" android:resource="@xml/media_file_paths" />
    </provider>
    <meta-data android:name="firebase_crashlytics_collection_enabled" android:value="false" />
    <meta-data android:name="firebase_analytics_collection_enabled" android:value="false" />
    <meta-data android:name="com.facebook.sdk.ApplicationId" android:value="@string/facebook_app_id" />
    <meta-data android:name="com.facebook.sdk.ClientToken" android:value="@string/facebook_client_token" />
    <activity
        android:name="com.facebook.FacebookActivity"
        android:theme="@style/com_facebook_activity_theme"
        android:label="@string/text_app_name"
        android:configChanges="keyboard|keyboardHidden|orientation|screenLayout|screenSize" />
    <activity android:name="com.facebook.CustomTabActivity" android:exported="true">
      <intent-filter>
        <action android:name="android.intent.action.VIEW" />
        <category android:name="android.intent.category.DEFAULT" />
        <category android:name="android.intent.category.BROWSABLE" />
        <data android:scheme="@string/fb_login_protocol_scheme" />
      </intent-filter>
      <intent-filter>
        <action android:name="android.intent.action.VIEW" />
        <category android:name="android.intent.category.DEFAULT" />
        <category android:name="android.intent.category.BROWSABLE" />
        <data android:scheme="fbconnect" android:host="cct.com.bufallobill.pikatburungributmerdu" />
      </intent-filter>
    </activity>
    <service android:name="com.netease.nimlib.service.NimService" android:process=":core" />
    <service android:name="com.netease.nimlib.service.NimService$Aux" android:process=":core" />
    <service
        android:name="com.netease.nimlib.job.NIMJobService"
        android:permission="android.permission.BIND_JOB_SERVICE"
        android:exported="false"
        android:process=":core" />
    <receiver
        android:name="com.netease.nimlib.service.NimReceiver"
        android:exported="false"
        android:process=":core">
      <intent-filter>
        <action android:name="android.net.conn.CONNECTIVITY_CHANGE" />
      </intent-filter>
    </receiver>
    <receiver android:name="com.netease.nimlib.service.ResponseReceiver" />
    <service android:name="com.netease.nimlib.service.ResponseService" />
    <provider
        android:name="com.netease.nimlib.ipc.NIMContentProvider"
        android:exported="false"
        android:process=":core"
        android:authorities="com.bufallobill.pikatburungributmerdu.ipc.provider" />
    <provider
        android:name="com.netease.nimlib.ipc.cp.provider.PreferenceContentProvider"
        android:exported="false"
        android:authorities="com.bufallobill.pikatburungributmerdu.ipc.provider.preference" />
    <meta-data android:name="CHANNEL_NAME" android:value="android_google" />
    <activity
        android:name="com.wanxing.module_login.ui.activity.LaunchActivity"
        android:theme="@style/AppTheme.Launch"
        android:exported="true"
        android:screenOrientation="portrait">
      <intent-filter>
        <action android:name="android.intent.action.MAIN" />
        <category android:name="android.intent.category.LAUNCHER" />
      </intent-filter>
    </activity>
    <activity
        android:name="com.wanxing.module_login.ui.activity.LoginActivity"
        android:theme="@style/AppTheme.Login"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wanxing.module_login.ui.activity.MainActivity"
        android:launchMode="singleTop"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wanxing.module_login.ui.activity.SelectSexActivity"
        android:theme="@style/AppTheme.Login"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wanxing.module_login.ui.activity.PasswordLoginActivity"
        android:theme="@style/AppTheme.Login"
        android:screenOrientation="portrait" />
    <meta-data android:name="io.branch.sdk.BranchKey" android:value="key_live_fEhew7Ow9t0Nz7rj4AcLZilkxCnblDoa" />
    <meta-data android:name="io.branch.sdk.BranchKey.test" android:value="key_test_axcos7Pq4y6SwZAnXqlHYjjasEjecFbv" />
    <meta-data android:name="io.branch.sdk.TestMode" android:value="false" />
    <activity
        android:name="com.wanxing.module_main.ui.activity.RankingActivity"
        android:exported="false"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wanxing.module_main.ui.activity.CpRankingActivity"
        android:exported="false"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wanxing.module_main.ui.activity.PkRankingActivity"
        android:exported="false"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wanxing.module_main.ui.activity.UserInfoActivity"
        android:exported="false"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wanxing.module_main.ui.activity.wall.GiftWallActivity"
        android:exported="false"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wanxing.module_main.ui.activity.wall.MedalsWallActivity"
        android:exported="false"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wanxing.module_main.ui.activity.wall.NameplateWallActivity"
        android:exported="false"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wanxing.module_main.ui.activity.wall.MountWallActivity"
        android:exported="false"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wanxing.module_main.ui.activity.wall.HeadWearWallActivity"
        android:exported="false"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wanxing.module_main.ui.activity.HomeGameMatchActivity"
        android:exported="false"
        android:screenOrientation="portrait" />
    <activity android:name="com.wanxing.module_main.ui.activity.UserListActivity" android:screenOrientation="portrait" />
    <activity android:name="com.wanxing.module_main.ui.activity.VisitorActivity" android:screenOrientation="portrait" />
    <activity android:name="com.wanxing.module_main.ui.activity.SettingsActivity" android:screenOrientation="portrait" />
    <activity android:name="com.wanxing.module_main.ui.activity.AccountSecurityActivity" android:screenOrientation="portrait" />
    <activity android:name="com.wanxing.module_main.ui.activity.PrivacySettingActivity" android:screenOrientation="portrait" />
    <activity android:name="com.wanxing.module_main.ui.activity.LanguageActivity" android:screenOrientation="portrait" />
    <activity android:name="com.wanxing.module_main.ui.activity.NotificationsActivity" android:screenOrientation="portrait" />
    <activity android:name="com.wanxing.module_main.ui.activity.BlackListActivity" android:screenOrientation="portrait" />
    <activity android:name="com.wanxing.module_main.ui.activity.SetPasswordActivity" android:screenOrientation="portrait" />
    <activity android:name="com.wanxing.module_main.ui.activity.EdUserInfoActivity" android:screenOrientation="portrait" />
    <activity android:name="com.wanxing.module_main.ui.activity.UserBackpackActivity" android:screenOrientation="portrait" />
    <activity android:name="com.wanxing.module_main.ui.activity.MallActivity" android:screenOrientation="portrait" />
    <activity
        android:name="com.wanxing.module_main.ui.activity.ResourcePreviewActivity"
        android:theme="@style/TransparentTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wanxing.module_main.ui.activity.NotificationActivity"
        android:exported="false"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wanxing.module_main.ui.activity.ChatNotificationActivity"
        android:exported="false"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wanxing.module_main.ui.activity.ChatReportActivity"
        android:exported="false"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wanxing.module_main.ui.activity.ChatUserSettingActivity"
        android:exported="false"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wanxing.module_main.ui.activity.Chatp2pActivity"
        android:theme="@style/app_theme_chat"
        android:exported="false"
        android:launchMode="singleTask"
        android:screenOrientation="portrait"
        android:configChanges="keyboardHidden"
        android:windowSoftInputMode="stateHidden|adjustResize" />
    <activity
        android:name="com.wanxing.module_main.ui.activity.ChatSearchActivity"
        android:exported="false"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wanxing.module_main.ui.activity.IMPushActivity"
        android:exported="false"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.wanxing.module_main.ui.activity.OfficialMessageActivity"
        android:exported="false"
        android:screenOrientation="portrait" />
    <service android:name="com.netease.nimlib.mixpush.fcm.FCMTokenService" android:exported="false">
      <intent-filter>
        <action android:name="com.google.firebase.INSTANCE_ID_EVENT" />
      </intent-filter>
    </service>
    <meta-data android:name="com.google.firebase.messaging.default_notification_icon" android:resource="@mipmap/notification_small_logo" />
    <activity
        android:name="com.voiceroom.ui.activity.voiceroomPreview.VoiceRoomSetBackgroundActivity"
        android:exported="false"
        android:screenOrientation="portrait" />
    <service
        android:name="com.voiceroom.services.RTCForegroundService"
        android:enabled="true"
        android:foregroundServiceType="0x82" />
    <service
        android:name="com.voiceroom.services.ForegroundService"
        android:enabled="true"
        android:foregroundServiceType="0x2" />
    <activity
        android:name="com.voiceroom.ui.activity.VoiceRoomActivity"
        android:exported="false"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.voiceroom.ui.activity.voiceroomPreview.VoiceRoomPreviewActivity"
        android:exported="false"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.voiceroom.ui.activity.VoiceRoomDebutActivity"
        android:exported="false"
        android:screenOrientation="portrait"
        android:windowSoftInputMode="adjustPan" />
    <activity
        android:name="com.voiceroom.ui.activity.VoiceRoomAdminSetActivity"
        android:exported="false"
        android:screenOrientation="portrait" />
    <service
        android:name="com.voiceroom.services.VoiceRoomService"
        android:exported="false"
        android:stopWithTask="true" />
    <activity
        android:name="com.voiceroom.ui.activity.ApplyAgencyActivity"
        android:exported="false"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.voiceroom.ui.activity.JoinAgencyActivity"
        android:exported="false"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.voiceroom.ui.activity.agency.AgencyInfoActivity"
        android:exported="false"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.voiceroom.ui.activity.agency.AgencySettingsActivity"
        android:exported="false"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.voiceroom.ui.activity.AgencyEditActivity"
        android:exported="false"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.voiceroom.ui.activity.agency.AgencyMembersActivity"
        android:exported="false"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.voiceroom.ui.activity.AgencyRoomListActivity"
        android:exported="false"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.voiceroom.ui.activity.AgencyDiamondEarningsActivity"
        android:exported="false"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.voiceroom.ui.activity.AgencySettlementRecordActivity"
        android:exported="false"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.voiceroom.ui.activity.AgencySettlementDetailsActivity"
        android:exported="false"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.voiceroom.ui.activity.AgencyReviewActivity"
        android:exported="false"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.voiceroom.ui.activity.music.MusicListActivity"
        android:exported="false"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.voiceroom.ui.activity.VoiceRoomRoomSetActivity"
        android:exported="false"
        android:screenOrientation="portrait"
        android:windowSoftInputMode="adjustPan" />
    <activity
        android:name="com.voiceroom.ui.activity.VoiceRoomWalletActivity"
        android:exported="false"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.voiceroom.ui.activity.VoiceRoomBlackListActivity"
        android:exported="false"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.voiceroom.ui.activity.VoiceRoomBackgroundActivity"
        android:exported="false"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.voiceroom.ui.activity.VoiceRoomVipActivity"
        android:exported="false"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.voiceroom.ui.activity.VoiceRoomMyLevelActivity"
        android:exported="false"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.voiceroom.ui.activity.TransactionDetailsActivity"
        android:exported="false"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.voiceroom.ui.activity.RoomModeSetActivity"
        android:exported="false"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.voiceroom.ui.activity.SearchVoiceRoomActivity"
        android:exported="false"
        android:screenOrientation="portrait"
        android:windowSoftInputMode="stateVisible" />
    <activity
        android:name="com.voiceroom.ui.activity.RewardDetailListActivity"
        android:exported="false"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.voiceroom.ui.activity.VoiceRoomInviteActivity"
        android:exported="false"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.voiceroom.ui.activity.VoiceRoomInviteDetailsActivity"
        android:exported="false"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.voiceroom.ui.activity.AgencySignCeremonyActivity"
        android:exported="false"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.voiceroom.ui.activity.agency.AgencyWithdrawActivity"
        android:exported="false"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.voiceroom.ui.activity.cp.CPDetailActivity"
        android:exported="false"
        android:screenOrientation="portrait"
        android:windowSoftInputMode="adjustPan" />
    <activity
        android:name="com.voiceroom.ui.activity.agency.AgencySearchDetailsActivity"
        android:exported="false"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.voiceroom.ui.activity.RoomSelectLabelActivity"
        android:exported="false"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.voiceroom.ui.activity.agency.AgencyMasterAndMemberDetailsActivity"
        android:exported="false"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.voiceroom.ui.activity.agency.AgencyTransferActivity"
        android:exported="false"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.voiceroom.ui.activity.agency.AgencyWithdrawMethodActivity"
        android:exported="false"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.voiceroom.ui.activity.agency.AgencyWithdrawPersonalConfirmAgainActivity"
        android:exported="false"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.voiceroom.ui.activity.agency.AgencyWithdrawAgentConfirmAgainActivity"
        android:exported="false"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.voiceroom.ui.activity.agency.AgencyMemberWithdrawRecordActivity"
        android:exported="false"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.voiceroom.ui.activity.agency.AgencyMembersSearchActivity"
        android:exported="false"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.voiceroom.ui.activity.agency.AgencyCreateActivity"
        android:exported="false"
        android:screenOrientation="portrait"
        android:windowSoftInputMode="adjustPan" />
    <activity
        android:name="com.voiceroom.ui.activity.agency.AgencyCreateApplyingActivity"
        android:exported="false"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.voiceroom.ui.activity.agency.AgencyInviteMemberActivity"
        android:exported="false"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.voiceroom.ui.activity.music.SelectLocalMusicActivity"
        android:exported="false"
        android:screenOrientation="portrait" />
    <service
        android:name="com.showroom.services.foreground.ForegroundService"
        android:enabled="true"
        android:foregroundServiceType="0x2" />
    <service
        android:name="com.showroom.services.foreground.RTCForegroundService"
        android:enabled="true"
        android:foregroundServiceType="0x82" />
    <activity
        android:name="com.showroom.ui.activity.ShowRoomPreviewActivity"
        android:exported="false"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.showroom.ui.activity.ShowRoomListActivity"
        android:exported="false"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.showroom.ui.activity.ShowRoomSettlementActivity"
        android:exported="false"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.showroom.ui.activity.setting.ShowRoomSettingActivity"
        android:exported="false"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.showroom.ui.activity.setting.ShowRoomBlackListActivity"
        android:exported="false"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.showroom.ui.activity.setting.ShowRoomAdminSetActivity"
        android:exported="false"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.example.common.view.PreviewImageActivity"
        android:exported="false"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.example.common.view.web.WebActivity"
        android:exported="false"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.example.common.view.web.H5WebActivity"
        android:exported="false"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.example.common.view.PreviewBannerImageActivity"
        android:exported="false"
        android:screenOrientation="portrait" />
    <provider
        android:name="com.just.agentweb.AgentWebFileProvider"
        android:exported="false"
        android:authorities="com.bufallobill.pikatburungributmerdu.AgentWebFileProvider"
        android:grantUriPermissions="true">
      <meta-data android:name="android.support.FILE_PROVIDER_PATHS" android:resource="@xml/web_files_public" />
    </provider>
    <activity
        android:name="com.just.agentweb.AgentActionFragment"
        android:theme="@style/actionActivity"
        android:exported="false"
        android:launchMode="standard"
        android:configChanges="keyboardHidden|orientation|screenSize"
        android:windowSoftInputMode="stateAlwaysHidden" />
    <service android:name="com.netease.nimlib.push.net.HeartbeatService" android:process=":core" />
    <meta-data android:name="com.bumptech.glide.integration.okhttp3.OkHttpGlideModule" android:value="GlideModule" />
    <activity
        android:name="com.yalantis.ucrop.UCropActivity"
        android:theme="@style/Theme.AppCompat.Light.NoActionBar"
        android:screenOrientation="portrait"
        android:configChanges="keyboardHidden|orientation|screenSize" />
    <activity
        android:name="com.yalantis.ucrop.UCropMultipleActivity"
        android:theme="@style/Theme.AppCompat.Light.NoActionBar"
        android:screenOrientation="portrait"
        android:configChanges="keyboardHidden|orientation|screenSize" />
    <service
        android:name="androidx.room.MultiInstanceInvalidationService"
        android:exported="false"
        android:directBootAware="true" />
    <provider
        android:name="com.luck.picture.lib.basic.PictureFileProvider"
        android:exported="false"
        android:authorities="com.bufallobill.pikatburungributmerdu.luckProvider"
        android:grantUriPermissions="true">
      <meta-data android:name="android.support.FILE_PROVIDER_PATHS" android:resource="@xml/ps_file_paths" />
    </provider>
    <service
        android:name="com.luck.picture.lib.service.ForegroundService"
        android:enabled="true"
        android:foregroundServiceType="0x8" />
    <activity
        android:name="com.luck.picture.lib.basic.PictureSelectorSupporterActivity"
        android:theme="@style/Base.Theme.NoActionBar"
        android:configChanges="keyboardHidden|orientation|screenSize" />
    <activity
        android:name="com.luck.picture.lib.basic.PictureSelectorTransparentActivity"
        android:theme="@style/Picture.Theme.Translucent"
        android:configChanges="keyboardHidden|orientation|screenSize" />
    <activity
        android:name="com.sahooz.library.countrypicker.PickActivity"
        android:exported="false"
        android:screenOrientation="portrait" />
    <activity android:name="com.facebook.CustomTabMainActivity" />
    <meta-data android:name="com.bumptech.glide.integration.webp.WebpGlideModule" android:value="GlideModule" />
    <activity
        android:name="com.google.android.gms.auth.api.signin.internal.SignInHubActivity"
        android:theme="@android:style/Theme.Translucent.NoTitleBar"
        android:exported="false"
        android:excludeFromRecents="true" />
    <service
        android:name="com.google.android.gms.auth.api.signin.RevocationBoundService"
        android:permission="com.google.android.gms.auth.api.signin.permission.REVOCATION_NOTIFICATION"
        android:exported="true"
        android:visibleToInstantApps="true" />
    <receiver
        android:name="com.google.firebase.iid.FirebaseInstanceIdReceiver"
        android:permission="com.google.android.c2dm.permission.SEND"
        android:exported="true">
      <intent-filter>
        <action android:name="com.google.android.c2dm.intent.RECEIVE" />
      </intent-filter>
    </receiver>
    <service
        android:name="com.google.firebase.messaging.FirebaseMessagingService"
        android:exported="false"
        android:directBootAware="true">
      <intent-filter android:priority="-500">
        <action android:name="com.google.firebase.MESSAGING_EVENT" />
      </intent-filter>
    </service>
    <service
        android:name="com.google.firebase.components.ComponentDiscoveryService"
        android:exported="false"
        android:directBootAware="true">
      <meta-data android:name="com.google.firebase.components:com.google.firebase.messaging.FirebaseMessagingRegistrar" android:value="com.google.firebase.components.ComponentRegistrar" />
      <meta-data android:name="com.google.firebase.components:com.google.firebase.analytics.connector.internal.AnalyticsConnectorRegistrar" android:value="com.google.firebase.components.ComponentRegistrar" />
      <meta-data android:name="com.google.firebase.components:com.google.firebase.crashlytics.CrashlyticsRegistrar" android:value="com.google.firebase.components.ComponentRegistrar" />
      <meta-data android:name="com.google.firebase.components:com.google.firebase.installations.FirebaseInstallationsRegistrar" android:value="com.google.firebase.components.ComponentRegistrar" />
      <meta-data android:name="com.google.firebase.components:com.google.firebase.datatransport.TransportRegistrar" android:value="com.google.firebase.components.ComponentRegistrar" />
    </service>
    <meta-data android:name="com.google.android.play.billingclient.version" android:value="8.1.0" />
    <activity
        android:name="com.android.billingclient.api.ProxyBillingActivity"
        android:theme="@android:style/Theme.Translucent.NoTitleBar"
        android:exported="false"
        android:configChanges="keyboard|keyboardHidden|orientation|screenLayout|screenSize" />
    <activity
        android:name="com.android.billingclient.api.ProxyBillingActivityV2"
        android:theme="@android:style/Theme.Translucent.NoTitleBar"
        android:exported="false"
        android:configChanges="keyboard|keyboardHidden|orientation|screenLayout|screenSize" />
    <activity
        android:name="com.google.android.gms.common.api.GoogleApiActivity"
        android:theme="@android:style/Theme.Translucent.NoTitleBar"
        android:exported="false" />
    <receiver
        android:name="com.google.android.gms.measurement.AppMeasurementReceiver"
        android:enabled="true"
        android:exported="false" />
    <service
        android:name="com.google.android.gms.measurement.AppMeasurementService"
        android:enabled="true"
        android:exported="false" />
    <service
        android:name="com.google.android.gms.measurement.AppMeasurementJobService"
        android:permission="android.permission.BIND_JOB_SERVICE"
        android:enabled="true"
        android:exported="false" />
    <provider
        android:name="com.google.firebase.provider.FirebaseInitProvider"
        android:exported="false"
        android:authorities="com.bufallobill.pikatburungributmerdu.firebaseinitprovider"
        android:initOrder="100"
        android:directBootAware="true" />
    <meta-data android:name="com.google.android.gms.version" android:value="@integer/google_play_services_version" />
    <provider
        android:name="com.facebook.internal.FacebookInitProvider"
        android:exported="false"
        android:authorities="com.bufallobill.pikatburungributmerdu.FacebookInitProvider" />
    <receiver android:name="com.facebook.CurrentAccessTokenExpirationBroadcastReceiver" android:exported="false">
      <intent-filter>
        <action android:name="com.facebook.sdk.ACTION_CURRENT_ACCESS_TOKEN_CHANGED" />
      </intent-filter>
    </receiver>
    <receiver android:name="com.facebook.AuthenticationTokenManager$CurrentAuthenticationTokenChangedBroadcastReceiver" android:exported="false">
      <intent-filter>
        <action android:name="com.facebook.sdk.ACTION_CURRENT_AUTHENTICATION_TOKEN_CHANGED" />
      </intent-filter>
    </receiver>
    <provider
        android:name="androidx.startup.InitializationProvider"
        android:exported="false"
        android:authorities="com.bufallobill.pikatburungributmerdu.androidx-startup">
      <meta-data android:name="androidx.lifecycle.ProcessLifecycleInitializer" android:value="androidx.startup" />
      <meta-data android:name="androidx.profileinstaller.ProfileInstallerInitializer" android:value="androidx.startup" />
    </provider>
    <receiver
        android:name="androidx.profileinstaller.ProfileInstallReceiver"
        android:permission="android.permission.DUMP"
        android:enabled="true"
        android:exported="true"
        android:directBootAware="false">
      <intent-filter>
        <action android:name="androidx.profileinstaller.action.INSTALL_PROFILE" />
      </intent-filter>
      <intent-filter>
        <action android:name="androidx.profileinstaller.action.SKIP_FILE" />
      </intent-filter>
      <intent-filter>
        <action android:name="androidx.profileinstaller.action.SAVE_PROFILE" />
      </intent-filter>
      <intent-filter>
        <action android:name="androidx.profileinstaller.action.BENCHMARK_OPERATION" />
      </intent-filter>
    </receiver>
    <service android:name="com.google.android.datatransport.runtime.backends.TransportBackendDiscovery" android:exported="false">
      <meta-data android:name="backend:com.google.android.datatransport.cct.CctBackendFactory" android:value="cct" />
    </service>
    <service
        android:name="com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService"
        android:permission="android.permission.BIND_JOB_SERVICE"
        android:exported="false" />
    <receiver android:name="com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver" android:exported="false" />
    <activity
        android:name="com.blankj.utilcode.util.UtilsTransActivity"
        android:theme="@style/ActivityTranslucent"
        android:multiprocess="true"
        android:configChanges="keyboardHidden|orientation|screenSize"
        android:windowSoftInputMode="stateAlwaysHidden" />
    <provider
        android:name="com.blankj.utilcode.util.UtilsFileProvider"
        android:exported="false"
        android:multiprocess="true"
        android:authorities="com.bufallobill.pikatburungributmerdu.utilcode.provider"
        android:grantUriPermissions="true">
      <meta-data android:name="android.support.FILE_PROVIDER_PATHS" android:resource="@xml/util_code_provider_paths" />
    </provider>
    <service android:name="com.blankj.utilcode.util.MessengerUtils$ServerService" android:exported="false">
      <intent-filter>
        <action android:name="com.bufallobill.pikatburungributmerdu.messenger" />
      </intent-filter>
    </service>
    <provider
        android:name="com.microsoft.cognitiveservices.speech.util.InternalContentProvider"
        android:exported="false"
        android:authorities="com.bufallobill.pikatburungributmerdu.MicrosoftCognitiveServicesSpeech.InternalContentProvider" />
    <activity
        android:name="com.google.android.play.core.common.PlayCoreDialogWrapperActivity"
        android:theme="@style/Theme.PlayCore.Transparent"
        android:exported="false"
        android:stateNotNeeded="true" />
    <activity android:name="com.pairip.licensecheck.LicenseActivity" android:exported="false" />
    <meta-data android:name="com.android.vending.splits.required" android:value="true" />
    <meta-data android:name="com.android.stamp.source" android:value="https://play.google.com/store" />
    <meta-data android:name="com.android.stamp.type" android:value="STAMP_TYPE_DISTRIBUTION_APK" />
    <meta-data android:name="com.android.vending.splits" android:resource="@xml/splits0" />
    <meta-data android:name="com.android.vending.derived.apk.id" android:value="3" />
  </application>
  <uses-permission android:name="com.android.vending.CHECK_LICENSE" />
</manifest>
```

## 3. Gradle `app/build.gradle.kts` & `libs.versions.toml`
```kotlin
        plugins {
            id("com.android.application")
            id("org.jetbrains.kotlin.android")
        }

        android {
            namespace = "com.bufallobill.pikatburungributmerdu"
            compileSdk = 36

            defaultConfig {
                applicationId = "com.bufallobill.pikatburungributmerdu"
                minSdk = 24
                targetSdk = 36
                versionCode = 1000451
                versionName = "1.4.5.1"
                multiDexEnabled = true
            }

            buildFeatures {
                viewBinding = true
                dataBinding = true
            }

            packaging {
                resources {
                    excludes += listOf("/META-INF/{AL2.0,LGPL2.1}")
                }
            }

            sourceSets {
                getByName("main") {
                    jniLibs.srcDirs("src/main/jniLibs")
                }
            }

            compileOptions {
                sourceCompatibility = JavaVersion.VERSION_17
                targetCompatibility = JavaVersion.VERSION_17
            }
            kotlinOptions {
                jvmTarget = "17"
            }
        }

        dependencies {
            implementation("androidx.core:core-ktx:1.9.0")
implementation("androidx.appcompat:appcompat:1.3.1")
implementation("com.google.android.material:material:1.5.0")
implementation("androidx.constraintlayout:constraintlayout:2.2.1")
implementation("androidx.recyclerview:recyclerview:1.2.1")
implementation("androidx.viewpager2:viewpager2:1.0.0")
implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.7")
implementation("androidx.room:room-runtime:2.5.1")
implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.9.0")
implementation("com.squareup.okhttp3:okhttp:4.12.0")
implementation("com.squareup.retrofit2:retrofit:2.11.0")
implementation("com.google.code.gson:gson:2.11.0")
implementation("com.airbnb.android:lottie:6.6.0")
implementation(platform("com.google.firebase:firebase-bom:33.7.0"))
implementation("com.google.firebase:firebase-analytics")
implementation("androidx.multidex:multidex:2.0.1")
        }

        tasks.register("unpackFullResourcesIfPresent") {
            val archive = file("src/main/full-resources-archive.zip")
            if (archive.exists()) {
                doLast {
                    copy {
                        from(zipTree(archive))
                        into(file("src/main"))
                    }
                }
            }
        }
        tasks.named("preBuild") { dependsOn("unpackFullResourcesIfPresent") }

```
```toml
# Auto-generated Gradle Version Catalog (recovered from META-INF/*.version & JADX)
# Kotlin bytecode / @Metadata detected
# Detected META-INF library versions:
# androidx.activity:activity = 1.8.2
# androidx.activity:activity-ktx = 1.8.2
# androidx.annotation:annotation-experimental = 1.3.0
# androidx.appcompat:appcompat = 1.3.1
# androidx.appcompat:appcompat-resources = 1.3.1
# androidx.asynclayoutinflater:asynclayoutinflater = 1.0.0
# androidx.browser:browser = 1.0.0
# androidx.cardview:cardview = 1.0.0
# androidx.constraintlayout:constraintlayout = 2.2.1
# androidx.coordinatorlayout:coordinatorlayout = 1.1.0
# androidx.core:core = 1.9.0
# androidx.core:core-ktx = 1.9.0
# androidx.cursoradapter:cursoradapter = 1.0.0
# androidx.customview:customview = 1.1.0
# androidx.databinding:baseAdapters = 3.5.0
# androidx.databinding:library = 3.5.0
# androidx.databinding:viewbinding = 8.9.1
# androidx.documentfile:documentfile = 1.0.0
# androidx.drawerlayout:drawerlayout = 1.1.1
# androidx.dynamicanimation:dynamicanimation = 1.0.0
# androidx.exifinterface:exifinterface = 1.3.6
# androidx.fragment:fragment = 1.3.6
# androidx.fragment:fragment-ktx = 1.3.1
# androidx.interpolator:interpolator = 1.0.0
# androidx.legacy:legacy-support-core-ui = 1.0.0
# androidx.legacy:legacy-support-core-utils = 1.0.0
# androidx.legacy:legacy-support-v4 = 1.0.0
# androidx.lifecycle:lifecycle-extensions = 2.2.0
# androidx.loader:loader = 1.0.0
# androidx.localbroadcastmanager:localbroadcastmanager = 1.0.0
# androidx.media:media = 1.3.1
# androidx.paging:paging-runtime = 3.0.1
# androidx.paging:paging-runtime-ktx = 3.0.1
# androidx.palette:palette = 1.0.0
# androidx.print:print = 1.0.0
# androidx.profileinstaller:profileinstaller = 1.4.0
# androidx.recyclerview:recyclerview = 1.2.1
# androidx.room:room-ktx = 2.5.1
# androidx.room:room-runtime = 2.5.1
# androidx.savedstate:savedstate = 1.2.1
# androidx.savedstate:savedstate-ktx = 1.2.1
# androidx.slidingpanelayout:slidingpanelayout = 1.0.0
# androidx.sqlite:sqlite = 2.3.1
# androidx.sqlite:sqlite-framework = 2.3.1
# androidx.startup:startup-runtime = 1.1.1
# androidx.swiperefreshlayout:swiperefreshlayout = 1.0.0
# androidx.tracing:tracing = 1.0.0
# androidx.transition:transition = 1.4.1
# androidx.vectordrawable:vectordrawable = 1.1.0
# androidx.vectordrawable:vectordrawable-animated = 1.1.0

[versions]
agp = "8.7.3"
kotlin = "2.0.21"
coreKtx = "1.9.0"
appcompat = "1.3.1"
material = "1.5.0"
constraintlayout = "2.2.1"
recyclerview = "1.2.1"
viewpager2 = "1.0.0"
lifecycle = "2.8.7"
room = "2.5.1"
coroutines = "1.9.0"
okhttp = "4.12.0"
retrofit = "2.11.0"
gson = "2.11.0"
lottie = "6.6.0"

[libraries]
androidx-core-ktx = { group = "androidx.core", name = "core-ktx", version.ref = "coreKtx" }
androidx-appcompat = { group = "androidx.appcompat", name = "appcompat", version.ref = "appcompat" }
material = { group = "com.google.android.material", name = "material", version.ref = "material" }
constraintlayout = { group = "androidx.constraintlayout", name = "constraintlayout", version.ref = "constraintlayout" }
recyclerview = { group = "androidx.recyclerview", name = "recyclerview", version.ref = "recyclerview" }
viewpager2 = { group = "androidx.viewpager2", name = "viewpager2", version.ref = "viewpager2" }
lifecycle = { group = "androidx.lifecycle", name = "lifecycle-runtime-ktx", version.ref = "lifecycle" }
room = { group = "androidx.room", name = "room-runtime", version.ref = "room" }
coroutines = { group = "org.jetbrains.kotlinx", name = "kotlinx-coroutines-android", version.ref = "coroutines" }
okhttp = { group = "com.squareup.okhttp3", name = "okhttp", version.ref = "okhttp" }
retrofit = { group = "com.squareup.retrofit2", name = "retrofit", version.ref = "retrofit" }
gson = { group = "com.google.code.gson", name = "gson", version.ref = "gson" }
lottie = { group = "com.airbnb.android", name = "lottie", version.ref = "lottie" }

[plugins]
android-application = { id = "com.android.application", version.ref = "agp" }
kotlin-android = { id = "org.jetbrains.kotlin.android", version.ref = "kotlin" }

```
