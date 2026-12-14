# تقرير المكتبات الأصلية وواجهات JNI وفحص الحماية الثنائية ELF — com.bufallobill.pikatburungributmerdu

- **عدد ملفات `.so`**: 37
- **استدعاءات `System.loadLibrary`**: 1
- **دوال `native` المصرح بها في JADX**: 3

## 1. جدول الحماية الثنائية لمكتبات `.so` (NX / RELRO / PIE / Stack Canary)
| المكتبة | المعمارية | NX | RELRO | PIE | Stack Canary | الحجم |
| --- | --- | --- | --- | --- | --- | ---: |
| `lib/arm64-v8a/libMicrosoft.CognitiveServices.Speech.core.so` | ELF64 | Yes | PARTIAL | Yes | Yes | 8343 KB |
| `lib/arm64-v8a/libMicrosoft.CognitiveServices.Speech.extension.audio.sys.so` | ELF64 | Yes | FULL | Yes | Yes | 154 KB |
| `lib/arm64-v8a/libMicrosoft.CognitiveServices.Speech.extension.codec.so` | ELF64 | Yes | FULL | Yes | Yes | 133 KB |
| `lib/arm64-v8a/libMicrosoft.CognitiveServices.Speech.extension.kws.ort.so` | ELF64 | Yes | FULL | Yes | Yes | 1876 KB |
| `lib/arm64-v8a/libMicrosoft.CognitiveServices.Speech.extension.kws.so` | ELF64 | Yes | FULL | Yes | Yes | 280 KB |
| `lib/arm64-v8a/libMicrosoft.CognitiveServices.Speech.extension.lu.so` | ELF64 | Yes | FULL | Yes | Yes | 505 KB |
| `lib/arm64-v8a/libMicrosoft.CognitiveServices.Speech.extension.silk_codec.so` | ELF64 | Yes | FULL | Yes | Yes | 175 KB |
| `lib/arm64-v8a/libMicrosoft.CognitiveServices.Speech.java.bindings.so` | ELF64 | Yes | FULL | Yes | Yes | 243 KB |
| `lib/arm64-v8a/libapmlitea.so` | ELF64 | Yes | FULL | Yes | Yes | 98 KB |
| `lib/arm64-v8a/libapmliteb.so` | ELF64 | Yes | FULL | Yes | Yes | 115 KB |
| `lib/arm64-v8a/libartemis.so` | ELF64 | Yes | FULL | Yes | Yes | 130 KB |
| `lib/arm64-v8a/libbdaudioeffect.so` | ELF64 | Yes | FULL | Yes | Yes | 2130 KB |
| `lib/arm64-v8a/libbmf_hydra.so` | ELF64 | Yes | FULL | Yes | Yes | 1792 KB |
| `lib/arm64-v8a/libbmf_mods.so` | ELF64 | Yes | FULL | Yes | Yes | 178 KB |
| `lib/arm64-v8a/libbytenn.so` | ELF64 | Yes | FULL | Yes | Yes | 2370 KB |
| `lib/arm64-v8a/libbytertc_fdk-aac_extension.so` | ELF64 | Yes | FULL | Yes | No | 643 KB |
| `lib/arm64-v8a/libbytertc_ffmpeg_audio_extension.so` | ELF64 | Yes | FULL | Yes | Yes | 3443 KB |
| `lib/arm64-v8a/libbytertc_license_extension.so` | ELF64 | Yes | FULL | Yes | Yes | 277 KB |
| `lib/arm64-v8a/libbytertc_nico_extension.so` | ELF64 | Yes | FULL | Yes | Yes | 451 KB |
| `lib/arm64-v8a/libbytertc_videodenoise_extension.so` | ELF64 | Yes | FULL | Yes | Yes | 878 KB |
| `lib/arm64-v8a/libbytertc_videosharpen_extension.so` | ELF64 | Yes | FULL | Yes | Yes | 790 KB |
| `lib/arm64-v8a/libbytertc_videosr_extension.so` | ELF64 | Yes | FULL | Yes | Yes | 906 KB |
| `lib/arm64-v8a/libbytertc_vp8codec_extension.so` | ELF64 | Yes | FULL | Yes | Yes | 1104 KB |
| `lib/arm64-v8a/libc++_shared.so` | ELF64 | Yes | FULL | Yes | No | 1262 KB |
| `lib/arm64-v8a/libeffect.so` | ELF64 | Yes | PARTIAL | Yes | Yes | 30287 KB |
| `lib/arm64-v8a/libfusionstorage.so` | ELF64 | Yes | FULL | Yes | Yes | 930 KB |
| `lib/arm64-v8a/libglide-webp.so` | ELF64 | Yes | FULL | Yes | Yes | 402 KB |
| `lib/arm64-v8a/libh265enc.so` | ELF64 | Yes | FULL | Yes | Yes | 1264 KB |
| `lib/arm64-v8a/libhigh_available_android.so` | ELF64 | Yes | PARTIAL | Yes | Yes | 9195 KB |
| `lib/arm64-v8a/libmain.so` | ELF64 | Yes | FULL | Yes | Yes | 250 KB |
| `lib/arm64-v8a/libmarsxlog.so` | ELF64 | Yes | FULL | Yes | Yes | 776 KB |
| `lib/arm64-v8a/libne_audio.so` | ELF64 | Yes | FULL | Yes | Yes | 1570 KB |
| `lib/arm64-v8a/libqcloud_asr_realtime.so` | ELF64 | Yes | FULL | Yes | Yes | 356 KB |
| `lib/arm64-v8a/libquicclient-jni.so` | ELF64 | Yes | PARTIAL | Yes | Yes | 5155 KB |
| `lib/arm64-v8a/libsud.so` | ELF64 | Yes | PARTIAL | Yes | Yes | 21544 KB |
| `lib/arm64-v8a/libtraceroute.so` | ELF64 | Yes | FULL | Yes | Yes | 91 KB |
| `lib/arm64-v8a/libvolcenginertc.so` | ELF64 | Yes | PARTIAL | Yes | Yes | 15582 KB |

