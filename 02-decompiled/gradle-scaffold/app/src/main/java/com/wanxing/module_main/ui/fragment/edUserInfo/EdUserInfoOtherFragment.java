package com.wanxing.module_main.ui.fragment.edUserInfo;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.content.Context;
import android.view.LayoutInflater;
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
import com.example.common.basemvp.dialog.vrmdykex;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.myweqsfj;
import com.example.common.widget.MarqueeTextView;
import com.example.module_net.response.UserBean;
import com.voiceroom.base.BaseFragment;
import com.wanxing.module_main.ui.dialog.cmdkheqj;
import com.wanxing.module_main.ui.dialog.irdyhqob;
import com.wanxing.module_main.ui.viewmodel.EdUserInfoViewModel;
import java.util.Locale;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import kotlin.jvm.internal.rmykpgbt;
import mdhnqpfx.ikhwpfjl;
import mdhnqpfx.ivramyku;
import radynpso.imynwpfb;
import rcmqpgjt.anwgbxtu;

public final class EdUserInfoOtherFragment extends BaseFragment<imynwpfb> {
    public com.example.common.view.dialog.cmnpsoju cmdkheqj;
    public int ihpsofjb;
    public irdyhqob irdyhqob;
    public int rmdnweqx;
    public int rmykpgbt;
    public cmdkheqj vrmdykex;
    public final ViewModelLazy ikhwpfjl = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(EdUserInfoViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.wanxing.module_main.ui.fragment.edUserInfo.EdUserInfoOtherFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.wanxing.module_main.ui.fragment.edUserInfo.EdUserInfoOtherFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final StringBuilder vrdkhpbx = new StringBuilder();

    public static final class ameqpsol {
        public ameqpsol() {
        }

        public final void vmkneqpo(String value) {
            cdhnwfbx.adhwqgfj(value, "value");
            final EdUserInfoOtherFragment edUserInfoOtherFragment = EdUserInfoOtherFragment.this;
            edUserInfoOtherFragment.rmykpgbt(true);
            ((EdUserInfoViewModel) edUserInfoOtherFragment.ikhwpfjl.getValue()).irdyhqob(new anwgbxtu((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, value, (String) null, (String) null, (String) null, (String) null, (String) null, 4031, (rmykpgbt) null), new irckwqgf.cdhnwfbx<Integer, String, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.edUserInfo.EdUserInfoOtherFragment$showEditNikeDialog$1$onEditProfileInfo$1
                {
                    super(2);
                }

                @Override // irckwqgf.cdhnwfbx
                public final kotlin.cdhnwfbx invoke(Integer num, String str) {
                    int iIntValue = ((Number) num).intValue();
                    String msg = str;
                    cdhnwfbx.adhwqgfj(msg, "msg");
                    if (iIntValue == 101039) {
                        EdUserInfoOtherFragment edUserInfoOtherFragment2 = edUserInfoOtherFragment;
                        edUserInfoOtherFragment2.getClass();
                        FragmentActivity fragmentActivityRequireActivity = edUserInfoOtherFragment2.requireActivity();
                        cdhnwfbx.ivramyku(fragmentActivityRequireActivity, "requireActivity()");
                        vrmdykex vrmdykexVar = new vrmdykex(fragmentActivityRequireActivity, 1);
                        vrmdykexVar.adhwqgfj(msg);
                        vrmdykexVar.vrmdykex(StringExtKt.rayksgxt(R.string.text_ok));
                        vrmdykexVar.show();
                    }
                    return kotlin.cdhnwfbx.vmkneqpo;
                }
            }, new irckwqgf.vmkneqpo<kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.edUserInfo.EdUserInfoOtherFragment$showEditNikeDialog$1$onEditProfileInfo$2
                {
                    super(0);
                }

                @Override // irckwqgf.vmkneqpo
                public final kotlin.cdhnwfbx invoke() {
                    edUserInfoOtherFragment.rmykpgbt(false);
                    return kotlin.cdhnwfbx.vmkneqpo;
                }
            });
        }
    }

    public static final class cmnpsoju {
        public cmnpsoju() {
        }

