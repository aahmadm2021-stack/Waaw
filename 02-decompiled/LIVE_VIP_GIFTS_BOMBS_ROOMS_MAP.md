# خريطة أنظمة الغرف، الـ VIP، القنابل، متجر الإطارات والدخوليات، الهدايا، وSVGA — com.bufallobill.pikatburungributmerdu

> يمنع هذا التقرير الخلط بين **الغرف الصوتية (Audio/Voice Rooms)** و**غرف البث المرئي (Video Live Rooms)**، ويحدد آلية عمل كل ميزة (VIP، القنابل/صناديق الحظ، **متجر الإطارات والدخوليات**، والهدايا) ومكان ملفات `.svga` ودور كل منها في الشاشات.

- **كلاسات الغرف الصوتية (`Audio/Voice`)**: 259 | **كلاسات البث المرئي (`Video Live`)**: 11
- **كلاسات الـ `VIP / Noble`**: 19 | **موارد VIP المكتشفة**: 60
- **كلاسات القنابل / صناديق الحظ (`Bomb / LuckyBox / RedPacket`)**: 25
- **كلاسات متجر الإطارات والدخوليات (`Mall / DressUp / Frames / Mounts`)**: 41 | **موارد الإطارات والدخوليات**: 83
- **كلاسات الهدايا**: 104 | **ملفات ومراجع `.svga` / `.pag` / الرسوميات**: 70

---

## 1. الفصل الصارم بين أنواع الغرف وآلية عمل كل نوع (Audio vs. Video Rooms)

| وجه المقارنة | أ) الغرف الصوتية (Audio / Voice Room) | ب) غرف الفيديو المباشر (Video Live Room) |
| --- | --- | --- |
| **مكوّن الوسائط (RTC)** | بث صوتي فقط (`enableLocalVideo(false)` / Voice Seats) + مؤثرات BGM وموجات الصوت | كاميرا كاملة (`SurfaceView` / `TextureView` + `setupLocalVideo` + فلاتر تجميل) |
| **آلية التفاعل** | شبكة مقاعد مايك (1 مضيف + مقاعد ضيوف) مع طلب مايك، قفل/فتح المقعد، كتم المايك | بث المضيف الفردي (`Master`) أو فيديو متعدد/PK (`Slave`/`Multi`) + تذاكر بث مدفوعة |
| **أدوار المستخدمين** | صاحب الغرفة (`Master`) -> الضيف على المايك (`OnMic`) -> المشرف (`RoomManager`) -> المستمع -> المحظور | المذيع (`Master`) -> الضيف المشارك (`Slave`) -> المشرف (`RoomManager`) -> المشاهد -> المحظور |
| **الشاشات التابعة حصراً** | `VoiceRoomPasswordCallback`, `IModuleMainVoiceRoomProvider`, `IModuleVoiceRoomByRankProvider`, `EnterVoiceRoomUtils`, `VoiceRoomInGameTipsDialog` | `RtcService`, `ShowRoomPreviewActivity`, `SRLiveRoomNoStateAdapter`, `SRLiveRoomStateAdapter`, `SRMyRecentLiveRoomFragment` |

### أ) كلاسات وملفات Layout الغرف الصوتية (Audio / Voice Room Only)
| الكلاس | الدور داخل الغرفة الصوتية | الإشارات البرمجية |
| --- | --- | --- |
| `VoiceRoomPasswordCallback` | Room Component / Overlay | NameMatch |
| `IModuleMainVoiceRoomProvider` | Room Component / Overlay | NameMatch, voiceroom |
| `IModuleVoiceRoomByRankProvider` | Room Component / Overlay | NameMatch, voiceroom |
| `EnterVoiceRoomUtils` | Room Component / Overlay | NameMatch, voiceroom |
| `VoiceRoomInGameTipsDialog` | Room Component / Overlay | NameMatch |
| `VoiceRoomTipsDialog` | Room Component / Overlay | NameMatch |
| `VoiceRoomUserMedalView` | Room Component / Overlay | NameMatch |
| `MainVoiceRoomRecommendListBeanV2` | Room Component / Overlay | NameMatch, voiceroom |
| `VoiceRoomCreateTag` | Room Master / Host (المضيف / المذيع) | NameMatch |
| `VoiceRoomGiftBean` | Room Component / Overlay | NameMatch, voiceroom |
| `VoiceRoomInfoBean` | Room Component / Overlay | NameMatch, voiceroom |
| `VoiceRoomPkInfoBean` | PK Battle Overlay (تحدي PK داخل الغرفة) | NameMatch |
| `VoiceRoomRankingUserResponse` | Room Component / Overlay | NameMatch, voiceroom |
| `VoiceRoomUserInfoResponse` | Room Component / Overlay | NameMatch, voiceroom |
| `VoiceRoomVipResponse` | Room Component / Overlay | NameMatch, voiceroom |
| `BaseVoiceRoomGiftViewHolder` | Room Component / Overlay | NameMatch |
| `SRMultiVideoMicSeatLayout` | Mic Seat Controller (إدارة مقاعد المايك) | NameMatch |
| `SeatsPreviewType` | Mic Seat Controller (إدارة مقاعد المايك) | voiceroom, micSeat |
| `VoiceRoomUserHeartBeatStatus` | Room Component / Overlay | NameMatch, voiceroom |
| `ReconnectVoiceRoomAttachment` | Room Component / Overlay | NameMatch, voiceroom |
| `VoiceRoomActLevelUpGradeAttachment` | Room Component / Overlay | NameMatch, voiceroom |
| `VoiceRoomActProgressAttachment` | Room Component / Overlay | NameMatch, voiceroom |
| `VoiceRoomActStartAttachment` | Room Component / Overlay | NameMatch, voiceroom |
| `VoiceRoomActStopAttachment` | Room Component / Overlay | NameMatch, voiceroom |
| `VoiceRoomTipsAttachment` | Room Component / Overlay | NameMatch, voiceroom |
| `VoiceRoomCustomAttachParser` | Room Component / Overlay | NameMatch, voiceroom |
| `VoiceRoomMsgTypeEnum` | Room Component / Overlay | NameMatch, voiceroom |
| `RTCService` | Room Component / Overlay | voiceroom, downMic, upMic |
| `VoiceRoomService` | Room Component / Overlay | NameMatch, voiceroom |
| `SearchVoiceRoomActivity` | Room Component / Overlay | NameMatch, voiceroom |
| `VoiceRoomActivity` | Room Component / Overlay | NameMatch, voiceroom |
| `VoiceRoomAdminSetActivity` | Room Moderator / Banned Control (المشرف / الحظر) | NameMatch, voiceroom |
| `VoiceRoomBackgroundActivity` | Room Component / Overlay | NameMatch, voiceroom |
| `VoiceRoomBlackListActivity` | Room Moderator / Banned Control (المشرف / الحظر) | NameMatch, voiceroom |
| `VoiceRoomDebutActivity` | Room Component / Overlay | NameMatch, voiceroom |
| `VoiceRoomInviteActivity` | Room Component / Overlay | NameMatch, voiceroom |
| `VoiceRoomInviteDetailsActivity` | Co-Host / Audience / Viewer (المساعد / المشاهد) | NameMatch, voiceroom |
| `VoiceRoomMyLevelActivity` | Room Component / Overlay | NameMatch, voiceroom |
| `VoiceRoomRoomSetActivity` | Room Component / Overlay | NameMatch, voiceroom |
| `VoiceRoomVipActivity` | Room Component / Overlay | NameMatch, voiceroom |

- **ملفات XML الخاصة بالغرف الصوتية/المايكات (40)**: `res/layout/activity_voice_room_set_background.xml`, `res/layout/chat_message_invite_game_voice_room.xml`, `res/layout/chat_message_invite_voice_room.xml`, `res/layout/dialog_invite_up_mic.xml`, `res/layout/dialog_sr_host_invite_mic_user.xml`, `res/layout/dialog_sr_invite_mic.xml`, `res/layout/fragment_sr_settlement_link_mic_data.xml`, `res/layout/item_sr_invite_mic_user.xml`, `res/layout/item_voice_room_card_medals.xml`, `res/layout/item_voice_room_medals.xml`, `res/layout/module_mine_fragment_preview_mic_wave.xml`, `res/layout/view_sr_four_video_mic_seat_layout.xml`, `res/layout/view_sr_link_mic.xml`, `res/layout/voice_room_activity_agency_search_details.xml`, `res/layout/voice_room_dialog_agency_overdraw.xml`, `res/layout/voice_room_dialog_agency_overdraw_success.xml`, `res/layout/voice_room_fragment_top_bar_ordinarl.xml`, `res/layout/voice_room_item_cp_record.xml`, `res/layout/voice_room_item_transaction_details_salary.xml`, `res/layout/voice_room_item_user_room_card_operate.xml`, `res/layout/voice_room_view_cp_detail_progress.xml`, `res/layout/voiceroom_activity_voice_room.xml`, `res/layout/voiceroom_activity_voice_room_preview.xml`, `res/layout/voiceroom_base_voice_room_mic_avatar.xml`, `res/layout/voiceroom_base_voice_room_msg_by_avatar.xml`, `res/layout/voiceroom_dialog_apply_up_mic.xml`, `res/layout/voiceroom_dialog_invite_up_mic.xml`, `res/layout/voiceroom_dialog_mic_base_rig.xml`, `res/layout/voiceroom_dialog_up_mic_select.xml`, `res/layout/voiceroom_dialog_voice_room_chat_input.xml`, `res/layout/voiceroom_dialog_voice_room_exit.xml`, `res/layout/voiceroom_dialog_voice_room_exit_preview.xml`, `res/layout/voiceroom_fragment_apply_up_mic_waiting.xml`, `res/layout/voiceroom_fragment_baloot_mic_layout.xml`, `res/layout/voiceroom_fragment_cp_mic_layout.xml`, `res/layout/voiceroom_fragment_main_voice.xml`, `res/layout/voiceroom_fragment_main_voice_follow.xml`, `res/layout/voiceroom_fragment_main_voice_follow_list.xml`, `res/layout/voiceroom_fragment_mic_seat_wrapper.xml`, `res/layout/voiceroom_fragment_mic_seat_wrapper_preview.xml`

