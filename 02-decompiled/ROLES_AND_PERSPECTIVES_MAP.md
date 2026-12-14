# خريطة الأدوار وطرق الظهور حسب المستخدم — com.bufallobill.pikatburungributmerdu

> يوضح هذا التقرير كل شاشة أو كلاس يتغير سلوكه أو مظهره حسب **دور المستخدم** (المالك مقابل الزائر، المضيف `Master` مقابل المساعد `Slave` والجمهور، المشرف والمحظور، هرم العائلة والنادي، الوكالة والمشاهير، قائد PK مقابل المتحدي، VIP/CP، وتوثيق الهاتف)، ويفصل بين **الشارات السبع لهوية المستخدم**.
> كما تمت إضافة تعليقات توضيحية `[ROLE: ...]` و`[ROLE-UI: ...]` مباشرة داخل ملفات `.java` النظيفة في `gradle-scaffold/app/src/main/java/`.

- **إجمالي الكلاسات ذات الأدوار المكتشفة**: 404 (+ 2 في R8)
- **شاشات العرض المزدوج (المالك مقابل مستخدم آخر)**: 3
- **شاشات المضيف `Master` / المساعد `Slave` / الجمهور**: 13
- **شاشات المشرفين والحظر والرقابة**: 10
- **شاشات العائلة / النادي (القائد، المشرف، العضو، المتقدم)**: 1
- **شاشات الوكالة / الوكلاء / المشاهير**: 99
- **شاشات تحدي PK (القائد مقابل المتحدي)**: 10
- **شاشات VIP / CP / البث المدفوع**: 15
- **شاشات التحقق وتوثيق الحساب مقابل الزائر**: 0

## 0. مصفوفة فصل شارات هوية المستخدم (7 Independent Badge Types — DO NOT MERGE!)
> **قاعدة حاسمة**: لا تدمج شارة **النوع/العمر** مع **مستوى الحساب/الثروة** أو **مستوى الغرفة** أو **الـ VIP** أو **الميداليات**؛ كل واحدة لها مصدر بيانات وأيقونة مستقلة:

| نوع الشارة | القاعدة البصرية ومنع الخلط | المعرفات والملفات المكتشفة في الكود |
| --- | --- | --- |
| **1) شارة النوع والعمر (Gender & Age Pill)** | كبسولة صغيرة بجانب الاسم للذكر/الأنثى + العمر — لا تدمجها مع المستوى أو VIP | age (UserBean), gender (UserBean), age (PkDevoteRankListResponse), gender (PkDevoteRankListResponse), gender (VoiceRoomRankingUserResponse), age (VoiceRoomUserInfoResponse), gender (voiceroom_item_agency_member_search.xml) |
| **2) شارة مستوى الحساب / الثروة / الجاذبية (User / Wealth / Charm Level)** | مستوى إنفاق أو جاذبية الحساب الشخصي (`createLevelUrl` / `Wealth` / `Charm` / `Exper`) — منفصل تماماً عن النوع ومستوى الغرفة | charmLevel (UserBean), wealthLevel (UserBean), charmLevel (VoiceRoomUserInfoResponse), wealthLevel (VoiceRoomUserInfoResponse) |
| **3) شارة مستوى الغرفة (Room Level)** | مستوى الغرفة نفسه من هدايا الحضور — لا يُخلط بمستوى حساب المستخدم | _None_ |
| **4) شارة مستوى المنشورات/اللحظات (Dynamic Level)** | مستوى تفاعل المنشورات فقط (`DynamicLevelHelpActivity`) | _None_ |
| **5) شارة الـ VIP والنبلاء (VIP / Noble)** | اشتراك مدفوع بامتيازات (`vipGrade`, `nobleLevel`, `loadNobleIcon`) — منفصل عن مستوى الثروة المجاني | _None_ |
| **6) شارة الوكالة / المشاهير / الرسمية (Agency / Celebrity / Official)** | اعتماد وكيل شحن أو مضيف وكالة أو شخصية مشهورة (`isAgent`, `isGuildManager`, `svga_user_info_agent`) | _None_ |
| **7) الميداليات وشارات الإهداء (Medals & WearBadges)** | ميداليات إنجاز أو هدايا قابلة للارتداء (`WearBadgeView`, `UserBadgeView2`, `MedalWall`, `setupGiftBadgeView`) | MedalWall (HonorWallUpdateType), medalList (MainVoiceRoomRecommendListBeanV2), medalList (cmnpsoju), MedalWallAdapter (MedalsWallActivity), MedalWallViewModel (MedalsWallActivity), medalWallAdapter (MedalsWallActivity) |


## 1. الشاشات المتقابلة لنفس الميزة حسب الدور (Paired Role-Screen Contrast)
| الميزة / المجال | منظور الدور الأول | منظور الدور المقابل |
| --- | --- | --- |
| الملف الشخصي (Self vs Visitor) | **للمستخدم نفسه (Owner)**: `AccountSecurityActivity` | **لمستخدم آخر (Visitor)**: `UserInfoActivity / EdUserInfoActivity` |

