# UI Layouts, Themes, Styles, Drawables & Design Tokens Digest — com.bufallobill.pikatburungributmerdu

## Visual Design System Snapshot — com.bufallobill.pikatburungributmerdu
- **UI Rendering Engine**: Android XML Layouts (1067 files)
- **App Theme**: `@style/AppTheme` | **App Icon**: `@mipmap/ic_launcher`
- **Dark Theme (`values-night`)**: Present
- **App XML Drawables (`<shape>/<vector>/<selector>`)**: 35 prioritized files included below

### Core Theme Palette & Typography Tokens
- `colorPrimary`: `@color/colorPrimary`
- `colorPrimaryVariant`: `@color/design_default_color_primary_variant`
- `colorOnPrimary`: `@color/m3_sys_color_dark_on_primary`
- `colorSecondary`: `@color/m3_sys_color_dark_secondary`
- `colorSurface`: `@color/m3_sys_color_dark_surface`
- `android:windowBackground`: `@android:color/transparent`
- `android:statusBarColor`: `@android:color/transparent`
- `android:navigationBarColor`: `@android:color/transparent`
- `android:textColorPrimary`: `@color/abc_primary_text_material_dark`
- `android:fontFamily`: `sans-serif-medium`
- `fontFamily`: `@string/m3_sys_typescale_label_large_font`


## res/values/colors.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
  <color name="black">#FF000000</color>
  <color name="bright_foreground_disabled_material_dark">#80FFFFFF</color>
  <color name="bright_foreground_disabled_material_light">#80000000</color>
  <color name="button_material_dark">#FF5A595B</color>
  <color name="button_material_light">#FFD6D7D7</color>
  <color name="cardview_dark_background">#FF424242</color>
  <color name="cardview_light_background">#FFFFFFFF</color>
  <color name="cardview_shadow_end_color">#03000000</color>
  <color name="cardview_shadow_start_color">#37000000</color>
  <color name="colorAccent">#FF06FFC0</color>
  <color name="colorPrimary">#FF179995</color>
  <color name="colorPrimaryDark">#FF06FFC0</color>
  <color name="color_001745">#FF001745</color>
  <color name="color_002841">#FF002841</color>
  <color name="color_00b112">#FF00B112</color>
  <color name="color_00eff1f2">#00EFF1F2</color>
  <color name="color_00f3f2f5">#00F3F2F5</color>
  <color name="color_00f3f3f5">#00F3F2F5</color>
  <color name="color_040614">#FF040614</color>
  <color name="color_053540">#FF053540</color>
  <color name="color_056562">#FF056562</color>
  <color name="color_062218">#FF062218</color>
  <color name="color_080808">#FF080808</color>
  <color name="color_090909">#FF090909</color>
  <color name="color_09625f">#FF09625F</color>
  <color name="color_0e0414">#FF0E0414</color>
  <color name="color_0e0b03">#FF0E0B03</color>
  <color name="color_0f2f3f5">#00F2F3F5</color>
  <color name="color_10d9d9d9">#1AD9D9D9</color>
  <color name="color_10white">#1AFFFFFF</color>
  <color name="color_111a1b">#FF111A1B</color>
  <color name="color_14033f">#FF14033F</color>
  <color name="color_150536">#FF150536</color>
  <color name="color_179995">#FF179995</color>
  <color name="color_191919">#FF191919</color>
  <color name="color_19191a">#FF19191A</color>
  <color name="color_1a1a1a">#FF1A1A1A</color>
  <color name="color_1a996daef">#1A996DAE</color>
  <color name="color_1a9b97">#FF1A9B97</color>
  <color name="color_1affffff">#1AFFFFFF</color>
  <color name="color_1c6a01">#FF1C6A01</color>
  <color name="color_1da2f5">#FF1DA2F5</color>
  <color name="color_20449aff">#33449AFF</color>
  <color name="color_20583ef4">#33583EF4</color>
  <color name="color_205ed227">#335ED227</color>
  <color name="color_20ff58b2">#33FF58B2</color>
  <color name="color_20ff9781">#33FF9781</color>
  <color name="color_20white">#33FFFFFF</color>
  <color name="color_212125">#FF212125</color>
  <color name="color_212125_40">#60212125</color>
  <color name="color_222222">#FF222222</color>
  <color name="color_229f9b">#FF229F9B</color>
  <color name="color_23201f">#FF23201F</color>
  <color name="color_232121">#FF232121</color>
  <color name="color_252525">#FF252525</color>
  <color name="color_25253f">#FF25253F</color>
  <color name="color_25bdd1">#FF25BDD1</color>
  <color name="color_26FFFFFF">#26FFFFFF</color>
  <color name="color_2aa9a5">#FF2AA9A5</color>
  <color name="color_2ac741">#FF2AC741</color>
  <color name="color_2b99fe">#FF2B99FE</color>
  <color name="color_2c0046">#FF2C0046</color>
  <color name="color_2c4d42">#FF2C4D42</color>
  <color name="color_2e2934">#FF2E2934</color>
  <color name="color_30white">#4DFFFFFF</color>
  <color name="color_316bff">#FF316BFF</color>
  <color name="color_333333">#FF333333</color>
  <color name="color_333333_a30">#4D333333</color>
  <color name="color_336f0bf">#336F0ABF</color>
  <color name="color_33e5b946">#33E5B946</color>
  <color name="color_343434">#FF343434</color>
  <color name="color_351800">#FF351800</color>
  <color name="color_361f55">#FF361F55</color>
  <color name="color_3706ca">#FF3706CA</color>
  <color name="color_3e2741">#FF3E2741</color>
  <color name="color_4011270c">#6611270C</color>
  <color name="color_40white">#66FFFFFF</color>
  <color name="color_413c47">#FF413C47</color>
  <color name="color_449aff">#FF449AFF</color>
  <color name="color_45white">#73FFFFFF</color>
  <color name="color_461d00">#FF461D00</color>
  <color name="color_471e12">#FF471E12</color>
  <color name="color_47c2be">#FF47C2BE</color>
  <color name="color_4DFFFFFF">#4DFFFFFF</color>
  <color name="color_501c6a01">#801C6A01</color>
  <color name="color_50white">#80FFFFFF</color>
  <color name="color_542f09">#FF542F09</color>
  <color name="color_543ede">#FF543EDE</color>
  <color name="color_583ef4">#FF583EF4</color>
  <color name="color_5892ee">#FF5892EE</color>
  <color name="color_5ed227">#FF5ED227</color>
  <color name="color_5white">#0DFFFFFF</color>
  <color name="color_6089da">#FF6089DA</color>
  <color name="color_60be6e08">#90BE6E08</color>
  <color name="color_61ffcf">#FF61FFCF</color>
  <color name="color_62d9d4">#FF62D9D4</color>
  <color name="color_646464">#FF646464</color>
  <color name="color_66000000">#66000000</color>
  <color name="color_663700">#FF663700</color>
  <color name="color_666666">#FF666666</color>
  <color name="color_66FFFFFF">#66FFFFFF</color>
  <color name="color_66ec41f1">#66EC41F1</color>
  <color name="color_6733d4">#FF6733D4</color>
  <color name="color_6a6a6a">#FF6A6A6A</color>
  <color name="color_6c6c6c">#FF6C6C6C</color>
  <color name="color_6d0000">#FF6D0000</color>
  <color name="color_6e5723">#FF6E5723</color>
  <color name="color_6e7bf3">#FF6E7BF3</color>
  <color name="color_6f6f6f">#FF6F6F6F</color>
  <color name="color_70white">#B2FFFFFF</color>
  <color name="color_73a2fc">#FF73A2FC</color>
  <color name="color_7482ff">#FF7482FF</color>
  <color name="color_7c7c7c">#FF7C7C7C</color>
  <color name="color_7d7d7d">#FF7D7D7D</color>
  <color name="color_7d7f80">#FF7D7F80</color>
  <color name="color_7e7e7e">#FF7E7E7E</color>
  <color name="color_7f25bdd1">#7F25BDD1</color>
  <color name="color_7f7f7f">#FF7F7F7F</color>
  <color name="color_7fdc93fe">#7FDC93FE</color>
  <color name="color_7fec9838">#7FEC9838</color>
  <color name="color_7fffee">#FF7FFFEE</color>
  <color name="color_80212125">#CC212125</color>
  <color name="color_808080">#FF808080</color>
  <color name="color_80FFFFFF">#80FFFFFF</color>
  <color name="color_80fde4ac">#CCFDE4AC</color>
  <color name="color_818181">#FF818181</color>
  <color name="color_83c5fe">#FF83C5FE</color>
  <color name="color_85ccff">#FF85CCFF</color>
  <color name="color_878888">#FF878888</color>
  <color name="color_8c19b5">#FF8C19B5</color>
  <color name="color_8cccca">#FF8CCCCA</color>
  <color name="color_8e8f92">#FF8E8F92</color>
  <color name="color_9074ff">#FF9074FF</color>
  <color name="color_909090">#FF909090</color>
  <color name="color_949494">#FF949494</color>
  <color name="color_9610ff">#FF9610FF</color>
  <color name="color_9611ff">#FF9611FF</color>
  <color name="color_973d3d">#FF973D3D</color>
  <color name="color_97b5fe">#FF97B5FE</color>
  <color name="color_990c47">#FF990C47</color>
  <color name="color_9912ff">#FF9912FF</color>
  <color name="color_999999">#FF999999</color>
  <color name="color_999cb2">#FF999CB2</color>
  <color name="color_99FFFFFF">#99FFFFFF</color>
  <color name="color_99c0fb">#FF99C0FB</color>
  <color name="color_99eff1f2">#99EFF1F2</color>
  <color name="color_9a6e24">#FF9A6E24</color>
  <color name="color_9b1cff">#FF9B1CFF</color>
  <color name="color_9c0c0c0c">#9C0C0C0C</color>
  <color name="color_9d004d">#FF9D004D</color>
  <color name="color_9edaff">#FF9EDAFF</color>
  <color name="color_B3FFFFFF">#B3FFFFFF</color>
  <color name="color_FCBB16">#FFFCBB16</color>
  <color name="color_FFD400">#FFFFD400</color>
  <color name="color_FFFFFF">#FFFFFFFF</color>
  <color name="color_a10_black">#1A000000</color>
  <color name="color_a129ff">#FFA129FF</color>
  <color name="color_a19391">#FFA19391</color>
  <color name="color_a22aff">#FFA22AFF</color>
  <color name="color_a2a2a2">#FFA2A2A2</color>
  <color name="color_a65cf0">#FFA65CF0</color>
  <color name="color_a70_black">#B2000000</color>
  <color name="color_a70_grey">#FFB3B3B3</color>
  <color name="color_a80_black">#CC000000</color>
  <color name="color_aa3337">#FFAA3337</color>
  <color name="color_aa35ff">#FFAA35FF</color>
  <color name="color_aaaaaa">#FFAAAAAA</color>
  <color name="color_abfbf8">#FFABFBF8</color>
  <color name="color_ac2b49">#FFAC2B49</color>
  <color name="color_acacac">#FFACACAC</color>
  <color name="color_acdad9">#FFACDAD9</color>
  <color name="color_act_yellow">#FFBAFFFF</color>
  <color name="color_ae43ff">#FFAE43FF</color>
  <color name="color_aeaeae">#FFAEAEAE</color>
  <color name="color_af4300">#FFAF4300</color>
  <color name="color_af620d">#FFAF620D</color>
  <color name="color_afb1b3">#FFAFB1B3</color>
  <color name="color_afebe9">#FFAFEBE9</color>
  <color name="color_agent_name">#FFFBDA43</color>
  <color name="color_app_base_color">#FF06FFC0</color>
  <color name="color_b1b1b1">#FFB1B1B1</color>
  <color name="color_b1b1b1_a70">#B3B1B1B1</color>
  <color name="color_b2b3b3b3">#B2B3B3B3</color>
  <color name="color_b3b3b3">#FFB3B3B3</color>
  <color name="color_b6b6b6">#FFB6B6B6</color>
  <color name="color_b7babc">#FFB7BABC</color>
  <color name="color_b92c56">#FFB92C56</color>
  <color name="color_b97efe">#FFB97EFE</color>
  <color name="color_bc51fe">#FFBC51FE</color>
  <color name="color_bc533c">#FFBC533C</color>
  <color name="color_bc64f4">#FFBC64F4</color>
  <color name="color_bdbdbd">#FFBDBDBD</color>
  <color name="color_be6e08">#FFBE6E08</color>
  <color name="color_black">#FF000000</color>
  <color name="color_black_a30">#4D000000</color>
  <color name="color_black_a40">#66000000</color>
  <color name="color_black_a50">#80000000</color>
  <color name="color_black_a60">#99141414</color>
  <color name="color_c06ef3">#FFC06EF3</color>
  <color name="color_c06f56">#FFE06F56</color>
  <color name="color_c0788d">#FFE0788D</color>
  <color name="color_c18f44">#FFC18F44</color>
  <color name="color_c2FFFFFF">#C2FFFFFF</color>
  <color name="color_c32f7e">#FFC32F7E</color>
  <color name="color_c3e6ff">#FFC3E6FF</color>
  <color name="color_c478ff">#FFC478FF</color>
  <color name="color_c7b08e">#FFC7B08E</color>
  <color name="color_c8f5f5">#FFE8F5F5</color>
  <color name="color_cac4c6">#FFCAC4C6</color>
  <color name="color_cc6df3">#FFCC6DF3</color>
  <color name="color_cccccc">#FFCCCCCC</color>
  <color name="color_cceff1f2">#CCEFF1F2</color>
  <color name="color_ce99ff">#FFCE99FF</color>
  <color name="color_cf5d4d">#FFCF5D4D</color>
  <color name="color_cfcfcf">#FFCFCFCF</color>
  <color name="color_cfd4ff">#FFCFD4FF</color>
  <color name="color_chat_other_text_msg_color">#FF212125</color>
  <color name="color_chat_text_msg_color">#FF333333</color>
  <color name="color_co6e14">#FFC06E14</color>
  <color name="color_d1d1d1">#FFD1D1D1</color>
  <color name="color_d240ea">#FFD240EA</color>
  <color name="color_d295f9">#FFD295F9</color>
  <color name="color_d2d2d2">#FFD2D2D2</color>
  <color name="color_d3b683">#FFD3B683</color>
  <color name="color_d3d3d3">#FFD3D3D3</color>
  <color name="color_d4d4d4">#FFD4D4D4</color>
  <color name="color_d5b269">#FFD5B269</color>
  <color name="color_d5d6d7">#FFD5D6D7</color>
  <color name="color_d6ae71">#FFD6AE71</color>
  <color name="color_d6cd9d">#FFD6CD9D</color>
  <color name="color_d7d7d7">#FFD7D7D7</color>
  <color name="color_d8d8d8">#FFD8D8D8</color>
  <color name="color_d9d9d9">#FFD9D9D9</color>
  <color name="color_dc93fe">#FFDC93FE</color>
  <color name="color_dd491a">#FFDD491A</color>
  <color name="color_de5cff">#FFDE5CFF</color>
  <color name="color_e05418">#FFE05418</color>
  <color name="color_e0d255">#FFE0D255</color>
  <color name="color_e0ffe7">#FFE0FFE7</color>
  <color name="color_e2e6e9">#FFE2E6E9</color>
  <color name="color_e4e4e4">#FFE4E4E4</color>
  <color name="color_e4f5ff">#73E4F5FF</color>
  <color name="color_e51919">#FFE51919</color>
  <color name="color_e5e5e5">#FFE5E5E5</color>
  <color name="color_e5fffe">#FFE5FFFE</color>
  <color name="color_e62684">#FFE62684</color>
  <color name="color_e6e6e6">#FFE6E6E6</color>
  <color name="color_e7aa08">#FFE7AA08</color>
  <color name="color_e7e7e7">#FFE7E7E7</color>
  <color name="color_e7ef39">#FFE7EF39</color>
  <color name="color_e9b137">#FFE9B137</color>
  <color name="color_e9e9e9">#FFE9E9E9</color>
  <color name="color_ebd6ff">#FFEBD6FF</color>
  <color name="color_ec3ffe">#FFEC3FFE</color>
  <color name="color_ec9838">#FFEC9838</color>
  <color name="color_ecc0fe">#FFECC0FE</color>
  <color name="color_ed5449">#FFED5449</color>
  <color name="color_edb247">#FFEDB247</color>
  <color name="color_edcfff">#FFEDCFFF</color>
  <color name="color_edd7ff">#FFEDD7FF</color>
  <color name="color_edeeef">#FFEDEEEF</color>
  <color name="color_edeff0">#FFEDEFF0</color>
  <color name="color_edf2f2">#FFEDF2F2</color>
  <color name="color_ee5897">#FFEE5897</color>
  <color name="color_eee1fd">#FFEEE1FD</color>
  <color name="color_efd689">#FFEFD689</color>
  <color name="color_efd9ff">#FFEFD9FF</color>
  <color name="color_f1f0f2">#FFF1F0F2</color>
  <color name="color_f1f2f3">#FFF1F2F3</color>
  <color name="color_f29629">#FFF29629</color>
  <color name="color_f2d05e">#FFF2D05E</color>
  <color name="color_f2d962">#FFF2D962</color>
  <color name="color_f2f2f2">#FFF2F2F2</color>
  <color name="color_f2f3f5">#FFF2F3F5</color>
  <color name="color_f35ca4">#FFF35CA4</color>
  <color name="color_f3b270">#FFF3B270</color>
  <color name="color_f3b700">#FFF3B700</color>
  <color name="color_f3cc6e">#FFF3CC6E</color>
  <color name="color_f3f2f5">#FFF3F2F5</color>
  <color name="color_f3f2fb">#FFF3F2FB</color>
  <color name="color_f3f3f3">#FFF3F3F3</color>
  <color name="color_f3f3f8">#FFF3F3F8</color>
  <color name="color_f48f64">#FFF48F64</color>
  <color name="color_f59fba">#FFF59FBA</color>
  <color name="color_f5dbaa">#FFF5DBAA</color>
  <color name="color_f5e0ff">#FFF5E0FF</color>
  <color name="color_f5f5f5">#FFF5F5F5</color>
  <color name="color_f5f6fa">#FFF5F6FA</color>
  <color name="color_f6a039">#FFF6A039</color>
  <color name="color_f6d06b">#FFF6D06B</color>
  <color name="color_f6d990">#FFF6D990</color>
  <color name="color_f6e0ff">#FFF6E0FF</color>
  <color name="color_f6ed90">#FFF6ED90</color>
  <color name="color_f6f6f6">#FFF6F6F6</color>
  <color name="color_f6ff4e">#FFF6FF4E</color>
  <color name="color_f7eba7">#FFF7EBA7</color>
  <color name="color_f7f7f7">#FFF7F7F7</color>
  <color name="color_f8aa51">#FFF8AA51</color>
  <color name="color_f8b542">#FFF8B542</color>
  <color name="color_f8e85a">#FFF8E85A</color>
  <color name="color_f8f2bf">#FFF8F2BF</color>
  <color name="color_f8f35e">#FFF8F35E</color>
  <color name="color_f8f8f8">#FFF8F8F8</color>
  <color name="color_f8f8fd">#FFF8F8FD</color>
  <color name="color_f9d300">#FFF9D300</color>
  <color name="color_f9f2ff">#FFF9F2FF</color>
  <color name="color_f9f9f9">#FFF9F9F9</color>
  <color name="color_fa45ff">#FFFA45FF</color>
  <color name="color_fada9f">#FFFADA9F</color>
  <color name="color_fb45ff">#FFFB45FF</color>
  <color name="color_fbb361">#FFFBB461</color>
  <color name="color_fbda43">#FFFBDA43</color>
  <co
```

## res/values/themes.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Themes extracted from resources.arsc (values: 303 entries) -->
<resources>
  <style name="ActivityTranslucent" parent="Theme.AppCompat.Light.NoActionBar">
    <item name="android:windowBackground">@android:color/transparent</item>
    <item name="android:windowNoTitle">true</item>
    <item name="android:windowIsTranslucent">true</item>
    <item name="android:windowContentOverlay">@null</item>
    <item name="android:windowAnimationStyle">@null</item>
    <item name="android:background">@android:color/transparent</item>
    <item name="android:backgroundDimEnabled">false</item>
    <item name="android:windowDisablePreview">true</item>
    <item name="android:colorBackgroundCacheHint">@null</item>
    <item name="android:windowActionBar">false</item>
    <item name="android:statusBarColor">@android:color/transparent</item>
  </style>
  <style name="AppTheme" parent="Theme.AppCompat.Light.NoActionBar">
    <item name="android:windowIsTranslucent">false</item>
    <item name="android:textViewStyle">@style/TextViewStyle.TextDirection</item>
    <item name="android:textCursorDrawable">@drawable/custom_cursor</item>
    <item name="android:windowTranslucentStatus">false</item>
    <item name="android:elevation">true</item>
    <item name="android:navigationBarColor">@android:color/transparent</item>
    <item name="colorAccent">@color/colorAccent</item>
    <item name="colorPrimary">@color/colorPrimary</item>
    <item name="colorPrimaryDark">@color/colorPrimaryDark</item>
    <item name="editTextStyle">@style/EditTextStyle.Alignment</item>
    <item name="statusBarBackground">@color/white</item>
  </style>
  <style name="AppTheme.Launch" parent="AppTheme">
    <item name="android:windowBackground">@mipmap/bg_launch_activity</item>
    <item name="android:windowIsTranslucent">false</item>
    <item name="android:fitsSystemWindows">false</item>
    <item name="android:windowFullscreen">false</item>
  </style>
  <style name="AppTheme.Login" parent="AppTheme">
    <item name="android:windowBackground">@mipmap/bg_launch_activity</item>
  </style>
  <style name="AuthenticationTheme" parent="Theme.AppCompat.Light.NoActionBar">
    <item name="android:backgroundDimAmount">0.1</item>
    <item name="android:windowBackground">@android:color/transparent</item>
    <item name="android:windowFrame">@android:color/transparent</item>
    <item name="android:windowNoTitle">true</item>
    <item name="android:windowIsFloating">true</item>
    <item name="android:windowIsTranslucent">true</item>
  </style>
  <style name="Base.Theme.AppCompat" parent="Base.V23.Theme.AppCompat">
  </style>
  <style name="Base.Theme.AppCompat.CompactMenu">
    <item name="android:listViewStyle">@style/Widget.AppCompat.ListView.Menu</item>
    <item name="android:windowAnimationStyle">@style/Animation.AppCompat.DropDownUp</item>
    <item name="android:itemTextAppearance">?android:attr/textAppearanceMedium</item>
  </style>
  <style name="Base.Theme.AppCompat.Dialog" parent="Base.V21.Theme.AppCompat.Dialog">
  </style>
  <style name="Base.Theme.AppCompat.Dialog.Alert" parent="Base.Theme.AppCompat.Dialog">
    <item name="android:windowMinWidthMajor">@dimen/abc_dialog_min_width_major</item>
    <item name="android:windowMinWidthMinor">@dimen/abc_dialog_min_width_minor</item>
  </style>
  <style name="Base.Theme.AppCompat.Dialog.FixedSize" parent="Base.Theme.AppCompat.Dialog">
    <item name="windowFixedHeightMajor">@dimen/abc_dialog_fixed_height_major</item>
    <item name="windowFixedHeightMinor">@dimen/abc_dialog_fixed_height_minor</item>
    <item name="windowFixedWidthMajor">@dimen/abc_dialog_fixed_width_major</item>
    <item name="windowFixedWidthMinor">@dimen/abc_dialog_fixed_width_minor</item>
  </style>
  <style name="Base.Theme.AppCompat.Dialog.MinWidth" parent="Base.Theme.AppCompat.Dialog">
    <item name="android:windowMinWidthMajor">@dimen/abc_dialog_min_width_major</item>
    <item name="android:windowMinWidthMinor">@dimen/abc_dialog_min_width_minor</item>
  </style>
  <style name="Base.Theme.AppCompat.DialogWhenLarge" parent="Theme.AppCompat">
  </style>
  <style name="Base.Theme.AppCompat.Light" parent="Base.V23.Theme.AppCompat.Light">
  </style>
  <style name="Base.Theme.AppCompat.Light.DarkActionBar" parent="Base.Theme.AppCompat.Light">
    <item name="actionBarPopupTheme">@style/ThemeOverlay.AppCompat.Light</item>
    <item name="actionBarTheme">@style/ThemeOverlay.AppCompat.Dark.ActionBar</item>
    <item name="actionBarWidgetTheme">@null</item>
    <item name="actionModeTheme">?attr/actionBarTheme</item>
    <item name="colorPrimary">@color/primary_material_dark</item>
    <item name="colorPrimaryDark">@color/primary_dark_material_dark</item>
    <item name="listChoiceBackgroundIndicator">@drawable/abc_list_selector_holo_dark</item>
  </style>
  <style name="Base.Theme.AppCompat.Light.Dialog" parent="Base.V21.Theme.AppCompat.Light.Dialog">
  </style>
  <style name="Base.Theme.AppCompat.Light.Dialog.Alert" parent="Base.Theme.AppCompat.Light.Dialog">
    <item name="android:windowMinWidthMajor">@dimen/abc_dialog_min_width_major</item>
    <item name="android:windowMinWidthMinor">@dimen/abc_dialog_min_width_minor</item>
  </style>
  <style name="Base.Theme.AppCompat.Light.Dialog.FixedSize" parent="Base.Theme.AppCompat.Light.Dialog">
    <item name="windowFixedHeightMajor">@dimen/abc_dialog_fixed_height_major</item>
    <item name="windowFixedHeightMinor">@dimen/abc_dialog_fixed_height_minor</item>
    <item name="windowFixedWidthMajor">@dimen/abc_dialog_fixed_width_major</item>
    <item name="windowFixedWidthMinor">@dimen/abc_dialog_fixed_width_minor</item>
  </style>
  <style name="Base.Theme.AppCompat.Light.Dialog.MinWidth" parent="Base.Theme.AppCompat.Light.Dialog">
    <item name="android:windowMinWidthMajor">@dimen/abc_dialog_min_width_major</item>
    <item name="android:windowMinWidthMinor">@dimen/abc_dialog_min_width_minor</item>
  </style>
  <style name="Base.Theme.AppCompat.Light.DialogWhenLarge" parent="Theme.AppCompat.Light">
  </style>
  <style name="Base.Theme.Material3.Dark" parent="Base.V24.Theme.Material3.Dark">
  </style>
  <style name="Base.Theme.Material3.Dark.BottomSheetDialog" parent="Base.V14.Theme.Material3.Dark.BottomSheetDialog">
  </style>
  <style name="Base.Theme.Material3.Dark.Dialog" parent="Base.V24.Theme.Material3.Dark.Dialog">
  </style>
  <style name="Base.Theme.Material3.Light" parent="Base.V24.Theme.Material3.Light">
  </style>
  <style name="Base.Theme.Material3.Light.BottomSheetDialog" parent="Base.V14.Theme.Material3.Light.BottomSheetDialog">
  </style>
  <style name="Base.Theme.Material3.Light.Dialog" parent="Base.V24.Theme.Material3.Light.Dialog">
  </style>
  <style name="Base.Theme.MaterialComponents" parent="Base.V21.Theme.MaterialComponents">
  </style>
  <style name="Base.Theme.MaterialComponents.Bridge" parent="Base.V14.Theme.MaterialComponents.Bridge">
  </style>
  <style name="Base.Theme.MaterialComponents.CompactMenu">
    <item name="android:listViewStyle">@style/Widget.AppCompat.ListView.Menu</item>
    <item name="android:windowAnimationStyle">@style/Animation.AppCompat.DropDownUp</item>
    <item name="android:itemTextAppearance">?android:attr/textAppearanceMedium</item>
  </style>
  <style name="Base.Theme.MaterialComponents.Dialog" parent="Base.V21.Theme.MaterialComponents.Dialog">
  </style>
  <style name="Base.Theme.MaterialComponents.Dialog.Alert" parent="Base.Theme.MaterialComponents.Dialog">
    <item name="android:windowMinWidthMajor">@dimen/abc_dialog_min_width_major</item>
    <item name="android:windowMinWidthMinor">@dimen/abc_dialog_min_width_minor</item>
  </style>
  <style name="Base.Theme.MaterialComponents.Dialog.Bridge" parent="Base.V14.Theme.MaterialComponents.Dialog.Bridge">
  </style>
  <style name="Base.Theme.MaterialComponents.Dialog.FixedSize" parent="Base.Theme.MaterialComponents.Dialog">
    <item name="windowFixedHeightMajor">@dimen/abc_dialog_fixed_height_major</item>
    <item name="windowFixedHeightMinor">@dimen/abc_dialog_fixed_height_minor</item>
    <item name="windowFixedWidthMajor">@dimen/abc_dialog_fixed_width_major</item>
    <item name="windowFixedWidthMinor">@dimen/abc_dialog_fixed_width_minor</item>
  </style>
  <style name="Base.Theme.MaterialComponents.Dialog.MinWidth" parent="Base.Theme.MaterialComponents.Dialog">
    <item name="android:windowMinWidthMajor">@dimen/abc_dialog_min_width_major</item>
    <item name="android:windowMinWidthMinor">@dimen/abc_dialog_min_width_minor</item>
  </style>
  <style name="Base.Theme.MaterialComponents.DialogWhenLarge" parent="Theme.MaterialComponents">
  </style>
  <style name="Base.Theme.MaterialComponents.Light" parent="Base.V21.Theme.MaterialComponents.Light">
  </style>
  <style name="Base.Theme.MaterialComponents.Light.Bridge" parent="Base.V14.Theme.MaterialComponents.Light.Bridge">
  </style>
  <style name="Base.Theme.MaterialComponents.Light.DarkActionBar" parent="Base.Theme.MaterialComponents.Light">
    <item name="actionBarTheme">@style/ThemeOverlay.MaterialComponents.Dark.ActionBar</item>
    <item name="actionBarWidgetTheme">@null</item>
    <item name="colorPrimary">@color/primary_material_dark</item>
    <item name="colorPrimaryDark">@color/primary_dark_material_dark</item>
    <item name="listChoiceBackgroundIndicator">@drawable/abc_list_selector_holo_dark</item>
  </style>
  <style name="Base.Theme.MaterialComponents.Light.DarkActionBar.Bridge" parent="Base.V14.Theme.MaterialComponents.Light.DarkActionBar.Bridge">
  </style>
  <style name="Base.Theme.MaterialComponents.Light.Dialog" parent="Base.V21.Theme.MaterialComponents.Light.Dialog">
  </style>
  <style name="Base.Theme.MaterialComponents.Light.Dialog.Alert" parent="Base.Theme.MaterialComponents.Light.Dialog">
    <item name="android:windowMinWidthMajor">@dimen/abc_dialog_min_width_major</item>
    <item name="android:windowMinWidthMinor">@dimen/abc_dialog_min_width_minor</item>
  </style>
  <style name="Base.Theme.MaterialComponents.Light.Dialog.Bridge" parent="Base.V14.Theme.MaterialComponents.Light.Dialog.Bridge">
  </style>
  <style name="Base.Theme.MaterialComponents.Light.Dialog.FixedSize" parent="Base.Theme.MaterialComponents.Light.Dialog">
    <item name="windowFixedHeightMajor">@dimen/abc_dialog_fixed_height_major</item>
    <item name="windowFixedHeightMinor">@dimen/abc_dialog_fixed_height_minor</item>
    <item name="windowFixedWidthMajor">@dimen/abc_dialog_fixed_width_major</item>
    <item name="windowFixedWidthMinor">@dimen/abc_dialog_fixed_width_minor</item>
  </style>
  <style name="Base.Theme.MaterialComponents.Light.Dialog.MinWidth" parent="Base.Theme.MaterialComponents.Light.Dialog">
    <item name="android:windowMinWidthMajor">@dimen/abc_dialog_min_width_major</item>
    <item name="android:windowMinWidthMinor">@dimen/abc_dialog_min_width_minor</item>
  </style>
  <style name="Base.Theme.MaterialComponents.Light.DialogWhenLarge" parent="Theme.MaterialComponents.Light">
  </style>
  <style name="Base.Theme.NoActionBar" parent="Theme.AppCompat.Light.NoActionBar">
  </style>
  <style name="Base.ThemeOverlay.AppCompat" parent="Platform.ThemeOverlay.AppCompat">
  </style>
  <style name="Base.ThemeOverlay.AppCompat.ActionBar" parent="Base.ThemeOverlay.AppCompat">
    <item name="colorControlNormal">?android:attr/textColorPrimary</item>
    <item name="searchViewStyle">@style/Widget.AppCompat.SearchView.ActionBar</item>
  </style>
  <style name="Base.ThemeOverlay.AppCompat.Dark" parent="Platform.ThemeOverlay.AppCompat.Dark">
    <item name="android:colorForeground">@color/foreground_material_dark</item>
    <item name="android:colorBackground">@color/background_material_dark</item>
    <item name="android:textColorPrimary">@color/abc_primary_text_material_dark</item>
    <item name="android:textColorPrimaryDisableOnly">@color/abc_primary_text_disable_only_material_dark</item>
    <item name="android:textColorSecondary">@color/abc_secondary_text_material_dark</item>
    <item name="android:textColorPrimaryInverse">@color/abc_primary_text_material_light</item>
    <item name="android:textColorSecondaryInverse">@color/abc_secondary_text_material_light</item>
    <item name="android:textColorHintInverse">@color/abc_hint_foreground_material_light</item>
    <item name="android:windowBackground">@color/background_material_dark</item>
    <item name="android:textColorHighlight">@color/highlighted_text_material_dark</item>
    <item name="android:textColorHint">@color/abc_hint_foreground_material_dark</item>
    <item name="android:colorForegroundInverse">@color/foreground_material_light</item>
    <item name="android:textColorTertiary">@color/abc_secondary_text_material_dark</item>
    <item name="android:textColorTertiaryInverse">@color/abc_secondary_text_material_light</item>
    <item name="android:colorBackgroundCacheHint">@color/abc_background_cache_hint_selector_material_dark</item>
    <item name="colorBackgroundFloating">@color/background_floating_material_dark</item>
    <item name="colorButtonNormal">@color/button_material_dark</item>
    <item name="colorControlHighlight">@color/ripple_material_dark</item>
    <item name="colorControlNormal">?android:attr/textColorSecondary</item>
    <item name="colorSwitchThumbNormal">@color/switch_thumb_material_dark</item>
    <item name="isLightTheme">false</item>
  </style>
  <style name="Base.ThemeOverlay.AppCompat.Dark.ActionBar" parent="Base.ThemeOverlay.AppCompat.Dark">
    <item name="colorControlNormal">?android:attr/textColorPrimary</item>
    <item name="searchViewStyle">@style/Widget.AppCompat.SearchView.ActionBar</item>
  </style>
  <style name="Base.ThemeOverlay.AppCompat.Dialog" parent="Base.V21.ThemeOverlay.AppCompat.Dialog">
  </style>
  <style name="Base.ThemeOverlay.AppCompat.Dialog.Alert" parent="Base.ThemeOverlay.AppCompat.Dialog">
    <item name="android:windowMinWidthMajor">@dimen/abc_dialog_min_width_major</item>
    <item name="android:windowMinWidthMinor">@dimen/abc_dialog_min_width_minor</item>
  </style>
  <style name="Base.ThemeOverlay.AppCompat.Light" parent="Platform.ThemeOverlay.AppCompat.Light">
    <item name="android:colorForeground">@color/foreground_material_light</item>
    <item name="android:colorBackground">@color/background_material_light</item>
    <item name="android:textColorPrimary">@color/abc_primary_text_material_light</item>
    <item name="android:textColorPrimaryDisableOnly">@color/abc_primary_text_disable_only_material_light</item>
    <item name="android:textColorSecondary">@color/abc_secondary_text_material_light</item>
    <item name="android:textColorPrimaryInverse">@color/abc_primary_text_material_dark</item>
    <item name="android:textColorSecondaryInverse">@color/abc_secondary_text_material_dark</item>
    <item name="android:textColorHintInverse">@color/abc_hint_foreground_material_dark</item>
    <item name="android:windowBackground">@color/background_material_light</item>
   
```

