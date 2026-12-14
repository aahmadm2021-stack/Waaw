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

---

## خريطة الأدوار الكاملة ومنظور العرض (Roles & Perspectives Matrix)
- **إجمالي الكلاسات**: 404 | **مزدوج (Self/Other)**: 3 | **Master/Slave/Host**: 13 | **مشرفون/حظر**: 10 | **عائلة/نادي**: 1 | **وكالة/مشاهير**: 99 | **PK**: 10 | **VIP/CP**: 15

### فصل شارات المستخدم السبع (Gender/Age ≠ UserLevel ≠ RoomLevel ≠ VIP ≠ Medals)
| نوع الشارة | القاعدة | الإشارات في الكود |
| --- | --- | --- |
| **1) شارة النوع والعمر (Gender & Age Pill)** | كبسولة صغيرة بجانب الاسم للذكر/الأنثى + العمر — لا تدمجها مع المستوى أو VIP | age (UserBean), gender (UserBean), age (PkDevoteRankListResponse), gender (PkDevoteRankListResponse), gender (VoiceRoomRankingUserResponse), age (VoiceRoomUserInfoResponse), gender (voiceroom_item_agency_member_search.xml) |
| **2) شارة مستوى الحساب / الثروة / الجاذبية (User / Wealth / Charm Level)** | مستوى إنفاق أو جاذبية الحساب الشخصي (`createLevelUrl` / `Wealth` / `Charm` / `Exper`) — منفصل تماماً عن النوع ومستوى الغرفة | charmLevel (UserBean), wealthLevel (UserBean), charmLevel (VoiceRoomUserInfoResponse), wealthLevel (VoiceRoomUserInfoResponse) |
| **3) شارة مستوى الغرفة (Room Level)** | مستوى الغرفة نفسه من هدايا الحضور — لا يُخلط بمستوى حساب المستخدم | _None_ |
| **4) شارة مستوى المنشورات/اللحظات (Dynamic Level)** | مستوى تفاعل المنشورات فقط (`DynamicLevelHelpActivity`) | _None_ |
| **5) شارة الـ VIP والنبلاء (VIP / Noble)** | اشتراك مدفوع بامتيازات (`vipGrade`, `nobleLevel`, `loadNobleIcon`) — منفصل عن مستوى الثروة المجاني | _None_ |
| **6) شارة الوكالة / المشاهير / الرسمية (Agency / Celebrity / Official)** | اعتماد وكيل شحن أو مضيف وكالة أو شخصية مشهورة (`isAgent`, `isGuildManager`, `svga_user_info_agent`) | _None_ |
| **7) الميداليات وشارات الإهداء (Medals & WearBadges)** | ميداليات إنجاز أو هدايا قابلة للارتداء (`WearBadgeView`, `UserBadgeView2`, `MedalWall`, `setupGiftBadgeView`) | MedalWall (HonorWallUpdateType), medalList (MainVoiceRoomRecommendListBeanV2), medalList (cmnpsoju), MedalWallAdapter (MedalsWallActivity), MedalWallViewModel (MedalsWallActivity), medalWallAdapter (MedalsWallActivity) |

### أزواج الشاشات المتقابلة حسب الدور (لا تخلط بينها!)
| المجال | الدور 1 | الدور 2 |
| --- | --- | --- |
| الملف الشخصي (Self vs Visitor) | للمستخدم نفسه (Owner): `AccountSecurityActivity` | لمستخدم آخر (Visitor): `UserInfoActivity / EdUserInfoActivity` |

### شاشات العرض المزدوج (Self vs Visitor)
| الشاشة | للمستخدم نفسه (Self) | لمستخدم آخر (Other) |
| --- | --- | --- |
| `UserInfoActivity` | editProfile | - |
| `MsgNotifyView` | editProfile, settings, accountSecurity | blackList |
| `MineFragment` | wallet_line_view, wallet, editProfile | blackList |

### ملفات XML التي تحوي عناصر أدوار
| `res/layout/activity_showroom_setting.xml` | Domain Role Layout | room_manager |
| `res/layout/chat_item_gift_unlock.xml` | Other-User/Visitor UI controls | send_gift |
| `res/layout/chat_send_gift_number.xml` | Other-User/Visitor UI controls | send_gift |
| `res/layout/dialog_chat_gift_unlock.xml` | Other-User/Visitor UI controls | send_gift, btn_gift |
| `res/layout/module_chat_activity_chatp2p.xml` | Other-User/Visitor UI controls | send_gift |
| `res/layout/module_mine_ed_user_info.xml` | Self/Owner UI controls | edit_profile |
| `res/layout/showroom_dialog_room_act.xml` | Other-User/Visitor UI controls | send_gift |
| `res/layout/view_sr_gift_for_luck_desc.xml` | Other-User/Visitor UI controls | send_gift |
| `res/layout/view_sr_gift_for_luck_name_desc.xml` | Other-User/Visitor UI controls | send_gift |
| `res/layout/view_sr_room_gift_send_button.xml` | Other-User/Visitor UI controls | send_gift |
| `res/layout/voiceroom_activity_room_set.xml` | Domain Role Layout | room_manager |
| `res/layout/voiceroom_adapter_agency_info_agency_member.xml` | Domain Role Layout | master |
| `res/layout/voiceroom_agency_info_head.xml` | Domain Role Layout | master |
| `res/layout/voiceroom_agency_members_head.xml` | Domain Role Layout | master |
| `res/layout/voiceroom_dialog_gift.xml` | Other-User/Visitor UI controls | send_gift |

---

## أنظمة الغرف (صوت/فيديو)، الـ VIP، القنابل، متجر الإطارات والدخوليات، والهدايا/SVGA
- **الغرف**: صوتية (`259` كلاس) مقابل فيديو مباشر (`11` كلاس)
- **VIP/Noble**: `19` كلاس، `60` مورد | **القنابل/صناديق الحظ**: `25` كلاس | **متجر الإطارات والدخوليات**: `41` كلاس، `83` مورد | **الهدايا وSVGA**: `104` كلاس، `70` ملف/مرجع `.svga`

### فصل الغرف الصوتية عن الفيديو (قاعدة منع الخلط)
- **صوتية (Audio/Mic Grid)**: `VoiceRoomPasswordCallback`, `IModuleMainVoiceRoomProvider`, `IModuleVoiceRoomByRankProvider`, `EnterVoiceRoomUtils`, `VoiceRoomInGameTipsDialog`, `VoiceRoomTipsDialog`, `VoiceRoomUserMedalView`, `MainVoiceRoomRecommendListBeanV2`
- **فيديو (Camera/Master-Slave/PK)**: `RtcService`, `ShowRoomPreviewActivity`, `SRLiveRoomNoStateAdapter`, `SRLiveRoomStateAdapter`, `SRMyRecentLiveRoomFragment`, `SRVideoContainerFragment`, `SRVideoFragment`, `vrmdykex`

### VIP (الأدوار والموارد)
- `CarInfoResponse` -> VIP Tiers & Privileges Showcase
- `UserBean` -> VIP Gating / Badge / Entrance Effect
- `MainVoiceRoomRecommendListBeanV2` -> VIP Gating / Badge / Entrance Effect
- `PKUserBean` -> VIP Gating / Badge / Entrance Effect
- `VoiceRoomInfoBean` -> VIP Tiers & Privileges Showcase
- `VoiceRoomRankingUserResponse` -> VIP Gating / Badge / Entrance Effect
- `VoiceRoomUserInfoResponse` -> VIP Tiers & Privileges Showcase
- `VoiceRoomVipResponse` -> VIP Model / Controller

### القنابل وصناديق الحظ (آلية العمل)
- `LuckyBagListResponse` -> 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split)
- `SendLuckyBagPageInfo` -> 1) الإطلاق والشحن (Launch / Recharge Trigger)
- `LuckyBagTimeDownBean` -> 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split)
- `SRLuckyBagService` -> 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split)
- `SRLuckyBagListDialogFragment` -> 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split)
- `SRSendLuckyBagAnimFragment` -> 1) الإطلاق والشحن (Launch / Recharge Trigger)
- `SRSendLuckyBagAnimViewModel` -> 1) الإطلاق والشحن (Launch / Recharge Trigger)
- `SRLuckyBagListViewModel` -> 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split)

### متجر الإطارات والدخوليات (الأدوار والآلية)
- `HonorWallUpdateType` -> 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry)
- `BubbleSvgaView` -> 4) الظهور الفعلي في الغرفة والملف (Room Avatar Frame / Entrance Mount / Bubble)
- `GameWinGoldAmountView` -> 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry)
- `GameWinGoldBubbleView` -> 4) الظهور الفعلي في الغرفة والملف (Room Avatar Frame / Entrance Mount / Bubble)
- `MallBean` -> 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry)
- `VoiceRoomInfoBean` -> 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry)
- `VoiceRoomUserInfoResponse` -> 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry)
- `SRCommonRoomUser` -> 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry)
- `SRCommonRoomViewer` -> متجر الزينة والمظهر (Cosmetic Store / Model)
- `EnterRoomRidesBean` -> 4) الظهور الفعلي في الغرفة والملف (Room Avatar Frame / Entrance Mount / Bubble)

### أبرز ملفات ومراجع `.svga` ومكانها
| المرجع / المسار | الدور | المكان |
| --- | --- | --- |
| `assets/baloot_loading.svga` | Interactive Room / UI Animation | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/countries.json` | Interactive Room / UI Animation | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/cp_mic_seat_anim.svga` | Interactive Room / UI Animation | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/game_start_match.svga` | Interactive Room / UI Animation | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/gift_custom_frame1.svga` | Gift Luxury / Combo Animation | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/gift_custom_frame2.svga` | Gift Luxury / Combo Animation | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/gift_custom_frame3.svga` | Gift Luxury / Combo Animation | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/home_game_match_ing.svga` | Interactive Room / UI Animation | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/home_main_banner.svga` | Interactive Room / UI Animation | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/home_tab_char_checkout.svga` | Interactive Room / UI Animation | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/home_tab_char_not_check.svga` | Interactive Room / UI Animation | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/home_tab_char_on_click.svga` | Interactive Room / UI Animation | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/home_tab_game_checkout.svga` | Interactive Room / UI Animation | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/home_tab_game_not_check.svga` | Interactive Room / UI Animation | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/home_tab_game_on_click.svga` | Interactive Room / UI Animation | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/home_tab_mine_checkout.svga` | Interactive Room / UI Animation | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/home_tab_mine_not_check.svga` | Interactive Room / UI Animation | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/home_tab_mine_on_click.svga` | Interactive Room / UI Animation | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/home_tab_voice_checkout.svga` | Interactive Room / UI Animation | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/home_tab_voice_not_check.svga` | Interactive Room / UI Animation | Triggered via `SVGAParser` in Room or Store Preview |

---

## المخطط الدقيق للغرفة الصوتية: الشاشات، الإعدادات، والأيقونات (`02-decompiled/AUDIO_VOICE_ROOM_BLUEPRINT.md`)
- **الإحصاء**: `307` شاشة/حوار غرفة صوتية | `247` ملف XML | `583` أيقونة/Drawable | `60` عنصر إعدادات وتحكم
- **شبكة المايكات**: Class `VoiceRoomBackgroundActivity` -> `GridLayoutManager(span = 3)` ; Class `VoiceRoomActDialogFragment` -> `GridLayoutManager(span = 2)` ; Class `VoiceRoomGameListDialog` -> `GridLayoutManager(span = 4)` ; Class `VoiceRoomPkStartDialog` -> `GridLayoutManager(span = 3)` ; Class `VoiceRoomCardDialog` -> `GridLayoutManager(span = 4)` ; Class `VoiceRoomFuncV2Dialog` -> `GridLayoutManager(span = 4)`

| شاشة / حوار الغرفة الصوتية | المنطقة | الدور | الـ XML المرتبط |
| --- | --- | --- | --- |
| `AgencyReviewBaseAdapter` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/voiceroom_item_agency_review_base.xml` |
| `ApplyUpMicWaitingFragment` | 1) الشاشة الرئيسية للغرفة الصوتية (Main Voice Room Shell) | Host Accepts/Rejects <-> Listener Requests Mic | `res/layout/voiceroom_empty_with_pic.xml` |
| `BaseLoadingDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/dialog_base_loading.xml` |
| `BaseVoiceRoomGiftViewHolder` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` |
| `BaseVoiceRoomInfoViewHolder` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` |
| `BaseVoiceRoomViewHolder` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/voiceroom_item_voice_room_for_base.xml` |
| `CoinRebateViewModel` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` |
| `EmoticonsItemAdapter` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/voiceroom_item_emoticons_item.xml` |
| `EnterVoiceRoomUtils` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` |
| `ExitVoiceRoomDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/voiceroom_dialog_voice_room_exit.xml` |
| `ExitVoiceRoomPreviewDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/voiceroom_dialog_voice_room_exit_preview.xml` |
| `ExitVoiceRoomViewModel` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` |
| `GameViewModel` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` |
| `IModuleMainVoiceRoomProvider` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` |
| `IModuleVoiceRoomByRankProvider` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` |
| `InviteCpAcceptDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/voiceroom_dialog_invite_cp_accept.xml` |
| `InviteCpProposeDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/voiceroom_dialog_invite_cp_propose.xml` |
| `InviteIntoVoiceRoomAttachment` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` |
| `InviteRewardDetailsAdapter` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/voiceroom_item_invite_reward_details.xml` |
| `InviteUpMicDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/voiceroom_empty_no_list.xml` |
| `InviteUserDetailsAdapter` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/voiceroom_item_invite_user_details.xml` |
| `LuckyDetailsViewModel` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` |

