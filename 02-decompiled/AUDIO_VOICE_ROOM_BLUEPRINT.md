# المخطط التفصيلي الكامل للغرفة الصوتية (Audio / Voice Room 1:1 Blueprint) — com.bufallobill.pikatburungributmerdu

> يحتوي هذا الملف على كل **شاشات وحوارات الغرفة الصوتية**، **طوبولوجيا مقاعد المايك**، **جميع الإعدادات والمؤثرات الصوتية**، **كل الأيقونات والـ Drawables موزعة حسب مكانها في الواجهة**، مع **ملفات XML الكاملة بعد فك الرموز**.

- **إجمالي شاشات ومكونات الغرفة الصوتية**: 307 | **ملفات XML الخاصة بالغرفة**: 247
- **إجمالي الأيقونات والرسوميات المستخدمة في الغرفة**: 583 | **عناصر الإعدادات والتحكم بالصوت**: 60

---

## 1. شاشات، تبويبات، وحوارات الغرفة الصوتية (Screen-by-Screen & Role Map)
| الكلاس | المنطقة داخل الغرفة الصوتية | الدور / الصلاحية | ملف الـ XML المرتبط | عناصر النقر / IDs |
| --- | --- | --- | --- | --- |
| `AgencyReviewBaseAdapter` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/voiceroom_item_agency_review_base.xml` | - |
| `ApplyUpMicWaitingFragment` | 1) الشاشة الرئيسية للغرفة الصوتية (Main Voice Room Shell) | Host Accepts/Rejects <-> Listener Requests Mic | `res/layout/voiceroom_empty_with_pic.xml` | bg_blur_view, iv_clear_list, srl_apply_up_mic_list |
| `BaseLoadingDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/dialog_base_loading.xml` | - |
| `BaseVoiceRoomGiftViewHolder` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` | - |
| `BaseVoiceRoomInfoViewHolder` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` | - |
| `BaseVoiceRoomViewHolder` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/voiceroom_item_voice_room_for_base.xml` | - |
| `CoinRebateViewModel` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` | - |
| `EmoticonsItemAdapter` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/voiceroom_item_emoticons_item.xml` | - |
| `EnterVoiceRoomUtils` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` | - |
| `ExitVoiceRoomDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/voiceroom_dialog_voice_room_exit.xml` | iBtnChatRoomExitExitRoom, iBtnChatRoomExitKeepRoom, iBtnChatRoomExitReportRoom, tv_chat_room_exit_room, tv_chat_room_keep_room, tv_chat_room_report |
| `ExitVoiceRoomPreviewDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/voiceroom_dialog_voice_room_exit_preview.xml` | - |
| `ExitVoiceRoomViewModel` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` | - |
| `GameViewModel` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` | - |
| `IModuleMainVoiceRoomProvider` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` | - |
| `IModuleVoiceRoomByRankProvider` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` | - |
| `InviteCpAcceptDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/voiceroom_dialog_invite_cp_accept.xml` | bg, iv_avatar_bg, iv_bg, iv_cp_token_bg, iv_name_bg |
| `InviteCpProposeDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/voiceroom_dialog_invite_cp_propose.xml` | iv_avatar_bg, iv_bg, iv_close, iv_name_bg |
| `InviteIntoVoiceRoomAttachment` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` | - |
| `InviteRewardDetailsAdapter` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/voiceroom_item_invite_reward_details.xml` | - |
| `InviteUpMicDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/voiceroom_empty_no_list.xml` | bg_blur_view, srl_apply_up_mic_list |
| `InviteUserDetailsAdapter` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/voiceroom_item_invite_user_details.xml` | - |
| `LuckyDetailsViewModel` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` | - |
| `LuckyRewardAdapter` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/voiceroom_item_lucky_reward.xml` | - |
| `MainVoiceRecommendViewModel` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` | - |
| `MainVoiceRoomFilterDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/voiceroom_base_empty_view.xml` | - |
| `MainVoiceRoomFilterFragment` | 1) الشاشة الرئيسية للغرفة الصوتية (Main Voice Room Shell) | All Room Participants | `res/layout/voiceroom_fragment_main_filter.xml` | - |
| `MainVoiceRoomRecommendListBeanV2` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` | - |
| `MarqueeTextView` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` | - |
| `MicBaseRigDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` | - |
| `PkResultListAdapter` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/voiceroom_item_pk_result_list.xml` | iv_pk_result_avatar, llGlod1Bg, tv_pk_result_nike |
| `PlayVapInRectView` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` | - |
| `RTCService` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | On-Mic Speaker <-> Listener View | `-` | - |
| `RechargePriceAdapter` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/voiceroom_item_recharge_price.xml` | viewBg |
| `ReconnectVoiceRoomAttachment` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` | - |
| `RewardDetailListViewModel` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` | - |
| `RoomCountryAdapter` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/item_room_country.xml` | - |
| `RoomFilterAdapter` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` | - |
| `RoomInfoV2Dialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | Room Owner / Admin Gated | `res/layout/voiceroom_dialog_room_info_v2.xml` | bv_voice_room_gift, tv_voice_room_info_notice, tv_voice_room_info_notice_tip |
| `RoomLabelChoosePopupWindow` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/voiceroom_popup_select_label.xml` | - |
| `RoomRegionAdapter` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` | - |
| `RoomUserInfoViewModelV2` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` | - |
| `SRSetRoomNameDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/dialog_sr_set_room_name.xml` | v_bg_edit_text |
| `SearchVoiceRoomActivity` | 1) الشاشة الرئيسية للغرفة الصوتية (Main Voice Room Shell) | All Room Participants | `res/layout/voiceroom_activity_search_room.xml` | fl_search_result, edt_search, tv_search |
| `SearchVoiceRoomListFragment` | 1) الشاشة الرئيسية للغرفة الصوتية (Main Voice Room Shell) | All Room Participants | `-` | - |
| `SearchVoiceRoomViewModel` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` | - |
| `SearchVoiceUserFragment` | 1) الشاشة الرئيسية للغرفة الصوتية (Main Voice Room Shell) | All Room Participants | `-` | - |
| `SelectCountryAdapter` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/module_login_item_select_country.xml` | - |
| `SelectSexViewMode` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` | - |
| `SudMicSetViewHolder` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` | - |
| `VoiceGameItemAdapter` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/voiceroom_item_game_title.xml` | - |
| `VoiceRoomActDialogFragment` | 1) الشاشة الرئيسية للغرفة الصوتية (Main Voice Room Shell) | All Room Participants | `res/layout/voiceroom_dialog_room_act.xml` | cl_act_ranking, cl_act_ranking_bg, cl_act_ranking_group, iv_act_close, iv_bg_light, iv_ranking_avatar1, iv_ranking_avatar2, iv_ranking_avatar3 |
| `VoiceRoomActLevelUpGradeAttachment` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` | - |
| `VoiceRoomActProgressAttachment` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` | - |
| `VoiceRoomActStartAttachment` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` | - |
| `VoiceRoomActViewModel` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` | - |
| `VoiceRoomActivity` | 1) الشاشة الرئيسية للغرفة الصوتية (Main Voice Room Shell) | All Room Participants | `res/layout/voiceroom_activity_voice_room.xml` | voice_room_floating_button, fl_voice_room_fragment_by_chat, fl_voice_room_fragment_by_mic |
| `VoiceRoomActivityRewardsDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/voiceroom_dialog_activity_rewards.xml` | bg, title_bg |
| `VoiceRoomAdminSetActivity` | 1) الشاشة الرئيسية للغرفة الصوتية (Main Voice Room Shell) | Owner / Room Admin (إعدادات وتحكم المالك والمشرف) | `res/layout/voiceroom_activity_admin_set.xml` | mi_voice_admin_set |
| `VoiceRoomAdminSetByAdminFragment` | 1) الشاشة الرئيسية للغرفة الصوتية (Main Voice Room Shell) | Owner / Room Admin (إعدادات وتحكم المالك والمشرف) | `res/layout/voiceroom_fragment_admin_set_by_admin.xml` | srl_voice_room_admin, tv_voice_admin_set_by_member_count |
| `VoiceRoomAdminSetByMemberFragment` | 1) الشاشة الرئيسية للغرفة الصوتية (Main Voice Room Shell) | Owner / Room Admin (إعدادات وتحكم المالك والمشرف) | `res/layout/voiceroom_fragment_admin_set_by_member.xml` | - |
| `VoiceRoomAdminSetViewModel` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | Owner / Room Admin (إعدادات وتحكم المالك والمشرف) | `-` | - |
| `VoiceRoomAgencyAddFragment` | 1) الشاشة الرئيسية للغرفة الصوتية (Main Voice Room Shell) | All Room Participants | `-` | - |
| `VoiceRoomAgencyLeaveFragment` | 1) الشاشة الرئيسية للغرفة الصوتية (Main Voice Room Shell) | All Room Participants | `-` | - |
| `VoiceRoomAmgGameDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/voiceroom_dialog_game_amg.xml` | game_rank_entry |
| `VoiceRoomAnimFragment` | 1) الشاشة الرئيسية للغرفة الصوتية (Main Voice Room Shell) | All Room Participants | `res/layout/voiceroom_fragment_anim.xml` | hit_gift_gold_balance_view, ll_fragment_anim_for_gift, ll_fragment_anim_for_gift_repeat, send_gift_from_one_to_one_view, voice_room_fl_bottom_bar_gift, voice_room_twenty_chat_msg, bar_gift_view_repeat, clGiftNumber |

---

## 2. طوبولوجيا مقاعد المايك وآلية التفاعل (Mic Grid & Seat States)
- Class `VoiceRoomBackgroundActivity` -> `GridLayoutManager(span = 3)`
- Class `VoiceRoomActDialogFragment` -> `GridLayoutManager(span = 2)`
- Class `VoiceRoomGameListDialog` -> `GridLayoutManager(span = 4)`
- Class `VoiceRoomPkStartDialog` -> `GridLayoutManager(span = 3)`
- Class `VoiceRoomCardDialog` -> `GridLayoutManager(span = 4)`
- Class `VoiceRoomFuncV2Dialog` -> `GridLayoutManager(span = 4)`
- Class `VoiceRoomMedalsDialog` -> `GridLayoutManager(span = 2)`
- Class `VoiceRoomDiamondsFragment` -> `GridLayoutManager(span = 3)`
- Class `VoiceRoomEmoticonsFragment` -> `GridLayoutManager(span = 4)`
- Class `VoiceRoomVipFragment` -> `GridLayoutManager(span = 3)`
- Class `VoiceRoomWalletFragment` -> `GridLayoutManager(span = 3)`
- Class `SearchVoiceRoomListFragment` -> `GridLayoutManager(span = 2)`
- Class `VoiceRoomGiftBackpackFragment` -> `GridLayoutManager(span = 4)`
- Class `VoiceRoomGiftFragment` -> `GridLayoutManager(span = 4)`
- **حالات المقعد القياسية**: `Empty (+)` (فارغ/انضم للمايك) | `Locked` (مقفل من المالك/المشرف) | `Host / Boss Seat (#0)` (كرسي المضيف بتاج/إطار خاص) | `Occupied + Avatar Frame` (مستخدم على المايك + إطار) | `Speaking Wave/Ripple` (حلقة نبض صوتي) | `Muted` (أيقونة كتم المايك).

---

## 3. إعدادات الغرفة الصوتية وإعدادات الـ Audio SDK
| المعرف / الحقل | المصدر / النوع | النص أو الوظيفة | الملف |
| --- | --- | --- | --- |
| `tv_replace` | XML <TextView> | Replace | `activity_showroom_setting.xml` |
| `tv_room_name_icon` | XML <TextView> | * | `activity_showroom_setting.xml` |
| `tv_room_name` | XML <TextView> | Room Name | `activity_showroom_setting.xml` |
| `tv_debut_voice_room_title_number` | XML <TextView> | - | `activity_showroom_setting.xml` |
| `editDebutVoiceRoomTitle` | XML <TextView> | Please enter room name | `activity_showroom_setting.xml` |
| `voice_room_tv_room_set_content` | XML <TextView> | Notice Content | `activity_showroom_setting.xml` |
| `voice_room_edit_room_set_content` | XML <TextView> | Please Enter | `activity_showroom_setting.xml` |
| `voice_room_tv_room_set_content_count` | XML <TextView> | 0/200 | `activity_showroom_setting.xml` |
| `tvOtherSetting` | XML <TextView> | Other Settings | `activity_showroom_setting.xml` |
| `clFuncSetBlack` | XML <TextView> | Room blacklist | `activity_showroom_setting.xml` |
| `clFuncSetAdmin` | XML <TextView> | Room manager | `activity_showroom_setting.xml` |
| `roomBtnRoomSetConfirm` | XML <TextView> | Save | `activity_showroom_setting.xml` |
| `tv_title` | XML <TextView> | Notice Content | `dialog_sr_set_room_notice.xml` |
| `edit_text` | XML <EditText> | Please Enter | `dialog_sr_set_room_notice.xml` |
| `tv_count_tip` | XML <TextView> |  / 200 | `dialog_sr_set_room_notice.xml` |
| `tv_count` | XML <TextView> | 0 | `dialog_sr_set_room_notice.xml` |
| `tv_confirm` | XML <TextView> | Save | `dialog_sr_set_room_notice.xml` |
| `tv_search` | XML <TextView> | Search | `voiceroom_activity_search_room.xml` |
| `edt_search` | XML <EditText> | Search by ID | `voiceroom_activity_search_room.xml` |
| `tv_filter_room` | XML <TextView> | Voice Room | `voiceroom_activity_search_room.xml` |
| `voice_room_tv_dialog_background_preview_name` | XML <TextView> | - | `voiceroom_dialog_background_preview.xml` |
| `tv_voice_black_list` | XML <TextView> | Block List | `voiceroom_activity_black_list.xml` |
| `tv_voice_black_list_count` | XML <TextView> | - | `voiceroom_activity_black_list.xml` |
| `tv_room_name_icon` | XML <TextView> | * | `voiceroom_activity_debut.xml` |
| `tv_room_name` | XML <TextView> | Room Name | `voiceroom_activity_debut.xml` |
| `edit_debut_voice_room_title` | XML <TextView> | Please enter room name | `voiceroom_activity_debut.xml` |
| `tv_debut_voice_room_title_number` | XML <TextView> | - | `voiceroom_activity_debut.xml` |
| `tv_room_mic_type` | XML <TextView> | Room type | `voiceroom_activity_debut.xml` |
| `tv_room_background` | XML <TextView> | Room Theme | `voiceroom_activity_debut.xml` |
| `tv_room_label` | XML <TextView> | Room Label | `voiceroom_activity_debut.xml` |
| `voice_room_btn_room_set_label` | XML <TextView> | - | `voiceroom_activity_debut.xml` |
| `tv_voice_room_invite_title` | XML <TextView> | Invite Rewards | `voiceroom_activity_invite.xml` |
| `tv_voice_room_invite_rules` | XML <TextView> | Rules | `voiceroom_activity_invite.xml` |
| `tv_voice_room_invite_total` | XML <TextView> | Total Invitees | `voiceroom_activity_invite.xml` |
| `tv_voice_room_invite_total_invitees` | XML <TextView> | - | `voiceroom_activity_invite.xml` |
| `tv_voice_room_invite_total_reward` | XML <TextView> | - | `voiceroom_activity_invite.xml` |
| `ed_voice_room_invite_code` | XML <EditText> | Invitation Code | `voiceroom_activity_invite.xml` |
| `tv_voice_room_invite_commit` | XML <TextView> | Confirm | `voiceroom_activity_invite.xml` |
| `tv_voice_room_invite_code_tip` | XML <TextView> | Code | `voiceroom_activity_invite.xml` |
| `tv_voice_room_invite_friends_tip` | XML <TextView> | Invite Friends | `voiceroom_activity_invite.xml` |
| `tv_voice_room_invite_my_code_tip` | XML <TextView> | My Invitation Code： | `voiceroom_activity_invite.xml` |
| `tv_voice_room_invite_my_code` | XML <TextView> | - | `voiceroom_activity_invite.xml` |
| `tv_voice_room_invite_android_down` | XML <TextView> | - | `voiceroom_activity_invite.xml` |
| `tv_voice_room_invite_ios_down` | XML <TextView> | - | `voiceroom_activity_invite.xml` |
| `tv_voice_room_invite_code2` | XML <TextView> | - | `voiceroom_activity_invite.xml` |
| `tv_voice_room_invite_commit2` | XML <TextView> | Confirmed | `voiceroom_activity_invite.xml` |
| `tv_voice_room_invite_code_tip2` | XML <TextView> | Code | `voiceroom_activity_invite.xml` |
| `rg_voice_room_my_level` | XML <RadioGroup> | - | `voiceroom_activity_my_level.xml` |
| `tv_voice_room_my_level_start` | XML <TextView> | - | `voiceroom_activity_my_level.xml` |
| `tv_voice_room_my_level_tip` | XML <TextView> | - | `voiceroom_activity_my_level.xml` |
| `tv_voice_room_my_level_description_tip` | XML <TextView> | Level Description | `voiceroom_activity_my_level.xml` |
| `tv_voice_room_my_level_description` | XML <TextView> | @string/voiceroom_text_level_tip | `voiceroom_activity_my_level.xml` |
| `tv_room_name_icon` | XML <TextView> | * | `voiceroom_activity_room_set.xml` |
| `tv_room_name` | XML <TextView> | Room Name | `voiceroom_activity_room_set.xml` |
| `tv_debut_voice_room_title_number` | XML <TextView> | - | `voiceroom_activity_room_set.xml` |
| `edit_debut_voice_room_title` | XML <TextView> | Please enter room name | `voiceroom_activity_room_set.xml` |
| `voice_room_tv_room_set_content` | XML <TextView> | Notice Content | `voiceroom_activity_room_set.xml` |
| `voice_room_edit_room_set_content` | XML <TextView> | Please Enter | `voiceroom_activity_room_set.xml` |
| `voice_room_tv_room_set_content_count` | XML <TextView> | 0/200 | `voiceroom_activity_room_set.xml` |
| `tv_room_mic_type` | XML <TextView> | Room type | `voiceroom_activity_room_set.xml` |

- **واجهات API الغرفة الصوتية (35)**: `[POST] live/mic/reject -> nesgojbt.vmkneqpo.acdywgoj() : rmdnweqx<akwqpsfx<Object>>`, `[POST] voice-room/guild/member/settlement/overdrawSalary -> nesgojbt.vmkneqpo.achnwqgj() : rmdnweqx<akwqpsfx<Object>>`, `[POST] voice-room/guild/member/invite/acceptInvite -> nesgojbt.vmkneqpo.acmdqlxu() : rmdnweqx<akwqpsfx<Object>>`, `[POST] voice-room/mic/down -> nesgojbt.vmkneqpo.acmyhwqu() : rmdnweqx<akwqpsfx<Object>>`, `[POST] voice-room/report/submit -> nesgojbt.vmkneqpo.acmynblt() : rmdnweqx<akwqpsfx<Object>>`, `[POST] voice-room/conf/updateCharmStatus -> nesgojbt.vmkneqpo.acmysblu() : rmdnweqx<akwqpsfx<Object>>`, `[POST] voice-room/getOverallRankingListOfRoom -> nesgojbt.vmkneqpo.acpsgofl() : rmdnweqx<akwqpsfx<iraweftu>>`, `[POST] voice-room/guild/member/messageJump -> nesgojbt.vmkneqpo.acwegolu() : rmdnweqx<iamdkhob.cmnpsoju<ivrynwep>>`, `[POST] live/room/blacklist/add -> nesgojbt.vmkneqpo.acyesfbt() : rmdnweqx<akwqpsfx<Object>>`, `[POST] live/mic/status -> nesgojbt.vmkneqpo.adhwqgfj() : rmdnweqx<akwqpsfx<ryheqgbt.vmkneqpo>>`, `[POST] voice-room/emoji/getEmojiListVO -> nesgojbt.vmkneqpo.adkhejbu() : rmdnweqx<akwqpsfx<ArrayList<EmoticonsResponse>>>`, `[POST] voice-room/pk/roomPkResult -> nesgojbt.vmkneqpo.adynwesg() : rmdnweqx<akwqpsfx<PkResultResponse>>`, `[POST] voice-room/guild/member/pageGuildMember -> nesgojbt.vmkneqpo.akhesgfj() : rmdnweqx<akwqpsfx<ivramyku>>`, `[POST] voice-room/conf/user/list -> nesgojbt.vmkneqpo.amdkgftu() : rmdnweqx<akwqpsfx<mkhqofbl>>`, `[POST] live/mic/clearRequests -> nesgojbt.vmkneqpo.ameqpsol() : rmdnweqx<akwqpsfx<Object>>`, `[POST] voice-room/luckyBag/getGiftLuckyBagInfo -> nesgojbt.vmkneqpo.amkpfblt() : rmdnweqx<akwqpsfx<SendLuckyBagPageInfo>>`, `[POST] voice-room/conf/user/list -> nesgojbt.vmkneqpo.amkqsglt() : rmdnweqx<akwqpsfx<mkhqofbl>>`, `[POST] voice-room/getGameNewCode -> nesgojbt.vmkneqpo.aneqpofl() : rmdnweqx<akwqpsfx<dnqpsglx>>`, `[POST] live/room/manager/add/{liveRoomId}/{managerUserId} -> nesgojbt.vmkneqpo.anwgbxtu() : rmdnweqx<akwqpsfx<Object>>`, `[POST] voice-room/pk/roomPkState -> nesgojbt.vmkneqpo.ayhpflxt() : rmdnweqx<akwqpsfx<RoomPkStateBean>>`, `[POST] voice-room/guild/member/searchParticipant -> nesgojbt.vmkneqpo.aykeqsjl() : rmdnweqx<akwqpsfx<rykwepso>>`, `[POST] voice-room/guild/member/settlement/getCurrentBrief -> nesgojbt.vmkneqpo.cdhnwfbx() : rmdnweqx<akwqpsfx<hnqsgjbt>>`, `[POST] live/room/search -> nesgojbt.vmkneqpo.cdykwstu() : rmdnweqx<akwqpsfx<SRCommonRoomInfoBean>>`, `[POST] user/black/blockStatus/{userId} -> nesgojbt.vmkneqpo.chnesblu() : rmdnweqx<akwqpsfx<rayksgxt>>`, `[POST] voice-room/voice/room/privilege/market/items/pageMallItem -> nesgojbt.vmkneqpo.cmdkheqj() : rmdnweqx<akwqpsfx<iveqsgju>>`, `[POST] voice-room/conf/assignGameRoom -> nesgojbt.vmkneqpo.cmdkhqlt() : rmdnweqx<akwqpsfx<myweqsfj>>`, `[POST] voiceroom/voiceRoomBackground/uploadCustomizedBg -> nesgojbt.vmkneqpo.cmdkqsjb() : rmdnweqx<akwqpsfx<acyesfbt>>`, `[POST] voice-room/queryUserRoom -> nesgojbt.vmkneqpo.cmhnepox() : rmdnweqx<akwqpsfx<imdhwpsu>>`, `[POST] voice-room/voice/room/privilege/market/items/payItem -> nesgojbt.vmkneqpo.cmkhnwgf() : rmdnweqx<akwqpsfx<BuyBaseResponse>>`, `[POST] voice-room/mic/muteUser -> nesgojbt.vmkneqpo.cmkhwflx() : rmdnweqx<akwqpsfx<Object>>`, `[POST] voice-room/querySettlementIncomeDescV2 -> nesgojbt.vmkneqpo.cmkwpsfu() : rmdnweqx<akwqpsfx<irdyhqob>>`, `[POST] voice-room/enterV2 -> nesgojbt.vmkneqpo.cmpsfbxt() : rmdnweqx<akwqpsfx<VoiceRoomInfoBean>>`, `[POST] voice-room/luckyBag/luckBagReceiveResult -> nesgojbt.vmkneqpo.cmykgofl() : rmdnweqx<akwqpsfx<mynwsgxu>>`, `[POST] voice-room/guildInfo/masterSalary -> nesgojbt.vmkneqpo.cnepjltu() : rmdnweqx<akwqpsfx<AgencyMasterSalaryInfoResponse>>`, `[POST] user/black/checkUserRelation -> nesgojbt.vmkneqpo.cnwepblu() : rmdnweqx<akwqpsfx<ivacdwgj>>`
- **نصوص الغرفة الصوتية والإعدادات (`strings.xml`)**: `abc_searchview_description_voice`: "Voice search" | `agentweb_trickter`: "You have a new notice" | `ban_account_blocked_title`: "Your account has been blocked." | `ban_block_duration_label`: "Block Duration:" | `ban_device_blocked_title`: "Your device has been blocked." | `ban_ip_blocked_title`: "Your IP has been blocked." | `county_name_fsm`: "Micronesia" | `material_clock_display_divider`: ":" | `material_clock_toggle_content_description`: "Select AM or PM" | `material_hour_suffix`: "%1$s o'clock" | `material_timepicker_clock_mode_description`: "Switch to clock mode for the time input." | `password_toggle_content_description`: "Show password" | `path_password_eye_mask_strike_through`: "M2,4.27 L19.73,22 L22.27,19.46 L4.54,1.73 L4.54,1 L23,1 L23,23 L1,23 L1,4.27 Z" | `path_password_eye_mask_visible`: "M2,4.27 L2,4.27 L4.54,1.73 L4.54,1.73 L4.54,1 L23,1 L23,23 L1,23 L1,4.27 Z" | `path_password_strike_through`: "M3.27,4.27 L19.74,20.74" | `set_video_price_tip1`: "Improve your charm level to unlock a higher maximum price." | `showroom_lucky_gift_holder_win`: "won" | `showroom_lucky_total_coin_rebates`: "Total Lucky Coin Rebates" | `showroom_text_act_level_upgrade_prefix`: "Activity upgraded to" | `showroom_text_act_level_upgrade_suffix`: "level" | `showroom_text_agree`: "Agree" | `showroom_text_all_disconnected`: "Live stream ended and the all disconnected" | `showroom_text_all_pending_requests`: "All pending requests will be cleared upon disabling" | `showroom_text_apply_now`: "Request Now" | `showroom_text_are_you_end_live`: "Are you to end the live" | `showroom_text_audience_call_in_description`: "Guest Picture-in-Picture" | `showroom_text_audience_call_in_title`: "Audience Call-in" | `showroom_text_audience_connection`: "Audience Connection" | `showroom_text_audience_connection_tips`: "Turn on to allow viewers to request to connect" | `showroom_text_away`: "Away..." | `showroom_text_back_your_live`: "Back to your live steam" | `showroom_text_bad_network`: "Current network is Bad. May affect the quality of the live stream." | `showroom_text_call_ended`: "Connect feature is off. Call ended" | `showroom_text_camera`: "Switch" | `showroom_text_change`: "Change" | `showroom_text_chat_room_description`: "Multi-Guest Grid Chat Room" | `showroom_text_chat_room_title`: "Chat Room" | `showroom_text_chatted_for`: "Chatted for &lt;font color=#47C2BE&gt;%s&lt;/font&gt;" | `showroom_text_clear`: "Clear" | `showroom_text_clear_all_title`: "Clear All Requests"

---

## 4. فهرس أيقونات الغرفة الصوتية موزعة حسب المكان (Icons & Drawables by UI Slot)
| المرجع (`@drawable`/`@mipmap`) | المكان داخل الغرفة | النوع / المواصفات | المسار على القرص | مستخدم في |
| --- | --- | --- | --- | --- |
| `@drawable/bg_blur_top_r14` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Shape XML · #e3141414 | res/drawable/bg_blur_top_r14.xml | voiceroom_dialog_chat_msg.xml, voiceroom_dialog_emoticons.xml, voiceroom_dialog_members.xml, voiceroom_dialog_user_info_more.xml |
| `@drawable/bg_btn_theme_color_frame` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Shape XML · r=@dimen/sw_70dp | res/drawable/bg_btn_theme_color_frame.xml | dialog_invite_up_mic.xml |
| `@drawable/bg_game_mic_invite` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Shape XML · r=100dp | res/drawable/bg_game_mic_invite.xml | voiceroom_item_baishun_mic_seat.xml, voiceroom_item_baloot_mic_seat.xml, voiceroom_item_sud_mic_seat.xml |
| `@drawable/bg_item_gift_recipient_position` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Shape XML · #ff66807e · r=100dp | res/drawable/bg_item_gift_recipient_position.xml | voiceroom_item_gift_for_mic.xml |
| `@drawable/bg_oval_black40` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Shape XML | res/drawable/bg_oval_black40.xml | BalootMicSeatViewHolder.java |
| `@drawable/bg_pk_button_bg_2` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Shape XML · #fff4bf14 · r=@dimen/sw_15dp | res/drawable/bg_pk_button_bg_2.xml | voiceroom_fragment_pk_mic_layout.xml |
| `@drawable/bg_selector_item_gift_recipient` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Selector XML | res/drawable/bg_selector_item_gift_recipient.xml | voiceroom_item_gift_for_mic.xml |
| `@drawable/bg_sr_141414_r8_a40` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Shape XML · #14141466 · r=@dimen/sw_8dp | res/drawable/bg_sr_141414_r8_a40.xml | view_sr_link_mic.xml |
| `@drawable/bg_sr_black_a40_bottom_r8` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Shape XML | res/drawable/bg_sr_black_a40_bottom_r8.xml | view_sr_link_mic.xml |
| `@drawable/bg_translate_r12_a20` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Shape XML · r=@dimen/sw_12dp | res/drawable/bg_translate_r12_a20.xml | voiceroom_item_choose_background_list.xml, voiceroom_item_choose_mic_list.xml |
| `@drawable/bg_voice_room_choose_mic_type` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Shape XML · r=14dp | res/drawable/bg_voice_room_choose_mic_type.xml | voiceroom_item_choose_mic_type.xml |
| `@drawable/bg_voice_round_all_black_a30` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Shape XML · #1affffff · r=@dimen/sw_4dp | res/drawable/bg_voice_round_all_black_a30.xml | voiceroom_fragment_gold_seller_diamonds.xml, voiceroom_fragment_baloot_mic_layout.xml, voiceroom_item_main_voice_game_list.xml |
| `@drawable/bg_voiceroom_apply_up_mic_clean` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Selector XML | res/drawable/bg_voiceroom_apply_up_mic_clean.xml | voiceroom_fragment_apply_up_mic_waiting.xml |
| `@drawable/bg_voiceroom_roomset_cover_item_select` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Shape XML · r=@dimen/sw_12dp | res/drawable/bg_voiceroom_roomset_cover_item_select.xml | voiceroom_item_choose_background_list.xml, voiceroom_item_choose_mic_list.xml |
| `@drawable/bg_voiceroom_roomset_cover_text_select` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Shape XML | res/drawable/bg_voiceroom_roomset_cover_text_select.xml | voiceroom_item_choose_mic_list.xml |
| `@drawable/bg_white_r8` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Shape XML · r=@dimen/sw_8dp | res/drawable/bg_white_r8.xml | voiceroom_item_coins_details.xml, voiceroom_item_diamonds_details.xml, voiceroom_fragment_invite_reward_details.xml, voiceroom_fragment_invite_user_details.xml |
| `@drawable/btn_sr_theme_color_gradient_rect` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Shape XML · r=@dimen/sw_100dp | res/drawable/btn_sr_theme_color_gradient_rect.xml | activity_showroom_setting.xml, item_sr_invite_mic_user.xml |
| `@mipmap/ic_agency_success` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | PNG Bitmap | res/mipmap-xxxhdpi-v4/ic_agency_success.png | dialog_invite_up_mic.xml |
| `@mipmap/ic_btn_copy_mine` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | PNG Bitmap | res/mipmap-xxxhdpi-v4/ic_btn_copy_mine.png | item_sr_invite_mic_user.xml |
| `@mipmap/ic_tips_dialog_close` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | PNG Bitmap | res/mipmap-xxxhdpi-v4/ic_tips_dialog_close.png | dialog_invite_up_mic.xml |
| `@mipmap/icon_empty` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | PNG Bitmap | res/mipmap-xxxhdpi-v4/icon_empty.png | VoiceRoomChairpersonDiamondFragment.java, VoiceRoomTransactionDetailsCoinsFragment.java, VoiceRoomTransactionDetailsDiamondsFragment.java |
| `@mipmap/icon_mic_charm_count` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | PNG Bitmap | res/mipmap-xxxhdpi-v4/icon_mic_charm_count.png | voiceroom_item_room_mic.xml, voiceroom_item_pk_mic_seat.xml, voiceroom_fragment_pk_host_mic.xml |
| `@mipmap/icon_sr_link_mic_away` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | PNG Bitmap | res/mipmap-xxxhdpi-v4/icon_sr_link_mic_away.png | view_sr_link_mic.xml |
| `@drawable/icon_sr_video_chat_mode_grey` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Selector XML | res/drawable/icon_sr_video_chat_mode_grey.xml | view_sr_link_mic.xml |
| `@mipmap/icon_voice_room_creat_checkout` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | PNG Bitmap | res/mipmap-ldrtl-xxxhdpi-v17/icon_voice_room_creat_checkout.png, res/mipmap-xxxhdpi-v4/icon_voice_room_creat_checkout.png | voiceroom_activity_room_set.xml, voiceroom_item_choose_background_list.xml, voiceroom_item_choose_mic_list.xml, VoiceRoomRoomSetActivity.java |
| `@mipmap/icon_voice_room_mic_ban` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | PNG Bitmap | res/mipmap-xxxhdpi-v4/icon_voice_room_mic_ban.png | voiceroom_base_voice_room_mic_avatar.xml |
| `@drawable/theme_dark_select_button` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Shape XML · r=@dimen/sw_36dp | res/drawable/theme_dark_select_button.xml | item_sr_black_list.xml, dialog_sr_set_room_notice.xml, voiceroom_activity_debut.xml, voiceroom_activity_room_set.xml |
| `@drawable/theme_dark_stroke_button` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Shape XML · r=@dimen/sw_36dp | res/drawable/theme_dark_stroke_button.xml | voiceroom_dialog_voice_room_exit_preview.xml, voiceroom_dialog_up_mic_select.xml, voiceroom_item_apply_up_mic.xml, AudienceApplyUpMicDialog.java |
| `@drawable/theme_dialog_bg` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Shape XML · r=@dimen/sw_16dp | res/drawable/theme_dialog_bg.xml | dialog_invite_up_mic.xml |
| `@drawable/theme_gradient_button` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Shape XML · r=@dimen/sw_37dp | res/drawable/theme_gradient_button.xml | dialog_in_game.xml, voiceroom_dialog_tips.xml, dialog_invite_up_mic.xml |
| `@mipmap/voiceroom_apply_mic_list_empty` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | PNG Bitmap | res/mipmap-xxxhdpi-v4/voiceroom_apply_mic_list_empty.png | ApplyUpMicWaitingFragment.java |
| `@mipmap/voiceroom_apply_up_mic_float_btn` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | PNG Bitmap | res/mipmap-xxxhdpi-v4/voiceroom_apply_up_mic_float_btn.png | voiceroom_fragment_voice_room_bottom_bar.xml, voiceroom_fragment_voice_room_bottom_bar_preview.xml |
| `@mipmap/voiceroom_baishun_game_mic_seat` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | PNG Bitmap | res/mipmap-xxxhdpi-v4/voiceroom_baishun_game_mic_seat.png | VoiceRoomBaiShunMicSeatAdapter.java, VoiceRoomSudMicSeatAdapter.java |
| `@mipmap/voiceroom_baloot_avatar_read` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | PNG Bitmap | res/mipmap-xxxhdpi-v4/voiceroom_baloot_avatar_read.png | BalootMicSeatViewHolder.java |
| `@mipmap/voiceroom_baloot_avatar_ring` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | PNG Bitmap | res/mipmap-xxxhdpi-v4/voiceroom_baloot_avatar_ring.png | BalootMicSeatViewHolder.java |
| `@mipmap/voiceroom_baloot_bg_betting` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | PNG Bitmap | res/mipmap-xxxhdpi-v4/voiceroom_baloot_bg_betting.png | voiceroom_fragment_baloot_mic_layout.xml |
| `@drawable/voiceroom_baloot_btn_betting_minus` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Selector XML | res/drawable/voiceroom_baloot_btn_betting_minus.xml | voiceroom_fragment_baloot_mic_layout.xml |
| `@drawable/voiceroom_baloot_btn_betting_plus` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Selector XML | res/drawable/voiceroom_baloot_btn_betting_plus.xml | voiceroom_fragment_baloot_mic_layout.xml |
| `@drawable/voiceroom_baloot_btn_ready` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Selector XML | res/drawable/voiceroom_baloot_btn_ready.xml, res/mipmap-xxxhdpi-v4/voiceroom_baloot_btn_ready.png | voiceroom_fragment_baloot_mic_layout.xml, BalootMicSeatLayoutFragment.java |
| `@drawable/voiceroom_baloot_btn_ready_cancel` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Selector XML | res/drawable/voiceroom_baloot_btn_ready_cancel.xml, res/mipmap-xxxhdpi-v4/voiceroom_baloot_btn_ready_cancel.png | BalootMicSeatLayoutFragment.java |
| `@drawable/voiceroom_baloot_btn_start` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Selector XML | res/drawable/voiceroom_baloot_btn_start.xml, res/mipmap-xxxhdpi-v4/voiceroom_baloot_btn_start.png | voiceroom_fragment_baloot_mic_layout.xml |
| `@mipmap/voiceroom_baloot_desk_card` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | PNG Bitmap | res/mipmap-xxxhdpi-v4/voiceroom_baloot_desk_card.png | voiceroom_fragment_baloot_mic_layout.xml |
| `@mipmap/voiceroom_baloot_ic_betting_gold` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | PNG Bitmap | res/mipmap-xxxhdpi-v4/voiceroom_baloot_ic_betting_gold.png | voiceroom_fragment_baloot_mic_layout.xml |
| `@mipmap/voiceroom_baloot_mic_seat` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | PNG Bitmap | res/mipmap-xxxhdpi-v4/voiceroom_baloot_mic_seat.png | BaiShunMicSeatViewHolder.java, BalootMicSeatViewHolder.java, VoiceRoomBaiShunMicSeatAdapter.java, VoiceRoomSudMicSeatAdapter.java |
| `@drawable/voiceroom_bg_item_mic_position` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Shape XML | res/drawable/voiceroom_bg_item_mic_position.xml | voiceroom_item_room_mic.xml, voiceroom_item_pk_mic_seat.xml |
| `@drawable/voiceroom_bg_mic_charm_num` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Shape XML · r=100dp | res/drawable/voiceroom_bg_mic_charm_num.xml | voiceroom_item_room_mic.xml, voiceroom_item_pk_mic_seat.xml |
| `@mipmap/voiceroom_bg_pk_mvp_avatar_bg` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | PNG Bitmap | res/mipmap-xxxhdpi-v4/voiceroom_bg_pk_mvp_avatar_bg.png | voiceroom_fragment_pk_host_mic.xml |
| `@drawable/voiceroom_bg_ripple_confirm` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Shape XML · #ffc478ff · r=24dp | res/drawable/voiceroom_bg_ripple_confirm.xml | voiceroom_dialog_room_notice.xml |
| `@drawable/voiceroom_bg_round_confirm_select_mic` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Shape XML · #ff179995 · r=@dimen/sw_19dp | res/drawable/voiceroom_bg_round_confirm_select_mic.xml | voiceroom_item_pk_mic_seat.xml |
| `@drawable/voiceroom_bg_selector_bottom_bar_mic` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Selector XML | res/drawable/voiceroom_bg_selector_bottom_bar_mic.xml | voiceroom_fragment_voice_room_bottom_bar.xml |
| `@mipmap/voiceroom_game_empty_mic_lock` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | PNG Bitmap | res/mipmap-xxxhdpi-v4/voiceroom_game_empty_mic_lock.png | BaiShunMicSeatViewHolder.java, BalootMicSeatViewHolder.java, VoiceRoomBaiShunMicSeatAdapter.java, VoiceRoomSudMicSeatAdapter.java |
| `@mipmap/voiceroom_game_mic_lock` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | PNG Bitmap | res/mipmap-xxxhdpi-v4/voiceroom_game_mic_lock.png | VoiceRoomBaiShunMicSeatAdapter.java, VoiceRoomSudMicSeatAdapter.java |
| `@mipmap/voiceroom_icon_apply_agency_search` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | PNG Bitmap | res/mipmap-xxxhdpi-v4/voiceroom_icon_apply_agency_search.png | voiceroom_dialog_transfer_of_gold_coins.xml |
| `@mipmap/voiceroom_icon_dialog_user_info_mic_exit` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | PNG Bitmap | res/mipmap-xxxhdpi-v4/voiceroom_icon_dialog_user_info_mic_exit.png | VoiceRoomCardDialog.java |
| `@mipmap/voiceroom_icon_dialog_user_info_mic_open` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | PNG Bitmap | res/mipmap-xxxhdpi-v4/voiceroom_icon_dialog_user_info_mic_open.png | VoiceRoomCardDialog.java |
| `@mipmap/voiceroom_icon_dialog_user_info_mic_out` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | PNG Bitmap | res/mipmap-xxxhdpi-v4/voiceroom_icon_dialog_user_info_mic_out.png | VoiceRoomCardDialog.java |
| `@mipmap/voiceroom_icon_voice_room_mic_empty` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | PNG Bitmap | res/mipmap-xxxhdpi-v4/voiceroom_icon_voice_room_mic_empty.png | PkMicSeatType.java, VoiceRoomBaseMicAvatar.java |
| `@mipmap/voiceroom_icon_voice_room_mic_lock` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | PNG Bitmap | res/mipmap-xxxhdpi-v4/voiceroom_icon_voice_room_mic_lock.png | PkMicSeatType.java, VoiceRoomBaseMicAvatar.java |
| `@drawable/voiceroom_mic_mode_num_fg` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Shape XML · #cc000000 | res/drawable/voiceroom_mic_mode_num_fg.xml | voiceroom_item_room_mic_mode.xml |
| `@drawable/voiceroom_pk_avatar_foreground_blue` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Shape XML · #ff2037fd | res/drawable/voiceroom_pk_avatar_foreground_blue.xml | PkMicSeatType.java |
| `@drawable/voiceroom_pk_avatar_foreground_red` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Shape XML · #ffff0073 | res/drawable/voiceroom_pk_avatar_foreground_red.xml | PkMicSeatType.java |
| `@mipmap/voiceroom_pk_camp_bg` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | PNG Bitmap | res/mipmap-xxxhdpi-v4/voiceroom_pk_camp_bg.png | voiceroom_fragment_pk_mic_layout.xml |
| `@mipmap/voiceroom_pk_mic_seat_bg` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | PNG Bitmap | res/mipmap-xxxhdpi-v4/voiceroom_pk_mic_seat_bg.png | voiceroom_fragment_pk_mic_layout.xml |
| `@mipmap/voiceroom_pk_mic_seat_gold` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | PNG Bitmap | res/mipmap-xxxhdpi-v4/voiceroom_pk_mic_seat_gold.png | PkMicSeatType.java |
| `@mipmap/voiceroom_pk_mic_seat_gold_lock` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | PNG Bitmap | res/mipmap-xxxhdpi-v4/voiceroom_pk_mic_seat_gold_lock.png | PkMicSeatType.java |
| `@mipmap/voiceroom_pk_mic_seat_mvp` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | PNG Bitmap | res/mipmap-xxxhdpi-v4/voiceroom_pk_mic_seat_mvp.png | voiceroom_fragment_pk_host_mic.xml, VoiceRoomPkHostFragment.java |
| `@mipmap/voiceroom_pk_mic_seat_star` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | PNG Bitmap | res/mipmap-xxxhdpi-v4/voiceroom_pk_mic_seat_star.png | VoiceRoomPKResultDialog.java, VoiceRoomPkHostFragment.java |
| `@mipmap/voiceroom_pk_mic_seat_star_frame` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | PNG Bitmap | res/mipmap-xxxhdpi-v4/voiceroom_pk_mic_seat_star_frame.png | voiceroom_fragment_pk_host_mic.xml |
| `@mipmap/voiceroom_pk_pk_titile_time` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | PNG Bitmap | res/mipmap-xxxhdpi-v4/voiceroom_pk_pk_titile_time.png | voiceroom_fragment_pk_mic_layout.xml |
| `@mipmap/voiceroom_pk_start_bg` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | PNG Bitmap | res/mipmap-xxxhdpi-v4/voiceroom_pk_start_bg.png | voiceroom_dialog_pk_start.xml, voiceroom_fragment_pk_mic_layout.xml |
| `@mipmap/voiceroom_pk_time_down_bg` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | PNG Bitmap | res/mipmap-xxxhdpi-v4/voiceroom_pk_time_down_bg.png | voiceroom_fragment_pk_mic_layout.xml |
| `@drawable/voiceroom_room_mic_type_bg` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Shape XML · r=12dp | res/drawable/voiceroom_room_mic_type_bg.xml | voiceroom_activity_room_set.xml, VoiceRoomRoomSetActivity.java |
| `@drawable/voiceroom_room_mode_select_status` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Shape XML · r=8dp | res/drawable/voiceroom_room_mode_select_status.xml | voiceroom_item_room_mic_mode.xml |
| `@drawable/voiceroom_select_mic_bg` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Selector XML | res/drawable/voiceroom_select_mic_bg.xml | voiceroom_item_select_mic.xml |
| `@mipmap/voiceroom_set_room_mode_radio_btn_select` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | PNG Bitmap | res/mipmap-xxxhdpi-v4/voiceroom_set_room_mode_radio_btn_select.png | voiceroom_item_room_mic_mode.xml |
| `@drawable/bg_000000_r8_a40` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | Shape XML · #66000000 · r=@dimen/sw_8dp | res/drawable/bg_000000_r8_a40.xml | voiceroom_fragment_floating_button_twenty.xml, voiceroom_fragment_floating_button.xml |
| `@drawable/bg_4d000000_r4` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | Shape XML · #4d000000 · r=@dimen/sw_4dp | res/drawable/bg_4d000000_r4.xml | voiceroom_item_search_room.xml, voiceroom_item_main_voice_follow_list.xml, voiceroom_item_main_voice_recommend_grid.xml, voiceroom_item_room_top_grid.xml |
| `@mipmap/bg_agency_online_user` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | Shape XML · r=@dimen/sw_4dp | res/drawable/bg_agency_online_user.xml, res/mipmap-xxxhdpi-v4/bg_agency_online_user.png | activity_voice_room_set_background.xml |
| `@mipmap/bg_agency_online_user_noup` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | PNG Bitmap | res/mipmap-xhdpi-v4/bg_agency_online_user_noup.png | VoiceRoomSetBackgroundActivity.java |
| `@mipmap/bg_agency_online_user_upload` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | PNG Bitmap | res/mipmap-xhdpi-v4/bg_agency_online_user_upload.png | VoiceRoomSetBackgroundActivity.java |
| `@drawable/bg_default_cover` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | Drawable XML | res/drawable/bg_default_cover.xml, res/mipmap-xxxhdpi-v4/bg_default_cover.jpg | voiceroom_item_search_room.xml, voiceroom_item_main_voice_follow_list.xml, voiceroom_item_main_voice_recommend_grid.xml, voiceroom_item_room_top_grid.xml |
| `@drawable/bg_f2f2f2_r8` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | Shape XML · #fff2f2f2 · r=8dp | res/drawable/bg_f2f2f2_r8.xml | voiceroom_dialog_room_password.xml, voice_room_activity_agency_search_details.xml, voice_room_dialog_agency_overdraw.xml |
| `@drawable/bg_gender_all` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | Selector XML | res/drawable/bg_gender_all.xml | voiceroom_item_pk_ranking.xml |
| `@drawable/bg_label_0000004d_r8` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | Shape XML · #4d000000 · r=@dimen/sw_4dp | res/drawable/bg_label_0000004d_r8.xml | voiceroom_item_search_room.xml, voiceroom_item_main_voice_follow_list.xml, voiceroom_item_main_voice_recommend_grid.xml, voiceroom_item_room_top_grid.xml |
| `@drawable/bg_main_gender_1` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | Selector XML | res/drawable/bg_main_gender_1.xml | voiceroom_item_pk_ranking.xml |
| `@mipmap/bg_mine_firstcharge` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | PNG Bitmap | res/mipmap-xxxhdpi-v4/bg_mine_firstcharge.png | voiceroom_fragment_wall.xml |
| `@drawable/bg_pk_result_avatar` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | Shape XML · #ffffb627 | res/drawable/bg_pk_result_avatar.xml | voiceroom_item_pk_ranking.xml |
| `@drawable/bg_round_all_black_a60` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | Shape XML · r=100dp | res/drawable/bg_round_all_black_a60.xml | voiceroom_fragment_floating_button_twenty.xml, voiceroom_fragment_floating_button.xml |
| `@drawable/bg_round_black_r8_a10` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | Shape XML · r=@dimen/sw_8dp | res/drawable/bg_round_black_r8_a10.xml | voiceroom_item_voice_room_msg_for_gift_marquee.xml, voiceroom_item_voice_room_msg_for_notice.xml, voiceroom_item_voice_room_msg_for_single_gift_marquee.xml, voiceroom_item_voice_room_msg_for_small_reward.xml |
| `@drawable/bg_round_ffffff_r16` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | Shape XML · r=16dp | res/drawable/bg_round_ffffff_r16.xml | voiceroom_dialog_room_password.xml, voiceroom_dialog_tip.xml, voice_room_dialog_agency_overdraw.xml, voice_room_dialog_agency_overdraw_success.xml |
| `@drawable/bg_round_ffffff_top_r12` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | Shape XML | res/drawable/bg_round_ffffff_top_r12.xml | dialog_sr_set_room_notice.xml, voiceroom_dialog_room_notice_set.xml, voiceroom_dialog_room_name_set.xml, dialog_sr_set_room_name.xml |
| `@drawable/bg_round_white_top_r16` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | Shape XML | res/drawable/bg_round_white_top_r16.xml | voiceroom_dialog_voice_room_exit_preview.xml, voiceroom_dioalog_select_country.xml |
| `@drawable/bg_sr_bottom_r8` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | Shape XML | res/drawable/bg_sr_bottom_r8.xml | voiceroom_item_search_room.xml, voiceroom_item_main_voice_follow_list.xml, voiceroom_item_main_voice_recommend_grid.xml, voiceroom_item_room_top_grid.xml |
| `@drawable/bg_sr_dialog_room_edit_content` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | Shape XML · #fff2f2f2 · r=8dp | res/drawable/bg_sr_dialog_room_edit_content.xml | dialog_sr_set_room_notice.xml, dialog_sr_set_room_name.xml |
| `@mipmap/bg_summary_background_1` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | PNG Bitmap | res/mipmap-ldrtl-xxxhdpi-v17/bg_summary_background_1.png, res/mipmap-xxxhdpi-v4/bg_summary_background_1.png | voiceroom_dialog_lucky_details.xml, VoiceRoomLuckyDetailsDialog.java |
| `@mipmap/bg_summary_background_2` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | PNG Bitmap | res/mipmap-ldrtl-xxxhdpi-v17/bg_summary_background_2.png, res/mipmap-xxxhdpi-v4/bg_summary_background_2.png | VoiceRoomLuckyDetailsDialog.java |
| `@mipmap/bg_summary_background_3` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | PNG Bitmap | res/mipmap-ldrtl-xxxhdpi-v17/bg_summary_background_3.png, res/mipmap-xxxhdpi-v4/bg_summary_background_3.png | VoiceRoomLuckyDetailsDialog.java |
| `@mipmap/bg_transaction_mine` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | PNG Bitmap | res/mipmap-xxxhdpi-v4/bg_transaction_mine.png | voiceroom_popu_transaction_details_filter.xml |
| `@drawable/bg_validity_period_a80` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | Shape XML · #cc62d9d4 | res/drawable/bg_validity_period_a80.xml | voiceroom_item_choose_background_list.xml |
| `@mipmap/bg_voice_backgord_upload` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | PNG Bitmap | res/mipmap-xxxhdpi-v4/bg_voice_backgord_upload.png | activity_voice_room_set_background.xml |
| `@drawable/bg_voice_background` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | Shape XML · r=@dimen/sw_12dp | res/drawable/bg_voice_background.xml | activity_voice_room_set_background.xml |
| `@mipmap/bg_voice_background_auditresults` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | PNG Bitmap | res/mipmap-xxxhdpi-v4/bg_voice_background_auditresults.png | activity_voice_room_set_background.xml |
| `@mipmap/bg_voice_background_moderated` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | PNG Bitmap | res/mipmap-xxxhdpi-v4/bg_voice_background_moderated.png | activity_voice_room_set_background.xml |
| `@mipmap/bg_voice_background_selectimage` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | PNG Bitmap | res/mipmap-xxxhdpi-v4/bg_voice_background_selectimage.png | activity_voice_room_set_background.xml |
| `@drawable/bg_voice_room_add_music` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | Shape XML · r=6dp | res/drawable/bg_voice_room_add_music.xml | voiceroom_dialog_play_music.xml |
| `@drawable/bg_voice_room_info_notice` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | Shape XML · r=8dp | res/drawable/bg_voice_room_info_notice.xml | voiceroom_dialog_room_info_v2.xml |
| `@mipmap/bg_voice_room_pk_ranking` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | Shape XML | res/drawable/bg_voice_room_pk_ranking.xml, res/mipmap-xxxhdpi-v4/bg_voice_room_pk_ranking.png | voiceroom_dialog_pk_read.xml |
| `@mipmap/bg_voiceroom_main_cp` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | PNG Bitmap | res/mipmap-xxxhdpi-v4/bg_voiceroom_main_cp.png | voiceroom_fragment_main_ranking_enter.xml |
| `@mipmap/bg_voiceroom_main_game` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | PNG Bitmap | res/mipmap-xxxhdpi-v4/bg_voiceroom_main_game.png | voiceroom_fragment_main_ranking_enter.xml |
| `@mipmap/bg_voiceroom_stage_blue_curtain` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | PNG Bitmap | res/mipmap-xxxhdpi-v4/bg_voiceroom_stage_blue_curtain.png | voiceroom_dialog_game_rank_info.xml |
| `@drawable/bg_white_r14_a5` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | Shape XML · #ff179995 · r=36dp | res/drawable/bg_white_r14_a5.xml | voiceroom_activity_debut.xml, voiceroom_activity_room_set.xml, activity_voice_room_set_background.xml, dialog_voiceroom_background.xml |
| `@mipmap/gif_list_online_member_icon_white` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | GIF | res/mipmap-xxxhdpi-v4/gif_list_online_member_icon_white.gif | VoiceRoomHotMendListAdapter.java, VoiceSelectRoomAdapter.java |
| `@mipmap/ic_btn_copy_mine_2` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | PNG Bitmap | res/mipmap-xxxhdpi-v4/ic_btn_copy_mine_2.png | voiceroom_dialog_user_card.xml |
| `@mipmap/ic_mine_firstcharge` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | PNG Bitmap | res/mipmap-xxxhdpi-v4/ic_mine_firstcharge.png | voiceroom_fragment_wall.xml |
| `@mipmap/ic_mine_white_arrow_right` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | PNG Bitmap | res/mipmap-ldrtl-xxxhdpi-v17/ic_mine_white_arrow_right.png, res/mipmap-xxxhdpi-v4/ic_mine_white_arrow_right.png | voiceroom_fragment_wall.xml |
| `@mipmap/icon_back_black` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | PNG Bitmap | res/mipmap-ldrtl-xxxhdpi-v17/icon_back_black.png, res/mipmap-xxxhdpi-v4/icon_back_black.png | voiceroom_activity_search_room.xml, voiceroom_acvity_invite_details.xml, voice_room_activity_agency_search_details.xml |
| `@mipmap/icon_background_pictures` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | PNG Bitmap | res/mipmap-xhdpi-v4/icon_background_pictures.png | activity_voice_room_set_background.xml |
| `@mipmap/icon_card_info_back` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | PNG Bitmap | res/mipmap-ldrtl-xxxhdpi-v17/icon_card_info_back.png, res/mipmap-xxhdpi-v4/icon_card_info_back.png, res/mipmap-xxxhdpi-v4/icon_card_info_back.png | voiceroom_dialog_user_card.xml |
| `@mipmap/icon_create_change_cover` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | PNG Bitmap | res/mipmap-xxxhdpi-v4/icon_create_change_cover.png | activity_showroom_setting.xml, voiceroom_activity_debut.xml, voiceroom_activity_room_set.xml |
| `@mipmap/icon_customize_room_background` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | PNG Bitmap | res/mipmap-xxxhdpi-v4/icon_customize_room_background.png | VoiceRoomChooseBackgroundAdapter.java |

- **مؤثرات وأنيميشن الغرفة الصوتية (`.svga`/Lottie/Waves — 30)**: `res/drawable/voiceroom_float_room_anim.gif`, `res/mipmap-xxxhdpi-v4/bg_voice_room_invite_total.webp`, `res/mipmap-xxxhdpi-v4/bg_voice_room_invite_total_big.webp`, `res/mipmap-xxxhdpi-v4/bg_voice_room_invite_total1.webp`, `res/mipmap-xxxhdpi-v4/voiceroom_music_playing_anim.gif`, `res/mipmap-xxxhdpi-v4/voiceroom_list_online_member_icon_white.gif`, `res/mipmap-xxxhdpi-v4/voiceroom_list_online_member_icon.gif`, `assets/cp_mic_seat_anim.svga`, `assets/home_tab_voice_checkout.svga`, `assets/home_tab_voice_not_check.svga`, `assets/home_tab_voice_on_click.svga`, `assets/icon_mic_wave_default.svga`, `assets/voice_room_cp_love_avatar.svga`, `assets/voiceroom_custom_gift_bg1.svga`, `assets/voiceroom_custom_gift_bg2.svga`, `assets/voiceroom_custom_gift_bg3.svga`, `assets/voiceroom_icon_send_gif.svga`, `assets/voiceroom_lucky_bag.svga`, `assets/voiceroom_mic_wave_default.svga`, `assets/voiceroom_music_big.svga`, `assets/voiceroom_music_small.svga`, `assets/voiceroom_pk_pking_bg.svga`, `assets/voiceroom_pk_progressbar_fire.svga`, `assets/voicerroom_pk_mvp_avatar_frame.svga`, `CodeRef: voiceroom_music_big.svga`, `CodeRef: voiceroom_music_small.svga`, `CodeRef: cp_mic_seat_anim.svga`, `CodeRef: voicerroom_pk_mvp_avatar_frame.svga`, `CodeRef: voiceroom_pk_pking_bg.svga`, `CodeRef: voiceroom_lucky_bag.svga`

---

## 5. ملفات XML الكاملة للغرفة الصوتية ومقاعد المايك والإعدادات (247)
### `res/layout/activity_voice_room_set_background.xml`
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
      android:layout_height="@dimen/sw_44dp /* 44dp */"
      android:paddingLeft="@dimen/sw_10dp /* 10dp */"
      android:paddingRight="@dimen/sw_10dp /* 10dp */"
      android:src="@mipmap/icon_white_back"
      android:paddingHorizontal="@dimen/sw_10dp /* 10dp */"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <TextView
      android:id="@id/tv_title"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/sw_16dp /* 16dp */"
      android:textColor="@color/color_white /* #FFFFFFFF */"
      android:text="@string/voiceroom_text_customize_background_title /* "Customize background" */"
      app:layout_constraintBottom_toBottomOf="@id/iv_back"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="@id/iv_back" />
  <ScrollView
      android:layout_width="match_parent"
      android:layout_height="0dp"
      android:paddingBottom="@dimen/sw_60dp /* 60dp */"
      android:scrollbars="0x0"
      android:clipToPadding="false"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintTop_toBottomOf="@id/iv_back">
    <androidx.constraintlayout.widget.ConstraintLayout
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:paddingStart="@dimen/sw_12dp /* 12dp */"
        android:paddingEnd="@dimen/sw_12dp /* 12dp */">
      <FrameLayout
          android:id="@id/fl_image_container"
          android:layout_width="@dimen/sw_303dp /* 303dp */"
          android:layout_height="@dimen/sw_365dp /* 365dp */"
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
            android:layout_marginTop="@dimen/sw_125dp /* 125dp */">
          <ImageView
              android:id="@id/iv_select_image_placeholder"
              android:layout_width="@dimen/sw_40dp /* 40dp */"
              android:layout_height="@dimen/sw_40dp /* 40dp */"
              android:src="@mipmap/icon_background_pictures"
              android:contentDescription="@string/voiceroom_text_select_image /* "Select image" */" />
          <TextView
              android:layout_width="wrap_content"
              android:layout_height="wrap_content"
              android:textSize="@dimen/sw_12dp /* 12dp */"
              android:textColor="@color/color_50white /* #80FFFFFF */"
              android:layout_marginTop="@dimen/sw_8dp /* 8dp */"
              android:text="@string/voiceroom_text_click_to_select_image /* "Click To Select An Image" */" />
        </LinearLayout>
        <ImageView
            android:id="@id/iv_selected_image"
            android:layout_width="@dimen/sw_303dp /* 303dp */"
            android:layout_height="@dimen/sw_365dp /* 365dp */"
            android:layout_gravity="center"
            android:focusable="true"
            android:visibility="gone"
            android:clickable="true"
            android:adjustViewBounds="true"
            android:paddingStart="@dimen/sw_67dp /* 67dp */"
            android:paddingEnd="@dimen/sw_67dp /* 67dp */" />
        <View
            android:id="@id/on_click"
            android:layout_width="match_parent"
            android:layout_height="match_parent" />
      </FrameLayout>
      <TextView
          android:id="@id/tv_change_image"
          android:layout_width="@dimen/sw_295dp /* 295dp */"
          android:layout_height="@dimen/sw_52dp /* 52dp */"
          android:textSize="@dimen/sw_14dp /* 14dp */"
          android:textColor="@color/theme_color /* #FF179995 */"
          android:gravity="center"
          android:background="@drawable/bg_white_r14_a5"
          android:visibility="gone"
          android:layout_marginTop="@dimen/sw_11dp /* 11dp */"
          android:text="@string/voiceroom_text_change_image /* "Change image" */"
          app:layout_constraintEnd_toEndOf="parent"
          app:layout_constraintStart_toStartOf="parent"
          app:layout_constraintTop_toBottomOf="@id/tv_customize_rules" />
      <TextView
          android:id="@id/btn_upload"
          android:layout_width="@dimen/sw_295dp /* 295dp */"
          android:layout_height="@dimen/sw_56dp /* 56dp */"
          android:enabled="false"
          android:textSize="@dimen/sw_16dp /* 16dp */"
          android:textColor="@color/color_white /* #FFFFFFFF */"
          android:gravity="center"
          android:background="@drawable/theme_dark_select_button"
          android:focusable="true"
          android:clickable="true"
          android:layout_marginTop="@dimen/sw_12dp /* 12dp */"
          android:text="@string/voiceroom_text_upload /* "Upload" */"
          android:textAllCaps="false"
          app:layout_constraintEnd_toEndOf="parent"
          app:layout_constraintStart_toStartOf="parent"
          app:layout_constraintTop_toBottomOf="@id/tv_change_image" />
      <TextView
          android:id="@id/tv_under_review"
          android:layout_width="@dimen/sw_295dp /* 295dp */"
          android:layout_height="@dimen/sw_56dp /* 56dp */"
          android:enabled="false"
          android:textSize="@dimen/sw_16dp /* 16dp */"
          android:textColor="@color/color_white /* #FFFFFFFF */"
          android:gravity="center"
          android:background="@drawable/theme_dark_select_button"
          android:visibility="gone"
          android:layout_marginTop="@dimen/sw_12dp /* 12dp */"
          android:text="@string/voiceroom_text_under_review /* "Under Review" */"
          android:textAllCaps="false"
          app:layout_constraintEnd_toEndOf="parent"
          app:layout_constraintStart_toStartOf="parent"
          app:layout_constraintTop_toBottomOf="@id/tv_change_image"
          app:layout_goneMarginTop="@dimen/sw_20dp /* 20dp */" />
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
          android:textSize="@dimen/sw_12dp /* 12dp */"
          android:textColor="@color/color_white_a50 /* #80FFFFFF */"
          android:layout_marginTop="@dimen/sw_12dp /* 12dp */"
          android:text="1000000 coins / 30 Days"
          app:layout_constraintEnd_toEndOf="@id/btn_upload"
          app:layout_constraintStart_toStartOf="@id/btn_upload"
          app:layout_constraintTop_toBottomOf="@id/fl_image_container" />
      <TextView
          android:id="@id/tv_how_to_customize_title"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/sw_14dp /* 14dp */"
          android:textStyle="bold"
          android:textColor="@color/color_white_a50 /* #80FFFFFF */"
          android:layout_marginTop="@dimen/sw_22dp /* 22dp */"
          android:text="@string/voiceroom_text_how_to_customize_background /* "· How to customize a background ·" */"
          app:layout_constraintEnd_toEndOf="@id/btn_upload"
          app:layout_constraintStart_toStartOf="@id/btn_upload"
          app:layout_constraintTop_toBottomOf="@id/barrier_upload_section" />
      <androidx.constraintlayout.widget.ConstraintLayout
          android:id="@id/cl_step_1"
          android:layout_width="@dimen/sw_339dp /* 339dp */"
          android:layout_height="@dimen/sw_79dp /* 79dp */"
          android:background="@drawable/bg_voice_background"
          android:layout_marginTop="@dimen/sw_12dp /* 12dp */"
          app:layout_constraintEnd_toEndOf="parent"
          app:layout_constraintStart_toStartOf="parent"
          app:layout_constraintTop_toBottomOf="@id/tv_how_to_customize_title">
        <ImageView
            android:id="@id/iv_step_1_icon"
            android:layout_width="@dimen/sw_46dp /* 46dp */"
            android:layout_height="@dimen/sw_46dp /* 46dp */"
            android:layout_marginTop="@dimen/sw_15dp /* 15dp */"
            android:src="@mipmap/bg_voice_background_selectimage"
            android:layout_marginStart="@dimen/sw_12dp /* 12dp */"
            app:layout_constraintStart_toStartOf="parent"
            app:layout_constraintTop_toTopOf="parent" />
        <TextView
            android:id="@id/tv_step_1_title"
            android:layout_width="wrap_content"
            android:layout_height="@dimen/sw_18dp /* 18dp */"
            android:textSize="@dimen/sw_12dp /* 12dp */"
            android:textStyle="bold"
            android:textColor="@color/color_white /* #FFFFFFFF */"
            android:layout_marginTop="@dimen/sw_15dp /* 15dp */"
            android:text="@string/voiceroom_text_step_select_image /* "Select image" */"
            android:layout_marginStart="@dimen/sw_12dp /* 12dp */"
            app:layout_constraintStart_toEndOf="@id/iv_step_1_icon"
            app:layout_constraintTop_toTopOf="parent" />
        <TextView
            android:id="@id/tv_step_1_desc"
            android:layout_width="@dimen/sw_260dp /* 260dp */"
            android:layout_height="@dimen/sw_28dp /* 28dp */"
            android:textSize="@dimen/sw_10dp /* 10dp */"
            android:textColor="@color/color_white_a50 /* #80FFFFFF */"
            android:layout_marginTop="@dimen/sw_3dp /* 3dp */"
            android:layout_marginBottom="@dimen/sw_15dp /* 15dp */"
            android:text="@string/voiceroom_text_step_select_image_desc /* "Please select the background image you want to upload." */"
            app:layout_constraintBottom_toBottomOf="parent"
            app:layout_constraintStart_toStartOf="@id/tv_step_1_title"
            app:layout_constraintTop_toBottomOf="@id/tv_step_1_title" />
      </androidx.constraintlayout.widget.ConstraintLayout>
      <androidx.constraintlayout.widget.ConstraintLayout
          android:id="@id/cl_step_2"
          android:layout_width="@dimen/sw_339dp /* 339dp */"
          android:layout_height="@dimen/sw_79dp /* 79dp */"
          android:background="@drawable/bg_voice_background"
          android:layout_marginTop="@dimen/sw_8dp /* 8dp */"
          app:layout_constraintEnd_toEndOf="parent"
          app:layout_constraintStart_toStartOf="parent"
          app:layout_constraintTop_toBottomOf="@id/cl_step_1">
        <ImageView
            android:id="@id/iv_step_2_icon"
            android:layout_width="@dimen/sw_46dp /* 46dp */"
            android:layout_height="@dimen/sw_46dp /* 46dp */"
            android:layout_marginTop="@dimen/sw_15dp /* 15dp */"
            android:src="@mipmap/bg_voice_backgord_upload"
            android:layout_marginStart="@dimen/sw_12dp /* 12dp */"
            app:layout_constraintStart_toStartOf="parent"
            app:layout_constraintTop_toTopOf="parent" />
        <TextView
            android:id="@id/tv_step_2_title"
            android:layout_width="wrap_content"
            android:layout_height="@dimen/sw_18dp /* 18dp */"
            android:textSize="@dimen/sw_12dp /* 12dp */"
            android:textStyle="bold"
            android:textColor="@color/color_white /* #FFFFFFFF */"
            android:text="@string/voiceroom_text_step_upload_image /* "Upload image" */"
            android:layout_marginStart="@dimen/sw_12dp /* 12dp */"
            app:layout_constraintStart_toEndOf="@id/iv_step_2_icon"
            app:layout_constraintTop_toTopOf="@id/iv_step_2_icon" />
        <TextView
            android:id="@id/tv_step_2_desc"
            android:layout_width="@dimen/sw_260dp /* 260dp */"
            android:layout_height="@dimen/sw_28dp /* 28dp */"
            android:textSize="@dimen/sw_10dp /* 10dp */"
            android:textColor="@color/color_white_a50 /* #80FFFFFF */"
            android:layout_marginTop="@dimen/sw_3dp /* 3dp */"
            android:layout_marginBottom="@dimen/sw_15dp /* 15dp */"
            android:text="@string/voiceroom_text_step_upload_image_desc /* "After selecting, you can upload, this operation will deduct a certain amount of coins." */"
            app:layout_constraintBotto
```

### `res/layout/voiceroom_activity_voice_room.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent">
  <fragment
      android:id="@id/voice_room_background_fragment"
      android:name="com.voiceroom.ui.fragment.voiceroombackground.VoiceRoomBackgroundFragment"
      android:layout_width="match_parent"
      android:layout_height="match_parent" />
  <fragment
      android:id="@id/voice_room_fragment"
      android:name="com.voiceroom.ui.fragment.VoiceRoomTopBarFragment"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      app:layout_constraintTop_toTopOf="parent" />
  <fragment
      android:id="@id/fl_voice_room_fragment_by_mic"
      android:name="com.voiceroom.ui.fragment.VoiceRoomSeatWrapperFragment"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      app:layout_constraintTop_toBottomOf="@id/voice_room_fragment" />
  <fragment
      android:id="@id/fl_voice_room_fragment_by_chat"
      android:name="com.voiceroom.ui.fragment.chat.VoiceRoomShrinkChatMsgFragment"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      app:layout_constraintBottom_toTopOf="@id/fl_voice_room_fragment_by_bottom_bar"
      app:layout_constraintTop_toBottomOf="@id/fl_voice_room_fragment_by_mic" />
  <fragment
      android:id="@id/fl_voice_room_fragment_by_bottom_bar"
      android:name="com.voiceroom.ui.fragment.VoiceRoomBottomBarFragment"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:layout_marginBottom="4dp"
      app:layout_constraintBottom_toBottomOf="parent" />
  <fragment
      android:id="@id/voice_room_barrage_fragment"
      android:name="com.voiceroom.ui.fragment.VoiceRoomBarrageFragment"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:layout_marginTop="20dp"
      app:layout_constraintTop_toBottomOf="@id/voice_room_fragment" />
  <FrameLayout
      android:id="@id/voice_room_floating_button"
      android:layout_width="wrap_content"
      android:layout_height="0dp"
      app:layout_constraintBottom_toTopOf="@id/fl_voice_room_fragment_by_bottom_bar"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintTop_toBottomOf="@id/fl_voice_room_fragment_by_mic" />
  <fragment
      android:id="@id/fl_voice_room_fragment_by_anim"
      android:name="com.voiceroom.ui.fragment.VoiceRoomAnimFragment"
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:visibility="visible" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/voiceroom_activity_voice_room_preview.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent">
  <fragment
      android:id="@id/voice_room_background_fragment"
      android:name="com.voiceroom.ui.fragment.voiceroomPreview.VoiceRoomBackgroundPreviewFragment"
      android:layout_width="match_parent"
      android:layout_height="match_parent" />
  <fragment
      android:id="@id/voice_room_fragment"
      android:name="com.voiceroom.ui.fragment.voiceroomPreview.VoiceRoomTopBarPreviewFragment"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      app:layout_constraintTop_toTopOf="parent" />
  <fragment
      android:id="@id/fl_voice_room_fragment_by_mic"
      android:name="com.voiceroom.ui.fragment.voiceroomPreview.VoiceRoomSeatWrapperPreviewFragment"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      app:layout_constraintTop_toBottomOf="@id/voice_room_fragment" />
  <fragment
      android:id="@id/fl_voice_room_fragment_by_chat"
      android:name="com.voiceroom.ui.fragment.voiceroomPreview.VoiceRoomChatMsgWrapperPreviewFragment"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      app:layout_constraintBottom_toTopOf="@id/fl_voice_room_fragment_by_bottom_bar"
      app:layout_constraintTop_toBottomOf="@id/fl_voice_room_fragment_by_mic" />
  <fragment
      android:id="@id/fl_voice_room_fragment_by_bottom_bar"
      android:name="com.voiceroom.ui.fragment.voiceroomPreview.VoiceRoomBottomBarPreviewFragment"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:layout_marginBottom="4dp"
      app:layout_constraintBottom_toBottomOf="parent" />
  <fragment
      android:id="@id/voice_room_floating_button"
      android:name="com.voiceroom.ui.fragment.voiceroomPreview.VoiceRoomFloatingButtonPreviewFragment"
      android:layout_width="wrap_content"
      android:layout_height="0dp"
      app:layout_constraintBottom_toTopOf="@id/fl_voice_room_fragment_by_bottom_bar"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintTop_toBottomOf="@id/fl_voice_room_fragment_by_mic" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/voiceroom_fragment_voice_room_bottom_bar.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:clipChildren="false">
  <com.example.common.widget.SVGAImageView2
      android:id="@id/svga_send_gift"
      android:layout_width="50dp"
      android:layout_height="50dp"
      android:layout_marginEnd="16dp"
      app:clearsAfterDetached="true"
      app:layout_constraintBottom_toTopOf="@id/bottom_line"
      app:layout_constraintEnd_toEndOf="parent" />
  <androidx.constraintlayout.widget.ConstraintLayout
      android:id="@id/cl_apply_mic_list"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:layout_gravity="center_horizontal"
      android:visibility="gone"
      android:layout_marginStart="10dp"
      app:layout_constraintBottom_toBottomOf="@id/svga_send_gift"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="@id/svga_send_gift">
    <ImageView
        android:id="@id/iv_apply_up_mic_list"
        android:layout_width="32dp"
        android:layout_height="32dp"
        android:src="@mipmap/voiceroom_apply_up_mic_float_btn"
        app:layout_constraintBottom_toBottomOf="parent"
        app:layout_constraintEnd_toEndOf="parent" />
    <View
        android:id="@id/tv_apply_up_mic_count"
        android:layout_width="6dp"
        android:layout_height="6dp"
        android:background="@drawable/chat_unread_red_point"
        android:visibility="gone"
        android:layout_margin="2dp"
        app:layout_constraintEnd_toEndOf="@id/iv_apply_up_mic_list"
        app:layout_constraintTop_toTopOf="@id/iv_apply_up_mic_list" />
  </androidx.constraintlayout.widget.ConstraintLayout>
  <LinearLayout
      android:id="@id/ll_chat"
      android:layout_width="wrap_content"
      android:layout_height="32dp"
      android:gravity="center_vertical"
      android:orientation="horizontal"
      android:background="@drawable/voiceroom_round_translate_a10"
      android:layout_marginStart="10dp"
      app:layout_constraintBottom_toBottomOf="@id/svga_send_gift"
      app:layout_constraintStart_toEndOf="@id/cl_apply_mic_list"
      app:layout_constraintTop_toTopOf="@id/svga_send_gift">
    <TextView
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:textSize="12dp"
        android:textColor="@color/voiceroom_voice_70white /* #B2FFFFFF */"
        android:text="@string/voiceroom_text_chat /* "Chat" */"
        android:singleLine="true"
        android:layout_weight="1"
        android:layout_marginStart="10dp" />
    <ImageView
        android:id="@id/iv_chat_emoji"
        android:layout_width="32dp"
        android:layout_height="match_parent"
        android:src="@mipmap/icon_emoticons"
        android:scaleType="centerInside"
        android:layout_marginStart="10dp" />
  </LinearLayout>
  <ImageView
      android:id="@id/iv_microphone"
      android:layout_width="32dp"
      android:layout_height="32dp"
      android:visibility="gone"
      android:layout_marginTop="4dp"
      android:src="@drawable/voiceroom_bg_selector_bottom_bar_mic"
      android:scaleType="centerCrop"
      android:layout_marginStart="10dp"
      app:layout_constraintBottom_toBottomOf="@id/svga_send_gift"
      app:layout_constraintStart_toEndOf="@id/ll_chat"
      app:layout_constraintTop_toTopOf="@id/svga_send_gift" />
  <ImageView
      android:id="@id/iv_p2p_chat_msg"
      android:layout_width="32dp"
      android:layout_height="32dp"
      android:background="@null"
      android:src="@mipmap/voiceroom_icon_voice_room_bottom_bar_msg"
      android:scaleType="fitXY"
      android:layout_marginStart="10dp"
      app:layout_constraintBottom_toBottomOf="@id/svga_send_gift"
      app:layout_constraintStart_toEndOf="@id/iv_microphone"
      app:layout_constraintTop_toTopOf="@id/svga_send_gift" />
  <View
      android:id="@id/v_voice_room_bottom_bar_msg_unread"
      android:layout_width="4dp"
      android:layout_height="4dp"
      android:background="@drawable/voiceroom_bg_civ_ff4646"
      android:visibility="gone"
      android:layout_margin="6dp"
      app:layout_constraintEnd_toEndOf="@id/iv_p2p_chat_msg"
      app:layout_constraintTop_toTopOf="@id/iv_p2p_chat_msg" />
  <ImageView
      android:id="@id/iv_func"
      android:layout_width="32dp"
      android:layout_height="32dp"
      android:src="@mipmap/icon_room_bottom_bar_system"
      android:layout_marginStart="10dp"
      app:layout_constraintBottom_toBottomOf="@id/svga_send_gift"
      app:layout_constraintStart_toEndOf="@id/iv_p2p_chat_msg"
      app:layout_constraintTop_toTopOf="@id/svga_send_gift" />
  <com.example.common.widget.NavigationBarHeightView
      android:id="@id/bottom_line"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      app:layout_constraintBottom_toBottomOf="parent" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/voiceroom_fragment_voice_room_bottom_bar_preview.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:clipChildren="false">
  <com.example.common.widget.SVGAImageView2
      android:id="@id/svga_send_gift"
      android:layout_width="50dp"
      android:layout_height="50dp"
      android:layout_marginEnd="16dp"
      app:clearsAfterDetached="true"
      app:layout_constraintBottom_toTopOf="@id/bottom_line"
      app:layout_constraintEnd_toEndOf="parent" />
  <ImageView
      android:id="@id/cl_apply_mic_list"
      android:layout_width="32dp"
      android:layout_height="32dp"
      android:visibility="gone"
      android:src="@mipmap/voiceroom_apply_up_mic_float_btn"
      android:layout_marginStart="10dp"
      app:layout_constraintBottom_toBottomOf="@id/svga_send_gift"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="@id/svga_send_gift" />
  <LinearLayout
      android:id="@id/ll_chat"
      android:layout_width="wrap_content"
      android:layout_height="32dp"
      android:gravity="center_vertical"
      android:orientation="horizontal"
      android:background="@drawable/voiceroom_round_translate_a10"
      android:layout_marginStart="10dp"
      app:layout_constraintBottom_toBottomOf="@id/svga_send_gift"
      app:layout_constraintStart_toEndOf="@id/cl_apply_mic_list"
      app:layout_constraintTop_toTopOf="@id/svga_send_gift">
    <TextView
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:textSize="12dp"
        android:textColor="@color/voiceroom_voice_70white /* #B2FFFFFF */"
        android:text="@string/voiceroom_text_chat /* "Chat" */"
        android:singleLine="true"
        android:layout_weight="1"
        android:layout_marginStart="10dp" />
    <ImageView
        android:id="@id/iv_chat_emoji"
        android:layout_width="32dp"
        android:layout_height="match_parent"
        android:src="@mipmap/icon_emoticons"
        android:scaleType="centerInside"
        android:layout_marginStart="10dp" />
  </LinearLayout>
  <ImageView
      android:id="@id/iv_p2p_chat_msg"
      android:layout_width="32dp"
      android:layout_height="32dp"
      android:background="@null"
      android:src="@mipmap/voiceroom_icon_voice_room_bottom_bar_msg"
      android:scaleType="fitXY"
      android:layout_marginStart="10dp"
      app:layout_constraintBottom_toBottomOf="@id/svga_send_gift"
      app:layout_constraintStart_toEndOf="@id/ll_chat"
      app:layout_constraintTop_toTopOf="@id/svga_send_gift" />
  <ImageView
      android:id="@id/iv_func"
      android:layout_width="32dp"
      android:layout_height="32dp"
      android:src="@mipmap/icon_room_bottom_bar_system"
      android:layout_marginStart="10dp"
      app:layout_constraintBottom_toBottomOf="@id/svga_send_gift"
      app:layout_constraintStart_toEndOf="@id/iv_p2p_chat_msg"
      app:layout_constraintTop_toTopOf="@id/svga_send_gift" />
  <com.example.common.widget.NavigationBarHeightView
      android:id="@id/bottom_line"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      app:layout_constraintBottom_toBottomOf="parent" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/voiceroom_fragment_voice_room_chat.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent">
  <net.lucode.hackware.magicindicator.MagicIndicator
      android:id="@id/voice_room_mi_voice_room_chat"
      android:layout_width="match_parent"
      android:layout_height="30dp"
      android:layout_marginStart="6dp"
      app:layout_constraintTop_toTopOf="parent" />
  <androidx.recyclerview.widget.RecyclerView
      android:id="@id/voice_room_rv_voice_room_chat"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      android:overScrollMode="never"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintTop_toBottomOf="@id/voice_room_mi_voice_room_chat" />
  <Button
      android:id="@id/voice_room_btn_voice_room_chat_has_more"
      android:layout_width="wrap_content"
      android:layout_height="24dp"
      android:textSize="12dp"
      android:textColor="@color/color_white /* #FFFFFFFF */"
      android:background="@drawable/voiceroom_bg_voice_room_chat_has_more"
      android:paddingLeft="8dp"
      android:paddingRight="8dp"
      android:visibility="gone"
      android:text="@string/text_voice_room_chat_has_more /* "You have a new message" */"
      android:drawablePadding="4dp"
      android:textAllCaps="false"
      android:drawableEnd="@mipmap/voiceroom_icon_voice_room_chat_has_more"
      android:paddingHorizontal="8dp"
      app:layout_constraintBottom_toBottomOf="@id/voice_room_rv_voice_room_chat"
      app:layout_constraintStart_toStartOf="@id/voice_room_rv_voice_room_chat" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/voiceroom_fragment_voice_room_chat_preview.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical">
  <net.lucode.hackware.magicindicator.MagicIndicator
      android:id="@id/voice_room_mi_voice_room_chat"
      android:layout_width="match_parent"
      android:layout_height="30dp"
      android:layout_marginStart="6dp" />
</LinearLayout>
```

### `res/layout/voiceroom_fragment_voice_room_mic_fragment.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="match_parent">
  <com.voiceroom.widgets.MicRecyclerView
      android:id="@id/rv_voice_room_mic"
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:overScrollMode="never"
      android:layoutDirection="0" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/voiceroom_fragment_voice_room_mic_fragment_preview.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="match_parent">
  <com.voiceroom.widgets.MicRecyclerView
      android:id="@id/rv_voice_room_mic"
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:overScrollMode="never"
      android:layoutDirection="0" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/voiceroom_fragment_voice_room_top_bar.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent">
  <com.example.common.widget.StatusBarView
      android:id="@id/sbv_top_space"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      app:layout_constraintTop_toTopOf="parent" />
  <LinearLayout
      android:id="@id/ctl_user_info"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:gravity="center_vertical"
      android:orientation="horizontal"
      android:background="@drawable/voiceroom_room_top_cover_bg"
      android:paddingTop="@dimen/sw_4dp /* 4dp */"
      android:paddingBottom="@dimen/sw_4dp /* 4dp */"
      android:paddingStart="@dimen/sw_10dp /* 10dp */"
      android:paddingEnd="@dimen/sw_10dp /* 10dp */"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/sbv_top_space">
    <com.example.common.widget.RoundImageView
        android:id="@id/iv_user_avatar"
        android:layout_width="@dimen/sw_40dp /* 40dp */"
        android:layout_height="@dimen/sw_52dp /* 52dp */"
        android:background="@drawable/bg_white_r4"
        android:scaleType="centerCrop"
        app:round_image_radius="@dimen/sw_4dp /* 4dp */" />
    <LinearLayout
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:gravity="center_vertical"
        android:orientation="vertical"
        android:layout_marginStart="@dimen/sw_8dp /* 8dp */">
      <com.example.common.widget.MarqueeTextView
          android:id="@id/tv_nickname"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/sw_16dp /* 16dp */"
          android:textStyle="bold"
          android:textColor="@color/color_white /* #FFFFFFFF */"
          android:maxWidth="@dimen/sw_72dp /* 72dp */"
          android:includeFontPadding="false" />
      <com.example.common.widget.MarqueeTextView
          android:id="@id/tv_user_id"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/sw_12dp /* 12dp */"
          android:textColor="@color/color_50white /* #80FFFFFF */"
          android:layout_marginTop="@dimen/sw_4dp /* 4dp */"
          android:includeFontPadding="false" />
    </LinearLayout>
    <ProgressBar
        android:id="@id/iv_follow"
        android:layout_width="@dimen/sw_28dp /* 28dp */"
        android:layout_height="@dimen/sw_28dp /* 28dp */"
        android:visibility="gone"
        android:src="@mipmap/voiceroom_follow_user"
        android:layout_marginStart="@dimen/sw_8dp /* 8dp */" />
  </LinearLayout>
  <ImageView
      android:id="@id/iv_exit_room"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:padding="@dimen/sw_10dp /* 10dp */"
      android:src="@mipmap/voiceroom_topbar_exit"
      app:layout_constraintBottom_toBottomOf="@id/ctl_user_info"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintTop_toTopOf="@id/ctl_user_info" />
  <ImageView
      android:id="@id/iv_share_room"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:padding="@dimen/sw_10dp /* 10dp */"
      android:src="@mipmap/voiceroom_icon_voice_room_bottom_share_room"
      app:layout_constraintBottom_toBottomOf="@id/iv_exit_room"
      app:layout_constraintEnd_toStartOf="@id/iv_exit_room"
      app:layout_constraintTop_toTopOf="@id/iv_exit_room" />
  <TextView
      android:id="@id/iv_room_notice"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/sw_12dp /* 12dp */"
      android:textColor="@color/color_white /* #FFFFFFFF */"
      android:background="@drawable/voiceroom_bg_top_bar_ranking"
      android:paddingLeft="@dimen/sw_8dp /* 8dp */"
      android:paddingTop="@dimen/sw_4dp /* 4dp */"
      android:paddingRight="@dimen/sw_8dp /* 8dp */"
      android:paddingBottom="@dimen/sw_4dp /* 4dp */"
      android:visibility="gone"
      android:text="@string/voiceroom_text_notice /* "Announcement" */"
      android:drawablePadding="@dimen/sw_4dp /* 4dp */"
      android:drawableStart="@mipmap/voiceroom_topbar_notice"
      android:layout_marginStart="@dimen/sw_8dp /* 8dp */"
      android:paddingHorizontal="@dimen/sw_8dp /* 8dp */"
      android:paddingVertical="@dimen/sw_4dp /* 4dp */"
      app:layout_constraintBottom_toBottomOf="@id/fl_ranking"
      app:layout_constraintStart_toEndOf="@id/fl_ranking"
      app:layout_constraintTop_toTopOf="@id/fl_ranking" />
  <FrameLayout
      android:id="@id/fl_ranking"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:layout_marginTop="@dimen/sw_10dp /* 10dp */"
      android:layout_marginStart="@dimen/sw_10dp /* 10dp */"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/ctl_user_info" />
  <LinearLayout
      android:id="@id/tv_music_play_status_lin"
      android:layout_width="wrap_content"
      android:layout_height="@dimen/sw_24dp /* 24dp */"
      android:gravity="center_vertical"
      android:orientation="horizontal"
      android:background="@drawable/bg_play_music"
      android:paddingStart="@dimen/sw_10dp /* 10dp */"
      android:paddingEnd="@dimen/sw_15dp /* 15dp */"
      android:layout_marginStart="@dimen/sw_10dp /* 10dp */"
      app:layout_constraintBottom_toBottomOf="@id/fl_ranking"
      app:layout_constraintStart_toEndOf="@id/fl_ranking"
      app:layout_constraintTop_toTopOf="@id/fl_ranking">
    <com.example.common.widget.SVGAImageView2
        android:id="@id/musicSvga"
        android:layout_width="@dimen/sw_16dp /* 16dp */"
        android:layout_height="@dimen/sw_16dp /* 16dp */"
        android:src="@mipmap/voiceroom_top_bar_music_ic" />
    <TextView
        android:id="@id/tv_music_play_status"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textSize="@dimen/sw_12dp /* 12dp */"
        android:textColor="@color/color_white /* #FFFFFFFF */"
        android:gravity="center"
        android:text="@string/voiceroom_text_play_music /* "Music" */"
        android:layout_marginStart="@dimen/sw_3dp /* 3dp */" />
  </LinearLayout>
  <LinearLayout
      android:id="@id/view_member"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:gravity="center_vertical"
      android:orientation="horizontal"
      android:background="@drawable/voiceroom_bg_top_bar_ranking"
      android:paddingStart="@dimen/sw_10dp /* 10dp */"
      android:paddingEnd="@dimen/sw_5dp /* 5dp */"
      android:layout_marginEnd="@dimen/sw_10dp /* 10dp */"
      app:layout_constraintBottom_toBottomOf="@id/fl_ranking"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintTop_toTopOf="@id/fl_ranking">
    <TextView
        android:id="@id/tv_online_count"
        android:layout_width="wrap_content"
        android:layout_height="@dimen/sw_24dp /* 24dp */"
        android:textSize="@dimen/sw_9dp /* 9dp */"
        android:textStyle="bold"
        android:textColor="@color/color_white /* #FFFFFFFF */"
        android:gravity="center"
        android:minWidth="@dimen/sw_20dp /* 20dp */"
        android:drawablePadding="@dimen/sw_5dp /* 5dp */"
        android:drawableStart="@mipmap/voiceroom_online_count"
        android:layout_marginEnd="@dimen/sw_10dp /* 10dp */" />
    <androidx.recyclerview.widget.RecyclerView
        android:id="@id/rv_online_member"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:overScrollMode="never" />
  </LinearLayout>
  <View
      android:id="@id/on_click_member"
      android:layout_width="0dp"
      android:layout_height="0dp"
      app:layout_constraintBottom_toBottomOf="@id/view_member"
      app:layout_constraintEnd_toEndOf="@id/view_member"
      app:layout_constraintStart_toStartOf="@id/view_member"
      app:layout_constraintTop_toTopOf="@id/view_member" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/voiceroom_fragment_voice_room_top_bar_perview.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent">
  <com.example.common.widget.StatusBarView
      android:id="@id/sbv_top_space"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      app:layout_constraintTop_toTopOf="parent" />
  <LinearLayout
      android:id="@id/ctl_user_info"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:gravity="center_vertical"
      android:orientation="horizontal"
      android:background="@drawable/voiceroom_room_top_cover_bg"
      android:paddingTop="@dimen/sw_4dp /* 4dp */"
      android:paddingBottom="@dimen/sw_4dp /* 4dp */"
      android:paddingStart="@dimen/sw_10dp /* 10dp */"
      android:paddingEnd="@dimen/sw_10dp /* 10dp */"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/sbv_top_space">
    <com.example.common.widget.RoundImageView
        android:id="@id/iv_user_avatar"
        android:layout_width="@dimen/sw_40dp /* 40dp */"
        android:layout_height="@dimen/sw_52dp /* 52dp */"
        android:background="@color/color_white /* #FFFFFFFF */"
        android:src="@mipmap/icon_default_circular"
        app:round_image_fill_width="true"
        app:round_image_radius="@dimen/sw_4dp /* 4dp */" />
    <LinearLayout
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:gravity="center_vertical"
        android:orientation="vertical"
        android:layout_marginStart="@dimen/sw_8dp /* 8dp */">
      <com.example.common.widget.MarqueeTextView
          android:id="@id/tv_nickname"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/sw_16dp /* 16dp */"
          android:textStyle="bold"
          android:textColor="@color/color_white /* #FFFFFFFF */"
          android:maxWidth="@dimen/sw_72dp /* 72dp */"
          android:text="Room Name"
          android:includeFontPadding="false" />
      <com.example.common.widget.MarqueeTextView
          android:id="@id/tv_user_id"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/sw_12dp /* 12dp */"
          android:textColor="@color/color_50white /* #80FFFFFF */"
          android:layout_marginTop="@dimen/sw_4dp /* 4dp */"
          android:includeFontPadding="false" />
    </LinearLayout>
  </LinearLayout>
  <ImageView
      android:id="@id/iv_exit_room"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:padding="@dimen/sw_10dp /* 10dp */"
      android:src="@mipmap/voiceroom_topbar_exit"
      app:layout_constraintBottom_toBottomOf="@id/ctl_user_info"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintTop_toTopOf="@id/ctl_user_info" />
  <ImageView
      android:id="@id/iv_share_room"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:padding="@dimen/sw_10dp /* 10dp */"
      android:src="@mipmap/voiceroom_icon_voice_room_bottom_share_room"
      app:layout_constraintBottom_toBottomOf="@id/iv_exit_room"
      app:layout_constraintEnd_toStartOf="@id/iv_exit_room"
      app:layout_constraintTop_toTopOf="@id/iv_exit_room" />
  <LinearLayout
      android:id="@id/fl_ranking"
      android:layout_width="wrap_content"
      android:layout_height="@dimen/sw_24dp /* 24dp */"
      android:gravity="center"
      android:background="@drawable/voiceroom_top_bar_ranking_bg"
      android:layout_marginTop="@dimen/sw_10dp /* 10dp */"
      android:paddingStart="@dimen/sw_12dp /* 12dp */"
      android:paddingEnd="@dimen/sw_12dp /* 12dp */"
      android:layout_marginStart="@dimen/sw_10dp /* 10dp */"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/ctl_user_info">
    <ImageView
        android:id="@id/iv_ranking_list"
        android:layout_width="@dimen/sw_12dp /* 12dp */"
        android:layout_height="@dimen/sw_16dp /* 16dp */"
        android:src="@mipmap/voiceroom_rank" />
    <TextView
        android:id="@id/banner_ranking"
        android:layout_width="@dimen/sw_50dp /* 50dp */"
        android:layout_height="@dimen/sw_24dp /* 24dp */"
        android:textSize="@dimen/sw_12dp /* 12dp */"
        android:textStyle="bold"
        android:textColor="@color/color_white /* #FFFFFFFF */"
        android:gravity="center"
        android:text="999.9k"
        android:singleLine="true"
        android:layout_marginStart="@dimen/sw_6dp /* 6dp */" />
  </LinearLayout>
  <LinearLayout
      android:id="@id/tv_music_play_status_lin"
      android:layout_width="wrap_content"
      android:layout_height="@dimen/sw_24dp /* 24dp */"
      android:gravity="center_vertical"
      android:orientation="horizontal"
      android:background="@drawable/bg_play_music"
      android:paddingStart="@dimen/sw_10dp /* 10dp */"
      android:paddingEnd="@dimen/sw_15dp /* 15dp */"
      android:layout_marginStart="@dimen/sw_10dp /* 10dp */"
      app:layout_constraintBottom_toBottomOf="@id/fl_ranking"
      app:layout_constraintStart_toEndOf="@id/fl_ranking"
      app:layout_constraintTop_toTopOf="@id/fl_ranking">
    <ImageView
        android:id="@id/musicSvga"
        android:layout_width="@dimen/sw_16dp /* 16dp */"
        android:layout_height="@dimen/sw_16dp /* 16dp */"
        android:src="@mipmap/voiceroom_top_bar_music_ic" />
    <TextView
        android:id="@id/tv_music_play_status"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textSize="@dimen/sw_12dp /* 12dp */"
        android:textColor="@color/color_white /* #FFFFFFFF */"
        android:gravity="center"
        android:text="@string/voiceroom_text_play_music /* "Music" */"
        android:layout_marginStart="@dimen/sw_3dp /* 3dp */" />
  </LinearLayout>
  <LinearLayout
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:gravity="center_vertical"
      android:orientation="horizontal"
      android:background="@drawable/voiceroom_bg_top_bar_ranking"
      android:paddingStart="@dimen/sw_10dp /* 10dp */"
      android:paddingEnd="@dimen/sw_5dp /* 5dp */"
      android:layout_marginEnd="@dimen/sw_10dp /* 10dp */"
      app:layout_constraintBottom_toBottomOf="@id/fl_ranking"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintTop_toTopOf="@id/fl_ranking">
    <TextView
        android:id="@id/tv_online_count"
        android:layout_width="wrap_content"
        android:layout_height="@dimen/sw_24dp /* 24dp */"
        android:textSize="@dimen/sw_9dp /* 9dp */"
        android:textStyle="bold"
        android:textColor="@color/color_white /* #FFFFFFFF */"
        android:gravity="center"
        android:minWidth="@dimen/sw_20dp /* 20dp */"
        android:text="999"
        android:drawablePadding="@dimen/sw_5dp /* 5dp */"
        android:drawableStart="@mipmap/voiceroom_online_count"
        android:layout_marginEnd="@dimen/sw_10dp /* 10dp */" />
    <ImageView
        android:id="@id/user_avatar"
        android:layout_width="@dimen/sw_20dp /* 20dp */"
        android:layout_height="@dimen/sw_20dp /* 20dp */"
        android:foreground="@drawable/voiceroom_bg_online_member_white_ring"
        android:src="@mipmap/icon_default_circular"
        app:layout_constraintBottom_toBottomOf="parent"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toTopOf="parent" />
    <ImageView
        android:layout_width="@dimen/sw_20dp /* 20dp */"
        android:layout_height="@dimen/sw_20dp /* 20dp */"
        android:foreground="@drawable/voiceroom_bg_online_member_white_ring"
        android:src="@mipmap/icon_default_circular"
        android:layout_marginStart="@dimen/_sw_3dp /* -3dp */"
        app:layout_constraintBottom_toBottomOf="parent"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toTopOf="parent" />
    <ImageView
        android:layout_width="@dimen/sw_20dp /* 20dp */"
        android:layout_height="@dimen/sw_20dp /* 20dp */"
        android:foreground="@drawable/voiceroom_bg_online_member_white_ring"
        android:src="@mipmap/icon_default_circular"
        android:layout_marginStart="@dimen/_sw_3dp /* -3dp */"
        app:layout_constraintBottom_toBottomOf="parent"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toTopOf="parent" />
  </LinearLayout>
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/item_voice_room_card_medals.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="@dimen/sw_38dp /* 38dp */"
    android:layout_height="@dimen/sw_38dp /* 38dp */">
  <ImageView
      android:layout_width="@dimen/sw_30dp /* 30dp */"
      android:layout_height="@dimen/sw_36dp /* 36dp */"
      android:background="@mipmap/icon_card_medals_icon"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent" />
  <ImageView
      android:id="@id/iv_card_medals_icon"
      android:layout_width="30dp"
      android:layout_height="30dp"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/item_voice_room_medals.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:layout_marginBottom="@dimen/sw_12dp /* 12dp */"
    android:layout_marginStart="@dimen/sw_8dp /* 8dp */"
    android:layout_marginEnd="@dimen/sw_8dp /* 8dp */">
  <View
      android:layout_width="match_parent"
      android:layout_height="0dp"
      android:background="@mipmap/bg_voice_room_item_medals"
      app:layout_constraintDimensionRatio="125:165"
      app:layout_constraintTop_toTopOf="parent" />
  <ImageView
      android:id="@id/iv_voice_room_item_medals"
      android:layout_width="@dimen/sw_81dp /* 81dp */"
      android:layout_height="@dimen/sw_81dp /* 81dp */"
      android:layout_marginTop="@dimen/sw_36dp /* 36dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.example.common.widget.MarqueeTextView
      android:id="@id/tv_voice_room_item_medals_name"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/sw_12dp /* 12dp */"
      android:textStyle="bold"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:paddingLeft="@dimen/sw_14dp /* 14dp */"
      android:paddingRight="@dimen/sw_14dp /* 14dp */"
      android:layout_marginTop="@dimen/sw_4dp /* 4dp */"
      android:paddingHorizontal="@dimen/sw_14dp /* 14dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/iv_voice_room_item_medals" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/view_sr_four_video_mic_seat_layout.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent">
  <androidx.recyclerview.widget.RecyclerView
      android:id="@id/rvFourVideoMicSeat"
      android:layout_width="0dp"
      android:layout_height="0dp"
      android:clipChildren="false"
      android:clipToPadding="false"
      android:overScrollMode="never"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/voiceroom_fragment_mic_seat_wrapper.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<FrameLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="wrap_content">
  <FrameLayout
      android:id="@id/fragment_wrapper"
      android:layout_width="match_parent"
      android:layout_height="wrap_content" />
</FrameLayout>
```

### `res/layout/voiceroom_fragment_mic_seat_wrapper_preview.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<FrameLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="wrap_content">
  <FrameLayout
      android:id="@id/fragment_wrapper"
      android:layout_width="match_parent"
      android:layout_height="wrap_content" />
</FrameLayout>
```

### `res/layout/voiceroom_fragment_pk_mic_seat.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<FrameLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="wrap_content">
  <com.voiceroom.widgets.MicRecyclerView
      android:id="@id/rv_mic"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:overScrollMode="never"
      android:layoutDirection="0" />
</FrameLayout>
```

### `res/layout/voiceroom_item_baishun_mic_seat.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:layoutDirection="3">
  <com.voiceroom.widgets.VoiceRoomBaseMicAvatar
      android:id="@id/vr_voice_room_item_mic_avatar"
      android:layout_width="60dp"
      android:layout_height="60dp"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <TextView
      android:id="@id/tv_game_invite"
      android:layout_width="40dp"
      android:layout_height="14dp"
      android:textSize="10dp"
      android:textStyle="bold"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:gravity="center"
      android:background="@drawable/bg_game_mic_invite"
      android:visibility="gone"
      android:text="@string/text_invite /* "Invite" */"
      app:layout_constraintEnd_toEndOf="@id/vr_voice_room_item_mic_avatar"
      app:layout_constraintStart_toStartOf="@id/vr_voice_room_item_mic_avatar"
      app:layout_constraintTop_toBottomOf="@id/vr_voice_room_item_mic_avatar" />
  <com.voiceroom.widgets.emojigame.SendEmojiGameView
      android:id="@id/iv_user_emoji"
      android:layout_width="0dp"
      android:layout_height="0dp"
      app:layout_constraintBottom_toBottomOf="@id/vr_voice_room_item_mic_avatar"
      app:layout_constraintEnd_toEndOf="@id/vr_voice_room_item_mic_avatar"
      app:layout_constraintStart_toStartOf="@id/vr_voice_room_item_mic_avatar"
      app:layout_constraintTop_toTopOf="@id/vr_voice_room_item_mic_avatar" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/voiceroom_item_baloot_mic_seat.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:layoutDirection="3">
  <com.voiceroom.widgets.VoiceRoomBaseMicAvatar
      android:id="@id/vr_voice_room_item_mic_avatar"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <TextView
      android:id="@id/tv_game_invite"
      android:layout_width="0dp"
      android:layout_height="14dp"
      android:textSize="10dp"
      android:textStyle="bold"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:gravity="center"
      android:background="@drawable/bg_game_mic_invite"
      android:visibility="gone"
      android:text="@string/text_invite /* "Invite" */"
      app:layout_constraintEnd_toEndOf="@id/vr_voice_room_item_mic_avatar"
      app:layout_constraintStart_toStartOf="@id/vr_voice_room_item_mic_avatar"
      app:layout_constraintTop_toBottomOf="@id/vr_voice_room_item_mic_avatar"
      app:layout_constraintWidth_percent="@dimen/voiceroom_avatar_head_percent" />
  <com.voiceroom.widgets.emojigame.SendEmojiGameView
      android:id="@id/iv_user_emoji"
      android:layout_width="0dp"
      android:layout_height="0dp"
      app:layout_constraintBottom_toBottomOf="@id/vr_voice_room_item_mic_avatar"
      app:layout_constraintEnd_toEndOf="@id/vr_voice_room_item_mic_avatar"
      app:layout_constraintStart_toStartOf="@id/vr_voice_room_item_mic_avatar"
      app:layout_constraintTop_toTopOf="@id/vr_voice_room_item_mic_avatar" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/voiceroom_item_pk_mic_seat.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:layoutDirection="3">
  <com.voiceroom.widgets.VoiceRoomBaseMicAvatar
      android:id="@id/vr_voice_room_item_mic_avatar"
      android:layout_width="@dimen/sw_60dp /* 60dp */"
      android:layout_height="@dimen/sw_60dp /* 60dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.voiceroom.widgets.emojigame.SendEmojiGameView
      android:id="@id/iv_user_emoji"
      android:layout_width="0dp"
      android:layout_height="0dp"
      app:layout_constraintBottom_toBottomOf="@id/vr_voice_room_item_mic_avatar"
      app:layout_constraintEnd_toEndOf="@id/vr_voice_room_item_mic_avatar"
      app:layout_constraintStart_toStartOf="@id/vr_voice_room_item_mic_avatar"
      app:layout_constraintTop_toTopOf="@id/vr_voice_room_item_mic_avatar" />
  <TextView
      android:id="@id/tv_host_tag"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/sw_7dp /* 7dp */"
      android:textColor="@color/color_white /* #FFFFFFFF */"
      android:gravity="center"
      android:background="@drawable/voiceroom_bg_round_confirm_select_mic"
      android:paddingLeft="@dimen/sw_6dp /* 6dp */"
      android:paddingTop="@dimen/sw_2dp /* 2dp */"
      android:paddingRight="@dimen/sw_6dp /* 6dp */"
      android:paddingBottom="@dimen/sw_2dp /* 2dp */"
      android:text="@string/voiceroom_text_host /* "host" */"
      android:paddingHorizontal="@dimen/sw_6dp /* 6dp */"
      android:paddingVertical="@dimen/sw_2dp /* 2dp */"
      app:layout_constraintEnd_toEndOf="@id/vr_voice_room_item_mic_avatar"
      app:layout_constraintStart_toStartOf="@id/vr_voice_room_item_mic_avatar"
      app:layout_constraintTop_toBottomOf="@id/vr_voice_room_item_mic_avatar" />
  <com.example.common.widget.GradientMarqueeTextView
      android:id="@id/tv_voice_room_item_mic_nickname"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/sw_9dp /* 9dp */"
      android:textStyle="bold"
      android:textColor="@color/color_white /* #FFFFFFFF */"
      android:layout_gravity="center_vertical"
      android:layout_marginTop="@dimen/sw_3dp /* 3dp */"
      android:maxWidth="@dimen/sw_70dp /* 70dp */"
      app:layout_constraintEnd_toEndOf="@id/vr_voice_room_item_mic_avatar"
      app:layout_constraintStart_toStartOf="@id/vr_voice_room_item_mic_avatar"
      app:layout_constraintTop_toBottomOf="@id/tv_host_tag" />
  <TextView
      android:id="@id/tv_mic_position"
      android:layout_width="wrap_content"
      android:layout_height="16dp"
      android:textSize="9dp"
      android:textColor="@color/color_white /* #FFFFFFFF */"
      android:gravity="center"
      android:background="@drawable/voiceroom_bg_item_mic_position"
      android:minWidth="16dp"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/tv_voice_room_item_mic_nickname" />
  <LinearLayout
      android:id="@id/ll_voice_room_item_mic_charm"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:orientation="horizontal"
      android:background="@drawable/voiceroom_bg_mic_charm_num"
      android:paddingLeft="6dp"
      android:paddingTop="2dp"
      android:paddingRight="6dp"
      android:paddingBottom="2dp"
      android:paddingHorizontal="6dp"
      android:paddingVertical="2dp"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/tv_mic_position">
    <ImageView
        android:id="@id/iv_voice_room_item_mic_charm"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_gravity="center_vertical"
        android:src="@mipmap/icon_mic_charm_count" />
    <TextView
        android:id="@id/tv_voice_room_item_mic_weight"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textSize="10dp"
        android:textStyle="bold"
        android:textColor="@color/color_white /* #FFFFFFFF */"
        android:layout_gravity="center_vertical"
        android:layout_marginStart="4dp" />
  </LinearLayout>
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/voiceroom_item_sud_mic_seat.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="wrap_content"
    android:layout_height="75dp"
    android:layoutDirection="3">
  <com.voiceroom.widgets.VoiceRoomBaseMicAvatar
      android:id="@id/vr_voice_room_item_mic_avatar"
      android:layout_width="60dp"
      android:layout_height="60dp"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <TextView
      android:id="@id/tv_game_invite"
      android:layout_width="40dp"
      android:layout_height="14dp"
      android:textSize="10dp"
      android:textStyle="bold"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:gravity="center"
      android:background="@drawable/bg_game_mic_invite"
      android:visibility="gone"
      android:text="@string/text_invite /* "Invite" */"
      app:layout_constraintEnd_toEndOf="@id/vr_voice_room_item_mic_avatar"
      app:layout_constraintStart_toStartOf="@id/vr_voice_room_item_mic_avatar"
      app:layout_constraintTop_toBottomOf="@id/vr_voice_room_item_mic_avatar" />
  <com.voiceroom.widgets.emojigame.SendEmojiGameView
      android:id="@id/iv_user_emoji"
      android:layout_width="0dp"
      android:layout_height="0dp"
      app:layout_constraintBottom_toBottomOf="@id/vr_voice_room_item_mic_avatar"
      app:layout_constraintEnd_toEndOf="@id/vr_voice_room_item_mic_avatar"
      app:layout_constraintStart_toStartOf="@id/vr_voice_room_item_mic_avatar"
      app:layout_constraintTop_toTopOf="@id/vr_voice_room_item_mic_avatar" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/voiceroom_item_voice_room_for_base.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<FrameLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:clipChildren="false"
    android:clipToPadding="false"
    android:paddingStart="16dp" />
```

### `res/layout/voiceroom_item_voice_room_for_base_twenty.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<FrameLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:clipChildren="false"
    android:clipToPadding="false" />
```

### `res/layout/voiceroom_item_voice_room_members.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:paddingBottom="16dp">
  <View
      android:id="@id/line"
      android:layout_width="0dp"
      android:layout_height="1dp"
      android:background="@color/voiceroom_white_10 /* #1AFFFFFF */"
      android:layout_marginEnd="16dp"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="@id/tv_nickname"
      app:layout_constraintTop_toTopOf="parent" />
  <ImageView
      android:id="@id/iv_avatar"
      android:layout_width="59dp"
      android:layout_height="59dp"
      android:layout_marginTop="20dp"
      android:layout_marginStart="16dp"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.example.common.widget.GradientMarqueeTextView
      android:id="@id/tv_nickname"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="14dp"
      android:textColor="@color/color_white /* #FFFFFFFF */"
      android:maxWidth="95dp"
      android:layout_marginStart="16dp"
      app:layout_constraintBottom_toTopOf="@id/tv_user_id"
      app:layout_constraintStart_toEndOf="@id/iv_avatar"
      app:layout_constraintTop_toTopOf="@id/iv_avatar" />
  <ImageView
      android:id="@id/iv_sex"
      android:layout_width="17dp"
      android:layout_height="17dp"
      android:src="@drawable/voiceroom_bg_selector_civ_sex"
      android:layout_marginStart="4dp"
      app:layout_constraintBottom_toBottomOf="@id/tv_nickname"
      app:layout_constraintStart_toEndOf="@id/tv_nickname"
      app:layout_constraintTop_toTopOf="@id/tv_nickname" />
  <ImageView
      android:id="@id/iv_role"
      android:layout_width="17dp"
      android:layout_height="17dp"
      android:layout_marginStart="4dp"
      app:layout_constraintBottom_toBottomOf="@id/tv_nickname"
      app:layout_constraintStart_toEndOf="@id/iv_sex"
      app:layout_constraintTop_toTopOf="@id/tv_nickname" />
  <ImageView
      android:id="@id/iv_agent"
      style="@style/view_guild_name_icon"
      android:layout_marginStart="@dimen/sw_8dp /* 8dp */"
      app:layout_constraintBottom_toBottomOf="@id/tv_nickname"
      app:layout_constraintStart_toEndOf="@id/iv_role"
      app:layout_constraintTop_toTopOf="@id/tv_nickname" />
  <com.example.common.widget.MarqueeTextView
      android:id="@id/tv_agent"
      style="@style/view_guild_name_text"
      android:text="公会名字"
      app:layout_constraintBottom_toBottomOf="@id/iv_agent"
      app:layout_constraintRight_toRightOf="@id/iv_agent"
      app:layout_constraintTop_toTopOf="@id/iv_agent"
      app:textBold="true" />
  <com.example.common.widget.UserIdView
      android:id="@id/tv_user_id"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      app:gradient_cute_with="24dp"
      app:gradient_item_padding="4dp"
      app:gradient_text_size="14dp"
      app:layout_constraintBottom_toTopOf="@id/medal_view_level"
      app:layout_constraintStart_toStartOf="@id/tv_nickname"
      app:layout_constraintTop_toBottomOf="@id/tv_nickname" />
  <com.example.common.widget.VoiceRoomUserMedalView
      android:id="@id/medal_view_level"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:layout_marginTop="4dp"
      android:layout_marginEnd="36dp"
      app:layout_constraintBottom_toBottomOf="@id/iv_avatar"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="@id/tv_user_id"
      app:layout_constraintTop_toBottomOf="@id/tv_user_id"
      app:medal_dividerHorizontal="8dp"
      app:medal_dividerVertical="4dp"
      app:medal_max_lines="1" />
  <com.example.common.widget.VoiceRoomUserMedalView
      android:id="@id/medal_view_nameplate"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:layout_marginTop="4dp"
      android:layout_marginEnd="36dp"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="@id/tv_nickname"
      app:layout_constraintTop_toBottomOf="@id/medal_view_level"
      app:medal_dividerHorizontal="4dp"
      app:medal_dividerVertical="4dp"
      app:medal_max_lines="1" />
  <com.example.common.widget.VoiceRoomUserMedalView
      android:id="@id/medal_view_square_medal"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:layout_marginTop="4dp"
      android:layout_marginEnd="36dp"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="@id/tv_nickname"
      app:layout_constraintTop_toBottomOf="@id/medal_view_nameplate"
      app:layout_goneMarginTop="5dp"
      app:medal_dividerHorizontal="8dp"
      app:medal_dividerVertical="4dp"
      app:medal_max_lines="1" />
  <ImageView
      android:id="@id/iv_on_mic"
      android:layout_width="17dp"
      android:layout_height="17dp"
      android:layout_marginEnd="16dp"
      app:layout_constraintBottom_toBottomOf="@id/tv_user_id"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintTop_toTopOf="@id/tv_user_id" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/voiceroom_item_voice_room_msg_for_gift_marquee.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:orientation="horizontal"
    android:background="@drawable/bg_round_black_r8_a10"
    android:layout_marginTop="8dp"
    android:layout_marginBottom="8dp"
    android:layout_marginVertical="8dp">
  <LinearLayout
      android:id="@id/ll_desc"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:orientation="vertical"
      android:layout_weight="1"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent">
    <TextView
        android:id="@id/tv_voice_room_item_msg_for_text_gift_from_nickname"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textSize="10dp"
        android:textStyle="bold"
        android:textColor="#ffffb627"
        android:layout_marginTop="6dp"
        android:layout_marginStart="12dp" />
    <com.example.common.widget.MarqueeTextView
        android:id="@id/tv_voice_room_item_msg_for_text_gift_to_nickname"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textSize="10dp"
        android:textStyle="bold"
        android:textColor="@color/color_white /* #FFFFFFFF */"
        android:layout_marginTop="4dp"
        android:layout_marginStart="12dp" />
    <TextView
        android:id="@id/tv_voice_room_item_msg_for_text_gift_name"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textSize="10dp"
        android:textStyle="bold"
        android:textColor="#ffffb627"
        android:layout_marginTop="4dp"
        android:layout_marginBottom="6dp"
        android:layout_marginStart="12dp" />
  </LinearLayout>
  <FrameLayout
      android:layout_width="44dp"
      android:layout_height="44dp"
      android:layout_gravity="center_vertical"
      android:layout_marginLeft="8dp"
      android:layout_marginRight="8dp"
      android:layout_marginHorizontal="8dp">
    <ImageView
        android:id="@id/iv_voice_room_item_msg_for_gift_icon"
        android:layout_width="match_parent"
        android:layout_height="match_parent" />
    <com.example.common.widget.MarqueeTextView
        android:id="@id/tv_gift_week_star"
        style="@style/bg_gift_week_star_h9"
        android:layout_gravity="end"
        app:layout_constraintEnd_toEndOf="@id/iv_voice_room_item_msg_for_gift_icon"
        app:layout_constraintTop_toTopOf="@id/iv_voice_room_item_msg_for_gift_icon" />
  </FrameLayout>
</LinearLayout>
```

### `res/layout/voiceroom_item_voice_room_msg_for_notice.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<FrameLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content">
  <TextView
      android:id="@id/tv_voice_item_voice_room_msg_for_notice"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="12dp"
      android:textColor="#ff59fffa"
      android:background="@drawable/bg_round_black_r8_a10"
      android:padding="8dp"
      android:layout_marginTop="6dp"
      android:layout_marginBottom="6dp"
      android:layout_marginVertical="6dp" />
</FrameLayout>
```

### `res/layout/voiceroom_item_voice_room_msg_for_reward.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="255dp"
    android:layout_height="60dp"
    android:background="@mipmap/bg_item_voice_room_msg_for_reward"
    android:layout_marginTop="8dp"
    android:layout_marginBottom="8dp"
    android:layout_marginVertical="8dp">
  <androidx.legacy.widget.Space
      android:id="@id/space_end"
      android:layout_width="6dp"
      android:layout_height="0dp"
      android:layout_marginEnd="74dp"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.example.common.widget.MarqueeTextView
      android:id="@id/tv_nickname"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="12dp"
      android:textStyle="bold"
      android:textColor="#ffffb627"
      android:layout_marginStart="12dp"
      app:layout_constrainedWidth="true"
      app:layout_constraintBottom_toTopOf="@id/tv_coin"
      app:layout_constraintEnd_toStartOf="@id/tv_win"
      app:layout_constraintHorizontal_bias="0"
      app:layout_constraintHorizontal_chainStyle="packed"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent"
      app:layout_constraintVertical_chainStyle="packed"
      app:layout_constraintWidth_default="wrap" />
  <TextView
      android:id="@id/tv_win"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="12dp"
      android:textStyle="bold"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:text="@string/text_lucky_gift_holder_win /* "wins" */"
      app:layout_constraintBottom_toBottomOf="@id/tv_nickname"
      app:layout_constraintEnd_toStartOf="@id/space_end"
      app:layout_constraintHorizontal_bias="0"
      app:layout_constraintStart_toEndOf="@id/tv_nickname"
      app:layout_constraintTop_toTopOf="@id/tv_nickname" />
  <com.example.common.widget.MarqueeTextView
      android:id="@id/tv_coin"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="12dp"
      android:textStyle="bold"
      android:textColor="#ffffb627"
      android:layout_marginTop="6dp"
      android:layout_marginStart="12dp"
      app:layout_constrainedWidth="true"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toStartOf="@id/tv_lucky_gift"
      app:layout_constraintHorizontal_bias="0"
      app:layout_constraintHorizontal_chainStyle="packed"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/tv_nickname"
      app:layout_constraintWidth_default="wrap" />
  <TextView
      android:id="@id/tv_lucky_gift"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="12dp"
      android:textStyle="bold"
      android:textColor="@color/white /* #FFFFFFFF */"
      app:layout_constraintBottom_toBottomOf="@id/tv_coin"
      app:layout_constraintEnd_toStartOf="@id/space_end"
      app:layout_constraintHorizontal_bias="0"
      app:layout_constraintStart_toEndOf="@id/tv_coin"
      app:layout_constraintTop_toTopOf="@id/tv_coin" />
  <LinearLayout
      android:layout_width="70dp"
      android:layout_height="53dp"
      android:gravity="center"
      android:orientation="vertical"
      android:layout_marginEnd="6dp"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toEndOf="@id/space_end"
      app:layout_constraintTop_toTopOf="parent">
    <com.example.common.widget.GradientTextView
        android:id="@id/tv_times_num"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textSize="14dp"
        android:textStyle="bold"
        android:includeFontPadding="false"
        app:center_color="#fff3b300"
        app:end_color="#fffcf3ad"
        app:start_color="#fffcf3ad" />
    <com.example.common.widget.GradientTextView
        android:id="@id/tv_times_label"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textSize="11dp"
        android:textStyle="bold"
        android:textColor="@color/white /* #FFFFFFFF */"
        android:text="@string/text_lucky_gift_times /* "Times" */"
        android:includeFontPadding="false"
        app:center_color="#fff3b300"
        app:end_color="#fffcb73e"
        app:start_color="#fffcf3ad" />
  </LinearLayout>
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/voiceroom_item_voice_room_msg_for_single_gift_marquee.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:orientation="horizontal"
    android:background="@drawable/bg_round_black_r8_a10"
    android:layout_marginTop="8dp"
    android:layout_marginBottom="8dp"
    android:layout_marginVertical="8dp">
  <LinearLayout
      android:id="@id/ll_desc"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:orientation="vertical"
      android:layout_weight="1"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent">
    <TextView
        android:id="@id/tv_voice_room_item_msg_for_text_gift_from_nickname"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textSize="10dp"
        android:textStyle="bold"
        android:textColor="#ffffb627"
        android:layout_marginTop="6dp"
        android:layout_marginStart="12dp" />
    <LinearLayout
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:orientation="horizontal"
        android:layout_marginBottom="6dp">
      <com.example.common.widget.MarqueeTextView
          android:id="@id/tv_voice_room_item_msg_for_text_gift_to_nickname"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="10dp"
          android:textStyle="bold"
          android:textColor="@color/color_white /* #FFFFFFFF */"
          android:layout_marginTop="4dp"
          android:maxWidth="100dp"
          android:layout_marginStart="12dp" />
      <TextView
          android:id="@id/tv_voice_room_item_msg_for_text_gift_name"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="10dp"
          android:textStyle="bold"
          android:textColor="#ffffb627"
          android:layout_marginTop="4dp" />
    </LinearLayout>
  </LinearLayout>
  <FrameLayout
      android:layout_width="44dp"
      android:layout_height="44dp"
      android:layout_gravity="center_vertical"
      android:layout_marginLeft="8dp"
      android:layout_marginRight="8dp"
      android:layout_marginHorizontal="8dp">
    <ImageView
        android:id="@id/iv_voice_room_item_msg_for_gift_icon"
        android:layout_width="match_parent"
        android:layout_height="match_parent" />
    <com.example.common.widget.MarqueeTextView
        android:id="@id/tv_gift_week_star"
        style="@style/bg_gift_week_star_h9"
        android:layout_gravity="end"
        app:layout_constraintEnd_toEndOf="@id/iv_voice_room_item_msg_for_gift_icon"
        app:layout_constraintTop_toTopOf="@id/iv_voice_room_item_msg_for_gift_icon" />
  </FrameLayout>
</LinearLayout>
```

### `res/layout/voiceroom_item_voice_room_msg_for_small_reward.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:background="@drawable/bg_round_black_r8_a10"
    android:padding="@dimen/sw_8dp /* 8dp */"
    android:layout_marginTop="@dimen/sw_8dp /* 8dp */"
    android:layout_marginBottom="@dimen/sw_8dp /* 8dp */"
    android:minHeight="@dimen/sw_40dp /* 40dp */"
    android:layout_marginVertical="@dimen/sw_8dp /* 8dp */">
  <com.example.common.widget.MarqueeTextView
      android:id="@id/tv_nickname"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/sw_12dp /* 12dp */"
      android:textColor="@color/color_white /* #FFFFFFFF */"
      android:maxWidth="@dimen/sw_82dp /* 82dp */"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <TextView
      android:id="@id/tv_win"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/sw_12dp /* 12dp */"
      android:textColor="#ffffb627"
      android:layout_marginTop="@dimen/sw_4dp /* 4dp */"
      android:text="@string/text_lucky_gift_holder_win /* "wins" */"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/tv_nickname" />
  <com.example.common.widget.MarqueeTextView
      android:id="@id/tv_coin"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/sw_12dp /* 12dp */"
      android:textColor="#ffffb627"
      android:maxWidth="@dimen/sw_100dp /* 100dp */"
      android:layout_marginStart="@dimen/sw_4dp /* 4dp */"
      app:layout_constraintBottom_toBottomOf="@id/tv_win"
      app:layout_constraintStart_toEndOf="@id/tv_win"
      app:layout_constraintTop_toTopOf="@id/tv_win" />
  <TextView
      android:id="@id/tv_lucky_gift"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/sw_12dp /* 12dp */"
      android:textColor="@color/color_white /* #FFFFFFFF */"
      android:layout_marginStart="@dimen/sw_4dp /* 4dp */"
      app:layout_constraintBottom_toBottomOf="@id/tv_win"
      app:layout_constraintStart_toEndOf="@id/tv_coin"
      app:layout_constraintTop_toTopOf="@id/tv_win" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/voiceroom_item_voice_room_msg_for_text.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<TextView
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@id/tv_text"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:textSize="12dp"
    android:textColor="@color/color_white /* #FFFFFFFF */"
    android:gravity="start" />
```

### `res/layout/voiceroom_item_voice_room_msg_for_tips.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content">
  <TextView
      android:id="@id/tv_tips"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="12dp"
      android:textColor="#ff59fffa"
      android:background="@drawable/bg_round_black_r8_a10"
      android:padding="8dp"
      android:layout_marginTop="6dp"
      android:layout_marginBottom="6dp"
      android:text="12 "
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintHorizontal_bias="0"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/voiceroom_item_voice_room_pk_result_tips.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<FrameLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content">
  <TextView
      android:id="@id/tv_tips"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="12dp"
      android:textColor="@color/color_white /* #FFFFFFFF */"
      android:background="@drawable/bg_round_black_r8_a10"
      android:padding="8dp" />
</FrameLayout>
```

### `res/layout/voiceroom_item_voice_room_welcome_room.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:background="@drawable/voiceroom_welcome_room"
    android:paddingLeft="10dp"
    android:paddingTop="8dp"
    android:paddingRight="10dp"
    android:paddingBottom="8dp"
    android:layout_marginTop="10dp"
    android:layout_marginBottom="10dp"
    android:layout_marginVertical="10dp"
    android:paddingHorizontal="10dp"
    android:paddingVertical="8dp">
  <com.example.common.widget.GradientMarqueeTextView
      android:id="@id/tv_nickname"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="12dp"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:maxWidth="68dp"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.example.common.widget.VoiceRoomUserMedalView
      android:id="@id/medal_view"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:layout_marginStart="4dp"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toStartOf="@id/tv_join_party"
      app:layout_constraintStart_toEndOf="@id/tv_nickname"
      app:layout_constraintTop_toTopOf="parent"
      app:medal_dividerHorizontal="3dp" />
  <com.example.common.widget.MarqueeTextView
      android:id="@id/tv_join_party"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="12dp"
      android:textColor="#ffffb627"
      android:minWidth="@dimen/sw_60dp /* 60dp */"
      android:text="@string/voiceroom_text_join_room /* "join the party" */"
      android:layout_marginStart="2dp"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toEndOf="@id/medal_view"
      app:layout_constraintTop_toTopOf="parent" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/voice_room_fragment_top_bar_ordinarl.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="wrap_content"
    android:layout_height="24dp"
    android:background="@drawable/voiceroom_top_bar_ranking_bg"
    android:paddingStart="12dp"
    android:paddingEnd="12dp">
  <ImageView
      android:id="@id/iv_ranking_list"
      android:layout_width="12dp"
      android:layout_height="16dp"
      android:src="@mipmap/voiceroom_rank"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.youth.banner.Banner
      android:id="@id/banner_ranking"
      android:layout_width="50dp"
      android:layout_height="24dp"
      android:layout_marginStart="2dp"
      app:banner_auto_loop="true"
      app:banner_loop_time="5000"
      app:layout_constraintBottom_toBottomOf="@id/iv_ranking_list"
      app:layout_constraintStart_toEndOf="@id/iv_ranking_list"
      app:layout_constraintTop_toTopOf="@id/iv_ranking_list" />
  <View
      android:id="@id/iv_ranking_list_fg"
      android:layout_width="0dp"
      android:layout_height="0dp"
      android:visibility="visible"
      android:scaleType="fitXY"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/voiceroom_fragment_barrage.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="wrap_content">
  <master.flame.danmaku.ui.widget.DanmakuView
      android:id="@id/dv_voice_room_barrage"
      android:layout_width="0dp"
      android:layout_height="200dp"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/voiceroom_fragment_main_top_banner.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="wrap_content">
  <com.youth.banner.Banner
      android:id="@id/bvp_voice_room_recommend"
      android:layout_width="@dimen/sw_351dp /* 351dp */"
      android:layout_height="@dimen/sw_141dp /* 141dp */"
      android:visibility="visible"
      android:layout_marginStart="@dimen/sw_12dp /* 12dp */"
      android:layout_marginEnd="@dimen/sw_12dp /* 12dp */"
      app:banner_auto_loop="true"
      app:banner_indicator_gravity="center"
      app:banner_indicator_height="@dimen/sw_3dp /* 3dp */"
      app:banner_indicator_marginTop="@dimen/sw_10dp /* 10dp */"
      app:banner_indicator_normal_color="@color/color_a19391 /* #FFA19391 */"
      app:banner_indicator_normal_width="@dimen/sw_3dp /* 3dp */"
      app:banner_indicator_radius="@dimen/sw_8dp /* 8dp */"
      app:banner_indicator_selected_color="@color/white /* #FFFFFFFF */"
      app:banner_indicator_selected_width="@dimen/sw_18dp /* 18dp */"
      app:banner_indicator_space="@dimen/sw_8dp /* 8dp */"
      app:banner_infinite_loop="true"
      app:banner_loop_time="3000"
      app:banner_orientation="horizontal"
      app:banner_radius="@dimen/sw_8dp /* 8dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.youth.banner.indicator.RectangleIndicator
      android:id="@id/bvp_voice_room_indicator"
      android:layout_width="@dimen/sw_351dp /* 351dp */"
      android:layout_height="@dimen/sw_4dp /* 4dp */"
      android:layout_marginBottom="@dimen/sw_6dp /* 6dp */"
      app:layout_constraintBottom_toBottomOf="@id/bvp_voice_room_recommend"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/voiceroom_fragment_top_bar_pk_ranking.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="wrap_content"
    android:layout_height="24dp">
  <ImageView
      android:id="@id/iv_ranking_list_bg"
      android:layout_width="0dp"
      android:layout_height="24dp"
      android:background="@drawable/voiceroom_bg_top_bar_ranking"
      android:scaleType="fitXY"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="@id/banner_ranking"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <ImageView
      android:id="@id/iv_ranking_list"
      android:layout_width="20dp"
      android:layout_height="20dp"
      android:src="@mipmap/icon_voice_room_pk"
      android:layout_marginStart="8dp"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <TextView
      android:id="@id/banner_ranking"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="12dp"
      android:textStyle="bold"
      android:textColor="@color/color_FFFFFF /* #FFFFFFFF */"
      android:gravity="center"
      android:text="@string/text_ranking /* "Ranking" */"
      android:paddingEnd="10dp"
      android:layout_marginStart="4dp"
      app:layout_constraintBottom_toBottomOf="@id/iv_ranking_list"
      app:layout_constraintStart_toEndOf="@id/iv_ranking_list"
      app:layout_constraintTop_toTopOf="@id/iv_ranking_list" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/voiceroom_item_pk_camp_top_three.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="@dimen/sw_54dp /* 54dp */"
    android:layout_height="wrap_content"
    android:gravity="center"
    android:orientation="vertical"
    android:paddingTop="@dimen/sw_16dp /* 16dp */"
    android:paddingBottom="@dimen/sw_6dp /* 6dp */">
  <ImageView
      android:id="@id/iv_avatar"
      android:layout_width="@dimen/sw_29dp /* 29dp */"
      android:layout_height="@dimen/sw_29dp /* 29dp */"
      android:padding="@dimen/sw_3dp /* 3dp */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.example.common.widget.MarqueeTextView
      android:id="@id/tvName"
      android:layout_width="@dimen/sw_36dp /* 36dp */"
      android:layout_height="wrap_content"
      android:textSize="@dimen/sw_8dp /* 8dp */"
      android:textColor="#ffffe3a8"
      android:gravity="center"
      android:background="@drawable/bg_pk_contribution_name"
      android:paddingLeft="@dimen/sw_4dp /* 4dp */"
      android:paddingTop="@dimen/sw_1dp /* 1dp */"
      android:paddingRight="@dimen/sw_4dp /* 4dp */"
      android:paddingBottom="@dimen/sw_1dp /* 1dp */"
      android:layout_marginTop="@dimen/sw_1dp /* 1dp */"
      android:maxLines="1"
      android:paddingHorizontal="@dimen/sw_4dp /* 4dp */"
      android:paddingVertical="@dimen/sw_1dp /* 1dp */" />
  <com.example.common.widget.MarqueeTextView
      android:id="@id/tvValue"
      android:layout_width="@dimen/sw_36dp /* 36dp */"
      android:layout_height="wrap_content"
      android:textSize="@dimen/sw_10dp /* 10dp */"
      android:textColor="@color/color_white /* #FFFFFFFF */"
      android:gravity="center"
      android:layout_marginTop="@dimen/sw_2dp /* 2dp */"
      android:maxLines="1" />
</LinearLayout>
```

### `res/layout/voiceroom_item_room_top_grid.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="@dimen/sw_175dp /* 175dp */"
    android:layout_height="@dimen/sw_218dp /* 218dp */"
    android:layout_marginBottom="@dimen/sw_12dp /* 12dp */">
  <View
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:background="@drawable/bg_white_r8"
      android:layout_marginStart="@dimen/sw_2dp /* 2dp */"
      android:layout_marginEnd="@dimen/sw_2dp /* 2dp */" />
  <com.example.common.widget.RoundImageView
      android:id="@id/iv_room_cover"
      android:layout_width="@dimen/sw_170dp /* 170dp */"
      android:layout_height="@dimen/sw_213dp /* 213dp */"
      android:background="@drawable/bg_white_r8"
      android:src="@drawable/bg_default_cover"
      android:scaleType="matrix"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent"
      app:round_image_fill_width="true"
      app:round_image_radius="@dimen/sw_8dp /* 8dp */" />
  <View
      android:layout_width="0dp"
      android:layout_height="@dimen/sw_60dp /* 60dp */"
      android:background="@drawable/bg_sr_bottom_r8"
      app:layout_constraintBottom_toBottomOf="@id/iv_room_cover"
      app:layout_constraintEnd_toEndOf="@id/iv_room_cover"
      app:layout_constraintStart_toStartOf="@id/iv_room_cover" />
  <ImageView
      android:id="@id/iv_main_voice_room_lock"
      android:layout_width="@dimen/sw_66dp /* 66dp */"
      android:layout_height="@dimen/sw_66dp /* 66dp */"
      android:src="@mipmap/voiceroom_icon_recommend_lock"
      app:layout_constraintBottom_toBottomOf="@id/iv_room_cover"
      app:layout_constraintEnd_toEndOf="@id/iv_room_cover"
      app:layout_constraintStart_toStartOf="@id/iv_room_cover"
      app:layout_constraintTop_toTopOf="@id/iv_room_cover" />
  <TextView
      android:id="@id/tv_room_label"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/sw_10dp /* 10dp */"
      android:textStyle="bold"
      android:textColor="@color/color_white /* #FFFFFFFF */"
      android:background="@drawable/bg_label_0000004d_r8"
      android:padding="@dimen/sw_3dp /* 3dp */"
      android:visibility="gone"
      android:layout_marginTop="@dimen/sw_8dp /* 8dp */"
      android:layout_marginEnd="@dimen/sw_10dp /* 10dp */"
      app:layout_constraintEnd_toEndOf="@id/iv_room_cover"
      app:layout_constraintTop_toTopOf="@id/iv_room_cover" />
  <LinearLayout
      android:id="@id/v_online"
      android:layout_width="wrap_content"
      android:layout_height="@dimen/sw_18dp /* 18dp */"
      android:gravity="center_vertical"
      android:orientation="horizontal"
      android:background="@drawable/bg_4d000000_r4"
      android:layout_marginBottom="@dimen/sw_38dp /* 38dp */"
      android:paddingStart="@dimen/sw_3dp /* 3dp */"
      android:paddingEnd="@dimen/sw_3dp /* 3dp */"
      android:layout_marginStart="@dimen/sw_8dp /* 8dp */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintStart_toStartOf="parent">
    <ImageView
        android:id="@id/iv_online_count"
        android:layout_width="@dimen/sw_16dp /* 16dp */"
        android:layout_height="@dimen/sw_16dp /* 16dp */"
        android:scaleType="centerInside" />
    <TextView
        android:id="@id/tv_online_count"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textSize="@dimen/sw_12dp /* 12dp */"
        android:textStyle="bold"
        android:textColor="@color/color_white /* #FFFFFFFF */"
        android:layout_marginStart="@dimen/sw_3dp /* 3dp */" />
    <com.example.common.widget.RoomHomeListOnlineMemberView
        android:id="@id/online_member_view"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:maxWidth="@dimen/sw_36dp /* 36dp */"
        android:layout_marginStart="@dimen/sw_3dp /* 3dp */" />
  </LinearLayout>
  <ImageView
      android:id="@id/iv_country"
      android:layout_width="@dimen/sw_24dp /* 24dp */"
      android:layout_height="@dimen/sw_18dp /* 18dp */"
      android:layout_marginBottom="@dimen/sw_12dp /* 12dp */"
      android:layout_marginStart="@dimen/sw_8dp /* 8dp */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintStart_toStartOf="parent" />
  <com.example.common.widget.MarqueeTextView
      android:id="@id/tv_room_name"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/sw_13dp /* 13dp */"
      android:textStyle="bold"
      android:textColor="@color/color_white /* #FFFFFFFF */"
      android:ellipsize="end"
      android:maxWidth="@dimen/sw_88dp /* 88dp */"
      android:maxLines="1"
      android:layout_marginStart="@dimen/sw_5dp /* 5dp */"
      android:layout_marginEnd="@dimen/sw_8dp /* 8dp */"
      app:layout_constraintBottom_toBottomOf="@id/iv_country"
      app:layout_constraintStart_toEndOf="@id/iv_country"
      app:layout_constraintTop_toTopOf="@id/iv_country" />
  <ImageView
      android:id="@id/room_type"
      android:layout_width="@dimen/sw_18dp /* 18dp */"
      android:layout_height="@dimen/sw_18dp /* 18dp */"
      android:layout_marginEnd="@dimen/sw_8dp /* 8dp */"
      app:layout_constraintBottom_toBottomOf="@id/iv_country"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintTop_toTopOf="@id/iv_country" />
  <ImageView
      android:id="@id/iv_board"
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:src="@mipmap/voiceroom_room_board_top_one"
      android:scaleType="fitXY"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/voiceroom_item_topbar_online_member.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content">
  <ImageView
      android:id="@id/iv_avatar"
      android:layout_width="20dp"
      android:layout_height="20dp"
      android:foreground="@drawable/voiceroom_bg_online_member_white_ring"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/activity_showroom_setting.xml`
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
      android:layout_height="@dimen/sw_44dp /* 44dp */"
      android:layout_gravity="start|center_vertical"
      android:paddingLeft="@dimen/sw_10dp /* 10dp */"
      android:paddingRight="@dimen/sw_10dp /* 10dp */"
      android:src="@mipmap/icon_white_back"
      android:paddingHorizontal="@dimen/sw_10dp /* 10dp */"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <TextView
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/sw_16dp /* 16dp */"
      android:textColor="@color/color_white /* #FFFFFFFF */"
      android:text="@string/text_room_set_title /* "Room Setting" */"
      app:layout_constraintBottom_toBottomOf="@id/iv_back"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="@id/iv_back" />
  <ScrollView
      android:layout_width="match_parent"
      android:layout_height="@dimen/sw_0dp /* 0dp */"
      android:scrollbars="0x0"
      android:layout_marginBottom="@dimen/sw_6dp /* 6dp */"
      app:layout_constraintBottom_toTopOf="@id/roomBtnRoomSetConfirm"
      app:layout_constraintTop_toBottomOf="@id/iv_back">
    <androidx.constraintlayout.widget.ConstraintLayout
        android:layout_width="match_parent"
        android:layout_height="match_parent"
        android:paddingStart="@dimen/sw_12dp /* 12dp */"
        android:paddingEnd="@dimen/sw_12dp /* 12dp */">
      <com.example.common.widget.RoundImageView
          android:id="@id/ibDebutPictureAdd"
          android:layout_width="@dimen/sw_88dp /* 88dp */"
          android:layout_height="@dimen/sw_113dp /* 113dp */"
          android:layout_margin="@dimen/sw_15dp /* 15dp */"
          android:src="@mipmap/icon_picture_add"
          android:scaleType="centerCrop"
          app:layout_constraintEnd_toEndOf="parent"
          app:layout_constraintStart_toStartOf="parent"
          app:layout_constraintTop_toTopOf="parent"
          app:round_image_radius="@dimen/sw_8dp /* 8dp */" />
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
          android:layout_width="@dimen/sw_12dp /* 12dp */"
          android:layout_height="@dimen/sw_12dp /* 12dp */"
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
          android:textSize="@dimen/sw_12dp /* 12dp */"
          android:textColor="@color/color_white /* #FFFFFFFF */"
          android:visibility="gone"
          android:text="@string/showroom_text_replace /* "Replace" */"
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
          android:textSize="@dimen/sw_14dp /* 14dp */"
          android:textColor="@color/red_e6 /* #FFE60000 */"
          android:layout_marginTop="@dimen/sw_24dp /* 24dp */"
          android:text="*"
          app:layout_constraintStart_toStartOf="parent"
          app:layout_constraintTop_toBottomOf="@id/ibDebutPictureAdd" />
      <TextView
          android:id="@id/tv_room_name"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/sw_14dp /* 14dp */"
          android:textColor="@color/color_white /* #FFFFFFFF */"
          android:text="@string/text_room_name /* "Room Name" */"
          app:layout_constraintBottom_toBottomOf="@id/tv_room_name_icon"
          app:layout_constraintStart_toEndOf="@id/tv_room_name_icon"
          app:layout_constraintTop_toTopOf="@id/tv_room_name_icon" />
      <View
          android:id="@id/v_input_room_name"
          android:layout_width="match_parent"
          android:layout_height="@dimen/sw_50dp /* 50dp */"
          android:background="@drawable/bg_sr_white_r8_a5"
          android:layout_marginTop="@dimen/sw_8dp /* 8dp */"
          app:layout_constraintEnd_toEndOf="parent"
          app:layout_constraintStart_toStartOf="parent"
          app:layout_constraintTop_toBottomOf="@id/tv_room_name" />
      <TextView
          android:id="@id/tv_debut_voice_room_title_number"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/sw_14dp /* 14dp */"
          android:textColor="@color/color_white_50 /* #80FFFFFF */"
          android:layout_marginEnd="@dimen/sw_12dp /* 12dp */"
          app:layout_constraintBottom_toBottomOf="@id/v_input_room_name"
          app:layout_constraintEnd_toEndOf="@id/v_input_room_name"
          app:layout_constraintTop_toTopOf="@id/v_input_room_name" />
      <TextView
          android:id="@id/editDebutVoiceRoomTitle"
          android:layout_width="@dimen/sw_0dp /* 0dp */"
          android:layout_height="@dimen/sw_0dp /* 0dp */"
          android:textSize="@dimen/sw_14dp /* 14dp */"
          android:textColor="@color/white /* #FFFFFFFF */"
          android:textColorHint="@color/color_white_a30 /* #4DFFFFFF */"
          android:ellipsize="end"
          android:gravity="start|center_vertical"
          android:background="@color/transparent /* #00000000 */"
          android:paddingLeft="@dimen/sw_12dp /* 12dp */"
          android:paddingRight="@dimen/sw_12dp /* 12dp */"
          android:hint="@string/showroom_text_debut_edit_title_hint /* "Please enter room name" */"
          android:maxLines="1"
          android:maxLength="30"
          android:paddingHorizontal="@dimen/sw_12dp /* 12dp */"
          app:layout_constraintBottom_toBottomOf="@id/v_input_room_name"
          app:layout_constraintEnd_toStartOf="@id/tv_debut_voice_room_title_number"
          app:layout_constraintStart_toStartOf="@id/v_input_room_name"
          app:layout_constraintTop_toTopOf="@id/v_input_room_name" />
      <TextView
          android:id="@id/voice_room_tv_room_set_content"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/sw_14dp /* 14dp */"
          android:textColor="@color/color_white /* #FFFFFFFF */"
          android:layout_marginTop="@dimen/sw_20dp /* 20dp */"
          android:text="@string/text_notice_content /* "Notice Content" */"
          app:layout_constraintStart_toStartOf="parent"
          app:layout_constraintTop_toBottomOf="@id/v_input_room_name" />
      <View
          android:id="@id/v_input_notice_content"
          android:layout_width="match_parent"
          android:layout_height="@dimen/sw_50dp /* 50dp */"
          android:background="@drawable/bg_sr_white_r8_a5"
          android:layout_marginTop="@dimen/sw_8dp /* 8dp */"
          app:layout_constraintEnd_toEndOf="parent"
          app:layout_constraintStart_toStartOf="parent"
          app:layout_constraintTop_toBottomOf="@id/voice_room_tv_room_set_content" />
      <TextView
          android:id="@id/voice_room_edit_room_set_content"
          android:layout_width="@dimen/sw_0dp /* 0dp */"
          android:layout_height="@dimen/sw_0dp /* 0dp */"
          android:textSize="@dimen/sw_14dp /* 14dp */"
          android:textColor="@color/color_white /* #FFFFFFFF */"
          android:textColorHint="@color/color_white_a30 /* #4DFFFFFF */"
          android:ellipsize="end"
          android:gravity="start|center_vertical"
          android:background="@color/transparent /* #00000000 */"
          android:paddingLeft="@dimen/sw_12dp /* 12dp */"
          android:paddingRight="@dimen/sw_12dp /* 12dp */"
          android:text=""
          android:hint="@string/text_please_fill_in /* "Please Enter" */"
          android:maxLines="1"
          android:maxLength="200"
          android:paddingHorizontal="@dimen/sw_12dp /* 12dp */"
          app:layout_constraintBottom_toBottomOf="@id/v_input_notice_content"
          app:layout_constraintEnd_toStartOf="@id/voice_room_tv_room_set_content_count"
          app:layout_constraintStart_toStartOf="@id/v_input_notice_content"
          app:layout_constraintTop_toTopOf="@id/v_input_notice_content" />
      <TextView
          android:id="@id/voice_room_tv_room_set_content_count"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/sw_14dp /* 14dp */"
          android:textColor="@color/color_white_50 /* #80FFFFFF */"
          android:text="0/200"
          android:layout_marginEnd="@dimen/sw_12dp /* 12dp */"
          app:layout_constraintBottom_toBottomOf="@id/v_input_notice_content"
          app:layout_constraintEnd_toEndOf="@id/v_input_notice_content"
          app:layout_constraintTop_toTopOf="@id/v_input_notice_content" />
      <TextView
          android:id="@id/tvOtherSetting"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/sw_14dp /* 14dp */"
          android:textColor="@color/color_white /* #FFFFFFFF */"
          android:layout_marginTop="@dimen/sw_20dp /* 20dp */"
          android:text="@string/text_other_settings /* "Other Settings" */"
          app:layout_constraintStart_toStartOf="parent"
          app:layout_constraintTop_toBottomOf="@id/voice_room_edit_room_set_content" />
      <TextView
          android:id="@id/clFuncSetBlack"
          android:layout_width="match_parent"
          android:layout_height="wrap_content"
          android:textSize="@dimen/sw_14dp /* 14dp */"
          android:textColor="@color/color_white /* #FFFFFFFF */"
          android:gravity="center_vertical"
          android:background="@drawable/bg_sr_white_r8_a5"
          android:paddingLeft="@dimen/sw_20dp /* 20dp */"
          android:paddingTop="@dimen/sw_15dp /* 15dp */"
          android:paddingRight="@dimen/sw_20dp /* 20dp */"
          android:paddingBottom="@dimen/sw_15dp /* 15dp */"
          android:layout_marginTop="@dimen/sw_8dp /* 8dp */"
          android:text="@string/text_room_blacklist /* "Room blacklist" */"
          android:drawablePadding="@dimen/sw_6dp /* 6dp */"
          android:drawableStart="@mipmap/icon_room_blacklist"
          android:drawableEnd="@mipmap/icon_row_b9"
          android:paddingHorizontal="@dimen/sw_20dp /* 20dp */"
          android:paddingVertical="@dimen/sw_15dp /* 15dp */"
          app:layout_constraintEnd_toEndOf="parent"
          app:layout_constraintStart_toStartOf="parent"
          app:layout_constraintTop_toBottomOf="@id/tvOtherSetting" />
      <TextView
          android:id="@id/clFuncSetAdmin"
          android:layout_width="match_parent"
          android:layout_height="wrap_content"
          android:textSize="@dimen/sw_14dp /* 14dp */"
          android:textColor="@color/color_white /* #FFFFFFFF */"
          android:gravity="center_vertical"
          android:background="@drawable/bg_sr_white_r8_a5"
          android:paddingLeft="@dimen/sw_20dp /* 20dp */"
          android:paddingTop="@dimen/sw_15dp /* 15dp */"
          android:paddingRight="@dimen/sw_20dp /* 20dp */"
          android:paddingBottom="@dimen/sw_15dp /* 15dp */"
   
```

### `res/layout/dialog_sr_set_room_notice.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:background="@drawable/bg_round_ffffff_top_r12">
  <TextView
      android:id="@id/tv_title"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/sw_18dp /* 18dp */"
      android:textStyle="bold"
      android:textColor="@color/color_333333 /* #FF333333 */"
      android:layout_marginTop="@dimen/sw_18dp /* 18dp */"
      android:text="@string/text_notice_content /* "Notice Content" */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <EditText
      android:id="@id/edit_text"
      android:layout_width="match_parent"
      android:layout_height="@dimen/sw_128dp /* 128dp */"
      android:textSize="@dimen/sw_14dp /* 14dp */"
      android:textStyle="bold"
      android:textColor="@color/color_333333 /* #FF333333 */"
      android:textColorHint="@color/color_b1b1b1 /* #FFB1B1B1 */"
      android:gravity="start|top"
      android:background="@drawable/bg_sr_dialog_room_edit_content"
      android:paddingLeft="@dimen/sw_12dp /* 12dp */"
      android:paddingTop="@dimen/sw_8dp /* 8dp */"
      android:paddingRight="@dimen/sw_12dp /* 12dp */"
      android:paddingBottom="@dimen/sw_30dp /* 30dp */"
      android:layout_marginLeft="@dimen/sw_24dp /* 24dp */"
      android:layout_marginTop="@dimen/sw_24dp /* 24dp */"
      android:layout_marginRight="@dimen/sw_24dp /* 24dp */"
      android:hint="@string/text_please_fill_in /* "Please Enter" */"
      android:maxLength="200"
      android:layout_marginHorizontal="@dimen/sw_24dp /* 24dp */"
      android:paddingHorizontal="@dimen/sw_12dp /* 12dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/tv_title" />
  <TextView
      android:id="@id/tv_count_tip"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/sw_10dp /* 10dp */"
      android:textStyle="bold"
      android:textColor="@color/theme_color /* #FF179995 */"
      android:layout_marginBottom="@dimen/sw_12dp /* 12dp */"
      android:text=" / 200"
      android:layout_marginEnd="@dimen/sw_7dp /* 7dp */"
      app:layout_constraintBottom_toBottomOf="@id/edit_text"
      app:layout_constraintEnd_toEndOf="@id/edit_text" />
  <TextView
      android:id="@id/tv_count"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/sw_10dp /* 10dp */"
      android:textStyle="bold"
      android:textColor="@color/theme_color /* #FF179995 */"
      android:text="0"
      app:layout_constraintBottom_toBottomOf="@id/tv_count_tip"
      app:layout_constraintEnd_toStartOf="@id/tv_count_tip"
      app:layout_constraintTop_toTopOf="@id/tv_count_tip" />
  <TextView
      android:id="@id/tv_confirm"
      android:layout_width="0dp"
      android:layout_height="@dimen/sw_56dp /* 56dp */"
      android:textSize="@dimen/sw_16dp /* 16dp */"
      android:textColor="@color/color_white /* #FFFFFFFF */"
      android:gravity="center"
      android:background="@drawable/theme_dark_select_button"
      android:layout_marginLeft="@dimen/sw_40dp /* 40dp */"
      android:layout_marginTop="@dimen/sw_12dp /* 12dp */"
      android:layout_marginRight="@dimen/sw_40dp /* 40dp */"
      android:layout_marginBottom="@dimen/sw_12dp /* 12dp */"
      android:text="@string/text_save /* "Save" */"
      android:textAllCaps="false"
      android:layout_marginHorizontal="@dimen/sw_40dp /* 40dp */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/edit_text" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/dialog_voiceroom_background_notice.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="@dimen/sw_295dp /* 295dp */"
    android:layout_height="@dimen/sw_191dp /* 191dp */"
    android:gravity="center"
    android:layout_gravity="center"
    android:orientation="vertical"
    android:background="@drawable/voiceroom_background_dialog"
    android:padding="24dp">
  <TextView
      android:id="@id/tv_dialog_title"
      android:layout_width="@dimen/sw_259dp /* 259dp */"
      android:layout_height="@dimen/sw_21dp /* 21dp */"
      android:textSize="@dimen/sw_18sp /* 18sp */"
      android:textStyle="bold"
      android:textColor="@color/color_black /* #FF000000 */"
      android:gravity="center"
      android:layout_marginBottom="8dp"
      android:text="@string/voiceroom_text_upload_failed_title /* "Notice" */" />
  <TextView
      android:id="@id/tv_dialog_message"
      android:layout_width="@dimen/sw_259dp /* 259dp */"
      android:layout_height="@dimen/sw_51dp /* 51dp */"
      android:textSize="@dimen/sw_14sp /* 14sp */"
      android:textStyle="bold"
      android:textColor="@color/color_user_info_default /* #FF808080 */"
      android:gravity="center"
      android:layout_marginTop="@dimen/sw_4dp /* 4dp */"
      android:layout_marginBottom="24dp"
      android:text="@string/voiceroom_text_upload_failed_desc /* "Sorry, the image you uploaded doesn't meet the requirements, please try again" */" />
  <TextView
      android:id="@id/btn_dialog_confirm"
      android:layout_width="@dimen/sw_191dp /* 191dp */"
      android:layout_height="@dimen/sw_44dp /* 44dp */"
      android:textSize="@dimen/sw_16sp /* 16sp */"
      android:textStyle="bold"
      android:textColor="@color/color_white /* #FFFFFFFF */"
      android:gravity="center"
      android:background="@drawable/theme_dark_select_button"
      android:text="OK" />
</LinearLayout>
```

### `res/layout/voiceroom_dialog_floating_music_player.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<FrameLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@id/fl_floating_music_root"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:clipChildren="false"
    android:clipToPadding="false">
  <com.example.common.widget.DraggableMusicPlayerControlView
      android:id="@id/music_player_control_view"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:visibility="gone" />
</FrameLayout>
```

### `res/layout/voiceroom_dialog_play_music.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="wrap_content">
  <ImageView
      android:id="@id/bg_blur_view"
      android:layout_width="match_parent"
      android:layout_height="@dimen/sw_642dp /* 642dp */"
      android:background="@mipmap/bg_music_dialog_bg"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <TextView
      android:id="@id/tv_title"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/sw_15dp /* 15dp */"
      android:textColor="@color/color_white /* #FFFFFFFF */"
      android:gravity="center"
      android:layout_marginTop="@dimen/sw_20dp /* 20dp */"
      android:text="@string/voiceroom_text_music_list /* "Music List" */"
      android:drawablePadding="@dimen/sw_4dp /* 4dp */"
      android:drawableStart="@mipmap/voiceroom_music_title_icon"
      android:layout_marginStart="@dimen/sw_12dp /* 12dp */"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <TextView
      android:id="@id/tv_add_music"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/sw_12dp /* 12dp */"
      android:textColor="@color/theme_color_level2 /* #FF47C2BE */"
      android:gravity="center"
      android:background="@drawable/bg_voice_room_add_music"
      android:paddingLeft="@dimen/sw_8dp /* 8dp */"
      android:paddingTop="@dimen/sw_6dp /* 6dp */"
      android:paddingRight="@dimen/sw_8dp /* 8dp */"
      android:paddingBottom="@dimen/sw_6dp /* 6dp */"
      android:text="@string/voiceroom_text_add_music_title /* "Add music" */"
      android:drawablePadding="@dimen/sw_5dp /* 5dp */"
      android:drawableEnd="@mipmap/voiceroom_music_title_add_icon"
      android:layout_marginEnd="@dimen/sw_12dp /* 12dp */"
      android:paddingHorizontal="@dimen/sw_8dp /* 8dp */"
      android:paddingVertical="@dimen/sw_6dp /* 6dp */"
      app:layout_constraintBottom_toBottomOf="@id/tv_title"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintTop_toTopOf="@id/tv_title" />
  <View
      android:id="@id/v_line"
      android:layout_width="match_parent"
      android:layout_height="@dimen/sw_6dp /* 6dp */"
      android:background="@color/color_white5 /* #0DFFFFFF */"
      android:layout_marginTop="@dimen/sw_56dp /* 56dp */"
      app:layout_constraintTop_toTopOf="parent" />
  <com.example.common.widget.FadeEdgeRecyclerView
      android:id="@id/rv_music"
      android:layout_width="match_parent"
      android:layout_height="@dimen/sw_0dp /* 0dp */"
      android:paddingBottom="@dimen/sw_20dp /* 20dp */"
      android:clipChildren="false"
      android:clipToPadding="false"
      app:bottomFadeHeight="@dimen/sw_60dp /* 60dp */"
      app:enableBottomFade="true"
      app:layout_constraintBottom_toTopOf="@id/music_player_control_view"
      app:layout_constraintTop_toBottomOf="@id/v_line" />
  <com.example.common.widget.musiccontrol.MusicPlayerControlView
      android:id="@id/music_player_control_view"
      android:layout_width="match_parent"
      android:layout_height="@dimen/sw_128dp /* 128dp */"
      android:layout_marginLeft="@dimen/sw_12dp /* 12dp */"
      android:layout_marginTop="@dimen/sw_24dp /* 24dp */"
      android:layout_marginRight="@dimen/sw_12dp /* 12dp */"
      android:layout_marginHorizontal="@dimen/sw_12dp /* 12dp */"
      app:layout_constraintTop_toBottomOf="@id/rv_music" />
  <com.example.common.widget.SVGAImageView2
      android:id="@id/music_disc_view_svga"
      android:layout_width="@dimen/sw_90dp /* 90dp */"
      android:layout_height="@dimen/sw_90dp /* 90dp */"
      android:layout_marginTop="@dimen/_sw_18dp /* -18dp */"
      android:src="@mipmap/voiceroom_record_player_disc"
      android:layout_marginEnd="@dimen/sw_18dp /* 18dp */"
      app:layout_constraintEnd_toEndOf="@id/music_player_control_view"
      app:layout_constraintTop_toTopOf="@id/music_player_control_view" />
  <com.example.common.widget.NavigationBarHeightView
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:layout_marginTop="@dimen/sw_12dp /* 12dp */"
      app:layout_constraintBottom_toBottomOf="@id/bg_blur_view"
      app:layout_constraintTop_toBottomOf="@id/music_player_control_view" />
</androidx.constraintlayout.widget.ConstraintLayout>
```