## res/values/styles.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Styles extracted from resources.arsc (values: 823 entries) -->
<resources>
  <style name="AlertDialog.AppCompat" parent="Base.AlertDialog.AppCompat">
  </style>
  <style name="AlertDialog.AppCompat.Light" parent="Base.AlertDialog.AppCompat.Light">
  </style>
  <style name="AndroidThemeColorAccentYellow">
    <item name="android:colorAccent">#FFFFFF00</item>
  </style>
  <style name="Animation.AppCompat.Dialog" parent="Base.Animation.AppCompat.Dialog">
  </style>
  <style name="Animation.AppCompat.DropDownUp" parent="Base.Animation.AppCompat.DropDownUp">
  </style>
  <style name="Animation.AppCompat.Tooltip" parent="Base.Animation.AppCompat.Tooltip">
  </style>
  <style name="Animation.Design.BottomSheetDialog" parent="Animation.AppCompat.Dialog">
    <item name="android:windowEnterAnimation">@anim/design_bottom_sheet_slide_in</item>
    <item name="android:windowExitAnimation">@anim/design_bottom_sheet_slide_out</item>
  </style>
  <style name="Animation.Keep" parent="android:Animation">
    <item name="android:windowEnterAnimation">@anim/anim_keep</item>
    <item name="android:windowExitAnimation">@anim/anim_keep</item>
  </style>
  <style name="Animation.MaterialComponents.BottomSheetDialog" parent="Animation.AppCompat.Dialog">
    <item name="android:windowEnterAnimation">@anim/mtrl_bottom_sheet_slide_in</item>
    <item name="android:windowExitAnimation">@anim/mtrl_bottom_sheet_slide_out</item>
  </style>
  <style name="Base.AlertDialog.AppCompat" parent="android:Widget">
    <item name="android:layout">@layout/abc_alert_dialog_material</item>
    <item name="buttonIconDimen">@dimen/abc_alert_dialog_button_dimen</item>
    <item name="listItemLayout">@layout/select_dialog_item_material</item>
    <item name="listLayout">@layout/abc_select_dialog_material</item>
    <item name="multiChoiceItemLayout">@layout/select_dialog_multichoice_material</item>
    <item name="singleChoiceItemLayout">@layout/select_dialog_singlechoice_material</item>
  </style>
  <style name="Base.AlertDialog.AppCompat.Light" parent="Base.AlertDialog.AppCompat">
  </style>
  <style name="Base.Animation.AppCompat.Dialog" parent="android:Animation">
    <item name="android:windowEnterAnimation">@anim/abc_popup_enter</item>
    <item name="android:windowExitAnimation">@anim/abc_popup_exit</item>
  </style>
  <style name="Base.Animation.AppCompat.DropDownUp" parent="android:Animation">
    <item name="android:windowEnterAnimation">@anim/abc_grow_fade_in_from_bottom</item>
    <item name="android:windowExitAnimation">@anim/abc_shrink_fade_out_from_bottom</item>
  </style>
  <style name="Base.Animation.AppCompat.Tooltip" parent="android:Animation">
    <item name="android:windowEnterAnimation">@anim/abc_tooltip_enter</item>
    <item name="android:windowExitAnimation">@anim/abc_tooltip_exit</item>
  </style>
  <style name="Base.CardView" parent="android:Widget">
    <item name="cardCornerRadius">@dimen/cardview_default_radius</item>
    <item name="cardElevation">@dimen/cardview_default_elevation</item>
    <item name="cardMaxElevation">@dimen/cardview_default_elevation</item>
    <item name="cardPreventCornerOverlap">true</item>
    <item name="cardUseCompatPadding">false</item>
  </style>
  <style name="Base.DialogWindowTitle.AppCompat" parent="android:Widget">
    <item name="android:textAppearance">@style/TextAppearance.AppCompat.Title</item>
    <item name="android:maxLines">1</item>
    <item name="android:scrollHorizontally">true</item>
  </style>
  <style name="Base.DialogWindowTitleBackground.AppCompat" parent="android:Widget">
    <item name="android:background">@null</item>
    <item name="android:paddingLeft">?attr/dialogPreferredPadding</item>
    <item name="android:paddingTop">@dimen/abc_dialog_padding_top_material</item>
    <item name="android:paddingRight">?attr/dialogPreferredPadding</item>
  </style>
  <style name="Base.MaterialAlertDialog.MaterialComponents.Title.Icon" parent="android:Widget">
    <item name="android:layout_width">32dp</item>
    <item name="android:layout_height">32dp</item>
    <item name="android:src">@null</item>
    <item name="android:scaleType">fitCenter</item>
    <item name="android:contentDescription">@string/icon_content_description</item>
  </style>
  <style name="Base.MaterialAlertDialog.MaterialComponents.Title.Panel" parent="android:Widget">
    <item name="android:paddingLeft">?attr/dialogPreferredPadding</item>
    <item name="android:paddingTop">@dimen/abc_dialog_padding_top_material</item>
    <item name="android:paddingRight">?attr/dialogPreferredPadding</item>
    <item name="android:layout_width">match_parent</item>
    <item name="android:layout_height">wrap_content</item>
  </style>
  <style name="Base.MaterialAlertDialog.MaterialComponents.Title.Text" parent="RtlOverlay.DialogWindowTitle.AppCompat">
    <item name="android:textAppearance">?attr/textAppearanceSubtitle1</item>
    <item name="android:textColor">@color/material_on_surface_emphasis_high_type</item>
    <item name="android:ellipsize">end</item>
    <item name="android:layout_width">wrap_content</item>
    <item name="android:layout_height">wrap_content</item>
    <item name="android:singleLine">true</item>
  </style>
  <style name="Base.TextAppearance.AppCompat" parent="android:TextAppearance.Material">
  </style>
  <style name="Base.TextAppearance.AppCompat.Body1" parent="android:TextAppearance.Material.Body1">
  </style>
  <style name="Base.TextAppearance.AppCompat.Body2" parent="android:TextAppearance.Material.Body2">
  </style>
  <style name="Base.TextAppearance.AppCompat.Button" parent="android:TextAppearance.Material.Button">
  </style>
  <style name="Base.TextAppearance.AppCompat.Caption" parent="android:TextAppearance.Material.Caption">
  </style>
  <style name="Base.TextAppearance.AppCompat.Display1" parent="android:TextAppearance.Material.Display1">
  </style>
  <style name="Base.TextAppearance.AppCompat.Display2" parent="android:TextAppearance.Material.Display2">
  </style>
  <style name="Base.TextAppearance.AppCompat.Display3" parent="android:TextAppearance.Material.Display3">
  </style>
  <style name="Base.TextAppearance.AppCompat.Display4" parent="android:TextAppearance.Material.Display4">
  </style>
  <style name="Base.TextAppearance.AppCompat.Headline" parent="android:TextAppearance.Material.Headline">
  </style>
  <style name="Base.TextAppearance.AppCompat.Inverse" parent="android:TextAppearance.Material.Inverse">
  </style>
  <style name="Base.TextAppearance.AppCompat.Large" parent="android:TextAppearance.Material.Large">
  </style>
  <style name="Base.TextAppearance.AppCompat.Large.Inverse" parent="android:TextAppearance.Material.Large.Inverse">
  </style>
  <style name="Base.TextAppearance.AppCompat.Light.Widget.PopupMenu.Large" parent="android:TextAppearance.Material.Widget.PopupMenu.Large">
  </style>
  <style name="Base.TextAppearance.AppCompat.Light.Widget.PopupMenu.Small" parent="android:TextAppearance.Material.Widget.PopupMenu.Small">
  </style>
  <style name="Base.TextAppearance.AppCompat.Medium" parent="android:TextAppearance.Material.Medium">
  </style>
  <style name="Base.TextAppearance.AppCompat.Medium.Inverse" parent="android:TextAppearance.Material.Medium.Inverse">
  </style>
  <style name="Base.TextAppearance.AppCompat.Menu" parent="android:TextAppearance.Material.Menu">
  </style>
  <style name="Base.TextAppearance.AppCompat.SearchResult">
    <item name="android:textStyle">normal</item>
    <item name="android:textColor">?android:attr/textColorPrimary</item>
    <item name="android:textColorHint">?android:attr/textColorHint</item>
  </style>
  <style name="Base.TextAppearance.AppCompat.SearchResult.Subtitle" parent="android:TextAppearance.Material.SearchResult.Subtitle">
  </style>
  <style name="Base.TextAppearance.AppCompat.SearchResult.Title" parent="android:TextAppearance.Material.SearchResult.Title">
  </style>
  <style name="Base.TextAppearance.AppCompat.Small" parent="android:TextAppearance.Material.Small">
  </style>
  <style name="Base.TextAppearance.AppCompat.Small.Inverse" parent="android:TextAppearance.Material.Small.Inverse">
  </style>
  <style name="Base.TextAppearance.AppCompat.Subhead" parent="android:TextAppearance.Material.Subhead">
  </style>
  <style name="Base.TextAppearance.AppCompat.Subhead.Inverse" parent="Base.TextAppearance.AppCompat.Subhead">
    <item name="android:textColor">?android:attr/textColorPrimaryInverse</item>
    <item name="android:textColorHighlight">?android:attr/textColorHighlightInverse</item>
    <item name="android:textColorHint">?android:attr/textColorHintInverse</item>
    <item name="android:textColorLink">?android:attr/textColorLinkInverse</item>
  </style>
  <style name="Base.TextAppearance.AppCompat.Title" parent="android:TextAppearance.Material.Title">
  </style>
  <style name="Base.TextAppearance.AppCompat.Title.Inverse" parent="Base.TextAppearance.AppCompat.Title">
    <item name="android:textColor">?android:attr/textColorPrimaryInverse</item>
    <item name="android:textColorHighlight">?android:attr/textColorHighlightInverse</item>
    <item name="android:textColorHint">?android:attr/textColorHintInverse</item>
    <item name="android:textColorLink">?android:attr/textColorLinkInverse</item>
  </style>
  <style name="Base.TextAppearance.AppCompat.Tooltip" parent="Base.TextAppearance.AppCompat">
    <item name="android:textSize">14sp</item>
  </style>
  <style name="Base.TextAppearance.AppCompat.Widget.ActionBar.Menu" parent="android:TextAppearance.Material.Widget.ActionBar.Menu">
  </style>
  <style name="Base.TextAppearance.AppCompat.Widget.ActionBar.Subtitle" parent="android:TextAppearance.Material.Widget.ActionBar.Subtitle">
  </style>
  <style name="Base.TextAppearance.AppCompat.Widget.ActionBar.Subtitle.Inverse" parent="android:TextAppearance.Material.Widget.ActionBar.Subtitle.Inverse">
  </style>
  <style name="Base.TextAppearance.AppCompat.Widget.ActionBar.Title" parent="android:TextAppearance.Material.Widget.ActionBar.Title">
  </style>
  <style name="Base.TextAppearance.AppCompat.Widget.ActionBar.Title.Inverse" parent="android:TextAppearance.Material.Widget.ActionBar.Title.Inverse">
  </style>
  <style name="Base.TextAppearance.AppCompat.Widget.ActionMode.Subtitle" parent="android:TextAppearance.Material.Widget.ActionMode.Subtitle">
  </style>
  <style name="Base.TextAppearance.AppCompat.Widget.ActionMode.Title" parent="android:TextAppearance.Material.Widget.ActionMode.Title">
  </style>
  <style name="Base.TextAppearance.AppCompat.Widget.Button" parent="android:TextAppearance.Material.Widget.Button">
  </style>
  <style name="Base.TextAppearance.AppCompat.Widget.Button.Borderless.Colored" parent="android:TextAppearance.Material.Widget.Button.Borderless.Colored">
  </style>
  <style name="Base.TextAppearance.AppCompat.Widget.Button.Colored" parent="android:TextAppearance.Material.Widget.Button.Colored">
  </style>
  <style name="Base.TextAppearance.AppCompat.Widget.Button.Inverse" parent="android:TextAppearance.Material.Widget.Button.Inverse">
  </style>
  <style name="Base.TextAppearance.AppCompat.Widget.DropDownItem" parent="android:TextAppearance.Small">
    <item name="android:textColor">?android:attr/textColorPrimaryDisableOnly</item>
  </style>
  <style name="Base.TextAppearance.AppCompat.Widget.PopupMenu.Header" parent="TextAppearance.AppCompat">
    <item name="android:textSize">@dimen/abc_text_size_menu_header_material</item>
    <item name="android:textColor">?android:attr/textColorSecondary</item>
    <item name="android:fontFamily">sans-serif-medium</item>
  </style>
  <style name="Base.TextAppearance.AppCompat.Widget.PopupMenu.Large" parent="android:TextAppearance.Material.Widget.PopupMenu.Large">
  </style>
  <style name="Base.TextAppearance.AppCompat.Widget.PopupMenu.Small" parent="android:TextAppearance.Material.Widget.PopupMenu.Small">
  </style>
  <style name="Base.TextAppearance.AppCompat.Widget.Switch" parent="android:TextAppearance.Material.Button">
  </style>
  <style name="Base.TextAppearance.AppCompat.Widget.TextView.SpinnerItem" parent="android:TextAppearance.Material.Widget.TextView.SpinnerItem">
  </style>
  <style name="Base.TextAppearance.Material3.LabelLarge" parent="TextAppearance.MaterialComponents.Body2">
    <item name="android:textSize">@dimen/m3_sys_typescale_label_large_text_size</item>
    <item name="android:textStyle">bold</item>
    <item name="android:textAllCaps">@bool/m3_sys_typescale_label_large_text_all_caps</item>
    <item name="android:fontFamily">@string/m3_sys_typescale_label_large_font</item>
    <item name="android:letterSpacing">@dimen/m3_sys_typescale_label_large_letter_spacing</item>
    <item name="fontFamily">@string/m3_sys_typescale_label_large_font</item>
  </style>
  <style name="Base.TextAppearance.Material3.LabelMedium" parent="TextAppearance.MaterialComponents.Caption">
    <item name="android:textSize">@dimen/m3_sys_typescale_label_medium_text_size</item>
    <item name="android:textStyle">bold</item>
    <item name="android:textAllCaps">@bool/m3_sys_typescale_label_medium_text_all_caps</item>
    <item name="android:fontFamily">@string/m3_sys_typescale_label_medium_font</item>
    <item name="android:letterSpacing">@dimen/m3_sys_typescale_label_medium_letter_spacing</item>
    <item name="fontFamily">@string/m3_sys_typescale_label_medium_font</item>
  </style>
  <style name="Base.TextAppearance.Material3.LabelSmall" parent="TextAppearance.MaterialComponents.Caption">
    <item name="android:textSize">@dimen/m3_sys_typescale_label_small_text_size</item>
    <item name="android:textStyle">bold</item>
    <item name="android:textAllCaps">@bool/m3_sys_typescale_label_small_text_all_caps</item>
    <item name="android:fontFamily">@string/m3_sys_typescale_label_small_font</item>
    <item name="android:letterSpacing">@dimen/m3_sys_typescale_label_small_letter_spacing</item>
    <item name="fontFamily">@string/m3_sys_typescale_label_small_font</item>
  </style>
  <style name="Base.TextAppearance.Material3.TitleMedium" parent="TextAppearance.MaterialComponents.Subtitle1">
    <item name="android:textSize">@dimen/m3_sys_typescale_title_medium_text_size</item>
    <item name="android:textStyle">bold</item>
    <item name="android:textAllCaps">@bool/m3_sys_typescale_title_medium_text_all_caps</item>
    <item name="android:fontFamily">@string/m3_sys_typescale_title_medium_font</item>
    <item name="android:letterSpacing">@dimen/m3_sys_typescale_title_medium_letter_spacing</item>
    <item name="fontFamily">@string/m3_sys_typescale_title_medium_font</item>
  </style>
  <style name="Base.TextAppearance.Material3.TitleSmall" parent="TextAppearance.MaterialComponents.Subtitle2">
    <item name="android:textSize">@dimen/m3_sys_typescale_title_small_text_size</item>
    <item name="android:textStyle">bold</item>
    <item name="android:textAllCaps">@bool/m3_sys_typescale_title_small_text_all_caps</item>
    <item name="android
```

## res/values/dimens.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
  <dimen name="WheelIndicatorSize">2dp</dimen>
  <dimen name="WheelItemSpace">12dp</dimen>
  <dimen name="WheelItemTextSize">19sp</dimen>
  <dimen name="WheelMargins">8dp</dimen>
  <dimen name="_sw_100dp">-100dp</dimen>
  <dimen name="_sw_10dp">-10dp</dimen>
  <dimen name="_sw_11dp">-11dp</dimen>
  <dimen name="_sw_12dp">-12dp</dimen>
  <dimen name="_sw_13dp">-13dp</dimen>
  <dimen name="_sw_14dp">-14dp</dimen>
  <dimen name="_sw_15dp">-15dp</dimen>
  <dimen name="_sw_16dp">-16dp</dimen>
  <dimen name="_sw_17dp">-17dp</dimen>
  <dimen name="_sw_18dp">-18dp</dimen>
  <dimen name="_sw_19dp">-19dp</dimen>
  <dimen name="_sw_1dp">-1dp</dimen>
  <dimen name="_sw_20dp">-20dp</dimen>
  <dimen name="_sw_21dp">-21dp</dimen>
  <dimen name="_sw_22dp">-22dp</dimen>
  <dimen name="_sw_23dp">-23dp</dimen>
  <dimen name="_sw_24dp">-24dp</dimen>
  <dimen name="_sw_25dp">-25dp</dimen>
  <dimen name="_sw_26dp">-26dp</dimen>
  <dimen name="_sw_27dp">-27dp</dimen>
  <dimen name="_sw_28dp">-28dp</dimen>
  <dimen name="_sw_29dp">-29dp</dimen>
  <dimen name="_sw_2dp">-2dp</dimen>
  <dimen name="_sw_30dp">-30dp</dimen>
  <dimen name="_sw_31dp">-31dp</dimen>
  <dimen name="_sw_32dp">-32dp</dimen>
  <dimen name="_sw_33dp">-33dp</dimen>
  <dimen name="_sw_34dp">-34dp</dimen>
  <dimen name="_sw_35dp">-35dp</dimen>
  <dimen name="_sw_36dp">-36dp</dimen>
  <dimen name="_sw_37dp">-37dp</dimen>
  <dimen name="_sw_38dp">-38dp</dimen>
  <dimen name="_sw_39dp">-39dp</dimen>
  <dimen name="_sw_3dp">-3dp</dimen>
  <dimen name="_sw_40dp">-40dp</dimen>
  <dimen name="_sw_41dp">-41dp</dimen>
  <dimen name="_sw_42dp">-42dp</dimen>
  <dimen name="_sw_43dp">-43dp</dimen>
  <dimen name="_sw_44dp">-44dp</dimen>
  <dimen name="_sw_45dp">-45dp</dimen>
  <dimen name="_sw_46dp">-46dp</dimen>
  <dimen name="_sw_47dp">-47dp</dimen>
  <dimen name="_sw_48dp">-48dp</dimen>
  <dimen name="_sw_49dp">-49dp</dimen>
  <dimen name="_sw_4dp">-4dp</dimen>
  <dimen name="_sw_50dp">-50dp</dimen>
  <dimen name="_sw_51dp">-51dp</dimen>
  <dimen name="_sw_52dp">-52dp</dimen>
  <dimen name="_sw_53dp">-53dp</dimen>
  <dimen name="_sw_54dp">-54dp</dimen>
  <dimen name="_sw_55dp">-55dp</dimen>
  <dimen name="_sw_56dp">-56dp</dimen>
  <dimen name="_sw_57dp">-57dp</dimen>
  <dimen name="_sw_58dp">-58dp</dimen>
  <dimen name="_sw_59dp">-59dp</dimen>
  <dimen name="_sw_5dp">-5dp</dimen>
  <dimen name="_sw_60dp">-60dp</dimen>
  <dimen name="_sw_61dp">-61dp</dimen>
  <dimen name="_sw_62dp">-62dp</dimen>
  <dimen name="_sw_63dp">-63dp</dimen>
  <dimen name="_sw_64dp">-64dp</dimen>
  <dimen name="_sw_65dp">-65dp</dimen>
  <dimen name="_sw_66dp">-66dp</dimen>
  <dimen name="_sw_67dp">-67dp</dimen>
  <dimen name="_sw_68dp">-68dp</dimen>
  <dimen name="_sw_69dp">-69dp</dimen>
  <dimen name="_sw_6dp">-6dp</dimen>
  <dimen name="_sw_70dp">-70dp</dimen>
  <dimen name="_sw_71dp">-71dp</dimen>
  <dimen name="_sw_72dp">-72dp</dimen>
  <dimen name="_sw_73dp">-73dp</dimen>
  <dimen name="_sw_74dp">-74dp</dimen>
  <dimen name="_sw_75dp">-75dp</dimen>
  <dimen name="_sw_76dp">-76dp</dimen>
  <dimen name="_sw_77dp">-77dp</dimen>
  <dimen name="_sw_78dp">-78dp</dimen>
  <dimen name="_sw_79dp">-79dp</dimen>
  <dimen name="_sw_7dp">-7dp</dimen>
  <dimen name="_sw_80dp">-80dp</dimen>
  <dimen name="_sw_81dp">-81dp</dimen>
  <dimen name="_sw_82dp">-82dp</dimen>
  <dimen name="_sw_83dp">-83dp</dimen>
  <dimen name="_sw_84dp">-84dp</dimen>
  <dimen name="_sw_85dp">-85dp</dimen>
  <dimen name="_sw_86dp">-86dp</dimen>
  <dimen name="_sw_87dp">-87dp</dimen>
  <dimen name="_sw_88dp">-88dp</dimen>
  <dimen name="_sw_89dp">-89dp</dimen>
  <dimen name="_sw_8dp">-8dp</dimen>
  <dimen name="_sw_90dp">-90dp</dimen>
  <dimen name="_sw_91dp">-91dp</dimen>
  <dimen name="_sw_92dp">-92dp</dimen>
  <dimen name="_sw_93dp">-93dp</dimen>
  <dimen name="_sw_94dp">-94dp</dimen>
  <dimen name="_sw_95dp">-95dp</dimen>
  <dimen name="_sw_96dp">-96dp</dimen>
  <dimen name="_sw_97dp">-97dp</dimen>
  <dimen name="_sw_98dp">-98dp</dimen>
  <dimen name="_sw_99dp">-99dp</dimen>
  <dimen name="_sw_9dp">-9dp</dimen>
  <dimen name="abc_action_bar_content_inset_material">16dp</dimen>
  <dimen name="abc_action_bar_content_inset_with_nav">72dp</dimen>
  <dimen name="abc_action_bar_default_height_material">56dp</dimen>
  <dimen name="abc_action_bar_default_padding_end_material">0dp</dimen>
  <dimen name="abc_action_bar_default_padding_start_material">0dp</dimen>
  <dimen name="abc_action_bar_elevation_material">4dp</dimen>
  <dimen name="abc_action_bar_icon_vertical_padding_material">16dp</dimen>
  <dimen name="abc_action_bar_overflow_padding_end_material">10dp</dimen>
  <dimen name="abc_action_bar_overflow_padding_start_material">6dp</dimen>
  <dimen name="abc_action_bar_stacked_max_height">48dp</dimen>
  <dimen name="abc_action_bar_stacked_tab_max_width">180dp</dimen>
  <dimen name="abc_action_bar_subtitle_bottom_margin_material">5dp</dimen>
  <dimen name="abc_action_bar_subtitle_top_margin_material">-3dp</dimen>
  <dimen name="abc_action_button_min_height_material">48dp</dimen>
  <dimen name="abc_action_button_min_width_material">48dp</dimen>
  <dimen name="abc_action_button_min_width_overflow_material">36dp</dimen>
  <dimen name="abc_alert_dialog_button_bar_height">48dp</dimen>
  <dimen name="abc_alert_dialog_button_dimen">48dp</dimen>
  <dimen name="abc_button_inset_vertical_material">6dp</dimen>
  <dimen name="abc_button_padding_horizontal_material">8dp</dimen>
  <dimen name="abc_cascading_menus_min_smallest_width">720dp</dimen>
  <dimen name="abc_config_prefDialogWidth">320dp</dimen>
  <dimen name="abc_control_corner_material">2dp</dimen>
  <dimen name="abc_control_inset_material">4dp</dimen>
  <dimen name="abc_control_padding_material">4dp</dimen>
  <dimen name="abc_dialog_corner_radius_material">2dp</dimen>
  <dimen name="abc_dialog_fixed_width_major">320dp</dimen>
  <dimen name="abc_dialog_fixed_width_minor">320dp</dimen>
  <dimen name="abc_dialog_list_padding_bottom_no_buttons">8dp</dimen>
  <dimen name="abc_dialog_list_padding_top_no_title">8dp</dimen>
  <dimen name="abc_dialog_padding_material">24dp</dimen>
  <dimen name="abc_dialog_padding_top_material">18dp</dimen>
  <dimen name="abc_dialog_title_divider_material">8dp</dimen>
  <dimen name="abc_dropdownitem_icon_width">32dp</dimen>
  <dimen name="abc_dropdownitem_text_padding_left">8dp</dimen>
  <dimen name="abc_dropdownitem_text_padding_right">8dp</dimen>
  <dimen name="abc_edit_text_inset_bottom_material">7dp</dimen>
  <dimen name="abc_edit_text_inset_horizontal_material">4dp</dimen>
  <dimen name="abc_edit_text_inset_top_material">10dp</dimen>
  <dimen name="abc_floating_window_z">16dp</dimen>
  <dimen name="abc_list_item_height_large_material">80dp</dimen>
  <dimen name="abc_list_item_height_material">64dp</dimen>
  <dimen name="abc_list_item_height_small_material">48dp</dimen>
  <dimen name="abc_panel_menu_list_width">296dp</dimen>
  <dimen name="abc_progress_bar_height_material">4dp</dimen>
  <dimen name="abc_search_view_preferred_height">48dp</dimen>
  <dimen name="abc_search_view_preferred_width">320dp</dimen>
  <dimen name="abc_seekbar_track_background_height_material">2dp</dimen>
  <dimen name="abc_seekbar_track_progress_height_material">2dp</dimen>
  <dimen name="abc_select_dialog_padding_start_material">20dp</dimen>
  <dimen name="abc_star_big">48dp</dimen>
  <dimen name="abc_star_medium">36dp</dimen>
  <dimen name="abc_star_small">16dp</dimen>
  <dimen name="abc_switch_padding">0px</dimen>
  <dimen name="abc_text_size_body_1_material">14sp</dimen>
  <dimen name="abc_text_size_body_2_material">14sp</dimen>
  <dimen name="abc_text_size_button_material">14sp</dimen>
  <dimen name="abc_text_size_caption_material">12sp</dimen>
  <dimen name="abc_text_size_display_1_material">34sp</dimen>
  <dimen name="abc_text_size_display_2_material">45sp</dimen>
  <dimen name="abc_text_size_display_3_material">56sp</dimen>
  <dimen name="abc_text_size_display_4_material">112sp</dimen>
  <dimen name="abc_text_size_headline_material">24sp</dimen>
  <dimen name="abc_text_size_large_material">22sp</dimen>
  <dimen name="abc_text_size_medium_material">18sp</dimen>
  <dimen name="abc_text_size_menu_header_material">14sp</dimen>
  <dimen name="abc_text_size_menu_material">16sp</dimen>
  <dimen name="abc_text_size_small_material">14sp</dimen>
  <dimen name="abc_text_size_subhead_material">16sp</dimen>
  <dimen name="abc_text_size_subtitle_material_toolbar">16dp</dimen>
  <dimen name="abc_text_size_title_material">20sp</dimen>
  <dimen name="abc_text_size_title_material_toolbar">20dp</dimen>
  <dimen name="action_bar_size">16dp</dimen>
  <dimen name="album_dp_10">10dp</dimen>
  <dimen name="album_dp_4">4dp</dimen>
  <dimen name="appcompat_dialog_background_inset">16dp</dimen>
  <dimen name="browser_actions_context_menu_max_width">500dp</dimen>
  <dimen name="browser_actions_context_menu_min_padding">20dp</dimen>
  <dimen name="cardview_compat_inset_shadow">1dp</dimen>
  <dimen name="cardview_default_elevation">2dp</dimen>
  <dimen name="cardview_default_radius">2dp</dimen>
  <dimen name="clock_face_margin_start">64dp</dimen>
  <dimen name="com_facebook_auth_dialog_corner_radius">2dp</dimen>
  <dimen name="com_facebook_auth_dialog_corner_radius_oversized">4dp</dimen>
  <dimen name="com_facebook_button_corner_radius">4dp</dimen>
  <dimen name="com_facebook_button_login_corner_radius">3dp</dimen>
  <dimen name="com_facebook_likeboxcountview_border_radius">3dp</dimen>
  <dimen name="com_facebook_likeboxcountview_border_width">1dp</dimen>
  <dimen name="com_facebook_likeboxcountview_caret_height">3dp</dimen>
  <dimen name="com_facebook_likeboxcountview_caret_width">6dp</dimen>
  <dimen name="com_facebook_likeboxcountview_text_padding">6dp</dimen>
  <dimen name="com_facebook_likeboxcountview_text_size">11sp</dimen>
  <dimen name="com_facebook_likeview_edge_padding">2dp</dimen>
  <dimen name="com_facebook_likeview_internal_padding">6dp</dimen>
  <di
```

## res/color/checkbox_themeable_attribute_color.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<selector xmlns:android="http://schemas.android.com/apk/res/android">
  <item android:state_checked="true" android:color="?attr/colorControlActivated" />
  <item android:color="?attr/colorOnSurface" />
</selector>
```

## res/color/color_agency_revew.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<selector xmlns:android="http://schemas.android.com/apk/res/android">
  <item android:state_checked="false" android:color="@color/theme_color" />
  <item android:state_checked="true" android:color="@color/white" />
</selector>
```

## res/color/color_agency_salary_payment_method.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<selector xmlns:android="http://schemas.android.com/apk/res/android">
  <item android:state_selected="false" android:color="@color/color_333333" />
  <item android:state_selected="true" android:color="@color/white" />
</selector>
```

## res/color/color_game_room_type.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<selector xmlns:android="http://schemas.android.com/apk/res/android">
  <item android:state_checked="true" android:color="@color/black" />
  <item android:state_checked="false" android:color="@color/white" />
</selector>
```

