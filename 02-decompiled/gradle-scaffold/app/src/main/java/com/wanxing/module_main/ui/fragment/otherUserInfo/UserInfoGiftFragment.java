package com.wanxing.module_main.ui.fragment.otherUserInfo;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import cmpsfbxt.vrmdykex;
import com.example.common.adapter.BaseBindingAdapter;
import com.example.common.adapter.ViewBindingHolder;
import com.example.common.event.eventData.HonorWallUpdateType;
import com.example.common.utils.iramdesf;
import com.example.common.utils.myweqsfj;
import com.example.common.utils.rcmdsgjl;
import com.voiceroom.base.BaseFragment;
import com.wanxing.module_main.ui.viewmodel.otherUserInfo.UserInfoViewModel;
import iamdkhob.irayejlu;
import iamdkhob.rmdnweqx;
import irahqgxt.ameqpsol;
import irckwqgf.rmykpgbt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.collections.EmptyList;
import kotlin.collections.rachnptu;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import org.greenrobot.eventbus.ThreadMode;
import rmkpgoxt.irdyhqob;
import vadyqpsf.ivcywqou;
import vadyqpsf.keqpflxu;

public final class UserInfoGiftFragment extends BaseFragment<keqpflxu> {
    public final int ikhwpfjl = 4;
    public final ViewModelLazy vrmdykex = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(UserInfoViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.wanxing.module_main.ui.fragment.otherUserInfo.UserInfoGiftFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.wanxing.module_main.ui.fragment.otherUserInfo.UserInfoGiftFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final UserInfoGiftAdapter irdyhqob = new UserInfoGiftAdapter();
    public final List cmdkheqj = rachnptu.adhwqgfj(null, null, null, null);

    public static final class UserInfoGiftAdapter extends BaseBindingAdapter<rmdnweqx, ivcywqou> {
        public final icdyhqxu.vmkneqpo imykhjxu(ViewGroup viewGroup, int i, LayoutInflater layoutInflater) throws NullPointerException {
            cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
            ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.module_main_item_user_info_gift, viewGroup, false);
            int i2 = R.id.iv_item_user_info_bg;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_item_user_info_bg, constraintLayoutInflate) != null) {
                i2 = R.id.iv_item_user_info_icon;
                ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_item_user_info_icon, constraintLayoutInflate);
                if (imageViewIcdkqoxt != null) {
                    return new ivcywqou(constraintLayoutInflate, imageViewIcdkqoxt);
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i2)));
        }

        public final void vrmdykex(ivykpsjb.cmnpsoju cmnpsojuVar, Object obj) {
            ViewBindingHolder helper = (ViewBindingHolder) cmnpsojuVar;
            rmdnweqx rmdnweqxVar = (rmdnweqx) obj;
            cdhnwfbx.adhwqgfj(helper, "helper");
            icdyhqxu.vmkneqpo vmkneqpoVar = helper.ivramyku;
            if (rmdnweqxVar == null) {
                ((ivcywqou) vmkneqpoVar).cmnpsoju.setImageDrawable((Drawable) null);
            } else {
                float f = 60;
                myweqsfj.rmykpgbt(((ivcywqou) vmkneqpoVar).cmnpsoju, rmdnweqxVar.vmkneqpo(), iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f), 0);
            }
        }
    }

    public static final class vmkneqpo implements neqsfblt, ihpsofjb {
        public final /* synthetic */ rmykpgbt vmkneqpo;

        public vmkneqpo(rmykpgbt rmykpgbtVar) {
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
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.module_main_fragment_user_info_gift, (ViewGroup) null, false);
        int i = R.id.bg_top;
        View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bg_top, constraintLayoutInflate);
        if (viewIcdkqoxt != null) {
            i = R.id.bg_view;
            View viewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bg_view, constraintLayoutInflate);
            if (viewIcdkqoxt2 != null) {
                i = R.id.cl_user_info_gift_supporter;
                ConstraintLayout constraintLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_user_info_gift_supporter, constraintLayoutInflate);
                if (constraintLayoutIcdkqoxt != null) {
                    i = R.id.iv_user_info_gift_supporter_top1;
                    ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_user_info_gift_supporter_top1, constraintLayoutInflate);
                    if (imageViewIcdkqoxt != null) {
                        i = R.id.iv_user_info_gift_supporter_top2;
                        ImageView imageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_user_info_gift_supporter_top2, constraintLayoutInflate);
                        if (imageViewIcdkqoxt2 != null) {
                            i = R.id.iv_user_info_gift_supporter_top3;
                            ImageView imageViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_user_info_gift_supporter_top3, constraintLayoutInflate);
                            if (imageViewIcdkqoxt3 != null) {
                                i = R.id.rv_user_info_gift;
                                RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_user_info_gift, constraintLayoutInflate);
                                if (recyclerViewIcdkqoxt != null) {
                                    i = R.id.tv_gift_wall;
                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_gift_wall, constraintLayoutInflate) != null) {
                                        i = R.id.tv_user_info_gift_number;
                                        TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_user_info_gift_number, constraintLayoutInflate);
                                        if (textViewIcdkqoxt != null) {
                                            i = R.id.tv_user_info_gift_supporter_tip;
                                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_user_info_gift_supporter_tip, constraintLayoutInflate) != null) {
                                                i = R.id.tv_user_info_gift_tip;
                                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_user_info_gift_tip, constraintLayoutInflate) != null) {
                                                    return new keqpflxu(constraintLayoutInflate, viewIcdkqoxt, viewIcdkqoxt2, constraintLayoutIcdkqoxt, imageViewIcdkqoxt, imageViewIcdkqoxt2, imageViewIcdkqoxt3, recyclerViewIcdkqoxt, textViewIcdkqoxt);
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

    public final UserInfoViewModel ircdkpjt() {
        return (UserInfoViewModel) this.vrmdykex.getValue();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
        ircdkpjt().ihpsofjb.adhwqgfj(this, new vmkneqpo(new rmykpgbt<irayejlu, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.otherUserInfo.UserInfoGiftFragment$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(irayejlu irayejluVar) throws NoSuchElementException, IllegalArgumentException {
                irayejlu irayejluVar2 = irayejluVar;
                if (irayejluVar2 != null) {
                    UserInfoGiftFragment userInfoGiftFragment = this.rayksgxt;
                    userInfoGiftFragment.vrahqpbl().irdyhqob.setText(irayejluVar2.ameqpsol());
                    Iterable iterableVmkneqpo = irayejluVar2.vmkneqpo();
                    if (iterableVmkneqpo == null) {
                        iterableVmkneqpo = EmptyList.rayksgxt;
                    }
                    int i = userInfoGiftFragment.ikhwpfjl;
                    ArrayList arrayListCmykqsjt = kotlin.collections.neqsfblt.cmykqsjt(iterableVmkneqpo, i);
                    if (arrayListCmykqsjt.size() < i) {
                        Collection collection = (Collection) arrayListCmykqsjt;
                        int size = i - arrayListCmykqsjt.size();
                        ArrayList arrayList = new ArrayList(size);
                        for (int i2 = 0; i2 < size; i2++) {
                            arrayList.add((Object) null);
                        }
                        arrayListCmykqsjt = kotlin.collections.neqsfblt.idynwqps(collection, arrayList);
                    }
                    userInfoGiftFragment.irdyhqob.vmnepjlt(arrayListCmykqsjt);
                    Iterable iterableCmnpsoju = irayejluVar2.cmnpsoju();
                    if (iterableCmnpsoju == null) {
                        iterableCmnpsoju = EmptyList.rayksgxt;
                    }
                    ArrayList arrayListCmykqsjt2 = kotlin.collections.neqsfblt.cmykqsjt(iterableCmnpsoju, 3);
                    if (arrayListCmykqsjt2.size() < 3) {
                        Collection collection2 = (Collection) arrayListCmykqsjt2;
                        int size2 = 3 - arrayListCmykqsjt2.size();
                        ArrayList arrayList2 = new ArrayList(size2);
                        for (int i3 = 0; i3 < size2; i3++) {
                            arrayList2.add((Object) null);
                        }
                        arrayListCmykqsjt2 = kotlin.collections.neqsfblt.idynwqps(collection2, arrayList2);
                    }
                    iamdkhob.rmykpgbt rmykpgbtVar = (iamdkhob.rmykpgbt) arrayListCmykqsjt2.get(0);
                    String strVmkneqpo = rmykpgbtVar != null ? rmykpgbtVar.vmkneqpo() : null;
                    if (strVmkneqpo == null || strVmkneqpo.length() == 0) {
                        myweqsfj.ikhwpfjl(userInfoGiftFragment.vrahqpbl().ivramyku, R.mipmap.icon_user_info_gift_supporter_top1);
                    } else {
                        ImageView imageView = userInfoGiftFragment.vrahqpbl().ivramyku;
                        iamdkhob.rmykpgbt rmykpgbtVar2 = (iamdkhob.rmykpgbt) arrayListCmykqsjt2.get(0);
                        float f = 18;
                        myweqsfj.cmdkheqj(imageView, rmykpgbtVar2 != null ? rmykpgbtVar2.vmkneqpo() : null, iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f));
                    }
                    iamdkhob.rmykpgbt rmykpgbtVar3 = (iamdkhob.rmykpgbt) arrayListCmykqsjt2.get(1);
                    String strVmkneqpo2 = rmykpgbtVar3 != null ? rmykpgbtVar3.vmkneqpo() : null;
                    if (strVmkneqpo2 == null || strVmkneqpo2.length() == 0) {
                        myweqsfj.ikhwpfjl(userInfoGiftFragment.vrahqpbl().adhwqgfj, R.mipmap.icon_user_info_gift_supporter_top2);
                    } else {
                        ImageView imageView2 = userInfoGiftFragment.vrahqpbl().adhwqgfj;
                        iamdkhob.rmykpgbt rmykpgbtVar4 = (iamdkhob.rmykpgbt) arrayListCmykqsjt2.get(1);
                        float f2 = 18;
                        myweqsfj.cmdkheqj(imageView2, rmykpgbtVar4 != null ? rmykpgbtVar4.vmkneqpo() : null, iramdesf.vmkneqpo(f2), iramdesf.vmkneqpo(f2));
                    }
                    iamdkhob.rmykpgbt rmykpgbtVar5 = (iamdkhob.rmykpgbt) arrayListCmykqsjt2.get(2);
                    String strVmkneqpo3 = rmykpgbtVar5 != null ? rmykpgbtVar5.vmkneqpo() : null;
                    if (strVmkneqpo3 == null || strVmkneqpo3.length() == 0) {
                        myweqsfj.ikhwpfjl(userInfoGiftFragment.vrahqpbl().ikhwpfjl, R.mipmap.icon_user_info_gift_supporter_top3);
                    } else {
                        ImageView imageView3 = userInfoGiftFragment.vrahqpbl().ikhwpfjl;
                        iamdkhob.rmykpgbt rmykpgbtVar6 = (iamdkhob.rmykpgbt) arrayListCmykqsjt2.get(2);
                        String strVmkneqpo4 = rmykpgbtVar6 != null ? rmykpgbtVar6.vmkneqpo() : null;
                        float f3 = 18;
                        myweqsfj.cmdkheqj(imageView3, strVmkneqpo4, iramdesf.vmkneqpo(f3), iramdesf.vmkneqpo(f3));
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().ikhwpfjl();
    }

    public final void onDestroy() {
        super.onDestroy();
        rmkpgoxt.cmnpsoju.cmnpsoju().rmykpgbt(this);
    }

    @irdyhqob(threadMode = ThreadMode.MAIN)
    public final void receiverEvent(ameqpsol event) {
        cdhnwfbx.adhwqgfj(event, "event");
        if (event.vmkneqpo == HonorWallUpdateType.rayksgxt) {
            ircdkpjt().ikhwpfjl();
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        keqpflxu keqpflxuVarVrahqpbl = vrahqpbl();
        final int i = 0;
        keqpflxuVarVrahqpbl.rayksgxt.setOnClickListener(new View.OnClickListener(this) { // from class: com.wanxing.module_main.ui.fragment.otherUserInfo.cmnpsoju
            public final /* synthetic */ UserInfoGiftFragment ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                switch (i) {
                    case 0:
                        UserInfoGiftFragment this$0 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        String str = (String) this$0.ircdkpjt().irdyhqob.rayksgxt();
                        if (str != null) {
                            DialogFragment dialogFragment = (DialogFragment) com.voiceroom.ui.dialog.cmnpsoju.cmdkheqj("/module_main/dialog/otherUserIfoSupporters", "userId", str, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                            FragmentManager childFragmentManager = this$0.getChildFragmentManager();
                            cdhnwfbx.ivramyku(childFragmentManager, "childFragmentManager");
                            rcmdsgjl.rmdnweqx(dialogFragment, childFragmentManager, "UserInfoGiftSupportersDialog");
                        }
                        break;
                    default:
                        UserInfoGiftFragment this$1 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$1, "this$0");
                        String str2 = (String) this$1.ircdkpjt().irdyhqob.rayksgxt();
                        if (str2 != null) {
                            vrmdykex.vrdkhpbx("/module_main/activity/gift_wall", "userId", str2);
                        }
                        break;
                }
            }
        });
        keqpflxu keqpflxuVarVrahqpbl2 = vrahqpbl();
        final int i2 = 1;
        keqpflxuVarVrahqpbl2.vmkneqpo.setOnClickListener(new View.OnClickListener(this) { // from class: com.wanxing.module_main.ui.fragment.otherUserInfo.cmnpsoju
            public final /* synthetic */ UserInfoGiftFragment ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                switch (i2) {
                    case 0:
                        UserInfoGiftFragment this$0 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        String str = (String) this$0.ircdkpjt().irdyhqob.rayksgxt();
                        if (str != null) {
                            DialogFragment dialogFragment = (DialogFragment) com.voiceroom.ui.dialog.cmnpsoju.cmdkheqj("/module_main/dialog/otherUserIfoSupporters", "userId", str, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                            FragmentManager childFragmentManager = this$0.getChildFragmentManager();
                            cdhnwfbx.ivramyku(childFragmentManager, "childFragmentManager");
                            rcmdsgjl.rmdnweqx(dialogFragment, childFragmentManager, "UserInfoGiftSupportersDialog");
                        }
                        break;
                    default:
                        UserInfoGiftFragment this$1 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$1, "this$0");
                        String str2 = (String) this$1.ircdkpjt().irdyhqob.rayksgxt();
                        if (str2 != null) {
                            vrmdykex.vrdkhpbx("/module_main/activity/gift_wall", "userId", str2);
                        }
                        break;
                }
            }
        });
        ((com.chad.library.adapter.base.vmkneqpo) this.irdyhqob).irdyhqob = new com.voiceroom.ui.viewmodel.game.vmkneqpo(this, 11);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        rmkpgoxt.cmnpsoju.cmnpsoju().cmdkheqj(this);
        keqpflxu keqpflxuVarVrahqpbl = vrahqpbl();
        keqpflxuVarVrahqpbl.vrmdykex.setLayoutManager(new GridLayoutManager(requireContext(), 4));
        RecyclerView recyclerView = vrahqpbl().vrmdykex;
        UserInfoGiftAdapter userInfoGiftAdapter = this.irdyhqob;
        recyclerView.setAdapter(userInfoGiftAdapter);
        userInfoGiftAdapter.vmnepjlt(this.cmdkheqj);
    }
}