## 2. تفاصيل مكتبات `.so` ورموز JNI
### `lib/arm64-v8a/libMicrosoft.CognitiveServices.Speech.core.so` (arm64-v8a · ELF64 · NX=true · RELRO=partial · PIE=true · Canary=true)
- **JNI Exports (1)**: `JNI_OnLoad`

### `lib/arm64-v8a/libMicrosoft.CognitiveServices.Speech.extension.audio.sys.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libMicrosoft.CognitiveServices.Speech.extension.codec.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libMicrosoft.CognitiveServices.Speech.extension.kws.ort.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libMicrosoft.CognitiveServices.Speech.extension.kws.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libMicrosoft.CognitiveServices.Speech.extension.lu.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (1)**: `JNI_OnLoad`

### `lib/arm64-v8a/libMicrosoft.CognitiveServices.Speech.extension.silk_codec.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libMicrosoft.CognitiveServices.Speech.java.bindings.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (60)**: `Java_com_microsoft_cognitiveservices_speech_SpeechConfig_fromSubscription`, `Java_com_microsoft_cognitiveservices_speech_SpeechConfig_fromAuthorizationToken`, `Java_com_microsoft_cognitiveservices_speech_SpeechConfig_fromEndpoint`, `Java_com_microsoft_cognitiveservices_speech_SpeechConfig_fromHost`, `Java_com_microsoft_cognitiveservices_speech_SpeechConfig_getPropertyBag`, `Java_com_microsoft_cognitiveservices_speech_SpeechConfig_setProfanity`, `Java_com_microsoft_cognitiveservices_speech_SpeechConfig_setServiceProperty`, `Java_com_microsoft_cognitiveservices_speech_SpeechConfig_setAudioOutputFormat`, `Java_com_microsoft_cognitiveservices_speech_SpeechConfig_setTempDirectory`, `Java_com_microsoft_cognitiveservices_speech_EmbeddedSpeechConfig_createEmbeddedSpeechConfig`, `Java_com_microsoft_cognitiveservices_speech_EmbeddedSpeechConfig_embeddedSpeechConfigAddPath`, `Java_com_microsoft_cognitiveservices_speech_EmbeddedSpeechConfig_getNumSpeechRecognitionModels`, `Java_com_microsoft_cognitiveservices_speech_EmbeddedSpeechConfig_getSpeechRecognitionModel`, `Java_com_microsoft_cognitiveservices_speech_EmbeddedSpeechConfig_getNumSpeechTranslationModels`, `Java_com_microsoft_cognitiveservices_speech_EmbeddedSpeechConfig_getSpeechTranslationModel`, `Java_com_microsoft_cognitiveservices_speech_EmbeddedSpeechConfig_setSpeechRecognitionModel`, `Java_com_microsoft_cognitiveservices_speech_EmbeddedSpeechConfig_setSpeechSynthesisVoice`, `Java_com_microsoft_cognitiveservices_speech_EmbeddedSpeechConfig_setSpeechTranslationModel`, `Java_com_microsoft_cognitiveservices_speech_EmbeddedSpeechConfig_setKeywordRecognitionModel`, `Java_com_microsoft_cognitiveservices_speech_HybridSpeechConfig_createHybridSpeechConfig`, `Java_com_microsoft_cognitiveservices_speech_PropertyCollection_setPropertyString`, `Java_com_microsoft_cognitiveservices_speech_PropertyCollection_getPropertyString`, `Java_com_microsoft_cognitiveservices_speech_util_Contracts_getErrorMessage`, `Java_com_microsoft_cognitiveservices_speech_util_Contracts_getErrorCallStack`, `Java_com_microsoft_cognitiveservices_speech_util_Contracts_getErrorCode`

