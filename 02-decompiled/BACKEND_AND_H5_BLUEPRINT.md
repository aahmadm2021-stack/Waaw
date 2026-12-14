# المخطط الشامل للخادم الخلفي وصفحات H5 وإعادة البناء — com.bufallobill.pikatburungributmerdu

> يجمع هذا الدليل **كل مسارات الـ APIs** (بما فيها دوال `UriProvider.concat` و`Retrofit` و`WebSocket`)، **الحقول البرمجية للـ DTOs حتى بدون `@SerializedName`**، **جداول حالات `switch` ومفاتيح `JSONObject` المستعادة من البايت-كود (`dexlib2`)**، **بروتوكول الزمن الحقيقي (WebSocket / IM Attachments)**، و**خريطة صفحات H5 وجسر `JavascriptInterface`** بالإضافة إلى توليد نواة خادم حقيقي جاهز في `05-real-backend-starter/`.

- **إجمالي المسارات ونقاط الاتصال المكتشفة**: 353 (بما فيها دوال `UriProvider` و`Retrofit` و`WS`)
- **نطاقات الخادم الأساسية (Server Hosts)**: 29
- **نماذج البيانات المستخرجة (`DTOs / Beans / JSONObject`)**: 234
- **كلاسات أحداث السوكيت والزمن الحقيقي**: 71 | **جداول `switch` المستعادة من البايت-كود**: 106
- **روابط وصفحات H5 / دوال JSBridge**: 4 رابط H5 · 56 دالة جسر (`WebView`)

---

## 1. خوادم التطبيق الأساسية والنطاقات المكتشفة (Base Servers & Hosts)
- راجع النطاقات أدناه

- **النطاقات غير التابعة للـ SDKs (29)**: `dev-fqs-os.sudden.ltd`, `dev-fqs.sud.ltd`, `dev-fqs.sudcdn.cloud`, `dev-fqs.sudcdn.ltd`, `dev-fqs.sudden.ltd`, `fat-fqs-os.sudden.ltd`, `fat-fqs.sud.ltd`, `fat-fqs.sudcdn.cloud`, `fat-fqs.sudcdn.ltd`, `fat-fqs.sudden.ltd`, `fqs-os.sudden.ltd`, `fqs.sud.ltd`, `fqs.sudcdn.cloud`, `fqs.sudcdn.ltd`, `fqs.sudden.ltd`, `lbs.netease.im`, `mgp.sud.tech`, `nosup-hz1.127.net`, `sim-fqs-os.sudden.ltd`, `sim-fqs.sud.ltd`, `sim-fqs.sudcdn.cloud`, `sim-fqs.sudcdn.ltd`, `sim-fqs.sudden.ltd`, `tos.waawlive.com`, `wa.me`, `waawlive-1387463182.cos.ap-jakarta.myqcloud.com`, `waawlive.oss-me-east-1.aliyuncs.com`, `waawlive.tos-ap-southeast-1.volces.com`, `wannos.127.net`
- **ترويسات الأمان والتوقيع (`Headers / Auth / Sign`)**: `timestamp (VoiceRoomInfoBean)`, `signature (ParamsToJsonInterceptor)`, `timestamp (ParamsToJsonInterceptor)`, `Signature (LicenseResponseHelper)`, `signature (LicenseResponseHelper)`, `sign (LicenseResponseHelper)`, `sign (MainVoiceViewModel)`, `sign (SignTaskDialogFragment)`, `SIGN (SignTaskDialogFragment)`, `sign (SignTaskViewModel)`, `SIGN (SignTaskViewModel)`, `sign (PkRankingViewModel)`, `signature (PkRankingViewModel)`, `signature (vmkneqpo)`, `token (rayksgxt)`, `sign (vmkneqpo)`, `token (rachnptu)`, `nonce (rachnptu)`, `token (vmkneqpo)`, `timeStamp (vmkneqpo)`

---

## 2. كامل مسارات الـ APIs مقسمة حسب النظام (353)
### 3) Live Rooms & Moderation (141)
| Method | Endpoint / URL | Caller / Contract |
| --- | --- | --- |
| `POST` | `voice-room/guild/member/settlement/overdrawSalary` | `vmkneqpo.achnwqgj() : rmdnweqx<akwqpsfx<Object>>` |
| `POST` | `voice-room/guild/member/invite/acceptInvite` | `vmkneqpo.acmdqlxu() : rmdnweqx<akwqpsfx<Object>>` |
| `POST` | `voice-room/report/submit` | `vmkneqpo.acmynblt() : rmdnweqx<akwqpsfx<Object>>` |
| `POST` | `voice-room/conf/updateCharmStatus` | `vmkneqpo.acmysblu() : rmdnweqx<akwqpsfx<Object>>` |
| `POST` | `voice-room/getOverallRankingListOfRoom` | `vmkneqpo.acpsgofl() : rmdnweqx<akwqpsfx<iraweftu>>` |
| `POST` | `voice-room/guild/member/messageJump` | `vmkneqpo.acwegolu() : rmdnweqx<iamdkhob.cmnpsoju<ivrynwep>>` |
| `POST` | `live/room/blacklist/add` | `vmkneqpo.acyesfbt() : rmdnweqx<akwqpsfx<Object>>` |
| `POST` | `voice-room/emoji/getEmojiListVO` | `vmkneqpo.adkhejbu() : rmdnweqx<akwqpsfx<ArrayList<EmoticonsResponse>>>` |
| `POST` | `voice-room/guild/member/pageGuildMember` | `vmkneqpo.akhesgfj() : rmdnweqx<akwqpsfx<ivramyku>>` |
| `POST` | `voice-room/conf/user/list` | `vmkneqpo.amdkgftu() : rmdnweqx<akwqpsfx<mkhqofbl>>` |
| `POST` | `voice-room/luckyBag/getGiftLuckyBagInfo` | `vmkneqpo.amkpfblt() : rmdnweqx<akwqpsfx<SendLuckyBagPageInfo>>` |
| `POST` | `voice-room/getGameNewCode` | `vmkneqpo.aneqpofl() : rmdnweqx<akwqpsfx<dnqpsglx>>` |
| `POST` | `live/room/manager/add/{liveRoomId}/{managerUserId}` | `vmkneqpo.anwgbxtu() : rmdnweqx<akwqpsfx<Object>>` |
| `POST` | `voice-room/guild/member/searchParticipant` | `vmkneqpo.aykeqsjl() : rmdnweqx<akwqpsfx<rykwepso>>` |
| `POST` | `voice-room/guild/member/settlement/getCurrentBrief` | `vmkneqpo.cdhnwfbx() : rmdnweqx<akwqpsfx<hnqsgjbt>>` |
| `POST` | `live/room/search` | `vmkneqpo.cdykwstu() : rmdnweqx<akwqpsfx<SRCommonRoomInfoBean>>` |
| `POST` | `voice-room/conf/assignGameRoom` | `vmkneqpo.cmdkhqlt() : rmdnweqx<akwqpsfx<myweqsfj>>` |
| `POST` | `voice-room/queryUserRoom` | `vmkneqpo.cmhnepox() : rmdnweqx<akwqpsfx<imdhwpsu>>` |
| `POST` | `voice-room/querySettlementIncomeDescV2` | `vmkneqpo.cmkwpsfu() : rmdnweqx<akwqpsfx<irdyhqob>>` |
| `POST` | `live/quitLive` | `vmkneqpo.cmnpsoju() : rmdnweqx<akwqpsfx<Object>>` |
| `POST` | `voice-room/enterV2` | `vmkneqpo.cmpsfbxt() : rmdnweqx<akwqpsfx<VoiceRoomInfoBean>>` |
| `POST` | `voice-room/luckyBag/luckBagReceiveResult` | `vmkneqpo.cmykgofl() : rmdnweqx<akwqpsfx<mynwsgxu>>` |
| `POST` | `voice-room/guildInfo/masterSalary` | `vmkneqpo.cnepjltu() : rmdnweqx<akwqpsfx<AgencyMasterSalaryInfoResponse>>` |
| `POST` | `voice-room/recommend/game/recommendList` | `vmkneqpo.cyhsgfjx() : rmdnweqx<akwqpsfx<rcdeqgof>>` |
| `POST` | `voice-room/ownerRebate/info` | `vmkneqpo.cyhsoblu() : rmdnweqx<akwqpsfx<ivknsgbu>>` |
| `POST` | `voice-room/conf/clear/room-charm` | `vmkneqpo.cykhnqbl() : rmdnweqx<akwqpsfx<Object>>` |
| `POST` | `voice-room/guild/member/apply/applyQuery` | `vmkneqpo.cykhqpso() : rmdnweqx<akwqpsfx<rachnptu>>` |
| `POST` | `live/closeLive` | `vmkneqpo.cyknegbt() : rmdnweqx<akwqpsfx<ryheqgbt.cmnpsoju>>` |
| `POST` | `voice-room/guild/wallet/transfer` | `vmkneqpo.dhwegblx() : rmdnweqx<akwqpsfx<Object>>` |
| `POST` | `live/openLiveCheck` | `vmkneqpo.dkhnqsfb() : rmdnweqx<akwqpsfx<ryheqgbt.ivramyku>>` |
| `POST` | `voice-room/readyGame` | `vmkneqpo.dkqpsgfu() : rmdnweqx<iamdkhob.cmnpsoju<Object>>` |
| `POST` | `live/room/onlineUsers` | `vmkneqpo.dsofjblt() : rmdnweqx<akwqpsfx<vrmdykex>>` |
| `POST` | `voice-room/badge/showBadge` | `vmkneqpo.dykhepgf() : rmdnweqx<akwqpsfx<List<String>>>` |
| `POST` | `voice-room/guild/wallet/withdraw` | `vmkneqpo.dykhpgtu() : rmdnweqx<akwqpsfx<Object>>` |
| `POST` | `voice-room/startGame` | `vmkneqpo.dynepgxu() : rmdnweqx<iamdkhob.cmnpsoju<Object>>` |
| `POST` | `live/room/blacklist/list` | `vmkneqpo.iacdnejl() : rmdnweqx<akwqpsfx<vrmdykex>>` |
| `POST` | `live/room/info/{id}` | `vmkneqpo.iadyhgfj() : rmdnweqx<akwqpsfx<SRCommonRoomInfoBean>>` |
| `POST` | `voice-room/follow/list` | `vmkneqpo.iamdkhob() : rmdnweqx<akwqpsfx<com.net.retrofit.bean.cmnpsoju>>` |
| `POST` | `live/openLive` | `vmkneqpo.iamdwpsu() : rmdnweqx<akwqpsfx<SRCommonRoomInfoBean>>` |
| `POST` | `voice-room/guild/member/apply/submitApply` | `vmkneqpo.icdkhsol() : rmdnweqx<akwqpsfx<Object>>` |
| `POST` | `voice-room/badge/touchBadge` | `vmkneqpo.icdkqoxt() : rmdnweqx<akwqpsfx<Object>>` |
| `POST` | `voice-room/search/room` | `vmkneqpo.icdyhqxu() : rmdnweqx<akwqpsfx<dkhefjbx>>` |
| `POST` | `voice-room/luckyBag/luckBagList` | `vmkneqpo.ichnqpsf() : rmdnweqx<akwqpsfx<List<LuckyBagListResponse>>>` |
| `POST` | `voice-room/guild/editGuild` | `vmkneqpo.icknpfbx() : rmdnweqx<akwqpsfx<Object>>` |
| `POST` | `voice-room/privilege/user/knapsack/useItem` | `vmkneqpo.idynwqps() : rmdnweqx<akwqpsfx<Object>>` |
| `POST` | `voice-room/guildInfo/masterData` | `vmkneqpo.ikhwqplt() : rmdnweqx<akwqpsfx<AgencyMasterDataInfoResponse>>` |
| `POST` | `voice-room/getOverallRankingListInfo` | `vmkneqpo.imykhjxu() : rmdnweqx<akwqpsfx<OverallRankingListInfoResponse>>` |
| `POST` | `live/room/myRoom` | `vmkneqpo.imynpbxt() : rmdnweqx<akwqpsfx<SRCommonRoomInfoBean>>` |
| `POST` | `voice-room/conf/popupRoomAgreement` | `vmkneqpo.irayejlu() : rmdnweqx<akwqpsfx<rdyhnjxu>>` |
| `POST` | `live/action/umMute` | `vmkneqpo.irchnqox() : rmdnweqx<akwqpsfx<Object>>` |
| `POST` | `voice-room/enter/history` | `vmkneqpo.ircmdwst() : rmdnweqx<akwqpsfx<List<com.net.retrofit.bean.cmnpsoju.vmkneqpo>>>` |
| `POST` | `voice-room/ranking/list` | `vmkneqpo.ircwqgob() : rmdnweqx<akwqpsfx<List<VoiceRoomRankingUserResponse>>>` |
| `POST` | `voice-room/guild/member/pageMemberIncomeBalance` | `vmkneqpo.irdhweju() : rmdnweqx<akwqpsfx<rcmqpgjt.ameqpsol>>` |
| `POST` | `voice-room/conf/clear/user/charm` | `vmkneqpo.irhnwpsb() : rmdnweqx<akwqpsfx<Object>>` |
| `POST` | `voice-room/user/online/personality/Card` | `vmkneqpo.irhwpgfj() : rmdnweqx<akwqpsfx<VoiceRoomUserInfoResponse>>` |