### إعدادات الغرفة الصوتية المكتشفة
- `tv_replace` (XML <TextView>) — `Replace` in `activity_showroom_setting.xml`
- `tv_room_name_icon` (XML <TextView>) — `*` in `activity_showroom_setting.xml`
- `tv_room_name` (XML <TextView>) — `Room Name` in `activity_showroom_setting.xml`
- `tv_debut_voice_room_title_number` (XML <TextView>) — `-` in `activity_showroom_setting.xml`
- `editDebutVoiceRoomTitle` (XML <TextView>) — `Please enter room name` in `activity_showroom_setting.xml`
- `voice_room_tv_room_set_content` (XML <TextView>) — `Notice Content` in `activity_showroom_setting.xml`
- `voice_room_edit_room_set_content` (XML <TextView>) — `Please Enter` in `activity_showroom_setting.xml`
- `voice_room_tv_room_set_content_count` (XML <TextView>) — `0/200` in `activity_showroom_setting.xml`
- `tvOtherSetting` (XML <TextView>) — `Other Settings` in `activity_showroom_setting.xml`
- `clFuncSetBlack` (XML <TextView>) — `Room blacklist` in `activity_showroom_setting.xml`
- `clFuncSetAdmin` (XML <TextView>) — `Room manager` in `activity_showroom_setting.xml`
- `roomBtnRoomSetConfirm` (XML <TextView>) — `Save` in `activity_showroom_setting.xml`
- `tv_title` (XML <TextView>) — `Notice Content` in `dialog_sr_set_room_notice.xml`
- `edit_text` (XML <EditText>) — `Please Enter` in `dialog_sr_set_room_notice.xml`
- `tv_count_tip` (XML <TextView>) — ` / 200` in `dialog_sr_set_room_notice.xml`
- `tv_count` (XML <TextView>) — `0` in `dialog_sr_set_room_notice.xml`
- `tv_confirm` (XML <TextView>) — `Save` in `dialog_sr_set_room_notice.xml`
- `tv_search` (XML <TextView>) — `Search` in `voiceroom_activity_search_room.xml`
- `edt_search` (XML <EditText>) — `Search by ID` in `voiceroom_activity_search_room.xml`
- `tv_filter_room` (XML <TextView>) — `Voice Room` in `voiceroom_activity_search_room.xml`

### أيقونات الغرفة الصوتية حسب المكان
- **1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) (75)**: `@drawable/bg_blur_top_r14`, `@drawable/bg_btn_theme_color_frame`, `@drawable/bg_game_mic_invite`, `@drawable/bg_item_gift_recipient_position`, `@drawable/bg_oval_black40`, `@drawable/bg_pk_button_bg_2`, `@drawable/bg_selector_item_gift_recipient`, `@drawable/bg_sr_141414_r8_a40`, `@drawable/bg_sr_black_a40_bottom_r8`, `@drawable/bg_translate_r12_a20`, `@drawable/bg_voice_room_choose_mic_type`, `@drawable/bg_voice_round_all_black_a30`, `@drawable/bg_voiceroom_apply_up_mic_clean`, `@drawable/bg_voiceroom_roomset_cover_item_select`, `@drawable/bg_voiceroom_roomset_cover_text_select`
- **2) الشريط العلوي (Top Bar / Minimize / Close / Rank) (146)**: `@drawable/bg_000000_r8_a40`, `@drawable/bg_4d000000_r4`, `@mipmap/bg_agency_online_user`, `@mipmap/bg_agency_online_user_noup`, `@mipmap/bg_agency_online_user_upload`, `@drawable/bg_default_cover`, `@drawable/bg_f2f2f2_r8`, `@drawable/bg_gender_all`, `@drawable/bg_label_0000004d_r8`, `@drawable/bg_main_gender_1`, `@mipmap/bg_mine_firstcharge`, `@drawable/bg_pk_result_avatar`, `@drawable/bg_round_all_black_a60`, `@drawable/bg_round_black_r8_a10`, `@drawable/bg_round_ffffff_r16`
- **3) الشريط السفلي (Bottom Toolbar / Gift / Music / More) (105)**: `@drawable/bg_char_edittext_scrollbar`, `@drawable/bg_chat_input`, `@mipmap/bg_default_gift`, `@mipmap/bg_default_gift_right_icon`, `@drawable/bg_dialog_gift_lv_info`, `@drawable/bg_dialog_gift_send`, `@drawable/bg_dialog_gift_send_bord`, `@drawable/bg_emoji_item_select`, `@drawable/bg_f2f2f2_r20`, `@drawable/bg_f4bf14_frame_r36`, `@mipmap/bg_game_list_dialog`, `@mipmap/bg_gift_lucky_amount_1`, `@mipmap/bg_gift_lucky_amount_2`, `@mipmap/bg_gift_lucky_amount_3`, `@mipmap/bg_item_voice_room_msg_for_reward`
- **4) الإعدادات والمؤثرات الصوتية (Settings / BG / Mixer) (155)**: `@drawable/bg_33ffffff_r8`, `@drawable/bg_black_a30_r4`, `@mipmap/bg_buy_vip`, `@mipmap/bg_card_medals`, `@drawable/bg_ccfffd_r8_top`, `@drawable/bg_civ_stroke_d5b269`, `@drawable/bg_cp_state_love`, `@drawable/bg_dialog_edit_user_info`, `@mipmap/bg_dialog_lucky_details_1`, `@mipmap/bg_dialog_lucky_details_2`, `@mipmap/bg_dialog_lucky_details_3`, `@drawable/bg_f5f5f5_r8`, `@mipmap/bg_invite_content_title`, `@drawable/bg_invite_friend_1`, `@drawable/bg_invite_friend_2`
- **5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) (102)**: `@mipmap/ic_invite_friend_1`, `@mipmap/ic_invite_friend_2`, `@mipmap/ic_invite_friend_3`, `@mipmap/ic_invite_friend_arrow`, `@mipmap/ic_invite_reward_two_person`, `@mipmap/ic_sign_task_switch_nor`, `@mipmap/ic_wallet_diamond_icon`, `@mipmap/ic_wallet_gold_icon`, `@mipmap/icon_agency_review_line`, `@mipmap/icon_agency_search_details`, `@mipmap/icon_agency_search_details_del`, `@mipmap/icon_card_medals_icon`, `@mipmap/icon_card_user_info_co_btn`, `@mipmap/icon_days`, `@mipmap/icon_emoticons`

- **نقاط API الغرفة الصوتية**: `[POST] live/mic/reject -> nesgojbt.vmkneqpo.acdywgoj() : rmdnweqx<akwqpsfx<Object>>`, `[POST] voice-room/guild/member/settlement/overdrawSalary -> nesgojbt.vmkneqpo.achnwqgj() : rmdnweqx<akwqpsfx<Object>>`, `[POST] voice-room/guild/member/invite/acceptInvite -> nesgojbt.vmkneqpo.acmdqlxu() : rmdnweqx<akwqpsfx<Object>>`, `[POST] voice-room/mic/down -> nesgojbt.vmkneqpo.acmyhwqu() : rmdnweqx<akwqpsfx<Object>>`, `[POST] voice-room/report/submit -> nesgojbt.vmkneqpo.acmynblt() : rmdnweqx<akwqpsfx<Object>>`, `[POST] voice-room/conf/updateCharmStatus -> nesgojbt.vmkneqpo.acmysblu() : rmdnweqx<akwqpsfx<Object>>`, `[POST] voice-room/getOverallRankingListOfRoom -> nesgojbt.vmkneqpo.acpsgofl() : rmdnweqx<akwqpsfx<iraweftu>>`, `[POST] voice-room/guild/member/messageJump -> nesgojbt.vmkneqpo.acwegolu() : rmdnweqx<iamdkhob.cmnpsoju<ivrynwep>>`, `[POST] live/room/blacklist/add -> nesgojbt.vmkneqpo.acyesfbt() : rmdnweqx<akwqpsfx<Object>>`, `[POST] live/mic/status -> nesgojbt.vmkneqpo.adhwqgfj() : rmdnweqx<akwqpsfx<ryheqgbt.vmkneqpo>>`, `[POST] voice-room/emoji/getEmojiListVO -> nesgojbt.vmkneqpo.adkhejbu() : rmdnweqx<akwqpsfx<ArrayList<EmoticonsResponse>>>`, `[POST] voice-room/pk/roomPkResult -> nesgojbt.vmkneqpo.adynwesg() : rmdnweqx<akwqpsfx<PkResultResponse>>`, `[POST] voice-room/guild/member/pageGuildMember -> nesgojbt.vmkneqpo.akhesgfj() : rmdnweqx<akwqpsfx<ivramyku>>`, `[POST] voice-room/conf/user/list -> nesgojbt.vmkneqpo.amdkgftu() : rmdnweqx<akwqpsfx<mkhqofbl>>`, `[POST] live/mic/clearRequests -> nesgojbt.vmkneqpo.ameqpsol() : rmdnweqx<akwqpsfx<Object>>`

---

## إعادة بناء الخادم الخلفي وصفحات H5 (`02-decompiled/BACKEND_AND_H5_BLUEPRINT.md`)
- **الإجمالي**: `353` مسار API (`UriProvider` + `Retrofit` + `WS`) | `234` نموذج `DTO/Bean/JSONObject` | `71` حدث WebSocket/IM | `106` جدول `switch` | `56` دالة JSBridge
- **المصادقة والترويسات**: `timestamp (VoiceRoomInfoBean)`, `signature (ParamsToJsonInterceptor)`, `timestamp (ParamsToJsonInterceptor)`, `Signature (LicenseResponseHelper)`, `signature (LicenseResponseHelper)`, `sign (LicenseResponseHelper)`, `sign (MainVoiceViewModel)`, `sign (SignTaskDialogFragment)`, `SIGN (SignTaskDialogFragment)`, `sign (SignTaskViewModel)`