### `lib/arm64-v8a/libapmlitea.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (1)**: `JNI_OnLoad`

### `lib/arm64-v8a/libapmliteb.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libartemis.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (10)**: `JNI_OnLoad`, `Java_com_netease_yunxin_artemis_ArtemisTask_YXArtemisDig_dig`, `Java_com_netease_yunxin_artemis_ArtemisTask_YXArtemisDig_initialize_1native`, `Java_com_netease_yunxin_artemis_ArtemisTask_YXArtemisIcmpIpv6_pingIcmpIpv6`, `Java_com_netease_yunxin_artemis_ArtemisTask_YXArtemisIcmp_pingIcmp`, `Java_com_netease_yunxin_artemis_ArtemisTask_YXArtemisTcp_tcpPing`, `Java_com_netease_yunxin_artemis_ArtemisTask_YXArtemisTelnet_telnet`, `Java_com_netease_yunxin_artemis_ArtemisTask_YXArtemisTraceRouterIpv6_tracerouteIpv6`, `Java_com_netease_yunxin_artemis_ArtemisTask_YXArtemisTraceRouter_traceroute`, `Java_com_netease_yunxin_artemis_ArtemisTask_YXArtemisUdp_udpPing`

### `lib/arm64-v8a/libbdaudioeffect.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (33)**: `Java_com_mammon_audiosdk_bridge_SAMICoreHostBridge_Native_1SAMICoreProcess`, `Java_com_mammon_audiosdk_bridge_SAMICoreHostBridge_Native_1SAMICoreInitDebugConfig`, `Java_com_mammon_audiosdk_bridge_SAMICoreHostBridge_Native_1SAMICoreReleaseDebugConfig`, `Java_com_mammon_audiosdk_bridge_SAMICoreHostBridge_Native_1SAMICoreInitContext`, `Java_com_mammon_audiosdk_bridge_SAMICoreHostBridge_Native_1SAMICoreReleaseContext`, `Java_com_mammon_audiosdk_bridge_SAMICoreHostBridge_Native_1SAMICoreCreateHandleByIdentify`, `Java_com_mammon_audiosdk_bridge_SAMICoreHostBridge_Native_1SAMICoreDestroyHandle`, `Java_com_mammon_audiosdk_bridge_SAMICoreHostBridge_Native_1SAMICoreRegisterLogger`, `Java_com_mammon_audiosdk_bridge_SAMICoreHostBridge_Native_1SAMICoreUnregisterLogger`, `Java_com_mammon_audiosdk_bridge_SAMICoreHostBridge_Native_1SAMICoreRegisterTraceSpanCallback`, `Java_com_mammon_audiosdk_bridge_SAMICoreHostBridge_Native_1SAMICoreSetProperty`, `Java_com_mammon_audiosdk_bridge_SAMICoreHostBridge_Native_1SAMICoreGetPropertyById`, `Java_com_mammon_audiosdk_SAMICoreIo_Native_1CreateSAMICoreIo`, `Java_com_mammon_audiosdk_SAMICoreIo_Native_1FileSourceCreate`, `Java_com_mammon_audiosdk_SAMICoreIo_Native_1FileSourceSeek`, `Java_com_mammon_audiosdk_SAMICoreIo_Native_1FileSourceRead`, `Java_com_mammon_audiosdk_SAMICoreIo_Native_1FileSourceGetNumChannel`, `Java_com_mammon_audiosdk_SAMICoreIo_Native_1FileSourceGetSampleRate`, `Java_com_mammon_audiosdk_SAMICoreIo_Native_1FileSourceGetNumFrames`, `Java_com_mammon_audiosdk_SAMICoreIo_Native_1FileSourceGetNumBit`, `Java_com_mammon_audiosdk_SAMICoreIo_Native_1FileSourceGetPosition`, `Java_com_mammon_audiosdk_SAMICoreIo_Native_1FileSourceClose`, `Java_com_mammon_audiosdk_SAMICoreIo_Native_1AudioEncoderCreateWithAudioEncoderSettings`, `Java_com_mammon_audiosdk_SAMICoreIo_Native_1AudioEncoderOpen`, `Java_com_mammon_audiosdk_SAMICoreIo_Native_1AudioEncoderWritePlanarData`