        public final void vmkneqpo(String value) {
            cdhnwfbx.adhwqgfj(value, "value");
            final EdUserInfoOtherFragment edUserInfoOtherFragment = EdUserInfoOtherFragment.this;
            edUserInfoOtherFragment.rmykpgbt(true);
            ((EdUserInfoViewModel) edUserInfoOtherFragment.ikhwpfjl.getValue()).irdyhqob(new anwgbxtu((String) null, (String) null, (String) null, (String) null, value, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 4079, (rmykpgbt) null), new irckwqgf.cdhnwfbx<Integer, String, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.edUserInfo.EdUserInfoOtherFragment$showEditIntroDialog$1$onEditProfileInfo$1
                @Override // irckwqgf.cdhnwfbx
                public final kotlin.cdhnwfbx invoke(Integer num, String str) {
                    ((Number) num).intValue();
                    String msg = str;
                    cdhnwfbx.adhwqgfj(msg, "msg");
                    ikhwpfjl.cmnpsoju(msg);
                    return kotlin.cdhnwfbx.vmkneqpo;
                }
            }, new irckwqgf.vmkneqpo<kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.edUserInfo.EdUserInfoOtherFragment$showEditIntroDialog$1$onEditProfileInfo$2
                {
                    super(0);
                }

                @Override // irckwqgf.vmkneqpo
                public final kotlin.cdhnwfbx invoke() {
                    edUserInfoOtherFragment.rmykpgbt(false);
                    return kotlin.cdhnwfbx.vmkneqpo;
                }
            });
        }
    }

    public static final class vmkneqpo implements neqsfblt, ihpsofjb {
        public final /* synthetic */ irckwqgf.rmykpgbt vmkneqpo;

        public vmkneqpo(irckwqgf.rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof neqsfblt) || !(obj instanceof ihpsofjb)) {
                return false;
            }
            return cdhnwfbx.vmkneqpo(this.vmkneqpo, ((ihpsofjb) obj).vmkneqpo());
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
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.module_mine_fragment_ed_user_info_other, (ViewGroup) null, false);
        int i = R.id.cl_info_head;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_info_head, constraintLayoutInflate) != null) {
            i = R.id.iv_ed_user_info_other_country;
            ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_ed_user_info_other_country, constraintLayoutInflate);
            if (imageViewIcdkqoxt != null) {
                i = R.id.iv_right_arrow_name;
                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_right_arrow_name, constraintLayoutInflate) != null) {
                    i = R.id.tv_ed_user_info_other_age;
                    TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_ed_user_info_other_age, constraintLayoutInflate);
                    if (textViewIcdkqoxt != null) {
                        i = R.id.tv_ed_user_info_other_age_tip;
                        TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_ed_user_info_other_age_tip, constraintLayoutInflate);
                        if (textViewIcdkqoxt2 != null) {
                            i = R.id.tv_ed_user_info_other_country_tip;
                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_ed_user_info_other_country_tip, constraintLayoutInflate) != null) {
                                i = R.id.tv_ed_user_info_other_gender;
                                TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_ed_user_info_other_gender, constraintLayoutInflate);
                                if (textViewIcdkqoxt3 != null) {
                                    i = R.id.tv_ed_user_info_other_gender_tip;
                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_ed_user_info_other_gender_tip, constraintLayoutInflate) != null) {
                                        i = R.id.tv_ed_user_info_other_nike;
                                        MarqueeTextView marqueeTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_ed_user_info_other_nike, constraintLayoutInflate);
                                        if (marqueeTextViewIcdkqoxt != null) {
                                            i = R.id.tv_ed_user_info_other_nike_tip;
                                            TextView textViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_ed_user_info_other_nike_tip, constraintLayoutInflate);
                                            if (textViewIcdkqoxt4 != null) {
                                                i = R.id.tv_ed_user_info_other_self;
                                                TextView textViewIcdkqoxt5 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_ed_user_info_other_self, constraintLayoutInflate);
                                                if (textViewIcdkqoxt5 != null) {
                                                    i = R.id.tv_ed_user_info_other_self_tip;
                                                    TextView textViewIcdkqoxt6 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_ed_user_info_other_self_tip, constraintLayoutInflate);
                                                    if (textViewIcdkqoxt6 != null) {
                                                        i = R.id.tv_ed_user_info_tip;
                                                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_ed_user_info_tip, constraintLayoutInflate) != null) {
                                                            i = R.id.tv_intro_num;
                                                            TextView textViewIcdkqoxt7 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_intro_num, constraintLayoutInflate);
                                                            if (textViewIcdkqoxt7 != null) {
                                                                return new imynwpfb(constraintLayoutInflate, imageViewIcdkqoxt, textViewIcdkqoxt, textViewIcdkqoxt2, textViewIcdkqoxt3, marqueeTextViewIcdkqoxt, textViewIcdkqoxt4, textViewIcdkqoxt5, textViewIcdkqoxt6, textViewIcdkqoxt7);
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

    public final void ircdkpjt() {
        if (this.irdyhqob == null) {
            Context contextRequireContext = requireContext();
            cdhnwfbx.ivramyku(contextRequireContext, "requireContext()");
            irdyhqob irdyhqobVar = new irdyhqob(contextRequireContext);
            this.irdyhqob = irdyhqobVar;
            irdyhqobVar.ikhwpfjl = new cmnpsoju();
        }
        irdyhqob irdyhqobVar2 = this.irdyhqob;
        if (irdyhqobVar2 != null) {
            irdyhqobVar2.show();
        }
    }

    public final void irmysgfb() {
        if (this.vrmdykex == null) {
            Context contextRequireContext = requireContext();
            cdhnwfbx.ivramyku(contextRequireContext, "requireContext()");
            cmdkheqj cmdkheqjVar = new cmdkheqj(contextRequireContext);
            this.vrmdykex = cmdkheqjVar;
            cmdkheqjVar.ikhwpfjl = new ameqpsol();
        }
        cmdkheqj cmdkheqjVar2 = this.vrmdykex;
        if (cmdkheqjVar2 != null) {
            cmdkheqjVar2.show();
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
        ((EdUserInfoViewModel) this.ikhwpfjl.getValue()).ivramyku.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<UserBean, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.edUserInfo.EdUserInfoOtherFragment$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(UserBean userBean) {
                String strVrdkhpbx;
                UserBean userBean2 = userBean;
                EdUserInfoOtherFragment edUserInfoOtherFragment = this.rayksgxt;
                Integer numValueOf = null;
                edUserInfoOtherFragment.vrahqpbl().adhwqgfj.setText(userBean2 != null ? userBean2.rachnptu() : null);
                edUserInfoOtherFragment.vrahqpbl().ivramyku.setText(cdhnwfbx.vmkneqpo(userBean2 != null ? userBean2.vrmdykex() : null, "M") ? edUserInfoOtherFragment.getResources().getText(R.string.text_Male) : edUserInfoOtherFragment.getResources().getText(R.string.text_Female));
                FragmentActivity activity = edUserInfoOtherFragment.getActivity();
                if (activity != null) {
                    ImageView imageView = edUserInfoOtherFragment.vrahqpbl().cmnpsoju;
                    cdhnwfbx.ivramyku(imageView, "mBinding.ivEdUserInfoOtherCountry");
                    myweqsfj.ivramyku(imageView, userBean2 != null ? userBean2.ircmdwst(activity) : 0, 4.0f);
                }
                edUserInfoOtherFragment.vrahqpbl().ameqpsol.setText(userBean2 != null ? userBean2.cmnpsoju() : null);
                edUserInfoOtherFragment.vrahqpbl().vrmdykex.setText(userBean2 != null ? userBean2.vrdkhpbx() : null);
                imynwpfb imynwpfbVarVrahqpbl = edUserInfoOtherFragment.vrahqpbl();
                if (userBean2 != null && (strVrdkhpbx = userBean2.vrdkhpbx()) != null) {
                    numValueOf = Integer.valueOf(strVrdkhpbx.length());
                }
                String strValueOf = String.valueOf(numValueOf);
                int i = ivramyku.vmkneqpo;
                Locale locale = Locale.CHINA;
                imynwpfbVarVrahqpbl.cmdkheqj.setText(strValueOf.concat("/200"));
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        imynwpfb imynwpfbVarVrahqpbl = vrahqpbl();
        imynwpfbVarVrahqpbl.ikhwpfjl.setOnClickListener(new com.wanxing.module_main.ui.fragment.edUserInfo.cmnpsoju(this, 0));
        imynwpfb imynwpfbVarVrahqpbl2 = vrahqpbl();
        imynwpfbVarVrahqpbl2.adhwqgfj.setOnClickListener(new com.wanxing.module_main.ui.fragment.edUserInfo.cmnpsoju(this, 1));
        imynwpfb imynwpfbVarVrahqpbl3 = vrahqpbl();
        imynwpfbVarVrahqpbl3.rayksgxt.setOnClickListener(new com.wanxing.module_main.ui.fragment.edUserInfo.cmnpsoju(this, 2));
        imynwpfb imynwpfbVarVrahqpbl4 = vrahqpbl();
        imynwpfbVarVrahqpbl4.irdyhqob.setOnClickListener(new com.wanxing.module_main.ui.fragment.edUserInfo.cmnpsoju(this, 3));
        imynwpfb imynwpfbVarVrahqpbl5 = vrahqpbl();
        imynwpfbVarVrahqpbl5.vrmdykex.setOnClickListener(new com.wanxing.module_main.ui.fragment.edUserInfo.cmnpsoju(this, 4));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
    }
}