### توزيع المسارات حسب الأنظمة
- **3) Live Rooms & Moderation (141)**: `POST guild/member/settlement/overdrawSalary`, `POST guild/member/invite/acceptInvite`, `POST report/submit`, `POST conf/updateCharmStatus`, `POST getOverallRankingListOfRoom`, `POST guild/member/messageJump`
- **8) User Profile, Badges, Levels & Social (74)**: `POST relation/newRelationCount`, `POST honorWall/avatarFrameHonorWallDetail`, `POST checkin/doCheckin`, `POST cp/cpStateInfo`, `POST cp/cpInvite`, `POST honorWall/nameplateHonorWallUpdate`
- **2) Voice/Audio Room, Mic & PK (52)**: `POST mic/reject`, `POST mic/down`, `POST mic/status`, `POST pk/roomPkResult`, `POST mic/clearRequests`, `POST pk/roomPkState`
- **General / Other (22)**: `POST translate`, `GET unreadCount`, `HTTP 200`, `HTTP xlog/`, `HTTP dialog/`, `POST start/info`
- **9) Wallet, Recharge & Agency (20)**: `POST diamond2Gold/diamond2Coins`, `GET diamond/agentExchange/conf`, `POST diamond/agentExchange/exchange`, `POST diamond/withdraw`, `POST diamond/withdrawBeforeCheck`, `POST priceList`
- **11) Rankings, Events & H5 Pages (17)**: `POST inviteReward/pageInviteReward`, `POST invite/getUserInviteInfo`, `POST upload/preSign`, `POST getActivityDesc`, `POST getPrePkWeekRankingData`, `POST getPkOverallRankingList`
- **1) Auth, Account & Security (14)**: `POST loginMethod/facebook`, `POST loginMethod`, `POST password/setPassword`, `POST conf/password/set`, `POST loginMethod/bindGoogle`, `POST decodeIntegrityToken`
- **6) Gifts, Backpack & SVGA (7)**: `POST send/gift`, `POST honorWall/giftHonorWallDesc`, `POST honorWall/giftHonorWallInfo`, `POST list`, `POST honorWall/giftHonorWallUpdate`, `POST honorWall/giftHonorWallSupporters`
- **7) Store (Frames, Entrances & Themes) (2)**: `POST cp/detail/cpPropose`, `POST data/car/info`
- **4) VIP & Noble System (2)**: `POST vip/conf/groupByNameVipConf`, `POST userVip/buyVip`
- **Real-Time Socket / IM (1)**: `WS voice-ws/`
- **5) Bombs, LuckyBoxes & Games (1)**: `POST lucky/reward/detail`

### أكواد رسائل Socket المستعادة (`dexlib2 switch`)
- `rmdnweqx.vmkneqpo`: cases `[2, 3, 4, 5, 6, 7]`
- `adhwqgfj_vmkneqpo.vmkneqpo`: cases `[3585, 3586, 3587, 3588]`
- `ivramyku.run`: cases `[0, 1, 2, 3, 4, 5, 6, 7, 8, 9]`
- `vmkneqpo.run`: cases `[0, 1, 2, 3, 4, 5, 6, 7, 8, 9]`
- `vmkneqpo.adhwqgfj`: cases `[1, 2, 3, 4, 5, 6]`
- `rayksgxt.onClick`: cases `[0, 1, 2, 3, 4, 5, 6, 7, 8, 9]`
- `vmkneqpo.run`: cases `[0, 1]`
- `vrmdykex.fromBundle`: cases `[17, 18, 21, 22, 27]`

### جسر صفحات H5 والـ WebView
- **JS Bridges**: `H5WebActivity.void enterVoiceRoom()`, `H5WebActivity.void exitActivity()`, `H5WebActivity.void getConfig()`, `H5WebActivity.void getLangCode()`, `H5WebActivity.void getVersion()`, `H5WebActivity.void goActivity()`, `H5WebActivity.void goCPDetail()`, `H5WebActivity.void goNewH5WebActivity()`, `H5WebActivity.void goOtherUserInfo()`, `H5WebActivity.void isFullScreen()`
- **H5 Endpoints/URLs**: `about:blank`, `https://www.google.com.hk/imgres?q=%E5%8E%9F%E7%A5%9E%E5%A4%B4%E5%83%8F&imgurl=https%3A%2F%2Fmedia.9game.cn%2Fgamebase%2F2021%2F12%2F30%2F230336739.jpg&imgrefurl=https%3A%2F%2Fwww.9game.cn%2Fyuanshen%2F5749901.html&docid=YUocAsx`, `https://www.google.com.hk/imgres?q=%E5%8E%9F%E7%A5%9E%E5%A4%B4%E5%83%8F&imgurl=https%3A%2F%2Fi.bobopic.com%2Ftx_bobopic%2F117327137_touxiang_bobopic.jpg&imgrefurl=https%3A%2F%2Fbobopic.com%2Ftouxiang-arlecchino-peruere.html&doci`, `https://www.google.com.hk/imgres?q=%E5%8E%9F%E7%A5%9E%E5%A4%B4%E5%83%8F&imgurl=https%3A%2F%2Fimg2.wxcha.com%2Fm00%2F4a%2F25%2F46ca41649efbb8456dbb75575f6b97e7.jpg&imgrefurl=https%3A%2F%2Fwww.wxcha.com%2Ftouxiang%2F74698.html&doc`

---

## نواة الخادم الخلفي الحقيقي المولّدة تلقائياً (`05-real-backend-starter/`)
- **المكوّنات**: Node.js + Express + `better-sqlite3` (21 SQL tables) + JWT Auth + WebSocket (`/ws`) + Local H5 (1 pages) مع ربط `353` مسار API.

---

# خريطة الـ APIs، نماذج البيانات، وقواعد التخزين — com.bufallobill.pikatburungributmerdu

## 1. الروابط المكتشفة (36)
### أ) روابط الخلفية المحتملة للتطبيق (30)
- `https://waawlive.tos-ap-southeast-1.volces.com/download/beauty/Android/Effect.zip`
- `https://play.google.com/store/apps/details?id=`
- `https://wa.me/`
- `http://wannos.127.net/lbs`
- `https://nosup-hz1.127.net`
- `https://dev-fqs.sudden.ltd/`
- `https://dev-fqs.sud.ltd/`
- `https://dev-fqs-os.sudden.ltd/`
- `https://dev-fqs.sudcdn.ltd/`
- `https://dev-fqs.sudcdn.cloud/`
- `https://fat-fqs.sudden.ltd/`
- `https://fat-fqs.sud.ltd/`
- `https://fat-fqs-os.sudden.ltd/`
- `https://fat-fqs.sudcdn.ltd/`
- `https://fat-fqs.sudcdn.cloud/`
- `https://sim-fqs.sudden.ltd/`
- `https://sim-fqs.sud.ltd/`
- `https://sim-fqs-os.sudden.ltd/`
- `https://sim-fqs.sudcdn.ltd/`
- `https://sim-fqs.sudcdn.cloud/`
- `https://fqs.sudden.ltd/`
- `https://fqs.sud.ltd/`
- `https://fqs-os.sudden.ltd/`
- `https://fqs.sudcdn.ltd/`
- `https://fqs.sudcdn.cloud/`
- `https://mgp.sud.tech/`
- `https://tos.waawlive.com/config/domain.conf`
- `https://waawlive.tos-ap-southeast-1.volces.com/config/domain.conf`
- `https://waawlive.oss-me-east-1.aliyuncs.com/config/domain.conf`
- `https://waawlive-1387463182.cos.ap-jakarta.myqcloud.com/config/domain.conf`

### ب) روابط WebSocket (0)
- None

### ج) روابط SDKs الخارجية (6)
- `https://lbs.netease.im/lbs/conf.jsp`
- `https://github.com/TooTallNate/Java-WebSocket/wiki/Lost-connection-detection`
- `https://developers.facebook.com/docs/android/troubleshooting/#faq_267321845055988`
- `https://facebook.com`
- `https://developers.facebook.com/docs/android/getting-started#client-token`
- `https://developers.facebook.com/docs/app-events/getting-started-app-events-android#disable-auto-events.`