### ب) كلاسات وملفات Layout غرف البث المرئي (Video Live Room Only)
| الكلاس | الدور داخل غرفة الفيديو | الإشارات البرمجية |
| --- | --- | --- |
| `RtcService` | Room Component / Overlay | TextureView, VideoCanvas, videoCanvas, textureView |
| `ShowRoomPreviewActivity` | Room Component / Overlay | TextureView, VideoCanvas, textureView, videoCanvas |
| `SRLiveRoomNoStateAdapter` | Room Component / Overlay | NameMatch |
| `SRLiveRoomStateAdapter` | Room Component / Overlay | NameMatch |
| `SRMyRecentLiveRoomFragment` | Room Component / Overlay | NameMatch |
| `SRVideoContainerFragment` | Room Component / Overlay | VideoCanvas, videoCanvas |
| `SRVideoFragment` | Room Component / Overlay | TextureView, VideoCanvas, textureView, videoCanvas |
| `vrmdykex` | Room Component / Overlay | VideoCanvas, videoCanvas |
| `SRLinkMicFloatView` | Mic Seat Controller (إدارة مقاعد المايك) | TextureView, VideoCanvas, textureView, videoCanvas |
| `vmkneqpo` | Room Component / Overlay | SurfaceView, TextureView |
| `cmnpsoju` | Room Component / Overlay | TextureView, VideoCanvas, videoCanvas, textureView |

- **ملفات XML الخاصة بغرف الفيديو والبث المدفوع (38)**: `res/layout/fragment_sr_room_anim.xml`, `res/layout/fragment_sr_select_live_room.xml`, `res/layout/module_main_activity_pk_ranking.xml`, `res/layout/module_main_adapter_pk_ranking_item.xml`, `res/layout/module_main_dialog_pk_ranking_rule.xml`, `res/layout/module_main_fragment_pk_ranking_last_week_top.xml`, `res/layout/module_main_fragment_pk_ranking_reward_list.xml`, `res/layout/module_main_fragment_pk_ranking_top_list.xml`, `res/layout/module_main_pk_ranking_reward_base.xml`, `res/layout/module_main_pk_reward_list_center_one.xml`, `res/layout/module_main_pk_reward_list_left_one.xml`, `res/layout/module_main_pk_reward_list_one.xml`, `res/layout/module_main_pk_reward_list_right_one.xml`, `res/layout/module_mian_pk_ranking_reward_list_title.xml`, `res/layout/voiceroom_dialog_pk_ranking.xml`, `res/layout/voiceroom_dialog_pk_read.xml`, `res/layout/voiceroom_dialog_pk_record.xml`, `res/layout/voiceroom_dialog_pk_result.xml`, `res/layout/voiceroom_dialog_pk_start.xml`, `res/layout/voiceroom_fragment_agency_master_data.xml`, `res/layout/voiceroom_fragment_agency_master_salary.xml`, `res/layout/voiceroom_fragment_agency_master_wallet.xml`, `res/layout/voiceroom_fragment_anim.xml`, `res/layout/voiceroom_fragment_cp_love_trajectory.xml`, `res/layout/voiceroom_fragment_pk_host_mic.xml`, `res/layout/voiceroom_fragment_pk_mic_layout.xml`, `res/layout/voiceroom_fragment_pk_mic_seat.xml`, `res/layout/voiceroom_fragment_pk_ranking.xml`, `res/layout/voiceroom_fragment_top_bar_pk_ranking.xml`, `res/layout/voiceroom_item_agency_master_data.xml`, `res/layout/voiceroom_item_agency_master_salary.xml`, `res/layout/voiceroom_item_pk_camp_top_three.xml`, `res/layout/voiceroom_item_pk_mic_seat.xml`, `res/layout/voiceroom_item_pk_ranking.xml`, `res/layout/voiceroom_item_pk_read_time.xml`, `res/layout/voiceroom_item_pk_record.xml`, `res/layout/voiceroom_item_pk_result_list.xml`, `res/layout/voiceroom_pk_progressbar_layout.xml`

### ج) الطبقات المشتركة داخل الغرفة (Chat / Overlays / Controls)
| الكلاس | الوظيفة |
| --- | --- |
| `RoomHomeListOnlineMemberView` | Room Component / Overlay |
| `RoomMicDiffuseView` | Mic Seat Controller (إدارة مقاعد المايك) |
| `RoomFullScreenAnimView` | Room Component / Overlay |
| `RoomPlayResourceView` | Room Component / Overlay |
| `ShowRoomBaseFragment` | Room Component / Overlay |
| `ShowRoomListActivity` | Room Component / Overlay |
| `ShowRoomSettlementActivity` | Room Component / Overlay |
| `ShowRoomAdminSetActivity` | Room Moderator / Banned Control (المشرف / الحظر) |
| `ShowRoomBlackListActivity` | Room Moderator / Banned Control (المشرف / الحظر) |
| `ShowRoomSettingActivity` | Room Component / Overlay |
| `SRRoomGiftDialog` | Room Component / Overlay |
| `SRRoomInfoDialog` | Room Component / Overlay |
| `SRRoomRankingDialog` | Room Component / Overlay |
| `SRRoomWarningDialog` | Room Moderator / Banned Control (المشرف / الحظر) |
| `ShowRoomCardDialog` | Room Component / Overlay |
| `ShowRoomChatInputDialog` | Room Component / Overlay |
| `ShowRoomEmoticonsDialog` | Room Component / Overlay |
| `SRHostLiveInteractionDialog` | Room Master / Host (المضيف / المذيع) |
| `SRLiveInteractionDialog` | Room Component / Overlay |
| `SRSetRoomNameDialog` | Room Component / Overlay |
| `SRSetRoomNoticeDialog` | Room Component / Overlay |
| `SRLiveEndFragment` | Room Component / Overlay |
| `ShowRoomEmoticonsFragment` | Room Component / Overlay |
| `ShowRoomFragment` | Room Component / Overlay |
| `ShowRoomListFragment` | Room Component / Overlay |
| `SRRoomAnimFragment` | Room Component / Overlay |
| `SRRoomGiftActivityFragment` | Room Component / Overlay |
| `SRRoomGiftWeekFirstPeriodFragment` | Room Component / Overlay |
| `SRSelectLiveFragment` | Room Component / Overlay |
| `ShowRoomAdminSetByAdminFragment` | Room Moderator / Banned Control (المشرف / الحظر) |

---

## 2. نظام الـ VIP والنبلاء (الأدوار، الامتيازات، والموارد)
- **دور المشتري/المُهدي (`Buyer/Sender`)**: شاشات الشراء والتجديد وإهداء الـ VIP لصديق.
- **دور حامل الـ VIP (`VIP Holder`)**: شارة المستوى (`vipGrade`/`nobleLevel`)، مركبة دخول `SVGA` عند دخول الغرفة، إطار صورة (`Avatar Frame`)، فقاعة دردشة، وضع التخفي/مكافحة الطرد (`stealth`/`antiKick`) حسب الكود.
- **دور الزائر غير المشترك (`Non-VIP`)**: يرى شارات وامتيازات الـ VIP للآخرين وتظهر له أزرار الترقية/الاشتراك.

| كلاس الـ VIP | الدور / المسؤولية | الحقول والدوال المكتشفة |
| --- | --- | --- |
| `CarInfoResponse` | VIP Tiers & Privileges Showcase | vipLevel, vipExpireDate |
| `UserBean` | VIP Gating / Badge / Entrance Effect | vipLevel |
| `MainVoiceRoomRecommendListBeanV2` | VIP Gating / Badge / Entrance Effect | vipLevel |
| `PKUserBean` | VIP Gating / Badge / Entrance Effect | vipLevel |
| `VoiceRoomInfoBean` | VIP Tiers & Privileges Showcase | vipLevel |
| `VoiceRoomRankingUserResponse` | VIP Gating / Badge / Entrance Effect | vipLevel |
| `VoiceRoomUserInfoResponse` | VIP Tiers & Privileges Showcase | vipLevel |
| `VoiceRoomVipResponse` | VIP Model / Controller | VoiceRoomVipResponse |
| `cmnpsoju` | VIP Gating / Badge / Entrance Effect | vipLevel |
| `SRCommonRoomViewer` | VIP Gating / Badge / Entrance Effect | vipLevel |
| `SRRoomActLevelUpGradeAttachment` | VIP Tiers & Privileges Showcase | vipLevel |
| `VoiceRoomActLevelUpGradeAttachment` | VIP Tiers & Privileges Showcase | vipLevel |
| `vryhnwqf` | VIP Gating / Badge / Entrance Effect | vipLevel |
| `VoiceRoomVipActivity` | VIP Model / Controller | VoiceRoomVipActivity |
| `VoiceRoomVipIdAdapter` | VIP Model / Controller | VoiceRoomVipIdAdapter |
| `VoiceRoomVipPrivilegeAdapter` | VIP Tiers & Privileges Showcase | VoiceRoomVipPrivilegeAdapter |
| `VoiceRoomVipFragment` | VIP Model / Controller | VoiceRoomVipFragment |
| `VoiceRoomVipViewModel` | VIP Model / Controller | buyVip |
| `vmkneqpo` | VIP Model / Controller | buyVip |