## res/color/color_gift_name.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<selector xmlns:android="http://schemas.android.com/apk/res/android">
  <item android:state_selected="false" android:color="@color/color_ffc01e" />
  <item android:state_selected="true" android:color="@color/color_white" />
</selector>
```

## res/color/color_item_base_tab_text.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<selector xmlns:android="http://schemas.android.com/apk/res/android">
  <item android:state_selected="false" android:color="@color/color_acdad9" />
  <item android:state_selected="true" android:color="@color/color_white" />
</selector>
```

## res/color/color_mall_sku.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<selector xmlns:android="http://schemas.android.com/apk/res/android">
  <item android:state_selected="false" android:color="#80ffffff" />
  <item android:state_selected="true" android:color="@color/theme_color" />
</selector>
```

## res/color/color_pk_ranking_day_week_text.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<selector xmlns:android="http://schemas.android.com/apk/res/android">
  <item android:state_checked="true" android:color="#fff3b300" />
  <item android:color="#ff988d88" />
</selector>
```

## res/color/color_ranking_text.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<selector xmlns:android="http://schemas.android.com/apk/res/android">
  <item android:state_checked="true" android:color="#ff070c0e" />
  <item android:state_checked="false" android:color="@color/color_white" />
</selector>
```

## res/color/color_room_info_follow.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<selector xmlns:android="http://schemas.android.com/apk/res/android">
  <item android:state_selected="false" android:color="@color/color_white" />
  <item android:state_selected="true" android:color="@color/color_7e7e7e" />
</selector>
```

## res/drawable-ldrtl-v17/bg_first_recharge.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<layer-list xmlns:android="http://schemas.android.com/apk/res/android">
  <item>
    <shape>
      <gradient
          android:startColor="#ff08bc93"
          android:endColor="#ff045643"
          android:angle="0" />
      <corners android:topLeftRadius="100dp" android:bottomLeftRadius="100dp" />
    </shape>
  </item>
  <item
      android:top="1dp"
      android:bottom="1dp"
      android:start="1dp"
      android:end="1dp">
    <shape>
      <solid android:color="#ff104b30" />
      <corners android:topLeftRadius="100dp" android:bottomLeftRadius="100dp" />
    </shape>
  </item>
</layer-list>
```

## res/drawable-ldrtl-v17/bg_gift_quantity1.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<layer-list xmlns:android="http://schemas.android.com/apk/res/android">
  <item>
    <shape>
      <gradient
          android:startColor="#00ffffff"
          android:endColor="#33ffffff"
          android:angle="0" />
      <corners android:topRightRadius="100dp" android:bottomRightRadius="100dp" />
    </shape>
  </item>
  <item>
    <shape>
      <gradient
          android:startColor="#00e5bf00"
          android:endColor="#e5e5bf00"
          android:angle="0"
          android:centerColor="#e5998000" />
      <corners android:topRightRadius="100dp" android:bottomRightRadius="100dp" />
      <stroke android:width="1dp" android:color="@color/transparent" />
    </shape>
  </item>
</layer-list>
```

## res/drawable-ldrtl-v17/bg_gift_quantity2.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<layer-list xmlns:android="http://schemas.android.com/apk/res/android">
  <item>
    <shape>
      <gradient
          android:startColor="#00ffffff"
          android:endColor="#33ffffff"
          android:angle="0" />
      <corners android:topRightRadius="100dp" android:bottomRightRadius="100dp" />
    </shape>
  </item>
  <item>
    <shape>
      <gradient
          android:startColor="#0000cc00"
          android:endColor="#e500cc00"
          android:angle="0"
          android:centerColor="#e5008000" />
      <corners android:topRightRadius="100dp" android:bottomRightRadius="100dp" />
      <stroke android:width="1dp" android:color="@color/transparent" />
    </shape>
  </item>
</layer-list>
```

## res/drawable-ldrtl-v17/bg_gift_quantity3.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<layer-list xmlns:android="http://schemas.android.com/apk/res/android">
  <item>
    <shape>
      <gradient
          android:startColor="#00ffffff"
          android:endColor="#33ffffff"
          android:angle="0" />
      <corners android:topRightRadius="100dp" android:bottomRightRadius="100dp" />
    </shape>
  </item>
  <item>
    <shape>
      <gradient
          android:startColor="#00cc00cc"
          android:endColor="#e5cc00cc"
          android:angle="0"
          android:centerColor="#e5800080" />
      <corners android:topRightRadius="100dp" android:bottomRightRadius="100dp" />
      <stroke android:width="1dp" android:color="@color/transparent" />
    </shape>
  </item>
</layer-list>
```

## res/drawable-ldrtl-v17/bg_label_e8_r8.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android" android:shape="0">
  <solid android:color="#ffe8f5f5" />
  <corners android:topLeftRadius="@dimen/sw_8dp" android:bottomRightRadius="@dimen/sw_8dp" />
</shape>
```

## res/drawable-ldrtl-v17/bg_sr_top_menu.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android">
  <corners android:topRightRadius="@dimen/sw_41dp" android:bottomRightRadius="@dimen/sw_41dp" />
  <solid android:color="@color/transparent20" />
</shape>
```

## res/drawable-ldrtl-v17/bg_user_backpack_label.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android">
  <gradient
      android:startColor="#ff9711ff"
      android:endColor="#fffa45ff"
      android:angle="0" />
  <corners
      android:topLeftRadius="16dp"
      android:topRightRadius="8dp"
      android:bottomLeftRadius="16dp"
      android:bottomRightRadius="0dp" />
</shape>
```

## res/drawable-ldrtl-v17/bg_user_info_in_room.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android" android:useLevel="false">
  <gradient
      android:startColor="#fff241ff"
      android:endColor="#ff9f15ff"
      android:angle="180" />
  <corners android:topRightRadius="100dp" android:bottomRightRadius="100dp" />
</shape>
```

## res/drawable-ldrtl-v17/bg_voice_room_rules_btn.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android">
  <gradient
      android:startColor="#fffffbef"
      android:endColor="#fff09e00"
      android:angle="270"
      android:centerColor="#ffffdd78" />
  <corners android:topRightRadius="100dp" android:bottomRightRadius="100dp" />
</shape>
```

## res/drawable/bg_000000_r40_a20.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android">
  <solid android:color="#33000000" />
  <corners android:radius="40dp" />
</shape>
```

## res/drawable/bg_000000_r8_a40.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android">
  <solid android:color="#66000000" />
  <corners android:radius="@dimen/sw_8dp" />
</shape>
```

## res/drawable/bg_00_a60_r14.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android">
  <corners android:radius="14dp" />
  <solid android:color="#99000000" />
</shape>
```

## res/drawable/bg_06ffc0_rect_btn_r14.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android" android:shape="0">
  <solid android:color="#ff06ffc0" />
  <corners android:radius="14dp" />
</shape>
```

## res/drawable/bg_1a179995_r4.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android" android:shape="0">
  <solid android:color="#1a179995" />
  <corners android:radius="@dimen/sw_5dp" />
</shape>
```

## res/drawable/bg_223045_r14.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android" android:useLevel="false">
  <solid android:color="#ff223045" />
  <corners android:topLeftRadius="14dp" android:topRightRadius="14dp" />
</shape>
```

## res/drawable/bg_33000000_r8.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android">
  <corners android:radius="@dimen/sw_8dp" />
  <solid android:color="#33000000" />
</shape>
```

## res/drawable/bg_33ffffff_r8.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android">
  <solid android:color="#33ffffff" />
  <corners android:radius="@dimen/sw_8dp" />
</shape>
```

## res/drawable/bg_4d000000_r4.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android" android:shape="0">
  <solid android:color="#4d000000" />
  <corners android:radius="@dimen/sw_4dp" />
</shape>
```

## res/drawable/bg_66ffffff_r11.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android" android:useLevel="false">
  <solid android:color="#66ffffff" />
  <corners android:radius="11dp" />
</shape>
```

## res/drawable/bg_916321_r17.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android">
  <solid android:color="@color/color_663700" />
  <stroke android:width="@dimen/sw_1dp" android:color="@color/color_ffd22f" />
  <corners android:radius="@dimen/sw_17dp" />
</shape>
```

## res/drawable/bg_99141414_top_r12.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android">
  <solid android:color="#99141414" />
  <corners android:topLeftRadius="12dp" android:topRightRadius="12dp" />
</shape>
```

## res/drawable/bg_99141414_top_r8.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android">
  <solid android:color="#99141414" />
  <corners android:topLeftRadius="8dp" android:topRightRadius="8dp" />
</shape>
```

## res/drawable/bg_agency_online_user.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android">
  <solid android:color="@color/color_5white" />
  <corners android:radius="@dimen/sw_4dp" />
</shape>
```

## res/drawable/bg_agency_search_et.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android">
  <stroke android:width="1dp" android:color="#ffe4e4e4" />
  <corners android:radius="@dimen/sw_53dp" />
</shape>
```

## res/drawable/bg_authentication_success.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android" android:useLevel="false">
  <gradient
      android:startColor="#ffdbffe0"
      android:endColor="@color/color_FFFFFF"
      android:angle="270"
      android:centerColor="#fff3f2f5" />
  <corners android:radius="20dp" />
</shape>
```

## res/values-af/strings.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Extracted from resources.arsc (values-af: 172 strings, 17026 R.* symbols mapped) -->
<resources>
  <string name="abc_action_bar_home_description">Gaan na tuisskerm</string>
  <string name="abc_action_bar_up_description">Gaan op</string>
  <string name="abc_action_menu_overflow_description">Nog opsies</string>
  <string name="abc_action_mode_done">Klaar</string>
  <string name="abc_activity_chooser_view_see_all">Sien alles</string>
  <string name="abc_activitychooserview_choose_application">Kies 'n program</string>
  <string name="abc_capital_off">AF</string>
  <string name="abc_capital_on">AAN</string>
  <string name="abc_menu_alt_shortcut_label">Alt+</string>
  <string name="abc_menu_ctrl_shortcut_label">Ctrl+</string>
  <string name="abc_menu_delete_shortcut_label">delete</string>
  <string name="abc_menu_enter_shortcut_label">enter</string>
  <string name="abc_menu_function_shortcut_label">Funksie+</string>
  <string name="abc_menu_meta_shortcut_label">Meta+</string>
  <string name="abc_menu_shift_shortcut_label">Shift+</string>
  <string name="abc_menu_space_shortcut_label">spasiebalk</string>
  <string name="abc_menu_sym_shortcut_label">Simbool+</string>
  <string name="abc_prepend_shortcut_label">Kieslys+</string>
  <string name="abc_search_hint">Soek …</string>
  <string name="abc_searchview_description_clear">Vee navraag uit</string>
  <string name="abc_searchview_description_query">Soektognavraag</string>
  <string name="abc_searchview_description_search">Soek</string>
  <string name="abc_searchview_description_submit">Dien navraag in</string>
  <string name="abc_searchview_description_voice">Stemsoektog</string>
  <string name="abc_shareactionprovider_share_with">Deel met</string>
  <string name="abc_shareactionprovider_share_with_application">Deel met %s</string>
  <string name="abc_toolbar_collapse_description">Vou in</string>
  <string name="bottomsheet_action_expand_halfway">Vou halfpad uit</string>
  <string name="character_counter_content_description">Karakters ingevoer: %1$d van %2$d</string>
  <string name="character_counter_overflowed_content_description">Karakterlimiet oorskry %1$d van %2$d</string>
  <string name="clear_text_end_icon_content_description">Vee teks uit</string>
  <string name="com_facebook_device_auth_instructions">Besoek &lt;b&gt;facebook.com/device&lt;/b&gt; en voer die kode in wat hierbo gewys word.</string>
  <string name="com_facebook_image_download_unknown_error">Onvoorsiene fout terwyl die prent afgelaai is.</string>
  <string name="com_facebook_internet_permission_error_message">WebView-aanmelding vereis INTERNET-toestemming</string>
  <string name="com_facebook_internet_permission_error_title">AndroidManifest-fout</string>
  <string name="com_facebook_like_button_liked">Hou van</string>
  <string name="com_facebook_like_button_not_liked">Hou van</string>
  <string name="com_facebook_loading">Laai tans …</string>
  <string name="com_facebook_loginview_cancel_action">Kanselleer</string>
  <string name="com_facebook_loginview_log_in_button">Teken aan</string>
  <string name="com_facebook_loginview_log_in_button_continue">Gaan voort met Facebook</string>
  <string name="com_facebook_loginview_log_in_button_long">Meld aan met Facebook</string>
  <string name="com_facebook_loginview_log_out_action">Meld af</string>
  <string name="com_facebook_loginview_log_out_button">Meld af</string>
  <string name="com_facebook_loginview_logged_in_as">Aangemeld as: %1$s</string>
  <string name="com_facebook_loginview_logged_in_using_facebook">Aangemeld met Facebook</string>
  <string name="com_facebook_send_button_text">Stuur</string>
  <string name="com_facebook_share_button_text">Deel</string>
  <string name="com_facebook_smart_device_instructions">Maak die Facebook-toepassing op jou mobiele toestel oop en soek kennisgewings om jou rekening te koppel.</string>
  <string name="com_facebook_smart_device_instructions_or">- OF -</string>
  <string name="com_facebook_smart_login_confirmation_cancel">Nie jy nie?</string>
  <string name="com_facebook_smart_login_confirmation_continue_as">Gaan voort as %1$s</string>
  <string name="com_facebook_smart_login_confirmation_title">Bevestig aanmelding</string>
  <string name="com_facebook_tooltip_default">Jy is in beheer – kies watter inligting jy met toepassings wil deel.</string>
  <string name="common_google_play_services_enable_button">Aktiveer</string>
  <string name="common_google_play_services_enable_text">%1$s sal nie werk nie tensy jy Google Play Dienste aktiveer.</string>
  <string name="common_google_play_services_enable_title">Aktiveer Google Play Dienste</string>
  <string name="common_google_play_services_install_button">Installeer</string>
  <string name="common_google_play_services_install_text">%1$s sal nie sonder Google Play Dienste werk nie, wat nie op jou toestel is nie.</string>
  <string name="common_google_play_services_install_title">Kry Google Play Dienste</string>
  <string name="common_google_play_services_notification_channel_name">Beskikbaarheid van Google Play Dienste</string>
  <string name="common_google_play_services_notification_ticker">Google Play Services-fout</string>
  <string name="common_google_play_services_unknown_issue">%1$s ondervind probleme met Google Play Dienste. Probeer asseblief weer.</string>
  <string name="common_google_play_services_unsupported_text">%1$s sal nie werk sonder Google Play Dienste nie, wat nie deur jou toestel gesteun word nie.</string>
  <string name="common_google_play_services_update_button">Dateer op</string>
  <string name="common_google_play_services_update_text">%1$s sal nie werk nie tensy jy Google Play Dienste opdateer.</string>
  <string name="common_google_play_services_update_title">Dateer Google Play Dienste op</string>
  <string name="common_google_play_services_updating_text">%1$s sal nie sonder Google Play Dienste werk nie, wat tans opdateer.</string>
  <string name="common_google_play_services_wear_update_text">Nuwe weergawe van Google Play Dienste is nodig. Dit sal binnekort self opdateer.</string>
  <string name="common_open_on_phone">Maak oop op foon</string>
  <string name="common_signin_button_text">Meld aan</string>
  <string name="common_signin_button_text_long">Meld aan met Google</string>
  <string name="error_icon_content_description">Fout</string>
  <string name="exo_controls_cc_disabled_description">Aktiveer onderskrifte</string>
  <string name="exo_controls_cc_enabled_description">Deaktiveer onderskrifte</string>
  <string name="exo_controls_fastforward_description">Spoel vorentoe</string>
  <string name="exo_controls_fullscreen_enter_description">Gaan na volskerm</string>
  <string name="exo_controls_fullscreen_exit_description">Verlaat volskerm</string>
  <string name="exo_controls_hide">Versteek spelerkontroles</string>
  <string name="exo_controls_next_description">Volgende</string>
  <string name="exo_controls_overflow_hide_description">Versteek bykomende instellings</string>
  <string name="exo_controls_overflow_show_description">Wys bykomende instellings</string>
  <string name="exo_controls_pause_description">Onderbreek</string>
  <string name="exo_controls_play_description">Speel</string>
  <string name="exo_controls_playback_speed">Spoed</string>
  <string name="exo_controls_playback_speed_normal">Normaal</string>
  <string name="exo_controls_previous_description">Vorige</string>
  <string name="exo_controls_repeat_all_description">Herhaal alles</string>
  <string name="exo_controls_repeat_off_description">Herhaal niks</string>
  <string name="exo_controls_repeat_one_description">Herhaal een</string>
  <string name="exo_controls_rewind_description">Spoel terug</string>
  <string name="exo_controls_seek_bar_description">Terugspeelvordering</string>
  <string name="exo_controls_settings_description">Instellings</string>
  <string name="exo_controls_show">Wys spelerkontroles</string>
  <string name="exo_controls_shuffle_off_description">Skommel is af</string>
  <string name="exo_controls_shuffle_on_description">Skommel is aan</string>
  <string name="exo_controls_stop_description">Stop</string>
  <string name="exo_controls_vr_description">VR-modus</string>
  <string name="exo_download_completed">Aflaai is voltooi</string>
  <string name="exo_download_description">Aflaai</string>
  <string name="exo_download_downloading">Laai tans af</string>
  <string name="exo_download_failed">Kon nie aflaai nie</string>
  <string name="exo_download_notification_channel_name">Aflaaie</string>
  <string name="exo_download_removing">Verwyder tans aflaaie</string>
  <string name="exo_item_list">%1$s, %2$s</string>
  <string name="exo_track_bitrate">%1$.2f Mbps</string>
  <string name="exo_track_mono">Mono</string>
  <string name="exo_track_resolution">%1$d × %2$d</string>
  <string name="exo_track_role_alternate">Afwisselend</string>
  <string name="exo_track_role_closed_captions">Onderskrifte</string>
  <string name="exo_track_role_commentary">Kommentaar</string>
  <string name="exo_track_role_supplementary">Aanvullend</string>
  <string name="exo_track_selection_auto">Outo</string>
  <string name="exo_track_selection_none">Geen</string>
  <string name="exo_track_selection_title_audio">Oudio</string>
  <string name="exo_track_selection_title_text">Teks</string>
  <string name="exo_track_selection_title_video">Video</string>
  <string name="exo_track_stereo">Stereo</string>
  <string name="exo_track_surround">Omringklank</string>
  <string name="exo_track_surround_5_point_1">5.1-omringklank</string>
  <string name="exo_track_surround_7_point_1">7.1-omringklank</string>
  <string name="exo_track_unknown">Onbekend</string>
  <string name="exposed_dropdown_menu_content_description">Wys aftrekkieslys</string>
  <string name="icon_content_description">Dialoogikoon</string>
  <string name="item_view_role_description">Oortjie</string>
  <string name="material_clock_toggle_content_description">Kies vm. of nm.</string>
  <strin
```

## res/values-am/strings.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Extracted from resources.arsc (values-am: 149 strings, 17026 R.* symbols mapped) -->
<resources>
  <string name="abc_action_bar_home_description">መነሻ ዳስስ</string>
  <string name="abc_action_bar_up_description">ወደ ላይ ያስሱ</string>
  <string name="abc_action_menu_overflow_description">ተጨማሪ አማራጮች</string>
  <string name="abc_action_mode_done">ተከናውኗል</string>
  <string name="abc_activity_chooser_view_see_all">ሁሉንም ይመልከቱ</string>
  <string name="abc_activitychooserview_choose_application">አንድ መተግበሪያ ይምረጡ</string>
  <string name="abc_capital_off">አጥፋ</string>
  <string name="abc_capital_on">አብራ</string>
  <string name="abc_menu_alt_shortcut_label">Alt+</string>
  <string name="abc_menu_ctrl_shortcut_label">Ctrl+</string>
  <string name="abc_menu_delete_shortcut_label">ሰርዝ</string>
  <string name="abc_menu_enter_shortcut_label">enter</string>
  <string name="abc_menu_function_shortcut_label">Function+</string>
  <string name="abc_menu_meta_shortcut_label">Meta+</string>
  <string name="abc_menu_shift_shortcut_label">Shift+</string>
  <string name="abc_menu_space_shortcut_label">ክፍተት</string>
  <string name="abc_menu_sym_shortcut_label">Sym+</string>
  <string name="abc_prepend_shortcut_label">Menu+</string>
  <string name="abc_search_hint">ይፈልጉ…</string>
  <string name="abc_searchview_description_clear">መጠይቅ አጽዳ</string>
  <string name="abc_searchview_description_query">የፍለጋ መጠይቅ</string>
  <string name="abc_searchview_description_search">ፍለጋ</string>
  <string name="abc_searchview_description_submit">መጠይቅ አስገባ</string>
  <string name="abc_searchview_description_voice">የድምጽ ፍለጋ</string>
  <string name="abc_shareactionprovider_share_with">አጋራ በ</string>
  <string name="abc_shareactionprovider_share_with_application">ለ%s አጋራ</string>
  <string name="abc_toolbar_collapse_description">ሰብስብ</string>
  <string name="bottomsheet_action_expand_halfway">ግማሽ መንገድ ዘርጋ</string>
  <string name="character_counter_content_description">ቁምፊዎች %1$d ከ%2$d ገብተዋል</string>
  <string name="character_counter_overflowed_content_description">የቁምፊ ገደብ %1$d ከ%2$d አልፏል</string>
  <string name="clear_text_end_icon_content_description">ጽሑፍን አጽዳ</string>
  <string name="common_google_play_services_enable_button">አንቃ</string>
  <string name="common_google_play_services_enable_text">Google Play አገልግሎቶችን ካላነቁ በስተቀር %1$s አይሰራም።</string>
  <string name="common_google_play_services_enable_title">Google Play አገልግሎቶችን ያንቁ</string>
  <string name="common_google_play_services_install_button">ጫን</string>
  <string name="common_google_play_services_install_text">%1$s ያለ Google Play አገልግሎቶች አይሰራም፣ እነሱ ደግሞ በመሣሪያዎ ላይ የሉም።</string>
  <string name="common_google_play_services_install_title">Google Play አገልግሎቶችን ያግኙ</string>
  <string name="common_google_play_services_notification_channel_name">Google Play አገልግሎቶች ተገኝነት</string>
  <string name="common_google_play_services_notification_ticker">የGoogle Play አገልግሎቶች ስህተት</string>
  <string name="common_google_play_services_unknown_issue">%1$s በGoogle Play አገልግሎቶች ላይ ችግሮች እያጋጠሙት ነው። እባክዎ እንደገና ይሞክሩ።</string>
  <string name="common_google_play_services_unsupported_text">%1$s ያለGoogle Play አገልግሎቶች አይሄድም፣ እነዚህም በመሣሪያዎ አይደገፉም።</string>
  <string name="common_google_play_services_update_button">ያዘምኑ</string>
  <string name="common_google_play_services_update_text">Google Play አገልግሎቶችን ካላዘመኑ በስተቀር ድረስ %1$s አይሰራም።</string>
  <string name="common_google_play_services_update_title">Google Play አገልግሎቶችን ያዘምኑ</string>
  <string name="common_google_play_services_updating_text">%1$s ያለ Google Play አገልግሎቶች አይሰራም፣ እነሱ ደግሞ በአሁኑ ጊዜ በመዘመን ላይ ናቸው።</string>
  <string name="common_google_play_services_wear_update_text">አዲስ የGoogle Play አገልግሎቶች ስሪት ያስፈልጋል። በቅርቡ እራሱን ያዘምናል።</string>
  <string name="common_open_on_phone">ስልክ ላይ ክፈት</string>
  <string name="common_signin_button_text">ግባ</string>
  <string name="common_signin_button_text_long">በGoogle ይግቡ</string>
  <string name="error_icon_content_description">ስህተት</string>
  <string name="exo_controls_cc_disabled_description">የግርጌ ጽሑፎችን አንቃ</string>
  <string name="exo_controls_cc_enabled_description">የግርጌ ጽሑፎችን አሰናክል</string>
  <string name="exo_controls_fastforward_description">በፍጥነት አሳልፍ</string>
  <string name="exo_controls_fullscreen_enter_description">ወደ ሙሉ ማያ ገጽ ግባ</string>
  <string name="exo_controls_fullscreen_exit_description">ከሙሉ ማያገጽ ውጣ</string>
  <string name="exo_controls_hide">የተጫዋች መቆጣጠሪያዎችን ደብቅ</string>
  <string name="exo_controls_next_description">ቀጣይ</string>
  <string name="exo_controls_overflow_hide_description">ተጨማሪ ቅንብሮችን ይደብቁ</string>
  <string name="exo_controls_overflow_show_description">ተጨማሪ ቅንብሮችን ያሳዩ</string>
  <string name="exo_controls_pause_description">ላፍታ አቁም</string>
  <string name="exo_controls_play_description">አጫውት</string>
  <string name="exo_controls_playback_speed">ፍጥነት</string>
  <string name="exo_controls_playback_speed_normal">መደበኛ</string>
  <string name="exo_controls_previous_description">ቀዳሚ</string>
  <string name="exo_controls_repeat_all_description">ሁሉንም ድገም</string>
  <string name="exo_controls_repeat_off_description">ምንም አትድገም</string>
  <string name="exo_controls_repeat_one_description">አንድ ድገም</string>
  <string name="exo_controls_rewind_description">ወደኋላ መልስ</string>
  <string name="exo_controls_seek_bar_description">የመልሶ ማጫወት ሂደት</string>
  <string name="exo_controls_settings_description">ቅንብሮች</string>
  <string name="exo_controls_show">የተጫዋች መቆጣጠሪያዎችን አሳይ</string>
  <string name="exo_controls_shuffle_off_description">መበወዝ ጠፍቷል</string>
  <string name="exo_controls_shuffle_on_description">መበወዝ በርቷል</string>
  <string name="exo_controls_stop_description">አቁም</string>
  <string name="exo_controls_vr_description">የቪአር ሁነታ</string>
  <string name="exo_download_completed">ማውረድ ተጠናቋል</string>
  <string name="exo_download_description">አውርድ</string>
  <string name="exo_download_downloading">በማውረድ ላይ</string>
  <string name="exo_download_failed">ማውረድ አልተሳካም</string>
  <string name="exo_download_notification_channel_name">የወረዱ</string>
  <string name="exo_download_removing">ውርዶችን በማስወገድ ላይ</string>
  <string name="exo_item_list">%1$s፣ %2$s</string>
  <string name="exo_track_bitrate">%1$.2f ሜብስ</string>
  <string name="exo_track_mono">ሞኖ</string>
  <string name="exo_track_resolution">%1$d × %2$d</string>
  <string name="exo_track_role_alternate">ተለዋጭ</string>
  <string name="exo_track_role_closed_captions">የተዘጉ የመግለጫ ጽሑፎች</string>
  <string name="exo_track_role_commentary">ጥናታዊ</string>
  <string name="exo_track_role_supplementary">ተጨማሪ</string>
  <string name="exo_track_selection_auto">ራስ-ሰር</string>
  <string name="exo_track_selection_none">ምንም</string>
  <string name="exo_track_selection_title_audio">ኦዲዮ</string>
  <string name="exo_track_selection_title_text">ጽሑፍ</string>
  <string name="exo_track_selection_title_video">ቪዲዮ</string>
  <string name="exo_track_stereo">ስቲሪዮ</string>
  <string name="exo_track_surround">የዙሪያ ድምፅ</string>
  <string name="exo_track_surround_5_point_1">5.1 የዙሪያ ድምፅ</string>
  <string name="exo_track_surround_7_point_1">7.1 የዙሪያ ድምፅ</string>
  <string name="exo_track_unknown">ያልታወቀ</string>
  <string name="exposed_dropdown_menu_content_description">ተቆልቋይ ምናሌን አሳይ</string>
  <string name="icon_content_description">የንግግር አዶ</string>
  <string name="item_view_role_description">ትር</string>
  <string name="material_clock_toggle_content_description">AM ወይም PM ይምረጡ</string>
  <string name="material_hour_selection">ሰዓትን ይምረጡ</string>
  <string name="material_hour_suffix">%1$s ሰዓት</string>
  <string name="material_minute_selection">ደቂቃዎችን ይምረጡ</string>
  <string name="material_minute_suffix">%1$s ደቂቃዎች</string>
  <string name="material_timepicker_am">ጥዋት</string>
  <string name="material_timepicker_clock_mode_description">ለጊዜ ግቤቱ ወደ የሰዓት ሁነታ ቀይር።</string>
  <string name="material_timepicker_hour">ሰዓት</string>
  <string name="material_timepicker_minute">ደቂቃ</string>
  <string name="material_timepicker_pm">ከሰዓት</string>
  <string name="material_timepicker_select_time">ጊዜ ምረጥ</string>
  <string name="material_timepicker_text_input_mode_description">ለጊዜ ግቤቱ ወደ የጽሑፍ ግቤት ሁነታ ቀይር።</string>
  <string name="mtrl_badge_numberless_content_description">አዲስ ማሳወቂያ</string>
  <string name="mtrl_chip_close_icon_content_description">%1$sን አስወግድ</string>
  <string name="mtrl_exceed_max_badge_number_content_description">ከ%1$d በላይ አዲስ ማሳወቂያዎች</string>
  <string name="mtrl_picker_a11y_next_month">ወደ የሚቀጥለው ወር ቀይር</string>
  <string name="mtrl_picker_a11y_prev_month">ወደ ቀዳሚው ወር ቀይር</string>
  <string name="mtrl_picker_announce_current_selection">የአሁኑ ምርጫ፦ %1$s</string>
  <string name="mtrl_picker_date_header_selected">%1$s</string>
  <string name="mtrl_picker_date_header_title">ቀን ይምረጡ</string>
  <string name="mtrl_picker_date_header_unselected">የተመረጠው ቀን</string>
  <string name="mtrl_picker_day_of_week_column_header">የቀኖች ዓምድ፦ %1$s</string>
  <string name="mtrl_picker_invalid_format">ልክ ያልሆነ ቅርጸት</string>
  <string name="mtrl_picker_invalid_format_example">ምሳሌ፦ %1$s</string>
  <string name="mtrl_picker_invalid_format_use">%1$s ን ይጠቀሙ</string>
  <string name="mtrl_picker_invalid_range">ልክ ያልኾነ ክልል።</string>
  <string name="mtrl_picker_navigate_to_year_description">ወደ ዓመት %1$s አሰስ</string>
  <string name="mtrl_picker_out_of_range">ከክልል ውጪ፦ %1$s</string>
  <string name="mtrl_picker_range_header_only_end_selected">መጀመሪያ ቀን – %1$s</string>
  <string name="mtrl_picker_range_header_only_start_selected">%1$s – መጨረሻ ቀን</string>
  <string name="mtrl_picker_range_header_selected">%1$s – %2$s</string>
  <string name="mtrl_picker_range_header_title">ክልል ይምረጡ</string>
  <string name="mtrl_picker_range_header_unselected">የመጀመሪያ ቀን – የመጨረሻ ቀን</string>
  <string name="mtrl_picker_save">አስቀምጥ</string>
  <string name="mtrl_picker_text_input_date_hint">ቀን</string>
  <string name="mtrl_picker_text_input_date_range_end_hint">የማብቂያ ቀን</string>
  <string name="mtrl_picker_text_input_date_range_start_hint">መጀመሪያ ቀን</string>
  <s