## 2. واجهات Retrofit / HTTP (618)
- `[POST] data/translate -> com.example.module_net.http.cmnpsoju.ameqpsol() : rmdnweqx<iamdkhob.cmnpsoju<imykhjxu>>`
- `[POST] user/loginMethod/facebook -> com.example.module_net.http.cmnpsoju.ivramyku() : rmdnweqx<iamdkhob.cmnpsoju<Object>>`
- `[GET] notif/unreadCount -> com.example.module_net.http.cmnpsoju.rayksgxt() : rmdnweqx<iamdkhob.cmnpsoju<rmkwqpsb>>`
- `[POST] user/relation/newRelationCount -> nesgojbt.vmkneqpo.acdnwqpo() : rmdnweqx<iamdkhob.cmnpsoju<vahqsobl>>`
- `[POST] live/mic/reject -> nesgojbt.vmkneqpo.acdywgoj() : rmdnweqx<akwqpsfx<Object>>`
- `[POST] voice-room/guild/member/settlement/overdrawSalary -> nesgojbt.vmkneqpo.achnwqgj() : rmdnweqx<akwqpsfx<Object>>`
- `[POST] activity/inviteReward/pageInviteReward -> nesgojbt.vmkneqpo.achqslxu() : rmdnweqx<akwqpsfx<mykqpfbt>>`
- `[POST] voice-room/guild/member/invite/acceptInvite -> nesgojbt.vmkneqpo.acmdqlxu() : rmdnweqx<akwqpsfx<Object>>`
- `[POST] voice-room/mic/down -> nesgojbt.vmkneqpo.acmyhwqu() : rmdnweqx<akwqpsfx<Object>>`
- `[POST] voice-room/report/submit -> nesgojbt.vmkneqpo.acmynblt() : rmdnweqx<akwqpsfx<Object>>`
- `[POST] voice-room/conf/updateCharmStatus -> nesgojbt.vmkneqpo.acmysblu() : rmdnweqx<akwqpsfx<Object>>`
- `[POST] user/honorWall/avatarFrameHonorWallDetail -> nesgojbt.vmkneqpo.acnwqgtu() : rmdnweqx<akwqpsfx<irmysgfb>>`
- `[POST] voice-room/getOverallRankingListOfRoom -> nesgojbt.vmkneqpo.acpsgofl() : rmdnweqx<akwqpsfx<iraweftu>>`
- `[POST] voice-room/guild/member/messageJump -> nesgojbt.vmkneqpo.acwegolu() : rmdnweqx<iamdkhob.cmnpsoju<ivrynwep>>`
- `[POST] live/room/blacklist/add -> nesgojbt.vmkneqpo.acyesfbt() : rmdnweqx<akwqpsfx<Object>>`
- `[POST] activity/invite/getUserInviteInfo -> nesgojbt.vmkneqpo.acynesft() : rmdnweqx<akwqpsfx<rhneqgoj>>`
- `[POST] live/mic/status -> nesgojbt.vmkneqpo.adhwqgfj() : rmdnweqx<akwqpsfx<ryheqgbt.vmkneqpo>>`
- `[POST] user/checkin/doCheckin -> nesgojbt.vmkneqpo.adkeqplt() : rmdnweqx<akwqpsfx<Boolean>>`
- `[POST] voice-room/emoji/getEmojiListVO -> nesgojbt.vmkneqpo.adkhejbu() : rmdnweqx<akwqpsfx<ArrayList<EmoticonsResponse>>>`
- `[POST] user/cp/cpStateInfo -> nesgojbt.vmkneqpo.adyhqbxt() : rmdnweqx<akwqpsfx<ivmyhnfx>>`
- `[POST] voice-room/pk/roomPkResult -> nesgojbt.vmkneqpo.adynwesg() : rmdnweqx<akwqpsfx<PkResultResponse>>`
- `[POST] voice-room/guild/member/pageGuildMember -> nesgojbt.vmkneqpo.akhesgfj() : rmdnweqx<akwqpsfx<ivramyku>>`
- `[POST] wallet/diamond2Gold/diamond2Coins -> nesgojbt.vmkneqpo.akhnglxt() : rmdnweqx<akwqpsfx<List<vayknqxu>>>`
- `[POST] app/start/info -> nesgojbt.vmkneqpo.akwqpsfx() : rmdnweqx<akwqpsfx<icknpfbx>>`
- `[POST] voice-room/conf/user/list -> nesgojbt.vmkneqpo.amdkgftu() : rmdnweqx<akwqpsfx<mkhqofbl>>`
- `[GET] wallet/diamond/agentExchange/conf -> nesgojbt.vmkneqpo.amdnobxt() : rmdnweqx<akwqpsfx<cykhnqbl>>`
- `[POST] user/cp/cpInvite -> nesgojbt.vmkneqpo.amdpsojb() : rmdnweqx<akwqpsfx<Object>>`
- `[POST] live/mic/clearRequests -> nesgojbt.vmkneqpo.ameqpsol() : rmdnweqx<akwqpsfx<Object>>`
- `[POST] voice-room/luckyBag/getGiftLuckyBagInfo -> nesgojbt.vmkneqpo.amkpfblt() : rmdnweqx<akwqpsfx<SendLuckyBagPageInfo>>`
- `[POST] voice-room/conf/user/list -> nesgojbt.vmkneqpo.amkqsglt() : rmdnweqx<akwqpsfx<mkhqofbl>>`
- `[POST] user/honorWall/nameplateHonorWallUpdate -> nesgojbt.vmkneqpo.amkwslxt() : rmdnweqx<akwqpsfx<dyhsfjxt>>`
- `[POST] voice-room/getGameNewCode -> nesgojbt.vmkneqpo.aneqpofl() : rmdnweqx<akwqpsfx<dnqpsglx>>`
- `[POST] live/room/manager/add/{liveRoomId}/{managerUserId} -> nesgojbt.vmkneqpo.anwgbxtu() : rmdnweqx<akwqpsfx<Object>>`
- `[POST] voice-room/pk/roomPkState -> nesgojbt.vmkneqpo.ayhpflxt() : rmdnweqx<akwqpsfx<RoomPkStateBean>>`
- `[POST] voice-room/guild/member/searchParticipant -> nesgojbt.vmkneqpo.aykeqsjl() : rmdnweqx<akwqpsfx<rykwepso>>`
- `[POST] user/relation/follow -> nesgojbt.vmkneqpo.aynpsbtu() : rmdnweqx<iamdkhob.cmnpsoju<idwesgbx>>`
- `[POST] voice-room/guild/member/settlement/getCurrentBrief -> nesgojbt.vmkneqpo.cdhnwfbx() : rmdnweqx<akwqpsfx<hnqsgjbt>>`
- `[POST] user/honorWall/rideHonorWallUpdate -> nesgojbt.vmkneqpo.cdykepjx() : rmdnweqx<akwqpsfx<ryqsgofu>>`
- `[POST] user/honorWall/medalHonorWallDetail -> nesgojbt.vmkneqpo.cdykhepx() : rmdnweqx<akwqpsfx<vakesoft>>`
- `[POST] live/room/search -> nesgojbt.vmkneqpo.cdykwstu() : rmdnweqx<akwqpsfx<SRCommonRoomInfoBean>>`
- `[POST] user/black/blockStatus/{userId} -> nesgojbt.vmkneqpo.chnesblu() : rmdnweqx<akwqpsfx<rayksgxt>>`
- `[POST] user/notify/notifyList -> nesgojbt.vmkneqpo.cmdhsobu() : rmdnweqx<iamdkhob.cmnpsoju<icdkqoxt>>`
- `[POST] voice-room/voice/room/privilege/market/items/pageMallItem -> nesgojbt.vmkneqpo.cmdkheqj() : rmdnweqx<akwqpsfx<iveqsgju>>`
- `[POST] voice-room/conf/assignGameRoom -> nesgojbt.vmkneqpo.cmdkhqlt() : rmdnweqx<akwqpsfx<myweqsfj>>`
- `[POST] voiceroom/voiceRoomBackground/uploadCustomizedBg -> nesgojbt.vmkneqpo.cmdkqsjb() : rmdnweqx<akwqpsfx<acyesfbt>>`
- `[POST] voice-room/queryUserRoom -> nesgojbt.vmkneqpo.cmhnepox() : rmdnweqx<akwqpsfx<imdhwpsu>>`
- `[POST] voice-room/voice/room/privilege/market/items/payItem -> nesgojbt.vmkneqpo.cmkhnwgf() : rmdnweqx<akwqpsfx<BuyBaseResponse>>`
- `[POST] voice-room/mic/muteUser -> nesgojbt.vmkneqpo.cmkhwflx() : rmdnweqx<akwqpsfx<Object>>`
- `[POST] wallet/diamond/agentExchange/exchange -> nesgojbt.vmkneqpo.cmkqpolu() : rmdnweqx<akwqpsfx<rwefjblt>>`
- `[POST] voice-room/querySettlementIncomeDescV2 -> nesgojbt.vmkneqpo.cmkwpsfu() : rmdnweqx<akwqpsfx<irdyhqob>>`
- `[POST] live/quitLive -> nesgojbt.vmkneqpo.cmnpsoju() : rmdnweqx<akwqpsfx<Object>>`
- `[POST] voice-room/enterV2 -> nesgojbt.vmkneqpo.cmpsfbxt() : rmdnweqx<akwqpsfx<VoiceRoomInfoBean>>`
- `[POST] voice-room/luckyBag/luckBagReceiveResult -> nesgojbt.vmkneqpo.cmykgofl() : rmdnweqx<akwqpsfx<mynwsgxu>>`
- `[POST] gift/send/gift -> nesgojbt.vmkneqpo.cmykqsjt() : rmdnweqx<akwqpsfx<iadpbltu>>`
- `[POST] user/loginMethod -> nesgojbt.vmkneqpo.cmywepol() : rmdnweqx<iamdkhob.cmnpsoju<ameqpsol>>`
- `[POST] voice-room/guildInfo/masterSalary -> nesgojbt.vmkneqpo.cnepjltu() : rmdnweqx<akwqpsfx<AgencyMasterSalaryInfoResponse>>`
- `[POST] appLog/upload/preSign -> nesgojbt.vmkneqpo.cneqgoft() : rmdnweqx<akwqpsfx<keqpflxu>>`
- `[POST] user/black/checkUserRelation -> nesgojbt.vmkneqpo.cnwepblu() : rmdnweqx<akwqpsfx<ivacdwgj>>`
- `[POST] user/honorWall/giftHonorWallDesc -> nesgojbt.vmkneqpo.cwegjlxu() : rmdnweqx<akwqpsfx<ircdkpjt>>`
- `[POST] voice-room/recommend/game/recommendList -> nesgojbt.vmkneqpo.cyhsgfjx() : rmdnweqx<akwqpsfx<rcdeqgof>>`
- `[POST] voice-room/ownerRebate/info -> nesgojbt.vmkneqpo.cyhsoblu() : rmdnweqx<akwqpsfx<ivknsgbu>>`
- `[POST] voice-room/conf/clear/room-charm -> nesgojbt.vmkneqpo.cykhnqbl() : rmdnweqx<akwqpsfx<Object>>`
- `[POST] voice-room/guild/member/apply/applyQuery -> nesgojbt.vmkneqpo.cykhqpso() : rmdnweqx<akwqpsfx<rachnptu>>`
- `[POST] live/closeLive -> nesgojbt.vmkneqpo.cyknegbt() : rmdnweqx<akwqpsfx<ryheqgbt.cmnpsoju>>`
- `[POST] wallet/diamond/withdraw -> nesgojbt.vmkneqpo.cykqpgfx() : rmdnweqx<akwqpsfx<Object>>`
- `[POST] user/notify/officialNotifyList -> nesgojbt.vmkneqpo.dhnpfblu() : rmdnweqx<akwqpsfx<rdwepgjb>>`
- `[POST] voice-room/guild/wallet/transfer -> nesgojbt.vmkneqpo.dhwegblx() : rmdnweqx<akwqpsfx<Object>>`
- `[POST] user/cp/detail/cpHandle -> nesgojbt.vmkneqpo.dkhefjbx() : rmdnweqx<akwqpsfx<Object>>`
- `[POST] live/openLiveCheck -> nesgojbt.vmkneqpo.dkhnqsfb() : rmdnweqx<akwqpsfx<ryheqgbt.ivramyku>>`
- `[POST] voice-room/readyGame -> nesgojbt.vmkneqpo.dkqpsgfu() : rmdnweqx<iamdkhob.cmnpsoju<Object>>`
- `[POST] wallet/diamond/withdrawBeforeCheck -> nesgojbt.vmkneqpo.dkqsgfxu() : rmdnweqx<akwqpsfx<AgencyWithdrawBeforeCheckResponse>>`
- `[POST] user/cp/rank/cpRank -> nesgojbt.vmkneqpo.dnqpsglx() : rmdnweqx<akwqpsfx<rcwepsjb>>`
- `[POST] user/setting/feedback -> nesgojbt.vmkneqpo.dnwesjlx() : rmdnweqx<iamdkhob.cmnpsoju<Object>>`
- `[POST] live/room/onlineUsers -> nesgojbt.vmkneqpo.dsofjblt() : rmdnweqx<akwqpsfx<vrmdykex>>`
- `[POST] user/honorWall/giftHonorWallInfo -> nesgojbt.vmkneqpo.dyheoblu() : rmdnweqx<akwqpsfx<irayejlu>>`
- `[POST] gift/send/gift -> nesgojbt.vmkneqpo.dyhqpsxu() : rmdnweqx<akwqpsfx<iramdesf>>`
- `[POST] user/black/blockList -> nesgojbt.vmkneqpo.dyhsfjxt() : rmdnweqx<iamdkhob.cmnpsoju<icmdnblx>>`
- `[POST] voice-room/badge/showBadge -> nesgojbt.vmkneqpo.dykhepgf() : rmdnweqx<akwqpsfx<List<String>>>`
- `[POST] voice-room/guild/wallet/withdraw -> nesgojbt.vmkneqpo.dykhpgtu() : rmdnweqx<akwqpsfx<Object>>`
- `[POST] voice-room/startGame -> nesgojbt.vmkneqpo.dynepgxu() : rmdnweqx<iamdkhob.cmnpsoju<Object>>`
- `[POST] user/honorWall/medalHonorWallInfo -> nesgojbt.vmkneqpo.hnqsgjbt() : rmdnweqx<akwqpsfx<icmykgfx>>`
- `[POST] live/room/blacklist/list -> nesgojbt.vmkneqpo.iacdnejl() : rmdnweqx<akwqpsfx<vrmdykex>>`
- `[POST] user/black/unBlockUser -> nesgojbt.vmkneqpo.iacmhnbl() : rmdnweqx<iamdkhob.cmnpsoju<Object>>`
- `[POST] user/cp/rank/firstCpRank -> nesgojbt.vmkneqpo.iadhwegf() : rmdnweqx<akwqpsfx<cmkwpsfu>>`
- `[POST] app/bootIndexInfo -> nesgojbt.vmkneqpo.iadpbltu() : rmdnweqx<iamdkhob.cmnpsoju<vmnepjlt>>`
- `[POST] live/room/info/{id} -> nesgojbt.vmkneqpo.iadyhgfj() : rmdnweqx<akwqpsfx<SRCommonRoomInfoBean>>`
- `[POST] user/password/setPassword -> nesgojbt.vmkneqpo.iamdjlxu() : rmdnweqx<akwqpsfx<Object>>`
- `[POST] voice-room/follow/list -> nesgojbt.vmkneqpo.iamdkhob() : rmdnweqx<akwqpsfx<com.net.retrofit.bean.cmnpsoju>>`
- `[POST] live/openLive -> nesgojbt.vmkneqpo.iamdwpsu() : rmdnweqx<akwqpsfx<SRCommonRoomInfoBean>>`
- `[POST] recharge/priceList -> nesgojbt.vmkneqpo.iamhqsgx() : rmdnweqx<iamdkhob.cmnpsoju<List<PriceListBean>>>`
- `[POST] user/banner/boot -> nesgojbt.vmkneqpo.iamywgbx() : rmdnweqx<akwqpsfx<List<ivhgbltu>>>`
- `[POST] voice-room/guild/member/apply/submitApply -> nesgojbt.vmkneqpo.icdkhsol() : rmdnweqx<akwqpsfx<Object>>`
- `[POST] voice-room/badge/touchBadge -> nesgojbt.vmkneqpo.icdkqoxt() : rmdnweqx<akwqpsfx<Object>>`
- `[POST] live/mic/selfControl -> nesgojbt.vmkneqpo.icdkwqgj() : rmdnweqx<akwqpsfx<Object>>`
- `[POST] voiceroom/voiceRoomBackground/listV2 -> nesgojbt.vmkneqpo.icdwojbx() : rmdnweqx<akwqpsfx<irdhweju>>`
- `[POST] voice-room/search/room -> nesgojbt.vmkneqpo.icdyhqxu() : rmdnweqx<akwqpsfx<dkhefjbx>>`
- `[POST] user/cp/detail/cpPropose -> nesgojbt.vmkneqpo.icdysgbt() : rmdnweqx<akwqpsfx<Object>>`
- `[POST] voice-room/luckyBag/luckBagList -> nesgojbt.vmkneqpo.ichnqpsf() : rmdnweqx<akwqpsfx<List<LuckyBagListResponse>>>`
- `[POST] voice-room/guild/editGuild -> nesgojbt.vmkneqpo.icknpfbx() : rmdnweqx<akwqpsfx<Object>>`
- `[POST] agent/give/gold -> nesgojbt.vmkneqpo.icmdkgjl() : rmdnweqx<akwqpsfx<Object>>`
- `[POST] live/mic/request -> nesgojbt.vmkneqpo.icmdnblx() : rmdnweqx<akwqpsfx<SRQueueChatResult>>`
- `[POST] voice-room/conf/password/set -> nesgojbt.vmkneqpo.icmykgfx() : rmdnweqx<akwqpsfx<Object>>`
- `[POST] wallet/gold/queryCoinsDetails -> nesgojbt.vmkneqpo.icmykwof() : rmdnweqx<akwqpsfx<cyhsgfjx>>`
- `[POST] voice-room/report/submit -> nesgojbt.vmkneqpo.icmypjxt() : rmdnweqx<akwqpsfx<Object>>`
- `[POST] user/relation/followers -> nesgojbt.vmkneqpo.icweqftu() : rmdnweqx<iamdkhob.cmnpsoju<rhqgofbl>>`
- `[POST] user/badge/showBadgeWithNumber -> nesgojbt.vmkneqpo.idhweqsl() : rmdnweqx<akwqpsfx<Map<String, Integer>>>`
- `[POST] activity/getActivityDesc -> nesgojbt.vmkneqpo.idwesgbx() : rmdnweqx<akwqpsfx<vdneqflu>>`
- `[POST] voice-room/pk/roomPkRecordList -> nesgojbt.vmkneqpo.idykesfl() : rmdnweqx<akwqpsfx<vmdpfblx>>`
- `[POST] voice-room/privilege/user/knapsack/useItem -> nesgojbt.vmkneqpo.idynwqps() : rmdnweqx<akwqpsfx<Object>>`
- `[POST] voice-room/mic/request/process -> nesgojbt.vmkneqpo.idywqpfx() : rmdnweqx<akwqpsfx<Object>>`
- `[POST] live/mic/kickUser -> nesgojbt.vmkneqpo.ihpsofjb() : rmdnweqx<akwqpsfx<Object>>`
- `[POST] wallet/withdraw/selectedWithdrawWay -> nesgojbt.vmkneqpo.ihqpsolt() : rmdnweqx<akwqpsfx<AgencyWithdrawWayListResponse>>`
- `[POST] user/black/blockUser -> nesgojbt.vmkneqpo.ikhnpslt() : rmdnweqx<iamdkhob.cmnpsoju<Object>>`
- `[POST] user/image/userVideo -> nesgojbt.vmkneqpo.ikhwpfjl() : rmdnweqx<akwqpsfx<iamdkhob.myweqsfj>>`
- `[POST] voice-room/guildInfo/masterData -> nesgojbt.vmkneqpo.ikhwqplt() : rmdnweqx<akwqpsfx<AgencyMasterDataInfoResponse>>`
- `[POST] voice-room/mic/unBanMuteUser -> nesgojbt.vmkneqpo.imdhwpsu() : rmdnweqx<akwqpsfx<Object>>`
- `[POST] user/loginMethod/bindGoogle -> nesgojbt.vmkneqpo.imdkhjlx() : rmdnweqx<iamdkhob.cmnpsoju<Object>>`
- `[POST] user/honorWall/nameplateHonorWallInfo -> nesgojbt.vmkneqpo.imdpgltu() : rmdnweqx<akwqpsfx<cmhnepox>>`
- `[POST] user/honorWall/avatarFrameHonorWallInfo -> nesgojbt.vmkneqpo.imdwqblu() : rmdnweqx<akwqpsfx<iamdkhob.rcwepsjb>>`
- `[POST] user/setRankingListHiddenSwitch -> nesgojbt.vmkneqpo.imepsfbx() : rmdnweqx<akwqpsfx<Object>>`