- **ملفات Layout الـ VIP (6)**: `res/layout/item_user_vip_tab.xml`, `res/layout/item_vip_price.xml`, `res/layout/voiceroom_activity_vip.xml`, `res/layout/voiceroom_fragment_vip.xml`, `res/layout/voiceroom_item_vip_id.xml`, `res/layout/voiceroom_item_vip_privilege.xml`
- **موارد وصور VIP في `res/` و`assets/` (60)**: `assets/voicerroom_pk_mvp_avatar_frame.svga`, `res/drawable/bg_copy_bubble.xml`, `res/drawable/bg_select_vip_price.xml`, `res/drawable/bg_sr_default_bubble.xml`, `res/drawable/bg_user_card_avatar_frame.xml`, `res/drawable/bg_vip_price_tag.xml`, `res/drawable/btn_sure_mount_wall.xml`, `res/drawable/honor_wall_bottom_bar_mount.xml`, `res/drawable/voiceroom_bg_default_bubble.xml`, `res/drawable/voiceroom_bg_twenty_chat_bubble.xml`, `res/mipmap-ldrtl-xxxhdpi-v17/bg_mine_vip.png`, `res/mipmap-ldrtl-xxxhdpi-v17/icon_top_ranked_avatar_frame_1.9.png`, `res/mipmap-ldrtl-xxxhdpi-v17/icon_top_ranked_avatar_frame_2.9.png`, `res/mipmap-ldrtl-xxxhdpi-v17/icon_top_ranked_avatar_frame_3.9.png`, `res/mipmap-ldrtl-xxxhdpi-v17/icon_vip_title_end.png`, `res/mipmap-ldrtl-xxxhdpi-v17/icon_vip_title_start.png`, `res/mipmap-ldrtl-xxxhdpi-v17/lucky_gift_bg_bubble.png`, `res/mipmap-ldrtl-xxxhdpi-v17/voiceroom_icon_vip_id_left.png`, `res/mipmap-ldrtl-xxxhdpi-v17/voiceroom_icon_vip_id_right.png`, `res/mipmap-ldrtl-xxxhdpi-v17/voiceroom_lucky_gift_bg_bubble.png`, `res/mipmap-xxxhdpi-v4/bg_buy_vip.png`, `res/mipmap-xxxhdpi-v4/bg_game_win_gold_bubble.png`, `res/mipmap-xxxhdpi-v4/bg_game_win_gold_bubble_scrolling.png`, `res/mipmap-xxxhdpi-v4/bg_mine_vip.png`, `res/mipmap-xxxhdpi-v4/bg_mount_wall_item.png`, `res/mipmap-xxxhdpi-v4/bg_mount_wall_total.png`, `res/mipmap-xxxhdpi-v4/bg_privil_item_vip1.webp`, `res/mipmap-xxxhdpi-v4/bg_privil_item_vip2.webp`, `res/mipmap-xxxhdpi-v4/bg_privil_item_vip3.webp`, `res/mipmap-xxxhdpi-v4/bg_privil_item_vip4.webp`, `res/mipmap-xxxhdpi-v4/bg_privil_item_vip5.webp`, `res/mipmap-xxxhdpi-v4/bg_privil_item_vip6.png`, `res/mipmap-xxxhdpi-v4/bg_privil_item_vip7.png`, `res/mipmap-xxxhdpi-v4/bg_privil_item_vip8.png`, `res/mipmap-xxxhdpi-v4/bg_vip1_bottom.webp`, `res/mipmap-xxxhdpi-v4/bg_vip1_item.webp`, `res/mipmap-xxxhdpi-v4/bg_vip1_top_bg_res.webp`, `res/mipmap-xxxhdpi-v4/bg_vip2_bottom.webp`, `res/mipmap-xxxhdpi-v4/bg_vip2_item.webp`, `res/mipmap-xxxhdpi-v4/bg_vip2_top_bg_res.webp`
- **واجهات VIP API / URLs**: `[POST] user/vip/conf/groupByNameVipConf -> nesgojbt.vmkneqpo.iraweftu() : rmdnweqx<akwqpsfx<List<VoiceRoomVipResponse>>>`, `[POST] user/userVip/buyVip -> nesgojbt.vmkneqpo.rchwesbt() : rmdnweqx<akwqpsfx<BuyBaseResponse>>`
- **نصوص VIP المستخرجة**: `text_become_vip`: "Become VIP" | `text_level_benefits`: "Level Privilege" | `text_mine_no_vip`: "You have not activated vip yet" | `text_select_vip`: "Subcribe as a VIP" | `text_vip_1`: "Privileged VIP Identity" | `text_vip_2`: "Red name display" | `text_vip_3`: "Country Fliter" | `text_vip_4`: "Disturbance free mode" | `text_vip_5`: "Priority recommendation" | `text_vip_des_1`: "An exclusive display that looks special in a crowd" | `text_vip_des_2`: "The name will be displayed in red letters to highlight the honorable identity" | `text_vip_des_4`: "After opening, others will not be able to send me messages" | `text_vip_des_5`: "High priority recommendation to quality users, make chatting easier" | `text_vip_expiration_time`: "VIP expiration time %s" | `text_vip_format`: "%s days VIP" | `text_vip_mine_format`: "VIP%s" | `text_vip_visitor_no_look`: "She's very interested in you" | `text_visitor_vip_bug`: "Activate membership" | `text_visitor_vip_bug_tip`: "Unlock my visitors" | `voiceroom_text_aritocracy`: "VIP" | `voiceroom_text_buy_vip_tip_format`: "Are you sure to pay %s coins to become VIP" | `voiceroom_text_exclusive_privilege`: "Exclusive privilege" | `voiceroom_text_join_vip`: "Join VIP" | `voiceroom_text_renew_vip`: "Renew VIP" | `voiceroom_text_renew_vip_tip_format`: "Are you sure to pay %s coins to renew VIP"

---

## 3. نظام القنابل وصناديق الحظ والظرف الأحمر (Bombs / LuckyBox / RedPacket — آلية العمل)
> **تسلسل العمل القياسي في الكود**:
> 1. **الإطلاق/الشحن (`Launch`)**: تفعيل القنبلة/الصندوق عبر إنفاق عملات/هدايا بالغرفة أو شحن عداد التقدم.
> 2. **العد التنازلي والبث (`Countdown & Broadcast`)**: إرسال إشعار Socket/IM لجميع من في الغرفة مع مؤقت عد تنازلي عائم فوق الغرفة.
> 3. **الالتقاط (`Claim / Grab`)**: عند انتهاء العد التنازلي يضغط الحضور لالتقاط المكافأة وفق شروط الأهلية (متابعة/تواجد بالغرفة).
> 4. **التشغيل البصري (`Visuals`)**: تشغيل أنيميشن `.svga` للانفجار/الفتح وعرض قائمة الفائزين.

| كلاس القنبلة / الصندوق | المرحلة في دورة العمل | الإشارات والحقول المكتشفة |
| --- | --- | --- |
| `LuckyBagListResponse` | 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split) | LuckyBagListResponse |
| `SendLuckyBagPageInfo` | 1) الإطلاق والشحن (Launch / Recharge Trigger) | SendLuckyBagPageInfo |
| `LuckyBagTimeDownBean` | 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split) | LuckyBagTimeDownBean |
| `SRLuckyBagService` | 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split) | SRLuckyBagService |
| `SRLuckyBagListDialogFragment` | 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split) | SRLuckyBagListDialogFragment |
| `SRSendLuckyBagAnimFragment` | 1) الإطلاق والشحن (Launch / Recharge Trigger) | SRSendLuckyBagAnimFragment |
| `SRSendLuckyBagAnimViewModel` | 1) الإطلاق والشحن (Launch / Recharge Trigger) | SRSendLuckyBagAnimViewModel |
| `SRLuckyBagListViewModel` | 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split) | SRLuckyBagListViewModel |
| `LuckyBagService` | 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split) | LuckyBagService |
| `SendLuckyBagGiftNumAdapter` | 1) الإطلاق والشحن (Launch / Recharge Trigger) | SendLuckyBagGiftNumAdapter |
| `SendLuckyBagSelectCoinAdapter` | 1) الإطلاق والشحن (Launch / Recharge Trigger) | SendLuckyBagSelectCoinAdapter |
| `SendLuckyBagSelectGiftAdapter` | 1) الإطلاق والشحن (Launch / Recharge Trigger) | SendLuckyBagSelectGiftAdapter |
| `SendLuckyBagSelectNumAdapter` | 1) الإطلاق والشحن (Launch / Recharge Trigger) | SendLuckyBagSelectNumAdapter |
| `LuckyBagListDialogFragment` | 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split) | LuckyBagListDialogFragment |
| `SendLuckyBagCoinFragment` | 1) الإطلاق والشحن (Launch / Recharge Trigger) | SendLuckyBagCoinFragment |
| `SendLuckyBagDialog` | 1) الإطلاق والشحن (Launch / Recharge Trigger) | SendLuckyBagDialog |
| `SendLuckyBagGiftFragment` | 1) الإطلاق والشحن (Launch / Recharge Trigger) | SendLuckyBagGiftFragment |
| `SendLuckyBagRulesFragment` | 1) الإطلاق والشحن (Launch / Recharge Trigger) | SendLuckyBagRulesFragment |
| `SendLuckyBagSelectCoinGiftParentFragment` | 1) الإطلاق والشحن (Launch / Recharge Trigger) | SendLuckyBagSelectCoinGiftParentFragment |
| `SendLuckyBagAnimFragment` | 1) الإطلاق والشحن (Launch / Recharge Trigger) | SendLuckyBagAnimFragment |
| `SendLuckyBagAnimViewModel` | 1) الإطلاق والشحن (Launch / Recharge Trigger) | SendLuckyBagAnimViewModel |
| `LuckyBagListViewModel` | 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split) | LuckyBagListViewModel |
| `SendLuckyBagDialogViewModel` | 1) الإطلاق والشحن (Launch / Recharge Trigger) | SendLuckyBagDialogViewModel |
| `LuckyBagBannerEffect` | 2) العد التنازلي والبث بالغرفة (Countdown & Room Broadcast) | LuckyBagBannerEffect |
| `vmkneqpo` | 2) العد التنازلي والبث بالغرفة (Countdown & Room Broadcast) | luckyBag, countdown |

