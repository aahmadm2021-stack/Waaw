package com.wanxing.module_main.ui.fragment.otherUserInfo;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.adapter.BaseBindingAdapter;
import com.example.common.adapter.ViewBindingHolder;
import com.example.common.event.eventData.HonorWallUpdateType;
import com.example.common.utils.hnqsgjbt;
import com.example.common.utils.ikhwpfjl;
import com.example.common.utils.iramdesf;
import com.example.common.utils.myweqsfj;
import com.voiceroom.base.BaseFragment;
import com.wanxing.module_main.ui.viewmodel.otherUserInfo.UserInfoViewModel;
import irahqgxt.ameqpsol;
import irckwqgf.rmykpgbt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.NoSuchElementException;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import org.greenrobot.eventbus.ThreadMode;
import rmkpgoxt.irdyhqob;
import vadyqpsf.cmkwpsfu;
import vadyqpsf.rcwepsjb;

public final class UserInfoTitleFragment extends BaseFragment<rcwepsjb> {
    public final int ikhwpfjl = 6;
    public final int vrmdykex = 3;
    public final ViewModelLazy irdyhqob = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(UserInfoViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.wanxing.module_main.ui.fragment.otherUserInfo.UserInfoTitleFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.wanxing.module_main.ui.fragment.otherUserInfo.UserInfoTitleFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final UserInfoTitleAdapter cmdkheqj = new UserInfoTitleAdapter();

    public static final class UserInfoTitleAdapter extends BaseBindingAdapter<String, cmkwpsfu> {
        public final icdyhqxu.vmkneqpo imykhjxu(ViewGroup viewGroup, int i, LayoutInflater layoutInflater) throws NullPointerException {
            cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
            ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.module_main_item_user_info_title, viewGroup, false);
            int i2 = R.id.icon_null_data;
            ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.icon_null_data, constraintLayoutInflate);
            if (imageViewIcdkqoxt != null) {
                i2 = R.id.iv_item_user_info_icon;
                ImageView imageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_item_user_info_icon, constraintLayoutInflate);
                if (imageViewIcdkqoxt2 != null) {
                    return new cmkwpsfu(constraintLayoutInflate, imageViewIcdkqoxt, imageViewIcdkqoxt2);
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
                cmkwpsfu cmkwpsfuVar = (cmkwpsfu) vmkneqpoVar;
                cmkwpsfuVar.ameqpsol.setImageDrawable((Drawable) null);
                hnqsgjbt.adhwqgfj(cmkwpsfuVar.cmnpsoju, true);
            } else {
                cmkwpsfu cmkwpsfuVar2 = (cmkwpsfu) vmkneqpoVar;
                myweqsfj.rmykpgbt(cmkwpsfuVar2.ameqpsol, str, iramdesf.vmkneqpo(92), iramdesf.vmkneqpo(32), 0);
                hnqsgjbt.adhwqgfj(cmkwpsfuVar2.cmnpsoju, false);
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
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.module_main_fragment_user_info_titles, (ViewGroup) null, false);
        int i = R.id.rv_user_info_title;
        RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_user_info_title, constraintLayoutInflate);
        if (recyclerViewIcdkqoxt != null) {
            i = R.id.tv_user_info_head_wear_number;
            TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_user_info_head_wear_number, constraintLayoutInflate);
            if (textViewIcdkqoxt != null) {
                i = R.id.tvUserInfoTitlesNumber;
                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvUserInfoTitlesNumber, constraintLayoutInflate) != null) {
                    return new rcwepsjb(textViewIcdkqoxt, constraintLayoutInflate, recyclerViewIcdkqoxt);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
        ViewModelLazy viewModelLazy = this.irdyhqob;
        ((UserInfoViewModel) viewModelLazy.getValue()).rmdnweqx.adhwqgfj(this, new vmkneqpo(new rmykpgbt<iamdkhob.cmhnepox, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.otherUserInfo.UserInfoTitleFragment$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(iamdkhob.cmhnepox cmhnepoxVar) throws NoSuchElementException, IllegalArgumentException {
                iamdkhob.cmhnepox cmhnepoxVar2 = cmhnepoxVar;
                if (cmhnepoxVar2 != null) {
                    UserInfoTitleFragment userInfoTitleFragment = this.rayksgxt;
                    userInfoTitleFragment.vrahqpbl().ameqpsol.setText(cmhnepoxVar2.cmnpsoju());
                    Iterable iterableVmkneqpo = cmhnepoxVar2.vmkneqpo();
                    if (iterableVmkneqpo == null) {
                        iterableVmkneqpo = EmptyList.rayksgxt;
                    }
                    int i = userInfoTitleFragment.ikhwpfjl;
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
                    userInfoTitleFragment.cmdkheqj.vmnepjlt(arrayListCmykqsjt);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((UserInfoViewModel) viewModelLazy.getValue()).cmdkheqj();
    }

    public final void onDestroy() {
        super.onDestroy();
        rmkpgoxt.cmnpsoju.cmnpsoju().rmykpgbt(this);
    }

    @irdyhqob(threadMode = ThreadMode.MAIN)
    public final void receiverEvent(ameqpsol event) {
        cdhnwfbx.adhwqgfj(event, "event");
        if (event.vmkneqpo == HonorWallUpdateType.adhwqgfj) {
            ((UserInfoViewModel) this.irdyhqob.getValue()).cmdkheqj();
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        rcwepsjb rcwepsjbVarVrahqpbl = vrahqpbl();
        rcwepsjbVarVrahqpbl.vmkneqpo.setOnClickListener(new com.voiceroom.ui.dialog.voiceroomPreview.cmnpsoju(this, 23));
        ((com.chad.library.adapter.base.vmkneqpo) this.cmdkheqj).irdyhqob = new com.voiceroom.ui.viewmodel.game.vmkneqpo(this, 14);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        rmkpgoxt.cmnpsoju.cmnpsoju().cmdkheqj(this);
        rcwepsjb rcwepsjbVarVrahqpbl = vrahqpbl();
        int iVmkneqpo = ikhwpfjl.vmkneqpo(12.0f);
        int i = this.vrmdykex;
        com.example.common.utils.ircmdwst ircmdwstVar = new com.example.common.utils.ircmdwst(i, iVmkneqpo, true);
        RecyclerView recyclerView = rcwepsjbVarVrahqpbl.cmnpsoju;
        recyclerView.addItemDecoration(ircmdwstVar);
        recyclerView.setLayoutManager(new GridLayoutManager(requireContext(), i));
        recyclerView.setAdapter(this.cmdkheqj);
    }
}