## 3. نماذج DTOs (184)
### `com.example.common.utils.domain.DomainAnnouncementBean`
- `endTime: String (@SerializedName("endTime"))`
- `localContent: String (@SerializedName("localContent"))`
- `localTitle: String (@SerializedName("localTitle"))`
- `startTime: String (@SerializedName("startTime"))`

### `com.example.common.utils.domain.SwitchDomainAssign`
- `domain: String (@SerializedName("domain"))`

### `com.example.common.utils.domain.SwitchDomainAuto`
- `domains: List<String> (@SerializedName("domains"))`

### `com.example.common.utils.domain.SwitchDomainDataBean`
- `assign: SwitchDomainAssign (@SerializedName("assign"))`
- `method: String (@SerializedName("method"))`
- `user: SwitchDomainUser (@SerializedName("user"))`

### `com.example.common.utils.domain.SwitchDomainUser`
- `domain: String (@SerializedName("domain"))`
- `uid: String (@SerializedName("uid"))`

### `com.example.common.utils.log.vmkneqpo`
- `fileName: String (@SerializedName("fileName"))`
- `fileSize: long (@SerializedName("fileSize"))`
- `lastModifiedAt: long (@SerializedName("lastModifiedAt"))`
- `md5: String (@SerializedName("md5"))`

### `com.example.common.widget.AvatarView`
- `avatarUrl: String (@SerializedName("avatarUrl"))`
- `frameUrl: String (@SerializedName("frameUrl"))`
- `headCustomized: Boolean (@SerializedName("headCustomized"))`
- `nick: String (@SerializedName("nick"))`
- `userId: String (@SerializedName("userId"))`

### `com.example.common.widget.UserIdView`
- `cuteId: String (@SerializedName("cuteId"))`
- `isCute: String (@SerializedName("isCute"))`
- `levelResource: String (@SerializedName("levelResource"))`
- `userId: String (@SerializedName("userId"))`

### `com.example.common.widget.VoiceRoomUserMedalView`
- `picUrl: String (@SerializedName("picUrl"))`
- `view: View (@SerializedName("view"))`

### `com.example.module_net.response.CallBean`
- `anchorUserId: long (@SerializedName("anchorUserId"))`
- `callCost: int (@SerializedName("callCost"))`
- `callIncomeGold: int (@SerializedName("callIncomeGold"))`
- `createdAt: String (@SerializedName("createdAt"))`
- `diamondIncome: double (@SerializedName("diamondIncome"))`
- `duration: long (@SerializedName("duration"))`
- `free: boolean (@SerializedName("free"))`
- `freeDuration: long (@SerializedName("freeDuration"))`
- `fromMatch: int (@SerializedName("fromMatch"))`
- `fromUserId: long (@SerializedName("fromUserId"))`
- `giftCost: int (@SerializedName("giftCost"))`
- `goldPrice: int (@SerializedName("goldPrice"))`
- `hangUpType: int (@SerializedName("hangUpType"))`
- `mute: boolean (@SerializedName("mute"))`
- `payUserId: long (@SerializedName("payUserId"))`
- `roomId: String (@SerializedName("roomId"))`
- `status: int (@SerializedName("status"))`
- `strategyId: String (@SerializedName("strategyId"))`
- `toUserId: long (@SerializedName("toUserId"))`
- `videoPath: String (@SerializedName("videoPath"))`

### `com.example.module_net.response.CallDialBean`
- `data: CallDialDataBean (@SerializedName("data"))`

### `com.example.module_net.response.CallDialDataBean`
- `call: CallBean (@SerializedName("call"))`
- `fromUser: UserBean (@SerializedName("fromUser"))`
- `toUser: UserBean (@SerializedName("toUser"))`

### `com.example.module_net.response.CallHangUpDataBean`
- `call: CallBean (@SerializedName("call"))`
- `reason: String (@SerializedName("reason"))`

### `com.example.module_net.response.CallPickDataUpBean`
- `call: CallBean (@SerializedName("call"))`
- `fromUser: UserBean (@SerializedName("fromUser"))`
- `needToRecordAnchorStream: Boolean (@SerializedName("needToRecordAnchorStream"))`
- `streamRecordDuration: Integer (@SerializedName("streamRecordDuration"))`
- `toUser: UserBean (@SerializedName("toUser"))`
- `token: String (@SerializedName("token"))`

### `com.example.module_net.response.CarInfoResponse`
- `avatar: String (@SerializedName("avatar"))`
- `bdlogo: String (@SerializedName("bdlogo"))`
- `beautyId: boolean (@SerializedName("beautyId"))`
- `charmLevelPicUrl: String (@SerializedName("charmLevelPicUrl"))`
- `cuteId: String (@SerializedName("cuteId"))`
- `guildName: String (@SerializedName("guildName"))`
- `guildRoleLogo: String (@SerializedName("guildRoleLogo"))`
- `headType: String (@SerializedName("headType"))`
- `inRoom: Boolean (@SerializedName("inRoom"))`
- `isGuildMaster: String (@SerializedName("isGuildMaster"))`
- `levelPicList: List<String> (@SerializedName("levelPicList"))`
- `levelResource: String (@SerializedName("levelResource"))`
- `medals: List<String> (@SerializedName("medals"))`
- `nameplateList: List<String> (@SerializedName("nameplateList"))`
- `noVipDefaultCoverUrl: String (@SerializedName("noVipDefaultCoverUrl"))`
- `roomCover: String (@SerializedName("roomCover"))`
- `roomId: String (@SerializedName("roomId"))`
- `userRole: String (@SerializedName("userRole"))`
- `vipCoverUrl: String (@SerializedName("vipCoverUrl"))`
- `vipExpireDate: String (@SerializedName("vipExpireDate"))`
- `vipLevel: Integer (@SerializedName("vipLevel"))`
- `vipLevelUrl: String (@SerializedName("vipLevelUrl"))`
- `wealthLevelPicUrl: String (@SerializedName("wealthLevelPicUrl"))`

### `com.example.module_net.response.ChannelBean`
- `channel: ChannelXBean (@SerializedName("channel"))`
- `price: PriceBean (@SerializedName("price"))`

### `com.example.module_net.response.ChannelXBean`
- `channelName: String (@SerializedName("channelName"))`
- `currency: String (@SerializedName("currency"))`
- `discountText: String (@SerializedName("discountText"))`
- `displayName: String (@SerializedName("displayName"))`
- `exchangeRate: String (@SerializedName("exchangeRate"))`
- `iapPlanId: String (@SerializedName("iapPlanId"))`
- `iapProductId: String (@SerializedName("iapProductId"))`
- `icon: String (@SerializedName("icon"))`
- `payTypeVOList: ArrayList<PayTypeVOListBean> (@SerializedName("payTypeVOList"))`

### `com.example.module_net.response.ChatGiftUnlockBean`
- `icon: String (@SerializedName("icon"))`
- `name: String (@SerializedName("name"))`
- `price: String (@SerializedName("value"))`