- **ملفات Layout القنابل والصناديق (21)**: `res/layout/fragment_sr_send_lucky_bag_anim.xml`, `res/layout/showroom_fragment_lucky_bag_list.xml`, `res/layout/showroom_item_lucky_bag_list.xml`, `res/layout/showroom_item_msg_send_lucky_bag.xml`, `res/layout/view_sr_lucky_bag_banner_text.xml`, `res/layout/voiceroom_dialog_send_lucky_bag.xml`, `res/layout/voiceroom_fragment_lucky_bag_list.xml`, `res/layout/voiceroom_fragment_send_lucky_bag_anim.xml`, `res/layout/voiceroom_fragment_send_lucky_bag_coin.xml`, `res/layout/voiceroom_fragment_send_lucky_bag_gift.xml`, `res/layout/voiceroom_fragment_send_lucky_bag_rules.xml`, `res/layout/voiceroom_fragment_send_lucky_bag_select_coin_gift_parent.xml`, `res/layout/voiceroom_item_lucky_bag_coin_num.xml`, `res/layout/voiceroom_item_lucky_bag_list.xml`, `res/layout/voiceroom_item_lucky_bag_num.xml`, `res/layout/voiceroom_item_lucky_bag_select_gift.xml`, `res/layout/voiceroom_item_msg_get_gift_lucky_bag.xml`, `res/layout/voiceroom_item_msg_get_gold_lucky_bag.xml`, `res/layout/voiceroom_item_msg_send_lucky_bag.xml`, `res/layout/voiceroom_pop_send_lucky_bag_select_gift_num.xml`, `res/layout/voiceroom_view_lucky_bag_banner_text.xml`
- **أصول القنابل في `res/` و`assets/` (41)**: `assets/voiceroom_lucky_bag.svga`, `res/color/send_lucky_bag_option_text.xml`, `res/color/send_lucky_bag_option_text_check.xml`, `res/color/send_lucky_bag_tab_text.xml`, `res/color/voiceroom_lucky_bag_countdown_text.xml`, `res/drawable/selector_lucky_bag_option_gifts_bg.xml`, `res/drawable/voiceroom_bg_send_lucky_bag.xml`, `res/drawable/voiceroom_check_send_lucky_bag_option_bg.xml`, `res/drawable/voiceroom_selector_send_lucky_bag_option_bg.xml`, `res/drawable/voiceroom_selector_send_lucky_bag_option_coins_bg.xml`, `res/drawable/voiceroom_selector_send_lucky_bag_option_gifts_bg.xml`, `res/drawable/voiceroom_selector_send_lucky_bag_tab_bg.xml`, `res/mipmap-ldrtl-xxxhdpi-v17/send_lucky_bag_arrow.png`, `res/mipmap-ldrtl-xxxhdpi-v17/send_lucky_bag_rules_back.png`, `res/mipmap-xhdpi-v4/showroom_lucky_bag_msg_coin.png`, `res/mipmap-xhdpi-v4/voiceroom_lucky_bag_msg_holder_bg.9.png`, `res/mipmap-xhdpi-v4/voiceroom_lucky_bag_msg_holder_bg1.png`, `res/mipmap-xxxhdpi-v4/send_lucky_bag_arrow.png`, `res/mipmap-xxxhdpi-v4/send_lucky_bag_bg.png`, `res/mipmap-xxxhdpi-v4/send_lucky_bag_content_bg.png`, `res/mipmap-xxxhdpi-v4/send_lucky_bag_option_gift_bg_nor.png`, `res/mipmap-xxxhdpi-v4/send_lucky_bag_option_gift_bg_sel.png`, `res/mipmap-xxxhdpi-v4/send_lucky_bag_option_nor.9.png`, `res/mipmap-xxxhdpi-v4/send_lucky_bag_option_sel.9.png`, `res/mipmap-xxxhdpi-v4/send_lucky_bag_rules.png`, `res/mipmap-xxxhdpi-v4/send_lucky_bag_rules_back.png`, `res/mipmap-xxxhdpi-v4/send_lucky_bag_rules_title_bg.png`, `res/mipmap-xxxhdpi-v4/send_lucky_bag_sending.png`, `res/mipmap-xxxhdpi-v4/send_lucky_bag_tab_bg.png`, `res/mipmap-xxxhdpi-v4/send_lucky_bag_tab_fg.png`, `res/mipmap-xxxhdpi-v4/send_lucky_bag_total_price_coin.png`, `res/mipmap-xxxhdpi-v4/send_lucky_bag_wallet_coin_bg.9.png`, `res/mipmap-xxxhdpi-v4/showroom_lucky_bag_red_ponit1.png`, `res/mipmap-xxxhdpi-v4/showroom_lucky_bag_red_ponit2.png`, `res/mipmap-xxxhdpi-v4/voiceroom_ic_lucky_bag.png`, `res/mipmap-xxxhdpi-v4/voiceroom_lucky_bag_msg_coin.png`, `res/mipmap-xxxhdpi-v4/voiceroom_lucky_bag_msg_holder_bg.9.png`, `res/mipmap-xxxhdpi-v4/voiceroom_lucky_bag_msg_holder_bg1.png`, `res/mipmap-xxxhdpi-v4/voiceroom_lucky_bag_red_ponit1.png`, `res/mipmap-xxxhdpi-v4/voiceroom_lucky_bag_red_ponit2.png`, `res/mipmap-xxxhdpi-v4/voiceroom_lucky_bag_select_coin_item_ic.png`
- **واجهات API / URLs للقنابل**: `[POST] voice-room/luckyBag/getGiftLuckyBagInfo -> nesgojbt.vmkneqpo.amkpfblt() : rmdnweqx<akwqpsfx<SendLuckyBagPageInfo>>`, `[POST] voice-room/luckyBag/luckBagReceiveResult -> nesgojbt.vmkneqpo.cmykgofl() : rmdnweqx<akwqpsfx<mynwsgxu>>`, `[POST] voice-room/luckyBag/luckBagList -> nesgojbt.vmkneqpo.ichnqpsf() : rmdnweqx<akwqpsfx<List<LuckyBagListResponse>>>`, `[POST] voice-room/luckyBag/sendGiftLuckyBag -> nesgojbt.vmkneqpo.ivrykjbx() : rmdnweqx<akwqpsfx<Object>>`, `[POST] voice-room/luckyBag/luckBagCheck -> nesgojbt.vmkneqpo.ivywpsgj() : rmdnweqx<akwqpsfx<vdykwoxt>>`, `[POST] voice-room/luckyBag/luckBagReceiveList -> nesgojbt.vmkneqpo.vchwpgol() : rmdnweqx<akwqpsfx<mynwsgxu>>`, `[POST] voice-room/luckyBag/takeGiftLuckyBag -> nesgojbt.vmkneqpo.vknweplt() : rmdnweqx<akwqpsfx<Object>>`, `[POST] voice-room/luckyBag/sendGiftLuckyBag -> nesgojbt.vmkneqpo.vmyegltu() : rmdnweqx<akwqpsfx<Object>>`
- **نصوص القنابل المستخرجة**: `showroom_text_send_lucky_bag`: "sent a lucky bag" | `text_lucky_bag`: "Lucky Bag" | `text_lucky_bag_result_details`: "Details" | `text_lucky_bag_result_name_format`: "%s Lucky Bag" | `text_send_lucky_bag`: "%s send a lucky bag" | `text_send_lucky_bag_banner`: "send a lucky bag" | `text_sign_in_tip`: "Treasure chests may be opened with up to 1000 coins" | `voiceroom_lucky_bag_expired`: "Expired" | `voiceroom_lucky_bag_minutes`: "%1$s min" | `voiceroom_lucky_bag_notification_tip`: "≥ %s coins, all users will receive notification" | `voiceroom_lucky_bag_start_countdown`: "Start Countdown" | `voiceroom_lucky_bag_waiting`: "Opens in %1$s" | `voiceroom_send_lucky_bag_alloc_of_bag`: "Lucky bag type" | `voiceroom_send_lucky_bag_number_of_bag`: "Number of bags" | `voiceroom_send_lucky_bag_number_of_coin`: "Total coins" | `voiceroom_send_lucky_bag_number_of_gift`: "Number of gifts" | `voiceroom_send_lucky_bag_rules`: "Introduction to Lucky Bag" | `voiceroom_send_lucky_bag_sending`: "Send" | `voiceroom_send_lucky_bag_who_can_open`: "Who can open the lucky bag?" | `voiceroom_text_congratulations_on_grabbing_the_lucky_bag`: "Congratulations on grabbing the lucky bag"