```

## res/values-ar/strings.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Extracted from resources.arsc (values-ar: 1891 strings, 17026 R.* symbols mapped) -->
<resources>
  <string name="abc_action_bar_home_description">التوجه إلى المنزل</string>
  <string name="abc_action_bar_up_description">التنقل إلى أعلى</string>
  <string name="abc_action_menu_overflow_description">خيارات أكثر</string>
  <string name="abc_action_mode_done">تم</string>
  <string name="abc_activity_chooser_view_see_all">عرض الكل</string>
  <string name="abc_activitychooserview_choose_application">اختيار تطبيق</string>
  <string name="abc_capital_off">إيقاف</string>
  <string name="abc_capital_on">تفعيل</string>
  <string name="abc_menu_alt_shortcut_label">Alt+</string>
  <string name="abc_menu_ctrl_shortcut_label">Ctrl+</string>
  <string name="abc_menu_delete_shortcut_label">حذف</string>
  <string name="abc_menu_enter_shortcut_label">enter</string>
  <string name="abc_menu_function_shortcut_label">Function+</string>
  <string name="abc_menu_meta_shortcut_label">Meta+</string>
  <string name="abc_menu_shift_shortcut_label">Shift+</string>
  <string name="abc_menu_space_shortcut_label">فضاء</string>
  <string name="abc_menu_sym_shortcut_label">Sym+</string>
  <string name="abc_prepend_shortcut_label">القائمة+</string>
  <string name="abc_search_hint">بحث…</string>
  <string name="abc_searchview_description_clear">محو طلب البحث</string>
  <string name="abc_searchview_description_query">طلب بحث</string>
  <string name="abc_searchview_description_search">البحث</string>
  <string name="abc_searchview_description_submit">إرسال طلب البحث</string>
  <string name="abc_searchview_description_voice">بحث صوتي</string>
  <string name="abc_shareactionprovider_share_with">مشاركة مع</string>
  <string name="abc_shareactionprovider_share_with_application">مشاركة مع %s</string>
  <string name="abc_toolbar_collapse_description">تصغير</string>
  <string name="ban_account_blocked_title">تم حظر حسابك.</string>
  <string name="ban_ban_duration_label">مدة الحظر:</string>
  <string name="ban_block_duration_label">مدة الحظر:</string>
  <string name="ban_device_blocked_title">تم حظر جهازك.</string>
  <string name="ban_device_id_label">معرف الجهاز:</string>
  <string name="ban_duration_days">%d يوم</string>
  <string name="ban_forever">للأبد</string>
  <string name="ban_ip_blocked_title">تم حظر عنوان IP الخاص بك.</string>
  <string name="ban_ip_label">IP:</string>
  <string name="ban_none">لا شيء</string>
  <string name="ban_release_time_label">وقت الإفراج:</string>
  <string name="ban_user_id_label">معرف المستخدم:</string>
  <string name="beauty_beauty_clear">Clear</string>
  <string name="beauty_beauty_sharp">Sharp</string>
  <string name="beauty_beauty_smooth">Smooth</string>
  <string name="beauty_beauty_white">White</string>
  <string name="beauty_download_fail">فشل التنزيل، يرجى المحاولة مرة أخرى</string>
  <string name="beauty_downloading">جارٍ التنزيل</string>
  <string name="beauty_filter_10649375">Natural</string>
  <string name="beauty_filter_10649377">Fair</string>
  <string name="beauty_filter_13781776">Rugged</string>
  <string name="beauty_filter_26_po4">Dark</string>
  <string name="beauty_filter_37_l5">Clear</string>
  <string name="beauty_filter_45035902">Cool</string>
  <string name="beauty_filter_52_4005">Brown</string>
  <string name="beauty_filter_54_4007">Chestnut</string>
  <string name="beauty_filter_69_4022">Gold</string>
  <string name="beauty_filter_9125909">Metal</string>
  <string name="beauty_intensity">Effect</string>
  <string name="beauty_none">None</string>
  <string name="beauty_quality_contrast">Contrast</string>
  <string name="beauty_quality_hue">Hue</string>
  <string name="beauty_quality_light">Light</string>
  <string name="beauty_quality_saturation">Saturation</string>
  <string name="beauty_quality_temperature">Temperature</string>
  <string name="beauty_reshape_eye">Eyes</string>
  <string name="beauty_reshape_overall">Face</string>
  <string name="beauty_sticker_aixinpiaoluo">Hearts</string>
  <string name="beauty_sticker_chaodatou">Bighead</string>
  <string name="beauty_sticker_duochongyingfenshen">Clone</string>
  <string name="beauty_sticker_heimaoyanjing">Glasses</string>
  <string name="beauty_sticker_jianyabianmu">Collie</string>
  <string name="beauty_sticker_jianyaxiaolang">Wolf</string>
  <string name="beauty_sticker_pomoliefeng">Ink</string>
  <string name="beauty_sticker_qingsongxiaoxiong">Bear</string>
  <string name="beauty_sticker_shengqijianyamao">Angcat</string>
  <string name="beauty_sticker_xiaoturiji">Bunny</string>
  <string name="beauty_tab_beauty">Beauty</string>
  <string name="beauty_tab_filter">Filter</string>
  <string name="beauty_tab_quality">Quality</string>
  <string name="beauty_tab_reshape">Reshape</string>
  <string name="beauty_tab_sticker">Sticker</string>
  <string name="beauty_unziping">جارٍ التحميل</string>
  <string name="bottomsheet_action_expand_halfway">توسيع البطاقة السفلية</string>
  <string name="brvah_load_end">لا مزيد من البيانات</string>
  <string name="brvah_load_failed">فشل تحميل المزيد</string>
  <string name="brvah_loading">تحميل...</string>
  <string name="character_counter_content_description">تمّ إدخال %1$d حرف من إجمالي %2$d.</string>
  <string name="character_counter_overflowed_content_description">تجاوز عدد الأحرف المسموح به %1$d من %2$d.</string>
  <string name="chat_cp_tips">تعال إلى غرفتي وأنشئ علاقة CP على ميكروفون الزوجين ~</string>
  <string name="chat_notification_official_message">الرسائل الرسمية</string>
  <string name="chat_private_msg_send_limit_unfollowed">يمكنكم ارسال رسالة نصية واحدة فقط اليه قبل ان يتابعكم</string>
  <string name="chat_see_more_details">رؤية المزيد من التفاصيل</string>
  <string name="chat_send_id_card_title">هدية بطاقة هوية</string>
  <string name="chat_text_copy_success">تم النسخ بنجاح</string>
  <string name="chat_text_delete_success">تم الحذف بنجاح</string>
  <string name="chat_text_private_msg_one_text_allowed">مسموح برسالة نصية واحدة فقط</string>
  <string name="choose_date_to">←</string>
  <string name="choose_gif_max_size_is_5mb">الرجاء تحديد صورة GIF أصغر من 5 ميجا بايت</string>
  <string name="choose_two_date_max_12_month">الحد الأقصى 12 شهرًا</string>
  <string name="choose_two_date_max_90_day">الحد الأقصى 90 يومًا</string>
  <string name="choose_two_date_min_1_day">الحد الأدنى يوم واحد</string>
  <string name="choose_two_date_min_1_month">الحد الأدنى شهر واحد</string>
  <string name="clear_text_end_icon_content_description">محو النص</string>
  <string name="com_facebook_device_auth_instructions">يمكنك زيارة &lt;b&gt;facebook.com/device&lt;/b&gt; وإدخال الرمز المعروض أعلاه.</string>
  <string name="com_facebook_image_download_unknown_error">حدث خطأ غير متوقع أثناء تنزيل صورة.</string>
  <string name="com_facebook_internet_permission_error_message">يتطلب تسجيل دخول WebView الحصول إلى إذن INTERNET</string>
  <string name="com_facebook_internet_permission_error_title">خطأ AndroidManifest</string>
  <string name="com_facebook_like_button_liked">أعجبك</string>
  <string name="com_facebook_like_button_not_liked">أعجبني</string>
  <string name="com_facebook_loading">جارٍ التحميل…</string>
  <string name="com_facebook_loginview_cancel_action">إلغاء</string>
  <string name="com_facebook_loginview_log_in_button">تسجيل الدخول</string>
  <string name="com_facebook_loginview_log_in_button_continue">متابعة بحساب فيسبوك</string>
  <string name="com_facebook_loginview_log_in_button_long">تسجيل الدخول بحساب فيسبوك</string>
  <string name="com_facebook_loginview_log_out_action">تسجيل الخروج</string>
  <string name="com_facebook_loginview_log_out_button">تسجيل الخروج</string>
  <string name="com_facebook_loginview_logged_in_as">تم تسجيل الدخول باسم: %1$s</string>
  <string name="com_facebook_loginview_logged_in_using_facebook">تم تسجيل الدخول باستخدام حساب فيسبوك</string>
  <string name="com_facebook_send_button_text">إرسال</string>
  <string name="com_facebook_share_button_text">مشاركة</string>
  <string name="com_facebook_smart_device_instructions">لربط حسابك، افتح تطبيق فيسبوك على جهازك المحمول وراجع الإشعارات.</string>
  <string name="com_facebook_smart_device_instructions_or">- أو -</string>
  <string name="com_facebook_smart_login_confirmation_cancel">لست أنت؟</string>
  <string name="com_facebook_smart_login_confirmation_continue_as">متابعة باسم %1$s</string>
  <string name="com_facebook_smart_login_confirmation_title">تأكيد تسجيل الدخول</string>
  <string name="com_facebook_tooltip_default">أنت المتحكم في الأمر - يمكنك اختيار المعلومات التي تود مشاركتها مع التطبيقات.</string>
  <string name="common_google_play_services_enable_button">تفعيل</string>
  <string name="common_google_play_services_enable_text">‏لن يعمل %1$s ما لم يتم تفعيل خدمات Google Play.</string>
  <string name="common_google_play_services_enable_title">‏تفعيل خدمات Google Play</string>
  <string name="common_google_play_services_install_button">تثبيت</string>
  <string name="common_google_play_services_install_text">‏لن يتم تشغيل %1$s بدون خدمات Google Play، والتي لا تتوفر على جهازك.</string>
  <string name="common_google_play_services_install_title">‏الحصول على خدمات Google Play</string>
  <string name="common_google_play_services_notification_channel_name">‏مدى توفّر خدمات Google Play</string>
  <string name="common_google_play_services_notification_ticker">‏خطأ في خدمات Google Play</string>
  <string name="common_google_play_services_unknown_issue">‏لدى %1$s مشكلة في خدمات Google Play. يُرجى إعادة المحاولة.</string>
  <string name="common_google_play_services_unsupported_text">‏لن يتم تشغيل %1$s بدون خدمات Google Play التي لا يوفرها جهازك.</string>
  <string name="common_google_play_services_update_button">تحديث</string>
  <string name="common_google_play_services_update_text">‏لن يتم تشغيل %1$s ما لم يتم تحديث خدمات Google Play.</string>
  <string name="common_google_play_services_update_title">‏تحديث خدمات Google Play</string>
  <string name="common_google_play_services_updating_text">‏لن ي
```

## res/values-ar-rAE/strings.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Extracted from resources.arsc (values-ar-rAE: 84 strings, 17026 R.* symbols mapped) -->
<resources>
  <string name="ps_all_audio">كل الصوت</string>
  <string name="ps_audio">تم رفض الوصول إلى إذن تسجيل النظام</string>
  <string name="ps_audio_empty">يمكنك استخدام تسجيل النظام لتسجيل الصوت</string>
  <string name="ps_audio_error">الصوت تالف</string>
  <string name="ps_camera">تم رفض الوصول إلى إذن كاميرا النظام</string>
  <string name="ps_camera_roll">فلم الة التصوير</string>
  <string name="ps_camera_roll_num">%1$s (%2$d)</string>
  <string name="ps_cancel">الغاء</string>
  <string name="ps_choose_limit_seconds">فقط اختيار الفيديو من %2$d إلى %1$d ثانية</string>
  <string name="ps_choose_max_seconds">الحد الأقصى يمكن اختيار الفيديو في غضون %1$d ثانية</string>
  <string name="ps_choose_min_seconds">لا يمكن اختيار الفيديو أقل من %1$d ثانية</string>
  <string name="ps_completed">تم</string>
  <string name="ps_confirm">تأكيد</string>
  <string name="ps_current_month">هذا الشهر</string>
  <string name="ps_current_week">هذا الأسبوع</string>
  <string name="ps_data_exception">اكتساب غير طبيعي لبيانات الألبوم …</string>
  <string name="ps_data_null">إنه فارغ هنا …</string>
  <string name="ps_default_original_image">الصورة الأصلية</string>
  <string name="ps_done">تم</string>
  <string name="ps_done_front_num">%1$d/%2$d تم</string>
  <string name="ps_editor">تعديل</string>
  <string name="ps_empty">يمكنك استخدام الكاميرا لالتقاط الصور أو الفيديو</string>
  <string name="ps_empty_audio_title">لا توجد ملفات صوتية\n</string>
  <string name="ps_empty_title">لا توجد فيديو أو صور\n</string>
  <string name="ps_error">الصورة تالفة</string>
  <string name="ps_gif_tag">الصور المتحركة</string>
  <string name="ps_go_setting">اذهب الاعداد</string>
  <string name="ps_jurisdiction">تم رفض الإذن بقراءة بطاقة الذاكرة</string>
  <string name="ps_know">عرفت</string>
  <string name="ps_long_chart">صورة طويلة</string>
  <string name="ps_message_audio_max_num">يمكنك فقط اختيار ما يصل إلى %1$s الصوت</string>
  <string name="ps_message_max_num">يمكنك فقط اختيار ما يصل إلى %1$s صور</string>
  <string name="ps_message_video_max_num">يمكنك فقط اختيار ما يصل إلى %1$s أشرطة الفيديو</string>
  <string name="ps_min_audio_num">الحد الأدنى من اختيار الصوت لا يقل عن %1$s</string>
  <string name="ps_min_img_num">الحد الأدنى من اختيار الصور لا يقل عن %1$s</string>
  <string name="ps_min_video_num">الحد الأدنى من اختيار الفيديو لا يقل عن %1$s</string>
  <string name="ps_not_crop_data">لا توجد بيانات متاحة عن المحاصيل</string>
  <string name="ps_original_image">الصورة الأصلية (%1$s)</string>
  <string name="ps_pause_audio">وقفة</string>
  <string name="ps_photograph">تصوير</string>
  <string name="ps_play_audio">يلعب</string>
  <string name="ps_please">ارجوك انتظر…</string>
  <string name="ps_please_select">اختر من فضلك</string>
  <string name="ps_preview">معاينة</string>
  <string name="ps_preview_image_num">%1$d/%2$d</string>
  <string name="ps_preview_num">معاينة(%1$d)</string>
  <string name="ps_prompt">اعلان</string>
  <string name="ps_prompt_audio_content">حفظ الصوت إلى الهاتف</string>
  <string name="ps_prompt_image_content">هل تريد حفظ الصورة على الهاتف؟</string>
  <string name="ps_prompt_video_content">حفظ الفيديو على الهاتف</string>
  <string name="ps_quit_audio">خروج</string>
  <string name="ps_record_video">التقاط الفيديو</string>
  <string name="ps_rule">لا يمكن اختيار الصور أو الفيديو في نفس الوقت</string>
  <string name="ps_save_audio_error">فشل تحميل الصوت</string>
  <string name="ps_save_image_error">فشل حفظ الصورة</string>
  <string name="ps_save_success">تم حفظ الصورة بنجاح</string>
  <string name="ps_save_video_error">فشل حفظ الفيديو</string>
  <string name="ps_select">اختيار</string>
  <string name="ps_select_audio_max_second">ختيار الصوت أكبر من %1$d ثانية</string>
  <string name="ps_select_audio_min_second">اختيار الصوت أقل من %1$d ثوان</string>
  <string name="ps_select_max_size">اختيار ملف أكبر من %1$s كيلو بايت</string>
  <string name="ps_select_min_size">اختيار ملف أقل من %1$s كيلو بايت</string>
  <string name="ps_select_no_support">اختيار نوع غير معتمد</string>
  <string name="ps_select_video_max_second">اختيار الفيديو أكبر من %1$d ثوان</string>
  <string name="ps_select_video_min_second">اختيار الفيديو أقل من %1$d ثوان</string>
  <string name="ps_send">تم</string>
  <string name="ps_send_num">تم (%1$d/%2$d)</string>
  <string name="ps_stop_audio">فق</string>
  <string name="ps_take_picture">التقاط الفيديو</string>
  <string name="ps_tape">تسجيل الصوت</string>
  <string name="ps_use_camera">استخدام الكاميرا</string>
  <string name="ps_use_sound">استخدام وظيفة التسجيل</string>
  <string name="ps_video_error">الفيديو تالف</string>
  <string name="ps_video_toast">الفيديو غير قابل للمعاينة</string>
  <string name="ps_warning">لا توجد ملفات وسائط!</string>
  <string name="ps_webp_tag">webp</string>
  <string name="ucrop_crop">قطع</string>
  <string name="ucrop_gif_tag">الصور المتحركة</string>
  <string name="ucrop_label_edit_photo">قطع</string>
  <string name="ucrop_label_original">النسبة الأصلية</string>
  <string name="ucrop_menu_crop">قطع</string>
  <string name="ucrop_not_crop">نوع القص غير معتمد</string>
  <string name="ucrop_rotate">غزل</string>
  <string name="ucrop_scale">نسبة</string>
</resources>

```

## res/values-as/strings.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Extracted from resources.arsc (values-as: 100 strings, 17026 R.* symbols mapped) -->
<resources>
  <string name="abc_action_bar_home_description">গৃহ পৃষ্ঠালৈ যাওক</string>
  <string name="abc_action_bar_up_description">ওপৰলৈ যাওক</string>
  <string name="abc_action_menu_overflow_description">অধিক বিকল্প</string>
  <string name="abc_action_mode_done">সম্পন্ন হ’ল</string>
  <string name="abc_activity_chooser_view_see_all">সকলো চাওক</string>
  <string name="abc_activitychooserview_choose_application">কোনো এপ্ বাছনি কৰক</string>
  <string name="abc_capital_off">অফ</string>
  <string name="abc_capital_on">অন</string>
  <string name="abc_menu_alt_shortcut_label">Alt+</string>
  <string name="abc_menu_ctrl_shortcut_label">Ctrl+</string>
  <string name="abc_menu_delete_shortcut_label">delete</string>
  <string name="abc_menu_enter_shortcut_label">enter</string>
  <string name="abc_menu_function_shortcut_label">Function+</string>
  <string name="abc_menu_meta_shortcut_label">Meta+</string>
  <string name="abc_menu_shift_shortcut_label">Shift+</string>
  <string name="abc_menu_space_shortcut_label">space</string>
  <string name="abc_menu_sym_shortcut_label">Sym+</string>
  <string name="abc_prepend_shortcut_label">Menu+</string>
  <string name="abc_search_hint">সন্ধান কৰক…</string>
  <string name="abc_searchview_description_clear">সন্ধান কৰা প্ৰশ্ন মচক</string>
  <string name="abc_searchview_description_query">সন্ধান কৰা প্ৰশ্ন</string>
  <string name="abc_searchview_description_search">Search</string>
  <string name="abc_searchview_description_submit">প্ৰশ্ন দাখিল কৰক</string>
  <string name="abc_searchview_description_voice">কণ্ঠধ্বনিৰ দ্বাৰা সন্ধান</string>
  <string name="abc_shareactionprovider_share_with">ইয়াৰ জৰিয়তে শ্বেয়াৰ কৰক</string>
  <string name="abc_shareactionprovider_share_with_application">%sৰ জৰিয়তে শ্বেয়াৰ কৰক</string>
  <string name="abc_toolbar_collapse_description">সংকোচন কৰক</string>
  <string name="bottomsheet_action_expand_halfway">Expand halfway</string>
  <string name="character_counter_content_description">%2$dটাৰ ভিতৰত %1$dটা বৰ্ণ লিখা হৈছে</string>
  <string name="character_counter_overflowed_content_description">%2$dটাৰ ভিতৰত %1$dটা বৰ্ণৰ সীমা অতিক্ৰম কৰিছে</string>
  <string name="clear_text_end_icon_content_description">Clear text</string>
  <string name="common_google_play_services_enable_button">সক্ষম কৰক</string>
  <string name="common_google_play_services_enable_text">আপুনি Google Play সেৱাবোৰ সক্ষম নকৰালৈকে %1$sএ কাম নকৰিব।</string>
  <string name="common_google_play_services_enable_title">Google প্লে সেৱাসক্ষম কৰক</string>
  <string name="common_google_play_services_install_button">ইনষ্টল কৰক</string>
  <string name="common_google_play_services_install_text">%1$s Google প্লে সেৱাৰ অবিহনে নচলে, যিটো আপোনাৰ ডিভাইচত নাই।</string>
  <string name="common_google_play_services_install_title">Google প্লে সেৱালাভ কৰক</string>
  <string name="common_google_play_services_notification_channel_name">Google প্লে সেৱাসমূহৰ উপলব্ধতা</string>
  <string name="common_google_play_services_notification_ticker">Google Playৰ সেৱা সম্পৰ্কীয় আসোঁৱাহ</string>
  <string name="common_google_play_services_unknown_issue">Google প্লে সেৱাত %1$s ত সমস্যা হৈ আছে। আকৌ চেষ্টা কৰক।</string>
  <string name="common_google_play_services_unsupported_text">%1$s Google প্লে সেৱাৰ অবিহনে নচলে, যিবোৰ আপোনাৰ ডিভাইচত চলিব নোৱাৰে।</string>
  <string name="common_google_play_services_update_button">আপডে’ট কৰক</string>
  <string name="common_google_play_services_update_text">আপুনি Google Play সেৱাবোৰ আপডে’ট নকৰালৈকে %1$s নচলিব।</string>
  <string name="common_google_play_services_update_title">Google Play সেৱা আপডে’ট কৰক</string>
  <string name="common_google_play_services_updating_text">বৰ্তমান আপডে’ট হৈ থকা Google Play সেৱাসমূহৰ অবিহনে %1$s নচলিব৷</string>
  <string name="common_google_play_services_wear_update_text">Google Play সেৱাসমূহৰ নতুন সংস্কৰণৰ প্ৰয়োজন৷ এইটো শীঘ্ৰেই নিজে-নিজে আপডে’ট হ’ব৷</string>
  <string name="common_open_on_phone">ফ'নত খোলক</string>
  <string name="common_signin_button_text">ছাইন ইন কৰক</string>
  <string name="common_signin_button_text_long">Googleৰ জৰিয়তে ছাইন ইন কৰক</string>
  <string name="error_icon_content_description">Error</string>
  <string name="exposed_dropdown_menu_content_description">Show dropdown menu</string>
  <string name="icon_content_description">Dialog Icon</string>
  <string name="item_view_role_description">Tab</string>
  <string name="material_clock_toggle_content_description">Select AM or PM</string>
  <string name="material_hour_selection">Select hour</string>
  <string name="material_hour_suffix">%1$s o'clock</string>
  <string name="material_minute_selection">মিনিট বাছনি কৰক</string>
  <string name="material_minute_suffix">%1$s minutes</string>
  <string name="material_timepicker_am">AM</string>
  <string name="material_timepicker_clock_mode_description">সময়ৰ ইনপুটৰ বাবে ঘড়ী ম'ডলৈ যাওক।</string>
  <string name="material_timepicker_hour">Hour</string>
  <string name="material_timepicker_minute">Minute</string>
  <string name="material_timepicker_pm">PM</string>
  <string name="material_timepicker_select_time">Select time</string>
  <string name="material_timepicker_text_input_mode_description">সময়ৰ ইনপুটৰ বাবে পাঠৰ ইনপুট ম'ডলৈ যাওক।</string>
  <string name="mtrl_badge_numberless_content_description">New notification</string>
  <string name="mtrl_chip_close_icon_content_description">%1$sক আঁতৰাওক</string>
  <string name="mtrl_exceed_max_badge_number_content_description">More than %1$d new notifications</string>
  <string name="mtrl_picker_a11y_next_month">Change to next month</string>
  <string name="mtrl_picker_a11y_prev_month">Change to previous month</string>
  <string name="mtrl_picker_announce_current_selection">Current selection: %1$s</string>
  <string name="mtrl_picker_date_header_selected">%1$s</string>
  <string name="mtrl_picker_date_header_title">Select Date</string>
  <string name="mtrl_picker_date_header_unselected">Selected date</string>
  <string name="mtrl_picker_day_of_week_column_header">Column of days: %1$s</string>
  <string name="mtrl_picker_invalid_format">Invalid format.</string>
  <string name="mtrl_picker_invalid_format_example">Example: %1$s</string>
  <string name="mtrl_picker_invalid_format_use">Use: %1$s</string>
  <string name="mtrl_picker_invalid_range">Invalid range.</string>
  <string name="mtrl_picker_navigate_to_year_description">Navigate to year %1$s</string>
  <string name="mtrl_picker_out_of_range">Out of range: %1$s</string>
  <string name="mtrl_picker_range_header_only_end_selected">Start date – %1$s</string>
  <string name="mtrl_picker_range_header_only_start_selected">%1$s – End date</string>
  <string name="mtrl_picker_range_header_selected">%1$s – %2$s</string>
  <string name="mtrl_picker_range_header_title">Select Range</string>
  <string name="mtrl_picker_range_header_unselected">Start date – End date</string>
  <string name="mtrl_picker_save">Save</string>
  <string name="mtrl_picker_text_input_date_hint">Date</string>
  <string name="mtrl_picker_text_input_date_range_end_hint">End date</string>
  <string name="mtrl_picker_text_input_date_range_start_hint">Start date</string>
  <string name="mtrl_picker_text_input_day_abbr">d</string>
  <string name="mtrl_picker_text_input_month_abbr">m</string>
  <string name="mtrl_picker_text_input_year_abbr">y</string>
  <string name="mtrl_picker_toggle_to_calendar_input_mode">Switch to calendar input mode</string>
  <string name="mtrl_picker_toggle_to_day_selection">Tap to switch to selecting a day</string>
  <string name="mtrl_picker_toggle_to_text_input_mode">Switch to text input mode</string>
  <string name="mtrl_picker_toggle_to_year_selection">Tap to switch to selecting a year</string>
  <string name="password_toggle_content_description">পাছৱৰ্ড দেখুৱাওক</string>
  <string name="search_menu_title">Search</string>
  <string name="status_bar_notification_info_overflow">৯৯৯+</string>
</resources>

```

## res/values-az/strings.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Extracted from resources.arsc (values-az: 149 strings, 17026 R.* symbols mapped) -->
<resources>
  <string name="abc_action_bar_home_description">Əsas səhifəyə keçin</string>
  <string name="abc_action_bar_up_description">Yuxarı keçin</string>
  <string name="abc_action_menu_overflow_description">Digər seçimlər</string>
  <string name="abc_action_mode_done">Hazırdır</string>
  <string name="abc_activity_chooser_view_see_all">Hamısına baxın</string>
  <string name="abc_activitychooserview_choose_application">Tətbiq seçin</string>
  <string name="abc_capital_off">DEAKTİV</string>
  <string name="abc_capital_on">AKTİV</string>
  <string name="abc_menu_alt_shortcut_label">Alt+</string>
  <string name="abc_menu_ctrl_shortcut_label">Ctrl+</string>
  <string name="abc_menu_delete_shortcut_label">silin</string>
  <string name="abc_menu_enter_shortcut_label">daxil olun</string>
  <string name="abc_menu_function_shortcut_label">Funksiya+</string>
  <string name="abc_menu_meta_shortcut_label">Meta+</string>
  <string name="abc_menu_shift_shortcut_label">Shift+</string>
  <string name="abc_menu_space_shortcut_label">space</string>
  <string name="abc_menu_sym_shortcut_label">Sym+</string>
  <string name="abc_prepend_shortcut_label">Menyu+</string>
  <string name="abc_search_hint">Axtarış...</string>
  <string name="abc_searchview_description_clear">Sorğunu silin</string>
  <string name="abc_searchview_description_query">Axtarış sorğusu</string>
  <string name="abc_searchview_description_search">Axtarın</string>
  <string name="abc_searchview_description_submit">Sorğunu göndərin</string>
  <string name="abc_searchview_description_voice">Səsli axtarış</string>
  <string name="abc_shareactionprovider_share_with">Paylaşın</string>
  <string name="abc_shareactionprovider_share_with_application">%s ilə paylaşın</string>
  <string name="abc_toolbar_collapse_description">Yığcamlaşdırın</string>
  <string name="bottomsheet_action_expand_halfway">Tam genişləndirin</string>
  <string name="character_counter_content_description">%1$d/%2$d simvol daxil edilib</string>
  <string name="character_counter_overflowed_content_description">Simvol limiti %1$d/%2$d dəyərini keçdi</string>
  <string name="clear_text_end_icon_content_description">Mətni silin</string>
  <string name="common_google_play_services_enable_button">Aktiv edin</string>
  <string name="common_google_play_services_enable_text">%1$s Google Play xidmətlərini aktiv edənə kimi işləməyəcək.</string>
  <string name="common_google_play_services_enable_title">Google Play xidmətlərini aktiv edin</string>
  <string name="common_google_play_services_install_button">Quraşdırın</string>
  <string name="common_google_play_services_install_text">%1$s cihazınızda mövcud olmayan Google Play xidmətləri olmadan çalışmayacaq.</string>
  <string name="common_google_play_services_install_title">Google Play xidmətlərini əldə edin</string>
  <string name="common_google_play_services_notification_channel_name">Google Play xidmətlərinin əlçatanlığı</string>
  <string name="common_google_play_services_notification_ticker">Google Play xidmətləri xətası</string>
  <string name="common_google_play_services_unknown_issue">%1$s tətbiqi ilə Google Play xidmətləri arasında problem var. Daha sonra yenidən cəhd edin.</string>
  <string name="common_google_play_services_unsupported_text">Cihazınız tərəfindən dəstəklənməyən Google Play xidmətləri olmadan %1$s tətbiqi işləməyəcək.</string>
  <string name="common_google_play_services_update_button">Güncəlləyin</string>
  <string name="common_google_play_services_update_text">%1$s Google Play xidmətləri yeniləmə halda çalışmaz.</string>
  <string name="common_google_play_services_update_title">Google Play xidmətlərini güncəlləşdirin</string>
  <string name="common_google_play_services_updating_text">%1$s hal-hazırda güncəllənən Google Play xidmətləri olmadan çalışmayacaq.</string>
  <string name="common_google_play_services_wear_update_text">Google Play xidmətlərinin yeni versiyası lazımdır. Qısa müddətə özünü yeniləyəcək.</string>
  <string name="common_open_on_phone">Telefonda açın</string>
  <string name="common_signin_button_text">Daxil olun</string>
  <string name="common_signin_button_text_long">Google ilə daxil olun</string>
  <string name="error_icon_content_description">Xəta</string>
  <string name="exo_controls_cc_disabled_description">Subtitrləri aktiv edin</string>
  <string name="exo_controls_cc_enabled_description">Subtitrləri deaktiv edin</string>
  <string name="exo_controls_fastforward_description">İrəli çəkin</string>
  <string name="exo_controls_fullscreen_enter_description">Tam ekrana daxil olun</string>
  <string name="exo_controls_fullscreen_exit_description">Tam ekrandan çıxın</string>
  <string name="exo_controls_hide">Oyunçu nəzarətlərini gizlədin</string>
  <string name="exo_controls_next_description">Sonra</string>
  <string name="exo_controls_overflow_hide_description">Əlavə ayarları gizlədin</string>
  <string name="exo_controls_overflow_show_description">Əlavə ayarları göstərin</string>
  <string name="exo_controls_pause_description">Pauza</string>
  <string name="exo_controls_play_description">Oxudun</string>
  <string name="exo_controls_playback_speed">Sürət</string>
  <string name="exo_controls_playback_speed_normal">Normal</string>
  <string name="exo_controls_previous_description">Əvvəl</string>
  <string name="exo_controls_repeat_all_description">Hamısı təkrarlansın</string>
  <string name="exo_controls_repeat_off_description">Heç biri təkrarlanmasın</string>
  <string name="exo_controls_repeat_one_description">Biri təkrarlansın</string>
  <string name="exo_controls_rewind_description">Geri çəkin</string>
  <string name="exo_controls_seek_bar_description">Oxutmanın gedişatı</string>
  <string name="exo_controls_settings_description">Ayarlar</string>
  <string name="exo_controls_show">Oyunçu nəzarətlərini göstərin</string>
  <string name="exo_controls_shuffle_off_description">Qarışdırma deaktivdir</string>
  <string name="exo_controls_shuffle_on_description">Qarışdırma aktivdir</string>
  <string name="exo_controls_stop_description">Dayandırın</string>
  <string name="exo_controls_vr_description">VR rejimi</string>
  <string name="exo_download_completed">Endirmə tamamlandı</string>
  <string name="exo_download_description">Endirin</string>
  <string name="exo_download_downloading">Endirilir</string>
  <string name="exo_download_failed">Endirmə alınmadı</string>
  <string name="exo_download_notification_channel_name">Endirmələr</string>
  <string name="exo_download_removing">Endirilənlər silinir</string>
  <string name="exo_item_list">%1$s, %2$s</string>
  <string name="exo_track_bitrate">%1$.2f Mbps</string>
  <string name="exo_track_mono">Mono</string>
  <string name="exo_track_resolution">%1$d × %2$d</string>
  <string name="exo_track_role_alternate">Alternativ</string>
  <string name="exo_track_role_closed_captions">Nüsxəni alan</string>
  <string name="exo_track_role_commentary">Şərh</string>
  <string name="exo_track_role_supplementary">Əlavə</string>
  <string name="exo_track_selection_auto">Avtomatik</string>
  <string name="exo_track_selection_none">Yoxdur</string>
  <string name="exo_track_selection_title_audio">Audio</string>
  <string name="exo_track_selection_title_text">Mətn</string>
  <string name="exo_track_selection_title_video">Video</string>
  <string name="exo_track_stereo">Stereo</string>
  <string name="exo_track_surround">Yüksək səs</string>
  <string name="exo_track_surround_5_point_1">5.1 yüksək səs</string>
  <string name="exo_track_surround_7_point_1">7.1 yüksək səs</string>
  <string name="exo_track_unknown">Naməlum</string>
  <string name="exposed_dropdown_menu_content_description">Açılan menyunu göstərin</string>
  <string name="icon_content_description">Dialoq ikonası</string>
  <string name="item_view_role_description">Tab</string>
  <string name="material_clock_toggle_content_description">Gündüz və ya axşam seçin</string>
  <string name="material_hour_selection">Saatı seçin</string>
  <string name="material_hour_suffix">Saat %1$s</string>
  <string name="material_minute_selection">Dəqiqə seçin</string>
  <string name="material_minute_suffix">%1$s dəqiqə</string>
  <string name="material_timepicker_am">AM</string>
  <string name="material_timepicker_clock_mode_description">Zamanı daxil etmək üçün saat rejiminə keçin</string>
  <string name="material_timepicker_hour">Saat</string>
  <string name="material_timepicker_minute">Dəqiqə</string>
  <string name="material_timepicker_pm">GƏ</string>
  <string name="material_timepicker_select_time">Vaxt seçin</string>
  <string name="material_timepicker_text_input_mode_description">Zamanı daxil etmək üçün mətnlə daxiletmə rejiminə keçin</string>
  <string name="mtrl_badge_numberless_content_description">Yeni bildiriş</string>
  <string name="mtrl_chip_close_icon_content_description">%1$s silin</string>
  <string name="mtrl_exceed_max_badge_number_content_description">Minimum %1$d yeni bildiriş</string>
  <string name="mtrl_picker_a11y_next_month">Növbəti aya dəyişin</string>
  <string name="mtrl_picker_a11y_prev_month">Əvvəlki aya dəyişin</string>
  <string name="mtrl_picker_announce_current_selection">Cari seçim: %1$s</string>
  <string name="mtrl_picker_date_header_selected">%1$s</string>
  <string name="mtrl_picker_date_header_title">Tarix seçin</string>
  <string name="mtrl_picker_date_header_unselected">Seçilmiş tarix</string>
  <string name="mtrl_picker_day_of_week_column_header">Gün sütunu: %1$s</string>
  <string name="mtrl_picker_invalid_format">Yanlış format.</string>
  <string name="mtrl_picker_invalid_format_example">Nümunə: %1$s</string>
  <string name="mtrl_picker_invalid_format_use">%1$s istifadə edin</string>
  <string name="mtrl_picker_invalid_range">Yanlış diapazon.</string>
  <string name="mtrl_picker_navigate_to_year_description">%1$s ilinə keçin</string>
  <string name="mtrl_picker_out_of_rang