### `com.example.module_net.response.CheckAppUpdateBean`
- `dayFirstOpen: Boolean (@SerializedName("dayFirstOpen"))`
- `fileSize: String (@SerializedName("fileSize"))`
- `forceUpdate: Boolean (@SerializedName("forceUpdate"))`
- `latest: Boolean (@SerializedName("latest"))`
- `latestVersion: String (@SerializedName("latestVersion"))`
- `remark: String (@SerializedName("remark"))`

### `com.example.module_net.response.Data`
- `payInfo: String (@SerializedName("payInfo"))`

### `com.example.module_net.response.GameGroupBean`
- `list: List<GameItemBean> (@SerializedName("list"))`
- `name: String (@SerializedName("name"))`

### `com.example.module_net.response.GameGroupResponse`
- `inside: List<GameGroupBean> (@SerializedName("inside"))`

### `com.example.module_net.response.GameItemBean`
- `badgeIcon: String (@SerializedName("badgeIcon"))`
- `channel: String (@SerializedName("channel"))`
- `code: String (@SerializedName("code"))`
- `enableRank: Boolean (@SerializedName("enableRank"))`
- `icon: String (@SerializedName("icon"))`
- `name: String (@SerializedName("name"))`
- `rankIconOffsetX: Integer (@SerializedName("rankIconOffsetX"))`
- `rankIconOffsetY: Integer (@SerializedName("rankIconOffsetY"))`

### `com.example.module_net.response.GameResponse`
- `inSideGames: List<GameItemBean> (@SerializedName("inSideGames"))`
- `outSideGames: List<GameItemBean> (@SerializedName("outSideGames"))`

### `com.example.module_net.response.ImageBean`
- `height: int (@SerializedName("height"))`
- `thumbnailUrl: String (@SerializedName("thumbnailUrl"))`
- `video: int (@SerializedName("video"))`
- `width: int (@SerializedName("width"))`
- `resourcePath: String (@SerializedName("resourcePath"))`
- `image: String (@SerializedName("image"))`
- `largeImage: String (@SerializedName("largeImage"))`
- `isCheckout: Boolean (@SerializedName("isCheckout"))`

### `com.example.module_net.response.PayInfoResponse`
- `channel: String (@SerializedName("channel"))`
- `data: Data (@SerializedName("data"))`
- `paymentId: Long (@SerializedName("paymentId"))`

### `com.example.module_net.response.PayTypeVOListBean`
- `isChoose: boolean (@SerializedName("isChoose"))`
- `payType: String (@SerializedName("payType"))`
- `payTypeIcon: String (@SerializedName("payTypeIcon"))`
- `payTypeName: String (@SerializedName("payTypeName"))`

### `com.example.module_net.response.PriceBean`
- `currency: String (@SerializedName("currency"))`
- `money: String (@SerializedName("money"))`
- `symbol: String (@SerializedName("symbol"))`

### `com.example.module_net.response.PriceListBean`
- `bonus: int (@SerializedName("bonus"))`
- `channelList: ArrayList<ChannelBean> (@SerializedName("channelList"))`
- `discountText: String (@SerializedName("discountText"))`
- `durationDay: int (@SerializedName("durationDay"))`
- `firstGoldBonus: int (@SerializedName("firstGoldBonus"))`
- `gold: int (@SerializedName("gold"))`
- `iapPlanId: String (@SerializedName("iapPlanId"))`
- `iapProductId: String (@SerializedName("iapProductId"))`
- `isCheckout: boolean (@SerializedName("isCheckout"))`
- `money: String (@SerializedName("money"))`
- `name: String (@SerializedName("name"))`
- `payChannel: String (@SerializedName("payChannel"))`
- `recommended: int (@SerializedName("recommended"))`
- `showPrice: String (@SerializedName("showPrice"))`

### `com.example.module_net.response.SignTaskListBean`
- `bigGiftConf: SignTaskGiftDetail (@SerializedName("bigGiftConf"))`
- `checkinDetail: List<SignTaskCheckinDetail> (@SerializedName("checkinDetail"))`
- `consecutiveDays: Integer (@SerializedName("consecutiveDays"))`
- `currentDayIndex: Integer (@SerializedName("currentDayIndex"))`
- `giftConfVOS: List<SignTaskGiftDetail> (@SerializedName("giftConfVOS"))`
- `hasClaimedExtGift: Boolean (@SerializedName("hasClaimedExtGift"))`
- `remddySize: Integer (@SerializedName("remddySize"))`
- `signSize: Integer (@SerializedName("signSize"))`
- `todayIsSign: boolean (@SerializedName("todayIsSign"))`
- `dayIndex: Integer (@SerializedName("dayIndex"))`
- `giftConf: SignTaskGiftDetail (@SerializedName("giftConf"))`
- `hasCheckin: Boolean (@SerializedName("hasCheckin"))`
- `isReCheckin: Boolean (@SerializedName("isReCheckin"))`
- `needRemddy: Boolean (@SerializedName("needRemddy"))`
- `dayIndex: Integer (@SerializedName("dayIndex"))`
- `icon: String (@SerializedName("icon"))`
- `reCheckinCost: String (@SerializedName("reCheckinCost"))`

### `com.example.module_net.response.UserBean`
- `acceptAudioCall: int (@SerializedName("acceptAudioCall"))`
- `acceptVideoCall: int (@SerializedName("acceptVideoCall"))`
- `active: Integer (@SerializedName("active"))`
- `age: String (@SerializedName("age"))`
- `anchor: int (@SerializedName("anchor"))`
- `audioCallPrice: int (@SerializedName("audioCallPrice"))`
- `auditUser: int (@SerializedName("auditUser"))`
- `avatar: String (@SerializedName("avatar"))`
- `avatarAuditing: int (@SerializedName("avatarAuditing"))`
- `avatarPath: String (@SerializedName("avatarPath"))`
- `beautyId: boolean (@SerializedName("beautyId"))`
- `birthDate: String (@SerializedName("birthDate"))`
- `charmLevel: int (@SerializedName("charmLevel"))`
- `charmLevelPicUrl: String (@SerializedName("charmLevelPicUrl"))`
- `city: String (@SerializedName("city"))`
- `constellation: String (@SerializedName("constellation"))`
- `createdAt: String (@SerializedName("createdAt"))`
- `curVipIde: curVipIdeVO (@SerializedName("curVipIde"))`
- `cuteId: String (@SerializedName("cuteId"))`
- `distance: String (@SerializedName("distance"))`
- `doNotDisturb: int (@SerializedName("doNotDisturb"))`
- `expectingTags: String (@SerializedName("expectingTags"))`
- `fansCount: int (@SerializedName("fansCount"))`
- `freeCallCouponCount: int (@SerializedName("freeCallCouponCount"))`

### `com.example.module_net.response.WelcomeSplashBean`
- `allowSnapshot: boolean (@SerializedName("allowSnapshot"))`
- `enableFacebookLogin: boolean (@SerializedName("enableFacebookLogin"))`
- `femaleAvatar: String (@SerializedName("femaleAvatar"))`
- `maleAvatar: String (@SerializedName("maleAvatar"))`

### `com.net.retrofit.bean.AgencyInfoResponse`
- `activeDays: String (@SerializedName("activeDays"))`
- `contractExpirationTime: String (@SerializedName("contractExpirationTime"))`
- `cover: String (@SerializedName("cover"))`
- `diamondBalance: String (@SerializedName("diamondBalance"))`
- `diamondBalanceConvert: String (@SerializedName("diamondBalanceConvert"))`
- `id: String (@SerializedName("id"))`
- `introduce: String (@SerializedName("introduce"))`
- `memberNum: String (@SerializedName("memberNum"))`
- `memberWithdraw: String (@SerializedName("memberWithdraw"))`
- `memberWithdrawConvert: String (@SerializedName("memberWithdrawConvert"))`
- `monthlyAgentIncome: String (@SerializedName("monthlyAgentIncome"))`
- `monthlyAgentIncomeConvert: String (@SerializedName("monthlyAgentIncomeConvert"))`
- `monthlyDiamondTarget: String (@SerializedName("monthlyDiamondTarget"))`
- `monthlyDiamondTargetConvert: String (@SerializedName("monthlyDiamondTargetConvert"))`
- `role: String (@SerializedName("role"))`
- `todayDiamondTarget: String (@SerializedName("todayDiamondTarget"))`
- `todayDiamondTargetConvert: String (@SerializedName("todayDiamondTargetConvert"))`
- `totalAgentIncome: String (@SerializedName("totalAgentIncome"))`
- `totalAgentIncomeConvert: String (@SerializedName("totalAgentIncomeConvert"))`
- `totalDiamondTarget: String (@SerializedName("totalDiamondTarget"))`
- `totalDiamondTargetConvert: String (@SerializedName("totalDiamondTargetConvert"))`
- `userId: String (@SerializedName("userId"))`

### `com.net.retrofit.bean.AgencyMasterDataInfoResponse`
- `dataList: List<AgencyMasterDataInfoVO> (@SerializedName("dataList"))`
- `totalDiamondTarget: String (@SerializedName("totalDiamondTarget"))`

### `com.net.retrofit.bean.AgencyMasterDataInfoVO`
- `activeDays: String (@SerializedName("activeDays"))`
- `activeDuration: String (@SerializedName("activeDuration"))`
- `avatar: String (@SerializedName("avatar"))`
- `diamondTarget: String (@SerializedName("diamondTarget"))`
- `isLeave: Boolean (@SerializedName("isLeave"))`
- `isMaster: Boolean (@SerializedName("isMaster"))`
- `userId: String (@SerializedName("userId"))`

### `com.net.retrofit.bean.AgencyMasterSalaryInfoResponse`
- `salaryList: List<AgencyMasterSalaryVO> (@SerializedName("salaryList"))`

### `com.net.retrofit.bean.AgencyMasterSalaryVO`
- `date: String (@SerializedName("date"))`
- `monthlyIncome: String (@SerializedName("monthlyIncome"))`
- `monthlyTarget: String (@SerializedName("monthlyTarget"))`

### `com.net.retrofit.bean.AgencyMemberDataDateInfo`
- `activeDuration: String (@SerializedName("activeDuration"))`
- `date: String (@SerializedName("date"))`
- `diamondTarget: String (@SerializedName("diamondTarget"))`

### `com.net.retrofit.bean.AgencyMemberDataInfoResponse`
- `activeDays: String (@SerializedName("activeDays"))`
- `dailyTargetList: List<AgencyMemberDataDateInfo> (@SerializedName("dailyTargetList"))`
- `diamondTarget: String (@SerializedName("diamondTarget"))`

### `com.net.retrofit.bean.AgencyMemberSalaryInfoResponse`
- `balance: String (@SerializedName("balance"))`
- `coinConversion: String (@SerializedName("coinConversion"))`
- `diamondTransfer: String (@SerializedName("diamondTransfer"))`
- `salaryWithdraw: String (@SerializedName("salaryWithdraw"))`
- `target: String (@SerializedName("target"))`

### `com.net.retrofit.bean.AgencyMemberWithdrawRecordResponse`
- `balance: String (@SerializedName("balance"))`
- `balanceConvert: String (@SerializedName("balanceConvert"))`
- `recordList: List<AgencyMemberWithdrawRecordVO> (@SerializedName("recordList"))`
- `totalDiamondWithdraw: String (@SerializedName("totalDiamondWithdraw"))`

### `com.net.retrofit.bean.AgencyMemberWithdrawRecordVO`
- `avatar: String (@SerializedName("avatar"))`
- `diamondNum: String (@SerializedName("diamondNum"))`
- `userId: String (@SerializedName("userId"))`
- `withdrawTime: String (@SerializedName("withdrawTime"))`

### `com.net.retrofit.bean.AgencyTransferBeforeCheckResponse`
- `availableBalance: String (@SerializedName("availableBalance"))`
- `currentBalance: String (@SerializedName("currentBalance"))`
- `receiverAvatar: String (@SerializedName("receiverAvatar"))`
- `receiverId: String (@SerializedName("receiverId"))`
- `receiverName: String (@SerializedName("receiverName"))`

