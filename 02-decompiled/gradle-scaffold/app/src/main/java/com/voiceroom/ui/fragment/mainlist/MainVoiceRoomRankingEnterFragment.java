package com.voiceroom.ui.fragment.mainlist;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.bumptech.glide.load.resource.bitmap.irdyhqob;
import com.bumptech.glide.load.resource.bitmap.rmdnweqx;
import com.bumptech.glide.request.ivramyku;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.iramdesf;
import com.example.common.utils.rkepsjbu;
import com.example.common.widget.SVGAImageView2;
import com.net.retrofit.bean.OverallRankingListInfoResponse;
import com.opensource.svgaplayer.SVGAVideoEntity;
import com.opensource.svgaplayer.adhwqgfj;
import com.opensource.svgaplayer.cmdkheqj;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.ui.viewmodel.MainVoiceRecommendViewModel;
import irckwqgf.rmykpgbt;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.rachnptu;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import kotlin.reflect.cdhnwfbx;
import rcmqpgjt.cmkwpsfu;
import rykwsojt.ivdwqpsb;
import vrmkqplx.vrmdykex;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class MainVoiceRoomRankingEnterFragment extends BaseFragment<ivdwqpsb> {
    public final adhwqgfj ihpsofjb;
    public final cmdkheqj rmykpgbt;
    public final ViewModelLazy ikhwpfjl = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(MainVoiceRecommendViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.fragment.mainlist.MainVoiceRoomRankingEnterFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.fragment.mainlist.MainVoiceRoomRankingEnterFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final String vrmdykex = "Tag2WealthButton";
    public final String irdyhqob = "Tag2CharmButton";
    public final String cmdkheqj = "Tag2RoomButton";
    public final List<String> rmdnweqx = rachnptu.adhwqgfj("Tag2CharmButton", "Tag2WealthButton", "Tag2RoomButton");

    public static final class ameqpsol implements neqsfblt, ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public ameqpsol(rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = (Lambda) rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof neqsfblt) || !(obj instanceof ihpsofjb)) {
                return false;
            }
            return this.vmkneqpo.equals(((ihpsofjb) obj).vmkneqpo());
        }

        public final int hashCode() {
            return this.vmkneqpo.hashCode();
        }

        @Override // kotlin.jvm.internal.ihpsofjb
        public final kotlin.cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    public MainVoiceRoomRankingEnterFragment() {
        adkhejbu.vmkneqpo.rayksgxt.getClass();
        this.rmykpgbt = new cmdkheqj(adkhejbu.vmkneqpo.vmkneqpo.vmkneqpo());
        this.ihpsofjb = new adhwqgfj();
    }

    public static final void ircdkpjt(MainVoiceRoomRankingEnterFragment mainVoiceRoomRankingEnterFragment, ImageView imageView, String str, int i) {
        int i2 = rkepsjbu.vmkneqpo;
        float f = 50;
        com.bumptech.glide.ameqpsol.cmnpsoju(mainVoiceRoomRankingEnterFragment.getContext()).rayksgxt(mainVoiceRoomRankingEnterFragment).rcmdsgjl(rkepsjbu.ameqpsol(StringExtKt.vrmdykex(str), Integer.valueOf(iramdesf.vmkneqpo(f)), Integer.valueOf(iramdesf.vmkneqpo(f)))).rayksgxt().ivhgbltu(iramdesf.vmkneqpo(f)).rweobxtu(i).rmykpgbt(i).acyesfbt(imageView);
    }

    public static final void irmysgfb(MainVoiceRoomRankingEnterFragment mainVoiceRoomRankingEnterFragment) {
        mainVoiceRoomRankingEnterFragment.getClass();
        Field declaredField = adhwqgfj.class.getDeclaredField("vrmdykex");
        declaredField.setAccessible(true);
        adhwqgfj adhwqgfjVar = mainVoiceRoomRankingEnterFragment.ihpsofjb;
        HashMap map = (HashMap) declaredField.get(adhwqgfjVar);
        if (map != null) {
            map.clear();
        }
        adhwqgfjVar.vmkneqpo(mainVoiceRoomRankingEnterFragment.rmdnweqx);
    }

    public static void vakesoft(MainVoiceRoomRankingEnterFragment mainVoiceRoomRankingEnterFragment, String str, String str2) {
        mainVoiceRoomRankingEnterFragment.vayhefxu(str, str2, iramdesf.vmkneqpo(50), iramdesf.vmkneqpo(50), true);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_main_ranking_enter, (ViewGroup) null, false);
        int i = R.id.cpContainer;
        ConstraintLayout constraintLayoutIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.cpContainer, constraintLayoutInflate);
        if (constraintLayoutIcdkqoxt != null) {
            i = R.id.cpLeft;
            ImageView imageViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.cpLeft, constraintLayoutInflate);
            if (imageViewIcdkqoxt != null) {
                i = R.id.cpRight;
                ImageView imageViewIcdkqoxt2 = cdhnwfbx.icdkqoxt(R.id.cpRight, constraintLayoutInflate);
                if (imageViewIcdkqoxt2 != null) {
                    i = R.id.game1;
                    ImageView imageViewIcdkqoxt3 = cdhnwfbx.icdkqoxt(R.id.game1, constraintLayoutInflate);
                    if (imageViewIcdkqoxt3 != null) {
                        i = R.id.game2;
                        ImageView imageViewIcdkqoxt4 = cdhnwfbx.icdkqoxt(R.id.game2, constraintLayoutInflate);
                        if (imageViewIcdkqoxt4 != null) {
                            i = R.id.game3;
                            ImageView imageViewIcdkqoxt5 = cdhnwfbx.icdkqoxt(R.id.game3, constraintLayoutInflate);
                            if (imageViewIcdkqoxt5 != null) {
                                i = R.id.gameContainer;
                                ConstraintLayout constraintLayoutIcdkqoxt2 = cdhnwfbx.icdkqoxt(R.id.gameContainer, constraintLayoutInflate);
                                if (constraintLayoutIcdkqoxt2 != null) {
                                    i = R.id.ivMainCp;
                                    if (cdhnwfbx.icdkqoxt(R.id.ivMainCp, constraintLayoutInflate) != null) {
                                        i = R.id.svg_ranking;
                                        SVGAImageView2 sVGAImageView2Icdkqoxt = cdhnwfbx.icdkqoxt(R.id.svg_ranking, constraintLayoutInflate);
                                        if (sVGAImageView2Icdkqoxt != null) {
                                            return new ivdwqpsb(constraintLayoutInflate, constraintLayoutIcdkqoxt, imageViewIcdkqoxt, imageViewIcdkqoxt2, imageViewIcdkqoxt3, imageViewIcdkqoxt4, imageViewIcdkqoxt5, constraintLayoutIcdkqoxt2, sVGAImageView2Icdkqoxt);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst ircmdwstVar) {
        ViewModelLazy viewModelLazy = this.ikhwpfjl;
        ((MainVoiceRecommendViewModel) viewModelLazy.getValue()).rmykpgbt.adhwqgfj(ircmdwstVar, new ameqpsol(new rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.mainlist.MainVoiceRoomRankingEnterFragment.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                ivdwqpsb ivdwqpsbVarVrahqpbl = MainVoiceRoomRankingEnterFragment.this.vrahqpbl();
                ivdwqpsbVarVrahqpbl.vrmdykex.setClickable(kotlin.jvm.internal.cdhnwfbx.vmkneqpo(bool, Boolean.TRUE));
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((MainVoiceRecommendViewModel) viewModelLazy.getValue()).cmdkheqj.adhwqgfj(ircmdwstVar, new ameqpsol(new rmykpgbt<OverallRankingListInfoResponse, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.mainlist.MainVoiceRoomRankingEnterFragment.setLiveDataObserve.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(OverallRankingListInfoResponse overallRankingListInfoResponse) {
                List charmRankingUserAvatarList;
                List roomRankingBgList;
                List wealthRankingUserAvatarList;
                OverallRankingListInfoResponse overallRankingListInfoResponse2 = overallRankingListInfoResponse;
                List gameRankUserAvatarList = overallRankingListInfoResponse2 != null ? overallRankingListInfoResponse2.getGameRankUserAvatarList() : null;
                MainVoiceRoomRankingEnterFragment mainVoiceRoomRankingEnterFragment = MainVoiceRoomRankingEnterFragment.this;
                MainVoiceRoomRankingEnterFragment.ircdkpjt(mainVoiceRoomRankingEnterFragment, mainVoiceRoomRankingEnterFragment.vrahqpbl().ivramyku, gameRankUserAvatarList != null ? (String) kotlin.collections.neqsfblt.ivhgbltu(gameRankUserAvatarList, 0) : null, R.mipmap.icon_game_user_1);
                MainVoiceRoomRankingEnterFragment.ircdkpjt(mainVoiceRoomRankingEnterFragment, mainVoiceRoomRankingEnterFragment.vrahqpbl().adhwqgfj, gameRankUserAvatarList != null ? (String) kotlin.collections.neqsfblt.ivhgbltu(gameRankUserAvatarList, 1) : null, R.mipmap.icon_game_user_2);
                MainVoiceRoomRankingEnterFragment.ircdkpjt(mainVoiceRoomRankingEnterFragment, mainVoiceRoomRankingEnterFragment.vrahqpbl().ikhwpfjl, gameRankUserAvatarList != null ? (String) kotlin.collections.neqsfblt.ivhgbltu(gameRankUserAvatarList, 2) : null, R.mipmap.icon_game_user_3);
                if (overallRankingListInfoResponse2 != null && (wealthRankingUserAvatarList = overallRankingListInfoResponse2.getWealthRankingUserAvatarList()) != null) {
                    String str = (String) kotlin.collections.neqsfblt.rmkwqpsb(wealthRankingUserAvatarList);
                    if (str != null) {
                        MainVoiceRoomRankingEnterFragment.vakesoft(mainVoiceRoomRankingEnterFragment, str, "WealthTop1Profile");
                    }
                    String str2 = (String) kotlin.collections.neqsfblt.ivhgbltu(wealthRankingUserAvatarList, 1);
                    if (str2 != null) {
                        MainVoiceRoomRankingEnterFragment.vakesoft(mainVoiceRoomRankingEnterFragment, str2, "WealthTop2Profile");
                    }
                    String str3 = (String) kotlin.collections.neqsfblt.ivhgbltu(wealthRankingUserAvatarList, 2);
                    if (str3 != null) {
                        MainVoiceRoomRankingEnterFragment.vakesoft(mainVoiceRoomRankingEnterFragment, str3, "WealthTop3Profile");
                    }
                }
                if (overallRankingListInfoResponse2 != null && (roomRankingBgList = overallRankingListInfoResponse2.getRoomRankingBgList()) != null) {
                    String str4 = (String) kotlin.collections.neqsfblt.rmkwqpsb(roomRankingBgList);
                    if (str4 != null) {
                        mainVoiceRoomRankingEnterFragment.vayhefxu(str4, "RoomTop1Profile", iramdesf.vmkneqpo(45), iramdesf.vmkneqpo(58), false);
                    }
                    String str5 = (String) kotlin.collections.neqsfblt.ivhgbltu(roomRankingBgList, 1);
                    if (str5 != null) {
                        mainVoiceRoomRankingEnterFragment.vayhefxu(str5, "RoomTop2Profile", iramdesf.vmkneqpo(38), iramdesf.vmkneqpo(49), false);
                    }
                    String str6 = (String) kotlin.collections.neqsfblt.ivhgbltu(roomRankingBgList, 2);
                    if (str6 != null) {
                        mainVoiceRoomRankingEnterFragment.vayhefxu(str6, "RoomTop3Profile", iramdesf.vmkneqpo(38), iramdesf.vmkneqpo(49), false);
                    }
                }
                if (overallRankingListInfoResponse2 != null && (charmRankingUserAvatarList = overallRankingListInfoResponse2.getCharmRankingUserAvatarList()) != null) {
                    String str7 = (String) kotlin.collections.neqsfblt.rmkwqpsb(charmRankingUserAvatarList);
                    if (str7 != null) {
                        MainVoiceRoomRankingEnterFragment.vakesoft(mainVoiceRoomRankingEnterFragment, str7, "CharmTop1Profile");
                    }
                    String str8 = (String) kotlin.collections.neqsfblt.ivhgbltu(charmRankingUserAvatarList, 1);
                    if (str8 != null) {
                        MainVoiceRoomRankingEnterFragment.vakesoft(mainVoiceRoomRankingEnterFragment, str8, "CharmTop2Profile");
                    }
                    String str9 = (String) kotlin.collections.neqsfblt.ivhgbltu(charmRankingUserAvatarList, 2);
                    if (str9 != null) {
                        MainVoiceRoomRankingEnterFragment.vakesoft(mainVoiceRoomRankingEnterFragment, str9, "CharmTop3Profile");
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((MainVoiceRecommendViewModel) viewModelLazy.getValue()).rmdnweqx.adhwqgfj(ircmdwstVar, new ameqpsol(new rmykpgbt<cmkwpsfu, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.mainlist.MainVoiceRoomRankingEnterFragment.setLiveDataObserve.3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(cmkwpsfu cmkwpsfuVar) {
                cmkwpsfu cmkwpsfuVar2 = cmkwpsfuVar;
                MainVoiceRoomRankingEnterFragment mainVoiceRoomRankingEnterFragment = MainVoiceRoomRankingEnterFragment.this;
                MainVoiceRoomRankingEnterFragment.ircdkpjt(mainVoiceRoomRankingEnterFragment, mainVoiceRoomRankingEnterFragment.vrahqpbl().ameqpsol, cmkwpsfuVar2 != null ? cmkwpsfuVar2.vmkneqpo() : null, R.mipmap.icon_voiceroom_cp_main);
                MainVoiceRoomRankingEnterFragment.ircdkpjt(mainVoiceRoomRankingEnterFragment, mainVoiceRoomRankingEnterFragment.vrahqpbl().rayksgxt, cmkwpsfuVar2 != null ? cmkwpsfuVar2.cmnpsoju() : null, R.mipmap.icon_voiceroom_cp_main);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    public final void vayhefxu(String str, String str2, int i, int i2, boolean z) {
        int i3 = rkepsjbu.vmkneqpo;
        String strAmeqpsol = rkepsjbu.ameqpsol(StringExtKt.vrmdykex(str), Integer.valueOf(i), Integer.valueOf(i2));
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        com.bumptech.glide.cmdkheqj cmdkheqjVarIrdyhqob = com.bumptech.glide.ameqpsol.cmnpsoju(fragmentActivityRequireActivity).ivramyku(fragmentActivityRequireActivity).irdyhqob();
        kotlin.jvm.internal.cdhnwfbx.ivramyku(cmdkheqjVarIrdyhqob, "with(requireActivity()).asBitmap()");
        if (z) {
            cmdkheqjVarIrdyhqob.ameqpsol().rmkwqpsb(new vrmkqplx.ameqpsol(new vrmdykex[]{new irdyhqob(), new rmdnweqx()}));
        } else {
            cmdkheqjVarIrdyhqob.cmdkheqj();
        }
        com.bumptech.glide.cmdkheqj cmdkheqjVarCmkwpsfu = cmdkheqjVarIrdyhqob.cmkwpsfu(strAmeqpsol);
        cmdkheqjVarCmkwpsfu.ivcywqou(new vmkneqpo(i, i2, z, this, str2), (ivramyku) null, cmdkheqjVarCmkwpsfu, rcdywqpf.ivramyku.vmkneqpo);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        ivdwqpsb ivdwqpsbVarVrahqpbl = vrahqpbl();
        ivdwqpsbVarVrahqpbl.cmnpsoju.setOnClickListener(new com.showroom.ui.fragment.vmkneqpo(9));
        ivdwqpsb ivdwqpsbVarVrahqpbl2 = vrahqpbl();
        ivdwqpsbVarVrahqpbl2.vrmdykex.setOnClickListener(new com.voiceroom.ui.dialog.voiceroomPreview.cmnpsoju(this, 6));
        cmdkheqj.vmkneqpo(this.rmykpgbt, "home_main_banner.svga", new cmnpsoju());
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        vrahqpbl().irdyhqob.setIsRefactoring(true);
    }

    public static final class cmnpsoju implements cmdkheqj.ameqpsol {

        public static final class vmkneqpo implements com.opensource.svgaplayer.rayksgxt {
            public final /* synthetic */ MainVoiceRoomRankingEnterFragment vmkneqpo;

            public vmkneqpo(MainVoiceRoomRankingEnterFragment mainVoiceRoomRankingEnterFragment) {
                this.vmkneqpo = mainVoiceRoomRankingEnterFragment;
            }

            @Override // com.opensource.svgaplayer.rayksgxt
            public final void vmkneqpo(String clickKey) {
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(clickKey, "clickKey");
                MainVoiceRoomRankingEnterFragment mainVoiceRoomRankingEnterFragment = this.vmkneqpo;
                if (clickKey.equals(mainVoiceRoomRankingEnterFragment.vrmdykex)) {
                    imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                    imdkhjlx.vmkneqpo.vmkneqpo("/module_main/activity/ranking").withInt("type", 0).navigation();
                } else if (clickKey.equals(mainVoiceRoomRankingEnterFragment.cmdkheqj)) {
                    imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                    imdkhjlx.vmkneqpo.vmkneqpo("/module_main/activity/ranking").withInt("type", 2).navigation();
                } else if (clickKey.equals(mainVoiceRoomRankingEnterFragment.irdyhqob)) {
                    imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                    imdkhjlx.vmkneqpo.vmkneqpo("/module_main/activity/ranking").withInt("type", 1).navigation();
                }
            }
        }

        public cmnpsoju() {
        }

        @Override // com.opensource.svgaplayer.cmdkheqj.ameqpsol
        public final void cmnpsoju(SVGAVideoEntity sVGAVideoEntity) {
            MainVoiceRoomRankingEnterFragment mainVoiceRoomRankingEnterFragment = MainVoiceRoomRankingEnterFragment.this;
            com.opensource.svgaplayer.ivramyku ivramykuVar = new com.opensource.svgaplayer.ivramyku(sVGAVideoEntity, mainVoiceRoomRankingEnterFragment.ihpsofjb);
            mainVoiceRoomRankingEnterFragment.ihpsofjb.vmkneqpo(mainVoiceRoomRankingEnterFragment.rmdnweqx);
            ivdwqpsb ivdwqpsbVarVrahqpbl = mainVoiceRoomRankingEnterFragment.vrahqpbl();
            ivdwqpsbVarVrahqpbl.irdyhqob.setOnAnimKeyClickListener(new vmkneqpo(mainVoiceRoomRankingEnterFragment));
            mainVoiceRoomRankingEnterFragment.vrahqpbl().irdyhqob.setImageDrawable(ivramykuVar);
            mainVoiceRoomRankingEnterFragment.vrahqpbl().irdyhqob.ivramyku();
            ivdwqpsb ivdwqpsbVarVrahqpbl2 = mainVoiceRoomRankingEnterFragment.vrahqpbl();
            ivdwqpsbVarVrahqpbl2.irdyhqob.setCallback(new C٠٠٦١cmnpsoju(mainVoiceRoomRankingEnterFragment));
        }

        public static final class C٠٠٦١cmnpsoju implements com.opensource.svgaplayer.ameqpsol {
            public final /* synthetic */ MainVoiceRoomRankingEnterFragment vmkneqpo;

            public C٠٠٦١cmnpsoju(MainVoiceRoomRankingEnterFragment mainVoiceRoomRankingEnterFragment) {
                this.vmkneqpo = mainVoiceRoomRankingEnterFragment;
            }

            @Override // com.opensource.svgaplayer.ameqpsol
            public final void ameqpsol(int i) {
                if (i == 0 || i == 180 || i == 58 || i == 59 || i == 116 || i == 117) {
                    MainVoiceRoomRankingEnterFragment.irmysgfb(this.vmkneqpo);
                }
            }

            @Override // com.opensource.svgaplayer.ameqpsol
            public final void vmkneqpo() {
                MainVoiceRoomRankingEnterFragment.irmysgfb(this.vmkneqpo);
            }

            @Override // com.opensource.svgaplayer.ameqpsol
            public final void cmnpsoju() {
            }
        }

        @Override // com.opensource.svgaplayer.cmdkheqj.ameqpsol
        public final void vmkneqpo() {
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }

    public static final class vmkneqpo extends ayhpflxt.ameqpsol<Bitmap> {
        public final /* synthetic */ MainVoiceRoomRankingEnterFragment cmdkheqj;
        public final /* synthetic */ int ikhwpfjl;
        public final /* synthetic */ boolean irdyhqob;
        public final /* synthetic */ String rmdnweqx;
        public final /* synthetic */ int vrmdykex;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public vmkneqpo(int i, int i2, boolean z, MainVoiceRoomRankingEnterFragment mainVoiceRoomRankingEnterFragment, String str) {
            super(i, i2);
            this.ikhwpfjl = i;
            this.vrmdykex = i2;
            this.irdyhqob = z;
            this.cmdkheqj = mainVoiceRoomRankingEnterFragment;
            this.rmdnweqx = str;
        }

        public final void cmnpsoju(Object obj) {
            Bitmap bitmap = (Bitmap) obj;
            if (!this.irdyhqob) {
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                int i = this.ikhwpfjl;
                int i2 = this.vrmdykex;
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, config);
                float f = i;
                float height = (bitmap.getHeight() * f) / bitmap.getWidth();
                float f2 = (i2 - height) / 2.0f;
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                canvas.drawColor(-1);
                canvas.drawBitmap(bitmap, (Rect) null, new RectF(0.0f, f2, f, height + f2), new Paint(3));
                kotlin.jvm.internal.cdhnwfbx.ivramyku(bitmapCreateBitmap, "{\n                      …  }\n                    }");
                bitmap = bitmapCreateBitmap;
            }
            adhwqgfj adhwqgfjVar = this.cmdkheqj.ihpsofjb;
            adhwqgfjVar.getClass();
            adhwqgfjVar.cmnpsoju.put(this.rmdnweqx, bitmap);
        }

        public final void cmdkheqj(Drawable drawable) {
        }

        public final void ikhwpfjl(Drawable drawable) {
        }
    }
}