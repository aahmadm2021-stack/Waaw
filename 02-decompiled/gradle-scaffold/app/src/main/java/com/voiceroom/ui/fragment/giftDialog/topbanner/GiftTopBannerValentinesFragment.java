package com.voiceroom.ui.fragment.giftDialog.topbanner;

import com.bufallobill.pikatburungributmerdu.R;

import android.animation.ObjectAnimator;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.irdyhqob;
import androidx.lifecycle.neqsfblt;
import cmpsfbxt.vrmdykex;
import com.example.common.utils.hnqsgjbt;
import com.example.common.utils.ikhwpfjl;
import com.example.module_net.response.UserBean;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.services.VoiceRoomService;
import com.voiceroom.ui.activity.VoiceRoomActivity;
import java.util.List;
import kotlin.collections.rachnptu;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.rmykpgbt;
import kotlin.rayksgxt;
import kotlinx.coroutines.iramdesf;
import rcmqpgjt.vrahqpbl;
import rykwsojt.rahnofbx;

public final class GiftTopBannerValentinesFragment extends BaseFragment<rahnofbx> {
    public final cmnpsoju ikhwpfjl = new cmnpsoju(this);
    public final int vrmdykex = ikhwpfjl.vmkneqpo(20.0f);
    public final List<Integer> irdyhqob = rachnptu.adhwqgfj(R.mipmap.voiceroom_valentines_box1, R.mipmap.voiceroom_valentines_box2, R.mipmap.voiceroom_valentines_box3);

    public static final class cmnpsoju implements rayksgxt<com.voiceroom.ui.viewmodel.voiceRoomGiftDialog.vmkneqpo> {
        public final /* synthetic */ Fragment ivramyku;
        public com.voiceroom.ui.viewmodel.voiceRoomGiftDialog.vmkneqpo rayksgxt;

        public cmnpsoju(Fragment fragment) {
            this.ivramyku = fragment;
        }