### `com.net.retrofit.bean.AgencyWalletDiamondResponse`
- `diamond: String (@SerializedName("diamond"))`
- `diamondConvert: String (@SerializedName("diamondConvert"))`

### `com.net.retrofit.bean.AgencyWithdrawBeforeCheckResponse`
- `availableBalance: String (@SerializedName("availableBalance"))`
- `currentBalance: String (@SerializedName("currentBalance"))`
- `money: String (@SerializedName("money"))`
- `withdraw: String (@SerializedName("withdraw"))`
- `withdrawAccount: String (@SerializedName("withdrawAccount"))`
- `withdrawType: String (@SerializedName("withdrawType"))`

### `com.net.retrofit.bean.AgencyWithdrawPriceListResponse`
- `diamond: String (@SerializedName("diamond"))`
- `money: String (@SerializedName("money"))`
- `priceId: String (@SerializedName("priceId"))`

### `com.net.retrofit.bean.AgencyWithdrawWayAccountInfoVO`
- `tips: String (@SerializedName("tips"))`
- `value: String (@SerializedName("value"))`

### `com.net.retrofit.bean.AgencyWithdrawWayListResponse`
- `accountInfo: String (@SerializedName("accountInfo"))`
- `configId: String (@SerializedName("configId"))`
- `icon: String (@SerializedName("icon"))`
- `lastSelect: Boolean (@SerializedName("lastSelect"))`
- `remark: String (@SerializedName("remark"))`
- `wayId: String (@SerializedName("wayId"))`
- `wayName: String (@SerializedName("wayName"))`

### `com.net.retrofit.bean.ApplyAgencyListBean`
- `cover: String (@SerializedName("cover"))`
- `id: String (@SerializedName("id"))`
- `introduce: String (@SerializedName("introduce"))`
- `inviteCode: String (@SerializedName("inviteCode"))`
- `inviteId: String (@SerializedName("inviteId"))`
- `isInvite: Boolean (@SerializedName("isInvite"))`
- `iso3Code: String (@SerializedName("iso3Code"))`
- `masterUserId: String (@SerializedName("masterUserId"))`
- `memberNum: String (@SerializedName("memberNum"))`

### `com.net.retrofit.bean.ApplyAgencyListResponse`
- `hasNext: Boolean (@SerializedName("hasNext"))`
- `list: List<ApplyAgencyListBean> (@SerializedName("list"))`

### `com.net.retrofit.bean.ApplyUpMicListResponse`
- `hasMore: Boolean (@SerializedName("hasMore"))`
- `list: List<User> (@SerializedName("list"))`
- `number: String (@SerializedName("number"))`
- `requestNum: String (@SerializedName("requestNum"))`
- `avatar: String (@SerializedName("avatar"))`
- `head: String (@SerializedName("head"))`
- `headCustomized: Boolean (@SerializedName("headCustomized"))`
- `headResourceType: String (@SerializedName("headResourceType"))`
- `id: String (@SerializedName("id"))`
- `levelPicList: List<String> (@SerializedName("levelPicList"))`
- `nickname: String (@SerializedName("nickname"))`
- `userId: String (@SerializedName("userId"))`

### `com.net.retrofit.bean.BalootGameRoomInfo`
- `gameChannelConfVO: vmkneqpo (@SerializedName("gameChannelConfVO"))`
- `gameCode: String (@SerializedName("gameCode"))`
- `gameCost: String (@SerializedName("gameCost"))`
- `gameCostGear: String (@SerializedName("gameCostGear"))`
- `gameCostGearList: List<cmnpsoju> (@SerializedName("gameCostGearVOList"))`
- `gameIcon: String (@SerializedName("gameIcon"))`
- `gameName: String (@SerializedName("gameName"))`
- `gameRoomStatus: String (@SerializedName("gameRoomStatus"))`
- `gameRoomStatusTimestamp: String (@SerializedName("gameRoomStatusTimestamp"))`
- `gameVersion: String (@SerializedName("gameVersion"))`
- `gameZipUrl: String (@SerializedName("gameZipUrl"))`
- `readyStatusList: List<ameqpsol> (@SerializedName("gameReadyStatusVOList"))`
- `roomId: String (@SerializedName("roomId"))`
- `userIdEncrypt: String (@SerializedName("userIdEncrypt"))`
- `gameRoomReadyStatus: String (@SerializedName("gameRoomReadyStatus"))`
- `userId: String (@SerializedName("userId"))`
- `gameCost: String (@SerializedName("gameCost"))`
- `gameCostGear: String (@SerializedName("gameCostGear"))`
- `currencyIcon: String (@SerializedName("currencyIcon"))`
- `sceneMode: String (@SerializedName("sceneMode"))`
- `appChannel: String (@SerializedName("appChannel"))`
- `appId: String (@SerializedName("appId"))`
- `appKey: String (@SerializedName("appKey"))`
- `code: String (@SerializedName("code"))`

### `com.net.retrofit.bean.BuyBaseResponse`
- `buyType: String (@SerializedName("buyType"))`
- `expireTime: String (@SerializedName("expireTime"))`
- `knapsackId: String (@SerializedName("knapsackId"))`
- `leaveDay: String (@SerializedName("leaveDay"))`
- `marketItemId: String (@SerializedName("marketItemId"))`

### `com.net.retrofit.bean.CharmUser`
- `avatar: String (@SerializedName("avatar"))`
- `mysticState: String (@SerializedName("mysticState"))`
- `userId: String (@SerializedName("userId"))`
- `value: String (@SerializedName("value"))`

### `com.net.retrofit.bean.CpCarBean`
- `avatar: String (@SerializedName("avatar"))`
- `cpAvatar: String (@SerializedName("cpAvatar"))`
- `cpCarUrl: String (@SerializedName("cpCarUrl"))`
- `cpName: String (@SerializedName("cpName"))`

### `com.net.retrofit.bean.DevoteRank`
- `avatar: String (@SerializedName("avatar"))`
- `mysticState: String (@SerializedName("mysticState"))`
- `rewardGold: String (@SerializedName("rewardGold"))`
- `userId: String (@SerializedName("userId"))`
- `value: String (@SerializedName("value"))`

### `com.net.retrofit.bean.EmojiListVO`
- `emojiName: String (@SerializedName("emojiName"))`
- `emojiResourceType: String (@SerializedName("emojiResourceType"))`
- `emojiUrl: String (@SerializedName("emojiUrl"))`
- `id: String (@SerializedName("id"))`

### `com.net.retrofit.bean.EmoticonsResponse`
- `categoryUrl: String (@SerializedName("categoryUrl"))`
- `emojiListVOList: ArrayList<EmojiListVO> (@SerializedName("emojiListVOList"))`
- `id: String (@SerializedName("id"))`

### `com.net.retrofit.bean.ExtendResources`
- `animalHeadUrl: String (@SerializedName("animalHeadUrl"))`
- `cardBgColorUrl: String (@SerializedName("cardBgColorUrl"))`
- `cardBgColorValue: String (@SerializedName("cardBgColorValue"))`
- `screenType: String (@SerializedName("screenType"))`
- `screenUrl: String (@SerializedName("screenUrl"))`

### `com.net.retrofit.bean.HomeGame`
- `micMode: String (@SerializedName("micMode"))`
- `modeName: String (@SerializedName("modeName"))`
- `number: String (@SerializedName("number"))`
- `thumbnail: String (@SerializedName("thumbnail"))`

## 4. قواعد البيانات (Room & SQLite)


- `delete from duplicatelog where _id in (select _id from duplicatelog order by insert_time desc limit 1000 offset 500)`
- `SELECT id FROM breakpoint WHERE id = ? LIMIT 1`
- `SELECT filename FROM okdownloadResponseFilename WHERE url = ?`
- `CREATE TABLE IF NOT EXISTS okdownloadResponseFilename( url VARCHAR NOT NULL PRIMARY KEY, filename VARCHAR NOT NULL)`
- `CREATE TABLE IF NOT EXISTS taskFileDirty( id INTEGER PRIMARY KEY)`
- `SELECT * FROM breakpoint`
- `SELECT * FROM block`
- `SELECT * FROM taskFileDirty`
- `SELECT * FROM okdownloadResponseFilename`

## 5. مفاتيح التخزين المحلي (SharedPreferences / MMKV — 24)
- `domain_config`
- `Base_H5_INAPP_Url`
- `Base_H5_WWW_Url`
- `amar_sp`
- `Base_Url`
- `voice_room_ws`
- `SHARED_PREFERENCES_IS_JUMP_GUIDE`
- `SHARED_PREFERENCES_IS_LIVE_VIDEO`
- `MaxMemory`
- `LANGUAFE`
- `models`
- `model_request_timestamp`
- `dex.number`
- `LAST_VERSION_CODE`
- `SP_AROUTER_CACHE`
- `KEY_LOCALE`
- `SUGGESTED_EVENTS_HISTORY`
- `kitsBitmask`
- `sudmgp_local_file_encrypt_key`
- `sudrt_package_game_id_list`
- `LAST_CLEARED_TIME`
- `LAST_QUERY_PURCHASE_HISTORY_TIME`
- `is_referrer_updated`
- `install_referrer`

## 6. Manifest `<meta-data>` و `BuildConfig`
- `android.support.FILE_PROVIDER_PATHS` = `@xml/media_file_paths`
- `firebase_crashlytics_collection_enabled` = `false`
- `firebase_analytics_collection_enabled` = `false`
- `com.facebook.sdk.ApplicationId` = `@string/facebook_app_id`
- `com.facebook.sdk.ClientToken` = `@string/facebook_client_token`
- `CHANNEL_NAME` = `android_google`
- `io.branch.sdk.BranchKey` = `key_live_fEhew7Ow9t0Nz7rj4AcLZilkxCnblDoa`
- `io.branch.sdk.BranchKey.test` = `key_test_axcos7Pq4y6SwZAnXqlHYjjasEjecFbv`
- `io.branch.sdk.TestMode` = `false`
- `com.google.firebase.messaging.default_notification_icon` = `@mipmap/notification_small_logo`
- `android.support.FILE_PROVIDER_PATHS` = `@xml/web_files_public`
- `com.bumptech.glide.integration.okhttp3.OkHttpGlideModule` = `GlideModule`
- `android.support.FILE_PROVIDER_PATHS` = `@xml/ps_file_paths`
- `com.bumptech.glide.integration.webp.WebpGlideModule` = `GlideModule`
- `com.google.firebase.components:com.google.firebase.messaging.FirebaseMessagingRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.firebase.components:com.google.firebase.analytics.connector.internal.AnalyticsConnectorRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.firebase.components:com.google.firebase.crashlytics.CrashlyticsRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.firebase.components:com.google.firebase.installations.FirebaseInstallationsRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.firebase.components:com.google.firebase.datatransport.TransportRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.android.play.billingclient.version` = `8.1.0`
- `com.google.android.gms.version` = `@integer/google_play_services_version`
- `androidx.lifecycle.ProcessLifecycleInitializer` = `androidx.startup`
- `androidx.profileinstaller.ProfileInstallerInitializer` = `androidx.startup`
- `backend:com.google.android.datatransport.cct.CctBackendFactory` = `cct`
- `android.support.FILE_PROVIDER_PATHS` = `@xml/util_code_provider_paths`
- `com.android.vending.splits.required` = `true`
- `com.android.stamp.source` = `https://play.google.com/store`
- `com.android.stamp.type` = `STAMP_TYPE_DISTRIBUTION_APK`
- `com.android.vending.splits` = `@xml/splits0`
- `com.android.vending.derived.apk.id` = `3`


## 7. تفكيك التطبيقات الهجينة (React Native / Flutter / Capacitor / Unity)
- **الأطر الهجينة المكتشفة**: _Native Java/Kotlin only_
- **ملفات الأصول الهجينة المفحوصة**: 0
- **مسارات API الهجينة المستخرجة (9)**:
- `app/pay/success`
- `#/?xxx=xxx&sss=sss`
- `app/sign/in`
- `app/%s`
- `app/start/info`
- `app/bootIndexInfo`
- `app/dialog/list`
- `app/config/system`
- `app/pageEvent/report`