### `lib/arm64-v8a/libbmf_hydra.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libbmf_mods.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libbytenn.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libbytertc_fdk-aac_extension.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=false)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libbytertc_ffmpeg_audio_extension.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libbytertc_license_extension.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libbytertc_nico_extension.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libbytertc_videodenoise_extension.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (60)**: `Java_RXDeviceInfoAndroid_getNumberOfCPUCores`, `Java_RXDeviceInfoAndroid_getCpuThreads`, `Java_RXDeviceInfoAndroid_getCpuModel`, `Java_RXDeviceInfoAndroid_getCpuName`, `Java_RXDeviceInfoAndroid_getCPUMaxFrequency`, `Java_RXDeviceInfoAndroid_getGpuName`, `Java_RXDeviceInfoAndroid_getDeviceBrand`, `Java_RXDeviceInfoAndroid_getDeviceModel`, `Java_RXDeviceInfoAndroid_getProduct`, `Java_RXDeviceInfoAndroid_getSystemDefaultLanguage`, `Java_RXDeviceInfoAndroid_getDeviceManufacturer`, `Java_RXDeviceInfoAndroid_getSdkVersion`, `Java_RXDeviceInfoAndroid_getRomVersionName`, `Java_RXDeviceInfoAndroid_getAppRootPath`, `Java_RXDeviceInfoAndroid_getMemSize`, `Java_RXDeviceInfoAndroid_getDevice`, `Java_RXDeviceInfoAndroid_getBrand`, `Java_RXDeviceInfoAndroid_getAndroidBuildId`, `Java_RXDeviceInfoAndroid_getBuildType`, `Java_RXDeviceInfoAndroid_getBuildRelease`, `Java_com_bytedance_realx_video_VideoDecoderWrapper_nativeOnDecodedFrame`, `Java_com_bytedance_realx_video_VideoDecoderWrapper_nativeOnDecoderInited`, `Java_com_bytedance_realx_video_VideoDecoderWrapper_nativeOnMediaCodecStatus`, `Java_com_bytedance_realx_video_VideoEncoderWrapper_nativeOnEncodedFrame`, `Java_com_bytedance_realx_video_TimestampAligner_nativeRtcTimeNanos`

