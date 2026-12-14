package com.voiceroom.ui.fragment.game.baishun;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.blankj.utilcode.util.vrmdykex;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.myweqsfj;
import com.example.module_net.response.UserBean;
import com.net.retrofit.bean.BalootGameRoomInfo;
import com.net.retrofit.bean.VoiceRoomInfoBean;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.bean.msgattachments.GamePlayStatusChangeAttachment;
import com.voiceroom.services.VoiceRoomService;
import com.voiceroom.ui.activity.VoiceRoomActivity;
import com.voiceroom.ui.dialog.BalootDownFailDialog;
import com.voiceroom.ui.fragment.game.baishun.jsinterface.BaiShunJsBridge;
import com.voiceroom.ui.viewmodel.game.BalootGameViewModel;
import com.voiceroom.ui.viewmodel.game.baishun.BaiShunGameViewModel;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.rmykpgbt;
import kotlin.rayksgxt;
import rykwsojt.cmywepol;

public final class BaiShunGameFragment extends BaseFragment<cmywepol> {
    public final cmnpsoju ikhwpfjl = new cmnpsoju(this);
    public Integer vrmdykex = -1;

    public static final class cmnpsoju implements rayksgxt<BaiShunGameViewModel> {
        public final /* synthetic */ Fragment ivramyku;
        public BaiShunGameViewModel rayksgxt;

        public cmnpsoju(Fragment fragment) {
            this.ivramyku = fragment;
        }