```

## res/values-b+sr+Latn/strings.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Extracted from resources.arsc (values-b+sr+Latn: 149 strings, 17026 R.* symbols mapped) -->
<resources>
  <string name="abc_action_bar_home_description">Idite na početnu</string>
  <string name="abc_action_bar_up_description">Idite nagore</string>
  <string name="abc_action_menu_overflow_description">Još opcija</string>
  <string name="abc_action_mode_done">Gotovo</string>
  <string name="abc_activity_chooser_view_see_all">Prikaži sve</string>
  <string name="abc_activitychooserview_choose_application">Izaberite aplikaciju</string>
  <string name="abc_capital_off">ISKLJUČENO</string>
  <string name="abc_capital_on">UKLJUČENO</string>
  <string name="abc_menu_alt_shortcut_label">Alt+</string>
  <string name="abc_menu_ctrl_shortcut_label">Ctrl+</string>
  <string name="abc_menu_delete_shortcut_label">delete</string>
  <string name="abc_menu_enter_shortcut_label">enter</string>
  <string name="abc_menu_function_shortcut_label">Function+</string>
  <string name="abc_menu_meta_shortcut_label">Meta+</string>
  <string name="abc_menu_shift_shortcut_label">Shift+</string>
  <string name="abc_menu_space_shortcut_label">taster za razmak</string>
  <string name="abc_menu_sym_shortcut_label">Sym+</string>
  <string name="abc_prepend_shortcut_label">Menu+</string>
  <string name="abc_search_hint">Pretražite…</string>
  <string name="abc_searchview_description_clear">Obrišite upit</string>
  <string name="abc_searchview_description_query">Pretražite upit</string>
  <string name="abc_searchview_description_search">Pretražite</string>
  <string name="abc_searchview_description_submit">Pošaljite upit</string>
  <string name="abc_searchview_description_voice">Glasovna pretraga</string>
  <string name="abc_shareactionprovider_share_with">Delite pomoću</string>
  <string name="abc_shareactionprovider_share_with_application">Delite pomoću aplikacije %s</string>
  <string name="abc_toolbar_collapse_description">Skupi</string>
  <string name="bottomsheet_action_expand_halfway">Proširite do pola</string>
  <string name="character_counter_content_description">Uneti znakovi: %1$d od %2$d</string>
  <string name="character_counter_overflowed_content_description">Prekoračeno je ograničenje broja znakova: %1$d od %2$d</string>
  <string name="clear_text_end_icon_content_description">Obriši tekst</string>
  <string name="common_google_play_services_enable_button">Omogući</string>
  <string name="common_google_play_services_enable_text">%1$s neće funkcionisati ako ne omogućite Google Play usluge.</string>
  <string name="common_google_play_services_enable_title">Omogućite Google Play usluge</string>
  <string name="common_google_play_services_install_button">Instaliraj</string>
  <string name="common_google_play_services_install_text">%1$s ne može da se pokrene bez Google Play usluga, koje nisu instalirane na uređaju.</string>
  <string name="common_google_play_services_install_title">Preuzmite Google Play usluge</string>
  <string name="common_google_play_services_notification_channel_name">Dostupnost Google Play usluga</string>
  <string name="common_google_play_services_notification_ticker">Greška Google Play usluga</string>
  <string name="common_google_play_services_unknown_issue">%1$s ima problema sa Google Play uslugama. Probajte ponovo.</string>
  <string name="common_google_play_services_unsupported_text">%1$s ne može da se pokrene bez Google Play usluga, koje uređaj ne podržava.</string>
  <string name="common_google_play_services_update_button">Ažuriraj</string>
  <string name="common_google_play_services_update_text">%1$s ne može da se pokrene ako ne ažurirate Google Play usluge.</string>
  <string name="common_google_play_services_update_title">Ažurirajte Google Play usluge</string>
  <string name="common_google_play_services_updating_text">%1$s ne može da se pokrene bez Google Play usluga, koje se trenutno ažuriraju.</string>
  <string name="common_google_play_services_wear_update_text">Potrebna je nova verzija Google Play usluga. Uskoro će se ažurirati.</string>
  <string name="common_open_on_phone">Otvori na telefonu</string>
  <string name="common_signin_button_text">Prijavi me</string>
  <string name="common_signin_button_text_long">Prijavi me na Google</string>
  <string name="error_icon_content_description">Greška</string>
  <string name="exo_controls_cc_disabled_description">Omogući titlove</string>
  <string name="exo_controls_cc_enabled_description">Onemogući titlove</string>
  <string name="exo_controls_fastforward_description">Premotaj unapred</string>
  <string name="exo_controls_fullscreen_enter_description">Pređi na ceo ekran</string>
  <string name="exo_controls_fullscreen_exit_description">Izađi iz celog ekrana</string>
  <string name="exo_controls_hide">Sakrij kontrole plejera</string>
  <string name="exo_controls_next_description">Sledeća</string>
  <string name="exo_controls_overflow_hide_description">Sakrij dodatna podešavanja</string>
  <string name="exo_controls_overflow_show_description">Prikaži dodatna podešavanja</string>
  <string name="exo_controls_pause_description">Pauziraj</string>
  <string name="exo_controls_play_description">Pusti</string>
  <string name="exo_controls_playback_speed">Brzina</string>
  <string name="exo_controls_playback_speed_normal">Uobičajena</string>
  <string name="exo_controls_previous_description">Prethodna</string>
  <string name="exo_controls_repeat_all_description">Ponovi sve</string>
  <string name="exo_controls_repeat_off_description">Ne ponavljaj nijednu</string>
  <string name="exo_controls_repeat_one_description">Ponovi jednu</string>
  <string name="exo_controls_rewind_description">Premotaj unazad</string>
  <string name="exo_controls_seek_bar_description">Napredovanje reprodukcije</string>
  <string name="exo_controls_settings_description">Podešavanja</string>
  <string name="exo_controls_show">Prikaži kontrole plejera</string>
  <string name="exo_controls_shuffle_off_description">Nasumično puštanje je isključeno</string>
  <string name="exo_controls_shuffle_on_description">Nasumično puštanje je uključeno</string>
  <string name="exo_controls_stop_description">Zaustavi</string>
  <string name="exo_controls_vr_description">VR režim</string>
  <string name="exo_download_completed">Preuzimanje je završeno</string>
  <string name="exo_download_description">Preuzmi</string>
  <string name="exo_download_downloading">Preuzima se</string>
  <string name="exo_download_failed">Preuzimanje nije uspelo</string>
  <string name="exo_download_notification_channel_name">Preuzimanja</string>
  <string name="exo_download_removing">Preuzimanja se uklanjaju</string>
  <string name="exo_item_list">%1$s, %2$s</string>
  <string name="exo_track_bitrate">%1$.2f Mb/s</string>
  <string name="exo_track_mono">Mono</string>
  <string name="exo_track_resolution">%1$d × %2$d</string>
  <string name="exo_track_role_alternate">Alternativno</string>
  <string name="exo_track_role_closed_captions">Titl</string>
  <string name="exo_track_role_commentary">Komentar</string>
  <string name="exo_track_role_supplementary">Dodatno</string>
  <string name="exo_track_selection_auto">Automatski</string>
  <string name="exo_track_selection_none">Nijedna</string>
  <string name="exo_track_selection_title_audio">Audio</string>
  <string name="exo_track_selection_title_text">Tekst</string>
  <string name="exo_track_selection_title_video">Video</string>
  <string name="exo_track_stereo">Stereo</string>
  <string name="exo_track_surround">Zvučni sistem</string>
  <string name="exo_track_surround_5_point_1">Zvučni sistem 5.1</string>
  <string name="exo_track_surround_7_point_1">Zvučni sistem 7.1</string>
  <string name="exo_track_unknown">Nepoznato</string>
  <string name="exposed_dropdown_menu_content_description">Prikaži padajući meni</string>
  <string name="icon_content_description">Ikona dijaloga</string>
  <string name="item_view_role_description">Kartica</string>
  <string name="material_clock_toggle_content_description">Izaberite pre podne ili po podne</string>
  <string name="material_hour_selection">Izaberite sat</string>
  <string name="material_hour_suffix">%1$s s</string>
  <string name="material_minute_selection">Izaberite minute</string>
  <string name="material_minute_suffix">%1$s min</string>
  <string name="material_timepicker_am">AM</string>
  <string name="material_timepicker_clock_mode_description">Pređite u režim sata radi unosa vremena.</string>
  <string name="material_timepicker_hour">Sat</string>
  <string name="material_timepicker_minute">Minut</string>
  <string name="material_timepicker_pm">PM</string>
  <string name="material_timepicker_select_time">Izaberite vreme</string>
  <string name="material_timepicker_text_input_mode_description">Pređite u režim unosa teksta radi unosa vremena.</string>
  <string name="mtrl_badge_numberless_content_description">Novo obaveštenje</string>
  <string name="mtrl_chip_close_icon_content_description">Uklonite %1$s</string>
  <string name="mtrl_exceed_max_badge_number_content_description">Novih obaveštenja: više od %1$d</string>
  <string name="mtrl_picker_a11y_next_month">Pređite na sledeći mesec</string>
  <string name="mtrl_picker_a11y_prev_month">Pređite na prethodni mesec</string>
  <string name="mtrl_picker_announce_current_selection">Aktuelni izbor: %1$s</string>
  <string name="mtrl_picker_date_header_selected">%1$s</string>
  <string name="mtrl_picker_date_header_title">Izaberite datum</string>
  <string name="mtrl_picker_date_header_unselected">Izabrani datum</string>
  <string name="mtrl_picker_day_of_week_column_header">Kolona sa danima: %1$s</string>
  <string name="mtrl_picker_invalid_format">Format je nevažeći.</string>
  <string name="mtrl_picker_invalid_format_example">Primer: %1$s</string>
  <string name="mtrl_picker_invalid_format_use">Koristite: %1$s</string>
  <string name="mtrl_picker_invalid_range">Nevažeći period.</string>
  <string name="mtrl_picker_navigate_to_year_d
```

## res/values-be/strings.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Extracted from resources.arsc (values-be: 149 strings, 17026 R.* symbols mapped) -->
<resources>
  <string name="abc_action_bar_home_description">Перайсці на галоўную старонку</string>
  <string name="abc_action_bar_up_description">Перайсці ўверх</string>
  <string name="abc_action_menu_overflow_description">Дадатковыя параметры</string>
  <string name="abc_action_mode_done">Гатова</string>
  <string name="abc_activity_chooser_view_see_all">Паказаць усе</string>
  <string name="abc_activitychooserview_choose_application">Выберыце праграму</string>
  <string name="abc_capital_off">ВЫКЛ.</string>
  <string name="abc_capital_on">УКЛ.</string>
  <string name="abc_menu_alt_shortcut_label">Alt +</string>
  <string name="abc_menu_ctrl_shortcut_label">Ctrl +</string>
  <string name="abc_menu_delete_shortcut_label">Delete</string>
  <string name="abc_menu_enter_shortcut_label">Enter</string>
  <string name="abc_menu_function_shortcut_label">Fn +</string>
  <string name="abc_menu_meta_shortcut_label">Meta +</string>
  <string name="abc_menu_shift_shortcut_label">Shift +</string>
  <string name="abc_menu_space_shortcut_label">Прабел</string>
  <string name="abc_menu_sym_shortcut_label">Sym +</string>
  <string name="abc_prepend_shortcut_label">Меню +</string>
  <string name="abc_search_hint">Пошук…</string>
  <string name="abc_searchview_description_clear">Выдаліць запыт</string>
  <string name="abc_searchview_description_query">Пошукавы запыт</string>
  <string name="abc_searchview_description_search">Пошук</string>
  <string name="abc_searchview_description_submit">Адправіць запыт</string>
  <string name="abc_searchview_description_voice">Галасавы пошук</string>
  <string name="abc_shareactionprovider_share_with">Абагуліць праз</string>
  <string name="abc_shareactionprovider_share_with_application">Абагуліць праз праграму &quot;%s&quot;</string>
  <string name="abc_toolbar_collapse_description">Згарнуць</string>
  <string name="bottomsheet_action_expand_halfway">Разгарнуць напалову</string>
  <string name="character_counter_content_description">Уведзена сімвалаў: %1$d з %2$d</string>
  <string name="character_counter_overflowed_content_description">Ліміт сімвалаў перавышаны: %1$d з %2$d</string>
  <string name="clear_text_end_icon_content_description">Ачысціць тэкст</string>
  <string name="common_google_play_services_enable_button">Уключыць</string>
  <string name="common_google_play_services_enable_text">%1$s не будзе працаваць, пакуль вы не ўключыце службы Google Play.</string>
  <string name="common_google_play_services_enable_title">Уключыць службы Google Play</string>
  <string name="common_google_play_services_install_button">Усталяваць</string>
  <string name="common_google_play_services_install_text">%1$s не будзе працаваць без службаў Google Play, якія адсутнічаюць на вашай прыладзе.</string>
  <string name="common_google_play_services_install_title">Атрымаць службы Google Play</string>
  <string name="common_google_play_services_notification_channel_name">Даступнасць сэрвісаў Google Play</string>
  <string name="common_google_play_services_notification_ticker">Памылка службаў Google Play</string>
  <string name="common_google_play_services_unknown_issue">У праграмы %1$s узніклі праблемы са службамі Google Play. Паўтарыце спробу.</string>
  <string name="common_google_play_services_unsupported_text">%1$s не будзе працаваць без службаў Google Play, якія не падтрымліваюцца вашай прыладай.</string>
  <string name="common_google_play_services_update_button">Абнавіць</string>
  <string name="common_google_play_services_update_text">%1$s не будзе працаваць, пакуль вы не абновіце службы Google Play.</string>
  <string name="common_google_play_services_update_title">Абнаўленне службаў Google Play</string>
  <string name="common_google_play_services_updating_text">%1$s не будзе працаваць без службаў Google Play, якія ў цяперашні час абнаўляюцца.</string>
  <string name="common_google_play_services_wear_update_text">Патрабуецца новая версія служб Google Play. Яна абновіцца аўтаматычна ў бліжэйшы час.</string>
  <string name="common_open_on_phone">Адкрыць на тэлефоне</string>
  <string name="common_signin_button_text">Увайсцi</string>
  <string name="common_signin_button_text_long">Увайсці праз Google</string>
  <string name="error_icon_content_description">Памылка</string>
  <string name="exo_controls_cc_disabled_description">Уключыць субцітры</string>
  <string name="exo_controls_cc_enabled_description">Выключыць субцітры</string>
  <string name="exo_controls_fastforward_description">Пераматаць уперад</string>
  <string name="exo_controls_fullscreen_enter_description">Уключыць поўнаэкранны рэжым</string>
  <string name="exo_controls_fullscreen_exit_description">Выключыць поўнаэкранны рэжым</string>
  <string name="exo_controls_hide">Схаваць элементы кіравання прайгравальніка</string>
  <string name="exo_controls_next_description">Далей</string>
  <string name="exo_controls_overflow_hide_description">Схаваць дадатковыя налады</string>
  <string name="exo_controls_overflow_show_description">Паказаць дадатковыя налады</string>
  <string name="exo_controls_pause_description">Паўза</string>
  <string name="exo_controls_play_description">Гуляць</string>
  <string name="exo_controls_playback_speed">Хуткасць</string>
  <string name="exo_controls_playback_speed_normal">Звычайная</string>
  <string name="exo_controls_previous_description">Назад</string>
  <string name="exo_controls_repeat_all_description">Паўтарыць усе</string>
  <string name="exo_controls_repeat_off_description">Не паўтараць нічога</string>
  <string name="exo_controls_repeat_one_description">Паўтарыць адзін элемент</string>
  <string name="exo_controls_rewind_description">Пераматаць назад</string>
  <string name="exo_controls_seek_bar_description">Ход прайгравання</string>
  <string name="exo_controls_settings_description">Налады</string>
  <string name="exo_controls_show">Паказаць элементы кіравання прайгравальніка</string>
  <string name="exo_controls_shuffle_off_description">Перамешванне выключана</string>
  <string name="exo_controls_shuffle_on_description">Перамешванне ўключана</string>
  <string name="exo_controls_stop_description">Спыніць</string>
  <string name="exo_controls_vr_description">VR-рэжым</string>
  <string name="exo_download_completed">Спампоўка завершана</string>
  <string name="exo_download_description">Спампаваць</string>
  <string name="exo_download_downloading">Спампоўваецца</string>
  <string name="exo_download_failed">Збой спампоўкі</string>
  <string name="exo_download_notification_channel_name">Спампоўкі</string>
  <string name="exo_download_removing">Выдаленне спамповак</string>
  <string name="exo_item_list">%1$s, %2$s</string>
  <string name="exo_track_bitrate">%1$.2f Мбіт/с</string>
  <string name="exo_track_mono">Мона</string>
  <string name="exo_track_resolution">%1$d × %2$d</string>
  <string name="exo_track_role_alternate">Альтэрнатыўны запіс</string>
  <string name="exo_track_role_closed_captions">Цітры</string>
  <string name="exo_track_role_commentary">Каментарыі</string>
  <string name="exo_track_role_supplementary">Дадатковы запіс</string>
  <string name="exo_track_selection_auto">Аўтаматычна</string>
  <string name="exo_track_selection_none">Няма</string>
  <string name="exo_track_selection_title_audio">Аўдыя</string>
  <string name="exo_track_selection_title_text">Тэкст</string>
  <string name="exo_track_selection_title_video">Відэа</string>
  <string name="exo_track_stereo">Стэрэа</string>
  <string name="exo_track_surround">Аб'ёмны гук</string>
  <string name="exo_track_surround_5_point_1">Аб'ёмны гук 5.1</string>
  <string name="exo_track_surround_7_point_1">Аб'ёмны гук 7.1</string>
  <string name="exo_track_unknown">Невядома</string>
  <string name="exposed_dropdown_menu_content_description">Паказаць выпадное меню</string>
  <string name="icon_content_description">Значок дыялогавага акна</string>
  <string name="item_view_role_description">Укладка</string>
  <string name="material_clock_toggle_content_description">Выберыце AM (да паўдня) або PM (пасля паўдня)</string>
  <string name="material_hour_selection">Выберыце гадзіну</string>
  <string name="material_hour_suffix">%1$s гадз</string>
  <string name="material_minute_selection">Выберыце хвіліны</string>
  <string name="material_minute_suffix">%1$s хв</string>
  <string name="material_timepicker_am">AM</string>
  <string name="material_timepicker_clock_mode_description">Пераключыцца на рэжым гадзінніка пры ўводзе часу.</string>
  <string name="material_timepicker_hour">Гадзіна</string>
  <string name="material_timepicker_minute">Хвіліна</string>
  <string name="material_timepicker_pm">PM</string>
  <string name="material_timepicker_select_time">Выберыце час</string>
  <string name="material_timepicker_text_input_mode_description">Пераключыцца на рэжым тэксту пры ўводзе часу.</string>
  <string name="mtrl_badge_numberless_content_description">Новае апавяшчэнне</string>
  <string name="mtrl_chip_close_icon_content_description">Выдаліць %1$s</string>
  <string name="mtrl_exceed_max_badge_number_content_description">Колькасць новых апавяшчэнняў перавысіла %1$d</string>
  <string name="mtrl_picker_a11y_next_month">Перайсці да наступнага месяца</string>
  <string name="mtrl_picker_a11y_prev_month">Перайсці да папярэдняга месяца</string>
  <string name="mtrl_picker_announce_current_selection">Бягучае вылучэнне: %1$s</string>
  <string name="mtrl_picker_date_header_selected">%1$s</string>
  <string name="mtrl_picker_date_header_title">Выберыце дату</string>
  <string name="mtrl_picker_date_header_unselected">Выбраная дата</string>
  <string name="mtrl_picker_day_of_week_column_header">Слупок дзён: %1$s</string>
  <string name="mtrl_picker_invalid_format">Няправільны фармат.</string>
  <string name="mtrl_picker_invalid_format_example">Прыклад: %1$s</string>
  <string name="mtrl_picker_invalid_format_use">Неабходны фармат: 
```

## res/values-bg/strings.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Extracted from resources.arsc (values-bg: 149 strings, 17026 R.* symbols mapped) -->
<resources>
  <string name="abc_action_bar_home_description">Навигиране към началния екран</string>
  <string name="abc_action_bar_up_description">Навигиране нагоре</string>
  <string name="abc_action_menu_overflow_description">Още опции</string>
  <string name="abc_action_mode_done">Готово</string>
  <string name="abc_activity_chooser_view_see_all">Преглед на всички</string>
  <string name="abc_activitychooserview_choose_application">Изберете приложение</string>
  <string name="abc_capital_off">ИЗКЛ.</string>
  <string name="abc_capital_on">ВКЛ.</string>
  <string name="abc_menu_alt_shortcut_label">Alt+</string>
  <string name="abc_menu_ctrl_shortcut_label">Ctrl+</string>
  <string name="abc_menu_delete_shortcut_label">delete</string>
  <string name="abc_menu_enter_shortcut_label">enter</string>
  <string name="abc_menu_function_shortcut_label">Function+</string>
  <string name="abc_menu_meta_shortcut_label">Meta+</string>
  <string name="abc_menu_shift_shortcut_label">Shift+</string>
  <string name="abc_menu_space_shortcut_label">клавиша за интервал</string>
  <string name="abc_menu_sym_shortcut_label">Sym+</string>
  <string name="abc_prepend_shortcut_label">Menu+</string>
  <string name="abc_search_hint">Търсете…</string>
  <string name="abc_searchview_description_clear">Изчистване на заявката</string>
  <string name="abc_searchview_description_query">Заявка за търсене</string>
  <string name="abc_searchview_description_search">Търсене</string>
  <string name="abc_searchview_description_submit">Изпращане на заявката</string>
  <string name="abc_searchview_description_voice">Гласово търсене</string>
  <string name="abc_shareactionprovider_share_with">Споделяне със:</string>
  <string name="abc_shareactionprovider_share_with_application">Споделяне със: %s</string>
  <string name="abc_toolbar_collapse_description">Свиване</string>
  <string name="bottomsheet_action_expand_halfway">Разгъване наполовина</string>
  <string name="character_counter_content_description">Въведени знаци: %1$d от %2$d</string>
  <string name="character_counter_overflowed_content_description">Максималният брой знаци е надхвърлен с(ъс) %1$d от %2$d</string>
  <string name="clear_text_end_icon_content_description">Изчистване на текста</string>
  <string name="common_google_play_services_enable_button">Активиране</string>
  <string name="common_google_play_services_enable_text">%1$s няма да работи, освен ако не активирате услугите за Google Play.</string>
  <string name="common_google_play_services_enable_title">Активиране на услугите за Google Play</string>
  <string name="common_google_play_services_install_button">Инсталиране</string>
  <string name="common_google_play_services_install_text">%1$s няма да се изпълнява, тъй като услугите за Google Play не са инсталирани на устройството ви.</string>
  <string name="common_google_play_services_install_title">Изтегляне на услугите за Google Play</string>
  <string name="common_google_play_services_notification_channel_name">Наличност на услугите за Google Play</string>
  <string name="common_google_play_services_notification_ticker">Грешка в услугите за Google Play</string>
  <string name="common_google_play_services_unknown_issue">%1$s има проблеми с услугите за Google Play. Моля, опитайте отново.</string>
  <string name="common_google_play_services_unsupported_text">%1$s няма да се изпълнява, тъй като услугите за Google Play не се поддържат от устройството ви.</string>
  <string name="common_google_play_services_update_button">Актуализиране</string>
  <string name="common_google_play_services_update_text">%1$s няма да се изпълнява, освен ако не актуализирате услугите за Google Play.</string>
  <string name="common_google_play_services_update_title">Актуализиране на услугите за Google Play</string>
  <string name="common_google_play_services_updating_text">%1$s няма да се изпълнява без услугите за Google Play. Понастоящем те се актуализират.</string>
  <string name="common_google_play_services_wear_update_text">Необходима е нова версия на услугите за Google Play. Скоро тя ще се актуализира автоматично.</string>
  <string name="common_open_on_phone">Отваряне на телефона</string>
  <string name="common_signin_button_text">Вход</string>
  <string name="common_signin_button_text_long">Вход с Google</string>
  <string name="error_icon_content_description">Грешка</string>
  <string name="exo_controls_cc_disabled_description">Активиране на субтитрите</string>
  <string name="exo_controls_cc_enabled_description">Деактивиране на субтитрите</string>
  <string name="exo_controls_fastforward_description">Превъртане напред</string>
  <string name="exo_controls_fullscreen_enter_description">Вход в цял екран</string>
  <string name="exo_controls_fullscreen_exit_description">Изход от цял екран</string>
  <string name="exo_controls_hide">Скриване на контролите на плейъра</string>
  <string name="exo_controls_next_description">Напред</string>
  <string name="exo_controls_overflow_hide_description">Скриване на допълнителните настройки</string>
  <string name="exo_controls_overflow_show_description">Показване на допълнителните настройки</string>
  <string name="exo_controls_pause_description">Поставяне на пауза</string>
  <string name="exo_controls_play_description">Възпроизвеждане</string>
  <string name="exo_controls_playback_speed">Скорост</string>
  <string name="exo_controls_playback_speed_normal">Нормално</string>
  <string name="exo_controls_previous_description">Назад</string>
  <string name="exo_controls_repeat_all_description">Повтаряне на всички</string>
  <string name="exo_controls_repeat_off_description">Без повтаряне</string>
  <string name="exo_controls_repeat_one_description">Повтаряне на един елемент</string>
  <string name="exo_controls_rewind_description">Превъртане назад</string>
  <string name="exo_controls_seek_bar_description">Напредък на възпроизвеждането</string>
  <string name="exo_controls_settings_description">Настройки</string>
  <string name="exo_controls_show">Показване на контролите на плейъра</string>
  <string name="exo_controls_shuffle_off_description">Разбъркването е изключено</string>
  <string name="exo_controls_shuffle_on_description">Разбъркването е включено</string>
  <string name="exo_controls_stop_description">Спиране</string>
  <string name="exo_controls_vr_description">режим за VR</string>
  <string name="exo_download_completed">Изтеглянето завърши</string>
  <string name="exo_download_description">Изтегляне</string>
  <string name="exo_download_downloading">Изтегля се</string>
  <string name="exo_download_failed">Изтеглянето не бе успешно</string>
  <string name="exo_download_notification_channel_name">Изтегляния</string>
  <string name="exo_download_removing">Изтеглянията се премахват</string>
  <string name="exo_item_list">%1$s – %2$s</string>
  <string name="exo_track_bitrate">%1$.2f Мб/сек</string>
  <string name="exo_track_mono">Моно</string>
  <string name="exo_track_resolution">%1$d × %2$d</string>
  <string name="exo_track_role_alternate">Алтернативен запис</string>
  <string name="exo_track_role_closed_captions">Субтитри</string>
  <string name="exo_track_role_commentary">Коментар</string>
  <string name="exo_track_role_supplementary">Допълнителен запис</string>
  <string name="exo_track_selection_auto">Автоматично</string>
  <string name="exo_track_selection_none">Нищо</string>
  <string name="exo_track_selection_title_audio">Аудиозапис</string>
  <string name="exo_track_selection_title_text">Текст</string>
  <string name="exo_track_selection_title_video">Видеозапис</string>
  <string name="exo_track_stereo">Стерео</string>
  <string name="exo_track_surround">Обемен звук</string>
  <string name="exo_track_surround_5_point_1">5,1-канален обемен звук</string>
  <string name="exo_track_surround_7_point_1">7,1-канален обемен звук</string>
  <string name="exo_track_unknown">Неизвестно</string>
  <string name="exposed_dropdown_menu_content_description">Показване на падащото меню</string>
  <string name="icon_content_description">Икона за диалогов прозорец</string>
  <string name="item_view_role_description">Раздел</string>
  <string name="material_clock_toggle_content_description">Изберете AM или PM</string>
  <string name="material_hour_selection">Изберете час</string>
  <string name="material_hour_suffix">%1$s часа</string>
  <string name="material_minute_selection">Избиране на минути</string>
  <string name="material_minute_suffix">%1$s минути</string>
  <string name="material_timepicker_am">AM</string>
  <string name="material_timepicker_clock_mode_description">Превключете към режима за часовник, за да въведете часа.</string>
  <string name="material_timepicker_hour">Час</string>
  <string name="material_timepicker_minute">Минута</string>
  <string name="material_timepicker_pm">PM</string>
  <string name="material_timepicker_select_time">Избор на час</string>
  <string name="material_timepicker_text_input_mode_description">Превключете към режима за въвеждане на текст, за да въведете часа.</string>
  <string name="mtrl_badge_numberless_content_description">Ново известие</string>
  <string name="mtrl_chip_close_icon_content_description">Премахване на %1$s</string>
  <string name="mtrl_exceed_max_badge_number_content_description">Повече от %1$d нови известия</string>
  <string name="mtrl_picker_a11y_next_month">Преминаване към следващия месец</string>
  <string name="mtrl_picker_a11y_prev_month">Преминаване към предишния месец</string>
  <string name="mtrl_picker_announce_current_selection">Текущ избор: %1$s</string>
  <string name="mtrl_picker_date_header_selected">%1$s</string>
  <string name="mtrl_picker_date_header_title">Избиране на дата</string>
  <string name="mtrl_picker_date_header_unselected">Избрана дата</string>
  <string name="mtrl_picker_day_of_week_column_header">Колона за дни: %1$s</string>
  <string name="mtrl_pick
```