### `lib/arm64-v8a/libbytertc_videosharpen_extension.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (60)**: `Java_RXDeviceInfoAndroid_getNumberOfCPUCores`, `Java_RXDeviceInfoAndroid_getCpuThreads`, `Java_RXDeviceInfoAndroid_getCpuModel`, `Java_RXDeviceInfoAndroid_getCpuName`, `Java_RXDeviceInfoAndroid_getCPUMaxFrequency`, `Java_RXDeviceInfoAndroid_getGpuName`, `Java_RXDeviceInfoAndroid_getDeviceBrand`, `Java_RXDeviceInfoAndroid_getDeviceModel`, `Java_RXDeviceInfoAndroid_getProduct`, `Java_RXDeviceInfoAndroid_getSystemDefaultLanguage`, `Java_RXDeviceInfoAndroid_getDeviceManufacturer`, `Java_RXDeviceInfoAndroid_getSdkVersion`, `Java_RXDeviceInfoAndroid_getRomVersionName`, `Java_RXDeviceInfoAndroid_getAppRootPath`, `Java_RXDeviceInfoAndroid_getMemSize`, `Java_RXDeviceInfoAndroid_getDevice`, `Java_RXDeviceInfoAndroid_getBrand`, `Java_RXDeviceInfoAndroid_getAndroidBuildId`, `Java_RXDeviceInfoAndroid_getBuildType`, `Java_RXDeviceInfoAndroid_getBuildRelease`, `Java_com_bytedance_realx_video_VideoDecoderWrapper_nativeOnDecodedFrame`, `Java_com_bytedance_realx_video_VideoDecoderWrapper_nativeOnDecoderInited`, `Java_com_bytedance_realx_video_VideoDecoderWrapper_nativeOnMediaCodecStatus`, `Java_com_bytedance_realx_video_VideoEncoderWrapper_nativeOnEncodedFrame`, `Java_com_bytedance_realx_video_TimestampAligner_nativeRtcTimeNanos`

### `lib/arm64-v8a/libbytertc_videosr_extension.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (60)**: `Java_RXDeviceInfoAndroid_getNumberOfCPUCores`, `Java_RXDeviceInfoAndroid_getCpuThreads`, `Java_RXDeviceInfoAndroid_getCpuModel`, `Java_RXDeviceInfoAndroid_getCpuName`, `Java_RXDeviceInfoAndroid_getCPUMaxFrequency`, `Java_RXDeviceInfoAndroid_getGpuName`, `Java_RXDeviceInfoAndroid_getDeviceBrand`, `Java_RXDeviceInfoAndroid_getDeviceModel`, `Java_RXDeviceInfoAndroid_getProduct`, `Java_RXDeviceInfoAndroid_getSystemDefaultLanguage`, `Java_RXDeviceInfoAndroid_getDeviceManufacturer`, `Java_RXDeviceInfoAndroid_getSdkVersion`, `Java_RXDeviceInfoAndroid_getRomVersionName`, `Java_RXDeviceInfoAndroid_getAppRootPath`, `Java_RXDeviceInfoAndroid_getMemSize`, `Java_RXDeviceInfoAndroid_getDevice`, `Java_RXDeviceInfoAndroid_getBrand`, `Java_RXDeviceInfoAndroid_getAndroidBuildId`, `Java_RXDeviceInfoAndroid_getBuildType`, `Java_RXDeviceInfoAndroid_getBuildRelease`, `Java_com_bytedance_realx_video_VideoDecoderWrapper_nativeOnDecodedFrame`, `Java_com_bytedance_realx_video_VideoDecoderWrapper_nativeOnDecoderInited`, `Java_com_bytedance_realx_video_VideoDecoderWrapper_nativeOnMediaCodecStatus`, `Java_com_bytedance_realx_video_VideoEncoderWrapper_nativeOnEncodedFrame`, `Java_com_bytedance_realx_video_TimestampAligner_nativeRtcTimeNanos`

