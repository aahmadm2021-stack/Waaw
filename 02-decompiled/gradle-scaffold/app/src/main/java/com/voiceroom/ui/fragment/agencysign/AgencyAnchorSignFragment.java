package com.voiceroom.ui.fragment.agencysign;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.content.Context;
import android.content.SharedPreferences;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.ivmyhnfx;
import androidx.lifecycle.neqsfblt;
import com.bumptech.glide.request.ikhwpfjl;
import com.example.common.basemvp.dialog.vrmdykex;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.hnqsgjbt;
import com.example.common.widget.webview.RuleWebView;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.ui.viewmodel.AgencySignCeremonyViewModel;
import com.voiceroom.ui.viewmodel.agency.AgencyMemberInviteViewModel;
import irckwqgf.rmykpgbt;
import java.util.Arrays;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import mdhnqpfx.adhwqgfj;
import rcmqpgjt.imynwpfb;
import rykwsojt.vdneqflu;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Agency / Agent / Celebrity Role
 * Detected Roles: Agency / Agent / Celebrity / Official
 * Domain Role Signals: voiceroom
 */

public final class AgencyAnchorSignFragment extends BaseFragment<vdneqflu> {
    public final ViewModelLazy ikhwpfjl = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(AgencySignCeremonyViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.fragment.agencysign.AgencyAnchorSignFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.fragment.agencysign.AgencyAnchorSignFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final vmkneqpo irdyhqob;
    public final ViewModelLazy vrmdykex;

    public static final class ameqpsol implements vrmdykex.vmkneqpo {
        public ameqpsol() {
        }

        public final void vmkneqpo(boolean z) {
            imdkhjlx.vmkneqpo.cmnpsoju().getClass();
            imdkhjlx.vmkneqpo.vmkneqpo("/module_login/activity/main").withFlags(603979776).navigation(AgencyAnchorSignFragment.this.requireActivity());
        }
    }

    public static final class cmnpsoju implements neqsfblt, ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public cmnpsoju(rmykpgbt rmykpgbtVar) {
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

    public static final class vmkneqpo extends mhneqsgj.cmhnepox {
        public vmkneqpo() {
        }

        public final void onProgressChanged(WebView webView, int i) {
            super/*mhneqsgj.ivmyhnfx*/.onProgressChanged(webView, i);
            ImageView imageView = AgencyAnchorSignFragment.this.vrahqpbl().cmnpsoju;
            cdhnwfbx.ivramyku(imageView, "mBinding.ivLoading");
            hnqsgjbt.adhwqgfj(imageView, i < 100);
        }
    }

    public AgencyAnchorSignFragment() {
        final irckwqgf.vmkneqpo<Fragment> vmkneqpoVar = new irckwqgf.vmkneqpo<Fragment>() { // from class: com.voiceroom.ui.fragment.agencysign.AgencyAnchorSignFragment$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final Fragment invoke() {
                return this;
            }
        };
        this.vrmdykex = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(AgencyMemberInviteViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.fragment.agencysign.AgencyAnchorSignFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                cmhnepox viewModelStore = ((ivmyhnfx) vmkneqpoVar.invoke()).getViewModelStore();
                cdhnwfbx.ivramyku(viewModelStore, "ownerProducer().viewModelStore");
                return viewModelStore;
            }
        }, (irckwqgf.vmkneqpo) null);
        this.irdyhqob = new vmkneqpo();
    }

    public static final void ircdkpjt(AgencyAnchorSignFragment agencyAnchorSignFragment, String str) {
        FragmentActivity fragmentActivityRequireActivity = agencyAnchorSignFragment.requireActivity();
        cdhnwfbx.ivramyku(fragmentActivityRequireActivity, "requireActivity()");
        vrmdykex vrmdykexVar = new vrmdykex(fragmentActivityRequireActivity, 1);
        vrmdykexVar.adhwqgfj(str);
        vrmdykexVar.vrmdykex(StringExtKt.rayksgxt(R.string.text_ok));
        vrmdykexVar.show();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_agency_anchor_sign, (ViewGroup) null, false);
        int i = R.id.ivLoading;
        ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ivLoading, constraintLayoutInflate);
        if (imageViewIcdkqoxt != null) {
            i = R.id.tv_enter;
            TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_enter, constraintLayoutInflate);
            if (textViewIcdkqoxt != null) {
                i = R.id.web_rule;
                RuleWebView ruleWebViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.web_rule, constraintLayoutInflate);
                if (ruleWebViewIcdkqoxt != null) {
                    return new vdneqflu(constraintLayoutInflate, imageViewIcdkqoxt, textViewIcdkqoxt, ruleWebViewIcdkqoxt);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final AgencySignCeremonyViewModel irmysgfb() {
        return (AgencySignCeremonyViewModel) this.ikhwpfjl.getValue();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void onDestroyView() {
        RuleWebView ruleWebView = vrahqpbl().rayksgxt;
        ruleWebView.stopLoading();
        ruleWebView.setWebChromeClient((WebChromeClient) null);
        ruleWebView.loadUrl("about:blank");
        ruleWebView.clearHistory();
        ruleWebView.removeJavascriptInterface("android");
        ruleWebView.removeAllViews();
        ruleWebView.destroy();
        com.bumptech.glide.ameqpsol.cmnpsoju(getContext()).rayksgxt(this).ihpsofjb(vrahqpbl().cmnpsoju);
        super.onDestroyView();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst ircmdwstVar) {
        irmysgfb().vrmdykex.adhwqgfj(ircmdwstVar, new cmnpsoju(new rmykpgbt<String, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.agencysign.AgencyAnchorSignFragment.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(String str) {
                String it = str;
                cdhnwfbx.ivramyku(it, "it");
                AgencyAnchorSignFragment.ircdkpjt(AgencyAnchorSignFragment.this, it);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ViewModelLazy viewModelLazy = this.vrmdykex;
        ((AgencyMemberInviteViewModel) viewModelLazy.getValue()).ikhwpfjl.adhwqgfj(ircmdwstVar, new com.voiceroom.ui.fragment.agencysign.vmkneqpo(this, 0));
        ((AgencyMemberInviteViewModel) viewModelLazy.getValue()).vrmdykex.adhwqgfj(ircmdwstVar, new cmnpsoju(new rmykpgbt<imynwpfb, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.agencysign.AgencyAnchorSignFragment.setLiveDataObserve.3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(imynwpfb imynwpfbVar) {
                String strCmnpsoju;
                imynwpfb imynwpfbVar2 = imynwpfbVar;
                if (imynwpfbVar2 == null || (strCmnpsoju = imynwpfbVar2.cmnpsoju()) == null) {
                    strCmnpsoju = "";
                }
                AgencyAnchorSignFragment.ircdkpjt(AgencyAnchorSignFragment.this, strCmnpsoju);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().ameqpsol, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.agencysign.AgencyAnchorSignFragment$initListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                String strVmkneqpo;
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                AgencyAnchorSignFragment agencyAnchorSignFragment = this.rayksgxt;
                if (agencyAnchorSignFragment.irmysgfb().cmdkheqj == null) {
                    agencyAnchorSignFragment.irmysgfb().ikhwpfjl();
                } else {
                    AgencyMemberInviteViewModel agencyMemberInviteViewModel = (AgencyMemberInviteViewModel) agencyAnchorSignFragment.vrmdykex.getValue();
                    String str = agencyAnchorSignFragment.irmysgfb().cmdkheqj;
                    String str2 = "";
                    if (str == null) {
                        str = "";
                    }
                    rcmqpgjt.rmykpgbt rmykpgbtVar = agencyAnchorSignFragment.irmysgfb().rmdnweqx;
                    if (rmykpgbtVar != null && (strVmkneqpo = rmykpgbtVar.vmkneqpo()) != null) {
                        str2 = strVmkneqpo;
                    }
                    agencyMemberInviteViewModel.adhwqgfj(str, str2);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        vdneqflu vdneqfluVarVrahqpbl = vrahqpbl();
        String str = com.example.module_net.http.vmkneqpo.cmnpsoju;
        if (str == null) {
            str = String.format("https://inapp.%s/", Arrays.copyOf(new Object[]{iahnplxt.vmkneqpo.vmkneqpo[0]}, 1));
            Context context = adhwqgfj.vmkneqpo;
            if (context == null) {
                cdhnwfbx.vrdkhpbx("sContext");
                throw null;
            }
            SharedPreferences sharedPreferences = context.getSharedPreferences("domain_config", 0);
            cdhnwfbx.ivramyku(sharedPreferences, "sContext.getSharedPrefer…ME, Context.MODE_PRIVATE)");
            String string = sharedPreferences.getString("Base_H5_INAPP_Url", str);
            if (string != null) {
                str = string;
            }
            com.example.module_net.http.vmkneqpo.cmnpsoju = str;
        }
        vdneqfluVarVrahqpbl.rayksgxt.loadUrl(str.concat("rules/guild-signing.html"));
        vrahqpbl().rayksgxt.setWebChromeClient(this.irdyhqob);
        com.bumptech.glide.ameqpsol.ivramyku(vrahqpbl().cmnpsoju).rmykpgbt().iykwgfbx(R.mipmap.loading_tail).icmdnblx(new ikhwpfjl()).irneqjbt(true).acyesfbt(vrahqpbl().cmnpsoju);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }
}