### 8) User Profile, Badges, Levels & Social (74)
| Method | Endpoint / URL | Caller / Contract |
| --- | --- | --- |
| `POST` | `user/relation/newRelationCount` | `vmkneqpo.acdnwqpo() : rmdnweqx<iamdkhob.cmnpsoju<vahqsobl>>` |
| `POST` | `user/honorWall/avatarFrameHonorWallDetail` | `vmkneqpo.acnwqgtu() : rmdnweqx<akwqpsfx<irmysgfb>>` |
| `POST` | `user/checkin/doCheckin` | `vmkneqpo.adkeqplt() : rmdnweqx<akwqpsfx<Boolean>>` |
| `POST` | `user/cp/cpStateInfo` | `vmkneqpo.adyhqbxt() : rmdnweqx<akwqpsfx<ivmyhnfx>>` |
| `POST` | `user/cp/cpInvite` | `vmkneqpo.amdpsojb() : rmdnweqx<akwqpsfx<Object>>` |
| `POST` | `user/honorWall/nameplateHonorWallUpdate` | `vmkneqpo.amkwslxt() : rmdnweqx<akwqpsfx<dyhsfjxt>>` |
| `POST` | `user/relation/follow` | `vmkneqpo.aynpsbtu() : rmdnweqx<iamdkhob.cmnpsoju<idwesgbx>>` |
| `POST` | `user/honorWall/rideHonorWallUpdate` | `vmkneqpo.cdykepjx() : rmdnweqx<akwqpsfx<ryqsgofu>>` |
| `POST` | `user/honorWall/medalHonorWallDetail` | `vmkneqpo.cdykhepx() : rmdnweqx<akwqpsfx<vakesoft>>` |
| `POST` | `user/black/blockStatus/{userId}` | `vmkneqpo.chnesblu() : rmdnweqx<akwqpsfx<rayksgxt>>` |
| `POST` | `user/notify/notifyList` | `vmkneqpo.cmdhsobu() : rmdnweqx<iamdkhob.cmnpsoju<icdkqoxt>>` |
| `POST` | `user/black/checkUserRelation` | `vmkneqpo.cnwepblu() : rmdnweqx<akwqpsfx<ivacdwgj>>` |
| `POST` | `user/notify/officialNotifyList` | `vmkneqpo.dhnpfblu() : rmdnweqx<akwqpsfx<rdwepgjb>>` |
| `POST` | `user/cp/detail/cpHandle` | `vmkneqpo.dkhefjbx() : rmdnweqx<akwqpsfx<Object>>` |
| `POST` | `user/cp/rank/cpRank` | `vmkneqpo.dnqpsglx() : rmdnweqx<akwqpsfx<rcwepsjb>>` |
| `POST` | `user/setting/feedback` | `vmkneqpo.dnwesjlx() : rmdnweqx<iamdkhob.cmnpsoju<Object>>` |
| `POST` | `user/black/blockList` | `vmkneqpo.dyhsfjxt() : rmdnweqx<iamdkhob.cmnpsoju<icmdnblx>>` |
| `POST` | `user/honorWall/medalHonorWallInfo` | `vmkneqpo.hnqsgjbt() : rmdnweqx<akwqpsfx<icmykgfx>>` |
| `POST` | `user/black/unBlockUser` | `vmkneqpo.iacmhnbl() : rmdnweqx<iamdkhob.cmnpsoju<Object>>` |
| `POST` | `user/cp/rank/firstCpRank` | `vmkneqpo.iadhwegf() : rmdnweqx<akwqpsfx<cmkwpsfu>>` |
| `POST` | `user/banner/boot` | `vmkneqpo.iamywgbx() : rmdnweqx<akwqpsfx<List<ivhgbltu>>>` |
| `POST` | `user/relation/followers` | `vmkneqpo.icweqftu() : rmdnweqx<iamdkhob.cmnpsoju<rhqgofbl>>` |
| `POST` | `user/badge/showBadgeWithNumber` | `vmkneqpo.idhweqsl() : rmdnweqx<akwqpsfx<Map<String, Integer>>>` |
| `POST` | `user/black/blockUser` | `vmkneqpo.ikhnpslt() : rmdnweqx<iamdkhob.cmnpsoju<Object>>` |
| `POST` | `user/image/userVideo` | `vmkneqpo.ikhwpfjl() : rmdnweqx<akwqpsfx<iamdkhob.myweqsfj>>` |
| `POST` | `user/honorWall/nameplateHonorWallInfo` | `vmkneqpo.imdpgltu() : rmdnweqx<akwqpsfx<cmhnepox>>` |
| `POST` | `user/honorWall/avatarFrameHonorWallInfo` | `vmkneqpo.imdwqblu() : rmdnweqx<akwqpsfx<iamdkhob.rcwepsjb>>` |
| `POST` | `user/setRankingListHiddenSwitch` | `vmkneqpo.imepsfbx() : rmdnweqx<akwqpsfx<Object>>` |
| `POST` | `user/honorWall/isOpen` | `vmkneqpo.irdyhqob() : rmdnweqx<akwqpsfx<vayhefxu>>` |
| `POST` | `user/cp/hasCpUIds` | `vmkneqpo.irkhnesg() : rmdnweqx<akwqpsfx<idynwqps>>` |
| `POST` | `user/search` | `vmkneqpo.irmneolu() : rmdnweqx<akwqpsfx<cmywepol>>` |
| `POST` | `user/honorWall/nameplateHonorWallDetail` | `vmkneqpo.irneqjbt() : rmdnweqx<akwqpsfx<dyhsfjxt>>` |
| `POST` | `user/cancelAccountApply` | `vmkneqpo.ivhnwsfx() : rmdnweqx<akwqpsfx<Object>>` |
| `POST` | `user/banner/list` | `vmkneqpo.ivrchsgj() : rmdnweqx<akwqpsfx<List<ivhgbltu>>>` |
| `POST` | `user/userSignEndTime` | `vmkneqpo.ivrcnsfu() : rmdnweqx<akwqpsfx<imdkhjlx>>` |
| `POST` | `user/image/userAlbum` | `vmkneqpo.ivrynwep() : rmdnweqx<akwqpsfx<ircmdwst>>` |
| `POST` | `user/badge/touchBadge` | `vmkneqpo.mdkepoxu() : rmdnweqx<akwqpsfx<Object>>` |
| `POST` | `user/info/complaint` | `vmkneqpo.mkhqofbl() : rmdnweqx<iamdkhob.cmnpsoju<Object>>` |
| `POST` | `user/privacySetting/privacySettingUpdate` | `vmkneqpo.mynwsgxu() : rmdnweqx<akwqpsfx<Object>>` |
| `POST` | `user/getUserOnlineStatusV2` | `vmkneqpo.nqpsjbxu() : rmdnweqx<akwqpsfx<List<rcdynqst.vmkneqpo>>>` |
| `POST` | `user/privacySetting/privacySettingInfo` | `vmkneqpo.rahweqgl() : rmdnweqx<akwqpsfx<vdwqojbx>>` |
| `POST` | `user/setting/updateNotifyConfig` | `vmkneqpo.rakeqpfl() : rmdnweqx<iamdkhob.cmnpsoju<Object>>` |
| `POST` | `user/cp/cpConfItems` | `vmkneqpo.rayksgxt() : rmdnweqx<akwqpsfx<List<rcmqpgjt.irayejlu>>>` |
| `POST` | `user/getUserOverallRankingList` | `vmkneqpo.raynpgjl() : rmdnweqx<iamdkhob.cmnpsoju<rweobxtu>>` |
| `POST` | `user/honorWall/medalHonorWallUpdate` | `vmkneqpo.rcmdsgjl() : rmdnweqx<akwqpsfx<vakesoft>>` |
| `POST` | `user/cp/cpRecords` | `vmkneqpo.rcmobxtu() : rmdnweqx<akwqpsfx<rcmqpgjt.cmhnepox>>` |
| `POST` | `user/setting/checkUpdate` | `vmkneqpo.rcmqpgjt() : rmdnweqx<iamdkhob.cmnpsoju<CheckAppUpdateBean>>` |
| `POST` | `user/honorWall/avatarFrameHonorWallUpdate` | `vmkneqpo.rcnqpjxt() : rmdnweqx<akwqpsfx<irmysgfb>>` |
| `POST` | `user/uploadVideo` | `vmkneqpo.rdknofjb() : rmdnweqx<akwqpsfx<Object>>` |
| `POST` | `user/black/checkBeforeSendMessage` | `vmkneqpo.rdywejbl() : rmdnweqx<akwqpsfx<vmdynsjx>>` |
| `POST` | `user/cp/detail/cpRelieve` | `vmkneqpo.rhqgofbl() : rmdnweqx<akwqpsfx<Object>>` |
| `POST` | `user/checkin/detail` | `vmkneqpo.rmkwqpsb() : rmdnweqx<akwqpsfx<SignTaskListBean>>` |
| `POST` | `user/cancelAccount` | `vmkneqpo.rmweqojx() : rmdnweqx<akwqpsfx<Object>>` |
| `POST` | `user/notify/markRead` | `vmkneqpo.rmysgjbx() : rmdnweqx<iamdkhob.cmnpsoju<Object>>` |
| `POST` | `user/info/improveUserInfo` | `vmkneqpo.rweobxtu() : rmdnweqx<iamdkhob.cmnpsoju<Object>>` |

