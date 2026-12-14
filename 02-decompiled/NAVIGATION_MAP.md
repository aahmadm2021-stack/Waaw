# خريطة المانيفست والشاشات وإعداداتها الكاملة والتنقل — com.bufallobill.pikatburungributmerdu

- **شاشة البداية (Launcher Activity)**: `com.wanxing.module_login.ui.activity.LaunchActivity`
- **Application Class**: `com.pairip.application.Application`
- **App Theme الافتراضي**: `@style/AppTheme`

## 1. الصلاحيات (30)
- `android.permission.INTERNET`
- `android.permission.ACCESS_NETWORK_STATE`
- `android.permission.ACCESS_WIFI_STATE`
- `android.permission.CHANGE_WIFI_STATE`
- `android.permission.READ_EXTERNAL_STORAGE`
- `android.permission.WRITE_EXTERNAL_STORAGE`
- `android.permission.READ_MEDIA_AUDIO`
- `android.permission.CAMERA`
- `android.permission.RECORD_AUDIO`
- `android.permission.READ_PHONE_STATE`
- `android.permission.FLASHLIGHT`
- `android.permission.VIBRATE`
- `android.permission.FOREGROUND_SERVICE`
- `com.netease.nim.demo.permission.RECEIVE_MSG`
- `android.permission.BLUETOOTH`
- `android.permission.BLUETOOTH_CONNECT`
- `android.permission.MODIFY_AUDIO_SETTINGS`
- `com.google.android.gms.permission.AD_ID`
- `android.permission.FOREGROUND_SERVICE_MICROPHONE`
- `android.permission.FOREGROUND_SERVICE_MEDIA_PLAYBACK`
- `android.permission.WAKE_LOCK`
- `android.permission.REORDER_TASKS`
- `android.permission.SYSTEM_ALERT_WINDOW`
- `android.permission.CHANGE_NETWORK_STATE`
- `android.permission.POST_NOTIFICATIONS`
- `com.google.android.c2dm.permission.RECEIVE`
- `com.android.vending.BILLING`
- `com.google.android.finsky.permission.BIND_GET_INSTALL_REFERRER_SERVICE`
- `com.bufallobill.pikatburungributmerdu.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `com.android.vending.CHECK_LICENSE`

## 2. الشاشات وإعدادات المانيفست الكاملة (Activities — 107)
| الشاشة (Activity) | Theme | LaunchMode | Orientation | SoftInput | ConfigChanges | Exported | DeepLinks |
| --- | --- | --- | --- | --- | --- | --- | --- |
| `com.wanxing.module_login.ui.activity.LaunchActivity` **(LAUNCHER)** | `@style/AppTheme.Launch` | standard | portrait | - | - | true | - |
| `com.android.billingclient.api.ProxyBillingActivity` | `@android:style/Theme.Translucent.NoTitleBar` | standard | unspecified | - | keyboard|keyboardHidden|orientation|screenLayout|screenSize | false | - |
| `com.android.billingclient.api.ProxyBillingActivityV2` | `@android:style/Theme.Translucent.NoTitleBar` | standard | unspecified | - | keyboard|keyboardHidden|orientation|screenLayout|screenSize | false | - |
| `com.blankj.utilcode.util.UtilsTransActivity` | `@style/ActivityTranslucent` | standard | unspecified | stateAlwaysHidden | keyboardHidden|orientation|screenSize | default | - |
| `com.example.common.view.PreviewBannerImageActivity` | `@style/AppTheme` | standard | portrait | - | - | false | - |
| `com.example.common.view.PreviewImageActivity` | `@style/AppTheme` | standard | portrait | - | - | false | - |
| `com.example.common.view.web.H5WebActivity` | `@style/AppTheme` | standard | portrait | - | - | false | - |
| `com.example.common.view.web.WebActivity` | `@style/AppTheme` | standard | portrait | - | - | false | - |
| `com.just.agentweb.AgentActionFragment` | `@style/actionActivity` | standard | unspecified | stateAlwaysHidden | keyboardHidden|orientation|screenSize | false | - |
| `com.luck.picture.lib.basic.PictureSelectorSupporterActivity` | `@style/Base.Theme.NoActionBar` | standard | unspecified | - | keyboardHidden|orientation|screenSize | default | - |
| `com.luck.picture.lib.basic.PictureSelectorTransparentActivity` | `@style/Picture.Theme.Translucent` | standard | unspecified | - | keyboardHidden|orientation|screenSize | default | - |
| `com.pairip.licensecheck.LicenseActivity` | `@style/AppTheme` | standard | unspecified | - | - | false | - |
| `com.sahooz.library.countrypicker.PickActivity` | `@style/AppTheme` | standard | portrait | - | - | false | - |
| `com.showroom.ui.activity.ShowRoomListActivity` | `@style/AppTheme` | standard | portrait | - | - | false | - |
| `com.showroom.ui.activity.ShowRoomPreviewActivity` | `@style/AppTheme` | standard | portrait | - | - | false | - |
| `com.showroom.ui.activity.ShowRoomSettlementActivity` | `@style/AppTheme` | standard | portrait | - | - | false | - |
| `com.showroom.ui.activity.setting.ShowRoomAdminSetActivity` | `@style/AppTheme` | standard | portrait | - | - | false | - |
| `com.showroom.ui.activity.setting.ShowRoomBlackListActivity` | `@style/AppTheme` | standard | portrait | - | - | false | - |
| `com.showroom.ui.activity.setting.ShowRoomSettingActivity` | `@style/AppTheme` | standard | portrait | - | - | false | - |
| `com.voiceroom.ui.activity.AgencyDiamondEarningsActivity` | `@style/AppTheme` | standard | portrait | - | - | false | - |
| `com.voiceroom.ui.activity.AgencyEditActivity` | `@style/AppTheme` | standard | portrait | - | - | false | - |
| `com.voiceroom.ui.activity.AgencyReviewActivity` | `@style/AppTheme` | standard | portrait | - | - | false | - |
| `com.voiceroom.ui.activity.AgencyRoomListActivity` | `@style/AppTheme` | standard | portrait | - | - | false | - |
| `com.voiceroom.ui.activity.AgencySettlementDetailsActivity` | `@style/AppTheme` | standard | portrait | - | - | false | - |
| `com.voiceroom.ui.activity.AgencySettlementRecordActivity` | `@style/AppTheme` | standard | portrait | - | - | false | - |
| `com.voiceroom.ui.activity.AgencySignCeremonyActivity` | `@style/AppTheme` | standard | portrait | - | - | false | - |
| `com.voiceroom.ui.activity.ApplyAgencyActivity` | `@style/AppTheme` | standard | portrait | - | - | false | - |
| `com.voiceroom.ui.activity.JoinAgencyActivity` | `@style/AppTheme` | standard | portrait | - | - | false | - |
| `com.voiceroom.ui.activity.RewardDetailListActivity` | `@style/AppTheme` | standard | portrait | - | - | false | - |
| `com.voiceroom.ui.activity.RoomModeSetActivity` | `@style/AppTheme` | standard | portrait | - | - | false | - |
| `com.voiceroom.ui.activity.RoomSelectLabelActivity` | `@style/AppTheme` | standard | portrait | - | - | false | - |
| `com.voiceroom.ui.activity.SearchVoiceRoomActivity` | `@style/AppTheme` | standard | portrait | stateVisible | - | false | - |
| `com.voiceroom.ui.activity.TransactionDetailsActivity` | `@style/AppTheme` | standard | portrait | - | - | false | - |
| `com.voiceroom.ui.activity.VoiceRoomActivity` | `@style/AppTheme` | standard | portrait | - | - | false | - |
| `com.voiceroom.ui.activity.VoiceRoomAdminSetActivity` | `@style/AppTheme` | standard | portrait | - | - | false | - |
| `com.voiceroom.ui.activity.VoiceRoomBackgroundActivity` | `@style/AppTheme` | standard | portrait | - | - | false | - |
| `com.voiceroom.ui.activity.VoiceRoomBlackListActivity` | `@style/AppTheme` | standard | portrait | - | - | false | - |
| `com.voiceroom.ui.activity.VoiceRoomDebutActivity` | `@style/AppTheme` | standard | portrait | adjustPan | - | false | - |
| `com.voiceroom.ui.activity.VoiceRoomInviteActivity` | `@style/AppTheme` | standard | portrait | - | - | false | - |
| `com.voiceroom.ui.activity.VoiceRoomInviteDetailsActivity` | `@style/AppTheme` | standard | portrait | - | - | false | - |
| `com.voiceroom.ui.activity.VoiceRoomMyLevelActivity` | `@style/AppTheme` | standard | portrait | - | - | false | - |
| `com.voiceroom.ui.activity.VoiceRoomRoomSetActivity` | `@style/AppTheme` | standard | portrait | adjustPan | - | false | - |
| `com.voiceroom.ui.activity.VoiceRoomVipActivity` | `@style/AppTheme` | standard | portrait | - | - | false | - |
| `com.voiceroom.ui.activity.VoiceRoomWalletActivity` | `@style/AppTheme` | standard | portrait | - | - | false | - |
| `com.voiceroom.ui.activity.agency.AgencyCreateActivity` | `@style/AppTheme` | standard | portrait | adjustPan | - | false | - |
| `com.voiceroom.ui.activity.agency.AgencyCreateApplyingActivity` | `@style/AppTheme` | standard | portrait | - | - | false | - |
| `com.voiceroom.ui.activity.agency.AgencyInfoActivity` | `@style/AppTheme` | standard | portrait | - | - | false | - |
| `com.voiceroom.ui.activity.agency.AgencyInviteMemberActivity` | `@style/AppTheme` | standard | portrait | - | - | false | - |
| `com.voiceroom.ui.activity.agency.AgencyMasterAndMemberDetailsActivity` | `@style/AppTheme` | standard | portrait | - | - | false | - |
| `com.voiceroom.ui.activity.agency.AgencyMemberWithdrawRecordActivity` | `@style/AppTheme` | standard | portrait | - | - | false | - |
| `com.voiceroom.ui.activity.agency.AgencyMembersActivity` | `@style/AppTheme` | standard | portrait | - | - | false | - |
| `com.voiceroom.ui.activity.agency.AgencyMembersSearchActivity` | `@style/AppTheme` | standard | portrait | - | - | false | - |
| `com.voiceroom.ui.activity.agency.AgencySearchDetailsActivity` | `@style/AppTheme` | standard | portrait | - | - | false | - |
| `com.voiceroom.ui.activity.agency.AgencySettingsActivity` | `@style/AppTheme` | standard | portrait | - | - | false | - |
| `com.voiceroom.ui.activity.agency.AgencyTransferActivity` | `@style/AppTheme` | standard | portrait | - | - | false | - |
| `com.voiceroom.ui.activity.agency.AgencyWithdrawActivity` | `@style/AppTheme` | standard | portrait | - | - | false | - |
| `com.voiceroom.ui.activity.agency.AgencyWithdrawAgentConfirmAgainActivity` | `@style/AppTheme` | standard | portrait | - | - | false | - |
| `com.voiceroom.ui.activity.agency.AgencyWithdrawMethodActivity` | `@style/AppTheme` | standard | portrait | - | - | false | - |
| `com.voiceroom.ui.activity.agency.AgencyWithdrawPersonalConfirmAgainActivity` | `@style/AppTheme` | standard | portrait | - | - | false | - |
| `com.voiceroom.ui.activity.cp.CPDetailActivity` | `@style/AppTheme` | standard | portrait | adjustPan | - | false | - |
| `com.voiceroom.ui.activity.music.MusicListActivity` | `@style/AppTheme` | standard | portrait | - | - | false | - |
| `com.voiceroom.ui.activity.music.SelectLocalMusicActivity` | `@style/AppTheme` | standard | portrait | - | - | false | - |
| `com.voiceroom.ui.activity.voiceroomPreview.VoiceRoomPreviewActivity` | `@style/AppTheme` | standard | portrait | - | - | false | - |
| `com.voiceroom.ui.activity.voiceroomPreview.VoiceRoomSetBackgroundActivity` | `@style/AppTheme` | standard | portrait | - | - | false | - |
| `com.wanxing.module_login.ui.activity.LoginActivity` | `@style/AppTheme.Login` | standard | portrait | - | - | default | - |
| `com.wanxing.module_login.ui.activity.MainActivity` | `@style/AppTheme` | singleTop | portrait | - | - | default | - |
| `com.wanxing.module_login.ui.activity.PasswordLoginActivity` | `@style/AppTheme.Login` | standard | portrait | - | - | default | - |
| `com.wanxing.module_login.ui.activity.SelectSexActivity` | `@style/AppTheme.Login` | standard | portrait | - | - | default | - |
| `com.wanxing.module_main.ui.activity.AccountSecurityActivity` | `@style/AppTheme` | standard | portrait | - | - | default | - |
| `com.wanxing.module_main.ui.activity.BlackListActivity` | `@style/AppTheme` | standard | portrait | - | - | default | - |
| `com.wanxing.module_main.ui.activity.ChatNotificationActivity` | `@style/AppTheme` | standard | portrait | - | - | false | - |
| `com.wanxing.module_main.ui.activity.ChatReportActivity` | `@style/AppTheme` | standard | portrait | - | - | false | - |
| `com.wanxing.module_main.ui.activity.ChatSearchActivity` | `@style/AppTheme` | standard | portrait | - | - | false | - |
| `com.wanxing.module_main.ui.activity.ChatUserSettingActivity` | `@style/AppTheme` | standard | portrait | - | - | false | - |
| `com.wanxing.module_main.ui.activity.Chatp2pActivity` | `@style/app_theme_chat` | singleTask | portrait | stateHidden|adjustResize | keyboardHidden | false | - |
| `com.wanxing.module_main.ui.activity.CpRankingActivity` | `@style/AppTheme` | standard | portrait | - | - | false | - |
| `com.wanxing.module_main.ui.activity.EdUserInfoActivity` | `@style/AppTheme` | standard | portrait | - | - | default | - |
| `com.wanxing.module_main.ui.activity.HomeGameMatchActivity` | `@style/AppTheme` | standard | portrait | - | - | false | - |
| `com.wanxing.module_main.ui.activity.IMPushActivity` | `@style/AppTheme` | standard | portrait | - | - | false | - |
| `com.wanxing.module_main.ui.activity.LanguageActivity` | `@style/AppTheme` | standard | portrait | - | - | default | - |
| `com.wanxing.module_main.ui.activity.MallActivity` | `@style/AppTheme` | standard | portrait | - | - | default | - |
| `com.wanxing.module_main.ui.activity.NotificationActivity` | `@style/AppTheme` | standard | portrait | - | - | false | - |
| `com.wanxing.module_main.ui.activity.NotificationsActivity` | `@style/AppTheme` | standard | portrait | - | - | default | - |
| `com.wanxing.module_main.ui.activity.OfficialMessageActivity` | `@style/AppTheme` | standard | portrait | - | - | false | - |
| `com.wanxing.module_main.ui.activity.PkRankingActivity` | `@style/AppTheme` | standard | portrait | - | - | false | - |
| `com.wanxing.module_main.ui.activity.PrivacySettingActivity` | `@style/AppTheme` | standard | portrait | - | - | default | - |
| `com.wanxing.module_main.ui.activity.RankingActivity` | `@style/AppTheme` | standard | portrait | - | - | false | - |
| `com.wanxing.module_main.ui.activity.ResourcePreviewActivity` | `@style/TransparentTheme` | standard | portrait | - | - | default | - |
| `com.wanxing.module_main.ui.activity.SetPasswordActivity` | `@style/AppTheme` | standard | portrait | - | - | default | - |
| `com.wanxing.module_main.ui.activity.SettingsActivity` | `@style/AppTheme` | standard | portrait | - | - | default | - |
| `com.wanxing.module_main.ui.activity.UserBackpackActivity` | `@style/AppTheme` | standard | portrait | - | - | default | - |
| `com.wanxing.module_main.ui.activity.UserInfoActivity` | `@style/AppTheme` | standard | portrait | - | - | false | - |
| `com.wanxing.module_main.ui.activity.UserListActivity` | `@style/AppTheme` | standard | portrait | - | - | default | - |
| `com.wanxing.module_main.ui.activity.VisitorActivity` | `@style/AppTheme` | standard | portrait | - | - | default | - |
| `com.wanxing.module_main.ui.activity.wall.GiftWallActivity` | `@style/AppTheme` | standard | portrait | - | - | false | - |
| `com.wanxing.module_main.ui.activity.wall.HeadWearWallActivity` | `@style/AppTheme` | standard | portrait | - | - | false | - |
| `com.wanxing.module_main.ui.activity.wall.MedalsWallActivity` | `@style/AppTheme` | standard | portrait | - | - | false | - |
| `com.wanxing.module_main.ui.activity.wall.MountWallActivity` | `@style/AppTheme` | standard | portrait | - | - | false | - |
| `com.wanxing.module_main.ui.activity.wall.NameplateWallActivity` | `@style/AppTheme` | standard | portrait | - | - | false | - |
| `com.yalantis.ucrop.UCropActivity` | `@style/Theme.AppCompat.Light.NoActionBar` | standard | portrait | - | keyboardHidden|orientation|screenSize | default | - |
| `com.yalantis.ucrop.UCropMultipleActivity` | `@style/Theme.AppCompat.Light.NoActionBar` | standard | portrait | - | keyboardHidden|orientation|screenSize | default | - |
| `com.facebook.CustomTabActivity` | `@style/AppTheme` | standard | unspecified | - | - | true | @string/fb_login_protocol_scheme://, fbconnect://cct.com.bufallobill.pikatburungributmerdu |
| `com.facebook.CustomTabMainActivity` | `@style/AppTheme` | standard | unspecified | - | - | default | - |
| `com.facebook.FacebookActivity` | `@style/com_facebook_activity_theme` | standard | unspecified | - | keyboard|keyboardHidden|orientation|screenLayout|screenSize | default | - |
| `com.google.android.gms.auth.api.signin.internal.SignInHubActivity` | `@android:style/Theme.Translucent.NoTitleBar` | standard | unspecified | - | - | false | - |
| `com.google.android.gms.common.api.GoogleApiActivity` | `@android:style/Theme.Translucent.NoTitleBar` | standard | unspecified | - | - | false | - |
| `com.google.android.play.core.common.PlayCoreDialogWrapperActivity` | `@style/Theme.PlayCore.Transparent` | standard | unspecified | - | - | false | - |

## 3. هيكل احتواء الشاشات (Parent Activity -> Tabs / Child Fragments -> Dialogs)
- **`MainActivity`** *(Root Tab Shell)*
  - Owned Dialogs / BottomSheets: `AppUpdateDialog`
- **`UserBackpackActivity`**
  - Hosted Tabs / Child Fragments: `UserBackpackAvatarFrameFragment`, `UserBackpackRidesFragment`, `UserBackpackEntryBannerFragment`, `UserBackpackBubbleFragment`, `UserBackpackMicWaveFragment`, `UserBackpackProfileCardFragment`
- **`AgencyMasterAndMemberDetailsActivity`**
  - Hosted Tabs / Child Fragments: `AgencyMasterDataFragment`, `AgencyMasterSalaryFragment`, `AgencyMasterWalletFragment`, `AgencyMemberSalaryFragment`, `AgencyMemberWalletFragment`
- **`TransactionDetailsActivity`**
  - Hosted Tabs / Child Fragments: `VoiceRoomTransactionDetailsCoinsFragment`, `VoiceRoomTransactionDetailsDiamondsFragment`, `VoiceRoomChairpersonDiamondFragment`
- **`AgencyReviewActivity`**
  - Hosted Tabs / Child Fragments: `VoiceRoomAgencyAddFragment`, `VoiceRoomAgencyLeaveFragment`
- **`AgencyWithdrawActivity`**
  - Hosted Tabs / Child Fragments: `AgencyWithdrawPersonalFragment`, `AgencyWithdrawAgentFragment`
- **`CPDetailActivity`**
  - Hosted Tabs / Child Fragments: `CPDetailHadCPFragment`, `CPDetailNoCPFragment`
- **`RankingActivity`**
  - Hosted Tabs / Child Fragments: `RichListFragment`, `CharmListFragment`
- **`SearchVoiceRoomActivity`**
  - Hosted Tabs / Child Fragments: `SearchVoiceRoomListFragment`, `SearchVoiceUserFragment`
- **`ShowRoomAdminSetActivity`**
  - Hosted Tabs / Child Fragments: `ShowRoomAdminSetByMemberFragment`, `ShowRoomAdminSetByAdminFragment`
- **`VoiceRoomAdminSetActivity`**
  - Hosted Tabs / Child Fragments: `VoiceRoomAdminSetByMemberFragment`, `VoiceRoomAdminSetByAdminFragment`
- **`VoiceRoomInviteDetailsActivity`**
  - Hosted Tabs / Child Fragments: `VoiceRoomInviteUserDetailsFragment`, `VoiceRoomInviteRewardDetailsFragment`
- **`VoiceRoomWalletActivity`**
  - Hosted Tabs / Child Fragments: `VoiceRoomDiamondsFragment`, `VoiceRoomGoldSellerDiamondsFragment`
- **`MallActivity`**
  - Hosted Tabs / Child Fragments: `MallGoodsFragment`
- **`ShowRoomListActivity`**
  - Hosted Tabs / Child Fragments: `ShowRoomFragment`
- **`AccountSecurityActivity`**
  - Owned Dialogs / BottomSheets: `EditPhoneDialog`, `LogOutDialog`
- **`AgencyInviteMemberActivity`**
  - Owned Dialogs / BottomSheets: `AgencySendInviteDialog`
- **`AgencyWithdrawMethodActivity`**
  - Owned Dialogs / BottomSheets: `AgencyCommonEditDialog`
- **`BaseActivity`**
  - Owned Dialogs / BottomSheets: `BaseLoadingDialog`
- **`BaseBindingActivity`**
  - Owned Dialogs / BottomSheets: `BaseLoadingDialog`
- **`BaseUIActivity`**
  - Owned Dialogs / BottomSheets: `BaseLoadingDialog`
- **`ChatReportActivity`**
  - Owned Dialogs / BottomSheets: `AppLoadingDialog`
- **`HeadWearWallActivity`**
  - Owned Dialogs / BottomSheets: `PreviewHeadWearDialog`
- **`ShowRoomPreviewActivity`**
  - Owned Dialogs / BottomSheets: `SRSetRoomNameDialog`, `BeautySettingDialog`
- **`ShowRoomSettingActivity`**
  - Owned Dialogs / BottomSheets: `SRSetRoomNameDialog`, `SRSetRoomNoticeDialog`
- **`UserInfoActivity`**
  - Owned Dialogs / BottomSheets: `UserInfoMoreDialog`
- **`VoiceRoomActivity`**
  - Owned Dialogs / BottomSheets: `ExitVoiceRoomDialog`, `VoiceRoomTipDialog`
- **`VoiceRoomDebutActivity`**
  - Owned Dialogs / BottomSheets: `VoiceRoomTipDialog`, `VoiceRoomSetTitleDialog`, `RoomLabelChoosePopupWindow`
- **`VoiceRoomInviteActivity`**
  - Owned Dialogs / BottomSheets: `VoiceRoomInviteRulesDialog`
- **`VoiceRoomRoomSetActivity`**
  - Owned Dialogs / BottomSheets: `VoiceRoomTipDialog`, `VoiceRoomSetTitleDialog`, `VoiceRoomSetNoticeDialog`, `RoomLabelChoosePopupWindow`
- **`SRVideoContainerFragment`**
  - Hosted Tabs / Child Fragments: `SRVideoFragment`, `SRFourVideoFragment`, `SRSixVideoFragment`, `SRTenVideoFragment`
- **`MainVoiceRecommendFragment`**
  - Hosted Tabs / Child Fragments: `MainVoiceRoomTopBannerFragment`, `MainVoiceRoomRankingEnterFragment`, `MainVoiceRoomFilterFragment`
- **`MainVoiceFragment`**
  - Hosted Tabs / Child Fragments: `MainVoiceRecommendFragment`, `MainVoiceFollowFragment`
- **`SendLuckyBagSelectCoinGiftParentFragment`**
  - Hosted Tabs / Child Fragments: `SendLuckyBagCoinFragment`, `SendLuckyBagGiftFragment`
- **`ShareContactDialogFragment`**
  - Hosted Tabs / Child Fragments: `ShareRecentContactFragment`, `ShareFriendFragment`
- **`VoiceRoomExpandFloatingButtonFragment`**
  - Hosted Tabs / Child Fragments: `VoiceRoomActDialogFragment`, `LuckyBagListDialogFragment`
  - Owned Dialogs / BottomSheets: `VoiceRoomActDialogFragment`, `LuckyBagListDialogFragment`
- **`VoiceRoomFloatingButtonFragment`**
  - Hosted Tabs / Child Fragments: `VoiceRoomActDialogFragment`, `LuckyBagListDialogFragment`
  - Owned Dialogs / BottomSheets: `VoiceRoomActDialogFragment`, `LuckyBagListDialogFragment`
- **`WithdrawSalaryMyselfFragment`**
  - Hosted Tabs / Child Fragments: `WithdrawSalaryMyselfBankFragment`, `WithdrawSalaryMyselfAccountFragment`
- **`SRChatContainerFragment`**
  - Hosted Tabs / Child Fragments: `SRChatFragment`
- **`SRRecommendFragment`**
  - Hosted Tabs / Child Fragments: `SRTopBannerFragment`
- **`VoiceRoomBottomBarFragment`**
  - Hosted Tabs / Child Fragments: `ApplyUpMicWaitingFragment`
  - Owned Dialogs / BottomSheets: `VoiceRoomChatInputDialog`, `VoiceRoomFuncV2Dialog`, `VoiceRoomGiftDialog`, `VoiceRoomEmoticonsDialog`, `AudienceApplyUpMicDialog`
- **`VoiceRoomShrinkChatMsgFragment`**
  - Hosted Tabs / Child Fragments: `VoiceRoomExpandChatMsgFragment`
- **`VoiceRoomTopBarOrdinaryFragment`**
  - Hosted Tabs / Child Fragments: `VoiceRoomRankingDialogFragment`
  - Owned Dialogs / BottomSheets: `VoiceRoomRankingDialogFragment`
- **`BaiShunGameFragment`**
  - Owned Dialogs / BottomSheets: `BalootDownFailDialog`
- **`BalootGameFragment`**
  - Owned Dialogs / BottomSheets: `BalootDownFailDialog`

## 4. خرائط التنقل (`res/navigation/*.xml` و Jetpack Compose)
_لا توجد ملفات Navigation Graph (`res/navigation/*.xml`)_


## 5. قوائم التنقل (`res/menu/*.xml` — 1)
- `res/menu/ucrop_menu_activity.xml`: @string/ucrop_menu_crop

## 6. الخدمات والمستقبلات والمزودات
- **Services (22)**: `com.google.android.gms.metadata.ModuleDependencies`, `com.netease.nimlib.service.NimService`, `com.netease.nimlib.service.NimService$Aux`, `com.netease.nimlib.job.NIMJobService`, `com.netease.nimlib.service.ResponseService`, `com.netease.nimlib.mixpush.fcm.FCMTokenService`, `com.voiceroom.services.RTCForegroundService`, `com.voiceroom.services.ForegroundService`, `com.voiceroom.services.VoiceRoomService`, `com.showroom.services.foreground.ForegroundService`, `com.showroom.services.foreground.RTCForegroundService`, `com.netease.nimlib.push.net.HeartbeatService`, `androidx.room.MultiInstanceInvalidationService`, `com.luck.picture.lib.service.ForegroundService`, `com.google.android.gms.auth.api.signin.RevocationBoundService`, `com.google.firebase.messaging.FirebaseMessagingService`, `com.google.firebase.components.ComponentDiscoveryService`, `com.google.android.gms.measurement.AppMeasurementService`, `com.google.android.gms.measurement.AppMeasurementJobService`, `com.google.android.datatransport.runtime.backends.TransportBackendDiscovery`, `com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService`, `com.blankj.utilcode.util.MessengerUtils$ServerService`
- **Receivers (8)**: `com.netease.nimlib.service.NimReceiver`, `com.netease.nimlib.service.ResponseReceiver`, `com.google.firebase.iid.FirebaseInstanceIdReceiver`, `com.google.android.gms.measurement.AppMeasurementReceiver`, `com.facebook.CurrentAccessTokenExpirationBroadcastReceiver`, `com.facebook.AuthenticationTokenManager$CurrentAuthenticationTokenChangedBroadcastReceiver`, `androidx.profileinstaller.ProfileInstallReceiver`, `com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver`
- **Providers (10)**: `androidx.core.content.FileProvider`, `com.netease.nimlib.ipc.NIMContentProvider`, `com.netease.nimlib.ipc.cp.provider.PreferenceContentProvider`, `com.just.agentweb.AgentWebFileProvider`, `com.luck.picture.lib.basic.PictureFileProvider`, `com.google.firebase.provider.FirebaseInitProvider`, `com.facebook.internal.FacebookInitProvider`, `androidx.startup.InitializationProvider`, `com.blankj.utilcode.util.UtilsFileProvider`, `com.microsoft.cognitiveservices.speech.util.InternalContentProvider`

## 7. Fragments & Dialogs
- **Fragments (60)**: `com/beauty/fragment/BeautyPageFragment.java`, `com/example/common/basemvp/dialog/BaseDialogFragment.java`, `com/example/common/basemvp/fragment/BaseFragment.java`, `com/example/common/basemvp/fragment/BaseLazyFragment.java`, `com/example/common/utils/pictureSelector/SystemMediaPickerFragment$finishMediaResult$1$result$compression$1.java`, `com/example/common/utils/pictureSelector/SystemMediaPickerFragment$finishMediaResult$1.java`, `com/example/common/utils/pictureSelector/SystemMediaPickerFragment$handleUriResult$1$importResult$1.java`, `com/example/common/utils/pictureSelector/SystemMediaPickerFragment$handleUriResult$1.java`, `com/example/common/utils/pictureSelector/SystemMediaPickerFragment.java`, `com/example/common/view/dialog/FirstChargeFragment.java`, `com/example/common/view/videoPhotoView/FullScreenImageViewerDialogFragment.java`, `com/showroom/mvvm/ShowRoomBaseFragment.java`, `com/showroom/ui/dialog/SRActDialogFragment.java`, `com/showroom/ui/dialog/lucky_bag/SRLuckyBagListDialogFragment.java`, `com/showroom/ui/fragment/SRBottomFragment.java`, `com/showroom/ui/fragment/SRFloatingButtonFragment.java`, `com/showroom/ui/fragment/SRLiveEndFragment.java`, `com/showroom/ui/fragment/SRTopFragment.java`, `com/showroom/ui/fragment/ShowRoomEmoticonsFragment.java`, `com/showroom/ui/fragment/ShowRoomFragment$dispatchCleanOldData$1.java`, `com/showroom/ui/fragment/ShowRoomFragment.java`, `com/showroom/ui/fragment/ShowRoomListFragment.java`, `com/showroom/ui/fragment/ameqpsol.java`, `com/showroom/ui/fragment/anim/SRBatterAnimFragment.java`, `com/showroom/ui/fragment/anim/SREnterWelcomeFragment.java`
- **Dialogs (40)**: `com/beauty/dialog/BeautySettingDialog.java`, `com/beauty/dialog/ameqpsol.java`, `com/beauty/dialog/cmnpsoju.java`, `com/beauty/dialog/vmkneqpo.java`, `com/example/common/basemvp/dialog/AppLoadingDialog.java`, `com/example/common/basemvp/dialog/BaseDialogFragment.java`, `com/example/common/basemvp/dialog/BaseLoadingDialog$startAutoHideTimer$1.java`, `com/example/common/basemvp/dialog/BaseLoadingDialog.java`, `com/example/common/basemvp/dialog/ameqpsol.java`, `com/example/common/basemvp/dialog/ikhwpfjl.java`, `com/example/common/basemvp/dialog/ivramyku.java`, `com/example/common/basemvp/dialog/rayksgxt.java`, `com/example/common/basemvp/dialog/vrmdykex.java`, `com/example/common/utils/domain/DomainAnnouncementDialog.java`, `com/example/common/utils/domain/SwitchDomainDialog$getRemoteDomain$1.java`, `com/example/common/utils/domain/SwitchDomainDialog$testDomain$1.java`, `com/example/common/utils/domain/SwitchDomainDialog.java`, `com/example/common/view/dialog/FirstChargeDialog.java`, `com/example/common/view/dialog/FirstChargeFragment.java`, `com/example/common/view/dialog/FirstChargeGiftAdapter.java`

## 8. مسارات الانتقال (Intent / NavController Transitions — 12)
- `PreviewImageActivity -> PreviewImageActivity`
- `WebActivity -> WebActivity`
- `LicenseClient -> LicenseActivity`
- `KeepLiveService -> ForegroundService`
- `KeepLiveService -> RTCForegroundService`
- `rmdnweqx -> ForegroundService`
- `rmdnweqx -> RTCForegroundService`
- `VoiceRoomActivity -> VoiceRoomService`
- `VoiceRoomViewModel -> VoiceRoomService`
- `rayksgxt -> PreviewImageActivity`
- `rayksgxt -> WebActivity`
- `vrmdykex -> PictureSelectorSupporterActivity`