### `lib/arm64-v8a/libbytertc_vp8codec_extension.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libc++_shared.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=false)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libeffect.so` (arm64-v8a · ELF64 · NX=true · RELRO=partial · PIE=true · Canary=true)
- **JNI Exports (15)**: `JNI_OnLoad`, `Java_com_effectsar_labcv_effectsdk_YUVUtils_BGR2RGBA`, `Java_com_effectsar_labcv_effectsdk_YUVUtils_I420ToBGRA`, `Java_com_effectsar_labcv_effectsdk_YUVUtils_I420ToRGBA`, `Java_com_effectsar_labcv_effectsdk_YUVUtils_NV12ToBGRA`, `Java_com_effectsar_labcv_effectsdk_YUVUtils_NV12ToRGBA`, `Java_com_effectsar_labcv_effectsdk_YUVUtils_NV21ToBGRA`, `Java_com_effectsar_labcv_effectsdk_YUVUtils_NV21ToRGBA`, `Java_com_effectsar_labcv_effectsdk_YUVUtils_RGBA2BGR`, `Java_com_effectsar_labcv_effectsdk_YUVUtils_RGBA2YUV`, `Java_com_effectsar_labcv_effectsdk_YUVUtils_Rotate`, `Java_com_effectsar_labcv_effectsdk_YUVUtils_YUV2RGBA`, `Java_com_effectsar_labcv_effectsdk_YUVUtils_YUVRESIZE`, `Java_com_effectsar_labcv_effectsdk_OnlineLicense_GetAuthMsg`, `Java_com_effectsar_labcv_effectsdk_OnlineLicense_GetDeviceID`

### `lib/arm64-v8a/libfusionstorage.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (13)**: `JNI_OnLoad`, `Java_com_netease_nimlib_fusionstorage_crossplatform_StorageManager_disposeNative`, `Java_com_netease_nimlib_fusionstorage_crossplatform_StorageManager_getDownloadURLNative`, `Java_com_netease_nimlib_fusionstorage_crossplatform_StorageManager_initNative`, `Java_com_netease_nimlib_fusionstorage_crossplatform_StorageManager_notifyCheckState`, `Java_com_netease_nimlib_fusionstorage_crossplatform_StorageManager_notifyFailureNative`, `Java_com_netease_nimlib_fusionstorage_crossplatform_StorageManager_pickUpCredentialNative`, `Java_com_netease_nimlib_fusionstorage_crossplatform_StorageManager_setListenerNative`, `Java_com_netease_nimlib_fusionstorage_crossplatform_StorageManager_setTimerProviderNative`, `Java_com_netease_nimlib_fusionstorage_crossplatform_StorageManager_setTimestampProviderNative`, `Java_com_netease_nimlib_fusionstorage_crossplatform_StorageManager_triggerTimerNative`, `Java_com_netease_nimlib_fusionstorage_crossplatform_StorageManager_updateCredentialNative`, `Java_com_netease_nimlib_fusionstorage_crossplatform_StorageManager_updatePolicyNative`

### `lib/arm64-v8a/libglide-webp.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (1)**: `JNI_OnLoad`

### `lib/arm64-v8a/libh265enc.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libhigh_available_android.so` (arm64-v8a · ELF64 · NX=true · RELRO=partial · PIE=true · Canary=true)
- **JNI Exports (44)**: `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetCurrentLinkAddress`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetCurrentLinkAddressEx`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetDesc`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetLBSResponse`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetLinkAddress`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetLinkAddressEx`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetLinkCount`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetLinkCountEx`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetMessageDelayStaticsInfo`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetNOSDL`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetNOSDLList`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetNOSList`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetName`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeInit`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeNotifyAddressSucceed`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeRegisterCallback`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeUpdate`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeUpdateEx`, `Java_com_netease_nim_highavailable_HighAvailableNetworkCommunicator_nativeNotifyConnectionTypeChanged`, `Java_com_netease_nim_highavailable_HighAvailableNetworkCommunicator_nativeSetConnectionTypeQuery`, `JNI_OnLoad`, `Java_com_netease_nim_highavailable_HighAvailableObject_nativeCreateHAvailableObject`, `Java_com_netease_nim_highavailable_HighAvailableObject_nativeExitHAvailableEnvironment`, `Java_com_netease_nim_highavailable_HighAvailableObject_nativeGetBusinessService`, `Java_com_netease_nim_highavailable_HighAvailableObject_nativeGetHAvailableNetworkCommunicator`

### `lib/arm64-v8a/libmain.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (3)**: `Java_com_so_utils_NativeUtils_requestParamsEncrypt`, `Java_com_so_utils_NativeUtils_getAesKey`, `Java_com_so_utils_NativeUtils_getXlogPublicKey`

