package com.voiceroom.ui.fragment;

import com.bufallobill.pikatburungributmerdu.R;

import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.hnqsgjbt;
import com.example.common.utils.iramdesf;
import com.example.common.widget.MarqueeTextView;
import com.example.common.widget.SVGAImageView2;
import com.net.retrofit.bean.Idnentification;
import com.net.retrofit.bean.VoiceRoomVipResponse;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.ui.activity.VoiceRoomVipActivity;
import com.voiceroom.ui.adapter.VoiceRoomVipIdAdapter;
import com.voiceroom.ui.adapter.VoiceRoomVipPrivilegeAdapter;
import com.voiceroom.ui.viewmodel.VoiceRoomVipViewModel;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.Lambda;
import rykwsojt.cmykgofl;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomVipFragment extends BaseFragment<cmykgofl> {
    public String cmdkheqj;
    public List<VoiceRoomVipActivity.VipBeanItemBean> ihpsofjb;
    public final ViewModelLazy ikhwpfjl = cmykqsjt.vmkneqpo(this, kotlin.jvm.internal.ircmdwst.vmkneqpo(VoiceRoomVipViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.fragment.VoiceRoomVipFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.fragment.VoiceRoomVipFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public VoiceRoomVipPrivilegeAdapter irdyhqob;
    public VoiceRoomVipActivity.VipBean rmdnweqx;
    public VoiceRoomVipActivity.VipBeanItem rmykpgbt;
    public VoiceRoomVipResponse vrdkhpbx;
    public VoiceRoomVipIdAdapter vrmdykex;
    public com.example.common.basemvp.dialog.vrmdykex vryhnwqf;

    public static final class cmnpsoju implements neqsfblt, kotlin.jvm.internal.ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public cmnpsoju(irckwqgf.rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = (Lambda) rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof neqsfblt) || !(obj instanceof kotlin.jvm.internal.ihpsofjb)) {
                return false;
            }
            return this.vmkneqpo.equals(((kotlin.jvm.internal.ihpsofjb) obj).vmkneqpo());
        }

        public final int hashCode() {
            return this.vmkneqpo.hashCode();
        }

        @Override // kotlin.jvm.internal.ihpsofjb
        public final kotlin.cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    public static final class vmkneqpo implements com.example.common.basemvp.dialog.vrmdykex.vmkneqpo {
        public vmkneqpo() {
        }

        public final void vmkneqpo(boolean z) {
            VoiceRoomVipFragment voiceRoomVipFragment;
            VoiceRoomVipResponse voiceRoomVipResponse;
            String id;
            if (!z || (voiceRoomVipResponse = (voiceRoomVipFragment = VoiceRoomVipFragment.this).vrdkhpbx) == null || (id = voiceRoomVipResponse.getId()) == null) {
                return;
            }
            voiceRoomVipFragment.rmykpgbt(true);
            voiceRoomVipFragment.ircdkpjt().ivramyku(id);
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final boolean dkqsgfxu() {
        return true;
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_vip, (ViewGroup) null, false);
        int i = R.id.cl_bottom;
        ConstraintLayout constraintLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_bottom, constraintLayoutInflate);
        if (constraintLayoutIcdkqoxt != null) {
            ConstraintLayout constraintLayout = constraintLayoutInflate;
            i = R.id.img_voice_room_id_left;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.img_voice_room_id_left, constraintLayoutInflate) != null) {
                i = R.id.img_voice_room_id_right;
                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.img_voice_room_id_right, constraintLayoutInflate) != null) {
                    i = R.id.img_voice_room_privilege_left;
                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.img_voice_room_privilege_left, constraintLayoutInflate) != null) {
                        i = R.id.img_voice_room_privilege_right;
                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.img_voice_room_privilege_right, constraintLayoutInflate) != null) {
                            i = R.id.img_voice_room_vip_bottom;
                            ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.img_voice_room_vip_bottom, constraintLayoutInflate);
                            if (imageViewIcdkqoxt != null) {
                                i = R.id.img_voice_room_vip_line;
                                ImageView imageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.img_voice_room_vip_line, constraintLayoutInflate);
                                if (imageViewIcdkqoxt2 != null) {
                                    i = R.id.img_voice_room_vip_top;
                                    SVGAImageView2 sVGAImageView2Icdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.img_voice_room_vip_top, constraintLayoutInflate);
                                    if (sVGAImageView2Icdkqoxt != null) {
                                        i = R.id.img_voice_room_vip_top_bg;
                                        ImageView imageViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.img_voice_room_vip_top_bg, constraintLayoutInflate);
                                        if (imageViewIcdkqoxt3 != null) {
                                            i = R.id.rv_voice_room_id_list;
                                            RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_voice_room_id_list, constraintLayoutInflate);
                                            if (recyclerViewIcdkqoxt != null) {
                                                i = R.id.rv_voice_room_privilege_list;
                                                RecyclerView recyclerViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_voice_room_privilege_list, constraintLayoutInflate);
                                                if (recyclerViewIcdkqoxt2 != null) {
                                                    i = R.id.tv_buy;
                                                    MarqueeTextView marqueeTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_buy, constraintLayoutInflate);
                                                    if (marqueeTextViewIcdkqoxt != null) {
                                                        i = R.id.tv_coming_soon;
                                                        TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_coming_soon, constraintLayoutInflate);
                                                        if (textViewIcdkqoxt != null) {
                                                            i = R.id.tv_vip_price;
                                                            TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_vip_price, constraintLayoutInflate);
                                                            if (textViewIcdkqoxt2 != null) {
                                                                i = R.id.tv_vip_time;
                                                                TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_vip_time, constraintLayoutInflate);
                                                                if (textViewIcdkqoxt3 != null) {
                                                                    i = R.id.tv_voice_room_id;
                                                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_id, constraintLayoutInflate) != null) {
                                                                        i = R.id.tv_voice_room_privilege;
                                                                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_privilege, constraintLayoutInflate) != null) {
                                                                            return new cmykgofl(constraintLayout, constraintLayoutIcdkqoxt, constraintLayout, imageViewIcdkqoxt, imageViewIcdkqoxt2, sVGAImageView2Icdkqoxt, imageViewIcdkqoxt3, recyclerViewIcdkqoxt, recyclerViewIcdkqoxt2, marqueeTextViewIcdkqoxt, textViewIcdkqoxt, textViewIcdkqoxt2, textViewIcdkqoxt3);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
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

    public final VoiceRoomVipViewModel ircdkpjt() {
        return (VoiceRoomVipViewModel) this.ikhwpfjl.getValue();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
        ircdkpjt().adhwqgfj.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomVipResponse, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomVipFragment$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(VoiceRoomVipResponse voiceRoomVipResponse) {
                VoiceRoomVipResponse voiceRoomVipResponse2 = voiceRoomVipResponse;
                VoiceRoomVipFragment voiceRoomVipFragment = this.rayksgxt;
                if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(voiceRoomVipFragment.ircdkpjt().ikhwpfjl.rayksgxt(), voiceRoomVipFragment.cmdkheqj)) {
                    String strIvramyku = voiceRoomVipResponse2 != null ? voiceRoomVipResponse2.ivramyku() : null;
                    kotlin.rayksgxt rayksgxtVar = StringExtKt.vmkneqpo;
                    if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(strIvramyku, "YES")) {
                        cmykgofl cmykgoflVarVrahqpbl = voiceRoomVipFragment.vrahqpbl();
                        String string = voiceRoomVipFragment.getString(R.string.voiceroom_text_acquisition_time_format);
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(string, "getString(R.string.voice…_acquisition_time_format)");
                        cmykgoflVarVrahqpbl.ihpsofjb.setText(String.format(string, Arrays.copyOf(new Object[]{com.example.common.utils.ivramyku.ivramyku().vmkneqpo(voiceRoomVipResponse2 != null ? voiceRoomVipResponse2.rayksgxt() : null)}, 1)));
                        voiceRoomVipFragment.vrahqpbl().cmdkheqj.setText(voiceRoomVipFragment.getString(R.string.voiceroom_text_renew_vip));
                        hnqsgjbt.adhwqgfj(voiceRoomVipFragment.vrahqpbl().ihpsofjb, true);
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().vrmdykex.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<Integer, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomVipFragment$initData$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Integer num) {
                Integer num2 = num;
                VoiceRoomVipFragment voiceRoomVipFragment = this.rayksgxt;
                if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(voiceRoomVipFragment.ircdkpjt().ikhwpfjl.rayksgxt(), voiceRoomVipFragment.cmdkheqj)) {
                    voiceRoomVipFragment.rmykpgbt(false);
                    if (num2 != null && num2.intValue() == 200) {
                        mdhnqpfx.ikhwpfjl.cmnpsoju(StringExtKt.rayksgxt(R.string.voiceroom_text_purchase_successful));
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().ivramyku.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<List<? extends VoiceRoomVipResponse>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomVipFragment$initData$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends VoiceRoomVipResponse> list) {
                String strVmkneqpo;
                String strVmkneqpo2;
                String name;
                List<? extends VoiceRoomVipResponse> list2 = list;
                if (list2 != null) {
                    for (VoiceRoomVipResponse voiceRoomVipResponse : (Iterable) list2) {
                        String name2 = voiceRoomVipResponse.getName();
                        VoiceRoomVipFragment voiceRoomVipFragment = this.rayksgxt;
                        boolean z = false;
                        if (kotlin.text.rachnptu.rmdnweqx(name2, voiceRoomVipFragment.cmdkheqj, false)) {
                            voiceRoomVipFragment.vrdkhpbx = voiceRoomVipResponse;
                            cmykgofl cmykgoflVarVrahqpbl = voiceRoomVipFragment.vrahqpbl();
                            VoiceRoomVipResponse voiceRoomVipResponse2 = voiceRoomVipFragment.vrdkhpbx;
                            if (voiceRoomVipResponse2 == null || (strVmkneqpo = voiceRoomVipResponse2.cmnpsoju()) == null) {
                                VoiceRoomVipResponse voiceRoomVipResponse3 = voiceRoomVipFragment.vrdkhpbx;
                                strVmkneqpo = voiceRoomVipResponse3 != null ? voiceRoomVipResponse3.vmkneqpo() : null;
                            }
                            float f = 133;
                            cmykgoflVarVrahqpbl.adhwqgfj.rmykpgbt(iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f), strVmkneqpo);
                            Iterable iterableAdhwqgfj = voiceRoomVipResponse.adhwqgfj();
                            if (iterableAdhwqgfj != null) {
                                int i = 0;
                                for (Object obj : iterableAdhwqgfj) {
                                    int i2 = i + 1;
                                    if (i < 0) {
                                        kotlin.collections.rachnptu.irdyhqob();
                                        throw null;
                                    }
                                    Idnentification idnentification = (Idnentification) obj;
                                    List<VoiceRoomVipActivity.VipBeanItemBean> list3 = voiceRoomVipFragment.ihpsofjb;
                                    VoiceRoomVipActivity.VipBeanItemBean vipBeanItemBean = list3 != null ? (VoiceRoomVipActivity.VipBeanItemBean) list3.get(i) : null;
                                    String str = "";
                                    if (vipBeanItemBean != null) {
                                        if (idnentification == null || (name = idnentification.getName()) == null) {
                                            name = "";
                                        }
                                        vipBeanItemBean.rayksgxt(name);
                                    }
                                    List<VoiceRoomVipActivity.VipBeanItemBean> list4 = voiceRoomVipFragment.ihpsofjb;
                                    VoiceRoomVipActivity.VipBeanItemBean vipBeanItemBean2 = list4 != null ? (VoiceRoomVipActivity.VipBeanItemBean) list4.get(i) : null;
                                    if (vipBeanItemBean2 != null) {
                                        if (idnentification != null && (strVmkneqpo2 = idnentification.vmkneqpo()) != null) {
                                            str = strVmkneqpo2;
                                        }
                                        vipBeanItemBean2.ivramyku(str);
                                    }
                                    i = i2;
                                }
                            }
                            VoiceRoomVipIdAdapter voiceRoomVipIdAdapter = voiceRoomVipFragment.vrmdykex;
                            if (voiceRoomVipIdAdapter != null) {
                                voiceRoomVipIdAdapter.notifyDataSetChanged();
                            }
                            VoiceRoomVipPrivilegeAdapter voiceRoomVipPrivilegeAdapter = voiceRoomVipFragment.irdyhqob;
                            if (voiceRoomVipPrivilegeAdapter != null) {
                                voiceRoomVipPrivilegeAdapter.vmnepjlt(voiceRoomVipResponse.vrmdykex());
                            }
                            hnqsgjbt.adhwqgfj(voiceRoomVipFragment.vrahqpbl().rmdnweqx, !voiceRoomVipResponse.irdyhqob());
                            hnqsgjbt.adhwqgfj(voiceRoomVipFragment.vrahqpbl().rmykpgbt, voiceRoomVipResponse.irdyhqob());
                            TextView textView = voiceRoomVipFragment.vrahqpbl().ihpsofjb;
                            if (voiceRoomVipResponse.irdyhqob()) {
                                String strIvramyku = voiceRoomVipResponse.ivramyku();
                                kotlin.rayksgxt rayksgxtVar = StringExtKt.vmkneqpo;
                                if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(strIvramyku, "YES")) {
                                    z = true;
                                }
                            }
                            hnqsgjbt.adhwqgfj(textView, z);
                            hnqsgjbt.adhwqgfj(voiceRoomVipFragment.vrahqpbl().cmdkheqj, voiceRoomVipResponse.irdyhqob());
                            if (voiceRoomVipResponse.irdyhqob()) {
                                cmykgofl cmykgoflVarVrahqpbl2 = voiceRoomVipFragment.vrahqpbl();
                                String string = voiceRoomVipFragment.getString(R.string.voiceroom_text_vip_price_format);
                                Object[] objArr = {voiceRoomVipResponse.ikhwpfjl(), voiceRoomVipResponse.ameqpsol()};
                                int i3 = mdhnqpfx.ivramyku.vmkneqpo;
                                cmykgoflVarVrahqpbl2.rmykpgbt.setText(String.format(Locale.CHINA, string, objArr));
                                String strIvramyku2 = voiceRoomVipResponse.ivramyku();
                                kotlin.rayksgxt rayksgxtVar2 = StringExtKt.vmkneqpo;
                                if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(strIvramyku2, "YES")) {
                                    cmykgofl cmykgoflVarVrahqpbl3 = voiceRoomVipFragment.vrahqpbl();
                                    String string2 = voiceRoomVipFragment.getString(R.string.voiceroom_text_acquisition_time_format);
                                    kotlin.jvm.internal.cdhnwfbx.ivramyku(string2, "getString(R.string.voice…_acquisition_time_format)");
                                    cmykgoflVarVrahqpbl3.ihpsofjb.setText(String.format(string2, Arrays.copyOf(new Object[]{com.example.common.utils.ivramyku.ivramyku().vmkneqpo(voiceRoomVipResponse.rayksgxt())}, 1)));
                                    voiceRoomVipFragment.vrahqpbl().cmdkheqj.setText(voiceRoomVipFragment.getString(R.string.voiceroom_text_renew_vip));
                                } else {
                                    voiceRoomVipFragment.vrahqpbl().cmdkheqj.setText(voiceRoomVipFragment.getString(R.string.text_buy));
                                }
                            }
                        }
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    public final void onDestroy() {
        super.onDestroy();
        ircdkpjt().adhwqgfj.rmykpgbt(this);
        ircdkpjt().vrmdykex.rmykpgbt(this);
        ircdkpjt().ivramyku.rmykpgbt(this);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void onDestroyView() {
        super.onDestroyView();
        vrahqpbl().adhwqgfj.clearAnimation();
        vrahqpbl().adhwqgfj.vrmdykex();
        vrahqpbl().vrmdykex.setAdapter((RecyclerView.Adapter) null);
        vrahqpbl().irdyhqob.setAdapter((RecyclerView.Adapter) null);
        this.vrmdykex = null;
        this.irdyhqob = null;
        com.example.common.basemvp.dialog.vrmdykex vrmdykexVar = this.vryhnwqf;
        if (vrmdykexVar != null) {
            vrmdykexVar.dismiss();
        }
        this.vryhnwqf = null;
        this.rmdnweqx = null;
        this.rmykpgbt = null;
        this.ihpsofjb = null;
        this.vrdkhpbx = null;
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().cmdkheqj, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomVipFragment$initListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                String strIkhwpfjl;
                String str;
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                VoiceRoomVipFragment voiceRoomVipFragment = this.rayksgxt;
                VoiceRoomVipResponse voiceRoomVipResponse = voiceRoomVipFragment.vrdkhpbx;
                if (voiceRoomVipResponse != null) {
                    if (kotlin.text.rachnptu.rmdnweqx(voiceRoomVipResponse.ivramyku(), "YES", false)) {
                        String string = voiceRoomVipFragment.getString(R.string.voiceroom_text_renew_vip_tip_format);
                        VoiceRoomVipResponse voiceRoomVipResponse2 = voiceRoomVipFragment.vrdkhpbx;
                        strIkhwpfjl = voiceRoomVipResponse2 != null ? voiceRoomVipResponse2.ikhwpfjl() : null;
                        int i = mdhnqpfx.ivramyku.vmkneqpo;
                        str = String.format(Locale.CHINA, string, new Object[]{strIkhwpfjl});
                    } else {
                        String string2 = voiceRoomVipFragment.getString(R.string.voiceroom_text_buy_vip_tip_format);
                        VoiceRoomVipResponse voiceRoomVipResponse3 = voiceRoomVipFragment.vrdkhpbx;
                        strIkhwpfjl = voiceRoomVipResponse3 != null ? voiceRoomVipResponse3.ikhwpfjl() : null;
                        int i2 = mdhnqpfx.ivramyku.vmkneqpo;
                        str = String.format(Locale.CHINA, string2, new Object[]{strIkhwpfjl});
                    }
                    com.example.common.basemvp.dialog.vrmdykex vrmdykexVar = voiceRoomVipFragment.vryhnwqf;
                    if (vrmdykexVar != null) {
                        vrmdykexVar.adhwqgfj(str);
                    }
                    com.example.common.basemvp.dialog.vrmdykex vrmdykexVar2 = voiceRoomVipFragment.vryhnwqf;
                    if (vrmdykexVar2 != null) {
                        vrmdykexVar2.show();
                    }
                    voiceRoomVipFragment.ircdkpjt().ikhwpfjl.ihpsofjb(voiceRoomVipFragment.cmdkheqj);
                    voiceRoomVipFragment.ircdkpjt().adhwqgfj.ihpsofjb(voiceRoomVipFragment.vrdkhpbx);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.basemvp.dialog.vrmdykex vrmdykexVar = this.vryhnwqf;
        if (vrmdykexVar != null) {
            vrmdykexVar.irdyhqob = new vmkneqpo();
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        if (this.vryhnwqf == null) {
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            kotlin.jvm.internal.cdhnwfbx.ivramyku(fragmentActivityRequireActivity, "requireActivity()");
            this.vryhnwqf = new com.example.common.basemvp.dialog.vrmdykex(fragmentActivityRequireActivity, -1);
        }
        Bundle arguments = getArguments();
        this.cmdkheqj = arguments != null ? arguments.getString("vipName") : null;
        Bundle arguments2 = getArguments();
        this.rmdnweqx = (VoiceRoomVipActivity.VipBean) (arguments2 != null ? arguments2.getSerializable("vipResBean") : null);
        Bundle arguments3 = getArguments();
        VoiceRoomVipActivity.VipBeanItem vipBeanItem = (VoiceRoomVipActivity.VipBeanItem) (arguments3 != null ? arguments3.getSerializable("vipItemList") : null);
        this.rmykpgbt = vipBeanItem;
        this.ihpsofjb = vipBeanItem != null ? vipBeanItem.ameqpsol() : null;
        cmykgofl cmykgoflVarVrahqpbl = vrahqpbl();
        VoiceRoomVipActivity.VipBean vipBean = this.rmdnweqx;
        cmykgoflVarVrahqpbl.ikhwpfjl.setImageResource(vipBean != null ? vipBean.ikhwpfjl() : 0);
        cmykgofl cmykgoflVarVrahqpbl2 = vrahqpbl();
        VoiceRoomVipActivity.VipBean vipBean2 = this.rmdnweqx;
        cmykgoflVarVrahqpbl2.ivramyku.setImageResource(vipBean2 != null ? vipBean2.adhwqgfj() : 0);
        cmykgofl cmykgoflVarVrahqpbl3 = vrahqpbl();
        VoiceRoomVipActivity.VipBean vipBean3 = this.rmdnweqx;
        cmykgoflVarVrahqpbl3.rayksgxt.setImageResource(vipBean3 != null ? vipBean3.cmnpsoju() : 0);
        cmykgofl cmykgoflVarVrahqpbl4 = vrahqpbl();
        VoiceRoomVipActivity.VipBean vipBean4 = this.rmdnweqx;
        cmykgoflVarVrahqpbl4.ameqpsol.setBackgroundColor(Color.parseColor(vipBean4 != null ? vipBean4.vmkneqpo() : null));
        cmykgofl cmykgoflVarVrahqpbl5 = vrahqpbl();
        VoiceRoomVipActivity.VipBean vipBean5 = this.rmdnweqx;
        cmykgoflVarVrahqpbl5.cmnpsoju.setBackgroundResource(vipBean5 != null ? vipBean5.ameqpsol() : 0);
        VoiceRoomVipActivity.VipBeanItem vipBeanItem2 = this.rmykpgbt;
        String strCmnpsoju = vipBeanItem2 != null ? vipBeanItem2.cmnpsoju() : null;
        VoiceRoomVipActivity.VipBeanItem vipBeanItem3 = this.rmykpgbt;
        this.vrmdykex = new VoiceRoomVipIdAdapter(strCmnpsoju, vipBeanItem3 != null ? Integer.valueOf(vipBeanItem3.vmkneqpo()) : null);
        VoiceRoomVipActivity.VipBeanItem vipBeanItem4 = this.rmykpgbt;
        this.irdyhqob = new VoiceRoomVipPrivilegeAdapter(vipBeanItem4 != null ? vipBeanItem4.cmnpsoju() : null, this.cmdkheqj);
        vrahqpbl().vrmdykex.setLayoutManager(new GridLayoutManager(getActivity(), 3));
        vrahqpbl().vrmdykex.setAdapter(this.vrmdykex);
        vrahqpbl().irdyhqob.setLayoutManager(new GridLayoutManager(getActivity(), 3));
        vrahqpbl().irdyhqob.setAdapter(this.irdyhqob);
        VoiceRoomVipIdAdapter voiceRoomVipIdAdapter = this.vrmdykex;
        if (voiceRoomVipIdAdapter != null) {
            voiceRoomVipIdAdapter.vmnepjlt(this.ihpsofjb);
        }
    }
}