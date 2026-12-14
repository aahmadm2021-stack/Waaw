package com.wanxing.module_login.ui.fragment;

import com.bufallobill.pikatburungributmerdu.R;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.ivmyhnfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.utils.hnqsgjbt;
import com.example.common.utils.iramdesf;
import com.example.common.utils.myweqsfj;
import com.example.common.widget.MarqueeTextView;
import com.example.module_net.response.SignTaskListBean;
import com.wanxing.module_login.ui.adapter.SignTaskAdapter;
import com.wanxing.module_login.ui.viewmodel.SignTaskViewModel;
import com.wanxing.module_login.widget.SignTaskLayoutManager;
import irckwqgf.rmykpgbt;
import java.util.Arrays;
import kotlin.ivramyku;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import kotlin.rayksgxt;

public final class SignTaskDialogFragment extends AbstractBannerFragment<Object, iacyqpot.cmnpsoju> {
    public final ViewModelLazy cmdkheqj;
    public AnimatorSet ihpsofjb;
    public final rayksgxt irdyhqob = ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<SignTaskAdapter>() { // from class: com.wanxing.module_login.ui.fragment.SignTaskDialogFragment$mAdapter$2
        @Override // irckwqgf.vmkneqpo
        public final SignTaskAdapter invoke() {
            return new SignTaskAdapter();
        }
    });
    public SignTaskListBean.SignTaskCheckinDetail rmdnweqx;
    public boolean rmykpgbt;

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
        public final kotlin.cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    public SignTaskDialogFragment() {
        final irckwqgf.vmkneqpo<Fragment> vmkneqpoVar = new irckwqgf.vmkneqpo<Fragment>() { // from class: com.wanxing.module_login.ui.fragment.SignTaskDialogFragment$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final Fragment invoke() {
                return this;
            }
        };
        this.cmdkheqj = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(SignTaskViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.wanxing.module_login.ui.fragment.SignTaskDialogFragment$special$$inlined$viewModels$default$2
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
    }

    public final SignTaskAdapter dyhsfjxt() {
        return (SignTaskAdapter) this.irdyhqob.getValue();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        LinearLayout linearLayoutInflate = layoutInflater.inflate(R.layout.dialog_signtask, (ViewGroup) null, false);
        int i = R.id.bigGiftGift;
        ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bigGiftGift, linearLayoutInflate);
        if (imageViewIcdkqoxt != null) {
            i = R.id.bigGiftItemGift;
            ImageView imageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bigGiftItemGift, linearLayoutInflate);
            if (imageViewIcdkqoxt2 != null) {
                i = R.id.bigGiftItemState;
                ImageView imageViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bigGiftItemState, linearLayoutInflate);
                if (imageViewIcdkqoxt3 != null) {
                    i = R.id.bigGiftLl;
                    LinearLayout linearLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bigGiftLl, linearLayoutInflate);
                    if (linearLayoutIcdkqoxt != null) {
                        i = R.id.bigGiftOk;
                        TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bigGiftOk, linearLayoutInflate);
                        if (textViewIcdkqoxt != null) {
                            i = R.id.bigGiftTip;
                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bigGiftTip, linearLayoutInflate) != null) {
                                i = R.id.cancel;
                                TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cancel, linearLayoutInflate);
                                if (textViewIcdkqoxt2 != null) {
                                    i = R.id.close_myself;
                                    ImageView imageViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.close_myself, linearLayoutInflate);
                                    if (imageViewIcdkqoxt4 != null) {
                                        i = R.id.content;
                                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.content, linearLayoutInflate) != null) {
                                            i = R.id.recyclerView;
                                            RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.recyclerView, linearLayoutInflate);
                                            if (recyclerViewIcdkqoxt != null) {
                                                i = R.id.remddy;
                                                MarqueeTextView marqueeTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.remddy, linearLayoutInflate);
                                                if (marqueeTextViewIcdkqoxt != null) {
                                                    i = R.id.remddyGift;
                                                    ImageView imageViewIcdkqoxt5 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.remddyGift, linearLayoutInflate);
                                                    if (imageViewIcdkqoxt5 != null) {
                                                        i = R.id.remddyLl;
                                                        LinearLayout linearLayoutIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.remddyLl, linearLayoutInflate);
                                                        if (linearLayoutIcdkqoxt2 != null) {
                                                            i = R.id.remddyTip;
                                                            TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.remddyTip, linearLayoutInflate);
                                                            if (textViewIcdkqoxt3 != null) {
                                                                i = R.id.sign;
                                                                TextView textViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.sign, linearLayoutInflate);
                                                                if (textViewIcdkqoxt4 != null) {
                                                                    i = R.id.signDayTip;
                                                                    TextView textViewIcdkqoxt5 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.signDayTip, linearLayoutInflate);
                                                                    if (textViewIcdkqoxt5 != null) {
                                                                        i = R.id.signLl;
                                                                        LinearLayout linearLayoutIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.signLl, linearLayoutInflate);
                                                                        if (linearLayoutIcdkqoxt3 != null) {
                                                                            i = R.id.signTip;
                                                                            TextView textViewIcdkqoxt6 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.signTip, linearLayoutInflate);
                                                                            if (textViewIcdkqoxt6 != null) {
                                                                                return new iacyqpot.cmnpsoju(linearLayoutInflate, imageViewIcdkqoxt, imageViewIcdkqoxt2, imageViewIcdkqoxt3, linearLayoutIcdkqoxt, textViewIcdkqoxt, textViewIcdkqoxt2, imageViewIcdkqoxt4, recyclerViewIcdkqoxt, marqueeTextViewIcdkqoxt, imageViewIcdkqoxt5, linearLayoutIcdkqoxt2, textViewIcdkqoxt3, textViewIcdkqoxt4, textViewIcdkqoxt5, linearLayoutIcdkqoxt3, textViewIcdkqoxt6);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(linearLayoutInflate.getResources().getResourceName(i)));
    }

    public final SignTaskViewModel iamdjlxu() {
        return (SignTaskViewModel) this.cmdkheqj.getValue();
    }

    @Override // com.wanxing.module_login.ui.fragment.AbstractBannerFragment
    public final void irmysgfb() {
        iamdjlxu().irdyhqob();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.wanxing.module_login.ui.fragment.AbstractBannerFragment, com.voiceroom.base.BaseFragment
    public final void onDestroyView() {
        ImageView imageView = ((iacyqpot.cmnpsoju) vrahqpbl()).ameqpsol;
        cdhnwfbx.ivramyku(imageView, "mBinding.bigGiftItemGift");
        myweqsfj.cmnpsoju(imageView);
        ImageView imageView2 = ((iacyqpot.cmnpsoju) vrahqpbl()).cmnpsoju;
        cdhnwfbx.ivramyku(imageView2, "mBinding.bigGiftGift");
        myweqsfj.cmnpsoju(imageView2);
        ImageView imageView3 = ((iacyqpot.cmnpsoju) vrahqpbl()).rmdnweqx;
        cdhnwfbx.ivramyku(imageView3, "mBinding.remddyGift");
        myweqsfj.cmnpsoju(imageView3);
        ((iacyqpot.cmnpsoju) vrahqpbl()).irdyhqob.setAdapter((RecyclerView.Adapter) null);
        ((iacyqpot.cmnpsoju) vrahqpbl()).irdyhqob.getRecycledViewPool().clear();
        this.rmdnweqx = null;
        ((com.chad.library.adapter.base.vmkneqpo) dyhsfjxt()).irdyhqob = null;
        super.onDestroyView();
        AnimatorSet animatorSet = this.ihpsofjb;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.ihpsofjb = null;
    }

    @Override // com.wanxing.module_login.ui.fragment.AbstractBannerFragment, com.voiceroom.base.BaseFragment
    public final void onViewCreated(View view, Bundle bundle) {
        cdhnwfbx.adhwqgfj(view, "view");
        super.onViewCreated(view, bundle);
        SignTaskViewModel signTaskViewModelIamdjlxu = iamdjlxu();
        androidx.lifecycle.ircmdwst viewLifecycleOwner = getViewLifecycleOwner();
        cdhnwfbx.ivramyku(viewLifecycleOwner, "viewLifecycleOwner");
        signTaskViewModelIamdjlxu.ikhwpfjl.adhwqgfj(viewLifecycleOwner, new vmkneqpo(new rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_login.ui.fragment.SignTaskDialogFragment.onViewCreated.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                Boolean bool2 = bool;
                if (bool2 != null) {
                    SignTaskDialogFragment.this.rmykpgbt(bool2.booleanValue());
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        iamdjlxu().ivramyku.adhwqgfj(getViewLifecycleOwner(), new vmkneqpo(new rmykpgbt<SignTaskListBean, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_login.ui.fragment.SignTaskDialogFragment.onViewCreated.2
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(SignTaskListBean signTaskListBean) {
                String string;
                SignTaskListBean signTaskListBean2 = signTaskListBean;
                if (signTaskListBean2 != null) {
                    SignTaskDialogFragment signTaskDialogFragment = SignTaskDialogFragment.this;
                    iacyqpot.cmnpsoju cmnpsojuVar = (iacyqpot.cmnpsoju) signTaskDialogFragment.vrahqpbl();
                    String string2 = signTaskDialogFragment.getString(R.string.text_sign_task_signed_days);
                    cdhnwfbx.ivramyku(string2, "getString(R.string.text_sign_task_signed_days)");
                    Integer numAmeqpsol = signTaskListBean2.ameqpsol();
                    boolean z = false;
                    cmnpsojuVar.vryhnwqf.setText(String.format(string2, Arrays.copyOf(new Object[]{String.valueOf(numAmeqpsol != null ? numAmeqpsol.intValue() : 0)}, 1)));
                    TextView textView = ((iacyqpot.cmnpsoju) signTaskDialogFragment.vrahqpbl()).rachnptu;
                    Integer numIkhwpfjl = signTaskListBean2.ikhwpfjl();
                    hnqsgjbt.cmnpsoju(textView, (numIkhwpfjl != null ? numIkhwpfjl.intValue() : 0) <= 0 && !signTaskListBean2.irdyhqob());
                    ((iacyqpot.cmnpsoju) signTaskDialogFragment.vrahqpbl()).vrdkhpbx.setEnabled(!signTaskListBean2.irdyhqob());
                    iacyqpot.cmnpsoju cmnpsojuVar2 = (iacyqpot.cmnpsoju) signTaskDialogFragment.vrahqpbl();
                    Integer numIkhwpfjl2 = signTaskListBean2.ikhwpfjl();
                    if ((numIkhwpfjl2 != null ? numIkhwpfjl2.intValue() : 0) > 0) {
                        String string3 = signTaskDialogFragment.getString(R.string.text_sign_task_remddy_days);
                        cdhnwfbx.ivramyku(string3, "getString(R.string.text_sign_task_remddy_days)");
                        Integer numIkhwpfjl3 = signTaskListBean2.ikhwpfjl();
                        string = String.format(string3, Arrays.copyOf(new Object[]{String.valueOf(numIkhwpfjl3 != null ? numIkhwpfjl3.intValue() : 0)}, 1));
                    } else {
                        string = signTaskDialogFragment.getString(R.string.text_sign_task_come_back_tomorrow);
                    }
                    cmnpsojuVar2.rachnptu.setText(string);
                    ((iacyqpot.cmnpsoju) signTaskDialogFragment.vrahqpbl()).vrdkhpbx.setEnabled(!signTaskListBean2.irdyhqob());
                    ((iacyqpot.cmnpsoju) signTaskDialogFragment.vrahqpbl()).vrdkhpbx.setText(signTaskDialogFragment.getString(signTaskListBean2.irdyhqob() ? R.string.text_sign_task_is_sign : R.string.text_sign_task_sign));
                    signTaskDialogFragment.dyhsfjxt().vmnepjlt(signTaskListBean2.cmnpsoju());
                    ImageView imageView = ((iacyqpot.cmnpsoju) signTaskDialogFragment.vrahqpbl()).ameqpsol;
                    SignTaskListBean.SignTaskGiftDetail signTaskGiftDetailVmkneqpo = signTaskListBean2.vmkneqpo();
                    float f = 60;
                    myweqsfj.rmykpgbt(imageView, signTaskGiftDetailVmkneqpo != null ? signTaskGiftDetailVmkneqpo.getIcon() : null, iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f), 0);
                    ImageView imageView2 = ((iacyqpot.cmnpsoju) signTaskDialogFragment.vrahqpbl()).rayksgxt;
                    Integer numVrmdykex = signTaskListBean2.vrmdykex();
                    if (numVrmdykex != null && numVrmdykex.intValue() == 7) {
                        z = true;
                    }
                    hnqsgjbt.adhwqgfj(imageView2, z);
                    ((iacyqpot.cmnpsoju) signTaskDialogFragment.vrahqpbl()).rayksgxt.setImageResource(cdhnwfbx.vmkneqpo(signTaskListBean2.adhwqgfj(), Boolean.TRUE) ? R.mipmap.ic_sign_task_is_sign : R.mipmap.ic_sign_task_signing);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        SignTaskViewModel signTaskViewModelIamdjlxu2 = iamdjlxu();
        androidx.lifecycle.ircmdwst viewLifecycleOwner2 = getViewLifecycleOwner();
        cdhnwfbx.ivramyku(viewLifecycleOwner2, "viewLifecycleOwner");
        signTaskViewModelIamdjlxu2.adhwqgfj.adhwqgfj(viewLifecycleOwner2, new vmkneqpo(new rmykpgbt<ivcmkglu.vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_login.ui.fragment.SignTaskDialogFragment.onViewCreated.3
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(ivcmkglu.vmkneqpo vmkneqpoVar) {
                ivcmkglu.vmkneqpo vmkneqpoVar2 = vmkneqpoVar;
                if (vmkneqpoVar2 != null) {
                    SignTaskDialogFragment signTaskDialogFragment = SignTaskDialogFragment.this;
                    if (signTaskDialogFragment.rmykpgbt) {
                        String str = vmkneqpoVar2.vmkneqpo;
                        boolean zVmkneqpo = cdhnwfbx.vmkneqpo(str, "SIGN-IN");
                        String str2 = vmkneqpoVar2.ameqpsol;
                        if (zVmkneqpo) {
                            float f = 144;
                            myweqsfj.rmykpgbt(((iacyqpot.cmnpsoju) signTaskDialogFragment.vrahqpbl()).cmnpsoju, str2, iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f), 0);
                            signTaskDialogFragment.ryqsgofu(((iacyqpot.cmnpsoju) signTaskDialogFragment.vrahqpbl()).cdhnwfbx, ((iacyqpot.cmnpsoju) signTaskDialogFragment.vrahqpbl()).ivramyku);
                        } else {
                            boolean zVmkneqpo2 = cdhnwfbx.vmkneqpo(str, "REPLENISH");
                            boolean z = vmkneqpoVar2.cmnpsoju;
                            if (zVmkneqpo2 && z) {
                                float f2 = 144;
                                myweqsfj.rmykpgbt(((iacyqpot.cmnpsoju) signTaskDialogFragment.vrahqpbl()).cmnpsoju, str2, iramdesf.vmkneqpo(f2), iramdesf.vmkneqpo(f2), 0);
                                signTaskDialogFragment.ryqsgofu(((iacyqpot.cmnpsoju) signTaskDialogFragment.vrahqpbl()).rmykpgbt, ((iacyqpot.cmnpsoju) signTaskDialogFragment.vrahqpbl()).ivramyku);
                            } else if (cdhnwfbx.vmkneqpo(str, "REPLENISH") && !z) {
                                signTaskDialogFragment.ryqsgofu(((iacyqpot.cmnpsoju) signTaskDialogFragment.vrahqpbl()).rmykpgbt, ((iacyqpot.cmnpsoju) signTaskDialogFragment.vrahqpbl()).cdhnwfbx);
                            } else if (cdhnwfbx.vmkneqpo(str, "CLAIM")) {
                                signTaskDialogFragment.ryqsgofu(((iacyqpot.cmnpsoju) signTaskDialogFragment.vrahqpbl()).ivramyku, ((iacyqpot.cmnpsoju) signTaskDialogFragment.vrahqpbl()).cdhnwfbx);
                            }
                        }
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((com.chad.library.adapter.base.vmkneqpo) dyhsfjxt()).irdyhqob = new com.voiceroom.ui.viewmodel.game.vmkneqpo(this, 5);
    }

    public final AnimatorSet ryqsgofu(LinearLayout linearLayout, LinearLayout linearLayout2) {
        AnimatorSet animatorSet = this.ihpsofjb;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        linearLayout.setAlpha(1.0f);
        linearLayout.setTranslationY(0.0f);
        hnqsgjbt.adhwqgfj(linearLayout, true);
        linearLayout2.setAlpha(0.0f);
        linearLayout2.setTranslationY(100.0f);
        hnqsgjbt.adhwqgfj(linearLayout2, true);
        Animator animatorOfFloat = ObjectAnimator.ofFloat(linearLayout, "alpha", new float[]{1.0f, 0.0f});
        Animator animatorOfFloat2 = ObjectAnimator.ofFloat(linearLayout, "translationY", new float[]{0.0f, 100.0f});
        Animator animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(new Animator[]{animatorOfFloat, animatorOfFloat2});
        animatorSet2.setDuration(500L);
        animatorSet2.addListener(new cmnpsoju(linearLayout));
        Animator animatorOfFloat3 = ObjectAnimator.ofFloat(linearLayout2, "alpha", new float[]{0.0f, 1.0f});
        Animator animatorOfFloat4 = ObjectAnimator.ofFloat(linearLayout2, "translationY", new float[]{100.0f, 0.0f});
        Animator animatorSet3 = new AnimatorSet();
        animatorSet3.playTogether(new Animator[]{animatorOfFloat3, animatorOfFloat4});
        animatorSet3.setDuration(500L);
        AnimatorSet animatorSet4 = new AnimatorSet();
        animatorSet4.playSequentially(new Animator[]{animatorSet2, animatorSet3});
        this.ihpsofjb = animatorSet4;
        animatorSet4.start();
        return animatorSet4;
    }

    @Override // com.wanxing.module_login.ui.fragment.AbstractBannerFragment
    public final Class<Object> vayhefxu() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.wanxing.module_login.ui.fragment.AbstractBannerFragment, com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((iacyqpot.cmnpsoju) vrahqpbl()).vrdkhpbx, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_login.ui.fragment.SignTaskDialogFragment$initListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                SignTaskDialogFragment signTaskDialogFragment = this.rayksgxt;
                signTaskDialogFragment.rmykpgbt = true;
                signTaskDialogFragment.iamdjlxu().rmykpgbt();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        iacyqpot.cmnpsoju cmnpsojuVar = (iacyqpot.cmnpsoju) vrahqpbl();
        cmnpsojuVar.vrmdykex.setOnClickListener(new com.voiceroom.ui.dialog.voiceroomPreview.cmnpsoju(this, 9));
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((iacyqpot.cmnpsoju) vrahqpbl()).cmdkheqj, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_login.ui.fragment.SignTaskDialogFragment$initListener$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                SignTaskDialogFragment signTaskDialogFragment = this.rayksgxt;
                signTaskDialogFragment.rmykpgbt = true;
                SignTaskViewModel signTaskViewModelIamdjlxu = signTaskDialogFragment.iamdjlxu();
                SignTaskListBean.SignTaskCheckinDetail signTaskCheckinDetail = signTaskDialogFragment.rmdnweqx;
                signTaskViewModelIamdjlxu.cmdkheqj(signTaskCheckinDetail != null ? signTaskCheckinDetail.vmkneqpo() : null);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((iacyqpot.cmnpsoju) vrahqpbl()).adhwqgfj, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_login.ui.fragment.SignTaskDialogFragment$initListener$4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                SignTaskDialogFragment signTaskDialogFragment = this.rayksgxt;
                signTaskDialogFragment.rmykpgbt = true;
                signTaskDialogFragment.iamdjlxu().ikhwpfjl();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((iacyqpot.cmnpsoju) vrahqpbl()).ikhwpfjl, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_login.ui.fragment.SignTaskDialogFragment$initListener$5
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                SignTaskDialogFragment signTaskDialogFragment = this.rayksgxt;
                signTaskDialogFragment.ryqsgofu(((iacyqpot.cmnpsoju) signTaskDialogFragment.vrahqpbl()).rmykpgbt, ((iacyqpot.cmnpsoju) signTaskDialogFragment.vrahqpbl()).cdhnwfbx);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.wanxing.module_login.ui.fragment.AbstractBannerFragment, com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        iacyqpot.cmnpsoju cmnpsojuVar = (iacyqpot.cmnpsoju) vrahqpbl();
        Context contextRequireContext = requireContext();
        cdhnwfbx.ivramyku(contextRequireContext, "requireContext()");
        SignTaskLayoutManager signTaskLayoutManager = new SignTaskLayoutManager(contextRequireContext);
        RecyclerView recyclerView = cmnpsojuVar.irdyhqob;
        recyclerView.setLayoutManager(signTaskLayoutManager);
        recyclerView.setHasFixedSize(true);
        recyclerView.setItemAnimator((RecyclerView.ItemAnimator) null);
        recyclerView.setAdapter(dyhsfjxt());
        this.rmykpgbt = false;
        AnimatorSet animatorSet = this.ihpsofjb;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.ihpsofjb = null;
        ((iacyqpot.cmnpsoju) vrahqpbl()).cdhnwfbx.setAlpha(1.0f);
        ((iacyqpot.cmnpsoju) vrahqpbl()).cdhnwfbx.setTranslationY(0.0f);
        hnqsgjbt.adhwqgfj(((iacyqpot.cmnpsoju) vrahqpbl()).cdhnwfbx, true);
        ((iacyqpot.cmnpsoju) vrahqpbl()).rmykpgbt.setAlpha(1.0f);
        ((iacyqpot.cmnpsoju) vrahqpbl()).rmykpgbt.setTranslationY(0.0f);
        hnqsgjbt.adhwqgfj(((iacyqpot.cmnpsoju) vrahqpbl()).rmykpgbt, false);
        ((iacyqpot.cmnpsoju) vrahqpbl()).ivramyku.setAlpha(1.0f);
        ((iacyqpot.cmnpsoju) vrahqpbl()).ivramyku.setTranslationY(0.0f);
        hnqsgjbt.adhwqgfj(((iacyqpot.cmnpsoju) vrahqpbl()).ivramyku, false);
    }

    @Override // com.wanxing.module_login.ui.fragment.AbstractBannerFragment, com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }
}