        /* JADX WARN: Type inference failed for: r2v5, types: [com.voiceroom.ui.viewmodel.game.baishun.BaiShunGameViewModel, dkwegfbl.vmkneqpo] */
        @Override // kotlin.rayksgxt
        public final BaiShunGameViewModel getValue() {
            Fragment fragment = this.ivramyku;
            VoiceRoomActivity voiceRoomActivityRequireActivity = fragment.requireActivity();
            cdhnwfbx.rayksgxt(voiceRoomActivityRequireActivity, "null cannot be cast to non-null type com.voiceroom.ui.activity.VoiceRoomActivity");
            VoiceRoomActivity voiceRoomActivity = voiceRoomActivityRequireActivity;
            BaiShunGameViewModel baiShunGameViewModel = this.rayksgxt;
            if (baiShunGameViewModel != null) {
                return baiShunGameViewModel;
            }
            cmhnepox viewModelStore = fragment.getViewModelStore();
            final ?? r2 = (dkwegfbl.vmkneqpo) new icmykgfx(viewModelStore, com.netease.nimlib.j.vmkneqpo.ameqpsol(viewModelStore, "viewModelStore", fragment, "defaultViewModelProviderFactory"), (ivdyfjbu.vmkneqpo) null, 4, (rmykpgbt) null).vmkneqpo(BaiShunGameViewModel.class);
            voiceRoomActivity.ircdkpjt().icdkqoxt.adhwqgfj(fragment.getViewLifecycleOwner(), new dkwegfbl.cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomService.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.game.baishun.BaiShunGameFragment$special$$inlined$voiceRoomViewModels$1$1
                {
                    super(1);
                }

                @Override // irckwqgf.rmykpgbt
                public final kotlin.cdhnwfbx invoke(VoiceRoomService.cmnpsoju cmnpsojuVar) {
                    VoiceRoomService.cmnpsoju cmnpsojuVar2 = cmnpsojuVar;
                    dkwegfbl.vmkneqpo vmkneqpoVar = r2;
                    if (cmnpsojuVar2 == null) {
                        vmkneqpoVar.vrmdykex();
                    } else {
                        vmkneqpoVar.ivramyku(cmnpsojuVar2);
                    }
                    return kotlin.cdhnwfbx.vmkneqpo;
                }
            }));
            this.rayksgxt = r2;
            return r2;
        }

        @Override // kotlin.rayksgxt
        public final boolean vmkneqpo() {
            throw null;
        }
    }

    public static final class vmkneqpo implements neqsfblt, ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public vmkneqpo(irckwqgf.rmykpgbt rmykpgbtVar) {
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

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_baishun_game, (ViewGroup) null, false);
        int i = R.id.bai_shun_web_view;
        WebView webViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bai_shun_web_view, constraintLayoutInflate);
        if (webViewIcdkqoxt != null) {
            i = R.id.baishun_status_bar;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.baishun_status_bar, constraintLayoutInflate) != null) {
                i = R.id.bottom_line;
                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bottom_line, constraintLayoutInflate) != null) {
                    i = R.id.bottom_space;
                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bottom_space, constraintLayoutInflate) != null) {
                        i = R.id.iv_bai_shun_game_load;
                        ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_bai_shun_game_load, constraintLayoutInflate);
                        if (imageViewIcdkqoxt != null) {
                            i = R.id.top_space;
                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.top_space, constraintLayoutInflate) != null) {
                                return new cmywepol(constraintLayoutInflate, webViewIcdkqoxt, imageViewIcdkqoxt);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final void ircdkpjt(int i, String str) {
        irmysgfb().rmdnweqx(vrahqpbl().cmnpsoju, new com.voiceroom.ui.fragment.game.baishun.jsinterface.vmkneqpo.C٠٠٥٩vmkneqpo(str, i, false));
    }

    public final BaiShunGameViewModel irmysgfb() {
        return (BaiShunGameViewModel) this.ikhwpfjl.getValue();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
        if (!ivhnwsfx.cmnpsoju.vmkneqpo().isEmpty()) {
            irmysgfb().ihpsofjb = true;
        }
        irmysgfb().irdyhqob.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<List<? extends VoiceRoomInfoBean.MicInfo>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.game.baishun.BaiShunGameFragment$initData$2
            {
                super(1);
            }

            /* JADX WARN: Code duplicated, block: B:25:0x0068 A[DONT_INVERT] */
            /* JADX WARN: Code duplicated, block: B:26:0x006a  */
            /* JADX WARN: Code duplicated, block: B:28:0x0076  */
            /* JADX WARN: Code duplicated, block: B:33:0x0094 A[DONT_INVERT] */
            /* JADX WARN: Code duplicated, block: B:34:0x0096  */
            /* JADX WARN: Code duplicated, block: B:35:0x009b  */
            /* JADX WARN: Code duplicated, block: B:38:0x00a4 A[DONT_INVERT] */
            /* JADX WARN: Code duplicated, block: B:39:0x00a6  */
            /* JADX WARN: Code duplicated, block: B:40:0x00ad  */
            /* JADX WARN: Code duplicated, block: B:42:0x00b0  */
            /* JADX WARN: Code duplicated, block: B:43:0x00b7  */
            /* JADX WARN: Code duplicated, block: B:46:0x00be  */
            /* JADX WARN: Code duplicated, block: B:48:0x00c9  */
            /* JADX WARN: Code duplicated, block: B:51:0x00d1  */
            /* JADX WARN: Code duplicated, block: B:54:0x00db  */
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends VoiceRoomInfoBean.MicInfo> list) {
                VoiceRoomInfoBean.MicInfo micInfo;
                String strCmnpsoju;
                UserBean userBeanAmeqpsol;
                String id;
                String strCmnpsoju2;
                Integer numValueOf;
                Integer numValueOf2;
                UserBean userBeanAmeqpsol2;
                String id2;
                Integer numValueOf3;
                Object next;
                String id3;
                UserBean userBeanAmeqpsol3;
                List<? extends VoiceRoomInfoBean.MicInfo> list2 = list;
                BaiShunGameFragment baiShunGameFragment = this.rayksgxt;
                VoiceRoomInfoBean.MicInfo micInfo2 = (VoiceRoomInfoBean.MicInfo) baiShunGameFragment.irmysgfb().cmdkheqj.rayksgxt();
                if (list2 != null) {
                    Iterator it = ((Iterable) list2).iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        VoiceRoomInfoBean.User userIvramyku = ((VoiceRoomInfoBean.MicInfo) next).ivramyku();
                        id3 = userIvramyku != null ? userIvramyku.getId() : null;
                        UserBean.rayksgxt.getClass();
                        userBeanAmeqpsol3 = UserBean.vmkneqpo.ameqpsol();
                    } while (!cdhnwfbx.vmkneqpo(id3, userBeanAmeqpsol3 != null ? userBeanAmeqpsol3.getId() : null));
                    micInfo = (VoiceRoomInfoBean.MicInfo) next;
                } else {
                    micInfo = null;
                }
                baiShunGameFragment.irmysgfb().cmdkheqj.ihpsofjb(micInfo);
                if (micInfo != null) {
                    String strCmnpsoju3 = micInfo.cmnpsoju();
                    rayksgxt rayksgxtVar = StringExtKt.vmkneqpo;
                    if (cdhnwfbx.vmkneqpo(strCmnpsoju3, "YES")) {
                        if (micInfo != null) {
                            strCmnpsoju2 = micInfo.cmnpsoju();
                        } else {
                            strCmnpsoju2 = null;
                        }
                        rayksgxt rayksgxtVar2 = StringExtKt.vmkneqpo;
                        if (cdhnwfbx.vmkneqpo(strCmnpsoju2, "YES")) {
                            if (micInfo != null) {
                                numValueOf = Integer.valueOf(micInfo.rayksgxt);
                            } else {
                                numValueOf = null;
                            }
                            if (micInfo2 != null) {
                                numValueOf2 = Integer.valueOf(micInfo2.rayksgxt);
                            } else {
                                numValueOf2 = null;
                            }
                            if (!cdhnwfbx.vmkneqpo(numValueOf, numValueOf2)) {
                                UserBean.rayksgxt.getClass();
                                userBeanAmeqpsol2 = UserBean.vmkneqpo.ameqpsol();
                                if (userBeanAmeqpsol2 != null) {
                                    if (micInfo != null) {
                                    }
                                    baiShunGameFragment.vrmdykex = numValueOf3;
                                    if (numValueOf3 != null) {
                                        baiShunGameFragment.vayhefxu(numValueOf3.intValue(), id2);
                                    }
                                }
                            }
                        }
                    } else if (micInfo2 != null) {
                        strCmnpsoju = micInfo2.cmnpsoju();
                        rayksgxt rayksgxtVar3 = StringExtKt.vmkneqpo;
                        if (cdhnwfbx.vmkneqpo(strCmnpsoju, "YES")) {
                            UserBean.rayksgxt.getClass();
                            userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
                            if (userBeanAmeqpsol != null && (id = userBeanAmeqpsol.getId()) != null) {
                                baiShunGameFragment.vrmdykex = -1;
                                baiShunGameFragment.ircdkpjt(micInfo2.rayksgxt, id);
                            }
                        } else {
                            if (micInfo != null) {
                                strCmnpsoju2 = micInfo.cmnpsoju();
                            } else {
                                strCmnpsoju2 = null;
                            }
                            rayksgxt rayksgxtVar4 = StringExtKt.vmkneqpo;
                            if (cdhnwfbx.vmkneqpo(strCmnpsoju2, "YES")) {
                                if (micInfo != null) {
                                    numValueOf = Integer.valueOf(micInfo.rayksgxt);
                                } else {
                                    numValueOf = null;
                                }
                                if (micInfo2 != null) {
                                    numValueOf2 = Integer.valueOf(micInfo2.rayksgxt);
                                } else {
                                    numValueOf2 = null;
                                }
                                if (!cdhnwfbx.vmkneqpo(numValueOf, numValueOf2)) {
                                    UserBean.rayksgxt.getClass();
                                    userBeanAmeqpsol2 = UserBean.vmkneqpo.ameqpsol();
                                    if (userBeanAmeqpsol2 != null && (id2 = userBeanAmeqpsol2.getId()) != null) {
                                        numValueOf3 = micInfo != null ? Integer.valueOf(micInfo.rayksgxt) : null;
                                        baiShunGameFragment.vrmdykex = numValueOf3;
                                        if (numValueOf3 != null) {
                                            baiShunGameFragment.vayhefxu(numValueOf3.intValue(), id2);
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        if (micInfo != null) {
                            strCmnpsoju2 = micInfo.cmnpsoju();
                        } else {
                            strCmnpsoju2 = null;
                        }
                        rayksgxt rayksgxtVar5 = StringExtKt.vmkneqpo;
                        if (cdhnwfbx.vmkneqpo(strCmnpsoju2, "YES")) {
                            if (micInfo != null) {
                                numValueOf = Integer.valueOf(micInfo.rayksgxt);
                            } else {
                                numValueOf = null;
                            }
                            if (micInfo2 != null) {
                                numValueOf2 = Integer.valueOf(micInfo2.rayksgxt);
                            } else {
                                numValueOf2 = null;
                            }
                            if (!cdhnwfbx.vmkneqpo(numValueOf, numValueOf2)) {
                                UserBean.rayksgxt.getClass();
                                userBeanAmeqpsol2 = UserBean.vmkneqpo.ameqpsol();
                                if (userBeanAmeqpsol2 != null) {
                                    if (micInfo != null) {
                                    }
                                    baiShunGameFragment.vrmdykex = numValueOf3;
                                    if (numValueOf3 != null) {
                                        baiShunGameFragment.vayhefxu(numValueOf3.intValue(), id2);
                                    }
                                }
                            }
                        }
                    }
                } else if (micInfo2 != null) {
                    strCmnpsoju = micInfo2.cmnpsoju();
                    rayksgxt rayksgxtVar6 = StringExtKt.vmkneqpo;
                    if (cdhnwfbx.vmkneqpo(strCmnpsoju, "YES")) {
                        UserBean.rayksgxt.getClass();
                        userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
                        if (userBeanAmeqpsol != null) {
                            baiShunGameFragment.vrmdykex = -1;
                            baiShunGameFragment.ircdkpjt(micInfo2.rayksgxt, id);
                        }
                    } else {
                        if (micInfo != null) {
                            strCmnpsoju2 = micInfo.cmnpsoju();
                        } else {
                            strCmnpsoju2 = null;
                        }
                        rayksgxt rayksgxtVar7 = StringExtKt.vmkneqpo;
                        if (cdhnwfbx.vmkneqpo(strCmnpsoju2, "YES")) {
                            if (micInfo != null) {
                                numValueOf = Integer.valueOf(micInfo.rayksgxt);
                            } else {
                                numValueOf = null;
                            }
                            if (micInfo2 != null) {
                                numValueOf2 = Integer.valueOf(micInfo2.rayksgxt);
                            } else {
                                numValueOf2 = null;
                            }
                            if (!cdhnwfbx.vmkneqpo(numValueOf, numValueOf2)) {
                                UserBean.rayksgxt.getClass();
                                userBeanAmeqpsol2 = UserBean.vmkneqpo.ameqpsol();
                                if (userBeanAmeqpsol2 != null) {
                                    if (micInfo != null) {
                                    }
                                    baiShunGameFragment.vrmdykex = numValueOf3;
                                    if (numValueOf3 != null) {
                                        baiShunGameFragment.vayhefxu(numValueOf3.intValue(), id2);
                                    }
                                }
                            }
                        }
                    }
                } else {
                    if (micInfo != null) {
                        strCmnpsoju2 = micInfo.cmnpsoju();
                    } else {
                        strCmnpsoju2 = null;
                    }
                    rayksgxt rayksgxtVar8 = StringExtKt.vmkneqpo;
                    if (cdhnwfbx.vmkneqpo(strCmnpsoju2, "YES")) {
                        if (micInfo != null) {
                            numValueOf = Integer.valueOf(micInfo.rayksgxt);
                        } else {
                            numValueOf = null;
                        }
                        if (micInfo2 != null) {
                            numValueOf2 = Integer.valueOf(micInfo2.rayksgxt);
                        } else {
                            numValueOf2 = null;
                        }
                        if (!cdhnwfbx.vmkneqpo(numValueOf, numValueOf2)) {
                            UserBean.rayksgxt.getClass();
                            userBeanAmeqpsol2 = UserBean.vmkneqpo.ameqpsol();
                            if (userBeanAmeqpsol2 != null) {
                                if (micInfo != null) {
                                }
                                baiShunGameFragment.vrmdykex = numValueOf3;
                                if (numValueOf3 != null) {
                                    baiShunGameFragment.vayhefxu(numValueOf3.intValue(), id2);
                                }
                            }
                        }
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        irmysgfb().ikhwpfjl.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<BalootGameViewModel.LoadState, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.game.baishun.BaiShunGameFragment$initData$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(BalootGameViewModel.LoadState loadState) {
                String str;
                String strCmnpsoju;
                BalootGameViewModel.LoadState loadState2 = loadState;
                String strName = loadState2 != null ? loadState2.name() : null;
                if (strName != null) {
                    int iHashCode = strName.hashCode();
                    if (iHashCode == 68795) {
                        str = "END";
                    } else if (iHashCode == 72642) {
                        str = "ING";
                    } else if (iHashCode == 2150174 && strName.equals("FAIL")) {
                        BaiShunGameFragment baiShunGameFragment = this.rayksgxt;
                        BalootGameRoomInfo balootGameRoomInfo = (BalootGameRoomInfo) baiShunGameFragment.irmysgfb().adhwqgfj.rayksgxt();
                        if (balootGameRoomInfo == null || (strCmnpsoju = balootGameRoomInfo.cmnpsoju()) == null) {
                            strCmnpsoju = "";
                        }
                        new BalootDownFailDialog(strCmnpsoju, new vmkneqpo(baiShunGameFragment)).show(baiShunGameFragment.getChildFragmentManager(), "BalootDownFailDialog");
                    }
                    strName.equals(str);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        irmysgfb().vrmdykex.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<String, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.game.baishun.BaiShunGameFragment$initData$4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(String str) {
                String str2 = str;
                if (str2 != null) {
                    vrmdykex.vmkneqpo(new Object[]{"BaiShunGameFragment", str2});
                    cmywepol cmywepolVarVrahqpbl = this.rayksgxt.vrahqpbl();
                    cmywepolVarVrahqpbl.cmnpsoju.loadUrl(str2.concat("#/?xxx=xxx&sss=sss"));
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        irmysgfb().vrdkhpbx.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<GamePlayStatusChangeAttachment.vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.game.baishun.BaiShunGameFragment$initData$5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(GamePlayStatusChangeAttachment.vmkneqpo vmkneqpoVar) {
                if (vmkneqpoVar.ameqpsol()) {
                    BaiShunGameFragment baiShunGameFragment = this.rayksgxt;
                    if (baiShunGameFragment.irmysgfb().vryhnwqf) {
                        baiShunGameFragment.irmysgfb().rmykpgbt = true;
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    public final void onDestroy() {
        super.onDestroy();
        vrahqpbl().cmnpsoju.destroy();
    }

    public final void vayhefxu(int i, String str) {
        irmysgfb().rmdnweqx(vrahqpbl().cmnpsoju, new com.voiceroom.ui.fragment.game.baishun.jsinterface.vmkneqpo.C٠٠٥٩vmkneqpo(str, i, true));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        myweqsfj.ikhwpfjl(vrahqpbl().ameqpsol, R.mipmap.loading_tail);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        cmywepol cmywepolVarVrahqpbl = vrahqpbl();
        cmywepolVarVrahqpbl.cmnpsoju.setWebViewClient(new WebViewClient());
        vrahqpbl().cmnpsoju.setBackgroundColor(0);
        WebSettings settings = vrahqpbl().cmnpsoju.getSettings();
        cdhnwfbx.ivramyku(settings, "mBinding.baiShunWebView.getSettings()");
        settings.setJavaScriptEnabled(true);
        settings.setDefaultTextEncodingName("UTF-8");
        settings.setAllowFileAccess(true);
        settings.setAllowUniversalAccessFromFileURLs(true);
        settings.setCacheMode(1);
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(true);
        adkhejbu.vmkneqpo.rayksgxt.getClass();
        settings.setDatabasePath(adkhejbu.vmkneqpo.vmkneqpo.vmkneqpo().getFilesDir().getAbsolutePath());
        settings.setSupportZoom(true);
        settings.setUseWideViewPort(true);
        settings.setMediaPlaybackRequiresUserGesture(false);
        settings.setMixedContentMode(0);
        cmywepol cmywepolVarVrahqpbl2 = vrahqpbl();
        cmywepolVarVrahqpbl2.cmnpsoju.addJavascriptInterface(new BaiShunJsBridge(this, irmysgfb()), "NativeBridge");
    }
}