### 2) Voice/Audio Room, Mic & PK (52)
| Method | Endpoint / URL | Caller / Contract |
| --- | --- | --- |
| `POST` | `live/mic/reject` | `vmkneqpo.acdywgoj() : rmdnweqx<akwqpsfx<Object>>` |
| `POST` | `voice-room/mic/down` | `vmkneqpo.acmyhwqu() : rmdnweqx<akwqpsfx<Object>>` |
| `POST` | `live/mic/status` | `vmkneqpo.adhwqgfj() : rmdnweqx<akwqpsfx<ryheqgbt.vmkneqpo>>` |
| `POST` | `voice-room/pk/roomPkResult` | `vmkneqpo.adynwesg() : rmdnweqx<akwqpsfx<PkResultResponse>>` |
| `POST` | `live/mic/clearRequests` | `vmkneqpo.ameqpsol() : rmdnweqx<akwqpsfx<Object>>` |
| `POST` | `voice-room/pk/roomPkState` | `vmkneqpo.ayhpflxt() : rmdnweqx<akwqpsfx<RoomPkStateBean>>` |
| `POST` | `voice-room/voice/room/privilege/market/items/pageMallItem` | `vmkneqpo.cmdkheqj() : rmdnweqx<akwqpsfx<iveqsgju>>` |
| `POST` | `voiceroom/voiceRoomBackground/uploadCustomizedBg` | `vmkneqpo.cmdkqsjb() : rmdnweqx<akwqpsfx<acyesfbt>>` |
| `POST` | `voice-room/voice/room/privilege/market/items/payItem` | `vmkneqpo.cmkhnwgf() : rmdnweqx<akwqpsfx<BuyBaseResponse>>` |
| `POST` | `voice-room/mic/muteUser` | `vmkneqpo.cmkhwflx() : rmdnweqx<akwqpsfx<Object>>` |
| `POST` | `live/mic/selfControl` | `vmkneqpo.icdkwqgj() : rmdnweqx<akwqpsfx<Object>>` |
| `POST` | `voiceroom/voiceRoomBackground/listV2` | `vmkneqpo.icdwojbx() : rmdnweqx<akwqpsfx<irdhweju>>` |
| `POST` | `live/mic/request` | `vmkneqpo.icmdnblx() : rmdnweqx<akwqpsfx<SRQueueChatResult>>` |
| `POST` | `voice-room/pk/roomPkRecordList` | `vmkneqpo.idykesfl() : rmdnweqx<akwqpsfx<vmdpfblx>>` |
| `POST` | `voice-room/mic/request/process` | `vmkneqpo.idywqpfx() : rmdnweqx<akwqpsfx<Object>>` |
| `POST` | `live/mic/kickUser` | `vmkneqpo.ihpsofjb() : rmdnweqx<akwqpsfx<Object>>` |
| `POST` | `voice-room/mic/unBanMuteUser` | `vmkneqpo.imdhwpsu() : rmdnweqx<akwqpsfx<Object>>` |
| `POST` | `voice-room/mic/upV4` | `vmkneqpo.imynwpfb() : rmdnweqx<akwqpsfx<iamdwpsu>>` |
| `POST` | `voice-room/mic/request/cancel` | `vmkneqpo.ircdnsgj() : rmdnweqx<akwqpsfx<Object>>` |
| `POST` | `voice-room/pk/updatePkModelState` | `vmkneqpo.irwqpotu() : rmdnweqx<akwqpsfx<Object>>` |
| `POST` | `voiceroom/voiceRoomBackground/getCustomizedBgConfig` | `vmkneqpo.ivaepsbu() : rmdnweqx<akwqpsfx<irmneolu>>` |
| `POST` | `live/mic/switchMode` | `vmkneqpo.ivdyfjbu() : rmdnweqx<akwqpsfx<Object>>` |
| `POST` | `voice-room/mic/open` | `vmkneqpo.ivmdgbtu() : rmdnweqx<akwqpsfx<Object>>` |
| `POST` | `voice-room/mic/request/up` | `vmkneqpo.ivmyhnfx() : rmdnweqx<akwqpsfx<Object>>` |
| `POST` | `live/mic/invite/reject` | `vmkneqpo.mdeqsofl() : rmdnweqx<akwqpsfx<Object>>` |
| `POST` | `live/mic/invite/users` | `vmkneqpo.mdyngblx() : rmdnweqx<akwqpsfx<ShowRoomInviteMicUserResponse>>` |
| `POST` | `voice-room/mic/invite/process` | `vmkneqpo.mhneqsgj() : rmdnweqx<akwqpsfx<Object>>` |
| `POST` | `voice-room/mic/switch/num` | `vmkneqpo.mknwqslu() : rmdnweqx<akwqpsfx<Object>>` |
| `POST` | `voice-room/mic/lock` | `vmkneqpo.myweqsfj() : rmdnweqx<akwqpsfx<Object>>` |
| `POST` | `voice-room/mic/request/list` | `vmkneqpo.nesgojbt() : rmdnweqx<akwqpsfx<ApplyUpMicListResponse>>` |
| `POST` | `voice-room/pk/startRoomPK` | `vmkneqpo.racmeofx() : rmdnweqx<akwqpsfx<Object>>` |
| `POST` | `live/mic/invite/accept` | `vmkneqpo.rchweqso() : rmdnweqx<akwqpsfx<Object>>` |
| `POST` | `voice-room/mic/unLock` | `vmkneqpo.rckqsjxt() : rmdnweqx<akwqpsfx<Object>>` |
| `POST` | `live/mic/ownerControl` | `vmkneqpo.rcmynsbx() : rmdnweqx<akwqpsfx<Object>>` |
| `POST` | `voice-room/mic/close` | `vmkneqpo.rdyhnsfb() : rmdnweqx<akwqpsfx<Object>>` |
| `POST` | `voice-room/pk/devoteRankList` | `vmkneqpo.rhnepgbx() : rmdnweqx<akwqpsfx<List<PkDevoteRankListResponse>>>` |
| `POST` | `live/mic/invite` | `vmkneqpo.rwefjblt() : rmdnweqx<akwqpsfx<Object>>` |
| `POST` | `voice-room/voice/room/privilege/market/items/listMineKnapsackItem` | `vmkneqpo.rykhwqjx() : rmdnweqx<akwqpsfx<ArrayList<MallBean>>>` |
| `POST` | `voice-room/mic/request/list/clear` | `vmkneqpo.rynwpftu() : rmdnweqx<akwqpsfx<Object>>` |
| `POST` | `live/mic/upUser` | `vmkneqpo.vacdeqpu() : rmdnweqx<akwqpsfx<Object>>` |
| `POST` | `live/mic/summary` | `vmkneqpo.vacdkhel() : rmdnweqx<akwqpsfx<ryheqgbt.ameqpsol>>` |
| `POST` | `live/mic/switchType` | `vmkneqpo.vcdqsofu() : rmdnweqx<akwqpsfx<Object>>` |
| `POST` | `live/mic/down` | `vmkneqpo.vcdynjbx() : rmdnweqx<akwqpsfx<Object>>` |
| `POST` | `live/mic/requestList` | `vmkneqpo.vchwpfbl() : rmdnweqx<akwqpsfx<SRQueueChatResult>>` |
| `POST` | `voice-room/mic/invite` | `vmkneqpo.vcnesofj() : rmdnweqx<akwqpsfx<Object>>` |
| `POST` | `voice-room/mic/invite/list` | `vmkneqpo.vdykwoxt() : rmdnweqx<akwqpsfx<InviteUpMicListResponse>>` |
| `POST` | `voiceroom/voiceRoomBackground/list` | `vmkneqpo.vmdpfblx() : rmdnweqx<akwqpsfx<rakeqpfl>>` |
| `POST` | `voice-room/mic/downUser` | `vmkneqpo.vmnepjlt() : rmdnweqx<akwqpsfx<Object>>` |
| `POST` | `voice-room/pk/pkDuration` | `vmkneqpo.vrhesgjx() : rmdnweqx<akwqpsfx<List<radkhqsb>>>` |
| `POST` | `voice-room/mic/kickUser` | `vmkneqpo.vrhpsglx() : rmdnweqx<akwqpsfx<Object>>` |
| `POST` | `live/mic/cancelRequest` | `vmkneqpo.vynepslt() : rmdnweqx<akwqpsfx<Object>>` |
| `POST` | `voice-room/micMode/micModeType` | `vmkneqpo.ykwqsoxt() : rmdnweqx<akwqpsfx<List<MicModeWithGroupBean>>>` |

### General / Other (22)
| Method | Endpoint / URL | Caller / Contract |
| --- | --- | --- |
| `POST` | `data/translate` | `cmnpsoju.ameqpsol() : rmdnweqx<iamdkhob.cmnpsoju<imykhjxu>>` |
| `GET` | `notif/unreadCount` | `cmnpsoju.rayksgxt() : rmdnweqx<iamdkhob.cmnpsoju<rmkwqpsb>>` |
| `HTTP` | `strValueOf/200` | `EdUserInfoOtherFragment` |
| `HTTP` | `path/xlog/` | `LogUtilsLifecycle` |
| `HTTP` | `getGraphApiVersion/dialog/` | `rweobxtu` |
| `POST` | `app/start/info` | `vmkneqpo.akwqpsfx() : rmdnweqx<akwqpsfx<icknpfbx>>` |
| `POST` | `app/bootIndexInfo` | `vmkneqpo.iadpbltu() : rmdnweqx<iamdkhob.cmnpsoju<vmnepjlt>>` |
| `POST` | `appLog/list/report` | `vmkneqpo.irmejlxu() : rmdnweqx<akwqpsfx<Object>>` |
| `POST` | `tos/tosBatchUploadUrls` | `vmkneqpo.ivdykwfb() : Object` |
| `POST` | `google/consumeGoogleIAP` | `vmkneqpo.ivrckeoj() : rmdnweqx<iamdkhob.cmnpsoju<PayInfoResponse>>` |
| `POST` | `game/listV3` | `vmkneqpo.ivywesgo() : rmdnweqx<iamdkhob.cmnpsoju<GameGroupResponse>>` |
| `POST` | `game/listV2` | `vmkneqpo.iykwgfbx() : rmdnweqx<iamdkhob.cmnpsoju<GameResponse>>` |
| `POST` | `game/customInfo` | `vmkneqpo.racgoblu() : rmdnweqx<iamdkhob.cmnpsoju<iamdkhob.akwqpsfx>>` |
| `POST` | `dictData/getByDataType` | `vmkneqpo.rdyhnpjl() : rmdnweqx<akwqpsfx<List<rmykpgbt>>>` |
| `POST` | `app/dialog/list` | `vmkneqpo.rmykpgbt() : rmdnweqx<akwqpsfx<List<rmwqpsgb>>>` |
| `POST` | `app/config/system` | `vmkneqpo.ryqsgofu() : rmdnweqx<iamdkhob.cmnpsoju<WelcomeSplashBean>>` |
| `POST` | `common/getSystemConfig` | `vmkneqpo.vdneqflu() : rmdnweqx<akwqpsfx<acmynblt>>` |
| `POST` | `timeStamp/countdown` | `vmkneqpo.vhwegflt() : rmdnweqx<akwqpsfx<acdnwqpo>>` |
| `POST` | `appLog/upload/notify` | `vmkneqpo.vmyhefxt() : rmdnweqx<akwqpsfx<Object>>` |
| `POST` | `country/list` | `vmkneqpo.vrdkeqsj() : rmdnweqx<iamdkhob.cmnpsoju<List<SelectCountryBean>>>` |
| `POST` | `game/infoV2` | `vmkneqpo.vrdkhpbx() : rmdnweqx<iamdkhob.cmnpsoju<iamdkhob.irdyhqob>>` |
| `POST` | `country/countryTagGroup` | `vmkneqpo.vrykwjbx() : rmdnweqx<akwqpsfx<List<dsofjblt>>>` |