## res/values-bn/strings.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Extracted from resources.arsc (values-bn: 1888 strings, 17026 R.* symbols mapped) -->
<resources>
  <string name="abc_action_bar_home_description">হোমে নেভিগেট করুন</string>
  <string name="abc_action_bar_up_description">উপরে নেভিগেট করুন</string>
  <string name="abc_action_menu_overflow_description">আরও বিকল্প</string>
  <string name="abc_action_mode_done">হয়ে গেছে</string>
  <string name="abc_activity_chooser_view_see_all">সবগুলি দেখুন</string>
  <string name="abc_activitychooserview_choose_application">একটি অ্যাপ বেছে নিন</string>
  <string name="abc_capital_off">বন্ধ আছে</string>
  <string name="abc_capital_on">চালু করুন</string>
  <string name="abc_menu_alt_shortcut_label">Alt+</string>
  <string name="abc_menu_ctrl_shortcut_label">Ctrl+</string>
  <string name="abc_menu_delete_shortcut_label">মুছুন</string>
  <string name="abc_menu_enter_shortcut_label">enter</string>
  <string name="abc_menu_function_shortcut_label">Function+</string>
  <string name="abc_menu_meta_shortcut_label">Meta+</string>
  <string name="abc_menu_shift_shortcut_label">Shift+</string>
  <string name="abc_menu_space_shortcut_label">space</string>
  <string name="abc_menu_sym_shortcut_label">Sym+</string>
  <string name="abc_prepend_shortcut_label">Menu+</string>
  <string name="abc_search_hint">সার্চ করুন…</string>
  <string name="abc_searchview_description_clear">কোয়েরি মুছে ফেলুন</string>
  <string name="abc_searchview_description_query">সার্চ কোয়েরি</string>
  <string name="abc_searchview_description_search">সার্চ করুন</string>
  <string name="abc_searchview_description_submit">কোয়েরি জমা দিন</string>
  <string name="abc_searchview_description_voice">ভয়েস সার্চ করুন</string>
  <string name="abc_shareactionprovider_share_with">শেয়ার করুন</string>
  <string name="abc_shareactionprovider_share_with_application">%s-এর সাথে শেয়ার করুন</string>
  <string name="abc_toolbar_collapse_description">সঙ্কুচিত করুন</string>
  <string name="ban_account_blocked_title">আপনার অ্যাকাউন্ট ব্লক করা হয়েছে।</string>
  <string name="ban_ban_duration_label">নিষেধাজ্ঞা সময়কাল:</string>
  <string name="ban_block_duration_label">ব্লক সময়কাল:</string>
  <string name="ban_device_blocked_title">আপনার ডিভাইস ব্লক করা হয়েছে।</string>
  <string name="ban_device_id_label">ডিভাইস ID:</string>
  <string name="ban_duration_days">%d দিন</string>
  <string name="ban_forever">চিরকাল</string>
  <string name="ban_ip_blocked_title">আপনার IP ব্লক করা হয়েছে।</string>
  <string name="ban_ip_label">IP:</string>
  <string name="ban_none">কোনোটিই নয়</string>
  <string name="ban_release_time_label">মুক্তির সময়:</string>
  <string name="ban_user_id_label">ব্যবহারকারী ID:</string>
  <string name="beauty_beauty_clear">Clear</string>
  <string name="beauty_beauty_sharp">Sharp</string>
  <string name="beauty_beauty_smooth">Smooth</string>
  <string name="beauty_beauty_white">White</string>
  <string name="beauty_download_fail">Download failed，please retry</string>
  <string name="beauty_downloading">Downloading</string>
  <string name="beauty_filter_10649375">Natural</string>
  <string name="beauty_filter_10649377">Fair</string>
  <string name="beauty_filter_13781776">Rugged</string>
  <string name="beauty_filter_26_po4">Dark</string>
  <string name="beauty_filter_37_l5">Clear</string>
  <string name="beauty_filter_45035902">Cool</string>
  <string name="beauty_filter_52_4005">Brown</string>
  <string name="beauty_filter_54_4007">Chestnut</string>
  <string name="beauty_filter_69_4022">Gold</string>
  <string name="beauty_filter_9125909">Metal</string>
  <string name="beauty_intensity">Effect</string>
  <string name="beauty_none">None</string>
  <string name="beauty_quality_contrast">Contrast</string>
  <string name="beauty_quality_hue">Hue</string>
  <string name="beauty_quality_light">Light</string>
  <string name="beauty_quality_saturation">Saturation</string>
  <string name="beauty_quality_temperature">Temperature</string>
  <string name="beauty_reshape_eye">Eyes</string>
  <string name="beauty_reshape_overall">Face</string>
  <string name="beauty_sticker_aixinpiaoluo">Hearts</string>
  <string name="beauty_sticker_chaodatou">Bighead</string>
  <string name="beauty_sticker_duochongyingfenshen">Clone</string>
  <string name="beauty_sticker_heimaoyanjing">Glasses</string>
  <string name="beauty_sticker_jianyabianmu">Collie</string>
  <string name="beauty_sticker_jianyaxiaolang">Wolf</string>
  <string name="beauty_sticker_pomoliefeng">Ink</string>
  <string name="beauty_sticker_qingsongxiaoxiong">Bear</string>
  <string name="beauty_sticker_shengqijianyamao">Angcat</string>
  <string name="beauty_sticker_xiaoturiji">Bunny</string>
  <string name="beauty_tab_beauty">Beauty</string>
  <string name="beauty_tab_filter">Filter</string>
  <string name="beauty_tab_quality">Quality</string>
  <string name="beauty_tab_reshape">Reshape</string>
  <string name="beauty_tab_sticker">Sticker</string>
  <string name="beauty_unziping">Loading</string>
  <string name="bottomsheet_action_expand_halfway">অর্ধেক প্রসারিত করুন</string>
  <string name="character_counter_content_description">%2$dটির মধ্যে %1$dটি অক্ষর লেখা হয়েছে</string>
  <string name="character_counter_overflowed_content_description">অক্ষরের সীমা %1$d এর %2$d অতিক্রম করেছে</string>
  <string name="chat_cp_tips">আমার ঘরে এসো এবং কাপল মাইকে একটা কাপল সম্পর্ক স্থাপন করো~</string>
  <string name="chat_notification_official_message">অফিসিয়াল</string>
  <string name="chat_private_msg_send_limit_unfollowed">সে আপনাকে অনুসরণ করার আগে আপনি তাকে কেবল একটি টেক্সট বার্তা পাঠাতে পারবেন</string>
  <string name="chat_rules_txt_blacklist_hint">ব্যবহারকারীকে ব্ল্যাকলিস্ট থেকে সরিয়ে দেওয়ার পরেই বার্তা পাঠানো যাবে।</string>
  <string name="chat_see_more_details">আরও বিস্তারিত দেখুন</string>
  <string name="chat_send_id_card_title">আইডি কার্ড উপহার</string>
  <string name="chat_text_copy_success">সাফল্য কপি করুন</string>
  <string name="chat_text_delete_success">সাফল্য মুছে ফেলুন</string>
  <string name="chat_text_private_msg_one_text_allowed">শুধুমাত্র একটি টেক্সট বার্তা অনুমোদিত</string>
  <string name="choose_date_to">to</string>
  <string name="choose_gif_max_size_is_5mb">৫ এমবি-র চেয়ে ছোট একটি GIF ছবি নির্বাচন করুন</string>
  <string name="choose_two_date_max_12_month">সর্বোচ্চ টপ-আপ সময়কাল: 12 মাস</string>
  <string name="choose_two_date_max_90_day">সর্বোচ্চ টপ-আপ সময়কাল: 90 দিন</string>
  <string name="choose_two_date_min_1_day">সর্বোচ্চ টপ-আপ সময়কাল: 1 দিন</string>
  <string name="choose_two_date_min_1_month">সর্বোচ্চ টপ-আপ সময়কাল: 1 মাস</string>
  <string name="clear_text_end_icon_content_description">টেক্সট মুছুন</string>
  <string name="com_facebook_device_auth_instructions">&lt;b&gt;facebook.com/device&lt;/b&gt; -এ যান এবং উপরে দেখানো কোডটি লিখুন৷</string>
  <string name="com_facebook_image_download_unknown_error">একটি ছবি ডাউনলোড করার সময় অপ্রত্যাশিত ত্রুটি ঘটেছে৷</string>
  <string name="com_facebook_internet_permission_error_message">WebView লগ ইনের ইন্টারনেটের অনুমতি প্রয়োজন</string>
  <string name="com_facebook_internet_permission_error_title">AndroidManifest ত্রুটি</string>
  <string name="com_facebook_like_button_liked">পছন্দ করেছে</string>
  <string name="com_facebook_like_button_not_liked">লাইক</string>
  <string name="com_facebook_loading">লোড হচ্ছে…</string>
  <string name="com_facebook_loginview_cancel_action">বাতিল করুন</string>
  <string name="com_facebook_loginview_log_in_button">লগ ইন করুন</string>
  <string name="com_facebook_loginview_log_in_button_continue">Facebook এর সাথে চালিয়ে যান</string>
  <string name="com_facebook_loginview_log_in_button_long">Facebook দিয়ে লগইন করুন</string>
  <string name="com_facebook_loginview_log_out_action">লগ আউট করুন</string>
  <string name="com_facebook_loginview_log_out_button">লগ আউট করুন</string>
  <string name="com_facebook_loginview_logged_in_as">এই হিসেবে লগ ইন রয়েছে: %1$s</string>
  <string name="com_facebook_loginview_logged_in_using_facebook">Facebook ব্যবহার করে লগ ইন করা হয়েছে</string>
  <string name="com_facebook_send_button_text">পাঠান</string>
  <string name="com_facebook_share_button_text">শেয়ার করুন</string>
  <string name="com_facebook_smart_device_instructions">আপনার অ্যাকাউন্ট সংযুক্ত করতে, আপনার মোবাইল ডিভাইসে Facebook অ্যাপ খুলুন এবং বিজ্ঞপ্তিগুলির জন্য পরীক্ষা করুন।</string>
  <string name="com_facebook_smart_device_instructions_or">- বা -</string>
  <string name="com_facebook_smart_login_confirmation_cancel">আপনি নন?</string>
  <string name="com_facebook_smart_login_confirmation_continue_as">%1$s হিসাবে চালিয়ে যান</string>
  <string name="com_facebook_smart_login_confirmation_title">লগ ইন নিশ্চিত করুন</string>
  <string name="com_facebook_tooltip_default">আপনার নিয়ন্ত্রণ রয়েছে - আপনি অ্যাপগুলির সাথে কোন তথ্য শেয়ার করতে চান সেটি বেছে নিন।</string>
  <string name="common_google_play_services_enable_button">সক্ষম করুন</string>
  <string name="common_google_play_services_enable_text">আপনি Google Play পরিষেবা সক্ষম না করা পর্যন্ত %1$s কাজ করবে না।</string>
  <string name="common_google_play_services_enable_title">Google Play পরিষেবা সক্ষম করুন</string>
  <string name="common_google_play_services_install_button">ইনস্টল করুন</string>
  <string name="common_google_play_services_install_text">Google Play পরিষেবা ছাড়া %1$s চলবে না, যা আপনার ডিভাইসে অনুপস্থিত।</string>
  <string name="common_google_play_services_install_title">Google Play পরিষেবা পান</string>
  <string name="common_google_play_services_notification_channel_name">Google Play পরিষেবার উপলভ্যতা</string>
  <string name="common_google_play_services_notification_ticker">Google Play পরিষেবার ত্রুটি</string>
  <string name="common_google_play_services_unknown_issue">Google Play পরিষেবাগুলির সাথে %1$s এর সমস্যা হচ্ছে৷ অনুগ্রহ করে আবার চেষ্টা করুন৷</string>
  <string name="common_google_play_services_unsupported_text">Google Play পরিষেবা ছাড়া %1$s চলবে না, যেটি আপনার ডিভাইসে সমর্থিত নয়৷</string>
  <string name="common_google_play_services_update_bu
```

## res/values/strings.xml (preview)
```xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Extracted from resources.arsc (values: 2397 strings, 17026 R.* symbols mapped) -->
<resources>
  <string name="April">April</string>
  <string name="August">August</string>
  <string name="Day">D</string>
  <string name="December">December</string>
  <string name="February">February</string>
  <string name="January">January</string>
  <string name="July">July</string>
  <string name="June">June</string>
  <string name="March">March</string>
  <string name="May">May</string>
  <string name="Month">M</string>
  <string name="November">November</string>
  <string name="October">October</string>
  <string name="September">September</string>
  <string name="Year">Y</string>
  <string name="abc_action_bar_home_description">Navigate home</string>
  <string name="abc_action_bar_up_description">Navigate up</string>
  <string name="abc_action_menu_overflow_description">More options</string>
  <string name="abc_action_mode_done">Done</string>
  <string name="abc_activity_chooser_view_see_all">See all</string>
  <string name="abc_activitychooserview_choose_application">Choose an app</string>
  <string name="abc_capital_off">OFF</string>
  <string name="abc_capital_on">ON</string>
  <string name="abc_menu_alt_shortcut_label">Alt+</string>
  <string name="abc_menu_ctrl_shortcut_label">Ctrl+</string>
  <string name="abc_menu_delete_shortcut_label">delete</string>
  <string name="abc_menu_enter_shortcut_label">enter</string>
  <string name="abc_menu_function_shortcut_label">Function+</string>
  <string name="abc_menu_meta_shortcut_label">Meta+</string>
  <string name="abc_menu_shift_shortcut_label">Shift+</string>
  <string name="abc_menu_space_shortcut_label">space</string>
  <string name="abc_menu_sym_shortcut_label">Sym+</string>
  <string name="abc_prepend_shortcut_label">Menu+</string>
  <string name="abc_search_hint">Search…</string>
  <string name="abc_searchview_description_clear">Clear query</string>
  <string name="abc_searchview_description_query">Search query</string>
  <string name="abc_searchview_description_search">Search</string>
  <string name="abc_searchview_description_submit">Submit query</string>
  <string name="abc_searchview_description_voice">Voice search</string>
  <string name="abc_shareactionprovider_share_with">Share with</string>
  <string name="abc_shareactionprovider_share_with_application">Share with %s</string>
  <string name="abc_toolbar_collapse_description">Collapse</string>
  <string name="agentweb_camera">Camera</string>
  <string name="agentweb_cancel">Cancel</string>
  <string name="agentweb_click_open">Tap to continue</string>
  <string name="agentweb_coming_soon_download">Coming soon to download the file</string>
  <string name="agentweb_continue">Continue</string>
  <string name="agentweb_current_downloaded_length">downloaded:%s</string>
  <string name="agentweb_current_downloading_progress">Downloading:%s</string>
  <string name="agentweb_default_page_error">error~</string>
  <string name="agentweb_download">Download</string>
  <string name="agentweb_download_fail">Download failed!</string>
  <string name="agentweb_download_task_has_been_exist">The task already exists, do not repeat click to download!</string>
  <string name="agentweb_file_chooser">Files</string>
  <string name="agentweb_file_download">Download</string>
  <string name="agentweb_honeycomblow">Wi-Fi disconnected. Continue the download via mobile data network?</string>
  <string name="agentweb_leave">Go away</string>
  <string name="agentweb_leave_app_and_go_other_page">leaving %s and opening another app?</string>
  <string name="agentweb_loading">Loading ...</string>
  <string name="agentweb_max_file_length_limit">The selected file can not be larger than %s MB</string>
  <string name="agentweb_message_show_continue">Do you want to continue anyway?</string>
  <string name="agentweb_message_show_ssl_error">SSL Certificate error.</string>
  <string name="agentweb_message_show_ssl_expired">The certificate has expired.</string>
  <string name="agentweb_message_show_ssl_hostname_mismatch">The certificate Hostname mismatch.</string>
  <string name="agentweb_message_show_ssl_not_yet_valid">The certificate is not yet valid.</string>
  <string name="agentweb_message_show_ssl_untrusted">The certificate authority is not trusted.</string>
  <string name="agentweb_tips">Note</string>
  <string name="agentweb_title_ssl_error">SSL Certificate Error</string>
  <string name="agentweb_trickter">You have a new notice</string>
  <string name="androidx_startup">androidx.startup</string>
  <string name="app_name">animplayer</string>
  <string name="appbar_scrolling_view_behavior">com.google.android.material.appbar.AppBarLayout$ScrollingViewBehavior</string>
  <string name="ban_account_blocked_title">Your account has been blocked.</string>
  <string name="ban_ban_duration_label">Ban Duration:</string>
  <string name="ban_block_duration_label">Block Duration:</string>
  <string name="ban_device_blocked_title">Your device has been blocked.</string>
  <string name="ban_device_id_label">Device ID:</string>
  <string name="ban_duration_days">%d Days</string>
  <string name="ban_forever">Forever</string>
  <string name="ban_ip_blocked_title">Your IP has been blocked.</string>
  <string name="ban_ip_label">IP:</string>
  <string name="ban_none">None</string>
  <string name="ban_release_time_label">Release Time:</string>
  <string name="ban_user_id_label">User ID:</string>
  <string name="banner_adapter_null_error">Adapter is NULL!</string>
  <string name="beauty_beauty_clear">Clear</string>
  <string name="beauty_beauty_sharp">Sharp</string>
  <string name="beauty_beauty_smooth">Smooth</string>
  <string name="beauty_beauty_white">White</string>
  <string name="beauty_download_fail">Download failed，please retry</string>
  <string name="beauty_downloading">Downloading</string>
  <string name="beauty_filter_10649375">Natural</string>
  <string name="beauty_filter_10649377">Fair</string>
  <string name="beauty_filter_13781776">Rugged</string>
  <string name="beauty_filter_26_po4">Dark</string>
  <string name="beauty_filter_37_l5">Clear</string>
  <string name="beauty_filter_45035902">Cool</string>
  <string name="beauty_filter_52_4005">Brown</string>
  <string name="beauty_filter_54_4007">Chestnut</string>
  <string name="beauty_filter_69_4022">Gold</string>
  <string name="beauty_filter_9125909">Metal</string>
  <string name="beauty_intensity">Effect</string>
  <string name="beauty_none">None</string>
  <string name="beauty_quality_contrast">Contrast</string>
  <string name="beauty_quality_hue">Hue</string>
  <string name="beauty_quality_light">Light</string>
  <string name="beauty_quality_saturation">Saturation</string>
  <string name="beauty_quality_temperature">Temperature</string>
  <string name="beauty_reshape_eye">Eyes</string>
  <string name="beauty_reshape_overall">Face</string>
  <string name="beauty_sticker_aixinpiaoluo">Hearts</string>
  <string name="beauty_sticker_chaodatou">Bighead</string>
  <string name="beauty_sticker_duochongyingfenshen">Clone</string>
  <string name="beauty_sticker_heimaoyanjing">Glasses</string>
  <string name="beauty_sticker_jianyabianmu">Collie</string>
  <string name="beauty_sticker_jianyaxiaolang">Wolf</string>
  <string name="beauty_sticker_pomoliefeng">Ink</string>
  <string name="beauty_sticker_qingsongxiaoxiong">Bear</string>
  <string name="beauty_sticker_shengqijianyamao">Angcat</string>
  <string name="beauty_sticker_xiaoturiji">Bunny</string>
  <string name="beauty_tab_beauty">Beauty</string>
  <string name="beauty_tab_filter">Filter</string>
  <string name="beauty_tab_quality">Quality</string>
  <string name="beauty_tab_reshape">Reshape</string>
  <string name="beauty_tab_sticker">Sticker</string>
  <string name="beauty_unziping">Loading</string>
  <string name="bottom_sheet_behavior">com.google.android.material.bottomsheet.BottomSheetBehavior</string>
  <string name="bottomsheet_action_expand_halfway">Expand halfway</string>
  <string name="brvah_load_end">No more data</string>
  <string name="brvah_load_failed">load more failed</string>
  <string name="brvah_loading">Loading...</string>
  <string name="character_counter_content_description">Characters entered %1$d of %2$d</string>
  <string name="character_counter_overflowed_content_description">Character limit exceeded %1$d of %2$d</string>
  <string name="character_counter_pattern">%1$d/%2$d</string>
  <string name="chat_cp_tips">Come To My Hoom hnd lstebish A.Couple Aolslionship on Th coupie Mie-</string>
  <string name="chat_notification_official_message">Official</string>
  <string name="chat_private_msg_send_limit_unfollowed">You can only send one text message to him before he follow you</string>
  <string name="chat_rules_txt_blacklist_hint">Messages can only be sent after the user is removed from the blacklist</string>
  <string name="chat_see_more_details">See more details</string>
  <string name="chat_send_id_card_title">ID Card Gift</string>
  <string name="chat_text_copy_success">Copy sucess</string>
  <string name="chat_text_delete_success">Delete sucess</string>
  <string name="chat_text_private_msg_one_text_allowed">Only one text message allowed</string>
  <string name="chip_text">Chip text</string>
  <string name="choose_date_to">to</string>
  <string name="choose_gif_max_size_is_5mb">Please select a GIF image smaller than 5MB</string>
  <string name="choose_two_date_max_12_month">The maximum duration you can choose is 12 months</string>
  <string name="choose_two_date_max_90_day">The maximum duration you can choose is 90 days</string>
  <string name="choose_two_date_min_1_day">The minimum duration you can choose is 1 day</string>
  <string name="choose_two_date_min_1_month">The minimum duration you can choose is 1 month</string>
  <string name="clear_text_end_icon_content_description">Clear text</string>
  <string name="com.google.firebase.crashlytics.mapping_file_id">a61bd4eafc5b4a6593b379eb9d2d83a1</string>
  <string name="com_facebook_device_auth_instructions">Visit &lt;b&gt;facebook.com/device&lt;/b&gt; and enter the code shown above.</string>
  <string name="com_facebook_image_download_unknown_error">Unexpected error while downloading an image.</string>
  <string name="com_facebook_internet_permission_error_message">WebView login requires INTERNET permission</string>
  <string name="com_facebook_internet_permission_error_title">AndroidManifest Error</string>
  <string name="com_facebook_like_button_liked">Liked</string>
  <string name="com_facebook_like_button_not_liked">Like</string>
  <string name="com_facebook_loading">Loading…</string>
  <string name="com_facebook_loginview_cancel_action">Cancel</string>
  <string name="com_facebook_loginview_log_in_button">Log in</string>
  <string name="com_facebook_loginview_log_in_button_continue">Continue with Facebook</string>
  <string name="com_facebook_loginview_log_in_button_long">Log in with Facebook</string>
  <string name="com_facebook_loginview_log_out_action">Log out</string>
  <string name="com_facebook_loginview_log_out_button">Log out</string>
  <string name="com_facebook_loginview_logged_in_as">Logged in as: %1$s</string>
  <string name="com_facebook_loginview_logged_in_using_facebook">Logged in using Facebook</string>
  <string name="com_facebook_send_button_text">Send</string>
  <string name="com_facebook_share_button_text">Share</string>
  <string name="com_facebook_smart_device_instructions">To connect your account, open the Facebook app on your mobile device and check for notifications.</string>
  <string name="com_facebook_smart_device_instructions_or">- OR -</string>
  <string name="com_facebook_smart_login_confirmation_cancel">Not you?</string>
  <string name="com_facebook_smart_login_confirmation_continue_as">Continue as %1$s</string>
  <string name="com_facebook_smart_login_confirmation_title">Confirm Login</string>
  <string name="com_facebook_tooltip_default">You're in control - choose what info you want to share with apps.</string>
  <string name="common_google_play_services_enable_button">Enable</string>
  <string name="common_google_play_services_enable_text">%1$s won't work unless you enable Google Play services.</string>
  <string name="common_google_play_services_enable_title">Enable Google Play services</string>
  <string name="common_google_play_services_install_button">Install</string>
  <string name="common_google_play_services_install_text">%1$s won't run without Google Play services, which are missing from your device.</string>
  <string name="common_google_play_services_install_title">Get Google Play services</string>
  <string name="common_google_play_services_notification_channel_name">Google Play services availability</string>
  <string name="common_google_play_services_notification_ticker">Google Play services error</string>
  <string name="common_google_play_services_unknown_issue">%1$s is having trouble with Google Play services. Please try again.</string>
  <string name="common_google_play_services_unsupported_text">%1$s won't run without Google Play services, which are not supported by your device.</string>
  <string name="common_google_play_services_update_button">Update</string>
  <string name="common_google_play_services_update_text">%1$s won't run unless you update Google Play services.</string>
  <string name="common_google_play_services_update_title">Update Google Play services</string>
  <string name="common_google_play_services_updating_text">%1$s won't run without Google Play services, which are currently updating.</string>
  <string name="common_google_play_services_wear_update_text">New version of Google Play services needed. It will update itself shortly.</string>
  <string name="common_open_on_phone">Open on phone</string>
  <string name="common_signin_button_text">Sign in</string>
  <string name="common_signin_button_text_long">Sign in with Google</string>
  <string name="county_name_abw">Aruba</string>
  <string name="county_name_afg">Afghanistan</string>
  <string name="county_name_ago">Angola</string>
  <string name="county_name_aia">Anguilla</string>
  <string name="county_name_ala">Aland Islands</string>
  <string name="county_name_alb">Albania</string>
  <string name="county_name_and">Andorra</string>
  <string name="county_name_are">United Arab Emirates</string>
  <string name="county_name_arg">Argentina</string>
  <string name="county_name_arm">Armenia</string>
  <string name="county_name_asm">American Samoa</string>
  <string name="county_name_ata">Antarctica</string>
  <string name="county_name_atf">French Southern Territories</string>
  <string name="county_name_atg">Antigua And Barbuda</string>
  <string name="county_name_aus">Australia</string>
  <string name="county_name_aut">Austria</string>
  <string name="county_name_aze">Azerbaijan</string>
  <string name="county_name_bdi">Burundi</string>
  <string name="county_name_bel">Belgium</string>
  <string name="county_name_ben">Benin</string>
  <string name="county_name_bes">Bonaire, Sint Eustatius and Saba</string>
  <string name="county_name_bfa">Burkina Faso</string>
  <string name="county_name_bgd">Bangladesh</string>
  <string name="county_name_bgr">Bulgaria</string>
  <string name="county_name_bhr">Bahrain</string>
  <string name="county_name_bhs">The Bahamas</string>
  <string name="county_name_bih">Bosnia and Herzegovina</string>
  <string name="county_name_blm">Saint-Barthelemy</string>
  <string name="county_name_blr">Belarus</string>
  <string name="county_name_blz">Belize</string>
  <string name="county_name_bmu">Bermuda</string>
  <string name="county_name_bol">Bolivia</string>
  <string name="county_name_bra">Brazil</string>
  <string name="county_name_brb">Barbados</string>
  <string name="county_name_brn">Brunei</string>
  <string name="county_name_btn">Bhutan</string>
  <string name="county_name_bvt">Bouvet Island</string>
  <string name="county_name_bwa">Botswana</string>
  <string name="county_name_caf">Central African Republic</string>
  <string name="county_name_can">Canada</string>
  <string name="county_name_cck">Cocos (Keeling) Islands</string>
  <string name="county_name_che">Switzerland</string>
  <string name="county_name_chl">Chile</string>
  <string name="county_name_chn">China</string>
  <string name="county_name_civ">Cote D'Ivoire (Ivory Coast)</string>
  <string name="county_name_cmr">Cameroon</string>
  <string name="county_name_cod">Democratic Republic of the Congo</string>
  <string name="county_name_cog">Congo</string>
  <string name="county_name_cok">Cook Islands</string>
  <string name="county_name_col">Colombia</string>
  <string name="county_name_com">Comoros</string>
  <string name="county_name_cpv">Cape Verde</string>
  <string name="county_name_cri">Costa Rica</string>
  <string name="county_name_cub">Cuba</string>
  <string name="county_name_cuw">Curaçao</string>
  <string name="county_name_cxr">Christmas Island</string>
  <string name="county_name_cym">Cayman Islands</string>
  <string name="county_name_cyp">Cyprus</string>
  <string name="county_name_cze">Czech Republic</string>
  <string name="county_name_deu">Germany</string>
  <string name="county_name_dji">Djibouti</string>
  <string name="county_name_dma">Dominica</string>
  <string name="county_name_dnk">Denmark</string>
  <string name="county_name_dom">Dominican Republic</string>
  <string name="county_name_dza">Algeria</string>
  <string name="county_name_ecu">Ecuador</string>
  <string name="county_name_egy">Egypt</string>
  <string name="county_name_eri">Eritrea</string>
  <string name="county_name_esh">Western Sahara</string>
  <string name="county_name_esp">Spain</string>
  <string name="county_name_est">Estonia</string>
  <string name="county_name_eth">Ethiopia</string>
  <string name="county_name_fin">Finland</string>
  <string name="county_name_fji">Fiji Islands</string>
  <string name="county_name_flk">Falkland Islands</string>
  <string name="county_name_fra">France</string>
  <string name="county_name_fro">Faroe Islands</string>
  <string name="county_name_fsm">Micronesia</string>
  <string name="county_name_gab">Gabon</string>
  <string name="county_name_gbr">United Kingdom</string>
  <string name="county_name_geo">Georgia</string>
  <string name="county_name_ggy">Guernsey and Alderney</string>
  <string name="county_name_gha">Ghana</string>
  <string name="county_name_gib">Gibraltar</string>
  <string name="county_name_gin">Guinea</string>
  <string name="county_name_glp">Guadeloupe</string>
  <string name="county_name_gmb">Gambia The</string>
  <string name="county_name_gnb">Guinea-Bissau</string>
  <string name="county_name_gnq">Equatorial Guinea</string>
  <string name="county_name_grc">Greece</string>
  <string name="county_name_grd">Grenada</string>
  <string name="county_name_grl">Greenland</string>
  <string name="county_name_gtm">Guatemala</string>
  <string name="county_name_guf">French Guiana</string>
  <string name="county_name_gum">Guam</string>
  <string name="county_name_guy">Guyana</string>
  <string name="county_name_hkg">Hong Kong S.A.R.</string>
  <string name="county_name_hmd">Heard Island and McDonald Islands</string>
  <string name="county_name_hnd">Honduras</string>
  <string name="county_name_hrv">Croatia</string>
  <string name="county_name_hti">Haiti</string>
  <string name="county_name_hun">Hungary</string>
  <string name="county_name_idn">Indonesia</string>
  <string name="county_name_imn">Man (Isle of)</string>
  <string name="county_name_ind">India</string>
  <string name="county_name_iot">British Indian Ocean Territory</string>
  <string name="county_name_irl">Ireland</string>
  <string name="county_name_irn">Iran</string>
  <string name="county_name_irq">Iraq</string>
  <string name="county_name_isl">Iceland</string>
  <string name="county_name_isr">Israel</string>
  <string name="county_name_ita">Italy</string>
  <string name="county_name_jam">Jamaica</string>
  <string name="county_name_jey">Jersey</string>
  <string name="county_name_jor">Jordan</string>
  <string name="county_name_jpn">Japan</string>
  <string name="county_name_kaz">Kazakhstan</string>
  <string name="county_name_ken">Kenya</string>
  <string name="county_name_kgz">Kyrgyzstan</string>
  <string name="county_name_khm">Cambodia</string>
  <string name="county_name_kir">Kiribati</string>
  <string name="county_name_kna">Saint Kitts And Nevis</string>
  <string name="county_name_kor">South Korea</string>
  <string name="county_name_kwt">Kuwait</string>
  <string name="county_name_lao">Laos</string>
  <string name="county_name_lbn">Lebanon</string>
  <string name="county_name_lbr">Liberia</string>
  <string name="county_name_lby">Libya</string>
  <string name="county_name_lca">Saint Lucia</string>
  <string name="county_name_lie">Liechtenstein</string>
  <string name="county_name_lka">Sri Lanka</string>
  <string name="county_name_lso">Lesotho</string>
  <string name="county_name_ltu">Lithuania</string>
  <string name="county_name_lux">Luxembourg</string>
  <string name="county_name_lva">Latvia</string>
  <string name="county_name_mac">Macau S.A.R.</string>
  <string name="county_name_maf">Saint-Martin (French part)</string>
  <string name="county_name_mar">Morocco</string>
  <string name="county_name_mco">Monaco</string>
  <string name="county_name_mda">Moldova</string>
  <string name="county_name_mdg">Madagascar</string>
  <string name="county_name_mdv">Maldives</string>
  <string name="county_name_mex">Mexico</string>
  <string name="county_name_mhl">Marshall Islands</string>
  <string name="county_name_mkd">Macedonia</string>
  <string name="county_name_mli">Mali</string>
  <string name="county_name_mlt">Malta</string>
  <string name="county_name_mmr">Myanmar</string>
  <string name="county_name_mne">Montenegro</string>
  <string name="county_name_mng">Mongolia</string>
  <string name="county_name_mnp">Northern Mariana Islands</string>
  <string name="county_name_moz">Mozambique</string>
  <string name="county_name_mrt">Mauritania</string>
  <string name="county_name_msr">Montserrat</string>
  <string name="county_name_mtq">Martinique</string>
  <string name="county_name_mus">Mauritius</string>
  <string name="county_name_mwi">Malawi</string>
  <string name="county_name_mys">Malaysia</string>
  <string name="county_name_myt">Mayotte</string>
  <string name="county_name_nam">Namibia</string>
  <string name="county_name_ncl">New Caledonia</string>
  <string name="county_name_ner">Niger</string>
  <string name="county_name_nfk">Norfolk Island</string>
  <string name="county_name_nga">Nigeria</string>
  <string name="county_name_nic">Nicaragua</string>
  <string name="county_name_niu">Niue</string>
  <string name="county_name_nld">Netherlands</string>
  <string name="county_name_nor">Norway</string>
  <string name="county_name_npl">Nepal</string>
  <string name="county_name_nru">Nauru</string>
  <string name="county_name_nzl">New Zealand</string>
  <string name="county_name_omn">Oman</string>
  <string name="county_name_pak">Pakistan</string>
  <string name="county_name_pan">Panama</string>
  <string name="county_name_pcn">Pitcairn Island</string>
  <string name="county_name_per">Peru</string>
  <string name="county_name_phl">Philippines</string>
  <string name="county_name_plw">Palau</string>
  <string name="county_name_png">Papua new Guinea</string>
  <string name="county_name_pol">Poland</string>
  <string name="county_name_pri">Puerto Rico</string>
  <string name="county_name_prk">North Korea</string>
  <string name="county_name_prt">Portugal</string>
  <string name="county_name_pry">Paraguay</string>
  <string name="county_name_pse">Palestinian Territory Occupied</string>
  <string name="county_name_pyf">French Polynesia</string>
  <string name="county_name_qat">Qatar</string>
  <string name="county_name_reu">Reunion</string>
  <string name="county_name_rou">Romania</string>
  <string name="county_name_rus">Russia</string>
  <string name="county_name_rwa">Rwanda</string>
  <string name="county_name_sau">Saudi Arabia</string>
  <string name="county_name_sdn">Sudan</string>
  <string name="county_name_sen">Senegal</string>
  <string name="county_name_sgp">Singapore</string>
  <string name="county_name_sgs">South Georgia</string>
  <string name="county_name_shn">Saint Helena</string>
  <string name="county_name_sjm">Svalbard And Jan Mayen Islands</string>
  <string name="county_name_slb">Solomon Islands</string>
  <string name="county_name_sle">Sierra Leone</string>
  <string name="county_name_slv">El Salvador</string>
  <string name="county_name_smr">San Marino</string>
  <string name="county_name_som">Somalia</string>
  <string name="county_name_spm">Saint Pierre and Miquelon</string>
  <string name="county_name_srb">Serbia</string>
  <string name="county_name_ssd">South Sudan</string>
  <string name="county_name_stp">Sao Tome and Principe</string>
  <string name="county_name_sur">Suriname</string>
  <string nam