---

## 4. نظام الهدايا وملفات `.svga` والرسوميات المتحركة (المكان والدور الدقيق)

### أ) كلاسات الهدايا ولوحة الإرسال
| كلاس الهدية | الدور والمكان | الحقول والدوال المكتشفة |
| --- | --- | --- |
| `FirstChargeGiftAdapter` | Gift Logic / Controller | FirstChargeGiftAdapter |
| `ScreenGiftRatioView` | Gift Logic / Controller | ScreenGiftRatioView |
| `ComboHitSendGiftView` | Gift Logic / Controller | ComboHitSendGiftView |
| `SendGiftTrajectoryGLTextureView` | Gift Logic / Controller | SendGiftTrajectoryGLTextureView |
| `ChatGiftUnlockBean` | Gift DTO / Pricing & Media Model | ChatGiftUnlockBean |
| `LuckyRewardDetailResponse` | Gift Logic / Controller | giftIcon, giftName |
| `SendLuckyBagPageInfo` | Backpack / Inventory Gifts (هدايا الحقيبة المجانية) | giftIcon, giftId |
| `UserBackpackTypeEnum` | Backpack / Inventory Gifts (هدايا الحقيبة المجانية) | UserBackpackTypeEnum |
| `VoiceRoomGiftBean` | Gift DTO / Pricing & Media Model | giftType, giftIcon, giftName, BACKPACK |
| `HitGiftSendAnimBean` | Room SVGA / Banner Playback Layer (تشغيل التأثير في الغرفة) | HitGiftSendAnimBean |
| `SendGiftAllRoomAttachment` | Gift Logic / Controller | SendGiftAllRoomAttachment |
| `SendGiftAttachment` | Gift Logic / Controller | SendGiftAttachment |
| `SendGiftLuckyGiftAttachment` | Gift Logic / Controller | giftId |
| `SendGiftLuckyGiftNormalAttachment` | Gift Logic / Controller | giftId |
| `SendGiftRoomAttachment` | Gift Logic / Controller | SendGiftRoomAttachment |
| `SRGiftRecipientAdapter` | Gift Logic / Controller | SRGiftRecipientAdapter |
| `BaseVoiceRoomGiftViewHolder` | Gift Logic / Controller | BaseVoiceRoomGiftViewHolder |
| `SRRoomGiftDialog` | Gift Tray / Selection Panel (اختيار وإرسال الهدية) | SRRoomGiftDialog |
| `SRRoomAnimFragment` | Gift Tray / Selection Panel (اختيار وإرسال الهدية) | playGiftByIn, BACKPACK |
| `SRGiftBackpackFragment` | Gift Tray / Selection Panel (اختيار وإرسال الهدية) | SRGiftBackpackFragment |
| `SRGiftCustomFragment` | Gift Tray / Selection Panel (اختيار وإرسال الهدية) | SRGiftCustomFragment |
| `SRGiftDefaultFragment` | Gift Tray / Selection Panel (اختيار وإرسال الهدية) | SRGiftDefaultFragment |
| `SRGiftFragment` | Gift Tray / Selection Panel (اختيار وإرسال الهدية) | SRGiftFragment |
| `SRGiftLuckFragment` | Gift Tray / Selection Panel (اختيار وإرسال الهدية) | SRGiftLuckFragment |
| `SRGiftTopBannerFragment` | Gift Tray / Selection Panel (اختيار وإرسال الهدية) | SRGiftTopBannerFragment |
| `SRGiftUnselectedFragment` | Gift Tray / Selection Panel (اختيار وإرسال الهدية) | SRGiftUnselectedFragment |
| `SRGiftWeekFragment` | Gift Tray / Selection Panel (اختيار وإرسال الهدية) | SRGiftWeekFragment |
| `SRRoomGiftActivityFragment` | Gift Tray / Selection Panel (اختيار وإرسال الهدية) | SRRoomGiftActivityFragment |
| `SRRoomGiftWeekFirstPeriodFragment` | Gift Tray / Selection Panel (اختيار وإرسال الهدية) | SRRoomGiftWeekFirstPeriodFragment |
| `GiftBannerController` | Room SVGA / Banner Playback Layer (تشغيل التأثير في الغرفة) | giftIcon, giftType |
| `SRGiftViewModel` | Gift DTO / Pricing & Media Model | BACKPACK |
| `GiftRxCallBack` | Gift Logic / Controller | GiftRxCallBack |
| `GiftBannerWinView` | Room SVGA / Banner Playback Layer (تشغيل التأثير في الغرفة) | GiftBannerWinView |
| `SRHitGiftGoldBalanceView` | Gift Logic / Controller | SRHitGiftGoldBalanceView |
| `SRComboHitSendGiftView` | Gift Logic / Controller | SRComboHitSendGiftView |
| `SelectGiftNumberView` | Gift Logic / Controller | SelectGiftNumberView |
| `ShowRoomSendGiftTrajectoryTextureView` | Gift Logic / Controller | ShowRoomSendGiftTrajectoryTextureView |
| `cmnpsoju` | Gift Logic / Controller | giftIcon, giftType |
| `SendHitGiftFinishAttachment` | Gift Logic / Controller | SendHitGiftFinishAttachment |
| `myweqsfj` | Gift Logic / Controller | giftId, giftType, giftIcon |
| `rcmdsgjl` | Gift Logic / Controller | giftIcon, giftType |
| `VoiceRoomGiftForMicAdapter` | Gift Logic / Controller | VoiceRoomGiftForMicAdapter |
| `SendLuckyBagGiftNumAdapter` | Backpack / Inventory Gifts (هدايا الحقيبة المجانية) | SendLuckyBagGiftNumAdapter |
| `SendLuckyBagSelectGiftAdapter` | Backpack / Inventory Gifts (هدايا الحقيبة المجانية) | giftIcon |
| `VoiceRoomGiftDialog` | Gift Tray / Selection Panel (اختيار وإرسال الهدية) | BACKPACK |
| `SendLuckyBagGiftFragment` | Gift Tray / Selection Panel (اختيار وإرسال الهدية) | SendLuckyBagGiftFragment |
| `SendLuckyBagSelectCoinGiftParentFragment` | Gift Tray / Selection Panel (اختيار وإرسال الهدية) | SendLuckyBagSelectCoinGiftParentFragment |
| `VoiceRoomAnimFragment` | Gift Tray / Selection Panel (اختيار وإرسال الهدية) | BACKPACK, playGiftByIn |
| `VoiceRoomBatterGiftFragment` | Gift Tray / Selection Panel (اختيار وإرسال الهدية) | VoiceRoomBatterGiftFragment |
| `VoiceRoomGiftActivityFragment` | Gift Tray / Selection Panel (اختيار وإرسال الهدية) | VoiceRoomGiftActivityFragment |

- **ملفات Layout الهدايا (30)**: `res/layout/chat_item_gift_unlock.xml`, `res/layout/chat_message_gift_holdert.xml`, `res/layout/chat_send_gift_number.xml`, `res/layout/dialog_chat_gift_unlock.xml`, `res/layout/dialog_first_charge_gift_item.xml`, `res/layout/dialog_sr_room_gift.xml`, `res/layout/fragment_sr_gift.xml`, `res/layout/fragment_sr_gift_activity.xml`, `res/layout/fragment_sr_gift_custom.xml`, `res/layout/fragment_sr_gift_default.xml`, `res/layout/fragment_sr_gift_luck.xml`, `res/layout/fragment_sr_gift_top_banner_valentines.xml`, `res/layout/fragment_sr_gift_unselected.xml`, `res/layout/fragment_sr_gift_week.xml`, `res/layout/fragment_sr_gift_week_first_period.xml`, `res/layout/item_interaction_gift.xml`, `res/layout/item_sr_common_backpack_gift.xml`, `res/layout/item_sr_common_gift.xml`, `res/layout/item_sr_custom_gift.xml`, `res/layout/item_sr_gift_info_base.xml`, `res/layout/item_sr_gift_recipient.xml`, `res/layout/item_sr_luck_gift.xml`, `res/layout/item_user_backpack_tab.xml`, `res/layout/item_user_backpack_top_banner.xml`, `res/layout/module_activity_mine_user_backpack.xml`, `res/layout/module_login_include_launch_celebrity_gift_top_rank.xml`, `res/layout/module_main_activity_wall_gift.xml`, `res/layout/module_main_dialog_user_info_gift_supporters.xml`, `res/layout/module_main_fragment_user_info_gift.xml`, `res/layout/module_main_item_gift_wall.xml`
- **واجهات Gift / SVGA APIs**: `[POST] voice-room/luckyBag/getGiftLuckyBagInfo -> nesgojbt.vmkneqpo.amkpfblt() : rmdnweqx<akwqpsfx<SendLuckyBagPageInfo>>`, `[POST] gift/send/gift -> nesgojbt.vmkneqpo.cmykqsjt() : rmdnweqx<akwqpsfx<iadpbltu>>`, `[POST] user/honorWall/giftHonorWallDesc -> nesgojbt.vmkneqpo.cwegjlxu() : rmdnweqx<akwqpsfx<ircdkpjt>>`, `[POST] user/honorWall/giftHonorWallInfo -> nesgojbt.vmkneqpo.dyheoblu() : rmdnweqx<akwqpsfx<irayejlu>>`, `[POST] gift/send/gift -> nesgojbt.vmkneqpo.dyhqpsxu() : rmdnweqx<akwqpsfx<iramdesf>>`, `[POST] gift/list -> nesgojbt.vmkneqpo.ivdwqpsb() : rmdnweqx<akwqpsfx<VoiceRoomGiftBean>>`, `[POST] live/gift/sendGift -> nesgojbt.vmkneqpo.ivmyhnqb() : rmdnweqx<akwqpsfx<iadpbltu>>`, `[POST] voice-room/luckyBag/sendGiftLuckyBag -> nesgojbt.vmkneqpo.ivrykjbx() : rmdnweqx<akwqpsfx<Object>>`, `[POST] user/honorWall/giftHonorWallUpdate -> nesgojbt.vmkneqpo.ramkhnpb() : rmdnweqx<akwqpsfx<ircdkpjt>>`, `[POST] voice-room/luckyBag/takeGiftLuckyBag -> nesgojbt.vmkneqpo.vknweplt() : rmdnweqx<akwqpsfx<Object>>`, `[POST] voice-room/luckyBag/sendGiftLuckyBag -> nesgojbt.vmkneqpo.vmyegltu() : rmdnweqx<akwqpsfx<Object>>`, `[POST] gift/lucky/reward/detail -> nesgojbt.vmkneqpo.vrdkwego() : rmdnweqx<akwqpsfx<LuckyRewardDetailResponse>>`, `[POST] user/honorWall/giftHonorWallSupporters -> nesgojbt.vmkneqpo.vrqpsfbx() : rmdnweqx<akwqpsfx<ArrayList<imynwpfb>>>`, `[POST] gift/backpack/giftBackpackGiftList -> nesgojbt.vmkneqpo.vrwepgxt() : rmdnweqx<akwqpsfx<ArrayList<VoiceRoomGiftBean.VoiceRoomGiftBeanItem.GiftDisplayVO>>>`

