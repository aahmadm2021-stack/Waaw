package com.wanxing.module_main.ui.fragment.otherUserInfo;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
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
import com.example.common.utils.hnqsgjbt;
import com.example.common.widget.MarqueeTextView;
import com.google.gson.annotations.SerializedName;
import com.voiceroom.base.BaseFragment;
import com.wanxing.module_main.ui.viewmodel.otherUserInfo.UserInfoViewModel;
import iamdkhob.ivhgbltu;
import iamdkhob.vrmdykex;
import irckwqgf.rmykpgbt;
import java.util.List;
import kotlin.collections.rachnptu;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import vadyqpsf.anwgbxtu;
import vadyqpsf.irayejlu;

public final class UserInfoOtherFragment extends BaseFragment<irayejlu> {
    public final ViewModelLazy ikhwpfjl = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(UserInfoViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.wanxing.module_main.ui.fragment.otherUserInfo.UserInfoOtherFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.wanxing.module_main.ui.fragment.otherUserInfo.UserInfoOtherFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final UserInfoOtherAdapter vrmdykex = new UserInfoOtherAdapter();
    public final List<vmkneqpo> irdyhqob = rachnptu.adhwqgfj(new vmkneqpo(UserInfoOtherEnum.FRIENDS, ""), new vmkneqpo(UserInfoOtherEnum.FOLLOWING, ""), new vmkneqpo(UserInfoOtherEnum.FOLLOWERS, ""), new vmkneqpo(UserInfoOtherEnum.RECEIVED, ""), new vmkneqpo(UserInfoOtherEnum.SENT, ""));

    public static final class UserInfoOtherAdapter extends BaseBindingAdapter<vmkneqpo, anwgbxtu> {
        public int iramdesf;

        public UserInfoOtherAdapter() {
            adkhejbu.vmkneqpo.rayksgxt.getClass();
            this.iramdesf = com.example.common.utils.rayksgxt.vmkneqpo(R.color.color_user_info_default, adkhejbu.vmkneqpo.vmkneqpo.vmkneqpo());
        }

        public final icdyhqxu.vmkneqpo imykhjxu(ViewGroup viewGroup, int i, LayoutInflater layoutInflater) throws NullPointerException {
            cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
            ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.module_main_item_user_info_other, viewGroup, false);
            int i2 = R.id.tv_main_item_user_other_position;
            TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_main_item_user_other_position, constraintLayoutInflate);
            if (textViewIcdkqoxt != null) {
                i2 = R.id.tv_main_item_user_other_title;
                MarqueeTextView marqueeTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_main_item_user_other_title, constraintLayoutInflate);
                if (marqueeTextViewIcdkqoxt != null) {
                    i2 = R.id.view_main_item_user_other;
                    View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.view_main_item_user_other, constraintLayoutInflate);
                    if (viewIcdkqoxt != null) {
                        return new anwgbxtu(constraintLayoutInflate, textViewIcdkqoxt, marqueeTextViewIcdkqoxt, viewIcdkqoxt);
                    }
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i2)));
        }

        public final void vrmdykex(ivykpsjb.cmnpsoju cmnpsojuVar, Object obj) {
            UserInfoOtherEnum userInfoOtherEnumCmnpsoju;
            ViewBindingHolder helper = (ViewBindingHolder) cmnpsojuVar;
            vmkneqpo vmkneqpoVar = (vmkneqpo) obj;
            cdhnwfbx.adhwqgfj(helper, "helper");
            anwgbxtu anwgbxtuVar = (anwgbxtu) helper.ivramyku;
            anwgbxtuVar.ameqpsol.setTextColor(this.iramdesf);
            anwgbxtuVar.ameqpsol.setText((vmkneqpoVar == null || (userInfoOtherEnumCmnpsoju = vmkneqpoVar.cmnpsoju()) == null) ? 0 : userInfoOtherEnumCmnpsoju.rayksgxt);
            anwgbxtuVar.cmnpsoju.setText(vmkneqpoVar != null ? vmkneqpoVar.vmkneqpo() : null);
            hnqsgjbt.adhwqgfj(anwgbxtuVar.rayksgxt, helper.getLayoutPosition() != 4);
        }
    }

    public enum UserInfoOtherEnum {
        FRIENDS(R.string.text_Friends),
        FOLLOWING(R.string.text_Followings),
        FOLLOWERS(R.string.text_Followers),
        RECEIVED(R.string.text_received),
        SENT(R.string.text_sent);

        public final int rayksgxt;

        UserInfoOtherEnum(int i) {
            this.rayksgxt = i;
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

    public static final class vmkneqpo {

        @SerializedName("number")
        private String number;

        @SerializedName("userInfoOtherEnum")
        private final UserInfoOtherEnum userInfoOtherEnum;

        public vmkneqpo(UserInfoOtherEnum userInfoOtherEnum, String str) {
            cdhnwfbx.adhwqgfj(userInfoOtherEnum, "userInfoOtherEnum");
            this.userInfoOtherEnum = userInfoOtherEnum;
            this.number = str;
        }

        public final void ameqpsol(String str) {
            this.number = str;
        }

        public final UserInfoOtherEnum cmnpsoju() {
            return this.userInfoOtherEnum;
        }

        public final String vmkneqpo() {
            return this.number;
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.module_main_fragment_user_info_other, (ViewGroup) null, false);
        RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_user_info_other, constraintLayoutInflate);
        if (recyclerViewIcdkqoxt != null) {
            return new irayejlu(constraintLayoutInflate, recyclerViewIcdkqoxt);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(R.id.rv_user_info_other)));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
        ViewModelLazy viewModelLazy = this.ikhwpfjl;
        ((UserInfoViewModel) viewModelLazy.getValue()).ivramyku.adhwqgfj(this, new cmnpsoju(new rmykpgbt<vyksgjbu.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.otherUserInfo.UserInfoOtherFragment$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(vyksgjbu.cmnpsoju cmnpsojuVar) {
                UserInfoOtherFragment.UserInfoOtherAdapter userInfoOtherAdapter = this.rayksgxt.vrmdykex;
                userInfoOtherAdapter.iramdesf = cmnpsojuVar.vmkneqpo;
                userInfoOtherAdapter.notifyDataSetChanged();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((UserInfoViewModel) viewModelLazy.getValue()).adhwqgfj.adhwqgfj(this, new cmnpsoju(new rmykpgbt<ivhgbltu, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.otherUserInfo.UserInfoOtherFragment$initData$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(ivhgbltu ivhgbltuVar) {
                vrmdykex vrmdykexVarVmkneqpo;
                vrmdykex vrmdykexVarVmkneqpo2;
                vrmdykex vrmdykexVarVmkneqpo3;
                vrmdykex vrmdykexVarVmkneqpo4;
                vrmdykex vrmdykexVarVmkneqpo5;
                ivhgbltu ivhgbltuVar2 = ivhgbltuVar;
                UserInfoOtherFragment userInfoOtherFragment = this.rayksgxt;
                List<UserInfoOtherFragment.vmkneqpo> list = userInfoOtherFragment.irdyhqob;
                String strIvramyku = null;
                ((UserInfoOtherFragment.vmkneqpo) list.get(0)).ameqpsol((ivhgbltuVar2 == null || (vrmdykexVarVmkneqpo5 = ivhgbltuVar2.vmkneqpo()) == null) ? null : vrmdykexVarVmkneqpo5.ameqpsol());
                ((UserInfoOtherFragment.vmkneqpo) list.get(1)).ameqpsol((ivhgbltuVar2 == null || (vrmdykexVarVmkneqpo4 = ivhgbltuVar2.vmkneqpo()) == null) ? null : vrmdykexVarVmkneqpo4.cmnpsoju());
                ((UserInfoOtherFragment.vmkneqpo) list.get(2)).ameqpsol((ivhgbltuVar2 == null || (vrmdykexVarVmkneqpo3 = ivhgbltuVar2.vmkneqpo()) == null) ? null : vrmdykexVarVmkneqpo3.vmkneqpo());
                ((UserInfoOtherFragment.vmkneqpo) list.get(3)).ameqpsol((ivhgbltuVar2 == null || (vrmdykexVarVmkneqpo2 = ivhgbltuVar2.vmkneqpo()) == null) ? null : vrmdykexVarVmkneqpo2.rayksgxt());
                UserInfoOtherFragment.vmkneqpo vmkneqpoVar = (UserInfoOtherFragment.vmkneqpo) list.get(4);
                if (ivhgbltuVar2 != null && (vrmdykexVarVmkneqpo = ivhgbltuVar2.vmkneqpo()) != null) {
                    strIvramyku = vrmdykexVarVmkneqpo.ivramyku();
                }
                vmkneqpoVar.ameqpsol(strIvramyku);
                userInfoOtherFragment.vrmdykex.vmnepjlt(list);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        irayejlu irayejluVarVrahqpbl = vrahqpbl();
        irayejluVarVrahqpbl.cmnpsoju.setLayoutManager(new GridLayoutManager(requireContext(), 5));
        RecyclerView recyclerView = vrahqpbl().cmnpsoju;
        UserInfoOtherAdapter userInfoOtherAdapter = this.vrmdykex;
        recyclerView.setAdapter(userInfoOtherAdapter);
        userInfoOtherAdapter.vmnepjlt(this.irdyhqob);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
    }
}