```

## res/menu/ucrop_menu_activity.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<menu xmlns:android="http://schemas.android.com/apk/res/android" xmlns:app="http://schemas.android.com/apk/res-auto">
  <item
      android:id="@id/menu_crop"
      android:icon="@res/0x7f08056a"
      android:title="@string/ucrop_menu_crop"
      app:showAsAction="ifRoom" />
  <item
      android:id="@id/menu_loader"
      android:icon="@drawable/ucrop_vector_loader_animated"
      android:enabled="false"
      android:title=""
      app:showAsAction="ifRoom" />
</menu>
```

## res/layout/abc_action_bar_title_item.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    style="@style/RtlOverlay.Widget.AppCompat.ActionBar.TitleItem"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:orientation="vertical">
  <TextView
      android:id="@id/action_bar_title"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:ellipsize="end"
      android:singleLine="true" />
  <TextView
      android:id="@id/action_bar_subtitle"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:ellipsize="end"
      android:visibility="gone"
      android:layout_marginTop="@dimen/abc_action_bar_subtitle_top_margin_material"
      android:singleLine="true" />
</LinearLayout>
```

## res/layout/abc_action_bar_up_container.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="wrap_content"
    android:layout_height="match_parent"
    android:enabled="false"
    android:gravity="center_vertical"
    android:background="?attr/actionBarItemBackground" />
```

## res/layout/abc_action_menu_item_layout.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.appcompat.view.menu.ActionMenuItemView
    xmlns:android="http://schemas.android.com/apk/res/android"
    style="?attr/actionButtonStyle"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:textAppearance="?attr/actionMenuTextAppearance"
    android:textColor="?attr/actionMenuTextColor"
    android:gravity="center"
    android:layout_gravity="center"
    android:paddingLeft="8dp"
    android:paddingTop="4dp"
    android:paddingRight="8dp"
    android:paddingBottom="4dp"
    android:focusable="true" />
```

## res/layout/abc_action_menu_layout.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.appcompat.widget.ActionMenuView
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:gravity="center_vertical"
    app:divider="?attr/actionBarDivider"
    app:dividerPadding="12dp" />
```

## res/layout/abc_action_mode_bar.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.appcompat.widget.ActionBarContextView
    xmlns:android="http://schemas.android.com/apk/res/android"
    style="?attr/actionModeStyle"
    android:theme="?attr/actionModeTheme"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:visibility="gone" />
```

## res/layout/abc_action_mode_close_item_material.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<ImageView
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:id="@id/action_mode_close_button"
    style="?attr/actionModeCloseButtonStyle"
    android:layout_width="wrap_content"
    android:layout_height="match_parent"
    android:paddingLeft="12dp"
    android:focusable="true"
    android:clickable="true"
    android:layout_marginRight="16dp"
    android:contentDescription="?attr/actionModeCloseContentDescription"
    android:paddingStart="12dp"
    android:layout_marginEnd="16dp"
    app:srcCompat="?attr/actionModeCloseDrawable" />
```

## res/layout/abc_activity_chooser_view.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<view
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@id/activity_chooser_view_content"
    style="?attr/activityChooserViewStyle"
    android:layout_width="wrap_content"
    android:layout_height="match_parent"
    android:layout_gravity="center"
    class="androidx.appcompat.widget.ActivityChooserView$InnerLayout">
  <FrameLayout
      android:id="@id/expand_activities_button"
      android:layout_width="wrap_content"
      android:layout_height="match_parent"
      android:layout_gravity="center"
      android:background="?attr/actionBarItemBackground"
      android:paddingLeft="12dp"
      android:paddingTop="2dp"
      android:paddingRight="12dp"
      android:paddingBottom="2dp"
      android:focusable="true"
      android:addStatesFromChildren="true">
    <ImageView
        android:id="@id/image"
        android:layout_width="32dp"
        android:layout_height="32dp"
        android:layout_gravity="center"
        android:scaleType="fitCenter"
        android:adjustViewBounds="true" />
  </FrameLayout>
  <FrameLayout
      android:id="@id/default_activity_button"
      android:layout_width="wrap_content"
      android:layout_height="match_parent"
      android:layout_gravity="center"
      android:background="?attr/actionBarItemBackground"
      android:paddingLeft="12dp"
      android:paddingTop="2dp"
      android:paddingRight="12dp"
      android:paddingBottom="2dp"
      android:focusable="true"
      android:addStatesFromChildren="true">
    <ImageView
        android:id="@id/image"
        android:layout_width="32dp"
        android:layout_height="32dp"
        android:layout_gravity="center"
        android:scaleType="fitCenter"
        android:adjustViewBounds="true" />
  </FrameLayout>
</view>
```

## res/layout/abc_activity_chooser_view_list_item.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@id/list_item"
    android:layout_width="match_parent"
    android:layout_height="?attr/dropdownListPreferredItemHeight"
    android:orientation="vertical"
    android:background="?attr/selectableItemBackground"
    android:paddingLeft="16dp"
    android:paddingRight="16dp"
    android:minWidth="196dp">
  <LinearLayout
      android:layout_width="wrap_content"
      android:layout_height="match_parent"
      android:duplicateParentState="true">
    <ImageView
        android:id="@id/icon"
        android:layout_width="32dp"
        android:layout_height="32dp"
        android:layout_gravity="center_vertical"
        android:duplicateParentState="true"
        android:layout_marginRight="8dp" />
    <TextView
        android:id="@id/title"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textAppearance="?attr/textAppearanceLargePopupMenu"
        android:ellipsize="marquee"
        android:layout_gravity="center_vertical"
        android:fadingEdge="0x1000"
        android:duplicateParentState="true"
        android:singleLine="true" />
  </LinearLayout>
</LinearLayout>
```

## res/layout/abc_alert_dialog_button_bar_material.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<ScrollView
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@id/buttonPanel"
    style="?attr/buttonBarStyle"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:fillViewport="true"
    android:scrollIndicators="0x3">
  <androidx.appcompat.widget.ButtonBarLayout
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:gravity="bottom"
      android:orientation="horizontal"
      android:paddingLeft="12dp"
      android:paddingTop="4dp"
      android:paddingRight="12dp"
      android:paddingBottom="4dp"
      android:layoutDirection="3">
    <Button
        android:id="@android:id/button3"
        style="?attr/buttonBarNeutralButtonStyle"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content" />
    <android.widget.Space
        android:id="@id/spacer"
        android:layout_width="0dp"
        android:layout_height="0dp"
        android:visibility="invisible"
        android:layout_weight="1" />
    <Button
        android:id="@android:id/button2"
        style="?attr/buttonBarNegativeButtonStyle"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content" />
    <Button
        android:id="@android:id/button1"
        style="?attr/buttonBarPositiveButtonStyle"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content" />
  </androidx.appcompat.widget.ButtonBarLayout>
</ScrollView>
```

## res/layout/abc_alert_dialog_material.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.appcompat.widget.AlertDialogLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@id/parentPanel"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:gravity="start|top"
    android:orientation="vertical">
  <include layout="@layout/abc_alert_dialog_title_material" />
  <FrameLayout
      android:id="@id/contentPanel"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:minHeight="48dp">
    <View
        android:id="@id/scrollIndicatorUp"
        android:layout_width="match_parent"
        android:layout_height="1dp"
        android:layout_gravity="top"
        android:background="?attr/colorControlHighlight"
        android:visibility="gone" />
    <androidx.core.widget.NestedScrollView
        android:id="@id/scrollView"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:clipToPadding="false">
      <LinearLayout
          android:layout_width="match_parent"
          android:layout_height="wrap_content"
          android:orientation="vertical">
        <android.widget.Space
            android:id="@id/textSpacerNoTitle"
            android:layout_width="match_parent"
            android:layout_height="@dimen/abc_dialog_padding_top_material"
            android:visibility="gone" />
        <TextView
            android:id="@android:id/message"
            style="@style/TextAppearance.AppCompat.Subhead"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:paddingLeft="?attr/dialogPreferredPadding"
            android:paddingRight="?attr/dialogPreferredPadding" />
        <android.widget.Space
            android:id="@id/textSpacerNoButtons"
            android:layout_width="match_parent"
            android:layout_height="@dimen/abc_dialog_padding_top_material"
            android:visibility="gone" />
      </LinearLayout>
    </androidx.core.widget.NestedScrollView>
    <View
        android:id="@id/scrollIndicatorDown"
        android:layout_width="match_parent"
        android:layout_height="1dp"
        android:layout_gravity="bottom"
        android:background="?attr/colorControlHighlight"
        android:visibility="gone" />
  </FrameLayout>
  <FrameLayout
      android:id="@id/customPanel"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:minHeight="48dp">
    <FrameLayout
        android:id="@id/custom"
        android:layout_width="match_parent"
        android:layout_height="wrap_content" />
  </FrameLayout>
  <include
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      layout="@layout/abc_alert_dialog_button_bar_material" />
</androidx.appcompat.widget.AlertDialogLayout>
```

## res/layout/abc_alert_dialog_title_material.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@id/topPanel"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:orientation="vertical">
  <LinearLayout
      android:id="@id/title_template"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:gravity="start|center_vertical"
      android:orientation="horizontal"
      android:paddingLeft="?attr/dialogPreferredPadding"
      android:paddingTop="@dimen/abc_dialog_padding_top_material"
      android:paddingRight="?attr/dialogPreferredPadding">
    <ImageView
        android:id="@android:id/icon"
        android:layout_width="32dp"
        android:layout_height="32dp"
        android:layout_marginRight="8dp"
        android:src="@null"
        android:scaleType="fitCenter"
        android:layout_marginEnd="8dp" />
    <androidx.appcompat.widget.DialogTitle
        android:id="@id/alertTitle"
        style="?android:attr/windowTitleStyle"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:ellipsize="end"
        android:layout_gravity="start"
        android:singleLine="true"
        android:textAlignment="viewStart" />
  </LinearLayout>
  <android.widget.Space
      android:id="@id/titleDividerNoCustom"
      android:layout_width="match_parent"
      android:layout_height="@dimen/abc_dialog_title_divider_material"
      android:visibility="gone" />
</LinearLayout>
```

## res/layout/abc_cascading_menu_item_layout.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.appcompat.view.menu.ListMenuItemView
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:orientation="vertical"
    android:minWidth="196dp">
  <ImageView
      android:id="@id/group_divider"
      android:layout_width="match_parent"
      android:layout_height="1dp"
      android:background="@drawable/abc_list_divider_material"
      android:layout_marginTop="4dp"
      android:layout_marginBottom="4dp" />
  <LinearLayout
      android:id="@id/content"
      style="@style/RtlOverlay.Widget.AppCompat.PopupMenuItem"
      android:layout_width="match_parent"
      android:layout_height="?attr/dropdownListPreferredItemHeight"
      android:duplicateParentState="true">
    <TextView
        android:id="@id/title"
        style="@style/RtlOverlay.Widget.AppCompat.PopupMenuItem.Title"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textAppearance="?attr/textAppearanceLargePopupMenu"
        android:layout_gravity="center_vertical"
        android:duplicateParentState="true"
        android:singleLine="true" />
    <Space
        android:layout_width="0dp"
        android:layout_height="1dp"
        android:layout_weight="1" />
    <TextView
        android:id="@id/shortcut"
        style="@style/RtlOverlay.Widget.AppCompat.PopupMenuItem.Shortcut"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textAppearance="?attr/textAppearanceSmallPopupMenu"
        android:layout_gravity="center_vertical"
        android:duplicateParentState="true"
        android:singleLine="true" />
    <ImageView
        android:id="@id/submenuarrow"
        style="@style/RtlOverlay.Widget.AppCompat.PopupMenuItem.SubmenuArrow"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_gravity="center"
        android:visibility="gone"
        android:scaleType="center" />
  </LinearLayout>
</androidx.appcompat.view.menu.ListMenuItemView>
```

## res/layout/abc_dialog_title_material.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.appcompat.widget.FitWindowsLinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:fitsSystemWindows="true">
  <TextView
      android:id="@id/title"
      style="?android:attr/windowTitleStyle"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:ellipsize="end"
      android:layout_gravity="start"
      android:paddingLeft="?attr/dialogPreferredPadding"
      android:paddingTop="@dimen/abc_dialog_padding_top_material"
      android:paddingRight="?attr/dialogPreferredPadding"
      android:singleLine="true"
      android:textAlignment="viewStart" />
  <include
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:layout_weight="1"
      layout="@layout/abc_screen_content_include" />
</androidx.appcompat.widget.FitWindowsLinearLayout>
```

## res/layout/abc_expanded_menu_layout.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.appcompat.view.menu.ExpandedMenuView
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@id/expanded_menu"
    android:layout_width="?attr/panelMenuListWidth"
    android:layout_height="wrap_content" />
```

## res/layout/abc_list_menu_item_checkbox.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<CheckBox
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@id/checkbox"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:layout_gravity="center_vertical"
    android:focusable="false"
    android:clickable="false"
    android:duplicateParentState="true" />
```

## res/layout/abc_list_menu_item_icon.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<ImageView
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@id/icon"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:layout_gravity="center_vertical"
    android:duplicateParentState="true"
    android:layout_marginLeft="8dp"
    android:layout_marginTop="8dp"
    android:layout_marginRight="-8dp"
    android:layout_marginBottom="8dp"
    android:scaleType="centerInside"
    android:layout_marginStart="8dp"
    android:layout_marginEnd="-8dp" />
```

## res/layout/abc_list_menu_item_layout.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.appcompat.view.menu.ListMenuItemView
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="?attr/listPreferredItemHeightSmall">
  <RelativeLayout
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:layout_gravity="center_vertical"
      android:duplicateParentState="true"
      android:layout_marginLeft="?attr/listPreferredItemPaddingLeft"
      android:layout_marginRight="?attr/listPreferredItemPaddingRight"
      android:layout_weight="1">
    <TextView
        android:id="@id/title"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:textAppearance="?attr/textAppearanceListItemSmall"
        android:ellipsize="marquee"
        android:fadingEdge="0x1000"
        android:duplicateParentState="true"
        android:singleLine="true"
        android:layout_alignParentLeft="true"
        android:layout_alignParentTop="true" />
    <TextView
        android:id="@id/shortcut"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textAppearance="?android:attr/textAppearanceSmall"
        android:duplicateParentState="true"
        android:singleLine="true"
        android:layout_below="@id/title"
        android:layout_alignParentLeft="true" />
  </RelativeLayout>
</androidx.appcompat.view.menu.ListMenuItemView>
```

## res/layout/abc_list_menu_item_radio.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<RadioButton
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@id/radio"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:layout_gravity="center_vertical"
    android:focusable="false"
    android:clickable="false"
    android:duplicateParentState="true" />
```

## res/layout/abc_popup_menu_header_item_layout.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<FrameLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="?attr/dropdownListPreferredItemHeight"
    android:paddingLeft="16dp"
    android:paddingRight="16dp"
    android:minWidth="196dp">
  <TextView
      android:id="@android:id/title"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:textAppearance="?attr/textAppearancePopupMenuHeader"
      android:ellipsize="marquee"
      android:layout_gravity="center_vertical"
      android:fadingEdge="0x1000"
      android:singleLine="true"
      android:textAlignment="viewStart" />
</FrameLayout>
```

## res/layout/abc_popup_menu_item_layout.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.appcompat.view.menu.ListMenuItemView
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:orientation="vertical"
    android:minWidth="196dp">
  <ImageView
      android:id="@id/group_divider"
      android:layout_width="match_parent"
      android:layout_height="1dp"
      android:background="@drawable/abc_list_divider_material"
      android:layout_marginTop="4dp"
      android:layout_marginBottom="4dp" />
  <LinearLayout
      android:id="@id/content"
      style="@style/RtlOverlay.Widget.AppCompat.PopupMenuItem"
      android:layout_width="match_parent"
      android:layout_height="?attr/dropdownListPreferredItemHeight"
      android:duplicateParentState="true">
    <RelativeLayout
        style="@style/RtlOverlay.Widget.AppCompat.PopupMenuItem.InternalGroup"
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:layout_gravity="center_vertical"
        android:duplicateParentState="true"
        android:layout_weight="1">
      <TextView
          android:id="@id/title"
          style="@style/RtlOverlay.Widget.AppCompat.PopupMenuItem.Text"
          android:layout_width="match_parent"
          android:layout_height="wrap_content"
          android:textAppearance="?attr/textAppearanceLargePopupMenu"
          android:ellipsize="marquee"
          android:fadingEdge="0x1000"
          android:duplicateParentState="true"
          android:singleLine="true"
          android:layout_alignParentTop="true" />
      <TextView
          android:id="@id/shortcut"
          style="@style/RtlOverlay.Widget.AppCompat.PopupMenuItem.Text"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textAppearance="?attr/textAppearanceSmallPopupMenu"
          android:duplicateParentState="true"
          android:singleLine="true"
          android:layout_below="@id/title" />
    </RelativeLayout>
    <ImageView
        android:id="@id/submenuarrow"
        style="@style/RtlOverlay.Widget.AppCompat.PopupMenuItem.SubmenuArrow"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_gravity="center"
        android:visibility="gone"
        android:scaleType="center" />
  </LinearLayout>
</androidx.appcompat.view.menu.ListMenuItemView>
```

## res/layout/abc_screen_content_include.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<merge xmlns:android="http://schemas.android.com/apk/res/android">
  <androidx.appcompat.widget.ContentFrameLayout
      android:id="@id/action_bar_activity_content"
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:foreground="?android:attr/windowContentOverlay"
      android:foregroundGravity="top|fill_horizontal" />
</merge>
```

## res/layout/abc_screen_simple.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.appcompat.widget.FitWindowsLinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@id/action_bar_root"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:fitsSystemWindows="true">
  <androidx.appcompat.widget.ViewStubCompat
      android:id="@id/action_mode_bar_stub"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:layout="@layout/abc_action_mode_bar"
      android:inflatedId="@id/action_mode_bar" />
  <include layout="@layout/abc_screen_content_include" />
</androidx.appcompat.widget.FitWindowsLinearLayout>
```

## res/layout/abc_screen_simple_overlay_action_mode.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.appcompat.widget.FitWindowsFrameLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@id/action_bar_root"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:fitsSystemWindows="true">
  <include layout="@layout/abc_screen_content_include" />
  <androidx.appcompat.widget.ViewStubCompat
      android:id="@id/action_mode_bar_stub"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:layout="@layout/abc_action_mode_bar"
      android:inflatedId="@id/action_mode_bar" />
</androidx.appcompat.widget.FitWindowsFrameLayout>
```

## res/layout/abc_screen_toolbar.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.appcompat.widget.ActionBarOverlayLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:id="@id/decor_content_parent"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:fitsSystemWindows="true">
  <include layout="@layout/abc_screen_content_include" />
  <androidx.appcompat.widget.ActionBarContainer
      android:id="@id/action_bar_container"
      style="?attr/actionBarStyle"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:gravity="top"
      android:layout_alignParentTop="true"
      android:touchscreenBlocksFocus="true">
    <androidx.appcompat.widget.Toolbar
        android:id="@id/action_bar"
        style="?attr/toolbarStyle"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        app:navigationContentDescription="@string/abc_action_bar_up_description" />
    <androidx.appcompat.widget.ActionBarContextView
        android:id="@id/action_context_bar"
        style="?attr/actionModeStyle"
        android:theme="?attr/actionModeTheme"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:visibility="gone" />
  </androidx.appcompat.widget.ActionBarContainer>
</androidx.appcompat.widget.ActionBarOverlayLayout>
```

## res/layout/abc_search_dropdown_item_icons_2line.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<RelativeLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    style="@style/RtlOverlay.Widget.AppCompat.Search.DropDown"
    android:layout_width="match_parent"
    android:layout_height="58dp">
  <ImageView
      android:id="@android:id/icon1"
      style="@style/RtlOverlay.Widget.AppCompat.Search.DropDown.Icon1"
      android:layout_width="@dimen/abc_dropdownitem_icon_width"
      android:layout_height="48dp"
      android:visibility="invisible"
      android:scaleType="centerInside"
      android:layout_alignParentTop="true"
      android:layout_alignParentBottom="true" />
  <ImageView
      android:id="@id/edit_query"
      style="@style/RtlOverlay.Widget.AppCompat.Search.DropDown.Query"
      android:layout_width="48dp"
      android:layout_height="48dp"
      android:background="?attr/selectableItemBackground"
      android:visibility="gone"
      android:scaleType="centerInside"
      android:layout_alignParentTop="true"
      android:layout_alignParentBottom="true" />
  <ImageView
      android:id="@android:id/icon2"
      style="@style/RtlOverlay.Widget.AppCompat.Search.DropDown.Icon2"
      android:layout_width="48dp"
      android:layout_height="48dp"
      android:visibility="gone"
      android:scaleType="centerInside"
      android:layout_alignParentTop="true"
      android:layout_alignParentBottom="true"
      android:layout_alignWithParentIfMissing="true" />
  <TextView
      android:id="@android:id/text2"
      style="?android:attr/dropDownItemStyle"
      android:layout_width="match_parent"
      android:layout_height="29dp"
      android:textAppearance="?attr/textAppearanceSearchResultSubtitle"
      android:gravity="top"
      android:paddingBottom="4dp"
      android:visibility="gone"
      android:singleLine="true"
      android:layout_alignParentBottom="true"
      android:layout_alignWithParentIfMissing="true" />
  <TextView
      android:id="@android:id/text1"
      style="?android:attr/dropDownItemStyle"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:textAppearance="?attr/textAppearanceSearchResultTitle"
      android:singleLine="true"
      android:layout_above="@android:id/text2"
      android:layout_centerVertical="true" />
</RelativeLayout>
```

## res/layout/abc_search_view.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@id/search_bar"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="horizontal">
  <TextView
      android:id="@id/search_badge"
      android:layout_width="wrap_content"
      android:layout_height="match_parent"
      android:textAppearance="?android:attr/textAppearanceMedium"
      android:textColor="?android:attr/textColorPrimary"
      android:gravity="center_vertical"
      android:visibility="gone"
      android:layout_marginBottom="2dp"
      android:drawablePadding="0dp" />
  <ImageView
      android:id="@id/search_button"
      style="?attr/actionButtonStyle"
      android:layout_width="wrap_content"
      android:layout_height="match_parent"
      android:layout_gravity="center_vertical"
      android:focusable="true"
      android:contentDescription="@string/abc_searchview_description_search" />
  <LinearLayout
      android:id="@id/search_edit_frame"
      android:layout_width="wrap_content"
      android:layout_height="match_parent"
      android:orientation="horizontal"
      android:layout_marginLeft="8dp"
      android:layout_marginRight="8dp"
      android:layout_weight="1"
      android:layoutDirection="3">
    <ImageView
        android:id="@id/search_mag_icon"
        style="@style/RtlOverlay.Widget.AppCompat.SearchView.MagIcon"
        android:layout_width="@dimen/abc_dropdownitem_icon_width"
        android:layout_height="wrap_content"
        android:layout_gravity="center_vertical"
        android:visibility="gone"
        android:scaleType="centerInside" />
    <LinearLayout
        android:id="@id/search_plate"
        android:layout_width="wrap_content"
        android:layout_height="match_parent"
        android:layout_gravity="center_vertical"
        android:orientation="horizontal"
        android:layout_weight="1">
      <view
          android:id="@id/search_src_text"
          android:layout_width="0dp"
          android:layout_height="36dp"
          android:ellipsize="end"
          android:layout_gravity="center_vertical"
          android:background="@null"
          android:paddingLeft="@dimen/abc_dropdownitem_text_padding_left"
          android:paddingRight="@dimen/abc_dropdownitem_text_padding_right"
          android:singleLine="true"
          android:layout_weight="1"
          android:inputType="text|textAutoComplete|textNoSuggestions"
          android:dropDownAnchor="@id/search_edit_frame"
          android:imeOptions="actionSearch"
          android:dropDownHeight="-2"
          android:dropDownHorizontalOffset="0dp"
          android:dropDownVerticalOffset="0dp"
          class="androidx.appcompat.widget.SearchView$SearchAutoComplete" />
      <ImageView
          android:id="@id/search_close_btn"
          android:layout_width="wrap_content"
          android:layout_height="match_parent"
          android:layout_gravity="center_vertical"
          android:background="?attr/selectableItemBackgroundBorderless"
          android:paddingLeft="8dp"
          android:paddingRight="8dp"
          android:focusable="true"
          android:contentDescription="@string/abc_searchview_description_clear" />
    </LinearLayout>
    <LinearLayout
        android:id="@id/submit_area"
        android:layout_width="wrap_content"
        android:layout_height="match_parent"
        android:orientation="horizontal">
      <ImageView
          android:id="@id/search_go_btn"
          android:layout_width="wrap_content"
          android:layout_height="match_parent"
          android:layout_gravity="center_vertical"
          android:background="?attr/selectableItemBackgroundBorderless"
          android:paddingLeft="16dp"
          android:paddingRight="16dp"
          android:focusable="true"
          android:visibility="gone"
          android:contentDescription="@string/abc_searchview_description_submit" />
      <ImageView
          android:id="@id/search_voice_btn"
          android:layout_width="wrap_content"
          android:layout_height="match_parent"
          android:layout_gravity="center_vertical"
          android:background="?attr/selectableItemBackgroundBorderless"
          android:paddingLeft="16dp"
          android:paddingRight="16dp"
          android:focusable="true"
          android:visibility="gone"
          android:contentDescription="@string/abc_searchview_description_voice" />
    </LinearLayout>
  </LinearLayout>
</LinearLayout>
```

## res/layout/abc_select_dialog_material.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<view
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:id="@id/select_dialog_listview"
    style="@style/Widget.AppCompat.ListView"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:layout_gravity="start"
    android:scrollbars="0x200"
    android:fadingEdge="0x0"
    android:clipToPadding="false"
    android:cacheColorHint="@null"
    android:divider="?attr/listDividerAlertDialog"
    android:overScrollMode="ifContentScrolls"
    android:textAlignment="viewStart"
    app:paddingBottomNoButtons="@dimen/abc_dialog_list_padding_bottom_no_buttons"
    app:paddingTopNoTitle="@dimen/abc_dialog_list_padding_top_no_title"
    class="androidx.appcompat.app.AlertController$RecycleListView" />
```

## res/layout/abc_tooltip.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:orientation="vertical">
  <TextView
      android:id="@id/message"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textAppearance="@style/TextAppearance.AppCompat.Tooltip"
      android:textColor="?attr/tooltipForegroundColor"
      android:ellipsize="end"
      android:background="?attr/tooltipFrameBackground"
      android:paddingLeft="@dimen/tooltip_horizontal_padding"
      android:paddingTop="@dimen/tooltip_vertical_padding"
      android:paddingRight="@dimen/tooltip_horizontal_padding"
      android:paddingBottom="@dimen/tooltip_vertical_padding"
      android:layout_margin="@dimen/tooltip_margin"
      android:maxWidth="256dp"
      android:maxLines="3"
      android:paddingStart="@dimen/tooltip_horizontal_padding"
      android:paddingEnd="@dimen/tooltip_horizontal_padding" />
</LinearLayout>
```

## res/layout/activity_h5_web.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:background="@color/color_white">
  <com.example.common.widget.StatusBarView
      android:id="@id/sbv_title_bar"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      app:layout_constraintTop_toTopOf="parent" />
  <androidx.constraintlayout.widget.ConstraintLayout
      android:id="@id/cl_H5_title"
      android:layout_width="match_parent"
      android:layout_height="44dp"
      android:background="@color/white"
      app:layout_constraintTop_toBottomOf="@id/sbv_title_bar">
    <FrameLayout
        android:id="@id/flTitleBack"
        android:layout_width="48dp"
        android:layout_height="match_parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toTopOf="parent">
      <ImageView
          android:id="@id/imgTitleBack"
          android:layout_width="24dp"
          android:layout_height="24dp"
          android:layout_gravity="center_vertical"
          android:src="@mipmap/icon_back_black"
          android:layout_marginStart="16dp" />
    </FrameLayout>
    <TextView
        android:id="@id/tvTitle"
        android:layout_width="wrap_content"
        android:layout_height="match_parent"
        android:textSize="18dp"
        android:textColor="@color/color_333333"
        android:gravity="center_vertical"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintStart_toStartOf="parent" />
  </androidx.constraintlayout.widget.ConstraintLayout>
  <LinearLayout
      android:layout_width="match_parent"
      android:layout_height="0dp"
      android:orientation="vertical"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintTop_toBottomOf="@id/cl_H5_title">
    <FrameLayout
        android:id="@id/flWebViewH5"
        android:layout_width="match_parent"
        android:layout_height="0dp"
        android:background="@color/color_f2f2f2"
        android:layout_weight="1" />
    <com.example.common.widget.NavigationBarHeightView
        android:id="@id/navigationBar"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:visibility="gone" />
  </LinearLayout>
  <ProgressBar
      android:id="@id/pb_h5"
      style="@style/Widget.AppCompat.ProgressBar.Horizontal"
      android:layout_width="match_parent"
      android:layout_height="@dimen/sw_2dp"
      android:visibility="visible"
      android:max="100"
      android:progressDrawable="@drawable/voice_web_progressbar"
      app:layout_constraintTop_toBottomOf="@id/cl_H5_title" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

## res/layout/activity_pick.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:background="#ffffffff">
  <RelativeLayout android:layout_width="match_parent" android:layout_height="50dp">
    <FrameLayout
        android:id="@id/flTitleBack"
        android:layout_width="wrap_content"
        android:layout_height="match_parent">
      <ImageView
          android:id="@id/ivTitleBack"
          android:layout_width="24dp"
          android:layout_height="24dp"
          android:layout_gravity="center_vertical"
          android:background="@mipmap/icon_back_black"
          android:clickable="false"
          android:layout_marginStart="18dp"
          android:layout_marginEnd="8dp" />
    </FrameLayout>
    <TextView
        android:id="@id/tvTitle"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textColor="#ff19191a"
        android:text="Region"
        android:layout_centerVertical="true"
        android:layout_toEndOf="@id/flTitleBack" />
  </RelativeLayout>
  <LinearLayout
      android:layout_width="match_parent"
      android:layout_height="31dp"
      android:background="@drawable/bg_round_all_line_a7_w1_r155"
      android:visibility="gone"
      android:layout_marginTop="7dp"
      android:layout_marginBottom="7dp"
      android:layout_marginStart="16dp"
      android:layout_marginEnd="16dp">
    <EditText
        android:id="@id/et_search"
        android:layout_width="0dp"
        android:layout_height="match_parent"
        android:textSize="12sp"
        android:textColor="#ff2d2d2d"
        android:background="@null"
        android:hint="Search"
        android:layout_weight="1"
        android:paddingStart="10dp"
        android:paddingEnd="10dp" />
    <ImageButton
        android:layout_width="36dp"
        android:layout_height="25dp"
        android:layout_gravity="center_vertical"
        android:background="@drawable/bg_round_all_a7_r125"
        android:src="@mipmap/icon_pick_search"
        android:layout_marginEnd="3dp" />
  </LinearLayout>
  <RelativeLayout android:layout_width="match_parent" android:layout_height="match_parent">
    <androidx.recyclerview.widget.RecyclerView
        android:id="@id/rv_pick"
        android:layout_width="match_parent"
        android:layout_height="match_parent" />
    <com.sahooz.library.countrypicker.SideBar
        android:id="@id/side"
        android:layout_width="20dp"
        android:layout_height="400dp"
        android:layout_centerVertical="true"
        android:layout_alignParentEnd="true"
        app:letterColor="#ff888888"
        app:letterSize="12sp"
        app:selectColor="#ff33cc33" />
    <TextView
        android:id="@id/tv_letter"
        android:layout_width="60dp"
        android:layout_height="60dp"
        android:textSize="24sp"
        android:textColor="#ffffffff"
        android:gravity="center"
        android:background="#80000000"
        android:visibility="gone"
        android:layout_centerInParent="true" />
  </RelativeLayout>
</LinearLayout>
```

## res/layout/activity_preview_banner_imgage.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:background="@color/white">
  <TextView
      android:id="@id/tv_preview_banner_image_title"
      android:layout_width="match_parent"
      android:layout_height="44dp"
      android:textSize="18dp"
      android:textStyle="bold"
      android:textColor="@color/black"
      android:gravity="center"
      app:layout_constraintTop_toTopOf="parent" />
  <ImageButton
      android:id="@id/ibBack"
      android:layout_width="44dp"
      android:layout_height="44dp"
      android:background="@null"
      android:src="@mipmap/icon_back_black"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <ScrollView
      android:layout_width="match_parent"
      android:layout_height="0dp"
      android:orientation="vertical"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintTop_toBottomOf="@id/tv_preview_banner_image_title">
    <ImageView
        android:id="@id/img_preview_banner_image"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:scaleType="fitXY"
        android:adjustViewBounds="true" />
  </ScrollView>
</androidx.constraintlayout.widget.ConstraintLayout>
```

## res/layout/activity_preview_image.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:background="@color/color_black">
  <com.github.chrisbanes.photoview.PhotoView
      android:id="@id/preview_image"
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:transitionName="shareImg" />
  <ProgressBar
      android:id="@id/progress_bar"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

