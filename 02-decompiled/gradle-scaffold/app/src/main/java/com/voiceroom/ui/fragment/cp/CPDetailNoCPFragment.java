package com.voiceroom.ui.fragment.cp;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import akeqsjxt.imynwpfb;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.utils.EnterVoiceRoomUtils;
import com.example.common.utils.hnqsgjbt;
import com.example.common.utils.iramdesf;
import com.example.common.utils.myweqsfj;
import com.example.common.widget.AgeGenderView;
import com.example.common.widget.GradientMarqueeTextView;
import com.example.common.widget.MarqueeTextView;
import com.example.common.widget.UserIdView;
import com.example.module_net.response.UserBean;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.ui.adapter.cp.CpTokenAdapter;
import com.voiceroom.ui.viewmodel.cp.CpDetailViewModel;
import irckwqgf.rmykpgbt;
import java.util.List;
import kotlin.cmnpsoju;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import kotlin.reflect.cdhnwfbx;
import mdhnqpfx.ikhwpfjl;
import rcmqpgjt.cmywepol;
import rcmqpgjt.irayejlu;
import rmwflxtu.ameqpsol;
import rykwsojt.rcnqpjxt;

public final class CPDetailNoCPFragment extends BaseFragment<rcnqpjxt> {
    public final CpTokenAdapter ikhwpfjl = new CpTokenAdapter();
    public final ViewModelLazy vrmdykex = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(CpDetailViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.fragment.cp.CPDetailNoCPFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.fragment.cp.CPDetailNoCPFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });

    public static final class vmkneqpo implements neqsfblt, ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public vmkneqpo(rmykpgbt rmykpgbtVar) {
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
        public final cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_cp_detail_no_cp, (ViewGroup) null, false);
        int i = R.id.bottom_button;
        if (cdhnwfbx.icdkqoxt(R.id.bottom_button, constraintLayoutInflate) != null) {
            i = R.id.bottom_line;
            if (cdhnwfbx.icdkqoxt(R.id.bottom_line, constraintLayoutInflate) != null) {
                i = R.id.edt_search;
                EditText editTextIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.edt_search, constraintLayoutInflate);
                if (editTextIcdkqoxt != null) {
                    i = R.id.iv_avatar_bg;
                    if (cdhnwfbx.icdkqoxt(R.id.iv_avatar_bg, constraintLayoutInflate) != null) {
                        i = R.id.iv_avatar_blue;
                        ImageView imageViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.iv_avatar_blue, constraintLayoutInflate);
                        if (imageViewIcdkqoxt != null) {
                            i = R.id.iv_avatar_red;
                            if (cdhnwfbx.icdkqoxt(R.id.iv_avatar_red, constraintLayoutInflate) != null) {
                                i = R.id.iv_bottom_bg;
                                if (cdhnwfbx.icdkqoxt(R.id.iv_bottom_bg, constraintLayoutInflate) != null) {
                                    i = R.id.iv_level_rect_bg;
                                    if (cdhnwfbx.icdkqoxt(R.id.iv_level_rect_bg, constraintLayoutInflate) != null) {
                                        i = R.id.iv_title;
                                        if (cdhnwfbx.icdkqoxt(R.id.iv_title, constraintLayoutInflate) != null) {
                                            i = R.id.rv_cp_token;
                                            RecyclerView recyclerViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.rv_cp_token, constraintLayoutInflate);
                                            if (recyclerViewIcdkqoxt != null) {
                                                i = R.id.search_user;
                                                ConstraintLayout constraintLayoutIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.search_user, constraintLayoutInflate);
                                                if (constraintLayoutIcdkqoxt != null) {
                                                    int i2 = R.id.age_sex_view;
                                                    AgeGenderView ageGenderViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.age_sex_view, constraintLayoutIcdkqoxt);
                                                    if (ageGenderViewIcdkqoxt != null) {
                                                        i2 = R.id.iv_avatar;
                                                        ImageView imageViewIcdkqoxt2 = cdhnwfbx.icdkqoxt(R.id.iv_avatar, constraintLayoutIcdkqoxt);
                                                        if (imageViewIcdkqoxt2 != null) {
                                                            i2 = R.id.iv_user_region;
                                                            ImageView imageViewIcdkqoxt3 = cdhnwfbx.icdkqoxt(R.id.iv_user_region, constraintLayoutIcdkqoxt);
                                                            if (imageViewIcdkqoxt3 != null) {
                                                                ConstraintLayout constraintLayout = constraintLayoutIcdkqoxt;
                                                                i2 = R.id.tv_nickname;
                                                                GradientMarqueeTextView gradientMarqueeTextViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.tv_nickname, constraintLayoutIcdkqoxt);
                                                                if (gradientMarqueeTextViewIcdkqoxt != null) {
                                                                    i2 = R.id.tv_send_invite;
                                                                    MarqueeTextView marqueeTextViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.tv_send_invite, constraintLayoutIcdkqoxt);
                                                                    if (marqueeTextViewIcdkqoxt != null) {
                                                                        i2 = R.id.tv_user_id;
                                                                        UserIdView userIdViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.tv_user_id, constraintLayoutIcdkqoxt);
                                                                        if (userIdViewIcdkqoxt != null) {
                                                                            imynwpfb imynwpfbVar = new imynwpfb(constraintLayout, ageGenderViewIcdkqoxt, imageViewIcdkqoxt2, imageViewIcdkqoxt3, constraintLayout, gradientMarqueeTextViewIcdkqoxt, marqueeTextViewIcdkqoxt, userIdViewIcdkqoxt);
                                                                            i = R.id.tv_decorate_cp_room;
                                                                            TextView textViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.tv_decorate_cp_room, constraintLayoutInflate);
                                                                            if (textViewIcdkqoxt != null) {
                                                                                i = R.id.tv_invite;
                                                                                if (cdhnwfbx.icdkqoxt(R.id.tv_invite, constraintLayoutInflate) != null) {
                                                                                    i = R.id.tv_level_title;
                                                                                    if (cdhnwfbx.icdkqoxt(R.id.tv_level_title, constraintLayoutInflate) != null) {
                                                                                        i = R.id.tv_search;
                                                                                        TextView textViewIcdkqoxt2 = cdhnwfbx.icdkqoxt(R.id.tv_search, constraintLayoutInflate);
                                                                                        if (textViewIcdkqoxt2 != null) {
                                                                                            return new rcnqpjxt(constraintLayoutInflate, editTextIcdkqoxt, imageViewIcdkqoxt, recyclerViewIcdkqoxt, imynwpfbVar, textViewIcdkqoxt, textViewIcdkqoxt2);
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
                                                    throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutIcdkqoxt.getResources().getResourceName(i2)));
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

    public final CpDetailViewModel ircdkpjt() {
        return (CpDetailViewModel) this.vrmdykex.getValue();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
        ircdkpjt().ikhwpfjl();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst ircmdwstVar) {
        ircdkpjt().adhwqgfj.adhwqgfj(ircmdwstVar, new vmkneqpo(new rmykpgbt<List<? extends irayejlu>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.cp.CPDetailNoCPFragment.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends irayejlu> list) {
                CPDetailNoCPFragment.this.ikhwpfjl.vmnepjlt(list);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().ikhwpfjl.adhwqgfj(ircmdwstVar, new vmkneqpo(new rmykpgbt<cmywepol, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.cp.CPDetailNoCPFragment.setLiveDataObserve.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(cmywepol cmywepolVar) {
                cmywepol cmywepolVar2 = cmywepolVar;
                CPDetailNoCPFragment cPDetailNoCPFragment = CPDetailNoCPFragment.this;
                if (cmywepolVar2 == null) {
                    hnqsgjbt.adhwqgfj(cPDetailNoCPFragment.vrahqpbl().ivramyku.adhwqgfj, false);
                } else {
                    hnqsgjbt.adhwqgfj(cPDetailNoCPFragment.vrahqpbl().ivramyku.adhwqgfj, true);
                    float f = 56;
                    myweqsfj.ihpsofjb(cPDetailNoCPFragment.vrahqpbl().ivramyku.ameqpsol, cmywepolVar2.cmnpsoju(), iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f));
                    cPDetailNoCPFragment.vrahqpbl().ivramyku.ikhwpfjl.setText(cmywepolVar2.ikhwpfjl());
                    hnqsgjbt.rayksgxt(cPDetailNoCPFragment.vrahqpbl().ivramyku.ikhwpfjl, cmywepolVar2.cmdkheqj(), R.color.color_white);
                    myweqsfj.ivramyku(cPDetailNoCPFragment.vrahqpbl().ivramyku.rayksgxt, ameqpsol.vmkneqpo(cPDetailNoCPFragment.requireActivity(), cmywepolVar2.vrmdykex()), 4.0f);
                    AgeGenderView ageGenderView = cPDetailNoCPFragment.vrahqpbl().ivramyku.ivramyku;
                    String strValueOf = String.valueOf(cmywepolVar2.vmkneqpo());
                    String strIvramyku = cmywepolVar2.ivramyku();
                    int i = AgeGenderView.rayksgxt;
                    ageGenderView.vmkneqpo(R.drawable.bg_main_gender_1, strValueOf, strIvramyku);
                    cPDetailNoCPFragment.vrahqpbl().ivramyku.irdyhqob.setUserId(new UserIdView.vmkneqpo(cmywepolVar2.ihpsofjb(), cmywepolVar2.irdyhqob(), cmywepolVar2.rayksgxt(), cmywepolVar2.adhwqgfj()));
                    cPDetailNoCPFragment.vrahqpbl().ivramyku.vrmdykex.setEnabled(true);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().vrmdykex.adhwqgfj(ircmdwstVar, new vmkneqpo(new rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.cp.CPDetailNoCPFragment.setLiveDataObserve.3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                CPDetailNoCPFragment.this.vrahqpbl().ivramyku.vrmdykex.setEnabled(false);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        CpDetailViewModel cpDetailViewModelIrcdkpjt = ircdkpjt();
        cpDetailViewModelIrcdkpjt.rmdnweqx.adhwqgfj(ircmdwstVar, new vmkneqpo(new rmykpgbt<CpDetailViewModel.vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.cp.CPDetailNoCPFragment.setLiveDataObserve.4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(CpDetailViewModel.vmkneqpo vmkneqpoVar) {
                CpDetailViewModel.vmkneqpo it = vmkneqpoVar;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                boolean z = it instanceof CpDetailViewModel.vmkneqpo.cmnpsoju;
                final CPDetailNoCPFragment cPDetailNoCPFragment = CPDetailNoCPFragment.this;
                if (z) {
                    EnterVoiceRoomUtils.ivramyku(((CpDetailViewModel.vmkneqpo.cmnpsoju) it).vmkneqpo, new irckwqgf.vmkneqpo<kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.cp.CPDetailNoCPFragment.setLiveDataObserve.4.1
                        {
                            super(0);
                        }

                        @Override // irckwqgf.vmkneqpo
                        public final kotlin.cdhnwfbx invoke() {
                            FragmentActivity activity = cPDetailNoCPFragment.getActivity();
                            if (activity != null) {
                                activity.finish();
                            }
                            return kotlin.cdhnwfbx.vmkneqpo;
                        }
                    });
                } else if (it instanceof CpDetailViewModel.vmkneqpo.C٠٠٦٦vmkneqpo) {
                    imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                    imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/activity/voiceroom_create").navigation();
                    cPDetailNoCPFragment.requireActivity().finish();
                } else if (it instanceof CpDetailViewModel.vmkneqpo.ameqpsol) {
                    ikhwpfjl.cmnpsoju(((CpDetailViewModel.vmkneqpo.ameqpsol) it).vmkneqpo);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().ikhwpfjl, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.cp.CPDetailNoCPFragment$initListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                CPDetailNoCPFragment cPDetailNoCPFragment = this.rayksgxt;
                String string = cPDetailNoCPFragment.vrahqpbl().cmnpsoju.getText().toString();
                if (string.length() > 0) {
                    cPDetailNoCPFragment.ircdkpjt().vrmdykex(string);
                    com.voiceroom.utils.cmnpsoju.cmnpsoju(cPDetailNoCPFragment.vrahqpbl().cmnpsoju);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().ivramyku.vrmdykex, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.cp.CPDetailNoCPFragment$initListener$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                this.rayksgxt.ircdkpjt().irdyhqob();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().adhwqgfj, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.cp.CPDetailNoCPFragment$initListener$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                this.rayksgxt.ircdkpjt().rayksgxt();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        String string;
        Bundle arguments = getArguments();
        if (arguments != null && (string = arguments.getString("enterUserId")) != null) {
            ircdkpjt().vrmdykex(string);
            vrahqpbl().cmnpsoju.setText(string);
        }
        ImageView imageView = vrahqpbl().ameqpsol;
        UserBean.rayksgxt.getClass();
        UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
        float f = 86;
        myweqsfj.ihpsofjb(imageView, userBeanAmeqpsol != null ? userBeanAmeqpsol.getAvatar() : null, iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f));
        vrahqpbl().ivramyku.irdyhqob.setUserId(new UserIdView.vmkneqpo("--", "--", "--", (String) null));
        rcnqpjxt rcnqpjxtVarVrahqpbl = vrahqpbl();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(requireContext(), 0, false);
        RecyclerView recyclerView = rcnqpjxtVarVrahqpbl.rayksgxt;
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setAdapter(this.ikhwpfjl);
    }
}