## 2. شاشات العرض المزدوج داخل نفس الشاشة (Self / Owner vs. Other-User / Visitor)
| الشاشة / الكلاس | عناصر ظهورها للمستخدم نفسه (Self) | عناصر ظهورها لمستخدم آخر (Visitor) | أبرز شرط في الكود |
| --- | --- | --- | --- |
| `UserInfoActivity` | editProfile | - | - |
| `MsgNotifyView` | editProfile, settings, accountSecurity | blackList | - |
| `MineFragment` | wallet_line_view, wallet, editProfile, settings | blackList | - |

## 3. تصنيف الأدوار المتخصصة داخل الحزمة

### أ) المضيف (Master) مقابل المساعد (Slave) والجمهور (13)
| الكلاس / الشاشة | نمط الدور | الإشارات المكتشفة |
| --- | --- | --- |
| `AgencyMasterDataInfoVO` | Agency / Agent / Celebrity Role | isMaster, voiceroom |
| `SRCommonVideoChat` | Host vs Audience | isHost, voiceroom |
| `ikhwpfjl` | Host vs Audience | masterDetails, voiceroom |
| `SRHostAudienceConnectionDialog` | Co-Host / Slave / Audience View | Co-Host / Slave / Audience View |
| `SRHostAudienceConnectionFragment` | Co-Host / Slave / Audience View | voiceroom |
| `RTCService` | Host vs Audience | downMic, upMic, voiceroom |
| `imykhjxu` | Host vs Audience | onMic, voiceroom |
| `AudienceApplyUpMicAdapter` | Co-Host / Slave / Audience View | voiceroom |
| `AgencyMasterDataAdapter` | Agency / Agent / Celebrity Role | masterDetails, voiceroom |
| `AgencyMasterSalaryAdapter` | Agency / Agent / Celebrity Role | masterDetails, voiceroom |
| `AudienceApplyUpMicDialog` | Co-Host / Slave / Audience View | voiceroom |
| `AgencyMasterDataFragment` | Agency / Agent / Celebrity Role | masterDetails, voiceroom |
| `AgencyMasterSalaryFragment` | Agency / Agent / Celebrity Role | masterDetails, voiceroom |


### ب) مشرفو الغرف والمحظورون (Moderator & Blacklist) (10)
| الكلاس / الشاشة | نمط الدور | الإشارات المكتشفة |
| --- | --- | --- |
| `CarInfoResponse` | Moderator / Ban / Blacklist Control | Blacklist, userRole, voiceroom, vipLevel |
| `UserBean` | Moderator / Ban / Blacklist Control | Blacklist, userRole, vipLevel |
| `ShowRoomBlackListActivity` | Moderator / Ban / Blacklist Control | Blacklist, voiceroom |
| `SRRoomBlackListViewModel` | Moderator / Ban / Blacklist Control | Blacklist, voiceroom |
| `VoiceRoomBlackListActivity` | Audio/Voice Room (Mic Seat System) | voiceroom |
| `VoiceRoomBlackListAdapter` | Audio/Voice Room (Mic Seat System) | voiceroom |
| `VoiceRoomBlackListViewModel` | Audio/Voice Room (Mic Seat System) | voiceroom |
| `BlackListActivity` | Moderator / Ban / Blacklist Control | Blacklist, voiceroom |
| `MsgNotifyView` | Dual-Mode (Self/Owner vs Other-User/Visitor) | blackList, editProfile, settings, accountSecurity |
| `MineFragment` | Dual-Mode (Self/Owner vs Other-User/Visitor) | blackList, voiceroom, wallet_line_view, wallet, editProfile |


### ج) العائلة والنادي (Leader / Admin / Member / Applicant) (1)
| الكلاس / الشاشة | نمط الدور | الإشارات المكتشفة |
| --- | --- | --- |
| `BaseAgencyReviewViewModel` | Family / Club Role Hierarchy | approveApply, voiceroom |