### ب) الفهرس الدقيق لملفات ومراجع `.svga` و`.pag` وLottie (70)
| المسار أو المرجع | المصدر | الحجم | الدور الوظيفي | المكان داخل التطبيق |
| --- | --- | ---: | --- | --- |
| `assets/baloot_loading.svga` | APK assets/ | 34.2 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/countries.json` | APK assets/ | 27.7 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/cp_mic_seat_anim.svga` | APK assets/ | 320.3 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/game_start_match.svga` | APK assets/ | 28.7 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/gift_custom_frame1.svga` | APK assets/ | 326.7 KB | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/gift_custom_frame2.svga` | APK assets/ | 299.5 KB | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/gift_custom_frame3.svga` | APK assets/ | 276.9 KB | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/home_game_match_ing.svga` | APK assets/ | 105.3 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/home_main_banner.svga` | APK assets/ | 219.2 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/home_tab_char_checkout.svga` | APK assets/ | 60.6 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/home_tab_char_not_check.svga` | APK assets/ | 21.1 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/home_tab_char_on_click.svga` | APK assets/ | 124.2 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/home_tab_game_checkout.svga` | APK assets/ | 112.7 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/home_tab_game_not_check.svga` | APK assets/ | 22.1 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/home_tab_game_on_click.svga` | APK assets/ | 125.1 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/home_tab_mine_checkout.svga` | APK assets/ | 238.1 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/home_tab_mine_not_check.svga` | APK assets/ | 199.4 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/home_tab_mine_on_click.svga` | APK assets/ | 197.4 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/home_tab_voice_checkout.svga` | APK assets/ | 64.4 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/home_tab_voice_not_check.svga` | APK assets/ | 25.0 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/home_tab_voice_on_click.svga` | APK assets/ | 128.5 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/icon_mic_wave_default.svga` | APK assets/ | 2.6 KB | **Chat Bubble / Mic Wave Effect (فقاعة/موجة)** | Room Chat Item Background / Voice Room Mic Wave Ring |
| `assets/icon_send_gift.svga` | APK assets/ | 9.3 KB | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/mkcity.json` | APK assets/ | 13.7 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/send_gift_combo.svga` | APK assets/ | 179.1 KB | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/voice_room_cp_love_avatar.svga` | APK assets/ | 20.3 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/voiceroom_custom_gift_bg1.svga` | APK assets/ | 326.7 KB | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/voiceroom_custom_gift_bg2.svga` | APK assets/ | 299.5 KB | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/voiceroom_custom_gift_bg3.svga` | APK assets/ | 276.9 KB | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/voiceroom_icon_send_gif.svga` | APK assets/ | 31.7 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/voiceroom_lucky_bag.svga` | APK assets/ | 289.4 KB | **Bomb / LuckyBox / Red-Packet Effect** | Room Floating Bomb Countdown -> Claim/Explosion Overlay |
| `assets/voiceroom_mic_wave_default.svga` | APK assets/ | 2.6 KB | **Chat Bubble / Mic Wave Effect (فقاعة/موجة)** | Room Chat Item Background / Voice Room Mic Wave Ring |
| `assets/voiceroom_music_big.svga` | APK assets/ | 670.0 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/voiceroom_music_small.svga` | APK assets/ | 189.4 KB | **Chat Bubble / Mic Wave Effect (فقاعة/موجة)** | Room Chat Item Background / Voice Room Mic Wave Ring |
| `assets/voiceroom_pk_pking_bg.svga` | APK assets/ | 392.5 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/voiceroom_pk_progressbar_fire.svga` | APK assets/ | 324.1 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/voicerroom_pk_mvp_avatar_frame.svga` | APK assets/ | 970.0 KB | **Avatar Frame / Headwear Effect (إطار)** | Avatar Border Overlay (`MineCenter` / `UserInfo` / Room Mic Seat / Chat) |
| `androidx.recyclerview.widget.Pag` | Code Ref (`RecyclerViewLayoutManager`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `com.example.common.widget.SVGA` | Code Ref (`akwqpsfx`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `com.opensource.svgaplayer.SVGA` | Code Ref (`akwqpsfx`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `com.opensource.svga` | Code Ref (`akwqpsfx`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `R.id.svga` | Code Ref (`akwqpsfx`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `androidx.pag` | Code Ref (`FullScreenImageViewerDialogFragment`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `voiceroom_music_big.svga` | Code Ref (`DraggableMusicPlayerControlView`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `icon_mic_wave_default.svga` | Code Ref (`RoomMicDiffuseView`) | - | **Chat Bubble / Mic Wave Effect (فقاعة/موجة)** | Room Chat Item Background / Voice Room Mic Wave Ring |
| `send_gift_combo.svga` | Code Ref (`ComboHitSendGiftView`) | - | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `com.example.common.widget.pag` | Code Ref (`PagerGridLayoutManager`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `voiceroom_lucky_bag.svga` | Code Ref (`adhwqgfj`) | - | **Bomb / LuckyBox / Red-Packet Effect** | Room Floating Bomb Countdown -> Claim/Explosion Overlay |
| `gift_custom_frame1.svga` | Code Ref (`ameqpsol`) | - | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `gift_custom_frame2.svga` | Code Ref (`ameqpsol`) | - | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `gift_custom_frame3.svga` | Code Ref (`ameqpsol`) | - | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `helper.binding.svga` | Code Ref (`SRLuckyBagListDialogFragment`) | - | **Bomb / LuckyBox / Red-Packet Effect** | Room Floating Bomb Countdown -> Claim/Explosion Overlay |
| `icon_send_gift.svga` | Code Ref (`SRBottomFragment`) | - | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `voiceroom_music_small.svga` | Code Ref (`VoiceRoomTopBarFragment`) | - | **Chat Bubble / Mic Wave Effect (فقاعة/موجة)** | Room Chat Item Background / Voice Room Mic Wave Ring |
| `mBinding.svga` | Code Ref (`vmkneqpo`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `cp_mic_seat_anim.svga` | Code Ref (`CPMicSeatLayoutFragment`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `baloot_loading.svga` | Code Ref (`BalootGameFragment`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `home_main_banner.svga` | Code Ref (`MainVoiceRoomRankingEnterFragment`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `voicerroom_pk_mvp_avatar_frame.svga` | Code Ref (`VoiceRoomPkHostFragment`) | - | **Avatar Frame / Headwear Effect (إطار)** | Avatar Border Overlay (`MineCenter` / `UserInfo` / Room Mic Seat / Chat) |
| `voiceroom_pk_pking_bg.svga` | Code Ref (`VoiceRoomPkMicLayoutFragment`) | - | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `this.svga` | Code Ref (`rayksgxt`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `cmnpsojuVar.svga` | Code Ref (`rayksgxt`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `pkLayout.svga` | Code Ref (`PkProgressBarLayout`) | - | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `voiceroom_pk_progressbar_fire.svga` | Code Ref (`PkProgressBarLayout`) | - | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `_checkout.svga` | Code Ref (`MainBottomTabBar$playSelectedEffect$1`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `_not_check.svga` | Code Ref (`MainBottomTabBar`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `_on_click.svga` | Code Ref (`MainBottomTabBar`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `home_game_match_ing.svga` | Code Ref (`HomeGameMatchingFragment`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `game_start_match.svga` | Code Ref (`HomeHotGameFragment`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `com.wkbin.wanxing.lifecycle.Svga` | Code Ref (`MainApplication`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |

---

## 5. متجر الإطارات والدخوليات والزينة (Frames, Entrances/Mounts & Dress-Up Mall)
> **أدوار المتجر والمقتنيات**:
> - **المشتري / المُهدي (`Buyer / Gifter`)**: يتصفح أقسام المتجر (**إطارات الصورة**، **الدخوليات والمركبات**، **فقاعات الدردشة**، **موجات المايك**)، يعاين الـ `SVGA` أو الإطار قبل الدفع، يحدد المدة (7/15/30 يوم)، ثم يشتري لنفسه (`buyDress`/`buyProp`) أو يهدي لصديق (`giveProp`/`giveFriend`).
> - **المالك / المرتدي (`Owner / Wearer`)**: يدير مقتنياته من الحقيبة/الخزانة (`MyBag` / `Wardrobe`)، يقوم بالارتداء (`wear`/`equip`) أو الخلع (`takeOff`/`unwear`) وتجديد العناصر قبل انتهاء `expireTime`.
> - **الحضور بالغرفة والزائر (`Room Audience / Visitor`)**: يشاهد **الإطار** حول صورة المستخدم في مقاعد المايك والـ Chat والملف الشخصي، وعند دخول المالك للغرفة يُعرض تأثير **الدخولية (`Entrance Mount SVGA`)** تلقائياً للجميع عبر حدث الدخول.
>
> **آلية العمل في 4 خطوات**:
> 1. **العرض والمعاينة (`Preview`)**: تحميل تبويبات المتجر وتجربة أنيميشن الدخولية/الإطار محلياً قبل الشراء.
> 2. **الشراء/الإهداء (`Purchase/Gift`)**: خصم العملات وإضافة العنصر إلى حقيبة المستلم بتاريخ صلاحية (`expireTime`).
> 3. **التجهيز (`Equip/Wear`)**: تعيين `isUsing=1` وتحديث حقول المستخدم (`headwearUrl`, `mountUrl`, `bubbleUrl`).
> 4. **العرض المتزامن (`Room & Profile Sync`)**: بث المعرفات عند دخول الغرفة لتشغيل `.svga` الدخولية ورسم الإطار على الصورة الرمزية.

| كلاس المتجر / الزينة | المرحلة / الدور | الحقول والدوال المكتشفة |
| --- | --- | --- |
| `HonorWallUpdateType` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, HeadWearWall |
| `BubbleSvgaView` | 4) الظهور الفعلي في الغرفة والملف (Room Avatar Frame / Entrance Mount / Bubble) | BubbleSvgaView |
| `GameWinGoldAmountView` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances |
| `GameWinGoldBubbleView` | 4) الظهور الفعلي في الغرفة والملف (Room Avatar Frame / Entrance Mount / Bubble) | GameWinGoldBubbleView |
| `MallBean` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances |
| `VoiceRoomInfoBean` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, carUrl |
| `VoiceRoomUserInfoResponse` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, headWearUrl, headWearUrlCustomized, headWearUrlResourceType, headWearUrlType |
| `SRCommonRoomUser` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, carUrl, headWearUrl, entranceUrl |
| `SRCommonRoomViewer` | متجر الزينة والمظهر (Cosmetic Store / Model) | enterEffect |
| `EnterRoomRidesBean` | 4) الظهور الفعلي في الغرفة والملف (Room Avatar Frame / Entrance Mount / Bubble) | enterEffect |
| `SRGameWinGoldBubbleAttachment` | 4) الظهور الفعلي في الغرفة والملف (Room Avatar Frame / Entrance Mount / Bubble) | SRGameWinGoldBubbleAttachment |
| `SREnterWelcomeFragment` | متجر الزينة والمظهر (Cosmetic Store / Model) | enterEffect |
| `SRLinkMicFloatView` | متجر الزينة والمظهر (Cosmetic Store / Model) | voiceWave |
| `ivramyku` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, carUrl |
| `ChangeRoomUserIdentityAttachment` | 4) الظهور الفعلي في الغرفة والملف (Room Avatar Frame / Entrance Mount / Bubble) | ChangeRoomUserIdentityAttachment |
| `GameWinGoldBubbleAttachment` | 4) الظهور الفعلي في الغرفة والملف (Room Avatar Frame / Entrance Mount / Bubble) | GameWinGoldBubbleAttachment |
| `vryhnwqf` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, carUrl |
| `MallActivity` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances |
| `HeadWearWallActivity` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | HeadWearWallAdapter, HeadWearViewModel, Entrances, HeadWearWallActivity, headWearWallAdapter, headWearWallActivity |
| `MountWallActivity` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances |
| `vmkneqpo` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, HeadWearWallActivity |
| `MallBuyGoodsSkuAdapter` | 2) الشراء أو الإهداء لصديق (Buyer vs Gifter / Duration Tiers) | MallBuyGoodsSkuAdapter |
| `MallGoodsAdapter` | 1) واجهة المتجر والتصنيفات والمعاينة (Frames / Entrances / Bubbles Preview) | MallGoodsAdapter |
| `HeadWearWallAdapter` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, HeadWearWallAdapter |
| `MountWallAdapter` | 4) الظهور الفعلي في الغرفة والملف (Room Avatar Frame / Entrance Mount / Bubble) | MountWallAdapter |
| `MallBuyGoodsDialog` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances |
| `PreviewHeadWearDialog` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | HeadWearWallActivity, Entrances, headWearWallActivityRequireActivity |
| `MallGoodsFragment` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances |
| `UserInfoHeadWearFragment` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances |
| `PreviewAvatarFrameFragment` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances |
| `PreviewBubbleFragment` | 1) واجهة المتجر والتصنيفات والمعاينة (Frames / Entrances / Bubbles Preview) | PreviewBubbleFragment |
| `PreviewMicWaveFragment` | 1) واجهة المتجر والتصنيفات والمعاينة (Frames / Entrances / Bubbles Preview) | PreviewMicWaveFragment |
| `PreviewRidesFragment` | 1) واجهة المتجر والتصنيفات والمعاينة (Frames / Entrances / Bubbles Preview) | PreviewRidesFragment |
| `UserBackpackAvatarFrameFragment` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances |
| `UserBackpackBubbleFragment` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | UserBackpackBubbleFragment |
| `UserBackpackMicWaveFragment` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | UserBackpackMicWaveFragment |
| `UserBackpackRidesFragment` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | UserBackpackRidesFragment |
| `MallBuyViewModel` | 2) الشراء أو الإهداء لصديق (Buyer vs Gifter / Duration Tiers) | MallBuyViewModel |
| `MallViewModel` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances |
| `HeadWearViewModel` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, HeadWearViewModel, headWearViewModel |
| `MountViewModel` | 4) الظهور الفعلي في الغرفة والملف (Room Avatar Frame / Entrance Mount / Bubble) | MountViewModel |

- **ملفات Layout المتجر والإطارات والدخوليات (23)**: `res/layout/base_view_car_animation_user_name.xml`, `res/layout/item_game_win_gold_bubble.xml`, `res/layout/item_mall_top_banner.xml`, `res/layout/module_main_activity_wall_mount_medal.xml`, `res/layout/module_main_dialog_preview_headwear.xml`, `res/layout/module_main_fragment_user_info_vehicles.xml`, `res/layout/module_main_item_mount_wall.xml`, `res/layout/module_main_item_user_info_vehicle.xml`, `res/layout/module_mine_activity_mall.xml`, `res/layout/module_mine_dialog_mall_buy_goods.xml`, `res/layout/module_mine_fragment_mall_goods.xml`, `res/layout/module_mine_fragment_preview_avatar_frame.xml`, `res/layout/module_mine_fragment_preview_bubble.xml`, `res/layout/module_mine_fragment_preview_rides.xml`, `res/layout/module_mine_item_mall_buy_goods_sku.xml`, `res/layout/module_mine_item_mall_category.xml`, `res/layout/module_mine_item_mall_goods.xml`, `res/layout/showroom_item_show_room_msg_for_small_reward.xml`, `res/layout/view_avatar_frame.xml`, `res/layout/view_base_avatar_frame.xml`, `res/layout/view_game_win_gold_amount.xml`, `res/layout/view_game_win_gold_bubble.xml`, `res/layout/voiceroom_item_voice_room_msg_for_small_reward.xml`
- **موارد الإطارات (`Frames / Headwear` — 24)**: `assets/voicerroom_pk_mvp_avatar_frame.svga`, `res/drawable/bg_chat_frame_audio_animation.xml`, `res/drawable/bg_f4bf14_frame_r36.xml`, `res/drawable/bg_user_card_avatar_frame.xml`, `res/drawable/tooltip_frame_dark.xml`, `res/drawable/tooltip_frame_light.xml`, `res/mipmap-ldrtl-xxxhdpi-v17/icon_top_ranked_avatar_frame_1.9.png`, `res/mipmap-ldrtl-xxxhdpi-v17/icon_top_ranked_avatar_frame_2.9.png`, `res/mipmap-ldrtl-xxxhdpi-v17/icon_top_ranked_avatar_frame_3.9.png`, `res/mipmap-xxxhdpi-v4/bg_ranking_frame_1.png`, `res/mipmap-xxxhdpi-v4/bg_ranking_frame_2.png`, `res/mipmap-xxxhdpi-v4/bg_ranking_frame_3.png`, `res/mipmap-xxxhdpi-v4/frame_gold.9.png`, `res/mipmap-xxxhdpi-v4/icon_top_ranked_avatar_frame_1.9.png`, `res/mipmap-xxxhdpi-v4/icon_top_ranked_avatar_frame_2.9.png`, `res/mipmap-xxxhdpi-v4/icon_top_ranked_avatar_frame_3.9.png`, `res/mipmap-xxxhdpi-v4/icon_user_info_cp_avatar_frame.png`, `res/mipmap-xxxhdpi-v4/preview_headwear_left.png`, `res/mipmap-xxxhdpi-v4/preview_headwear_right.png`, `res/mipmap-xxxhdpi-v4/voice_frame_left.9.png`, `res/mipmap-xxxhdpi-v4/voice_frame_right.9.png`, `res/mipmap-xxxhdpi-v4/voice_frame_right_gold.9.png`, `res/mipmap-xxxhdpi-v4/voice_room_frame_glod.png`, `res/mipmap-xxxhdpi-v4/voiceroom_mall_category_avatar_frame.png`
- **موارد الدخوليات والمركبات (`Entrances / Mounts / Cars` — 19)**: `res/drawable/btn_sure_mount_wall.xml`, `res/drawable/honor_wall_bottom_bar_mount.xml`, `res/mipmap-ldrtl-xxxhdpi-v17/bg_gift_lucky_amount_1.png`, `res/mipmap-ldrtl-xxxhdpi-v17/bg_gift_lucky_amount_2.png`, `res/mipmap-ldrtl-xxxhdpi-v17/bg_gift_lucky_amount_3.png`, `res/mipmap-xxxhdpi-v4/bg_gift_lucky_amount_1.png`, `res/mipmap-xxxhdpi-v4/bg_gift_lucky_amount_2.png`, `res/mipmap-xxxhdpi-v4/bg_gift_lucky_amount_3.png`, `res/mipmap-xxxhdpi-v4/bg_mount_wall_item.png`, `res/mipmap-xxxhdpi-v4/bg_mount_wall_total.png`, `res/mipmap-xxxhdpi-v4/bg_user_info_vehicles_honor_wall.png`, `res/mipmap-xxxhdpi-v4/bg_user_info_vehicles_honor_wall_item.png`, `res/mipmap-xxxhdpi-v4/bg_user_info_vehicles_honor_wall_top.png`, `res/mipmap-xxxhdpi-v4/icon_func_car_effect_false.png`, `res/mipmap-xxxhdpi-v4/icon_func_car_effect_true.png`, `res/mipmap-xxxhdpi-v4/icon_user_info_vehicle_wall_bottom.png`, `res/mipmap-xxxhdpi-v4/voiceroom_icon_func_car_effect_false.png`, `res/mipmap-xxxhdpi-v4/voiceroom_icon_func_car_effect_true.png`, `res/mipmap-xxxhdpi-v4/voiceroom_mall_category_enter_rides.png`
- **موارد الفقاعات والزينة (`Bubbles / Waves / Decor` — 40)**: `assets/icon_mic_wave_default.svga`, `assets/voiceroom_mic_wave_default.svga`, `assets/voiceroom_music_small.svga`, `res/color/color_mall_sku.xml`, `res/drawable-ldrtl-v17/roomvoice_bg_mall_time_left.xml`, `res/drawable/bg_copy_bubble.xml`, `res/drawable/bg_mall_goods_item_selector.xml`, `res/drawable/bg_mall_tab_title.xml`, `res/drawable/bg_mall_view_effect.xml`, `res/drawable/bg_selector_mall_sku.xml`, `res/drawable/bg_sr_default_bubble.xml`, `res/drawable/voiceroom_bg_default_bubble.xml`, `res/drawable/voiceroom_bg_twenty_chat_bubble.xml`, `res/mipmap-ldrtl-xxxhdpi-v17/ic_mall_buy_prices_arrow.png`, `res/mipmap-ldrtl-xxxhdpi-v17/icon_mine_show_mall_2.png`, `res/mipmap-ldrtl-xxxhdpi-v17/lucky_gift_bg_bubble.png`, `res/mipmap-ldrtl-xxxhdpi-v17/voiceroom_lucky_gift_bg_bubble.png`, `res/mipmap-xxhdpi-v4/bg_mall.png`, `res/mipmap-xxxhdpi-v4/bg_game_win_gold_bubble.png`, `res/mipmap-xxxhdpi-v4/bg_game_win_gold_bubble_scrolling.png`, `res/mipmap-xxxhdpi-v4/bg_mall_buy_dialog_preview.png`, `res/mipmap-xxxhdpi-v4/bg_mall_goods_discount.png`, `res/mipmap-xxxhdpi-v4/bg_mall_icon.png`, `res/mipmap-xxxhdpi-v4/bg_mall_item.png`, `res/mipmap-xxxhdpi-v4/bg_mall_item_price.png`, `res/mipmap-xxxhdpi-v4/bg_mall_item_selected.png`, `res/mipmap-xxxhdpi-v4/bg_mall_resource_goods_item.png`, `res/mipmap-xxxhdpi-v4/bg_mall_tab_title.png`, `res/mipmap-xxxhdpi-v4/bg_mall_tab_title_name_b1.png`, `res/mipmap-xxxhdpi-v4/bg_mall_tab_title_name_b2.png`
- **واجهات Store / DressUp APIs**: `[POST] user/honorWall/avatarFrameHonorWallDetail -> nesgojbt.vmkneqpo.acnwqgtu() : rmdnweqx<akwqpsfx<irmysgfb>>`, `[POST] user/honorWall/rideHonorWallUpdate -> nesgojbt.vmkneqpo.cdykepjx() : rmdnweqx<akwqpsfx<ryqsgofu>>`, `[POST] voice-room/voice/room/privilege/market/items/pageMallItem -> nesgojbt.vmkneqpo.cmdkheqj() : rmdnweqx<akwqpsfx<iveqsgju>>`, `[POST] user/cp/detail/cpPropose -> nesgojbt.vmkneqpo.icdysgbt() : rmdnweqx<akwqpsfx<Object>>`, `[POST] user/honorWall/avatarFrameHonorWallInfo -> nesgojbt.vmkneqpo.imdwqblu() : rmdnweqx<akwqpsfx<iamdkhob.rcwepsjb>>`, `[POST] voice-room/user/online/personality/Card -> nesgojbt.vmkneqpo.irhwpgfj() : rmdnweqx<akwqpsfx<VoiceRoomUserInfoResponse>>`, `[POST] voiceroom/privilegeUserKnapsack/prop/useCuteIdCard -> nesgojbt.vmkneqpo.irwesfbx() : rmdnweqx<akwqpsfx<ivaynext>>`, `[POST] voiceroom/privilegeUserKnapsack/prop/giveProp -> nesgojbt.vmkneqpo.ivrmdkwl() : rmdnweqx<akwqpsfx<Object>>`, `[POST] user/honorWall/avatarFrameHonorWallUpdate -> nesgojbt.vmkneqpo.rcnqpjxt() : rmdnweqx<akwqpsfx<irmysgfb>>`, `[POST] voiceroom/privilegeUserKnapsack/prop/listKnapsackProp -> nesgojbt.vmkneqpo.rcwepsjb() : rmdnweqx<akwqpsfx<ArrayList<MallBean>>>`, `[POST] voice-room/privilege/user/knapsack/showUsing -> nesgojbt.vmkneqpo.rmhegojx() : rmdnweqx<akwqpsfx<UserWearUsingResponse>>`, `[POST] voice-room/voice/room/privilege/market/items/listMineKnapsackItem -> nesgojbt.vmkneqpo.rykhwqjx() : rmdnweqx<akwqpsfx<ArrayList<MallBean>>>`, `[POST] user/honorWall/rideHonorWallDetail -> nesgojbt.vmkneqpo.vayhefxu() : rmdnweqx<akwqpsfx<ryqsgofu>>`, `[POST] user/honorWall/rideHonorWallInfo -> nesgojbt.vmkneqpo.vcyhnsft() : rmdnweqx<akwqpsfx<iamdkhob.ivmyhnfx>>`, `[POST] user/data/car/info -> nesgojbt.vmkneqpo.vdhwpolx() : rmdnweqx<akwqpsfx<CarInfoResponse>>`, `https://play.google.com/store/apps/details?id=`
- **نصوص المتجر المستخرجة**: `chat_send_id_card_title`: "ID Card Gift" | `choose_gif_max_size_is_5mb`: "Please select a GIF image smaller than 5MB" | `common_google_play_services_wear_update_text`: "New version of Google Play services needed. It will update itself shortly." | `county_name_mdg`: "Madagascar" | `county_name_nic`: "Nicaragua" | `m3_sys_typescale_body_small_font`: "sans-serif" | `m3_sys_typescale_display_small_font`: "sans-serif" | `m3_sys_typescale_headline_small_font`: "sans-serif" | `m3_sys_typescale_label_small_font`: "sans-serif-medium" | `m3_sys_typescale_title_small_font`: "sans-serif-medium" | `text_Match_cards_illustrate`: "Match cards for one minutes of free video call" | `text_be_careful`: "Be careful" | `text_func_car_effects`: "Ride Effects" | `text_game_carrom`: "Carrom" | `text_give_id_card`: "Give ID Card" | `text_give_id_card_success_tip`: "You have successfully given an ID Card." | `text_head_wear_honor_wall`: "Headwear Honor Wall" | `text_head_wear_wall_title2`: "Headwears Obtained" | `text_mall`: "Mall" | `text_match_card`: "Match Card" | `text_no_wear`: "Empty" | `text_send_beauty_card_desc`: "[ID Card Gift]" | `text_send_beauty_id_card_desc`: "I give you an ID card, remember to use it in time~" | `text_total_gift`: "Total Amount of Gifts Received：%s" | `text_unuse_success`: "Successfully unequipped"