## res/layout/activity_showroom_list.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<FrameLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@id/fl"
    android:layout_width="match_parent"
    android:layout_height="match_parent">
  <com.scwang.smart.refresh.layout.SmartRefreshLayout
      android:id="@id/mSmartRefreshLayout"
      android:layout_width="match_parent"
      android:layout_height="match_parent">
    <androidx.viewpager2.widget.ViewPager2
        android:id="@id/viewPager"
        android:layout_width="match_parent"
        android:layout_height="match_parent"
        android:orientation="vertical" />
  </com.scwang.smart.refresh.layout.SmartRefreshLayout>
</FrameLayout>
```

## res/layout/activity_showroom_preview.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical">
  <FrameLayout
      android:id="@id/previewFrameLayout"
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <androidx.constraintlayout.widget.ConstraintLayout
      android:id="@id/fill_data"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      android:visibility="visible"
      app:layout_constraintBottom_toTopOf="@id/but_start"
      app:layout_constraintTop_toTopOf="parent">
    <com.example.common.widget.StatusBarView
        android:id="@id/sbv_top_space"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        app:layout_constraintTop_toTopOf="parent" />
    <ImageView
        android:id="@id/close_view"
        android:layout_width="@dimen/sw_54dp"
        android:layout_height="@dimen/sw_54dp"
        android:padding="@dimen/sw_10dp"
        android:src="@mipmap/icon_white_back"
        android:layout_marginStart="@dimen/sw_8dp"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toBottomOf="@id/sbv_top_space" />
    <TextView
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textSize="@dimen/sw_16dp"
        android:textStyle="bold"
        android:textColor="@color/color_white"
        android:text="@string/text_create_room"
        app:layout_constraintBottom_toBottomOf="@id/close_view"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toTopOf="@id/close_view" />
    <com.example.common.widget.RoundImageView
        android:id="@id/iv_debut_picture_add"
        android:layout_width="@dimen/sw_88dp"
        android:layout_height="@dimen/sw_113dp"
        android:layout_margin="@dimen/sw_15dp"
        android:src="@mipmap/icon_picture_add"
        android:scaleType="centerCrop"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toBottomOf="@id/close_view"
        app:round_image_radius="@dimen/sw_8dp" />
    <View
        android:id="@id/coverMask"
        android:layout_width="0dp"
        android:layout_height="0dp"
        android:background="@drawable/bg_sr_round_translate_a30_r8"
        android:visibility="gone"
        app:layout_constraintBottom_toBottomOf="@id/iv_debut_picture_add"
        app:layout_constraintEnd_toEndOf="@id/iv_debut_picture_add"
        app:layout_constraintStart_toStartOf="@id/iv_debut_picture_add"
        app:layout_constraintTop_toTopOf="@id/iv_debut_picture_add" />
    <ImageView
        android:id="@id/iv_replace"
        android:layout_width="@dimen/sw_12dp"
        android:layout_height="@dimen/sw_12dp"
        android:visibility="gone"
        android:src="@mipmap/icon_create_change_cover"
        app:layout_constraintBottom_toTopOf="@id/tv_replace"
        app:layout_constraintEnd_toEndOf="@id/iv_debut_picture_add"
        app:layout_constraintStart_toStartOf="@id/iv_debut_picture_add"
        app:layout_constraintTop_toTopOf="@id/iv_debut_picture_add"
        app:layout_constraintVertical_chainStyle="packed" />
    <TextView
        android:id="@id/tv_replace"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textSize="@dimen/sw_12dp"
        android:textColor="@color/color_white"
        android:visibility="gone"
        android:text="@string/text_replace"
        app:layout_constraintBottom_toBottomOf="@id/iv_debut_picture_add"
        app:layout_constraintEnd_toEndOf="@id/iv_debut_picture_add"
        app:layout_constraintStart_toStartOf="@id/iv_debut_picture_add"
        app:layout_constraintTop_toBottomOf="@id/iv_replace" />
    <TextView
        android:id="@id/tv_room_name"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textSize="@dimen/sw_14dp"
        android:textStyle="bold"
        android:textColor="@color/color_white"
        android:layout_marginTop="@dimen/sw_24dp"
        android:text="@string/text_room_name"
        android:layout_marginStart="@dimen/sw_24dp"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toBottomOf="@id/iv_debut_picture_add" />
    <View
        android:id="@id/bg_room_name"
        android:layout_width="match_parent"
        android:layout_height="@dimen/sw_41dp"
        android:background="@drawable/bg_sr_33000000_r8"
        android:layout_marginLeft="@dimen/sw_18dp"
        android:layout_marginTop="@dimen/sw_12dp"
        android:layout_marginRight="@dimen/sw_18dp"
        android:layout_marginHorizontal="@dimen/sw_18dp"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toBottomOf="@id/tv_room_name" />
    <TextView
        android:id="@id/edit_debut_voice_room_title"
        android:layout_width="@dimen/sw_0dp"
        android:layout_height="@dimen/sw_41dp"
        android:textSize="@dimen/sw_14dp"
        android:textColor="@color/color_80FFFFFF"
        android:ellipsize="end"
        android:gravity="start|center_vertical"
        android:visibility="visible"
        android:text="@string/text_debut_edit_title_hint"
        android:paddingStart="@dimen/sw_12dp"
        app:layout_constraintBottom_toBottomOf="@id/bg_room_name"
        app:layout_constraintEnd_toStartOf="@id/tv_debut_voice_room_title_number"
        app:layout_constraintStart_toStartOf="@id/bg_room_name"
        app:layout_constraintTop_toTopOf="@id/bg_room_name" />
    <TextView
        android:id="@id/tv_debut_voice_room_title_number"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textSize="@dimen/sw_14dp"
        android:textColor="@color/color_white_50"
        android:text="0/30"
        android:layout_marginEnd="@dimen/sw_13dp"
        app:layout_constraintBottom_toBottomOf="@id/bg_room_name"
        app:layout_constraintEnd_toEndOf="@id/bg_room_name"
        app:layout_constraintTop_toTopOf="@id/bg_room_name" />
    <ImageView
        android:id="@id/switch_icon"
        android:layout_width="@dimen/sw_44dp"
        android:layout_height="@dimen/sw_44dp"
        android:layout_marginBottom="@dimen/sw_58dp"
        android:src="@mipmap/icon_sr_switch_preview"
        app:layout_constraintBottom_toBottomOf="parent"
        app:layout_constraintEnd_toStartOf="@id/mirror_icon"
        app:layout_constraintStart_toStartOf="parent" />
    <TextView
        android:layout_width="@dimen/sw_42dp"
        android:layout_height="wrap_content"
        android:textSize="@dimen/sw_10dp"
        android:textColor="@color/color_white"
        android:gravity="center"
        android:layout_marginTop="@dimen/sw_4dp"
        android:text="@string/text_live_switch"
        app:layout_constraintEnd_toEndOf="@id/switch_icon"
        app:layout_constraintStart_toStartOf="@id/switch_icon"
        app:layout_constraintTop_toBottomOf="@id/switch_icon" />
    <ImageView
        android:id="@id/mirror_icon"
        android:layout_width="@dimen/sw_44dp"
        android:layout_height="@dimen/sw_44dp"
        android:src="@mipmap/icon_sr_mirror_preview"
        app:layout_constraintBottom_toBottomOf="@id/switch_icon"
        app:layout_constraintEnd_toStartOf="@id/beauty_icon"
        app:layout_constraintStart_toEndOf="@id/switch_icon"
        app:layout_constraintTop_toTopOf="@id/switch_icon" />
    <TextView
        android:layout_width="@dimen/sw_42dp"
        android:layout_height="wrap_content"
        android:textSize="@dimen/sw_10dp"
        android:textColor="@color/color_white"
        android:gravity="center"
        android:layout_marginTop="@dimen/sw_4dp"
        android:text="@string/text_live_mirror"
        app:layout_constraintEnd_toEndOf="@id/mirror_icon"
        app:layout_constraintStart_toStartOf="@id/mirror_icon"
        app:layout_constraintTop_toBottomOf="@id/mirror_icon" />
    <ImageView
        android:id="@id/beauty_icon"
        android:layout_width="@dimen/sw_44dp"
        android:layout_height="@dimen/sw_44dp"
        android:visibility="gone"
        android:src="@mipmap/icon_sr_beauty_preview"
        app:layout_constraintBottom_toBottomOf="@id/mirror_icon"
        app:layout_constraintEnd_toStartOf="@id/live_connect"
        app:layout_constraintStart_toEndOf="@id/mirror_icon"
        app:layout_constraintTop_toTopOf="@id/mirror_icon" />
    <TextView
        android:layout_width="@dimen/sw_42dp"
        android:layout_height="wrap_content"
        android:textSize="@dimen/sw_10dp"
        android:textColor="@color/color_white"
        android:gravity="center"
        android:visibility="gone"
        android:layout_marginTop="@dimen/sw_4dp"
        android:text="@string/text_live_beauty"
        app:layout_constraintEnd_toEndOf="@id/beauty_icon"
        app:layout_constraintStart_toStartOf="@id/beauty_icon"
        app:layout_constraintTop_toBottomOf="@id/beauty_icon" />
    <ImageView
        android:id="@id/live_connect"
        android:layout_width="@dimen/sw_44dp"
        android:layout_height="@dimen/sw_44dp"
        android:visibility="gone"
        android:src="@mipmap/icon_sr_interaction_preview"
        app:layout_constraintBottom_toBottomOf="@id/beauty_icon"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintStart_toEndOf="@id/beau
```

## res/layout/activity_showroom_setting.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:background="@drawable/bg_sr_theme"
    android:fitsSystemWindows="true">
  <ImageView
      android:id="@id/iv_back"
      android:layout_width="wrap_content"
      android:layout_height="@dimen/sw_44dp"
      android:layout_gravity="start|center_vertical"
      android:paddingLeft="@dimen/sw_10dp"
      android:paddingRight="@dimen/sw_10dp"
      android:src="@mipmap/icon_white_back"
      android:paddingHorizontal="@dimen/sw_10dp"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <TextView
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/sw_16dp"
      android:textColor="@color/color_white"
      android:text="@string/text_room_set_title"
      app:layout_constraintBottom_toBottomOf="@id/iv_back"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="@id/iv_back" />
  <ScrollView
      android:layout_width="match_parent"
      android:layout_height="@dimen/sw_0dp"
      android:scrollbars="0x0"
      android:layout_marginBottom="@dimen/sw_6dp"
      app:layout_constraintBottom_toTopOf="@id/roomBtnRoomSetConfirm"
      app:layout_constraintTop_toBottomOf="@id/iv_back">
    <androidx.constraintlayout.widget.ConstraintLayout
        android:layout_width="match_parent"
        android:layout_height="match_parent"
        android:paddingStart="@dimen/sw_12dp"
        android:paddingEnd="@dimen/sw_12dp">
      <com.example.common.widget.RoundImageView
          android:id="@id/ibDebutPictureAdd"
          android:layout_width="@dimen/sw_88dp"
          android:layout_height="@dimen/sw_113dp"
          android:layout_margin="@dimen/sw_15dp"
          android:src="@mipmap/icon_picture_add"
          android:scaleType="centerCrop"
          app:layout_constraintEnd_toEndOf="parent"
          app:layout_constraintStart_toStartOf="parent"
          app:layout_constraintTop_toTopOf="parent"
          app:round_image_radius="@dimen/sw_8dp" />
      <View
          android:id="@id/bgMask"
          android:layout_width="0dp"
          android:layout_height="0dp"
          android:background="@drawable/bg_sr_round_translate_a30_r8"
          android:visibility="gone"
          app:layout_constraintBottom_toBottomOf="@id/ibDebutPictureAdd"
          app:layout_constraintEnd_toEndOf="@id/ibDebutPictureAdd"
          app:layout_constraintStart_toStartOf="@id/ibDebutPictureAdd"
          app:layout_constraintTop_toTopOf="@id/ibDebutPictureAdd" />
      <ImageView
          android:id="@id/iv_replace"
          android:layout_width="@dimen/sw_12dp"
          android:layout_height="@dimen/sw_12dp"
          android:visibility="gone"
          android:src="@mipmap/icon_create_change_cover"
          app:layout_constraintBottom_toTopOf="@id/tv_replace"
          app:layout_constraintEnd_toEndOf="@id/ibDebutPictureAdd"
          app:layout_constraintStart_toStartOf="@id/ibDebutPictureAdd"
          app:layout_constraintTop_toTopOf="@id/ibDebutPictureAdd"
          app:layout_constraintVertical_chainStyle="packed" />
      <TextView
          android:id="@id/tv_replace"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/sw_12dp"
          android:textColor="@color/color_white"
          android:visibility="gone"
          android:text="@string/showroom_text_replace"
          app:layout_constraintBottom_toBottomOf="@id/ibDebutPictureAdd"
          app:layout_constraintEnd_toEndOf="@id/ibDebutPictureAdd"
          app:layout_constraintStart_toStartOf="@id/ibDebutPictureAdd"
          app:layout_constraintTop_toBottomOf="@id/iv_replace" />
      <androidx.constraintlayout.widget.Group
          android:id="@id/group_replace"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:visibility="gone"
          app:constraint_referenced_ids="iv_replace,tv_replace" />
      <TextView
          android:id="@id/tv_room_name_icon"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/sw_14dp"
          android:textColor="@color/red_e6"
          android:layout_marginTop="@dimen/sw_24dp"
          android:text="*"
          app:layout_constraintStart_toStartOf="parent"
          app:layout_constraintTop_toBottomOf="@id/ibDebutPictureAdd" />
      <TextView
          android:id="@id/tv_room_name"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/sw_14dp"
          android:textColor="@color/color_white"
          android:text="@string/text_room_name"
          app:layout_constraintBottom_toBottomOf="@id/tv_room_name_icon"
          app:layout_constraintStart_toEndOf="@id/tv_room_name_icon"
          app:layout_constraintTop_toTopOf="@id/tv_room_name_icon" />
      <View
          android:id="@id/v_input_room_name"
          android:layout_width="match_parent"
          android:layout_height="@dimen/sw_50dp"
          android:background="@drawable/bg_sr_white_r8_a5"
          android:layout_marginTop="@dimen/sw_8dp"
          app:layout_constraintEnd_toEndOf="parent"
          app:layout_constraintStart_toStartOf="parent"
          app:layout_constraintTop_toBottomOf="@id/tv_room_name" />
      <TextView
          android:id="@id/tv_debut_voice_room_title_number"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/sw_14dp"
          android:textColor="@color/color_white_50"
          android:layout_marginEnd="@dimen/sw_12dp"
          app:layout_constraintBottom_toBottomOf="@id/v_input_room_name"
          app:layout_constraintEnd_toEndOf="@id/v_input_room_name"
          app:layout_constraintTop_toTopOf="@id/v_input_room_name" />
      <TextView
          android:id="@id/editDebutVoiceRoomTitle"
          android:layout_width="@dimen/sw_0dp"
          android:layout_height="@dimen/sw_0dp"
          android:textSize="@dimen/sw_14dp"
          android:textColor="@color/white"
          android:textColorHint="@color/color_white_a30"
          android:ellipsize="end"
          android:gravity="start|center_vertical"
          android:background="@color/transparent"
          android:paddingLeft="@dimen/sw_12dp"
          android:paddingRight="@dimen/sw_12dp"
          android:hint="@string/showroom_text_debut_edit_title_hint"
          android:maxLines="1"
          android:maxLength="30"
          android:paddingHorizontal="@dimen/sw_12dp"
          app:layout_constraintBottom_toBottomOf="@id/v_input_room_name"
          app:layout_constraintEnd_toStartOf="@id/tv_debut_voice_room_title_number"
          app:layout_constraintStart_toStartOf="@id/v_input_room_name"
          app:layout_constraintTop_toTopOf="@id/v_input_room_name" />
      <TextView
          android:id="@id/voice_room_tv_room_set_content"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/sw_14dp"
          android:textColor="@color/color_white"
          android:layout_marginTop="@dimen/sw_20dp"
          android:text="@string/text_notice_content"
          app:layout_constraintStart_toStartOf="parent"
          app:layout_constraintTop_toBottomOf="@id/v_input_room_name" />
      <View
          android:id="@id/v_input_notice_content"
          android:layout_width="match_parent"
          android:layout_height="@dimen/sw_50dp"
          android:background="@drawable/bg_sr_white_r8_a5"
          android:layout_marginTop="@dimen/sw_8dp"
          app:layout_constraintEnd_toEndOf="parent"
          app:layout_constraintStart_toStartOf="parent"
          app:layout_constraintTop_toBottomOf="@id/voice_room_tv_room_set_content" />
      <TextView
          android:id="@id/voice_room_edit_room_set_content"
          android:layout_width="@dimen/sw_0dp"
          android:layout_height="@dimen/sw_0dp"
          android:textSize="@dimen/sw_14dp"
          android:textColor="@color/color_white"
          android:textColorHint="@color/color_white_a30"
          android:ellipsize="end"
          android:gravity="start|center_vertical"
          android:background="@color/transparent"
          android:paddingLeft="@dimen/sw_12dp"
          android:paddingRight="@dimen/sw_12dp"
          android:text=""
          android:hint="@string/text_please_fill_in"
          android:maxLines="1"
          android:maxLength="200"
          android:paddingHorizontal="@dimen/sw_12dp"
          app:layout_constraintBottom_toBottomOf="@id/v_input_notice_content"
          app:layout_constraintEnd_toStartOf="@id/voice_room_tv_room_set_content_count"
          app:layout_constraintStart_toStartOf="@id/v_input_notice_content"
          app:layout_constraintTop_toTopOf="@id/v_input_notice_content" />
      <TextView
          android:id="@id/voice_room_tv_room_set_content_count"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/sw_14dp"
          android:textColor="@color/color_white_50"
          android:text="0/200"
          android:layout_marginEnd="@dimen/sw_12dp"
          app:layout_constraintBottom_toBottomOf="@id/v_input_notice_content"
          app:layout_constraintEnd_toEndOf="@id/v_input_notice_content"
          app:layout_constraintTop_toTopOf="@id/v_input_notice_content" />
      <TextView
          android:id="@id/tvOtherSetting"
          android:layout_width="wrap_content"
          androi
```

## res/layout/activity_showroom_settlement.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:background="@color/color_f2f2f2">
  <com.example.common.widget.StatusBarView
      android:id="@id/sbv_top_space"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      app:layout_constraintTop_toTopOf="parent" />
  <ScrollView
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:scrollbars="0x0"
      android:layout_marginBottom="@dimen/sw_12dp"
      android:layout_weight="1">
    <LinearLayout
        android:layout_width="match_parent"
        android:layout_height="match_parent"
        android:orientation="vertical">
      <ImageView
          android:id="@id/live_end_state"
          android:layout_width="@dimen/sw_60dp"
          android:layout_height="@dimen/sw_60dp"
          android:layout_gravity="center"
          android:layout_marginTop="@dimen/sw_10dp"
          android:src="@mipmap/icon_video_end_settlement_other" />
      <TextView
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/sw_14dp"
          android:textStyle="bold"
          android:textColor="@color/color_black"
          android:layout_gravity="center"
          android:layout_marginTop="@dimen/sw_12dp"
          android:text="@string/text_live_closed" />
      <TextView
          android:id="@id/live_abnormal_tips"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/sw_12dp"
          android:textColor="#ff323232"
          android:layout_gravity="center"
          android:visibility="gone"
          android:layout_marginLeft="@dimen/sw_12dp"
          android:layout_marginTop="@dimen/sw_12dp"
          android:layout_marginRight="@dimen/sw_12dp"
          android:layout_marginHorizontal="@dimen/sw_12dp" />
      <TextView
          android:id="@id/live_time"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/sw_12dp"
          android:textColor="#ff323232"
          android:layout_gravity="center"
          android:layout_marginTop="@dimen/sw_12dp" />
      <fragment
          android:id="@id/fragment_live_data"
          android:name="com.showroom.ui.fragment.settlement.SRRevenueDataFragment"
          android:layout_width="match_parent"
          android:layout_height="@dimen/sw_180dp" />
      <fragment
          android:id="@id/fragmentLinkMic"
          android:name="com.showroom.ui.fragment.settlement.SRLinkMicDataFragment"
          android:layout_width="match_parent"
          android:layout_height="wrap_content" />
      <fragment
          android:id="@id/fragment_live_top"
          android:name="com.showroom.ui.fragment.settlement.SRTop10Fragment"
          android:layout_width="match_parent"
          android:layout_height="@dimen/sw_234dp" />
    </LinearLayout>
  </ScrollView>
  <TextView
      android:id="@id/restart_live"
      android:layout_width="@dimen/sw_296dp"
      android:layout_height="@dimen/sw_56dp"
      android:textSize="@dimen/sw_16dp"
      android:textStyle="bold"
      android:textColor="@color/theme_color"
      android:gravity="center"
      android:layout_gravity="center"
      android:background="@drawable/bg_btn_theme_color_frame"
      android:text="@string/text_restart_live" />
  <TextView
      android:id="@id/room_list"
      android:layout_width="@dimen/sw_296dp"
      android:layout_height="@dimen/sw_56dp"
      android:textSize="@dimen/sw_16dp"
      android:textStyle="bold"
      android:textColor="@color/color_white"
      android:gravity="center"
      android:layout_gravity="center"
      android:background="@drawable/theme_gradient_button"
      android:layout_marginTop="@dimen/sw_12dp"
      android:layout_marginBottom="@dimen/sw_12dp"
      android:text="@string/text_end_settlement_room_list" />
  <com.example.common.widget.NavigationBarHeightView android:layout_width="match_parent" android:layout_height="wrap_content" />
</LinearLayout>
```

## res/layout/activity_sr_admin_set.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:background="#ff1a1f1f"
    android:fitsSystemWindows="true">
  <include android:id="@id/titleBar" layout="@layout/view_merge_base_title" />
  <View
      android:id="@id/vLine"
      android:layout_width="match_parent"
      android:layout_height="1dp"
      android:background="@color/color_white_10"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/titleBar" />
  <net.lucode.hackware.magicindicator.MagicIndicator
      android:id="@id/adminSet"
      android:layout_width="match_parent"
      android:layout_height="44dp"
      app:layout_constraintTop_toBottomOf="@id/vLine" />
  <androidx.viewpager.widget.ViewPager
      android:id="@id/viewpager"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintTop_toBottomOf="@id/adminSet" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

## res/layout/activity_sr_black_list.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:background="#ff1a1f1f"
    android:fitsSystemWindows="true">
  <ImageView
      android:id="@id/ivBack"
      android:layout_width="wrap_content"
      android:layout_height="@dimen/sw_44dp"
      android:layout_gravity="start|center_vertical"
      android:paddingLeft="@dimen/sw_10dp"
      android:paddingRight="@dimen/sw_10dp"
      android:src="@mipmap/icon_white_back"
      android:paddingHorizontal="@dimen/sw_10dp"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <TextView
      android:id="@id/tvBlackList"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/sw_16dp"
      android:textColor="@color/color_white"
      android:text="@string/text_black_list_title"
      app:layout_constraintBottom_toBottomOf="@id/ivBack"
      app:layout_constraintEnd_toStartOf="@id/tvBlackListCount"
      app:layout_constraintHorizontal_chainStyle="packed"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="@id/ivBack" />
  <TextView
      android:id="@id/tvBlackListCount"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/sw_16dp"
      android:textColor="@color/theme_color_level2"
      android:layout_marginStart="@dimen/sw_5dp"
      app:layout_constraintBottom_toBottomOf="@id/ivBack"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toEndOf="@id/tvBlackList"
      app:layout_constraintTop_toTopOf="@id/ivBack" />
  <include
      android:id="@id/viewEmpty"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      app:layout_constraintBottom_toBottomOf="@id/slBlackList"
      app:layout_constraintTop_toTopOf="@id/slBlackList"
      layout="@layout/view_sr_empty" />
  <com.scwang.smart.refresh.layout.SmartRefreshLayout
      android:id="@id/slBlackList"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      android:padding="@dimen/sw_12dp"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintTop_toBottomOf="@id/ivBack">
    <androidx.recyclerview.widget.RecyclerView
        android:id="@id/rvBlackList"
        android:layout_width="match_parent"
        android:layout_height="match_parent" />
  </com.scwang.smart.refresh.layout.SmartRefreshLayout>
</androidx.constraintlayout.widget.ConstraintLayout>
```

## res/layout/activity_voice_room_set_background.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:id="@id/main"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:background="@drawable/theme_bg_voiceroom"
    android:fitsSystemWindows="true">
  <ImageView
      android:id="@id/iv_back"
      android:layout_width="wrap_content"
      android:layout_height="@dimen/sw_44dp"
      android:paddingLeft="@dimen/sw_10dp"
      android:paddingRight="@dimen/sw_10dp"
      android:src="@mipmap/icon_white_back"
      android:paddingHorizontal="@dimen/sw_10dp"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <TextView
      android:id="@id/tv_title"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/sw_16dp"
      android:textColor="@color/color_white"
      android:text="@string/voiceroom_text_customize_background_title"
      app:layout_constraintBottom_toBottomOf="@id/iv_back"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="@id/iv_back" />
  <ScrollView
      android:layout_width="match_parent"
      android:layout_height="0dp"
      android:paddingBottom="@dimen/sw_60dp"
      android:scrollbars="0x0"
      android:clipToPadding="false"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintTop_toBottomOf="@id/iv_back">
    <androidx.constraintlayout.widget.ConstraintLayout
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:paddingStart="@dimen/sw_12dp"
        android:paddingEnd="@dimen/sw_12dp">
      <FrameLayout
          android:id="@id/fl_image_container"
          android:layout_width="@dimen/sw_303dp"
          android:layout_height="@dimen/sw_365dp"
          android:background="@mipmap/bg_agency_online_user"
          android:focusable="true"
          android:clickable="true"
          app:layout_constraintEnd_toEndOf="parent"
          app:layout_constraintStart_toStartOf="parent"
          app:layout_constraintTop_toTopOf="parent">
        <LinearLayout
            android:id="@id/ll_select_image_placeholder"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:gravity="center"
            android:orientation="vertical"
            android:background="@android:color/transparent"
            android:layout_marginTop="@dimen/sw_125dp">
          <ImageView
              android:id="@id/iv_select_image_placeholder"
              android:layout_width="@dimen/sw_40dp"
              android:layout_height="@dimen/sw_40dp"
              android:src="@mipmap/icon_background_pictures"
              android:contentDescription="@string/voiceroom_text_select_image" />
          <TextView
              android:layout_width="wrap_content"
              android:layout_height="wrap_content"
              android:textSize="@dimen/sw_12dp"
              android:textColor="@color/color_50white"
              android:layout_marginTop="@dimen/sw_8dp"
              android:text="@string/voiceroom_text_click_to_select_image" />
        </LinearLayout>
        <ImageView
            android:id="@id/iv_selected_image"
            android:layout_width="@dimen/sw_303dp"
            android:layout_height="@dimen/sw_365dp"
            android:layout_gravity="center"
            android:focusable="true"
            android:visibility="gone"
            android:clickable="true"
            android:adjustViewBounds="true"
            android:paddingStart="@dimen/sw_67dp"
            android:paddingEnd="@dimen/sw_67dp" />
        <View
            android:id="@id/on_click"
            android:layout_width="match_parent"
            android:layout_height="match_parent" />
      </FrameLayout>
      <TextView
          android:id="@id/tv_change_image"
          android:layout_width="@dimen/sw_295dp"
          android:layout_height="@dimen/sw_52dp"
          android:textSize="@dimen/sw_14dp"
          android:textColor="@color/theme_color"
          android:gravity="center"
          android:background="@drawable/bg_white_r14_a5"
          android:visibility="gone"
          android:layout_marginTop="@dimen/sw_11dp"
          android:text="@string/voiceroom_text_change_image"
          app:layout_constraintEnd_toEndOf="parent"
          app:layout_constraintStart_toStartOf="parent"
          app:layout_constraintTop_toBottomOf="@id/tv_customize_rules" />
      <TextView
          android:id="@id/btn_upload"
          android:layout_width="@dimen/sw_295dp"
          android:layout_height="@dimen/sw_56dp"
          android:enabled="false"
          android:textSize="@dimen/sw_16dp"
          android:textColor="@color/color_white"
          android:gravity="center"
          android:background="@drawable/theme_dark_select_button"
          android:focusable="true"
          android:clickable="true"
          android:layout_marginTop="@dimen/sw_12dp"
          android:text="@string/voiceroom_text_upload"
          android:textAllCaps="false"
          app:layout_constraintEnd_toEndOf="parent"
          app:layout_constraintStart_toStartOf="parent"
          app:layout_constraintTop_toBottomOf="@id/tv_change_image" />
      <TextView
          android:id="@id/tv_under_review"
          android:layout_width="@dimen/sw_295dp"
          android:layout_height="@dimen/sw_56dp"
          android:enabled="false"
          android:textSize="@dimen/sw_16dp"
          android:textColor="@color/color_white"
          android:gravity="center"
          android:background="@drawable/theme_dark_select_button"
          android:visibility="gone"
          android:layout_marginTop="@dimen/sw_12dp"
          android:text="@string/voiceroom_text_under_review"
          android:textAllCaps="false"
          app:layout_constraintEnd_toEndOf="parent"
          app:layout_constraintStart_toStartOf="parent"
          app:layout_constraintTop_toBottomOf="@id/tv_change_image"
          app:layout_goneMarginTop="@dimen/sw_20dp" />
      <androidx.constraintlayout.widget.Barrier
          android:id="@id/barrier_upload_section"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          app:barrierDirection="bottom"
          app:constraint_referenced_ids="btn_upload,tv_under_review" />
      <TextView
          android:id="@id/tv_customize_rules"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/sw_12dp"
          android:textColor="@color/color_white_a50"
          android:layout_marginTop="@dimen/sw_12dp"
          android:text="1000000 coins / 30 Days"
          app:layout_constraintEnd_toEndOf="@id/btn_upload"
          app:layout_constraintStart_toStartOf="@id/btn_upload"
          app:layout_constraintTop_toBottomOf="@id/fl_image_container" />
      <TextView
          android:id="@id/tv_how_to_customize_title"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/sw_14dp"
          android:textStyle="bold"
          android:textColor="@color/color_white_a50"
          android:layout_marginTop="@dimen/sw_22dp"
          android:text="@string/voiceroom_text_how_to_customize_background"
          app:layout_constraintEnd_toEndOf="@id/btn_upload"
          app:layout_constraintStart_toStartOf="@id/btn_upload"
          app:layout_constraintTop_toBottomOf="@id/barrier_upload_section" />
      <androidx.constraintlayout.widget.ConstraintLayout
          android:id="@id/cl_step_1"
          android:layout_width="@dimen/sw_339dp"
          android:layout_height="@dimen/sw_79dp"
          android:background="@drawable/bg_voice_background"
          android:layout_marginTop="@dimen/sw_12dp"
          app:layout_constraintEnd_toEndOf="parent"
          app:layout_constraintStart_toStartOf="parent"
          app:layout_constraintTop_toBottomOf="@id/tv_how_to_customize_title">
        <ImageView
            android:id="@id/iv_step_1_icon"
            android:layout_width="@dimen/sw_46dp"
            android:layout_height="@dimen/sw_46dp"
            android:layout_marginTop="@dimen/sw_15dp"
            android:src="@mipmap/bg_voice_background_selectimage"
            android:layout_marginStart="@dimen/sw_12dp"
            app:layout_constraintStart_toStartOf="parent"
            app:layout_constraintTop_toTopOf="parent" />
        <TextView
            android:id="@id/tv_step_1_title"
            android:layout_width="wrap_content"
            android:layout_height="@dimen/sw_18dp"
            android:textSize="@dimen/sw_12dp"
            android:textStyle="bold"
            android:textColor="@color/color_white"
            android:layout_marginTop="@dimen/sw_15dp"
            android:text="@string/voiceroom_text_step_select_image"
            android:layout_marginStart="@dimen/sw_12dp"
            app:layout_constraintStart_toEndOf="@id/iv_step_1_icon"
            app:layout_constraintTop_toTopOf="parent" />
        <TextView
            android:id="@id/tv_step_1_desc"
            android:layout_width="@dimen/sw_260dp"
            android:layout_height="@dimen/sw_28dp"
            android:textSize="@dimen/sw_10dp"
            android:textColor="@color/color_white_a50"
            android:layout_marginTop="@dimen/sw_3dp"
            android:layout_marginBottom="@dimen/sw_15dp"
            android:text="@string/voiceroom_text_step_select_image_desc"
            app:layout_constraintBottom_toBottomOf="parent"
            app:layout_constraintStart_toStartOf="@id/tv_step_1_title"
            app:layout_constraintTop_toBottomOf="@id/tv_step_1_title" />
      </androidx.constrai
```

## res/layout/activity_web.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:id="@id/cl_web_all"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:background="@color/color_FFFFFF">
  <include
      android:id="@id/includedWeb"
      app:layout_constraintTop_toTopOf="parent"
      layout="@layout/base_title_bar_view" />
  <WebView
      android:id="@id/mWebView"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintTop_toBottomOf="@id/includedWeb" />
  <ProgressBar
      android:id="@id/mProgress"
      style="@style/Widget.AppCompat.ProgressBar.Horizontal"
      android:layout_width="match_parent"
      android:layout_height="2dp"
      android:max="100"
      android:progressDrawable="@drawable/bg_web_progressbar"
      app:layout_constraintTop_toBottomOf="@id/includedWeb" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