### 9) Wallet, Recharge & Agency (20)
| Method | Endpoint / URL | Caller / Contract |
| --- | --- | --- |
| `POST` | `wallet/diamond2Gold/diamond2Coins` | `vmkneqpo.akhnglxt() : rmdnweqx<akwqpsfx<List<vayknqxu>>>` |
| `GET` | `wallet/diamond/agentExchange/conf` | `vmkneqpo.amdnobxt() : rmdnweqx<akwqpsfx<cykhnqbl>>` |
| `POST` | `wallet/diamond/agentExchange/exchange` | `vmkneqpo.cmkqpolu() : rmdnweqx<akwqpsfx<rwefjblt>>` |
| `POST` | `wallet/diamond/withdraw` | `vmkneqpo.cykqpgfx() : rmdnweqx<akwqpsfx<Object>>` |
| `POST` | `wallet/diamond/withdrawBeforeCheck` | `vmkneqpo.dkqsgfxu() : rmdnweqx<akwqpsfx<AgencyWithdrawBeforeCheckResponse>>` |
| `POST` | `recharge/priceList` | `vmkneqpo.iamhqsgx() : rmdnweqx<iamdkhob.cmnpsoju<List<PriceListBean>>>` |
| `POST` | `agent/give/gold` | `vmkneqpo.icmdkgjl() : rmdnweqx<akwqpsfx<Object>>` |
| `POST` | `wallet/gold/queryCoinsDetails` | `vmkneqpo.icmykwof() : rmdnweqx<akwqpsfx<cyhsgfjx>>` |
| `POST` | `wallet/withdraw/selectedWithdrawWay` | `vmkneqpo.ihqpsolt() : rmdnweqx<akwqpsfx<AgencyWithdrawWayListResponse>>` |
| `POST` | `wallet/diamond2Gold/exchange` | `vmkneqpo.imyejlxu() : rmdnweqx<akwqpsfx<List<vayknqxu>>>` |
| `POST` | `pay/createPayOrder` | `vmkneqpo.irahqgxt() : rmdnweqx<iamdkhob.cmnpsoju<rcmqpgjt.icmdnblx>>` |
| `POST` | `wallet/withdraw/withdrawWay` | `vmkneqpo.ircdyhwx() : rmdnweqx<akwqpsfx<List<AgencyWithdrawWayListResponse>>>` |
| `POST` | `wallet/diamond/transferBeforeCheck` | `vmkneqpo.ivhgbltu() : rmdnweqx<akwqpsfx<AgencyTransferBeforeCheckResponse>>` |
| `POST` | `wallet/diamond/queryDiamondDetails` | `vmkneqpo.ivrmdqbx() : rmdnweqx<akwqpsfx<cyhsgfjx>>` |
| `POST` | `wallet/userWallet` | `vmkneqpo.ivyqsobu() : rmdnweqx<akwqpsfx<cdykhepx>>` |
| `POST` | `wallet/withdraw/saveWithdrawWayConfig` | `vmkneqpo.ksgojbtu() : rmdnweqx<akwqpsfx<Object>>` |
| `POST` | `recharge/priceChannelList` | `vmkneqpo.rahnofbx() : rmdnweqx<iamdkhob.cmnpsoju<List<PriceListBean>>>` |
| `POST` | `charge/getFirstReward` | `vmkneqpo.rmkhwesl() : rmdnweqx<akwqpsfx<FirstRechargeResponse>>` |
| `POST` | `wallet/diamond/transfer` | `vmkneqpo.rmwflxtu() : rmdnweqx<akwqpsfx<Object>>` |
| `POST` | `wallet/withdraw/priceList` | `vmkneqpo.vrmkqplx() : rmdnweqx<akwqpsfx<List<AgencyWithdrawPriceListResponse>>>` |

### 11) Rankings, Events & H5 Pages (17)
| Method | Endpoint / URL | Caller / Contract |
| --- | --- | --- |
| `POST` | `activity/inviteReward/pageInviteReward` | `vmkneqpo.achqslxu() : rmdnweqx<akwqpsfx<mykqpfbt>>` |
| `POST` | `activity/invite/getUserInviteInfo` | `vmkneqpo.acynesft() : rmdnweqx<akwqpsfx<rhneqgoj>>` |
| `POST` | `appLog/upload/preSign` | `vmkneqpo.cneqgoft() : rmdnweqx<akwqpsfx<keqpflxu>>` |
| `POST` | `activity/getActivityDesc` | `vmkneqpo.idwesgbx() : rmdnweqx<akwqpsfx<vdneqflu>>` |
| `POST` | `ranking/getPrePkWeekRankingData` | `vmkneqpo.irkhwblu() : rmdnweqx<akwqpsfx<cyhsoblu>>` |
| `POST` | `ranking/getPkOverallRankingList` | `vmkneqpo.ivdwsofx() : rmdnweqx<akwqpsfx<ivrmhwsb>>` |
| `POST` | `appLog/task/pending` | `vmkneqpo.ivradqsx() : rmdnweqx<akwqpsfx<List<imykhjxu>>>` |
| `POST` | `activity/getActivityRewardRecord` | `vmkneqpo.ivramyku() : rmdnweqx<akwqpsfx<List<cmdkqsjb>>>` |
| `POST` | `activity/invite/getInviteUserDesc` | `vmkneqpo.neqsfblt() : rmdnweqx<akwqpsfx<rdheqgof>>` |
| `POST` | `banner/activityList` | `vmkneqpo.racdwequ() : rmdnweqx<akwqpsfx<chnesblu>>` |
| `POST` | `activity/invite/getInviteRewardDesc` | `vmkneqpo.raknwepj() : rmdnweqx<akwqpsfx<iamdjlxu>>` |
| `POST` | `activity/invite/inputInviteCode` | `vmkneqpo.rcdywqpf() : rmdnweqx<akwqpsfx<Object>>` |
| `POST` | `ranking/getTodayPkRankingData` | `vmkneqpo.rchnweps() : rmdnweqx<akwqpsfx<icdyhqxu>>` |
| `POST` | `activity/getActivityList` | `vmkneqpo.rmeqpgot() : rmdnweqx<akwqpsfx<List<irwesfbx>>>` |
| `POST` | `ranking/getPkRewardConfigInfo` | `vmkneqpo.vdkepflu() : rmdnweqx<akwqpsfx<PkRewardConfigInfoResponse>>` |
| `POST` | `activity/invite/pageInviteUsers` | `vmkneqpo.vramwqsf() : rmdnweqx<akwqpsfx<vrykheou>>` |
| `POST` | `app/pageEvent/report` | `vmkneqpo.vrkhwsfx() : rmdnweqx<akwqpsfx<Object>>` |

### 1) Auth, Account & Security (14)
| Method | Endpoint / URL | Caller / Contract |
| --- | --- | --- |
| `POST` | `user/loginMethod/facebook` | `cmnpsoju.ivramyku() : rmdnweqx<iamdkhob.cmnpsoju<Object>>` |
| `POST` | `user/loginMethod` | `vmkneqpo.cmywepol() : rmdnweqx<iamdkhob.cmnpsoju<ameqpsol>>` |
| `POST` | `user/password/setPassword` | `vmkneqpo.iamdjlxu() : rmdnweqx<akwqpsfx<Object>>` |
| `POST` | `voice-room/conf/password/set` | `vmkneqpo.icmykgfx() : rmdnweqx<akwqpsfx<Object>>` |
| `POST` | `user/loginMethod/bindGoogle` | `vmkneqpo.imdkhjlx() : rmdnweqx<iamdkhob.cmnpsoju<Object>>` |
| `POST` | `googleIntegrity/decodeIntegrityToken` | `vmkneqpo.iramdesf() : rmdnweqx<iamdkhob.cmnpsoju<iadhwegf>>` |
| `POST` | `user/login/visitor` | `vmkneqpo.irayqsjb() : rmdnweqx<iamdkhob.cmnpsoju<cdhnwfbx>>` |
| `POST` | `voice-room/rtc/refresh/tokenV3` | `vmkneqpo.radkhqsb() : rmdnweqx<akwqpsfx<rmysgjbx>>` |
| `POST` | `voice-room/conf/password/clear` | `vmkneqpo.rayhgolt() : rmdnweqx<akwqpsfx<Object>>` |
| `POST` | `user/info/updateUserPhoneOrEmail` | `vmkneqpo.rkhwpsfu() : rmdnweqx<akwqpsfx<Object>>` |
| `POST` | `live/room/rtc/refresh/token` | `vmkneqpo.vacysoft() : rmdnweqx<akwqpsfx<rmysgjbx>>` |
| `POST` | `user/login/google` | `vmkneqpo.vranwfxu() : rmdnweqx<iamdkhob.cmnpsoju<cdhnwfbx>>` |
| `POST` | `user/password/editPassword` | `vmkneqpo.vrmdykex() : rmdnweqx<akwqpsfx<Object>>` |
| `POST` | `user/login/password/v2` | `vmkneqpo.vrmyqpof() : rmdnweqx<iamdkhob.cmnpsoju<cdhnwfbx>>` |

### 6) Gifts, Backpack & SVGA (7)
| Method | Endpoint / URL | Caller / Contract |
| --- | --- | --- |
| `POST` | `gift/send/gift` | `vmkneqpo.cmykqsjt() : rmdnweqx<akwqpsfx<iadpbltu>>` |
| `POST` | `user/honorWall/giftHonorWallDesc` | `vmkneqpo.cwegjlxu() : rmdnweqx<akwqpsfx<ircdkpjt>>` |
| `POST` | `user/honorWall/giftHonorWallInfo` | `vmkneqpo.dyheoblu() : rmdnweqx<akwqpsfx<irayejlu>>` |
| `POST` | `gift/list` | `vmkneqpo.ivdwqpsb() : rmdnweqx<akwqpsfx<VoiceRoomGiftBean>>` |
| `POST` | `user/honorWall/giftHonorWallUpdate` | `vmkneqpo.ramkhnpb() : rmdnweqx<akwqpsfx<ircdkpjt>>` |
| `POST` | `user/honorWall/giftHonorWallSupporters` | `vmkneqpo.vrqpsfbx() : rmdnweqx<akwqpsfx<ArrayList<imynwpfb>>>` |
| `POST` | `gift/backpack/giftBackpackGiftList` | `vmkneqpo.vrwepgxt() : rmdnweqx<akwqpsfx<ArrayList<VoiceRoomGiftBean.VoiceRoomGiftBeanItem.GiftDisplayVO>>>` |

### 7) Store (Frames, Entrances & Themes) (2)
| Method | Endpoint / URL | Caller / Contract |
| --- | --- | --- |
| `POST` | `user/cp/detail/cpPropose` | `vmkneqpo.icdysgbt() : rmdnweqx<akwqpsfx<Object>>` |
| `POST` | `user/data/car/info` | `vmkneqpo.vdhwpolx() : rmdnweqx<akwqpsfx<CarInfoResponse>>` |

### 4) VIP & Noble System (2)
| Method | Endpoint / URL | Caller / Contract |
| --- | --- | --- |
| `POST` | `user/vip/conf/groupByNameVipConf` | `vmkneqpo.iraweftu() : rmdnweqx<akwqpsfx<List<VoiceRoomVipResponse>>>` |
| `POST` | `user/userVip/buyVip` | `vmkneqpo.rchwesbt() : rmdnweqx<akwqpsfx<BuyBaseResponse>>` |

### Real-Time Socket / IM (1)
| Method | Endpoint / URL | Caller / Contract |
| --- | --- | --- |
| `WS` | `wss://ws.%s/voice-ws/` | `SwitchDomainDialog$testDomain$1` |

### 5) Bombs, LuckyBoxes & Games (1)
| Method | Endpoint / URL | Caller / Contract |
| --- | --- | --- |
| `POST` | `gift/lucky/reward/detail` | `vmkneqpo.vrdkwego() : rmdnweqx<akwqpsfx<LuckyRewardDetailResponse>>` |

---