        /* JADX WARN: Type inference failed for: r1v5, types: [com.voiceroom.ui.viewmodel.voiceRoomGiftDialog.vmkneqpo, dkwegfbl.vmkneqpo] */
        @Override // kotlin.rayksgxt
        public final com.voiceroom.ui.viewmodel.voiceRoomGiftDialog.vmkneqpo getValue() {
            VoiceRoomActivity voiceRoomActivityRequireActivity = this.ivramyku.requireActivity();
            cdhnwfbx.rayksgxt(voiceRoomActivityRequireActivity, "null cannot be cast to non-null type com.voiceroom.ui.activity.VoiceRoomActivity");
            VoiceRoomActivity voiceRoomActivity = voiceRoomActivityRequireActivity;
            com.voiceroom.ui.viewmodel.voiceRoomGiftDialog.vmkneqpo vmkneqpoVar = this.rayksgxt;
            if (vmkneqpoVar != null) {
                return vmkneqpoVar;
            }
            cmhnepox viewModelStore = voiceRoomActivity.getViewModelStore();
            final ?? r1 = (dkwegfbl.vmkneqpo) new icmykgfx(viewModelStore, com.voiceroom.ui.dialog.cmnpsoju.vrmdykex(viewModelStore, "activity.viewModelStore", voiceRoomActivity, "activity.defaultViewModelProviderFactory"), (ivdyfjbu.vmkneqpo) null, 4, (rmykpgbt) null).vmkneqpo(com.voiceroom.ui.viewmodel.voiceRoomGiftDialog.vmkneqpo.class);
            voiceRoomActivity.ircdkpjt().icdkqoxt.adhwqgfj(voiceRoomActivity, new dkwegfbl.cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomService.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.giftDialog.topbanner.GiftTopBannerValentinesFragment$special$$inlined$voiceRoomActivityViewModels$1$1
                {
                    super(1);
                }

                @Override // irckwqgf.rmykpgbt
                public final kotlin.cdhnwfbx invoke(VoiceRoomService.cmnpsoju cmnpsojuVar) {
                    VoiceRoomService.cmnpsoju cmnpsojuVar2 = cmnpsojuVar;
                    dkwegfbl.vmkneqpo vmkneqpoVar2 = r1;
                    if (cmnpsojuVar2 == null) {
                        vmkneqpoVar2.vrmdykex();
                    } else {
                        vmkneqpoVar2.ivramyku(cmnpsojuVar2);
                    }
                    return kotlin.cdhnwfbx.vmkneqpo;
                }
            }));
            this.rayksgxt = r1;
            return r1;
        }

        @Override // kotlin.rayksgxt
        public final boolean vmkneqpo() {
            throw null;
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

    public static final void ircdkpjt(GiftTopBannerValentinesFragment giftTopBannerValentinesFragment, ViewGroup viewGroup, float f, float f2, long j, boolean z) {
        giftTopBannerValentinesFragment.getClass();
        viewGroup.setPivotX(z ? 0.0f : viewGroup.getWidth());
        viewGroup.setPivotY(viewGroup.getHeight() / 2.0f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroup, "scaleX", new float[]{f, f2});
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(viewGroup, "scaleY", new float[]{f, f2});
        objectAnimatorOfFloat.setDuration(j);
        objectAnimatorOfFloat2.setDuration(j);
        objectAnimatorOfFloat.start();
        objectAnimatorOfFloat2.start();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_gift_top_banner_valentines, (ViewGroup) null, false);
        int i = R.id.cl_progress_parent;
        ConstraintLayout constraintLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_progress_parent, constraintLayoutInflate);
        if (constraintLayoutIcdkqoxt != null) {
            i = R.id.cl_valentines_layout;
            ConstraintLayout constraintLayoutIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_valentines_layout, constraintLayoutInflate);
            if (constraintLayoutIcdkqoxt2 != null) {
                i = R.id.iv_bg;
                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_bg, constraintLayoutInflate) != null) {
                    i = R.id.iv_box;
                    ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_box, constraintLayoutInflate);
                    if (imageViewIcdkqoxt != null) {
                        i = R.id.iv_click_close_view;
                        ImageView imageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_click_close_view, constraintLayoutInflate);
                        if (imageViewIcdkqoxt2 != null) {
                            i = R.id.iv_click_open_layout;
                            FrameLayout frameLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_click_open_layout, constraintLayoutInflate);
                            if (frameLayoutIcdkqoxt != null) {
                                i = R.id.iv_close_view_box;
                                ImageView imageViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_close_view_box, constraintLayoutInflate);
                                if (imageViewIcdkqoxt3 != null) {
                                    i = R.id.iv_icon_love;
                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_icon_love, constraintLayoutInflate) != null) {
                                        i = R.id.progress_bar_cp;
                                        ProgressBar progressBarIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.progress_bar_cp, constraintLayoutInflate);
                                        if (progressBarIcdkqoxt != null) {
                                            i = R.id.tv_content;
                                            TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_content, constraintLayoutInflate);
                                            if (textViewIcdkqoxt != null) {
                                                i = R.id.tv_current_level;
                                                TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_current_level, constraintLayoutInflate);
                                                if (textViewIcdkqoxt2 != null) {
                                                    i = R.id.tv_level_progress;
                                                    TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_level_progress, constraintLayoutInflate);
                                                    if (textViewIcdkqoxt3 != null) {
                                                        i = R.id.tv_next_level;
                                                        TextView textViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_next_level, constraintLayoutInflate);
                                                        if (textViewIcdkqoxt4 != null) {
                                                            return new rahnofbx(constraintLayoutInflate, constraintLayoutIcdkqoxt, constraintLayoutIcdkqoxt2, imageViewIcdkqoxt, imageViewIcdkqoxt2, frameLayoutIcdkqoxt, imageViewIcdkqoxt3, progressBarIcdkqoxt, textViewIcdkqoxt, textViewIcdkqoxt2, textViewIcdkqoxt3, textViewIcdkqoxt4);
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

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        rahnofbx rahnofbxVarVrahqpbl = vrahqpbl();
        final int i = 0;
        rahnofbxVarVrahqpbl.ivramyku.setOnClickListener(new View.OnClickListener(this) { // from class: com.voiceroom.ui.fragment.giftDialog.topbanner.vmkneqpo
            public final /* synthetic */ GiftTopBannerValentinesFragment ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                String id;
                switch (i) {
                    case 0:
                        GiftTopBannerValentinesFragment this$0 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        VoiceRoomService.cmnpsoju cmnpsojuVar = ((com.voiceroom.ui.viewmodel.voiceRoomGiftDialog.vmkneqpo) this$0.ikhwpfjl.getValue()).ivramyku;
                        com.voiceroom.bean.rmykpgbt rmykpgbtVarVmkneqpo = cmnpsojuVar != null ? cmnpsojuVar.vmkneqpo() : null;
                        if (rmykpgbtVarVmkneqpo != null) {
                            rmykpgbtVarVmkneqpo.cdhnwfbx = true;
                        }
                        iramdesf.cdhnwfbx(irdyhqob.ameqpsol(this$0), null, null, new GiftTopBannerValentinesFragment$closeView$1(this$0, this$0.vrahqpbl().vmkneqpo.getLayoutDirection() == 1, null), 3);
                        break;
                    case 1:
                        GiftTopBannerValentinesFragment this$1 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$1, "this$0");
                        VoiceRoomService.cmnpsoju cmnpsojuVar2 = ((com.voiceroom.ui.viewmodel.voiceRoomGiftDialog.vmkneqpo) this$1.ikhwpfjl.getValue()).ivramyku;
                        com.voiceroom.bean.rmykpgbt rmykpgbtVarVmkneqpo2 = cmnpsojuVar2 != null ? cmnpsojuVar2.vmkneqpo() : null;
                        if (rmykpgbtVarVmkneqpo2 != null) {
                            rmykpgbtVarVmkneqpo2.cdhnwfbx = false;
                        }
                        iramdesf.cdhnwfbx(irdyhqob.ameqpsol(this$1), null, null, new GiftTopBannerValentinesFragment$openView$1(this$1, this$1.vrahqpbl().vmkneqpo.getLayoutDirection() == 1, null), 3);
                        break;
                    default:
                        GiftTopBannerValentinesFragment this$2 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$2, "this$0");
                        vrahqpbl vrahqpblVar = (vrahqpbl) ((com.voiceroom.ui.viewmodel.voiceRoomGiftDialog.vmkneqpo) this$2.ikhwpfjl.getValue()).adhwqgfj.rayksgxt();
                        if (vrahqpblVar != null) {
                            if (!cdhnwfbx.vmkneqpo(vrahqpblVar.ameqpsol(), Boolean.TRUE)) {
                                UserBean.rayksgxt.getClass();
                                UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
                                if (userBeanAmeqpsol != null && (id = userBeanAmeqpsol.getId()) != null) {
                                    vrmdykex.vrdkhpbx("/module_voiceroom/activity/cp_detail", "userId", id);
                                    break;
                                }
                            } else {
                                vrmdykex.vryhnwqf("/module_common/activity/h5web", "title", "", "url", vrahqpblVar.cmnpsoju());
                                break;
                            }
                        }
                        break;
                }
            }
        });
        rahnofbx rahnofbxVarVrahqpbl2 = vrahqpbl();
        final int i2 = 1;
        rahnofbxVarVrahqpbl2.adhwqgfj.setOnClickListener(new View.OnClickListener(this) { // from class: com.voiceroom.ui.fragment.giftDialog.topbanner.vmkneqpo
            public final /* synthetic */ GiftTopBannerValentinesFragment ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                String id;
                switch (i2) {
                    case 0:
                        GiftTopBannerValentinesFragment this$0 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        VoiceRoomService.cmnpsoju cmnpsojuVar = ((com.voiceroom.ui.viewmodel.voiceRoomGiftDialog.vmkneqpo) this$0.ikhwpfjl.getValue()).ivramyku;
                        com.voiceroom.bean.rmykpgbt rmykpgbtVarVmkneqpo = cmnpsojuVar != null ? cmnpsojuVar.vmkneqpo() : null;
                        if (rmykpgbtVarVmkneqpo != null) {
                            rmykpgbtVarVmkneqpo.cdhnwfbx = true;
                        }
                        iramdesf.cdhnwfbx(irdyhqob.ameqpsol(this$0), null, null, new GiftTopBannerValentinesFragment$closeView$1(this$0, this$0.vrahqpbl().vmkneqpo.getLayoutDirection() == 1, null), 3);
                        break;
                    case 1:
                        GiftTopBannerValentinesFragment this$1 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$1, "this$0");
                        VoiceRoomService.cmnpsoju cmnpsojuVar2 = ((com.voiceroom.ui.viewmodel.voiceRoomGiftDialog.vmkneqpo) this$1.ikhwpfjl.getValue()).ivramyku;
                        com.voiceroom.bean.rmykpgbt rmykpgbtVarVmkneqpo2 = cmnpsojuVar2 != null ? cmnpsojuVar2.vmkneqpo() : null;
                        if (rmykpgbtVarVmkneqpo2 != null) {
                            rmykpgbtVarVmkneqpo2.cdhnwfbx = false;
                        }
                        iramdesf.cdhnwfbx(irdyhqob.ameqpsol(this$1), null, null, new GiftTopBannerValentinesFragment$openView$1(this$1, this$1.vrahqpbl().vmkneqpo.getLayoutDirection() == 1, null), 3);
                        break;
                    default:
                        GiftTopBannerValentinesFragment this$2 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$2, "this$0");
                        vrahqpbl vrahqpblVar = (vrahqpbl) ((com.voiceroom.ui.viewmodel.voiceRoomGiftDialog.vmkneqpo) this$2.ikhwpfjl.getValue()).adhwqgfj.rayksgxt();
                        if (vrahqpblVar != null) {
                            if (!cdhnwfbx.vmkneqpo(vrahqpblVar.ameqpsol(), Boolean.TRUE)) {
                                UserBean.rayksgxt.getClass();
                                UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
                                if (userBeanAmeqpsol != null && (id = userBeanAmeqpsol.getId()) != null) {
                                    vrmdykex.vrdkhpbx("/module_voiceroom/activity/cp_detail", "userId", id);
                                    break;
                                }
                            } else {
                                vrmdykex.vryhnwqf("/module_common/activity/h5web", "title", "", "url", vrahqpblVar.cmnpsoju());
                                break;
                            }
                        }
                        break;
                }
            }
        });
        rahnofbx rahnofbxVarVrahqpbl3 = vrahqpbl();
        final int i3 = 2;
        rahnofbxVarVrahqpbl3.ameqpsol.setOnClickListener(new View.OnClickListener(this) { // from class: com.voiceroom.ui.fragment.giftDialog.topbanner.vmkneqpo
            public final /* synthetic */ GiftTopBannerValentinesFragment ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                String id;
                switch (i3) {
                    case 0:
                        GiftTopBannerValentinesFragment this$0 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        VoiceRoomService.cmnpsoju cmnpsojuVar = ((com.voiceroom.ui.viewmodel.voiceRoomGiftDialog.vmkneqpo) this$0.ikhwpfjl.getValue()).ivramyku;
                        com.voiceroom.bean.rmykpgbt rmykpgbtVarVmkneqpo = cmnpsojuVar != null ? cmnpsojuVar.vmkneqpo() : null;
                        if (rmykpgbtVarVmkneqpo != null) {
                            rmykpgbtVarVmkneqpo.cdhnwfbx = true;
                        }
                        iramdesf.cdhnwfbx(irdyhqob.ameqpsol(this$0), null, null, new GiftTopBannerValentinesFragment$closeView$1(this$0, this$0.vrahqpbl().vmkneqpo.getLayoutDirection() == 1, null), 3);
                        break;
                    case 1:
                        GiftTopBannerValentinesFragment this$1 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$1, "this$0");
                        VoiceRoomService.cmnpsoju cmnpsojuVar2 = ((com.voiceroom.ui.viewmodel.voiceRoomGiftDialog.vmkneqpo) this$1.ikhwpfjl.getValue()).ivramyku;
                        com.voiceroom.bean.rmykpgbt rmykpgbtVarVmkneqpo2 = cmnpsojuVar2 != null ? cmnpsojuVar2.vmkneqpo() : null;
                        if (rmykpgbtVarVmkneqpo2 != null) {
                            rmykpgbtVarVmkneqpo2.cdhnwfbx = false;
                        }
                        iramdesf.cdhnwfbx(irdyhqob.ameqpsol(this$1), null, null, new GiftTopBannerValentinesFragment$openView$1(this$1, this$1.vrahqpbl().vmkneqpo.getLayoutDirection() == 1, null), 3);
                        break;
                    default:
                        GiftTopBannerValentinesFragment this$2 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$2, "this$0");
                        vrahqpbl vrahqpblVar = (vrahqpbl) ((com.voiceroom.ui.viewmodel.voiceRoomGiftDialog.vmkneqpo) this$2.ikhwpfjl.getValue()).adhwqgfj.rayksgxt();
                        if (vrahqpblVar != null) {
                            if (!cdhnwfbx.vmkneqpo(vrahqpblVar.ameqpsol(), Boolean.TRUE)) {
                                UserBean.rayksgxt.getClass();
                                UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
                                if (userBeanAmeqpsol != null && (id = userBeanAmeqpsol.getId()) != null) {
                                    vrmdykex.vrdkhpbx("/module_voiceroom/activity/cp_detail", "userId", id);
                                    break;
                                }
                            } else {
                                vrmdykex.vryhnwqf("/module_common/activity/h5web", "title", "", "url", vrahqpblVar.cmnpsoju());
                                break;
                            }
                        }
                        break;
                }
            }
        });
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        ConstraintLayout constraintLayout = vrahqpbl().vmkneqpo;
        cdhnwfbx.ivramyku(constraintLayout, "mBinding.root");
        hnqsgjbt.adhwqgfj(constraintLayout, false);
        ((com.voiceroom.ui.viewmodel.voiceRoomGiftDialog.vmkneqpo) this.ikhwpfjl.getValue()).adhwqgfj.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<vrahqpbl, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.giftDialog.topbanner.GiftTopBannerValentinesFragment$initView$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(vrahqpbl vrahqpblVar) {
                com.voiceroom.bean.rmykpgbt rmykpgbtVarVmkneqpo;
                vrahqpbl vrahqpblVar2 = vrahqpblVar;
                boolean zIvramyku = vrahqpblVar2.ivramyku();
                GiftTopBannerValentinesFragment giftTopBannerValentinesFragment = this.rayksgxt;
                if (zIvramyku) {
                    ConstraintLayout constraintLayout2 = giftTopBannerValentinesFragment.vrahqpbl().vmkneqpo;
                    cdhnwfbx.ivramyku(constraintLayout2, "mBinding.root");
                    hnqsgjbt.adhwqgfj(constraintLayout2, true);
                    giftTopBannerValentinesFragment.vrahqpbl().irdyhqob.setText(vrahqpblVar2.vmkneqpo());
                    vrahqpbl.vmkneqpo vmkneqpoVarRayksgxt = vrahqpblVar2.rayksgxt();
                    boolean zVmkneqpo = cdhnwfbx.vmkneqpo(vrahqpblVar2.ameqpsol(), Boolean.TRUE);
                    List<Integer> list = giftTopBannerValentinesFragment.irdyhqob;
                    if (!zVmkneqpo || vmkneqpoVarRayksgxt == null) {
                        hnqsgjbt.adhwqgfj(giftTopBannerValentinesFragment.vrahqpbl().cmnpsoju, false);
                        int iIntValue = ((Number) kotlin.collections.neqsfblt.icdkqoxt(list)).intValue();
                        giftTopBannerValentinesFragment.vrahqpbl().rayksgxt.setImageResource(iIntValue);
                        giftTopBannerValentinesFragment.vrahqpbl().ikhwpfjl.setImageResource(iIntValue);
                    } else {
                        hnqsgjbt.adhwqgfj(giftTopBannerValentinesFragment.vrahqpbl().cmnpsoju, true);
                        rahnofbx rahnofbxVarVrahqpbl = giftTopBannerValentinesFragment.vrahqpbl();
                        Integer numIvramyku = vmkneqpoVarRayksgxt.ivramyku();
                        rahnofbxVarVrahqpbl.vrmdykex.setMax(numIvramyku != null ? numIvramyku.intValue() : 100);
                        rahnofbx rahnofbxVarVrahqpbl2 = giftTopBannerValentinesFragment.vrahqpbl();
                        Integer numAmeqpsol = vmkneqpoVarRayksgxt.ameqpsol();
                        rahnofbxVarVrahqpbl2.vrmdykex.setProgress(numAmeqpsol != null ? numAmeqpsol.intValue() : 0);
                        TextView textView = giftTopBannerValentinesFragment.vrahqpbl().cmdkheqj;
                        Integer numCmnpsoju = vmkneqpoVarRayksgxt.cmnpsoju();
                        hnqsgjbt.adhwqgfj(textView, numCmnpsoju == null || numCmnpsoju.intValue() != 0);
                        giftTopBannerValentinesFragment.vrahqpbl().cmdkheqj.setText("Lv." + vmkneqpoVarRayksgxt.cmnpsoju());
                        giftTopBannerValentinesFragment.vrahqpbl().rmykpgbt.setText(acdywgoj.rayksgxt.rmykpgbt("Lv.", vmkneqpoVarRayksgxt.rayksgxt()));
                        giftTopBannerValentinesFragment.vrahqpbl().rmdnweqx.setText(vmkneqpoVarRayksgxt.vmkneqpo());
                        Integer numCmnpsoju2 = vmkneqpoVarRayksgxt.cmnpsoju();
                        Integer num = (Integer) kotlin.collections.neqsfblt.ivhgbltu(list, numCmnpsoju2 != null ? numCmnpsoju2.intValue() : 0);
                        int iIntValue2 = num != null ? num.intValue() : ((Number) kotlin.collections.neqsfblt.imynwpfb(list)).intValue();
                        giftTopBannerValentinesFragment.vrahqpbl().rayksgxt.setImageResource(iIntValue2);
                        giftTopBannerValentinesFragment.vrahqpbl().ikhwpfjl.setImageResource(iIntValue2);
                    }
                    VoiceRoomService.cmnpsoju cmnpsojuVar = ((com.voiceroom.ui.viewmodel.voiceRoomGiftDialog.vmkneqpo) giftTopBannerValentinesFragment.ikhwpfjl.getValue()).ivramyku;
                    if (cmnpsojuVar == null || (rmykpgbtVarVmkneqpo = cmnpsojuVar.vmkneqpo()) == null || !rmykpgbtVarVmkneqpo.cdhnwfbx) {
                        hnqsgjbt.cmnpsoju(giftTopBannerValentinesFragment.vrahqpbl().adhwqgfj, true);
                        hnqsgjbt.cmnpsoju(giftTopBannerValentinesFragment.vrahqpbl().ameqpsol, false);
                        hnqsgjbt.cmnpsoju(giftTopBannerValentinesFragment.vrahqpbl().ivramyku, false);
                    } else {
                        hnqsgjbt.cmnpsoju(giftTopBannerValentinesFragment.vrahqpbl().adhwqgfj, false);
                        hnqsgjbt.cmnpsoju(giftTopBannerValentinesFragment.vrahqpbl().ameqpsol, true);
                        hnqsgjbt.cmnpsoju(giftTopBannerValentinesFragment.vrahqpbl().ivramyku, true);
                    }
                } else {
                    ConstraintLayout constraintLayout3 = giftTopBannerValentinesFragment.vrahqpbl().vmkneqpo;
                    cdhnwfbx.ivramyku(constraintLayout3, "mBinding.root");
                    hnqsgjbt.adhwqgfj(constraintLayout3, false);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }
}