package com.wanxing.module_main.ui.fragment.otherUserInfo;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.adapter.BaseBindingAdapter;
import com.example.common.adapter.ViewBindingHolder;
import com.example.common.event.eventData.HonorWallUpdateType;
import com.example.common.utils.iramdesf;
import com.example.common.utils.myweqsfj;
import com.voiceroom.base.BaseFragment;
import com.wanxing.module_main.ui.viewmodel.otherUserInfo.UserInfoViewModel;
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
import vadyqpsf.cmykqsjt;
import vadyqpsf.iykwgfbx;

public final class UserInfoMedalsFragment extends BaseFragment<cmykqsjt> {
    public final int ikhwpfjl = 4;
    public final ViewModelLazy vrmdykex = androidx.fragment.app.cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(UserInfoViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.wanxing.module_main.ui.fragment.otherUserInfo.UserInfoMedalsFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.wanxing.module_main.ui.fragment.otherUserInfo.UserInfoMedalsFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final UserInfoMedalsAdapter irdyhqob = new UserInfoMedalsAdapter();
    public final List cmdkheqj = rachnptu.adhwqgfj(null, null, null, null);

    public static final class UserInfoMedalsAdapter extends BaseBindingAdapter<String, iykwgfbx> {
        public final icdyhqxu.vmkneqpo imykhjxu(ViewGroup viewGroup, int i, LayoutInflater layoutInflater) throws NullPointerException {
            cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
            ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.module_main_item_user_info_medals, viewGroup, false);
            int i2 = R.id.iv_item_user_info_bg;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_item_user_info_bg, constraintLayoutInflate) != null) {
                i2 = R.id.iv_user_info_title;
                ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_user_info_title, constraintLayoutInflate);
                if (imageViewIcdkqoxt != null) {
                    return new iykwgfbx(constraintLayoutInflate, imageViewIcdkqoxt);
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i2)));
        }

        public final void vrmdykex(ivykpsjb.cmnpsoju cmnpsojuVar, Object obj) {
            ViewBindingHolder helper = (ViewBindingHolder) cmnpsojuVar;
            String str = (String) obj;
            cdhnwfbx.adhwqgfj(helper, "helper");
            icdyhqxu.vmkneqpo vmkneqpoVar = helper.ivramyku;
            if (str == null || str.length() <= 0) {
                ((iykwgfbx) vmkneqpoVar).cmnpsoju.setImageDrawable((Drawable) null);
            } else {
                float f = 60;
                myweqsfj.rmykpgbt(((iykwgfbx) vmkneqpoVar).cmnpsoju, str, iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f), 0);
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
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.module_main_fragment_user_info_medals, (ViewGroup) null, false);
        int i = R.id.rv_user_info_medals;
        RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_user_info_medals, constraintLayoutInflate);
        if (recyclerViewIcdkqoxt != null) {
            i = R.id.tv_gift_wall;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_gift_wall, constraintLayoutInflate) != null) {
                i = R.id.tv_user_info_medals_number;
                TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_user_info_medals_number, constraintLayoutInflate);
                if (textViewIcdkqoxt != null) {
                    return new cmykqsjt(textViewIcdkqoxt, constraintLayoutInflate, recyclerViewIcdkqoxt);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
        ViewModelLazy viewModelLazy = this.vrmdykex;
        ((UserInfoViewModel) viewModelLazy.getValue()).vryhnwqf.adhwqgfj(this, new vmkneqpo(new rmykpgbt<iamdkhob.icmykgfx, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.otherUserInfo.UserInfoMedalsFragment$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(iamdkhob.icmykgfx icmykgfxVar) throws NoSuchElementException, IllegalArgumentException {
                iamdkhob.icmykgfx icmykgfxVar2 = icmykgfxVar;
                if (icmykgfxVar2 != null) {
                    UserInfoMedalsFragment userInfoMedalsFragment = this.rayksgxt;
                    userInfoMedalsFragment.vrahqpbl().ameqpsol.setText(icmykgfxVar2.cmnpsoju());
                    Iterable iterableVmkneqpo = icmykgfxVar2.vmkneqpo();
                    if (iterableVmkneqpo == null) {
                        iterableVmkneqpo = EmptyList.rayksgxt;
                    }
                    int i = userInfoMedalsFragment.ikhwpfjl;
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
                    userInfoMedalsFragment.irdyhqob.vmnepjlt(arrayListCmykqsjt);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((UserInfoViewModel) viewModelLazy.getValue()).irdyhqob();
    }

    public final void onDestroy() {
        super.onDestroy();
        rmkpgoxt.cmnpsoju.cmnpsoju().rmykpgbt(this);
    }

    @irdyhqob(threadMode = ThreadMode.MAIN)
    public final void receiverEvent(ameqpsol event) {
        cdhnwfbx.adhwqgfj(event, "event");
        if (event.vmkneqpo == HonorWallUpdateType.ivramyku) {
            ((UserInfoViewModel) this.vrmdykex.getValue()).irdyhqob();
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        cmykqsjt cmykqsjtVarVrahqpbl = vrahqpbl();
        cmykqsjtVarVrahqpbl.vmkneqpo.setOnClickListener(new com.voiceroom.ui.dialog.voiceroomPreview.cmnpsoju(this, 22));
        ((com.chad.library.adapter.base.vmkneqpo) this.irdyhqob).irdyhqob = new com.voiceroom.ui.viewmodel.game.vmkneqpo(this, 13);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        rmkpgoxt.cmnpsoju.cmnpsoju().cmdkheqj(this);
        cmykqsjt cmykqsjtVarVrahqpbl = vrahqpbl();
        cmykqsjtVarVrahqpbl.cmnpsoju.setLayoutManager(new GridLayoutManager(requireContext(), this.ikhwpfjl));
        RecyclerView recyclerView = vrahqpbl().cmnpsoju;
        UserInfoMedalsAdapter userInfoMedalsAdapter = this.irdyhqob;
        recyclerView.setAdapter(userInfoMedalsAdapter);
        userInfoMedalsAdapter.vmnepjlt(this.cmdkheqj);
    }
}