## 3. أحداث الزمن الحقيقي والغرف (WebSocket / IM Attachments & Switch Dispatchers)
| الكلاس / الحدث | الدور في الخلفية | الحقول / المعرفات |
| --- | --- | --- |
| `GiftLevelTransitionAnimManager$playLevelUpgradeAnimation$1` | Gift / Barrage Broadcast | - |
| `BarrageTextAttachment` | IM / Socket Payload | - |
| `EnterRoomAttachment` | Room Join / Exit / Settings | - |
| `LiveDashboardAttachment` | IM / Socket Payload | - |
| `MicCharmValueAttachment` | Mic Seat Queue & Lock/Mute | - |
| `MicInviteAttachment` | Mic Seat Queue & Lock/Mute | - |
| `MicModeInfoAttachment` | Mic Seat Queue & Lock/Mute | - |
| `QuitRoomAttachment` | Room Join / Exit / Settings | - |
| `RoomRankingChangeAttachment` | Room Join / Exit / Settings | goldValue: String, rank: Integer, roomId: String |
| `SRAgreeConnectAttachment` | IM / Socket Payload | - |
| `SRCancelMicAttachment` | Mic Seat Queue & Lock/Mute | - |
| `SRCelebrationFullScreenAnimAttachment` | IM / Socket Payload | - |
| `SRClearConnectAttachment` | IM / Socket Payload | - |
| `SRCloseConnectAttachment` | IM / Socket Payload | - |
| `SRDisconnectConnectAttachment` | IM / Socket Payload | - |
| `SRGameWinGoldBubbleAttachment` | IM / Socket Payload | - |
| `SRGameWinGoldMsgAttachment` | IM / Socket Payload | - |
| `SRMuteMicTypeAttachment` | Mic Seat Queue & Lock/Mute | - |
| `SROpenConnectAttachment` | IM / Socket Payload | - |
| `SRRejectMicAttachment` | Mic Seat Queue & Lock/Mute | - |
| `SRRequestMicConnectAttachment` | Mic Seat Queue & Lock/Mute | - |
| `SRRoomActLevelUpGradeAttachment` | Room Join / Exit / Settings | head: String, headCustomized: Boolean, headResourceType: String, vipLevel: String, activityCoverCompletedAfter: String |
| `SRRoomActProgressAttachment` | Room Join / Exit / Settings | activityGearCompletedDiamondNum: String, activityGearDiamondNum: String, activityGearProgress: String, currentActIndex: Integer |
| `SRRoomActStartAttachment` | Room Join / Exit / Settings | - |
| `SRRoomActStopAttachment` | Room Join / Exit / Settings | - |
| `SRSwitchMicTypeAttachment` | Mic Seat Queue & Lock/Mute | - |
| `SendGiftAllRoomAttachment` | Gift / Barrage Broadcast | - |
| `SendGiftAttachment` | Gift / Barrage Broadcast | - |
| `SendGiftLuckyGiftAttachment` | Gift / Barrage Broadcast | allTimesAr: String, allTimesEn: String, animeLevel: String, arBannerScreenUrl: String, avatar: String |
| `SendGiftLuckyGiftNormalAttachment` | Gift / Barrage Broadcast | allTimesAr: String, allTimesEn: String, animeLevel: String, avatar: String, giftId: Integer |
| `SendGiftRoomAttachment` | Gift / Barrage Broadcast | - |
| `UpdateLiveAttachment` | IM / Socket Payload | - |
| `UpdateRoomAttachment` | Room Join / Exit / Settings | roomInfo: C٠٠٤٤vmkneqpo, announcement: String, bgType: String, cover: String, imageUrl: String |
| `UserSendEmojiAttachment` | IM / Socket Payload | emojiResourceType: String, emojiType: String, emojiUrl: String, randomResultResourceUrl: String, userId: String |
| `ShowRoomNimAttachment` | Room Join / Exit / Settings | - |
| `ShowRoomNimBarrageTextAttachment` | Room Join / Exit / Settings | - |
| `ShowRoomNimUserSendEmojiAttachment` | Room Join / Exit / Settings | - |
| `AgreeApplyUpMicAttachment` | Mic Seat Queue & Lock/Mute | inviteMicNum: Integer, inviteRoomId: String, userId: String |
| `ApplyUpMicAttachment` | Mic Seat Queue & Lock/Mute | - |
| `BalootGameCostChangeAttachment` | IM / Socket Payload | - |
| `BroadcastAttachment` | IM / Socket Payload | - |
| `CPProposeInviteAttachment` | IM / Socket Payload | beInUid: String, beInUserAvatar: String, beInUserName: String, countDown: Long, inUid: String |
| `CelebrationFullScreenAnimAttachment` | IM / Socket Payload | - |
| `ChangeRoomUserIdentityAttachment` | Room Join / Exit / Settings | identity: String, operationName: String, roomName: String |
| `GamePlayStatusChangeAttachment` | IM / Socket Payload | status: String |
| `GameReadyStatusChangeAttachment` | IM / Socket Payload | - |
| `GameWinGoldBubbleAttachment` | IM / Socket Payload | - |
| `GameWinGoldMsgAttachment` | IM / Socket Payload | - |
| `InviteUpMicAttachment` | Mic Seat Queue & Lock/Mute | inviteMicNum: Integer, inviteRoomId: String, nickName: String, userId: String |
| `MicInfoAttachment` | Mic Seat Queue & Lock/Mute | - |

### جداول أكواد الرسائل (`switch` Cases المستعادة من `dexlib2` / الكود)
| الموزّع (`Dispatcher`) | أرقام الحالات (`case`) | المعالجات أو مفاتيح JSON |
| --- | --- | --- |
| `rmdnweqx.vmkneqpo()` | `2, 3, 4, 5, 6, 7` | - |
| `adhwqgfj_vmkneqpo.vmkneqpo()` | `3585, 3586, 3587, 3588` | - |
| `ivramyku.run()` | `0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23` | icdkqoxt.vmkneqpo, ihpsofjb.rayksgxt.cmnpsoju |
| `vmkneqpo.run()` | `0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23` | AtomicBoolean.set, AtomicBoolean.get |
| `vmkneqpo.adhwqgfj()` | `1, 2, 3, 4, 5, 6` | - |
| `rayksgxt.onClick()` | `0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23` | FileAttachment.getPathForSave, cmnpsoju.cmdkheqj, vmkneqpo.vmkneqpo, BaseVoiceRoomGiftViewHolder.ameqpsol, RoomInfoV2Dialog.cmnpsoju.vmkneqpo, AgencyCreateActivity.irmysgfb, RoomBackgroundItemBean.getId, VoiceRoomBackgroundViewModel.ivramyku |
| `vmkneqpo.run()` | `0, 1` | AtomicInteger.set |
| `vrmdykex.fromBundle()` | `17, 18, 21, 22, 27` | - |
| `rayksgxt.accept()` | `24, 25, 26, 27` | VoiceRoomService.cmnpsoju.vmkneqpo, rmykpgbt.vmkneqpo, VoiceRoomService.cmnpsoju.ameqpsol, VoiceRoomInfoBean.iykwgfbx, VoiceRoomMicViewModel.irdyhqob |
| `rayksgxt.invoke()` | `7, 8, 9, 10, 11, 12, 13` | - |
| `rayksgxt.rayksgxt()` | `1, 2` | VoiceRoomPlayMusicDialog.mdkepoxu |
| `rayksgxt.transform()` | `15, 18` | - |
| `vmkneqpo.adhwqgfj()` | `27, 28, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11` | SRRoomGiftDialog.vakesoft, SRMoreUserDialog.mdkepoxu, SRMoreUserDialog.iadhwegf, SRCommonRoomInfoBean.getId, VoiceRoomUserInfoResponse.getId, SRMoreUserViewModel.vrmdykex, SRMoreUserViewModel.cmdkheqj, SRMoreUserViewModel.rmdnweqx |
| `vmkneqpo.execute()` | `6, 7, 8` | - |
| `vmkneqpo.onApplyWindowInsets()` | `1, 2` | - |
| `vmkneqpo.transform()` | `17, 18, 19, 20, 21, 22, 23, 24, 25` | - |
| `ameqpsol.accept()` | `0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23` | - |
| `ameqpsol.ameqpsol()` | `10, 14, 23` | - |
| `ameqpsol.apply()` | `9, 13, 18, 22` | - |
| `rayksgxt.run()` | `0, 1` | - |
| `vmkneqpo.run()` | `0, 1, 2, 3` | - |
| `ikhwpfjl.onClick()` | `0, 1` | - |
| `cmnpsoju.onEvent()` | `0, 1, 2, 3, 4` | BaseCustomAttachment.ameqpsol |
| `vmkneqpo.onClick()` | `0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23` | VoiceRoomGiftBean.VoiceRoomGiftBeanItem.GiftDisplayVO.rmdnweqx, ShowRoomBaseFragment.ircdkpjt, SRRoomInfoViewModel.vrmdykex, SRSetRoomNameDialog.vrahqpbl, ShowRoomChatInputDialog.vrahqpbl |
| `icmykgfx.run()` | `0, 1, 2, 3, 4, 5, 6, 7, 8, 9` | - |
| `idynwqps.adhwqgfj()` | `3, 4` | BaseFragment.vrahqpbl |
| `cmnpsoju.newThread()` | `0, 1, 2, 3, 4, 5, 6` | AtomicInteger.getAndIncrement |
| `rmdnweqx.vmkneqpo()` | `0, 1, 2, 3, 4` | - |
| `rcmdsgjl.cmdkheqj()` | `111185, 117588, 3052376, 3506395, 100313435` | EnterVoiceRoomUtils.cmnpsoju, cmnpsoju.cmdkheqj |
| `rmykpgbt.afterTextChanged()` | `0, 1, 2` | VoiceRoomChatInputDialog.iadhwegf, ShowRoomChatInputDialog.iadhwegf |

---

## 4. نماذج البيانات وجداول قاعدة البيانات المستنتجة (DTOs & DB Schema — 234)
> كل نموذج هنا يمثل عقد JSON متوقع بين التطبيق والخادم الخلفي وجدولاً مكافئاً في قاعدة البيانات.

### `CarInfoResponse` (7) Store (Frames, Entrances & Themes))
- `avatar`: `String`
- `bdlogo`: `String`
- `beautyId`: `boolean`
- `charmLevelPicUrl`: `String`
- `cuteId`: `String`
- `guildName`: `String`
- `guildRoleLogo`: `String`
- `head`: `String`
- `headType`: `String`
- `inRoom`: `Boolean`
- `isGuildMaster`: `String`
- `levelPicList`: `List<String>`
- `levelResource`: `String`
- `medals`: `List<String>`
- `nameplateList`: `List<String>`
- `noVipDefaultCoverUrl`: `String`
- `roomCover`: `String`
- `roomId`: `String`
- `userRole`: `String`
- `vipCoverUrl`: `String`
- `vipExpireDate`: `String`
- `vipLevel`: `Integer`
- `vipLevelUrl`: `String`
- `wealthLevelPicUrl`: `String`

### `LuckyBagService` (5) Bombs, LuckyBoxes & Games)
- `icdkqoxt`: `long`
- `ircmdwst`: `cmnpsoju`
- `myweqsfj`: `long`
- `rcmdsgjl`: `Long`
- `rmkwqpsb`: `boolean`
- `rmykpgbt`: `String`
- `ikhwpfjl`: `String`
- `vrmdykex`: `ArrayList`
- `irdyhqob`: `LinkedHashMap`
- `cmdkheqj`: `LinkedHashSet`
- `rmdnweqx`: `LinkedHashMap`
- `ihpsofjb`: `rachnptu`
- `vrdkhpbx`: `vmkneqpo>`
- `vryhnwqf`: `vmkneqpo>`
- `cdhnwfbx`: `vmkneqpo>`
- `rachnptu`: `rachnptu`
- `i`: `int`
- `data`: `vmkneqpo`
- `i2`: `int`
- `i3`: `int`
- `i4`: `int`
- `i5`: `int`
- `txId3`: `String`
- `j`: `long`

### `MallBean` (7) Store (Frames, Entrances & Themes))
- `cpInfo`: `CpCarBean`
- `customized`: `Boolean`
- `cuteId`: `String`
- `duringDay`: `String`
- `effectStoreId`: `String`
- `effectStoreType`: `String`
- `enableBuy`: `String`
- `expireTime`: `String`
- `expireType`: `String`
- `extendResources`: `ExtendResources`
- `id`: `String`
- `inUse`: `String`
- `isCheckout`: `Boolean`
- `isDown`: `boolean`
- `isRed`: `boolean`
- `langName`: `String`
- `leaveDay`: `String`
- `obtainChannel`: `String`
- `priceList`: `List<Price>`
- `resourceName`: `String`
- `resourceType`: `String`
- `resourceUrl`: `String`
- `sort`: `String`
- `specialEffectStatus`: `String`