### `lib/arm64-v8a/libmarsxlog.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (15)**: `JNI_OnLoad`, `Java_com_tencent_mars_xlog_Xlog_newXlogInstance`, `Java_com_tencent_mars_xlog_Xlog_getXlogInstance`, `Java_com_tencent_mars_xlog_Xlog_releaseXlogInstance`, `Java_com_tencent_mars_xlog_Xlog_appenderOpen`, `Java_com_tencent_mars_xlog_Xlog_appenderClose`, `Java_com_tencent_mars_xlog_Xlog_appenderFlush`, `Java_com_tencent_mars_xlog_Xlog_logWrite`, `Java_com_tencent_mars_xlog_Xlog_logWrite2`, `Java_com_tencent_mars_xlog_Xlog_getLogLevel`, `Java_com_tencent_mars_xlog_Xlog_setLogLevel`, `Java_com_tencent_mars_xlog_Xlog_setAppenderMode`, `Java_com_tencent_mars_xlog_Xlog_setConsoleLogOpen`, `Java_com_tencent_mars_xlog_Xlog_setMaxFileSize`, `Java_com_tencent_mars_xlog_Xlog_setMaxAliveTime`

### `lib/arm64-v8a/libne_audio.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (3)**: `Java_com_netease_share_media_internal_audio_AudioProcessModule_Create`, `Java_com_netease_share_media_internal_audio_AudioProcessModule_Free`, `Java_com_netease_share_media_internal_audio_AudioProcessModule_Process`

### `lib/arm64-v8a/libqcloud_asr_realtime.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (3)**: `Java_com_tencent_aai_asr_QcloudAsrRealtimeUtilsNative_encode`, `Java_com_tencent_aai_asr_QcloudAsrRealtimeUtilsNative_init`, `Java_com_tencent_aai_asr_QcloudAsrRealtimeUtilsNative_uninit`

### `lib/arm64-v8a/libquicclient-jni.so` (arm64-v8a · ELF64 · NX=true · RELRO=partial · PIE=true · Canary=true)
- **JNI Exports (6)**: `Java_com_netease_nimlib_quic_QuicClient_nativeClose`, `Java_com_netease_nimlib_quic_QuicClient_nativeConnect`, `Java_com_netease_nimlib_quic_QuicClient_nativeCreate`, `Java_com_netease_nimlib_quic_QuicClient_nativeDestroy`, `Java_com_netease_nimlib_quic_QuicClient_nativeGetQuicStats`, `Java_com_netease_nimlib_quic_QuicClient_nativeSend`

### `lib/arm64-v8a/libsud.so` (arm64-v8a · ELF64 · NX=true · RELRO=partial · PIE=true · Canary=true)
- **JNI Exports (25)**: `JNI_OnLoad`, `Java_tech_sud_runtime_component_websocket_WebSocket_onopen`, `Java_tech_sud_runtime_component_websocket_WebSocket_ontextmessage`, `Java_tech_sud_runtime_component_websocket_WebSocket_onbinarymessage`, `Java_tech_sud_runtime_component_websocket_WebSocket_onclose`, `Java_tech_sud_runtime_component_websocket_WebSocket_onerror`, `Java_tech_sud_runtime_core_JNIShell_create`, `Java_tech_sud_runtime_core_JNIShell_destroy`, `Java_tech_sud_runtime_core_JNIShell_setScreenSize`, `Java_tech_sud_runtime_core_JNIShell_setNotchInfo`, `Java_tech_sud_runtime_core_JNIShell_call`, `Java_tech_sud_runtime_core_JNIShell_onTouch`, `Java_tech_sud_runtime_core_JNIShell_setOption`, `Java_tech_sud_runtime_core_JNIShell_setJNIContext`, `Java_tech_sud_runtime_core_JNIShell_profileStart`, `Java_tech_sud_runtime_core_JNIShell_profileEnd`, `Java_tech_sud_runtime_core_JNIShell_deviceIs64Bit`, `Java_tech_sud_runtime_core_JNIShell_version`, `Java_tech_sud_runtime_core_JNIShell_gInitOrResize`, `Java_tech_sud_runtime_core_JNIShell_gRender`, `Java_tech_sud_runtime_core_JNIShell_gPause`, `Java_tech_sud_runtime_core_JNIShell_gResume`, `Java_tech_sud_runtime_core_JNIShell_gDestroy`, `Java_tech_sud_runtime_core_JNIShell_gTextBitmap`, `Java_tech_sud_runtime_core_JNIShell_setLogCallback`

