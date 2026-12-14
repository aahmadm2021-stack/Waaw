// Compact Security-Complete Dalvik Bytecode Summary for classes.dex
// Total Strings Indexed: 70786 of 70786 (256 security indicators preserved)
// Defined Classes: 10503

// === Security-Relevant Symbols, APIs & String Literals (256 matched — 100% preserved) ===
<get-mPrivateKey>(...)
Lcom/example/common/utils/StringExtKt$mPrivateKey$2;
Ljava/lang/ProcessBuilder;
MD5
RC4
SHA-1
SHA1
addJavascriptInterface
http://dashif.org/guidelines/last-segment-number
http://dashif.org/guidelines/trickmode
http://ns.adobe.com/xap/1.0/
http://ns.adobe.com/xap/1.0/��
http://schemas.microsoft.com/DRM/2007/03/protocols/AcquireLicense
http://xml.org/sax/features/external-general-entities
http://xml.org/sax/features/external-parameter-entities
http://xml.org/sax/properties/lexical-handler
http://xmlpull.org/v1/doc/features.html#process-docdecl
http://xmlpull.org/v1/doc/features.html#process-namespaces
md5
onReceivedSslError
setAllowFileAccess
setAllowFileAccessFromFileURLs
setAllowUniversalAccessFromFileURLs
setJavaScriptEnabled
{http://xml.apache.org/xslt}indent-amount
', appSecret='
(?i)(confirm.*password)|(password.*(confirmation|confirm)|confirmation)
, password=
/module_login/activity/login_password
/module_mine/activity/set_password
/module_voiceroom/dialog/voice_room_password
; password: 
<LA_URL>https://x</LA_URL>
A valid Facebook client token must be set in the AndroidManifest.xml or set by calling FacebookSdk.setClientToken before initializing the sdk. Visit https://developers.facebook.com/docs/android/getting-started#add-app_id for more information.
AESSettingsCipherMode 
API_KEY_HEADER_KEY
AesCipherDataSink.java
AesCipherDataSource.java
AesFlushingCipher.java
ApiKey cannot be null
Apps that target Android API 30+ (Android 11+) cannot call Facebook native apps unless the package visibility needs are declared. Please follow https://developers.facebook.com/docs/android/troubleshooting/#faq_267321845055988 to make the declaration.
Cleartext HTTP traffic not permitted. See https://exoplayer.dev/issues/cleartext-not-permitted
DEFAULT_API_KEY
DELETE FROM events WHERE _id in 
DELETE FROM events WHERE num_attempts >= 16
DELETE FROM log_event_dropped
DELETE from friend
DELETE from friend where account='
Error executing cipher_migrate: 
FacebookActivity is not declared in the AndroidManifest.xml. If you are using the facebook-common module or dependent modules please add com.facebook.FacebookActivity to your AndroidManifest.xml file. See https://developers.facebook.com/docs/android/getting-started for more info.
FacebookSdk.getApplicationContext()\n              .getSharedPreferences(\n                  AccessTokenManager.SHARED_PREFERENCES_NAME, Context.MODE_PRIVATE)
FacebookSdk.getApplicationContext()\n              .getSharedPreferences(\n                  AuthenticationTokenManager.SHARED_PREFERENCES_NAME, Context.MODE_PRIVATE)
FacebookSdk.getApplicationContext()\n            .getSharedPreferences(CLICKED_PATH_STORE, Context.MODE_PRIVATE)
FacebookSdk.getApplicationContext()\n            .getSharedPreferences(SHARED_PREFERENCES_NAME, Context.MODE_PRIVATE)
FacebookSdk.getApplicationContext()\n            .getSharedPreferences(USER_SETTINGS, Context.MODE_PRIVATE)
ID_CONTENT_ENCRYPTION_AES_SETTINGS_CIPHER_MODE
INSERT INTO global_log_event_state VALUES (
Landroid/content/SharedPreferences$Editor;
Landroid/content/SharedPreferences;
Landroid/text/method/PasswordTransformationMethod;
Lcom/example/common/callback/VoiceRoomPasswordCallback;
Lcom/netease/nimlib/database/encrypt/SqlcipherDBHelper;
Lcom/netease/nimlib/database/encrypt/SqlcipherUpdateHook;
Lcom/voiceroom/ui/dialog/VoiceRoomPasswordDialog;
Lcom/wanxing/module_login/ui/activity/PasswordLoginActivity;
Lcom/wanxing/module_main/ui/activity/SetPasswordActivity;
Ljavax/crypto/Cipher;
Ljavax/crypto/CipherInputStream;
Ljavax/crypto/CipherOutputStream;
Ljavax/crypto/spec/SecretKeySpec;
Ljavax/net/ssl/HostnameVerifier;
Ljavax/net/ssl/SSLSocketFactory;
Lnet/zetetic/database/sqlcipher/SQLiteConnection;
Lnet/zetetic/database/sqlcipher/SQLiteDatabase$CursorFactory;
Lnet/zetetic/database/sqlcipher/SQLiteDatabase;
Lnet/zetetic/database/sqlcipher/SQLiteDatabaseHook;
LoadStateUpdate for local REFRESH may not set endOfPaginationReached = true
Missing call to onListPresentable after new list was presented. If you are seeing this exception, it is generally an indication of an issue with Paging. Please file a bug so we can fix it at: https://issuetracker.google.com/issues/new?component=413106
No Client Token found, please set the Client Token. Please follow https://developers.facebook.com/docs/android/getting-started/#client-access-token to get the token and fill it in AndroidManifest.xml
PASSWORD_ERROR
PRAGMA cipher_migrate;
Password and AccountType are mutually exclusive
Password must not be empty if set
PasswordRequestOptions
Player is accessed on the wrong thread.\nCurrent thread: '%s'\nExpected thread: '%s'\nSee https://exoplayer.dev/issues/player-accessed-on-wrong-thread
Please set a value for AutoLogAppEventsEnabled. Set the flag to TRUE if you want to collect app install, app launch and in-app purchase events automatically. To request user consent before collecting data, set the flag value to FALSE, then change to TRUE once user consent is received. Learn more: https://developers.facebook.com/docs/app-events/getting-started-app-events-android#disable-auto-events.
SELECT * FROM block
SELECT * FROM breakpoint
SELECT * FROM friend where flag!='0'
SELECT * FROM friend where flag!='0' and alias like 
SELECT * FROM okdownloadResponseFilename
SELECT * FROM room_table_modification_log WHERE invalidated = 1;
SELECT * FROM taskFileDirty
SELECT 1 FROM events WHERE context_id = ? LIMIT 1
SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?
SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'
SELECT COUNT(*) FROM sqlite_master WHERE type=? AND name=?
SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name
SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name
SELECT account FROM friend where alias='
SELECT account FROM friend where flag!='0'
SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'
SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id
SELECT filename FROM okdownloadResponseFilename WHERE url = ?
SELECT id FROM breakpoint WHERE id = ? LIMIT 1
SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1
SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1
SELECT log_source, reason, events_dropped_count FROM log_event_dropped
SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?
SELECT sqlcipher_export('encrypted')
SELECT sqlcipher_export('plaintext')
STORAGE_PROVIDER_AWS_S3
SqlCipherResetTimetag save:
SqlcipherDBHelper.java
SqlcipherUpdateHook
SqlcipherUpdateHook.java
Starting with v13 of the SDK, a client token must be embedded in your client code before making Graph API calls. Visit https://developers.facebook.com/docs/android/getting-started#client-token to learn how to implement this change.
The connection was closed because the other endpoint did not respond with a pong in time. For more information check: https://github.com/TooTallNate/Java-WebSocket/wiki/Lost-connection-detection
UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in 
UPDATE friend SET flag='0',beflag='0' where account='
UPDATE friend SET flag='0',beflag='0',alias='' where account='
UPDATE global_log_event_state SET last_metrics_upload_ms=
UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + 
VOICE_ROOM_PASSWORD_FAIL
VoiceRoomPasswordCallback.kt
VoiceRoomPasswordDialog
WARNING: pageSize on the LegacyPagingSource is not set.\nWhen using legacy DataSource / DataSourceFactory with Paging3, page size\nshould've been set by the paging library but it is not set yet.\n\nIf you are seeing this message in tests where you are testing DataSource\nin isolation (without a Pager), it is expected and page size will be estimated\nbased on parameters.\n\nIf you are seeing this message despite using a Pager, please file a bug:\nhttps://issuetracker.google.com/issues/new?component=413106
X-Goog-Api-Key
You haven't set a value for AdvertiserIDCollectionEnabled. Set the flag to TRUE if you want to collect Advertiser ID for better advertising and analytics results. To request user consent before collecting data, set the flag value to FALSE, then change to TRUE once user consent is received. Learn more: https://developers.facebook.com/docs/app-events/getting-started-app-events-android#disable-auto-events.
[Lcom/google/android/gms/auth/api/identity/BeginSignInRequest$PasswordRequestOptions;
[Lcom/google/android/gms/auth/api/identity/SavePasswordRequest;
[Lcom/google/android/gms/auth/api/identity/SavePasswordResult;
[Lcom/google/android/gms/auth/api/identity/SignInPassword;
[Lcom/google/android/gms/common/api/HasApiKey;
[Ljavax/net/ssl/TrustManager;
` BEGIN UPDATE room_table_modification_log SET invalidated = 1 WHERE table_id = 
apiKey
cipher
cipherInputStream
cipher_migrate result = 
com.facebook.AccessTokenManager.SharedPreferences
com.facebook.AuthenticationTokenManager.SharedPreferences
com.facebook.SharedPreferencesTokenCachingStrategy.DEFAULT_KEY
context.getSharedPreferences(this.cacheKey, Context.MODE_PRIVATE)
delegate.rawQueryWithFac…EMPTY_STRING_ARRAY, null)
delete from duplicatelog where _id in (select _id from duplicatelog order by insert_time desc limit 1000 offset 500)
execSQL
file is not a database，clear sqlcipher version
getAPIKey
getApiKey
getApplicationContext().getSharedPreferences(PREFERENCE_LOGIN_MANAGER, Context.MODE_PRIVATE)
getApplicationContext().getSharedPreferences(PRODUCT_DETAILS_STORE, Context.MODE_PRIVATE)
getCipher
getCipherInstance
getDefaultCipherSuites
getDefaultHostnameVerifier
getDefaultSharedPreferences
getDefaultSharedPreferences(FacebookSdk.getApplicationContext())
getPassword
getPasswordRequestOptions
getRawQuery
getSecretKey
getSharedApiKey
getSharedPreferences
getSignInPassword
getSqlcipherUpdateHook db file is null,dbName = 
getSqlcipherUpdateHook dbPath is empty
getSqlcipherUpdateHook error
getSqlcipherUpdateHook hook is null
getSqlcipherUpdateHook old sqlcipher version = 
getSqlcipherUpdateHook set hook of 
getSqlcipherUpdateHook uid = 
getSqlcipherUpdateHook version < 4, dbName = 
getSqlcipherVersion
getSupportedCipherSuites
getSupportsPasswordLogin
hasPassword
https://.facebook.com
https://accounts.google.com
https://accounts.google.com/o/oauth2/revoke?token=
https://aomedia.org/emsg/ID3
https://api.%s/voice/v1/api/
https://apmplus.volces.com/monitor/collect/c/cloudcontrol/file
https://apmplus.volces.com/monitor/collect/c/crash
https://apmplus.volces.com/monitor/collect/c/exception
https://apmplus.volces.com/monitor/collect/c/exception/dump_collection
https://apmplus.volces.com/monitor/collect/c/logcollect
https://apmplus.volces.com/monitor/collect/c/native_bin_crash
https://apmplus.volces.com/monitor/collect/c/session
https://apmplus.volces.com/settings/get
https://check-ipv4.netease.im/
https://check-ipv6.netease.im/
https://developer.apple.com/streaming/emsg-id3
https://facebook.com
https://facebook.com/device?user_code=%1$s&qr=1
https://graph-video.%s
https://graph.%s
https://inapp.%s/
https://lbs.netease.im/lbs/conf.jsp
https://login.live.com
https://login.yahoo.com
https://mgp.sud.tech/
https://nosup-hz1.127.net
https://pagead2.googlesyndication.com/pagead/gen_204?id=gmob-apps
https://play.google.com/store/apps/details?id=
https://statistic-overseas.yunxinfw.com
https://statistic.live.126.net
https://twitter.com
https://waawlive.tos-ap-southeast-1.volces.com/download/beauty/Android/Effect.zip
https://wannos.127.net/lbs
https://www.%s/
https://www.facebook.com
https://www.googleapis.com/auth/appstate
https://www.googleapis.com/auth/datastoremobile
https://www.googleapis.com/auth/drive
https://www.googleapis.com/auth/drive.appdata
https://www.googleapis.com/auth/drive.apps
https://www.googleapis.com/auth/drive.file
https://www.googleapis.com/auth/games
https://www.googleapis.com/auth/games.firstparty
https://www.googleapis.com/auth/games_lite
https://www.googleapis.com/auth/plus.login
https://www.googleapis.com/auth/plus.me
https://www.googleapis.com/auth/userinfo.email
https://www.googleapis.com/auth/userinfo.profile
https://www.linkedin.com
https://www.paypal.com
https://x
isPassword
isPasswordLoginSupported
load library sqlcipher failed
onAutoCloseCallback is null but it should have been set before use. Please file a bug against Room at: https://issuetracker.google.com/issues/new?component=413107&template=1096568
openFileOutput
password
publishWorldReadableSharedPreferences
rawExecSQL
rawQuery
rawQuery exception: %s selectionArgs: %s
rawQueryWithFactory
rollbackSQLCipher
savePassword
secretKey
secretKeySpec
setHostnameVerifier
setPassword
setPasswordLoginSupported
setPasswordRequestOptions
setSSLSocketFactory
setSavePassword
setSignInPassword
setSupportsPasswordLogin
sharedPreferences
sqlcipher
sqlcipherVersion
sqlcipherutils
val$appSecret

// === Sample Defined Classes (0) ===