### `VoiceRoomGiftBean` (6) Gifts, Backpack & SVGA)
- `bannerGoldValue`: `String`
- `diamondRate`: `String`
- `experienceRate`: `String`
- `giftDisplayVOList`: `ArrayList<GiftDisplayVO>`
- `giftType`: `String`
- `monthLuckyReward`: `String`
- `customizedAvatar`: `String`
- `customizedName`: `String`
- `descImageUrl`: `String`
- `expireTime`: `String`
- `giftIcon`: `String`
- `giftLabelIcon`: `String`
- `giftName`: `String`
- `giftNum`: `int`
- `giftValue`: `String`
- `hitType`: `Boolean`
- `id`: `Integer`
- `isTimeGiftType`: `String`
- `redirectUrl`: `String`
- `timeGiftRelId`: `String`
- `viewType`: `int`
- `weekStartGiftTier`: `Integer`
- `weekStartType`: `String`
- `weekStartUserAvatar`: `String`

### `ikhwpfjl_vmkneqpo` (1) Auth, Account & Security (JSONObject Recovered))
- `items`: `JsonKey`
- `code`: `JsonKey`
- `subcodes`: `JsonKey`
- `formattedPrice`: `JsonKey`
- `priceAmountMicros`: `JsonKey`
- `priceCurrencyCode`: `JsonKey`
- `offerIdToken`: `JsonKey`
- `offerId`: `JsonKey`
- `purchaseOptionId`: `JsonKey`
- `offerType`: `JsonKey`
- `offerTags`: `JsonKey`
- `fullPriceMicros`: `JsonKey`
- `discountDisplayInfo`: `JsonKey`
- `percentageDiscount`: `JsonKey`
- `discountAmount`: `JsonKey`
- `formattedDiscountAmount`: `JsonKey`
- `discountAmountMicros`: `JsonKey`
- `discountAmountCurrencyCode`: `JsonKey`
- `validTimeWindow`: `JsonKey`
- `startTimeMillis`: `JsonKey`
- `endTimeMillis`: `JsonKey`
- `limitedQuantityInfo`: `JsonKey`
- `maximumQuantity`: `JsonKey`
- `remainingQuantity`: `JsonKey`

### `AgencyInfoResponse` (9) Wallet, Recharge & Agency)
- `activeDays`: `String`
- `contractExpirationTime`: `String`
- `cover`: `String`
- `diamondBalance`: `String`
- `diamondBalanceConvert`: `String`
- `id`: `String`
- `introduce`: `String`
- `memberNum`: `String`
- `memberWithdraw`: `String`
- `memberWithdrawConvert`: `String`
- `monthlyAgentIncome`: `String`
- `monthlyAgentIncomeConvert`: `String`
- `monthlyDiamondTarget`: `String`
- `monthlyDiamondTargetConvert`: `String`
- `name`: `String`
- `role`: `String`
- `todayDiamondTarget`: `String`
- `todayDiamondTargetConvert`: `String`
- `totalAgentIncome`: `String`
- `totalAgentIncomeConvert`: `String`
- `totalDiamondTarget`: `String`
- `totalDiamondTargetConvert`: `String`
- `userId`: `String`

### `CallPhoneAttachment` (1) Auth, Account & Security)
- `call`: `vmkneqpo`
- `reason`: `String`
- `anchorUserId`: `Integer`
- `callCost`: `Integer`
- `callIncomeGold`: `Integer`
- `createdAt`: `String`
- `diamondIncome`: `String`
- `duration`: `Long`
- `endAt`: `String`
- `freeDuration`: `Integer`
- `fromMatch`: `Integer`
- `fromUserId`: `Integer`
- `giftCost`: `Integer`
- `goldPrice`: `Integer`
- `guildId`: `Integer`
- `hangUpType`: `Integer`
- `id`: `Integer`
- `payUserId`: `Integer`
- `roomId`: `String`
- `status`: `Integer`
- `toUserId`: `Integer`
- `type`: `Integer`

### `VoiceRoomActLevelUpGradeAttachment` (8) User Profile, Badges, Levels & Social)
- `avatar`: `String`
- `head`: `String`
- `headCustomized`: `Boolean`
- `headResourceType`: `String`
- `nickname`: `String`
- `rewardNum`: `Integer`
- `rewardPic`: `String`
- `rewardtype (rewardType)`: `String`
- `vipLevel`: `String`
- `activityCoverCompletedAfter`: `String`
- `activityCoverResourceTypeCompletedAfter`: `String`
- `activityGearCompletedPic`: `String`
- `activityGearCompletedPicBg`: `String`
- `activityGearCompletedPicBgResourceType`: `String`
- `activityGearCompletedPicResourceType`: `String`
- `activityGearDriftPic (activityGearDriftPicV2)`: `String`
- `activityGearDriftPicResourceType`: `String`
- `owner`: `VoiceRoomActLevelUpGradeBean`
- `rewardUserVOList`: `List<VoiceRoomActLevelUpGradeBean>`
- `roomId`: `String`

### `SRRoomActLevelUpGradeAttachment` (8) User Profile, Badges, Levels & Social)
- `avatar`: `String`
- `head`: `String`
- `headCustomized`: `Boolean`
- `headResourceType`: `String`
- `nickname`: `String`
- `rewardPic`: `String`
- `vipLevel`: `String`
- `activityCoverCompletedAfter`: `String`
- `activityCoverResourceTypeCompletedAfter`: `String`
- `activityGearCompletedPic`: `String`
- `activityGearCompletedPicBg`: `String`
- `activityGearCompletedPicBgResourceType`: `String`
- `activityGearCompletedPicResourceType`: `String`
- `activityGearDriftPic (activityGearDriftPicV2)`: `String`
- `activityGearDriftPicResourceType`: `String`
- `owner`: `SRRoomActLevelUpGradeBean`
- `rewardUserVOList`: `List<SRRoomActLevelUpGradeBean>`
- `roomId`: `String`

### `VoiceRoomRankingUserResponse` (11) Rankings, Events & H5 Pages)
- `avatar`: `String`
- `bdlogo`: `String`
- `gender`: `String`
- `giftValue`: `String`
- `guildName`: `String`
- `guildRoleLogo`: `String`
- `head`: `String`
- `headCustomized`: `Boolean`
- `headResourceType`: `String`
- `id`: `String`
- `isGuildMaster`: `String`
- `levelPicList`: `List<String>`
- `medals`: `List<String>`
- `nickname`: `String`
- `userStatus`: `String`
- `userType`: `String`
- `vipLevel`: `String`
- `vipLevelUrl`: `String`

### `SRCommonVideoChat` (10) Family, Club & Moments (Dynamic))
- `avatar`: `String`
- `charmValue`: `String`
- `connectionState`: `ConnectionState`
- `isHost`: `Boolean`
- `isMute`: `Boolean`
- `isVideo`: `Boolean`
- `isVideoVisible`: `Boolean`
- `liveRoomId`: `Integer`
- `nickname`: `String`
- `requestCount`: `Integer`
- `rtcRoomId`: `String`
- `rtcUserId`: `String`
- `userId`: `String`
- `userRanking`: `String`
- `waitTime`: `Long`
- `waitingTimeString`: `String`

### `SendGiftLuckyGiftAttachment` (5) Bombs, LuckyBoxes & Games)
- `allTimesAr`: `String`
- `allTimesEn`: `String`
- `animeLevel`: `String`
- `arBannerScreenUrl`: `String`
- `avatar`: `String`
- `giftIconUrl`: `String`
- `giftId`: `Integer`
- `giftSource`: `String`
- `luckyScreensList`: `List<ihpsofjb>`
- `nickname`: `String`
- `otherLangBannerScreenUrl`: `String`
- `rewardNum`: `String`
- `rewardType`: `String`
- `roomId`: `String`
- `times`: `String`
- `userId`: `String`

### `SignTaskListBean` (11) Rankings, Events & H5 Pages)
- `bigGiftConf`: `SignTaskGiftDetail`
- `checkinDetail`: `List<SignTaskCheckinDetail>`
- `consecutiveDays`: `Integer`
- `currentDayIndex`: `Integer`
- `giftConfVOS`: `List<SignTaskGiftDetail>`
- `hasClaimedExtGift`: `Boolean`
- `remddySize`: `Integer`
- `signSize`: `Integer`
- `todayIsSign`: `boolean`
- `dayIndex`: `Integer`
- `giftConf`: `SignTaskGiftDetail`
- `hasCheckin`: `Boolean`
- `isReCheckin`: `Boolean`
- `needRemddy`: `Boolean`
- `icon`: `String`
- `reCheckinCost`: `String`

### `GiftAttachment` (6) Gifts, Backpack & SVGA)
- `diamondIncome`: `String`
- `gift`: `Gift`
- `msg`: `String`
- `number`: `Integer`
- `animateResource`: `String`
- `animateType`: `Integer`
- `customizedAvatar`: `String`
- `customizedName`: `String`
- `giftType`: `String`
- `icon`: `String`
- `id`: `Integer`
- `name`: `String`
- `value`: `Integer`
- `weekStartType`: `String`
- `weekStartUsername`: `String`

### `VoiceRoomVipResponse` (4) VIP & Noble System)
- `cover`: `String`
- `coverV2`: `String`
- `day`: `String`
- `expireDate`: `String`
- `hasVip`: `String`
- `id`: `String`
- `idnentificationList`: `List<Idnentification>`
- `level`: `String`
- `name`: `String`
- `permanent`: `String`
- `price`: `String`
- `privilegeList`: `List<Privilege>`
- `renewStatus`: `boolean`
- `spanUrl`: `String`

### `LuckyRewardDetailResponse` (5) Bombs, LuckyBoxes & Games)
- `hasNext`: `boolean`
- `list`: `List<Reward>`
- `summary`: `Summary`
- `totalRewards`: `String`
- `giftIcon`: `String`
- `giftName`: `String`
- `rewardNum`: `String`
- `rewardTime`: `String`
- `rewardTimes`: `Integer`
- `luckyDays`: `String`
- `maxSingleReward`: `String`
- `monthReward`: `String`
- `rewardCount`: `String`

### `SendGiftLuckyGiftNormalAttachment` (5) Bombs, LuckyBoxes & Games)
- `allTimesAr`: `String`
- `allTimesEn`: `String`
- `animeLevel`: `String`
- `avatar`: `String`
- `giftId`: `Integer`
- `giftSource`: `String`
- `luckyScreensList`: `List<ihpsofjb>`
- `nickname`: `String`
- `rewardNum`: `String`
- `rewardType`: `String`
- `roomId`: `String`
- `times`: `Integer`
- `userId`: `String`

### `ApplyUpMicListResponse` (2) Voice/Audio Room, Mic & PK)
- `hasMore`: `Boolean`
- `list`: `List<User>`
- `number`: `String`
- `requestNum`: `String`
- `avatar`: `String`
- `head`: `String`
- `headCustomized`: `Boolean`
- `headResourceType`: `String`
- `id`: `String`
- `levelPicList`: `List<String>`
- `nickname`: `String`
- `userId`: `String`

### `CPProposeInviteAttachment` (7) Store (Frames, Entrances & Themes))
- `beInUid`: `String`
- `beInUserAvatar`: `String`
- `beInUserName`: `String`
- `countDown`: `Long`
- `inUid`: `String`
- `inUserAvatar`: `String`
- `inUserName`: `String`
- `itemExVal`: `String`
- `itemId`: `String`
- `itemPrice`: `String`
- `itemUrl`: `String`
- `rayksgxt`: `Long`

### `GiftBannerController` (6) Gifts, Backpack & SVGA)
- `vmkneqpo`: `boolean`
- `cmnpsoju`: `ArrayList<vmkneqpo>`
- `ameqpsol`: `int`
- `adhwqgfj`: `String`
- `cmdkheqj`: `String`
- `ikhwpfjl`: `CharSequence`
- `irdyhqob`: `String`
- `ivramyku`: `String`
- `rayksgxt`: `String`
- `rmdnweqx`: `String`
- `rmykpgbt`: `String`
- `vrmdykex`: `Object`