### د) الوكالة والوكلاء والمشاهير (Agency / Agent / Celebrity) (99)
| الكلاس / الشاشة | نمط الدور | الإشارات المكتشفة |
| --- | --- | --- |
| `AgencyInfoResponse` | Agency / Agent / Celebrity Role | voiceroom |
| `AgencyMasterDataInfoVO` | Agency / Agent / Celebrity Role | isMaster, voiceroom |
| `AgencyMasterSalaryVO` | Agency / Agent / Celebrity Role | voiceroom |
| `AgencyMemberDataDateInfo` | Agency / Agent / Celebrity Role | voiceroom |
| `AgencyMemberDataInfoResponse` | Agency / Agent / Celebrity Role | voiceroom |
| `AgencyMemberSalaryInfoResponse` | Agency / Agent / Celebrity Role | voiceroom |
| `AgencyMemberWithdrawRecordResponse` | Agency / Agent / Celebrity Role | voiceroom |
| `AgencyMemberWithdrawRecordVO` | Agency / Agent / Celebrity Role | voiceroom |
| `AgencyTransferBeforeCheckResponse` | Agency / Agent / Celebrity Role | voiceroom |
| `AgencyWithdrawBeforeCheckResponse` | Agency / Agent / Celebrity Role | voiceroom |
| `AgencyWithdrawPriceListResponse` | Agency / Agent / Celebrity Role | voiceroom |
| `AgencyWithdrawWayAccountInfoVO` | Agency / Agent / Celebrity Role | voiceroom |
| `AgencyWithdrawWayListResponse` | Agency / Agent / Celebrity Role | voiceroom |
| `ApplyAgencyListBean` | Agency / Agent / Celebrity Role | voiceroom |
| `AgencyDiamondEarningsActivity` | Agency / Agent / Celebrity Role | voiceroom |
| `AgencyEditActivity` | Agency / Agent / Celebrity Role | voiceroom |
| `AgencyReviewActivity` | Agency / Agent / Celebrity Role | voiceroom |
| `AgencyRoomListActivity` | Agency / Agent / Celebrity Role | voiceroom |
| `AgencySettlementDetailsActivity` | Agency / Agent / Celebrity Role | voiceroom |
| `AgencySettlementRecordActivity` | Agency / Agent / Celebrity Role | voiceroom |
| `AgencySignCeremonyActivity` | Agency / Agent / Celebrity Role | voiceroom |
| `ApplyAgencyActivity` | Agency / Agent / Celebrity Role | voiceroom |
| `JoinAgencyActivity` | Agency / Agent / Celebrity Role | voiceroom |
| `AgencyCreateActivity` | Agency / Agent / Celebrity Role | voiceroom |
| `AgencyCreateApplyingActivity` | Agency / Agent / Celebrity Role | voiceroom |
| `AgencyInfoActivity` | Agency / Agent / Celebrity Role | voiceroom |
| `AgencyInviteMemberActivity` | Agency / Agent / Celebrity Role | voiceroom |
| `AgencyMasterAndMemberDetailsActivity` | Agency / Agent / Celebrity Role | voiceroom |
| `AgencyMemberWithdrawRecordActivity` | Agency / Agent / Celebrity Role | voiceroom |
| `AgencyMembersActivity` | Agency / Agent / Celebrity Role | voiceroom |


### هـ) تحدي PK (Leader vs Challenger) (10)
| الكلاس / الشاشة | نمط الدور | الإشارات المكتشفة |
| --- | --- | --- |
| `PKUserBean` | PK Leader vs Competitor | Challenger, PKUserBean, pKUserBean, voiceroom, vipLevel |
| `VoiceRoomPkInfoBean` | Audio/Voice Room (Mic Seat System) | Challenger, PKUserBean, pKUserBean, pKUserBean2 |
| `PkService` | PK Leader vs Competitor | PKUserBean, Challenger, pKUserBean, pKUserBean2, voiceroom |
| `imynwpfb` | PK Leader vs Competitor | PKUserBean, Challenger, voiceroom |
| `VoiceRoomPkHostFragment` | Audio/Voice Room (Mic Seat System) | PKUserBean, Challenger, pKUserBean, pKUserBean2, voiceroom |
| `VoiceRoomPkMicLayoutFragment` | Audio/Voice Room (Mic Seat System) | PKUserBean, Challenger, voiceroom |
| `cmnpsoju` | PK Leader vs Competitor | PKUserBean, Challenger, pKUserBean, pKUserBeanCmnpsoju, voiceroom |
| `rayksgxt` | PK Leader vs Competitor | PKUserBean, Challenger, voiceroom |
| `VoiceRoomPkCampTopThreeView` | Audio/Voice Room (Mic Seat System) | PKUserBean, Challenger, pKUserBean, pKUserBean2, pKUserBean3 |
| `vmkneqpo` | PK Leader vs Competitor | PKUserBean, Challenger, pKUserBean, voiceroom |


