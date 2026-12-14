package com.voiceroom.ui.fragment.game;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.example.common.utils.hnqsgjbt;
import com.example.common.utils.ikhwpfjl;
import com.example.common.widget.SVGAImageView2;
import com.net.retrofit.bean.BalootGameRoomInfo;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.services.VoiceRoomService;
import com.voiceroom.ui.activity.VoiceRoomActivity;
import com.voiceroom.ui.dialog.BalootDownFailDialog;
import com.voiceroom.ui.viewmodel.game.BalootGameViewModel;
import ivdykwfb.cmnpsoju;
import java.text.DecimalFormat;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.rmykpgbt;
import kotlin.rayksgxt;
import rdywejbl.adhwqgfj;
import rdywejbl.cmdkheqj;
import rykwsojt.imdpgltu;

public final class BalootGameFragment extends BaseFragment<imdpgltu> {
    public final BalootWebViewClient irdyhqob;
    public final ameqpsol ikhwpfjl = new ameqpsol(this);
    public String vrmdykex = "";

    public static final class ameqpsol implements rayksgxt<BalootGameViewModel> {
        public final /* synthetic */ Fragment ivramyku;
        public BalootGameViewModel rayksgxt;

        public ameqpsol(Fragment fragment) {
            this.ivramyku = fragment;
        }