### `InviteUpMicListResponse` (2) Voice/Audio Room, Mic & PK)
- `hasMore`: `Boolean`
- `inviteNumber`: `String`
- `list`: `List<User>`
- `avatar`: `String`
- `head`: `String`
- `headCustomized`: `Boolean`
- `headResourceType`: `String`
- `id`: `String`
- `levelPicList`: `List<String>`
- `levelResource`: `String`
- `nickname`: `String`
- `userId`: `String`

### `MicModeWithGroupBean` (2) Voice/Audio Room, Mic & PK)
- `isCheckout`: `Boolean`
- `isCustomize`: `Boolean`
- `micModeList`: `List<MicMode>`
- `type`: `String`
- `typeName`: `String`
- `defaultStatus`: `String`
- `id`: `String`
- `mode`: `String`
- `modeName`: `String`
- `num`: `String`
- `showImage`: `String`
- `thumbnail`: `String`

### `SendLuckyBagPageInfo` (5) Bombs, LuckyBoxes & Games)
- `giftLuckyBagInfoVO`: `GiftLuckyBagInfoVO`
- `goldLuckyBagInfo`: `GoldLuckyBagInfo`
- `notificationGoldValue`: `String`
- `giftNumList`: `List<String>`
- `luckyBagGiftVOList`: `List<LuckyBagGiftVO>`
- `luckyBagNumList`: `List<String>`
- `startCountdown`: `List<String>`
- `bagId`: `String`
- `giftIcon`: `String`
- `giftId`: `String`
- `giftValue`: `String`
- `luckyBagGoldVOList`: `List<String>`

### `vmkneqpo_cmnpsoju` (1) Auth, Account & Security (JSONObject Recovered))
- `version`: `JsonKey`
- `token`: `JsonKey`
- `expires_at`: `JsonKey`
- `permissions`: `JsonKey`
- `declined_permissions`: `JsonKey`
- `expired_permissions`: `JsonKey`
- `last_refresh`: `JsonKey`
- `source`: `JsonKey`
- `application_id`: `JsonKey`
- `user_id`: `JsonKey`
- `data_access_expiration_time`: `JsonKey`
- `graph_domain`: `JsonKey`

### `ApplyAgencyListBean` (9) Wallet, Recharge & Agency)
- `cover`: `String`
- `id`: `String`
- `introduce`: `String`
- `inviteCode`: `String`
- `inviteId`: `String`
- `isInvite`: `Boolean`
- `iso3Code`: `String`
- `masterUserId`: `String`
- `memberNum`: `String`
- `name`: `String`

### `ShowRoomInviteMicUserResponse` (2) Voice/Audio Room, Mic & PK)
- `hasNext`: `Boolean`
- `list`: `List<User>`
- `onlineUserCount`: `String`
- `avatar`: `String`
- `cuteId`: `String`
- `gender`: `String`
- `isBeautyId`: `String`
- `levelResource`: `String`
- `nickname`: `String`
- `userId`: `String`

### `PkDevoteRankListResponse` (11) Rankings, Events & H5 Pages)
- `age`: `String`
- `avatar`: `String`
- `gender`: `String`
- `medalIconList`: `List<String>`
- `mysticState`: `String`
- `name`: `String`
- `userId`: `String`
- `value`: `String`
- `vipIconList`: `List<String>`

### `AgencyMasterDataInfoVO` (3) Live Rooms & Moderation)
- `activeDays`: `String`
- `activeDuration`: `String`
- `avatar`: `String`
- `diamondTarget`: `String`
- `isLeave`: `Boolean`
- `isMaster`: `Boolean`
- `name`: `String`
- `userId`: `String`

### `CpSendGiftBannerEffect` (6) Gifts, Backpack & SVGA)
- `adhwqgfj`: `String`
- `ameqpsol`: `String`
- `cmnpsoju`: `WeakReference<VoiceRoomActivity>`
- `ikhwpfjl`: `int`
- `ivramyku`: `cmnpsoju`
- `rayksgxt`: `String`
- `vrmdykex`: `int`
- `voiceRoomActivity`: `VoiceRoomActivity`

### `GameWinGoldMsgAttachment` (9) Wallet, Recharge & Agency)
- `avatar`: `String`
- `gameChannel`: `String`
- `gameIcon`: `String`
- `gameId`: `String`
- `nickname`: `String`
- `userId`: `String`
- `winGold`: `Long`
- `winGoldFormat`: `String`

### `LuckyGiftBannerEffect` (5) Bombs, LuckyBoxes & Games)
- `adhwqgfj`: `String`
- `ameqpsol`: `String`
- `cmnpsoju`: `WeakReference<VoiceRoomActivity>`
- `ikhwpfjl`: `rayksgxt`
- `ivramyku`: `ihpsofjb`
- `rayksgxt`: `vmkneqpo`
- `vrmdykex`: `rayksgxt`
- `voiceRoomActivity`: `VoiceRoomActivity`

### `SRFactory` (11) Rankings, Events & H5 Pages)
- `isStart`: `String`
- `itemType`: `VoiceRoomTypeEnum`
- `lookupNumber`: `int`
- `res`: `int`
- `title`: `String`
- `type`: `SRRoomEnum`
- `viewType`: `int`
- `rayksgxt`: `int`

### `SRGameWinGoldMsgAttachment` (9) Wallet, Recharge & Agency)
- `avatar`: `String`
- `gameChannel`: `String`
- `gameIcon`: `String`
- `gameId`: `String`
- `nickname`: `String`
- `userId`: `String`
- `winGold`: `Long`
- `winGoldFormat`: `String`

### `VoiceRoomFactory` (11) Rankings, Events & H5 Pages)
- `isStart`: `String`
- `itemType`: `VoiceRoomTypeEnum`
- `lookupNumber`: `int`
- `res`: `int`
- `title`: `String`
- `type`: `VoiceRoomEnum`
- `viewType`: `int`
- `rayksgxt`: `int`

### `AgencyWithdrawWayListResponse` (9) Wallet, Recharge & Agency)
- `accountInfo`: `String`
- `configId`: `String`
- `icon`: `String`
- `lastSelect`: `Boolean`
- `remark`: `String`
- `wayId`: `String`
- `wayName`: `String`

### `AllRoomGiftEffect` (6) Gifts, Backpack & SVGA)
- `adhwqgfj`: `int`
- `ameqpsol`: `String`
- `cmnpsoju`: `WeakReference<VoiceRoomActivity>`
- `ikhwpfjl`: `int`
- `ivramyku`: `String`
- `rayksgxt`: `cmnpsoju`
- `voiceRoomActivity`: `VoiceRoomActivity`

### `LuckyBagBannerEffect` (5) Bombs, LuckyBoxes & Games)
- `adhwqgfj`: `int`
- `ameqpsol`: `String`
- `cmnpsoju`: `WeakReference<VoiceRoomActivity>`
- `ikhwpfjl`: `int`
- `ivramyku`: `String`
- `rayksgxt`: `vmkneqpo`
- `voiceRoomActivity`: `VoiceRoomActivity`

### `LuckyBagListResponse` (5) Bombs, LuckyBoxes & Games)
- `canReceive`: `Boolean`
- `delayStartTimestamp`: `Long`
- `endTimestamp`: `Long`
- `expireTimestamp`: `Long`
- `status`: `String`
- `txId`: `String`
- `type`: `String`

### `LuckyRebateFragmentVap` (5) Bombs, LuckyBoxes & Games)
- `ihpsofjb`: `vakesoft`
- `irdyhqob`: `AnimatorSet`
- `rmdnweqx`: `String`
- `rmykpgbt`: `SoundPlayer`
- `vrmdykex`: `String`
- `ikhwpfjl`: `ViewModelLazy`
- `cmdkheqj`: `vmkneqpo`

### `cmdkheqj_ameqpsol` (General / Other (JSONObject Recovered))
- `id`: `JsonKey`
- `url`: `JsonKey`
- `fbsdk:create_object`: `JsonKey`
- `relative_url`: `JsonKey`
- `method`: `JsonKey`
- `attached_files`: `JsonKey`
- `body`: `JsonKey`

### `vryhnwqf_cmnpsoju_vmkneqpo` (8) User Profile, Badges, Levels & Social (JSONObject Recovered))
- `id`: `JsonKey`
- `link`: `JsonKey`
- `profile_picture`: `JsonKey`
- `first_name`: `JsonKey`
- `middle_name`: `JsonKey`
- `last_name`: `JsonKey`
- `name`: `JsonKey`

### `AgencyTransferBeforeCheckResponse` (9) Wallet, Recharge & Agency)
- `availableBalance`: `String`
- `currentBalance`: `String`
- `quantity`: `String`
- `receiverAvatar`: `String`
- `receiverId`: `String`
- `receiverName`: `String`

### `AgencyWithdrawBeforeCheckResponse` (9) Wallet, Recharge & Agency)
- `availableBalance`: `String`
- `currentBalance`: `String`
- `money`: `String`
- `withdraw`: `String`
- `withdrawAccount`: `String`
- `withdrawType`: `String`

### `DevoteRank` (11) Rankings, Events & H5 Pages)
- `avatar`: `String`
- `mysticState`: `String`
- `name`: `String`
- `rewardGold`: `String`
- `userId`: `String`
- `value`: `String`

### `ikhwpfjl_cmnpsoju` (2) Voice/Audio Room, Mic & PK (JSONObject Recovered))
- `billingPeriod`: `JsonKey`
- `priceCurrencyCode`: `JsonKey`
- `formattedPrice`: `JsonKey`
- `priceAmountMicros`: `JsonKey`
- `recurrenceMode`: `JsonKey`
- `billingCycleCount`: `JsonKey`

### `AgencyMemberSalaryInfoResponse` (9) Wallet, Recharge & Agency)
- `balance`: `String`
- `coinConversion`: `String`
- `diamondTransfer`: `String`
- `salaryWithdraw`: `String`
- `target`: `String`

### `AgencyMemberWithdrawRecordVO` (9) Wallet, Recharge & Agency)
- `avatar`: `String`
- `diamondNum`: `String`
- `name`: `String`
- `userId`: `String`
- `withdrawTime`: `String`

### `CpCarBean` (7) Store (Frames, Entrances & Themes))
- `avatar`: `String`
- `cpAvatar`: `String`
- `cpCarUrl`: `String`
- `cpName`: `String`
- `name`: `String`

### `MicInviteAttachment` (2) Voice/Audio Room, Mic & PK)
- `hostUserId`: `String`
- `inviteId`: `String`
- `liveRoomId`: `String`
- `nickname`: `String`
- `userId`: `String`

### `SRRoomActAnimBean` (11) Rankings, Events & H5 Pages)
- `avatar`: `String`
- `borderAnimUrl`: `String`
- `rocketAnimUrl`: `String`
- `title`: `String`
- `topBannerAnimUrl`: `String`

### `VoiceRoomBaseMicAvatar` (2) Voice/Audio Room, Mic & PK)
- `adhwqgfj`: `int`
- `ikhwpfjl`: `int`
- `ivramyku`: `MicInfo`
- `rayksgxt`: `vrahqpbl`
- `vrmdykex`: `int`

### `AgencyMemberWithdrawRecordResponse` (9) Wallet, Recharge & Agency)
- `balance`: `String`
- `balanceConvert`: `String`
- `recordList`: `List<AgencyMemberWithdrawRecordVO>`
- `totalDiamondWithdraw`: `String`

### `BaseVoiceRoomGiftViewHolder` (6) Gifts, Backpack & SVGA)
- `ameqpsol`: `rayksgxt`
- `cmnpsoju`: `vmkneqpo`
- `rayksgxt`: `int`
- `vmkneqpo`: `ViewGroup`