### و) VIP و CP والغرف المدفوعة (15)
| الكلاس / الشاشة | نمط الدور | الإشارات المكتشفة |
| --- | --- | --- |
| `CpRelationChangeEvent` | VIP / CP / Paid Tier | CpRelationChangeEvent, cpRelationChangeEvent |
| `CarInfoResponse` | Moderator / Ban / Blacklist Control | Blacklist, userRole, voiceroom, vipLevel |
| `UserBean` | Moderator / Ban / Blacklist Control | Blacklist, userRole, vipLevel |
| `MainVoiceRoomRecommendListBeanV2` | Audio/Voice Room (Mic Seat System) | voiceroom, vipLevel |
| `PKUserBean` | PK Leader vs Competitor | Challenger, PKUserBean, pKUserBean, voiceroom, vipLevel |
| `VoiceRoomInfoBean` | Audio/Voice Room (Mic Seat System) | carUrl, voiceroom, vipLevel |
| `VoiceRoomRankingUserResponse` | Audio/Voice Room (Mic Seat System) | voiceroom, vipLevel |
| `VoiceRoomUserInfoResponse` | Audio/Voice Room (Mic Seat System) | headWearUrl, headWearUrlCustomized, headWearUrlResourceType, headWearUrlType, voiceroom |
| `cmnpsoju` | VIP / CP / Paid Tier | voiceroom, vipLevel |
| `SRCommonRoomViewer` | VIP / CP / Paid Tier | voiceroom, vipLevel |
| `SRRoomActLevelUpGradeAttachment` | VIP / CP / Paid Tier | voiceroom, vipLevel |
| `VoiceRoomActLevelUpGradeAttachment` | Audio/Voice Room (Mic Seat System) | voiceroom, vipLevel |
| `vryhnwqf` | Store Buyer/Gifter vs Wearer (Frames & Entrances) | carUrl, voiceroom, vipLevel |
| `CPDetailHadCPFragment` | VIP / CP / Paid Tier | voiceroom, CpRelationChangeEvent |
| `UserInfoCPFragment` | VIP / CP / Paid Tier | voiceroom, CpRelationChangeEvent |



## 4. ملفات Layout المرتبطة بأدوار المشاهد (Role UI IDs)
| ملف الـ XML | نمط العرض | المعرفات المكتشفة |
| --- | --- | --- |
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
| `res/layout/voiceroom_dialog_room_act.xml` | Other-User/Visitor UI controls | send_gift |
| `res/layout/voiceroom_fragment_agency_master_data.xml` | Domain Role Layout | master |
| `res/layout/voiceroom_fragment_agency_master_salary.xml` | Domain Role Layout | master |
| `res/layout/voiceroom_fragment_agency_master_wallet.xml` | Domain Role Layout | master |
| `res/layout/voiceroom_fragment_anim.xml` | Other-User/Visitor UI controls | send_gift |
| `res/layout/voiceroom_fragment_barrage.xml` | Domain Role Layout | master |
| `res/layout/voiceroom_fragment_voice_room_bottom_bar.xml` | Other-User/Visitor UI controls | send_gift |
| `res/layout/voiceroom_fragment_voice_room_bottom_bar_preview.xml` | Other-User/Visitor UI controls | send_gift |
| `res/layout/voiceroom_item_agency_master_data.xml` | Domain Role Layout | master |
| `res/layout/voiceroom_item_agency_master_salary.xml` | Domain Role Layout | master |
| `res/layout/voiceroom_item_settlement_details.xml` | Domain Role Layout | master |
| `res/layout/voiceroom_view_gift_for_luck_desc.xml` | Other-User/Visitor UI controls | send_gift |
| `res/layout/voiceroom_view_gift_for_luck_name_desc.xml` | Other-User/Visitor UI controls | send_gift |