        /* JADX WARN: Type inference failed for: r2v5, types: [com.voiceroom.ui.viewmodel.game.BalootGameViewModel, dkwegfbl.vmkneqpo] */
        @Override // kotlin.rayksgxt
        public final BalootGameViewModel getValue() {
            Fragment fragment = this.ivramyku;
            VoiceRoomActivity voiceRoomActivityRequireActivity = fragment.requireActivity();
            cdhnwfbx.rayksgxt(voiceRoomActivityRequireActivity, "null cannot be cast to non-null type com.voiceroom.ui.activity.VoiceRoomActivity");
            VoiceRoomActivity voiceRoomActivity = voiceRoomActivityRequireActivity;
            BalootGameViewModel balootGameViewModel = this.rayksgxt;
            if (balootGameViewModel != null) {
                return balootGameViewModel;
            }
            cmhnepox viewModelStore = fragment.getViewModelStore();
            final ?? r2 = (dkwegfbl.vmkneqpo) new icmykgfx(viewModelStore, com.netease.nimlib.j.vmkneqpo.ameqpsol(viewModelStore, "viewModelStore", fragment, "defaultViewModelProviderFactory"), (ivdyfjbu.vmkneqpo) null, 4, (rmykpgbt) null).vmkneqpo(BalootGameViewModel.class);
            voiceRoomActivity.ircdkpjt().icdkqoxt.adhwqgfj(fragment.getViewLifecycleOwner(), new dkwegfbl.cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomService.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.game.BalootGameFragment$special$$inlined$voiceRoomViewModels$1$1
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

    public static final class cmnpsoju implements neqsfblt, ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public cmnpsoju(irckwqgf.rmykpgbt rmykpgbtVar) {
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

    public static final class vmkneqpo {
        public vmkneqpo() {
        }
    }

    public BalootGameFragment() {
        Lifecycle lifecycle = getLifecycle();
        cdhnwfbx.ivramyku(lifecycle, "lifecycle");
        this.irdyhqob = new BalootWebViewClient(lifecycle);
    }

    public static final void ircdkpjt(BalootGameFragment balootGameFragment, boolean z) {
        hnqsgjbt.adhwqgfj(balootGameFragment.vrahqpbl().cmnpsoju, z);
        if (z) {
            balootGameFragment.vrahqpbl().rayksgxt.rmdnweqx("baloot_loading.svga");
        } else {
            balootGameFragment.vrahqpbl().rayksgxt.irdyhqob(true);
            balootGameFragment.vrahqpbl().rayksgxt.rayksgxt();
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_baloot_game, (ViewGroup) null, false);
        int i = R.id.cl_baloot_ing;
        ConstraintLayout constraintLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_baloot_ing, constraintLayoutInflate);
        if (constraintLayoutIcdkqoxt != null) {
            i = R.id.iv_baloot_bg;
            ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_baloot_bg, constraintLayoutInflate);
            if (imageViewIcdkqoxt != null) {
                i = R.id.svg_baloot_ing;
                SVGAImageView2 sVGAImageView2Icdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.svg_baloot_ing, constraintLayoutInflate);
                if (sVGAImageView2Icdkqoxt != null) {
                    i = R.id.web_baloot_game;
                    WebView webViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.web_baloot_game, constraintLayoutInflate);
                    if (webViewIcdkqoxt != null) {
                        return new imdpgltu(constraintLayoutInflate, constraintLayoutIcdkqoxt, imageViewIcdkqoxt, sVGAImageView2Icdkqoxt, webViewIcdkqoxt);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final BalootGameViewModel irmysgfb() {
        return (BalootGameViewModel) this.ikhwpfjl.getValue();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
        irmysgfb().vrmdykex.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<BalootGameViewModel.LoadState, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.game.BalootGameFragment$initData$1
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
                        BalootGameFragment balootGameFragment = this.rayksgxt;
                        BalootGameRoomInfo balootGameRoomInfo = (BalootGameRoomInfo) balootGameFragment.irmysgfb().adhwqgfj.rayksgxt();
                        if (balootGameRoomInfo == null || (strCmnpsoju = balootGameRoomInfo.cmnpsoju()) == null) {
                            strCmnpsoju = "";
                        }
                        new BalootDownFailDialog(strCmnpsoju, new vmkneqpo(balootGameFragment)).show(balootGameFragment.getChildFragmentManager(), "BalootDownFailDialog");
                    }
                    strName.equals(str);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        irmysgfb().irdyhqob.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<String, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.game.BalootGameFragment$initData$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(String str) {
                if (cdhnwfbx.vmkneqpo(str, "OPEN")) {
                    BalootGameFragment.ircdkpjt(this.rayksgxt, true);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        irmysgfb().ikhwpfjl.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<String, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.game.BalootGameFragment$initData$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(String str) {
                double dCmnpsoju;
                String str2 = str;
                if (str2 != null) {
                    BalootGameFragment balootGameFragment = this.rayksgxt;
                    if (cmdkheqj.rayksgxt(balootGameFragment.requireActivity())) {
                        dCmnpsoju = adhwqgfj.ivramyku(balootGameFragment.requireActivity()) + ikhwpfjl.cmnpsoju();
                    } else {
                        dCmnpsoju = ikhwpfjl.cmnpsoju();
                    }
                    DecimalFormat decimalFormat = new DecimalFormat("#.####");
                    double dAmeqpsol = ((double) ((ikhwpfjl.ameqpsol() / 6) + (ikhwpfjl.vmkneqpo(80.0f) + adhwqgfj.ivramyku(balootGameFragment.requireActivity())))) / dCmnpsoju;
                    double dVmkneqpo = ((double) ikhwpfjl.vmkneqpo(100.0f)) / dCmnpsoju;
                    BalootGameRoomInfo balootGameRoomInfo = (BalootGameRoomInfo) balootGameFragment.irmysgfb().adhwqgfj.rayksgxt();
                    String strIhpsofjb = balootGameRoomInfo != null ? balootGameRoomInfo.ihpsofjb() : null;
                    String str3 = decimalFormat.format(dAmeqpsol);
                    String str4 = decimalFormat.format(dVmkneqpo);
                    BalootGameRoomInfo balootGameRoomInfo2 = (BalootGameRoomInfo) balootGameFragment.irmysgfb().adhwqgfj.rayksgxt();
                    String strRmykpgbt = balootGameRoomInfo2 != null ? balootGameRoomInfo2.rmykpgbt() : null;
                    StringBuilder sb = new StringBuilder();
                    sb.append(str2);
                    sb.append("?account=");
                    sb.append(strIhpsofjb);
                    sb.append("&top=");
                    sb.append(str3);
                    balootGameFragment.vrmdykex = cmnpsoju.rmykpgbt(sb, "&bottom=", str4, "&roomId=", strRmykpgbt);
                    balootGameFragment.vrahqpbl().ivramyku.loadUrl(balootGameFragment.vrmdykex);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    public final void onDestroy() {
        super.onDestroy();
        vrahqpbl().ivramyku.destroy();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        int iCmnpsoju;
        ConstraintLayout.vmkneqpo layoutParams = vrahqpbl().cmnpsoju.getLayoutParams();
        cdhnwfbx.rayksgxt(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.vmkneqpo vmkneqpoVar = layoutParams;
        if (cmdkheqj.rayksgxt(requireActivity())) {
            iCmnpsoju = adhwqgfj.ivramyku(requireActivity()) + ikhwpfjl.cmnpsoju();
        } else {
            iCmnpsoju = ikhwpfjl.cmnpsoju();
        }
        int iAmeqpsol = (ikhwpfjl.ameqpsol() / 6) + ikhwpfjl.vmkneqpo(80.0f) + adhwqgfj.ivramyku(requireActivity());
        ((ViewGroup.MarginLayoutParams) vmkneqpoVar).topMargin = ((((iCmnpsoju - iAmeqpsol) - (ikhwpfjl.vmkneqpo(100.0f) / iCmnpsoju)) / 2) + iAmeqpsol) - ikhwpfjl.vmkneqpo(100.0f);
        vrahqpbl().cmnpsoju.setLayoutParams(vmkneqpoVar);
        vrahqpbl().ivramyku.getSettings().setJavaScriptEnabled(true);
        vrahqpbl().ivramyku.getSettings().setAllowFileAccessFromFileURLs(true);
        vrahqpbl().ivramyku.getSettings().setAllowUniversalAccessFromFileURLs(true);
        vrahqpbl().ivramyku.getSettings().setUseWideViewPort(true);
        vrahqpbl().ivramyku.getSettings().setDomStorageEnabled(true);
        vrahqpbl().ivramyku.getSettings().setAllowFileAccess(true);
        vrahqpbl().ivramyku.getSettings().setDefaultTextEncodingName("UTF-8");
        vrahqpbl().ivramyku.getSettings().setMixedContentMode(0);
        vmkneqpo vmkneqpoVar2 = new vmkneqpo();
        BalootWebViewClient balootWebViewClient = this.irdyhqob;
        balootWebViewClient.getClass();
        balootWebViewClient.ikhwpfjl = vmkneqpoVar2;
        vrahqpbl().ivramyku.setWebViewClient(balootWebViewClient);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
    }
}