### `lib/arm64-v8a/libtraceroute.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (2)**: `JNI_OnLoad`, `Java_com_netease_nimlib_net_trace_TraceRoute_execute`

### `lib/arm64-v8a/libvolcenginertc.so` (arm64-v8a · ELF64 · NX=true · RELRO=partial · PIE=true · Canary=true)
- **JNI Exports (60)**: `Java_com_ss_bytertc_base_media_camera_VideoDeviceMonitorAndroid_nativeOnUsbCameraChanged`, `Java_com_ss_bytertc_base_media_camera_VideoDeviceMonitorAndroid_nativeOnCameraAvailabilityChanged`, `Java_com_ss_bytertc_engine_video_impl_NativeBufferVideoFrame_nativeGetVideoFrameType`, `Java_com_ss_bytertc_engine_video_impl_NativeBufferVideoFrame_nativeGetPixelFormat`, `Java_com_ss_bytertc_engine_video_impl_NativeBufferVideoFrame_nativeGetContentType`, `Java_com_ss_bytertc_engine_video_impl_NativeBufferVideoFrame_nativeGetTimeStampUs`, `Java_com_ss_bytertc_engine_video_impl_NativeBufferVideoFrame_nativeGetWidth`, `Java_com_ss_bytertc_engine_video_impl_NativeBufferVideoFrame_nativeGetHeight`, `Java_com_ss_bytertc_engine_video_impl_NativeBufferVideoFrame_nativeGetRotation`, `Java_com_ss_bytertc_engine_video_impl_NativeBufferVideoFrame_nativeGetColorSpace`, `Java_com_ss_bytertc_engine_video_impl_NativeBufferVideoFrame_nativeGetCameraId`, `Java_com_ss_bytertc_engine_video_impl_NativeBufferVideoFrame_nativeGetNumberOfPlanes`, `Java_com_ss_bytertc_engine_video_impl_NativeBufferVideoFrame_nativeGetPlaneData`, `Java_com_ss_bytertc_engine_video_impl_NativeBufferVideoFrame_nativegetPlaneStride`, `Java_com_ss_bytertc_engine_video_impl_NativeBufferVideoFrame_nativeGetExternalDataInfo`, `Java_com_ss_bytertc_engine_video_impl_NativeBufferVideoFrame_nativeGetSupplementaryInfo`, `Java_com_ss_bytertc_engine_video_impl_NativeBufferVideoFrame_nativeGetTextureID`, `Java_com_ss_bytertc_engine_video_impl_NativeBufferVideoFrame_nativeGetTextureMatrix`, `Java_com_ss_bytertc_engine_video_impl_NativeBufferVideoFrame_nativeGetEglContext`, `Java_com_ss_bytertc_engine_video_impl_NativeBufferVideoFrame_nativeFreeVideoFrame`, `Java_com_ss_bytertc_engine_video_impl_NativeBufferVideoFrame_nativeGetFovTile`, `Java_com_ss_bytertc_engine_utils_ByteBufferUtils_nativeAllocateBuffer`, `Java_com_ss_bytertc_engine_utils_ByteBufferUtils_nativeReleaseBuffer`, `Java_com_ss_bytertc_engine_utils_ByteBufferUtils_nativeRGBAToI420`, `JNI_OnLoad`

## 3. نقاط التحميل (`System.loadLibrary`)
- `com.so.utils.NativeUtils calls System.loadLibrary("main")`

## 4. الدوال الأصلية (`native`)
- `com.so.utils.NativeUtils -> native PublicKey getAesKey(Context context)`
- `com.so.utils.NativeUtils -> native String getXlogPublicKey(Context context)`
- `com.so.utils.NativeUtils -> native String requestParamsEncrypt(Context context, String str)`