## 5. الفهرس الكامل للأدوار والصلاحيات في الكود (406)
| المسار | نمط الظهور | الأدوار المكتشفة |
| --- | --- | --- |
| `com/example/common/event/eventData/CpRelationChangeEvent.java` | VIP / CP / Paid Tier | VIP / Noble / CP Couple / Paid Access |
| `com/example/common/event/eventData/HonorWallUpdateType.java` | Store Buyer/Gifter vs Wearer (Frames & Entrances) | Store Buyer / Gifter vs Wearer (Frames & Entrances) |
| `com/example/common/providers/IModuleMainVoiceRoomProvider.java` | Audio/Voice Room (Mic Seat System) | Audio / Voice Room (Mic Seats) |
| `com/example/common/providers/IModuleVoiceRoomByRankProvider.java` | Audio/Voice Room (Mic Seat System) | Audio / Voice Room (Mic Seats) |
| `com/example/common/utils/EnterVoiceRoomUtils.java` | Audio/Voice Room (Mic Seat System) | Audio / Voice Room (Mic Seats) |
| `com/example/common/view/dialog/VoiceRoomInGameTipsDialog.java` | Audio/Voice Room (Mic Seat System) | Audio / Voice Room (Mic Seats) |
| `com/example/common/view/dialog/VoiceRoomTipsDialog.java` | Audio/Voice Room (Mic Seat System) | Audio / Voice Room (Mic Seats) |
| `com/example/common/widget/GameWinGoldAmountView.java` | Store Buyer/Gifter vs Wearer (Frames & Entrances) | Store Buyer / Gifter vs Wearer (Frames & Entrances) |
| `com/example/common/widget/VoiceRoomUserMedalView.java` | Audio/Voice Room (Mic Seat System) | Audio / Voice Room (Mic Seats) |
| `com/example/module_net/response/CarInfoResponse.java` | Moderator / Ban / Blacklist Control | Room Moderator / Banned / Blacklisted, VIP / Noble / CP Couple / Paid Access |
| `com/example/module_net/response/UserBean.java` | Moderator / Ban / Blacklist Control | Room Moderator / Banned / Blacklisted, VIP / Noble / CP Couple / Paid Access |
| `com/net/retrofit/bean/AgencyInfoResponse.java` | Agency / Agent / Celebrity Role | Agency / Agent / Celebrity / Official |
| `com/net/retrofit/bean/AgencyMasterDataInfoVO.java` | Agency / Agent / Celebrity Role | Host / Room Owner vs Audience, Agency / Agent / Celebrity / Official |
| `com/net/retrofit/bean/AgencyMasterSalaryVO.java` | Agency / Agent / Celebrity Role | Agency / Agent / Celebrity / Official |
| `com/net/retrofit/bean/AgencyMemberDataDateInfo.java` | Agency / Agent / Celebrity Role | Agency / Agent / Celebrity / Official |
| `com/net/retrofit/bean/AgencyMemberDataInfoResponse.java` | Agency / Agent / Celebrity Role | Agency / Agent / Celebrity / Official |
| `com/net/retrofit/bean/AgencyMemberSalaryInfoResponse.java` | Agency / Agent / Celebrity Role | Agency / Agent / Celebrity / Official |
| `com/net/retrofit/bean/AgencyMemberWithdrawRecordResponse.java` | Agency / Agent / Celebrity Role | Agency / Agent / Celebrity / Official |
| `com/net/retrofit/bean/AgencyMemberWithdrawRecordVO.java` | Agency / Agent / Celebrity Role | Agency / Agent / Celebrity / Official |
| `com/net/retrofit/bean/AgencyTransferBeforeCheckResponse.java` | Agency / Agent / Celebrity Role | Agency / Agent / Celebrity / Official |
| `com/net/retrofit/bean/AgencyWithdrawBeforeCheckResponse.java` | Agency / Agent / Celebrity Role | Agency / Agent / Celebrity / Official |
| `com/net/retrofit/bean/AgencyWithdrawPriceListResponse.java` | Agency / Agent / Celebrity Role | Agency / Agent / Celebrity / Official |
| `com/net/retrofit/bean/AgencyWithdrawWayAccountInfoVO.java` | Agency / Agent / Celebrity Role | Agency / Agent / Celebrity / Official |
| `com/net/retrofit/bean/AgencyWithdrawWayListResponse.java` | Agency / Agent / Celebrity Role | Agency / Agent / Celebrity / Official |
| `com/net/retrofit/bean/ApplyAgencyListBean.java` | Agency / Agent / Celebrity Role | Agency / Agent / Celebrity / Official |
| `com/net/retrofit/bean/MainVoiceRoomRecommendListBeanV2.java` | Audio/Voice Room (Mic Seat System) | Audio / Voice Room (Mic Seats), VIP / Noble / CP Couple / Paid Access |
| `com/net/retrofit/bean/MallBean.java` | Store Buyer/Gifter vs Wearer (Frames & Entrances) | Store Buyer / Gifter vs Wearer (Frames & Entrances) |
| `com/net/retrofit/bean/PKUserBean.java` | PK Leader vs Competitor | PK Team Leader vs Challenger, VIP / Noble / CP Couple / Paid Access |
| `com/net/retrofit/bean/VoiceRoomGiftBean.java` | Audio/Voice Room (Mic Seat System) | Audio / Voice Room (Mic Seats) |
| `com/net/retrofit/bean/VoiceRoomInfoBean.java` | Audio/Voice Room (Mic Seat System) | Audio / Voice Room (Mic Seats), Store Buyer / Gifter vs Wearer (Frames & Entrances), VIP / Noble / CP Couple / Paid Access |
| `com/net/retrofit/bean/VoiceRoomPkInfoBean.java` | Audio/Voice Room (Mic Seat System) | Audio / Voice Room (Mic Seats), PK Team Leader vs Challenger |
| `com/net/retrofit/bean/VoiceRoomRankingUserResponse.java` | Audio/Voice Room (Mic Seat System) | Audio / Voice Room (Mic Seats), VIP / Noble / CP Couple / Paid Access |
| `com/net/retrofit/bean/VoiceRoomUserInfoResponse.java` | Audio/Voice Room (Mic Seat System) | Audio / Voice Room (Mic Seats), Store Buyer / Gifter vs Wearer (Frames & Entrances), VIP / Noble / CP Couple / Paid Access |
| `com/net/retrofit/bean/VoiceRoomVipResponse.java` | Audio/Voice Room (Mic Seat System) | Audio / Voice Room (Mic Seats) |
| `com/net/retrofit/bean/cmnpsoju.java` | VIP / CP / Paid Tier | VIP / Noble / CP Couple / Paid Access |
| `com/net/retrofit/bean/showroom/SRCommonRoomUser.java` | Store Buyer/Gifter vs Wearer (Frames & Entrances) | Store Buyer / Gifter vs Wearer (Frames & Entrances) |
| `com/net/retrofit/bean/showroom/SRCommonRoomViewer.java` | VIP / CP / Paid Tier | VIP / Noble / CP Couple / Paid Access |
| `com/net/retrofit/bean/showroom/SRCommonVideoChat.java` | Host vs Audience | Host / Room Owner vs Audience |
| `com/pairip/licensecheck/LicenseClient.java` | Self / Owner Perspective | Self / Owner View |
| `com/showroom/bean/MySRConfigBean.java` | Self / Owner Perspective | Self / Owner View |
| `com/showroom/bean/MyShowRoomConfigBean.java` | Self / Owner Perspective | Self / Owner View |
| `com/showroom/services/dispatcher/attachment/SRRoomActLevelUpGradeAttachment.java` | VIP / CP / Paid Tier | VIP / Noble / CP Couple / Paid Access |
| `com/showroom/ui/activity/setting/ShowRoomBlackListActivity.java` | Moderator / Ban / Blacklist Control | Room Moderator / Banned / Blacklisted |
| `com/showroom/ui/dialog/SRRoomInfoDialog.java` | Self / Owner Perspective | Self / Owner View |
| `com/showroom/ui/dialog/ikhwpfjl.java` | Host vs Audience | Host / Room Owner vs Audience |
| `com/showroom/ui/dialog/linkMic/SRHostAudienceConnectionDialog.java` | Co-Host / Slave / Audience View | Room Slave / Co-Host / Audience Perspective |
| `com/showroom/ui/fragment/linkMic/SRHostAudienceConnectionFragment.java` | Co-Host / Slave / Audience View | Room Slave / Co-Host / Audience Perspective |
| `com/showroom/ui/viewmodel/setting/SRRoomBlackListViewModel.java` | Moderator / Ban / Blacklist Control | Room Moderator / Banned / Blacklisted |
| `com/voiceroom/bean/VoiceRoomUserHeartBeatStatus.java` | Audio/Voice Room (Mic Seat System) | Audio / Voice Room (Mic Seats) |
| `com/voiceroom/bean/ivramyku.java` | Store Buyer/Gifter vs Wearer (Frames & Entrances) | Store Buyer / Gifter vs Wearer (Frames & Entrances) |
| `com/voiceroom/bean/msgattachments/ReconnectVoiceRoomAttachment.java` | Audio/Voice Room (Mic Seat System) | Audio / Voice Room (Mic Seats) |
| `com/voiceroom/bean/msgattachments/VoiceRoomActLevelUpGradeAttachment.java` | Audio/Voice Room (Mic Seat System) | Audio / Voice Room (Mic Seats), VIP / Noble / CP Couple / Paid Access |
| `com/voiceroom/bean/msgattachments/VoiceRoomActProgressAttachment.java` | Audio/Voice Room (Mic Seat System) | Audio / Voice Room (Mic Seats) |
| `com/voiceroom/bean/msgattachments/VoiceRoomActStartAttachment.java` | Audio/Voice Room (Mic Seat System) | Audio / Voice Room (Mic Seats) |
| `com/voiceroom/bean/msgattachments/VoiceRoomActStopAttachment.java` | Audio/Voice Room (Mic Seat System) | Audio / Voice Room (Mic Seats) |
| `com/voiceroom/bean/msgattachments/VoiceRoomTipsAttachment.java` | Audio/Voice Room (Mic Seat System) | Audio / Voice Room (Mic Seats) |
| `com/voiceroom/bean/msgattachments/parser/VoiceRoomCustomAttachParser.java` | Audio/Voice Room (Mic Seat System) | Audio / Voice Room (Mic Seats) |
| `com/voiceroom/bean/vryhnwqf.java` | Store Buyer/Gifter vs Wearer (Frames & Entrances) | Store Buyer / Gifter vs Wearer (Frames & Entrances), VIP / Noble / CP Couple / Paid Access |
| `com/voiceroom/constants/VoiceRoomMsgTypeEnum.java` | Audio/Voice Room (Mic Seat System) | Audio / Voice Room (Mic Seats) |
| `com/voiceroom/services/MusicPlayerService.java` | Self / Owner Perspective | Self / Owner View |
| `com/voiceroom/services/PkService.java` | PK Leader vs Competitor | PK Team Leader vs Challenger |
| `com/voiceroom/services/RTCService.java` | Host vs Audience | Host / Room Owner vs Audience |
| `com/voiceroom/services/VoiceRoomService.java` | Audio/Voice Room (Mic Seat System) | Audio / Voice Room (Mic Seats) |
| `com/voiceroom/services/imykhjxu.java` | Host vs Audience | Host / Room Owner vs Audience |
| `com/voiceroom/services/imynwpfb.java` | PK Leader vs Competitor | PK Team Leader vs Challenger |
| `com/voiceroom/ui/activity/AgencyDiamondEarningsActivity.java` | Agency / Agent / Celebrity Role | Agency / Agent / Celebrity / Official |
| `com/voiceroom/ui/activity/AgencyEditActivity.java` | Agency / Agent / Celebrity Role | Agency / Agent / Celebrity / Official |
| `com/voiceroom/ui/activity/AgencyReviewActivity.java` | Agency / Agent / Celebrity Role | Agency / Agent / Celebrity / Official |
| `com/voiceroom/ui/activity/AgencyRoomListActivity.java` | Agency / Agent / Celebrity Role | Agency / Agent / Celebrity / Official |
| `com/voiceroom/ui/activity/AgencySettlementDetailsActivity.java` | Agency / Agent / Celebrity Role | Agency / Agent / Celebrity / Official |
| `com/voiceroom/ui/activity/AgencySettlementRecordActivity.java` | Agency / Agent / Celebrity Role | Agency / Agent / Celebrity / Official |
| `com/voiceroom/ui/activity/AgencySignCeremonyActivity.java` | Agency / Agent / Celebrity Role | Agency / Agent / Celebrity / Official |
| `com/voiceroom/ui/activity/ApplyAgencyActivity.java` | Agency / Agent / Celebrity Role | Agency / Agent / Celebrity / Official |
| `com/voiceroom/ui/activity/JoinAgencyActivity.java` | Agency / Agent / Celebrity Role | Agency / Agent / Celebrity / Official |
| `com/voiceroom/ui/activity/SearchVoiceRoomActivity.java` | Audio/Voice Room (Mic Seat System) | Audio / Voice Room (Mic Seats) |
| `com/voiceroom/ui/activity/VoiceRoomActivity.java` | Audio/Voice Room (Mic Seat System) | Audio / Voice Room (Mic Seats) |
| `com/voiceroom/ui/activity/VoiceRoomAdminSetActivity.java` | Audio/Voice Room (Mic Seat System) | Audio / Voice Room (Mic Seats) |
| `com/voiceroom/ui/activity/VoiceRoomBackgroundActivity.java` | Audio/Voice Room (Mic Seat System) | Audio / Voice Room (Mic Seats) |
| `com/voiceroom/ui/activity/VoiceRoomBlackListActivity.java` | Audio/Voice Room (Mic Seat System) | Audio / Voice Room (Mic Seats), Room Moderator / Banned / Blacklisted |
| `com/voiceroom/ui/activity/VoiceRoomDebutActivity.java` | Audio/Voice Room (Mic Seat System) | Audio / Voice Room (Mic Seats) |
| `com/voiceroom/ui/activity/VoiceRoomInviteActivity.java` | Audio/Voice Room (Mic Seat System) | Audio / Voice Room (Mic Seats) |
| `com/voiceroom/ui/activity/VoiceRoomInviteDetailsActivity.java` | Audio/Voice Room (Mic Seat System) | Audio / Voice Room (Mic Seats) |
| `com/voiceroom/ui/activity/VoiceRoomMyLevelActivity.java` | Audio/Voice Room (Mic Seat System) | Audio / Voice Room (Mic Seats) |
| `com/voiceroom/ui/activity/VoiceRoomRoomSetActivity.java` | Audio/Voice Room (Mic Seat System) | Self / Owner View, Audio / Voice Room (Mic Seats) |
| `com/voiceroom/ui/activity/VoiceRoomVipActivity.java` | Audio/Voice Room (Mic Seat System) | Audio / Voice Room (Mic Seats) |
| `com/voiceroom/ui/activity/VoiceRoomWalletActivity.java` | Audio/Voice Room (Mic Seat System) | Audio / Voice Room (Mic Seats) |
| `com/voiceroom/ui/activity/agency/AgencyCreateActivity.java` | Agency / Agent / Celebrity Role | Agency / Agent / Celebrity / Official |
| `com/voiceroom/ui/activity/agency/AgencyCreateApplyingActivity.java` | Agency / Agent / Celebrity Role | Agency / Agent / Celebrity / Official |
| `com/voiceroom/ui/activity/agency/AgencyInfoActivity.java` | Agency / Agent / Celebrity Role | Agency / Agent / Celebrity / Official |
| `com/voiceroom/ui/activity/agency/AgencyInviteMemberActivity.java` | Agency / Agent / Celebrity Role | Agency / Agent / Celebrity / Official |
| `com/voiceroom/ui/activity/agency/AgencyMasterAndMemberDetailsActivity.java` | Agency / Agent / Celebrity Role | Agency / Agent / Celebrity / Official |
| `com/voiceroom/ui/activity/agency/AgencyMemberWithdrawRecordActivity.java` | Agency / Agent / Celebrity Role | Agency / Agent / Celebrity / Official |
| `com/voiceroom/ui/activity/agency/AgencyMembersActivity.java` | Agency / Agent / Celebrity Role | Agency / Agent / Celebrity / Official |
| `com/voiceroom/ui/activity/agency/AgencyMembersSearchActivity.java` | Agency / Agent / Celebrity Role | Agency / Agent / Celebrity / Official |
| `com/voiceroom/ui/activity/agency/AgencySearchDetailsActivity.java` | Agency / Agent / Celebrity Role | Agency / Agent / Celebrity / Official |
| `com/voiceroom/ui/activity/agency/AgencySettingsActivity.java` | Agency / Agent / Celebrity Role | Agency / Agent / Celebrity / Official |
| `com/voiceroom/ui/activity/agency/AgencyTransferActivity.java` | Agency / Agent / Celebrity Role | Agency / Agent / Celebrity / Official |
| `com/voiceroom/ui/activity/agency/AgencyWithdrawActivity.java` | Agency / Agent / Celebrity Role | Agency / Agent / Celebrity / Official |
| `com/voiceroom/ui/activity/agency/AgencyWithdrawAgentConfirmAgainActivity.java` | Agency / Agent / Celebrity Role | Agency / Agent / Celebrity / Official |
| `com/voiceroom/ui/activity/agency/AgencyWithdrawMethodActivity.java` | Agency / Agent / Celebrity Role | Agency / Agent / Celebrity / Official |
| `com/voiceroom/ui/activity/agency/AgencyWithdrawPersonalConfirmAgainActivity.java` | Agency / Agent / Celebrity Role | Agency / Agent / Celebrity / Official |
| `com/voiceroom/ui/activity/voiceroomPreview/VoiceRoomPreviewActivity.java` | Audio/Voice Room (Mic Seat System) | Audio / Voice Room (Mic Seats) |
| `com/voiceroom/ui/activity/voiceroomPreview/VoiceRoomSetBackgroundActivity.java` | Audio/Voice Room (Mic Seat System) | Audio / Voice Room (Mic Seats) |
| `com/voiceroom/ui/adapter/AgencyCountryAdapter.java` | Agency / Agent / Celebrity Role | Agency / Agent / Celebrity / Official |
| `com/voiceroom/ui/adapter/AgencyDiamondEarningsAdapter.java` | Agency / Agent / Celebrity Role | Agency / Agent / Celebrity / Official |
| `com/voiceroom/ui/adapter/AgencyInfoAgencyMemberAdapter.java` | Agency / Agent / Celebrity Role | Agency / Agent / Celebrity / Official |
| `com/voiceroom/ui/adapter/AgencyInfoRoomItemAdapter.java` | Agency / Agent / Celebrity Role | Agency / Agent / Celebrity / Official |
| `com/voiceroom/ui/adapter/AgencyReviewBaseAdapter.java` | Agency / Agent / Celebrity Role | Agency / Agent / Celebrity / Official |
| `com/voiceroom/ui/adapter/AgencySettlementDetailsAdapter.java` | Agency / Agent / Celebrity Role | Agency / Agent / Celebrity / Official |
| `com/voiceroom/ui/adapter/AgencySettlementDetailsItemAdapter.java` | Agency / Agent / Celebrity Role | Agency / Agent / Celebrity / Official |
| `com/voiceroom/ui/adapter/AgencySettlementRecordAdapter.java` | Agency / Agent / Celebrity Role | Agency / Agent / Celebrity / Official |
| `com/voiceroom/ui/adapter/AgencySettlementRecordItemAdapter.java` | Agency / Agent / Celebrity Role | Agency / Agent / Celebrity / Official |
| `com/voiceroom/ui/adapter/ApplyAgencyListAdapter.java` | Agency / Agent / Celebrity Role | Agency / Agent / Celebrity / Official |
| `com/voiceroom/ui/adapter/AudienceApplyUpMicAdapter.java` | Co-Host / Slave / Audience View | Room Slave / Co-Host / Audience Perspective |
| `com/voiceroom/ui/adapter/VoiceRoomActLevelAdapter.java` | Audio/Voice Room (Mic Seat System) | Audio / Voice Room (Mic Seats) |
| `com/voiceroom/ui/adapter/VoiceRoomActPrizeAdapter.java` | Audio/Voice Room (Mic Seat System) | Audio / Voice Room (Mic Seats) |
| `com/voiceroom/ui/adapter/VoiceRoomActRewardAdapter.java` | Audio/Voice Room (Mic Seat System) | Audio / Voice Room (Mic Seats) |
| `com/voiceroom/ui/adapter/VoiceRoomAdminSetByAdminAdapter.java` | Audio/Voice Room (Mic Seat System) | Audio / Voice Room (Mic Seats) |
| `com/voiceroom/ui/adapter/VoiceRoomAdminSetByMemberAdapter.java` | Audio/Voice Room (Mic Seat System) | Audio / Voice Room (Mic Seats) |
| `com/voiceroom/ui/adapter/VoiceRoomBackgroundAdapter.java` | Audio/Voice Room (Mic Seat System) | Audio / Voice Room (Mic Seats) |