---

# تقرير فصل كود التطبيق عن مكتبات الطرف الثالث — com.bufallobill.pikatburungributmerdu

- **إجمالي الكلاسات المحللة عبر JADX/DEX**: 32252
- **ملفات Java النظيفة داخل `gradle-scaffold/app/src/main/java/`**: 2221
- **كلاسات R8 المعزولة في `r8-obfuscated-bundles/`**: 3070
- **المكتبات المكتشفة في `build.gradle.kts`**: appcompat, constraintlayout, core-ktx, coroutines, databinding, firebase-core, gson, lifecycle, lottie, material, okhttp, recyclerview, retrofit, room, viewpager2

## 1. حزم التطبيق الأساسية (First-Party)
| الحزمة | عدد الكلاسات |
| --- | ---: |
| (راجع r8-obfuscated-bundles إذا كان التطبيق مشفراً بالكامل بـ R8) | 0 |

## 2. مكتبات الطرف الثالث والتعتيم (Third-Party & R8)
| المكتبة / المزود | عدد الكلاسات |
| --- | ---: |
| Other / Partner Packages | 10938 |
| Google / Firebase / Play Services | 8929 |
| R8 / ProGuard Obfuscated Packages | 4008 |
| NetEase IM (NIM) | 3690 |
| AndroidX / Jetpack | 2042 |
| Kotlin / Coroutines | 1042 |
| Networking (OkHttp / Retrofit / Gson) | 622 |
| Media / UI Libraries | 547 |
| Sud Gaming / MiniGames | 227 |
| Ads / Push SDKs | 204 |
| Storage (MMKV / Realm / SQLCipher) | 3 |

## 3. إصدارات المكتبات من `META-INF/*.version`
- `androidx.activity:activity` -> `1.8.2`
- `androidx.activity:activity-ktx` -> `1.8.2`
- `androidx.annotation:annotation-experimental` -> `1.3.0`
- `androidx.appcompat:appcompat` -> `1.3.1`
- `androidx.appcompat:appcompat-resources` -> `1.3.1`
- `androidx.asynclayoutinflater:asynclayoutinflater` -> `1.0.0`
- `androidx.browser:browser` -> `1.0.0`
- `androidx.cardview:cardview` -> `1.0.0`
- `androidx.constraintlayout:constraintlayout` -> `2.2.1`
- `androidx.coordinatorlayout:coordinatorlayout` -> `1.1.0`
- `androidx.core:core` -> `1.9.0`
- `androidx.core:core-ktx` -> `1.9.0`
- `androidx.cursoradapter:cursoradapter` -> `1.0.0`
- `androidx.customview:customview` -> `1.1.0`
- `androidx.databinding:baseAdapters` -> `3.5.0`
- `androidx.databinding:library` -> `3.5.0`
- `androidx.databinding:viewbinding` -> `8.9.1`
- `androidx.documentfile:documentfile` -> `1.0.0`
- `androidx.drawerlayout:drawerlayout` -> `1.1.1`
- `androidx.dynamicanimation:dynamicanimation` -> `1.0.0`
- `androidx.exifinterface:exifinterface` -> `1.3.6`
- `androidx.fragment:fragment` -> `1.3.6`
- `androidx.fragment:fragment-ktx` -> `1.3.1`
- `androidx.interpolator:interpolator` -> `1.0.0`
- `androidx.legacy:legacy-support-core-ui` -> `1.0.0`
- `androidx.legacy:legacy-support-core-utils` -> `1.0.0`
- `androidx.legacy:legacy-support-v4` -> `1.0.0`
- `androidx.lifecycle:lifecycle-extensions` -> `2.2.0`
- `androidx.loader:loader` -> `1.0.0`
- `androidx.localbroadcastmanager:localbroadcastmanager` -> `1.0.0`
- `androidx.media:media` -> `1.3.1`
- `androidx.paging:paging-runtime` -> `3.0.1`
- `androidx.paging:paging-runtime-ktx` -> `3.0.1`
- `androidx.palette:palette` -> `1.0.0`
- `androidx.print:print` -> `1.0.0`
- `androidx.profileinstaller:profileinstaller` -> `1.4.0`
- `androidx.recyclerview:recyclerview` -> `1.2.1`
- `androidx.room:room-ktx` -> `2.5.1`
- `androidx.room:room-runtime` -> `2.5.1`
- `androidx.savedstate:savedstate` -> `1.2.1`
- `androidx.savedstate:savedstate-ktx` -> `1.2.1`
- `androidx.slidingpanelayout:slidingpanelayout` -> `1.0.0`
- `androidx.sqlite:sqlite` -> `2.3.1`
- `androidx.sqlite:sqlite-framework` -> `2.3.1`
- `androidx.startup:startup-runtime` -> `1.1.1`
- `androidx.swiperefreshlayout:swiperefreshlayout` -> `1.0.0`
- `androidx.tracing:tracing` -> `1.0.0`
- `androidx.transition:transition` -> `1.4.1`
- `androidx.vectordrawable:vectordrawable` -> `1.1.0`
- `androidx.vectordrawable:vectordrawable-animated` -> `1.1.0`
- `androidx.versionedparcelable:versionedparcelable` -> `1.1.1`
- `androidx.viewpager2:viewpager2` -> `1.0.0`
- `androidx.viewpager:viewpager` -> `1.0.0`
- `com.google.android.material:material` -> `1.5.0`
- `kotlinx:coroutines:android` -> `1.6.4`
- `kotlinx:coroutines:core` -> `1.6.4`

---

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

---

# Smart R8 / ProGuard Behavior Map — com.bufallobill.pikatburungributmerdu

- **Total Quarantined R8 Classes**: 3070
- **High-Signal Functional Classes Identified**: 120

## 1. Behavioral Category Breakdown
| Functional Role | R8 Classes |
| --- | ---: |
| Helper / Model | 2308 |
| Networking / API | 88 |
| WebView / JS Bridge | 38 |
| Storage / Prefs / MMKV | 35 |
| UI / Navigation | 17 |
| Crypto / TLS | 16 |
| SQL / Room DB | 12 |

## 2. Obfuscated Class Role Index
| R8 Class Path | Detected Role(s) | Key Signals / URLs |
| --- | --- | --- |
| `acdywgoj/ameqpsol.java` | Networking / API | - |
| `acdywgoj/cdhnwfbx.java` | Networking / API | - |
| `acdywgoj/cmnpsoju.java` | Networking / API | - |
| `acdywgoj/rachnptu.java` | Networking / API | - |
| `acdywgoj/rmdnweqx.java` | Networking / API | - |
| `achfjbtu/ihpsofjb.java` | Networking / API | - |
| `achfjbtu/irdyhqob.java` | Networking / API | - |
| `achfjbtu/myweqsfj.java` | Networking / API | URL: https://dev-fqs.sudden.ltd/ |
| `achfjbtu/rachnptu.java` | Networking / API | - |
| `achfjbtu/rmdnweqx.java` | Storage / Prefs / MMKV | Key/Pref: request_id |
| `achfjbtu/rmkwqpsb.java` | Networking / API | - |
| `achfjbtu/vmkneqpo.java` | Networking / API | - |
| `achfjbtu/vrdkhpbx.java` | Networking / API | - |
| `acmyhwqu/ivramyku.java` | Networking / API, WebView / JS Bridge | WebView API usage |
| `acmyhwqu/vmkneqpo.java` | Storage / Prefs / MMKV | - |
| `acweqojl/cmnpsoju.java` | Networking / API | - |
| `acyesfbt/vmkneqpo.java` | Networking / API, Crypto / TLS | URL: https://mgp.sud.tech/; Crypto: Cipher.getInstance("RSA/None/PKCS1Padding" |
| `adhwqgfj/ameqpsol.java` | Networking / API | - |
| `adhwqgfj/cmnpsoju.java` | Networking / API | - |
| `adhwqgfj/ivramyku.java` | Networking / API | - |
| `adhwqgfj/rayksgxt.java` | Networking / API | - |
| `adkeqplt/ameqpsol.java` | UI / Navigation | - |
| `adkeqplt/ivramyku.java` | UI / Navigation | - |
| `adkeqplt/rayksgxt.java` | UI / Navigation | - |
| `amdkgftu/ameqpsol.java` | SQL / Room DB | SQLite / Room access |
| `amdkgftu/cmnpsoju.java` | SQL / Room DB | SQLite / Room access |
| `amdkgftu/rayksgxt.java` | SQL / Room DB | SQLite / Room access |
| `amdnobxt/rayksgxt.java` | Networking / API, Storage / Prefs / MMKV | Key/Pref: domain_config |
| `amdnobxt/vmkneqpo.java` | UI / Navigation | - |
| `aykeqsjl/vmkneqpo.java` | UI / Navigation | - |
| `cdykhepx/cmnpsoju.java` | Storage / Prefs / MMKV | Key/Pref: multidex.version |
| `cdykhepx/rayksgxt.java` | Storage / Prefs / MMKV | Key/Pref: SP_AROUTER_CACHE |
| `cdykwstu/vmkneqpo.java` | SQL / Room DB | SQLite / Room access |
| `cmdkhqlt/cmdkheqj.java` | Crypto / TLS | - |
| `cmkqpolu/ameqpsol.java` | SQL / Room DB | SQLite / Room access |
| `cmkqpolu/rayksgxt.java` | SQL / Room DB | SQLite / Room access |
| `cnegblxt/vmkneqpo.java` | Storage / Prefs / MMKV | Key/Pref: PictureSpUtils |
| `cnwepblu/rayksgxt.java` | Networking / API | - |
| `cqpsofjl/vmkneqpo.java` | Networking / API | - |
| `cykhnqbl/cmnpsoju.java` | SQL / Room DB | SQLite / Room access |
| `cykhnqbl/vmkneqpo.java` | SQL / Room DB | SQLite / Room access |
| `dhwegblx/cmnpsoju.java` | Storage / Prefs / MMKV | Key/Pref: SUGGESTED_EVENTS_HISTORY |
| `dkhefjbx/vmkneqpo.java` | SQL / Room DB | SQLite / Room access |
| `dyhqpsxu/vrmdykex.java` | UI / Navigation | - |
| `hnqsgjbt/cmnpsoju.java` | Networking / API | - |
| `hnqsgjbt/vmkneqpo.java` | Networking / API | - |
| `iacmhnbl/cmnpsoju.java` | Networking / API | - |
| `iadpbltu/cmnpsoju.java` | Networking / API | - |
| `iadpbltu/vmkneqpo.java` | Networking / API | - |
| `iadywqsf/vmkneqpo.java` | UI / Navigation | - |
| `iamdkhob/akwqpsfx.java` | WebView / JS Bridge | WebView API usage |
| `iamdkhob/irdyhqob.java` | WebView / JS Bridge | WebView API usage |
| `icdwojbx/ameqpsol.java` | Storage / Prefs / MMKV | Key/Pref: device_session_id |
| `icdwojbx/vmkneqpo.java` | Storage / Prefs / MMKV | Key/Pref: kitsBitmask |
| `ickhnpgf/ameqpsol.java` | Networking / API | - |
| `icmdnblx/cmnpsoju.java` | SQL / Room DB | SQLite / Room access |
| `icmdnblx/irdyhqob.java` | SQL / Room DB | SQLite / Room access |
| `icmdnblx/vmkneqpo.java` | SQL / Room DB | SQLite / Room access |
| `icmykgfx/adhwqgfj.java` | Networking / API | - |
| `icmykgfx/cmnpsoju.java` | Networking / API | - |
| `icmykgfx/irdyhqob.java` | Networking / API | - |
| `icmykgfx/vmkneqpo.java` | Networking / API | - |
| `ikhwpfjl/vmkneqpo.java` | Storage / Prefs / MMKV | Key/Pref: sudmgp_local_file_