### `ChatGiftUnlockBean` (6) Gifts, Backpack & SVGA)
- `icon`: `String`
- `id`: `String`
- `name`: `String`
- `price (value)`: `String`

### `GameWinGoldBubbleAttachment` (9) Wallet, Recharge & Agency)
- `goldIcon`: `String`
- `userId`: `String`
- `winGold`: `Long`
- `winGoldFormat`: `String`

### `InviteUpMicAttachment` (2) Voice/Audio Room, Mic & PK)
- `inviteMicNum`: `Integer`
- `inviteRoomId`: `String`
- `nickName`: `String`
- `userId`: `String`

### `LicenseResponseHelper` (General / Other (JSONObject Recovered))
- `repeatedCheckDurationToRetryMillis`: `JsonKey`
- `repeatedCheckTimeToRetryMillis`: `JsonKey`
- `alg`: `JsonKey`
- `packageName`: `JsonKey`

### `MicCharmValueAttachment` (2) Voice/Audio Room, Mic & PK)
- `liveRoomId`: `String`
- `micSlotCharmValues`: `List<MicSlotCharmValue>`
- `charmValue`: `String`
- `slotNo`: `Integer`

### `MicModeInfoAttachment` (2) Voice/Audio Room, Mic & PK)
- `liveRoomId`: `String`
- `maxMicMembers`: `Integer`
- `micMode`: `String`
- `micSlots`: `List<SRCommonVideoChat>`

### `OverallRankingListInfoResponse` (11) Rankings, Events & H5 Pages)
- `charmRankingUserAvatarList`: `List<String>`
- `gameRankUserAvatarList`: `List<String>`
- `roomRankingBgList`: `List<String>`
- `wealthRankingUserAvatarList`: `List<String>`

### `PayInfoResponse` (9) Wallet, Recharge & Agency)
- `channel`: `String`
- `data`: `Data`
- `paymentId`: `Long`
- `type`: `String`

### `PayTypeVOListBean` (9) Wallet, Recharge & Agency)
- `isChoose`: `boolean`
- `payType`: `String`
- `payTypeIcon`: `String`
- `payTypeName`: `String`

### `Privilege` (4) VIP & Noble System)
- `enableUrl`: `String`
- `hasPrivilege`: `String`
- `name`: `String`
- `unableUrl`: `String`

### `SRActLevelBean` (8) User Profile, Badges, Levels & Social)
- `animResourceType`: `String`
- `animUrl`: `String`
- `iconId`: `int`
- `isSelect`: `boolean`

### `SRGameWinGoldBubbleAttachment` (9) Wallet, Recharge & Agency)
- `goldIcon`: `String`
- `userId`: `String`
- `winGold`: `Long`
- `winGoldFormat`: `String`

---

## 5. خريطة صفحات H5 وجسر JavaScript (`WebView` + `@JavascriptInterface`)
> **لماذا لا توجد ملفات XML لصفحات VIP/المستويات/الفعاليات؟** لأن التطبيق يعرضها كصفحات ويب H5 عبر `WebView` تتخاطب مع التطبيق عبر دوال `@JavascriptInterface` أدناه. لإعادة بنائها 100%: حوّل كل رابط H5 إلى شاشة Native تستقبل نفس الـ DTOs أو أنشئ صفحة HTML محلية في `assets/h5/` تنادي نفس دوال الجسر.

- **شاشات WebView المكتشفة (22)**: `H5WebActivity`, `WebActivity`, `AgencySettingsActivity`, `ActivityH5BottomSheetDialog`, `VoiceRoomInviteRulesDialog`, `VoiceRoomAmgGameDialog`, `VoiceRoomDopaGamingGameDialog`, `VoiceRoomFuGameDialog`, `VoiceRoomGameDialog`, `VoiceRoomHotGameDialog`, `VoiceRoomJoyGameDialog`, `VoiceRoomLingXianGameDialog`, `VoiceRoomMlgGameDialog`, `VoiceRoomSilaDialog`, `VoiceRoomYomiGameDialog`, `VoiceRoomZeeOneGameDialog`, `SendLuckyBagRulesFragment`, `AgencyAnchorSignFragment`, `BalootGameFragment`, `BaiShunGameFragment`
- **ملفات HTML المحلية داخل `assets/` (1)**: `assets/JSConsole/index.html`
- **روابط ومسارات H5 المكتشفة (4)**:
- `about:blank`
- `https://www.google.com.hk/imgres?q=%E5%8E%9F%E7%A5%9E%E5%A4%B4%E5%83%8F&imgurl=https%3A%2F%2Fmedia.9game.cn%2Fgamebase%2F2021%2F12%2F30%2F230336739.jpg&imgrefurl=https%3A%2F%2Fwww.9game.cn%2Fyuanshen%2F5749901.html&docid=YUocAsx`
- `https://www.google.com.hk/imgres?q=%E5%8E%9F%E7%A5%9E%E5%A4%B4%E5%83%8F&imgurl=https%3A%2F%2Fi.bobopic.com%2Ftx_bobopic%2F117327137_touxiang_bobopic.jpg&imgrefurl=https%3A%2F%2Fbobopic.com%2Ftouxiang-arlecchino-peruere.html&doci`
- `https://www.google.com.hk/imgres?q=%E5%8E%9F%E7%A5%9E%E5%A4%B4%E5%83%8F&imgurl=https%3A%2F%2Fimg2.wxcha.com%2Fm00%2F4a%2F25%2F46ca41649efbb8456dbb75575f6b97e7.jpg&imgrefurl=https%3A%2F%2Fwww.wxcha.com%2Ftouxiang%2F74698.html&doc`

### دوال جسر JavaScript (`@JavascriptInterface`)
| اسم الجسر في JS (`window.<name>`) | كلاس Android | الدالة المتاحة لصفحة H5 |
| --- | --- | --- |
| `H5WebActivity` | `H5WebActivity` | `void enterVoiceRoom(final String str)` |
| `H5WebActivity` | `H5WebActivity` | `void exitActivity()` |
| `H5WebActivity` | `H5WebActivity` | `void getConfig()` |
| `H5WebActivity` | `H5WebActivity` | `void getLangCode()` |
| `H5WebActivity` | `H5WebActivity` | `void getVersion()` |
| `H5WebActivity` | `H5WebActivity` | `void goActivity(final Boolean bool, final String str)` |
| `H5WebActivity` | `H5WebActivity` | `void goCPDetail(final String str)` |
| `H5WebActivity` | `H5WebActivity` | `void goNewH5WebActivity(final boolean z, final String str)` |
| `H5WebActivity` | `H5WebActivity` | `void goOtherUserInfo(final String str)` |
| `H5WebActivity` | `H5WebActivity` | `void isFullScreen(final String str)` |
| `H5WebActivity` | `H5WebActivity` | `void isShowTopBar(final String str)` |
| `H5WebActivity` | `H5WebActivity` | `void onDownloadPicture(final boolean z, final String str)` |
| `H5WebActivity` | `H5WebActivity` | `void openPayChannel(final String str)` |
| `H5WebActivity` | `H5WebActivity` | `void setTopBarTitle(final String str)` |
| `CuteeBridge` | `WebActivity` | `void finishForJs()` |
| `android` | `RuleWebView` | `(inspect @JavascriptInterface / WebView bridge class)` |
| `ActivityH5BottomSheetDialog` | `ActivityH5BottomSheetDialog` | `void closeDialog()` |
| `ActivityH5BottomSheetDialog` | `ActivityH5BottomSheetDialog` | `void enterVoiceRoom(final String str)` |
| `ActivityH5BottomSheetDialog` | `ActivityH5BottomSheetDialog` | `void exitActivity()` |
| `ActivityH5BottomSheetDialog` | `ActivityH5BottomSheetDialog` | `void getConfig()` |
| `ActivityH5BottomSheetDialog` | `ActivityH5BottomSheetDialog` | `void getLangCode()` |
| `ActivityH5BottomSheetDialog` | `ActivityH5BottomSheetDialog` | `void goActivity(final Boolean bool, final String routerPath)` |
| `ActivityH5BottomSheetDialog` | `ActivityH5BottomSheetDialog` | `void goCPDetail(final String userId)` |
| `ActivityH5BottomSheetDialog` | `ActivityH5BottomSheetDialog` | `void goOtherUserInfo(final String userId)` |
| `ActivityH5BottomSheetDialog` | `ActivityH5BottomSheetDialog` | `void isShowTopBar(final String str)` |
| `VoiceRoomInviteRulesDialog` | `VoiceRoomInviteRulesDialog` | `void getLangCode()` |
| `VoiceRoomAmgGameDialog` | `VoiceRoomAmgGameDialog` | `void clickRecharge()` |
| `VoiceRoomAmgGameDialog` | `VoiceRoomAmgGameDialog` | `void newTppClose()` |
| `VoiceRoomAmgGameDialog` | `VoiceRoomAmgGameDialog` | `void recharge()` |
| `VoiceRoomFuGameDialog` | `VoiceRoomFuGameDialog` | `void closeGame()` |
| `VoiceRoomFuGameDialog` | `VoiceRoomFuGameDialog` | `void insufficient()` |
| `VoiceRoomFuGameDialog` | `VoiceRoomFuGameDialog` | `void openWallet()` |
| `VoiceRoomGameDialog` | `VoiceRoomGameDialog` | `void destroy(String str)` |
| `VoiceRoomGameDialog` | `VoiceRoomGameDialog` | `void gameLoaded(String txt)` |
| `VoiceRoomGameDialog` | `VoiceRoomGameDialog` | `void gameRecharge(String txt)` |
| `VoiceRoomGameDialog` | `VoiceRoomGameDialog` | `void getConfig(String str)` |
| `VoiceRoomHotGameDialog` | `VoiceRoomHotGameDialog` | `void quit()` |
| `VoiceRoomHotGameDialog` | `VoiceRoomHotGameDialog` | `void recharge()` |
| `VoiceRoomJoyGameDialog` | `VoiceRoomJoyGameDialog` | `void clickRecharge()` |
| `VoiceRoomJoyGameDialog` | `VoiceRoomJoyGameDialog` | `void newTppClose()` |
| `VoiceRoomJoyGameDialog` | `VoiceRoomJoyGameDialog` | `void recharge()` |
| `VoiceRoomLingXianGameDialog` | `VoiceRoomLingXianGameDialog` | `void closeGame()` |
| `VoiceRoomLingXianGameDialog` | `VoiceRoomLingXianGameDialog` | `void pay()` |
| `VoiceRoomYomiGameDialog` | `VoiceRoomYomiGameDialog` | `void clickRecharge()` |
| `VoiceRoomYomiGameDialog` | `VoiceRoomYomiGameDialog` | `void closeGame()` |
| `VoiceRoomYomiGameDialog` | `VoiceRoomYomiGameDialog` | `void hideSplash()` |
| `VoiceRoomYomiGameDialog` | `VoiceRoomYomiGameDialog` | `void insufficient()` |
| `VoiceRoomYomiGameDialog` | `VoiceRoomYomiGameDialog` | `void resLoadedEvent()` |
| `VoiceRoomZeeOneGameDialog` | `VoiceRoomZeeOneGameDialog` | `void postMessage(String str)` |
| `BaiShunJsBridge` | `BaiShunJsBridge` | `void destroy(String str)` |
| `BaiShunJsBridge` | `BaiShunJsBridge` | `void gameLoaded(String str)` |
| `BaiShunJsBridge` | `BaiShunJsBridge` | `void gameRecharge(String str)` |
| `BaiShunJsBridge` | `BaiShunJsBridge` | `void getConfig(String str)` |
| `BaiShunJsBridge` | `BaiShunJsBridge` | `void sendGameAction(String str)` |
| `rayksgxt` | `rayksgxt` | `void uploadFile()` |
| `rayksgxt` | `rayksgxt` | `void uploadFile(String str)` |


