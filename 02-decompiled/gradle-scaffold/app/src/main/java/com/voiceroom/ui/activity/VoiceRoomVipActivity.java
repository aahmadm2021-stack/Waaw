package com.voiceroom.ui.activity;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayoutMediator;
import com.google.gson.annotations.SerializedName;
import com.voiceroom.base.BaseActivity;
import com.voiceroom.ui.viewmodel.VoiceRoomVipViewModel;
import com.voiceroom.widgets.CenteringTabLayout;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import rykwsojt.rhqgofbl;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomVipActivity extends BaseActivity<rhqgofbl> implements View.OnClickListener {
    public static final /* synthetic */ int rachnptu = 0;
    public final List<VipBeanItem> cdhnwfbx;
    public com.voiceroom.ui.adapter.ivramyku cmdkheqj;
    public com.example.common.basemvp.dialog.vrmdykex irdyhqob;
    public TabLayoutMediator rmdnweqx;
    public final ViewModelLazy vrmdykex;
    public final List<String> rmykpgbt = kotlin.collections.rachnptu.adhwqgfj("VIP1", "VIP2", "VIP3", "VIP4", "VIP5", "VIP6", "VIP7", "VIP8");
    public final List<String> ihpsofjb = kotlin.collections.rachnptu.adhwqgfj("#C3A255", "#6178C9", "#A554C2", "#DA4595", "#C35555", "#E84A9C", "#3688F1", "#FFC813");
    public final ArrayList<Integer> vrdkhpbx = kotlin.collections.rachnptu.ameqpsol(R.mipmap.ic_tab_title_bg_vip1, R.mipmap.ic_tab_title_bg_vip2, R.mipmap.ic_tab_title_bg_vip3, R.mipmap.ic_tab_title_bg_vip4, R.mipmap.ic_tab_title_bg_vip5, R.mipmap.ic_tab_title_bg_vip6, R.mipmap.ic_tab_title_bg_vip7, R.mipmap.ic_tab_title_bg_vip8);
    public final List<VipBean> vryhnwqf = kotlin.collections.rachnptu.adhwqgfj(new VipBean("#DAA85D", "#805DDADA", kotlin.collections.rachnptu.adhwqgfj("#D9A75C", "#FAD8A5", "#D9A75C"), R.mipmap.icon_vip1_title_res, R.mipmap.bg_vip1_top_bg_res, R.mipmap.icon_vip1_bottom_logo, "#1E170F", R.mipmap.bg_vip1_bottom), new VipBean("#2353FF", "#805D7CDA", kotlin.collections.rachnptu.adhwqgfj("#2051FF", "#90A7FC", "#2050FF"), R.mipmap.icon_vip2_title_res, R.mipmap.bg_vip2_top_bg_res, R.mipmap.icon_vip2_bottom_logo, "#0F121E", R.mipmap.bg_vip2_bottom), new VipBean("#C621FF", "#80DA5DB0", kotlin.collections.rachnptu.adhwqgfj("#C520FF", "#DF90FC", "#C420FF"), R.mipmap.icon_vip3_title_res, R.mipmap.bg_vip3_top_bg_res, R.mipmap.icon_vip3_bottom_logo, "#180F1E", R.mipmap.bg_vip3_bottom), new VipBean("#DA4595", "#80BB5DDA", kotlin.collections.rachnptu.adhwqgfj("#DA4595", "#FF7CC2", "#DA4595"), R.mipmap.icon_vip4_title_res, R.mipmap.bg_vip4_top_bg_res, R.mipmap.icon_vip4_bottom_logo, "#2F0023", R.mipmap.bg_vip4_bottom), new VipBean("#FF2132", "#80DA5D6A", kotlin.collections.rachnptu.adhwqgfj("#FF2031", "#FCA090", "#FF2031"), R.mipmap.icon_vip5_title_res, R.mipmap.bg_vip5_top_bg_res, R.mipmap.icon_vip5_bottom_logo, "#1E0F0F", R.mipmap.bg_vip5_bottom), new VipBean("#D54686", "#805DDADA", kotlin.collections.rachnptu.adhwqgfj("#E84A9C", "#FF7FCA", "#E84A9C"), R.mipmap.icon_vip6_title_res, R.mipmap.bg_vip6_top_bg_res, R.mipmap.icon_vip6_bottom_logo, "#330217", R.mipmap.bg_vip6_bottom), new VipBean("#3688F1", "#805DDADA", kotlin.collections.rachnptu.adhwqgfj("#3995FF", "#7ED0FF", "#3688F1"), R.mipmap.icon_vip7_title_res, R.mipmap.bg_vip7_top_bg_res, R.mipmap.icon_vip7_bottom_logo, "#0F171E", R.mipmap.bg_vip7_bottom), new VipBean("#FFC813", "#805DDADA", kotlin.collections.rachnptu.adhwqgfj("#EDBB09", "#FFEF92", "#EDBB09"), R.mipmap.icon_vip8_title_res, R.mipmap.bg_vip8_top_bg_res, R.mipmap.icon_vip8_bottom_logo, "#1E0F0F", R.mipmap.bg_vip8_bottom));

    public static final class VipBean implements Serializable {

        @SerializedName("vipBottomColor")
        private final String vipBottomColor;

        @SerializedName("vipBottomLogo")
        private final int vipBottomLogo;

        @SerializedName("vipBottomRes")
        private final int vipBottomRes;

        @SerializedName("vipColor")
        private final String vipColor;

        @SerializedName("vipTextColor")
        private final List<String> vipTextColor;

        @SerializedName("vipTimeColor")
        private final String vipTimeColor;

        @SerializedName("vipTitleRes")
        private final int vipTitleRes;

        @SerializedName("vipTopBgRes")
        private final int vipTopBgRes;

        public VipBean(String vipColor, String vipTimeColor, List<String> vipTextColor, int i, int i2, int i3, String vipBottomColor, int i4) {
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(vipColor, "vipColor");
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(vipTimeColor, "vipTimeColor");
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(vipTextColor, "vipTextColor");
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(vipBottomColor, "vipBottomColor");
            this.vipColor = vipColor;
            this.vipTimeColor = vipTimeColor;
            this.vipTextColor = vipTextColor;
            this.vipTitleRes = i;
            this.vipTopBgRes = i2;
            this.vipBottomLogo = i3;
            this.vipBottomColor = vipBottomColor;
            this.vipBottomRes = i4;
        }

        public final int adhwqgfj() {
            return this.vipTitleRes;
        }

        public final int ameqpsol() {
            return this.vipBottomRes;
        }

        public final int cmnpsoju() {
            return this.vipBottomLogo;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof VipBean)) {
                return false;
            }
            VipBean vipBean = (VipBean) obj;
            return kotlin.jvm.internal.cdhnwfbx.vmkneqpo(this.vipColor, vipBean.vipColor) && kotlin.jvm.internal.cdhnwfbx.vmkneqpo(this.vipTimeColor, vipBean.vipTimeColor) && kotlin.jvm.internal.cdhnwfbx.vmkneqpo(this.vipTextColor, vipBean.vipTextColor) && this.vipTitleRes == vipBean.vipTitleRes && this.vipTopBgRes == vipBean.vipTopBgRes && this.vipBottomLogo == vipBean.vipBottomLogo && kotlin.jvm.internal.cdhnwfbx.vmkneqpo(this.vipBottomColor, vipBean.vipBottomColor) && this.vipBottomRes == vipBean.vipBottomRes;
        }

        public final int hashCode() {
            return Integer.hashCode(this.vipBottomRes) + com.voiceroom.ui.dialog.cmnpsoju.ikhwpfjl(acdywgoj.rayksgxt.cmnpsoju(this.vipBottomLogo, acdywgoj.rayksgxt.cmnpsoju(this.vipTopBgRes, acdywgoj.rayksgxt.cmnpsoju(this.vipTitleRes, acdywgoj.rayksgxt.rayksgxt(this.vipTextColor, com.voiceroom.ui.dialog.cmnpsoju.ikhwpfjl(this.vipColor.hashCode() * 31, 31, this.vipTimeColor), 31), 31), 31), 31), 31, this.vipBottomColor);
        }

        public final int ikhwpfjl() {
            return this.vipTopBgRes;
        }

        public final List<String> ivramyku() {
            return this.vipTextColor;
        }

        public final String rayksgxt() {
            return this.vipColor;
        }

        public final String toString() {
            String str = this.vipColor;
            String str2 = this.vipTimeColor;
            List<String> list = this.vipTextColor;
            int i = this.vipTitleRes;
            int i2 = this.vipTopBgRes;
            int i3 = this.vipBottomLogo;
            String str3 = this.vipBottomColor;
            int i4 = this.vipBottomRes;
            StringBuilder sbVrdkhpbx = com.voiceroom.ui.dialog.cmnpsoju.vrdkhpbx("VipBean(vipColor=", str, ", vipTimeColor=", str2, ", vipTextColor=");
            sbVrdkhpbx.append(list);
            sbVrdkhpbx.append(", vipTitleRes=");
            sbVrdkhpbx.append(i);
            sbVrdkhpbx.append(", vipTopBgRes=");
            com.voiceroom.ui.dialog.cmnpsoju.vryhnwqf(sbVrdkhpbx, i2, ", vipBottomLogo=", i3, ", vipBottomColor=");
            sbVrdkhpbx.append(str3);
            sbVrdkhpbx.append(", vipBottomRes=");
            sbVrdkhpbx.append(i4);
            sbVrdkhpbx.append(")");
            return sbVrdkhpbx.toString();
        }

        public final String vmkneqpo() {
            return this.vipBottomColor;
        }
    }

    public static final class VipBeanItem implements Serializable {

        @SerializedName("itemBg")
        private final int itemBg;

        @SerializedName("itemColor")
        private final String itemColor;

        @SerializedName("itemResList")
        private final List<VipBeanItemBean> itemResList;

        public VipBeanItem(String itemColor, int i, List<VipBeanItemBean> itemResList) {
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(itemColor, "itemColor");
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(itemResList, "itemResList");
            this.itemColor = itemColor;
            this.itemBg = i;
            this.itemResList = itemResList;
        }

        public final List<VipBeanItemBean> ameqpsol() {
            return this.itemResList;
        }

        public final String cmnpsoju() {
            return this.itemColor;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof VipBeanItem)) {
                return false;
            }
            VipBeanItem vipBeanItem = (VipBeanItem) obj;
            return kotlin.jvm.internal.cdhnwfbx.vmkneqpo(this.itemColor, vipBeanItem.itemColor) && this.itemBg == vipBeanItem.itemBg && kotlin.jvm.internal.cdhnwfbx.vmkneqpo(this.itemResList, vipBeanItem.itemResList);
        }

        public final int hashCode() {
            return this.itemResList.hashCode() + acdywgoj.rayksgxt.cmnpsoju(this.itemBg, this.itemColor.hashCode() * 31, 31);
        }

        public final String toString() {
            String str = this.itemColor;
            int i = this.itemBg;
            List<VipBeanItemBean> list = this.itemResList;
            StringBuilder sbRmykpgbt = cmpsfbxt.vrmdykex.rmykpgbt(i, "VipBeanItem(itemColor=", str, ", itemBg=", ", itemResList=");
            sbRmykpgbt.append(list);
            sbRmykpgbt.append(")");
            return sbRmykpgbt.toString();
        }

        public final int vmkneqpo() {
            return this.itemBg;
        }
    }

    public static final class VipBeanItemBean implements Serializable {

        @SerializedName("itemRes")
        private final int itemRes;

        @SerializedName("itemTitle")
        private String itemTitle;

        @SerializedName("itemUrl")
        private String itemUrl;

        public VipBeanItemBean() {
            this(0, null, null, 7, null);
        }

        public final String ameqpsol() {
            return this.itemUrl;
        }

        public final String cmnpsoju() {
            return this.itemTitle;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof VipBeanItemBean)) {
                return false;
            }
            VipBeanItemBean vipBeanItemBean = (VipBeanItemBean) obj;
            return this.itemRes == vipBeanItemBean.itemRes && kotlin.jvm.internal.cdhnwfbx.vmkneqpo(this.itemUrl, vipBeanItemBean.itemUrl) && kotlin.jvm.internal.cdhnwfbx.vmkneqpo(this.itemTitle, vipBeanItemBean.itemTitle);
        }

        public final int hashCode() {
            return this.itemTitle.hashCode() + com.voiceroom.ui.dialog.cmnpsoju.ikhwpfjl(Integer.hashCode(this.itemRes) * 31, 31, this.itemUrl);
        }

        public final void ivramyku(String str) {
            this.itemUrl = str;
        }

        public final void rayksgxt(String str) {
            this.itemTitle = str;
        }

        public final String toString() {
            int i = this.itemRes;
            String str = this.itemUrl;
            String str2 = this.itemTitle;
            StringBuilder sb = new StringBuilder("VipBeanItemBean(itemRes=");
            sb.append(i);
            sb.append(", itemUrl=");
            sb.append(str);
            sb.append(", itemTitle=");
            return acdywgoj.rayksgxt.ircmdwst(sb, str2, ")");
        }

        public final int vmkneqpo() {
            return this.itemRes;
        }

        public VipBeanItemBean(int i, String itemUrl, String itemTitle) {
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(itemUrl, "itemUrl");
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(itemTitle, "itemTitle");
            this.itemRes = i;
            this.itemUrl = itemUrl;
            this.itemTitle = itemTitle;
        }

        public /* synthetic */ VipBeanItemBean(int i, String str, String str2, int i2, kotlin.jvm.internal.rmykpgbt rmykpgbtVar) {
            this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? "" : str2);
        }
    }

    public static final class vmkneqpo implements androidx.lifecycle.neqsfblt, kotlin.jvm.internal.ihpsofjb {
        public final /* synthetic */ irckwqgf.rmykpgbt vmkneqpo;

        public vmkneqpo(irckwqgf.rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof androidx.lifecycle.neqsfblt) || !(obj instanceof kotlin.jvm.internal.ihpsofjb)) {
                return false;
            }
            return kotlin.jvm.internal.cdhnwfbx.vmkneqpo(this.vmkneqpo, ((kotlin.jvm.internal.ihpsofjb) obj).vmkneqpo());
        }

        public final int hashCode() {
            return this.vmkneqpo.hashCode();
        }

        @Override // kotlin.jvm.internal.ihpsofjb
        public final kotlin.cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    public VoiceRoomVipActivity() {
        final irckwqgf.vmkneqpo vmkneqpoVar = null;
        this.vrmdykex = new ViewModelLazy(kotlin.jvm.internal.ircmdwst.vmkneqpo(VoiceRoomVipViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.activity.VoiceRoomVipActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.activity.VoiceRoomVipActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.voiceroom.ui.activity.VoiceRoomVipActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final ivdyfjbu.vmkneqpo invoke() {
                ivdyfjbu.vmkneqpo vmkneqpoVar2;
                irckwqgf.vmkneqpo vmkneqpoVar3 = vmkneqpoVar;
                return (vmkneqpoVar3 == null || (vmkneqpoVar2 = (ivdyfjbu.vmkneqpo) vmkneqpoVar3.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : vmkneqpoVar2;
            }
        });
        ArrayList arrayList = new ArrayList(6);
        for (int i = 0; i < 6; i++) {
            arrayList.add(new VipBeanItemBean(0, null, null, 7, null));
        }
        VipBeanItem vipBeanItem = new VipBeanItem("#71D6D6", R.mipmap.bg_vip1_item, arrayList);
        ArrayList arrayList2 = new ArrayList(6);
        for (int i2 = 0; i2 < 6; i2++) {
            arrayList2.add(new VipBeanItemBean(0, null, null, 7, null));
        }
        VipBeanItem vipBeanItem2 = new VipBeanItem("#718AD6", R.mipmap.bg_vip2_item, arrayList2);
        ArrayList arrayList3 = new ArrayList(6);
        for (int i3 = 0; i3 < 6; i3++) {
            arrayList3.add(new VipBeanItemBean(0, null, null, 7, null));
        }
        VipBeanItem vipBeanItem3 = new VipBeanItem("#D671B4", R.mipmap.bg_vip3_item, arrayList3);
        ArrayList arrayList4 = new ArrayList(6);
        for (int i4 = 0; i4 < 6; i4++) {
            arrayList4.add(new VipBeanItemBean(0, null, null, 7, null));
        }
        VipBeanItem vipBeanItem4 = new VipBeanItem("#BD71D6", R.mipmap.bg_vip4_item, arrayList4);
        ArrayList arrayList5 = new ArrayList(6);
        for (int i5 = 0; i5 < 6; i5++) {
            arrayList5.add(new VipBeanItemBean(0, null, null, 7, null));
        }
        VipBeanItem vipBeanItem5 = new VipBeanItem("#D6717B", R.mipmap.bg_vip5_item, arrayList5);
        ArrayList arrayList6 = new ArrayList(6);
        for (int i6 = 0; i6 < 6; i6++) {
            arrayList6.add(new VipBeanItemBean(0, null, null, 7, null));
        }
        VipBeanItem vipBeanItem6 = new VipBeanItem("#71D6D6", R.mipmap.bg_vip6_item, arrayList6);
        ArrayList arrayList7 = new ArrayList(6);
        for (int i7 = 0; i7 < 6; i7++) {
            arrayList7.add(new VipBeanItemBean(0, null, null, 7, null));
        }
        VipBeanItem vipBeanItem7 = new VipBeanItem("#71D6D6", R.mipmap.bg_vip7_item, arrayList7);
        ArrayList arrayList8 = new ArrayList(6);
        for (int i8 = 0; i8 < 6; i8++) {
            arrayList8.add(new VipBeanItemBean(0, null, null, 7, null));
        }
        this.cdhnwfbx = kotlin.collections.rachnptu.adhwqgfj(vipBeanItem, vipBeanItem2, vipBeanItem3, vipBeanItem4, vipBeanItem5, vipBeanItem6, vipBeanItem7, new VipBeanItem("#71D6D6", R.mipmap.bg_vip8_item, arrayList8));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void idywqpfx() {
        ((VoiceRoomVipViewModel) this.vrmdykex.getValue()).vrmdykex.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<Integer, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.VoiceRoomVipActivity$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Integer num) {
                Integer num2 = num;
                VoiceRoomVipActivity voiceRoomVipActivity = this.rayksgxt;
                voiceRoomVipActivity.rmykpgbt(false);
                if (num2 != null && num2.intValue() == 402) {
                    if (voiceRoomVipActivity.irdyhqob == null) {
                        com.example.common.basemvp.dialog.vrmdykex vrmdykexVar = new com.example.common.basemvp.dialog.vrmdykex(voiceRoomVipActivity, -1);
                        voiceRoomVipActivity.irdyhqob = vrmdykexVar;
                        vrmdykexVar.irdyhqob(voiceRoomVipActivity.getString(R.string.voiceroom_text_purchase_failed));
                        com.example.common.basemvp.dialog.vrmdykex vrmdykexVar2 = voiceRoomVipActivity.irdyhqob;
                        if (vrmdykexVar2 != null) {
                            vrmdykexVar2.adhwqgfj(voiceRoomVipActivity.getString(R.string.voiceroom_text_purchase_failed_tip));
                        }
                        com.example.common.basemvp.dialog.vrmdykex vrmdykexVar3 = voiceRoomVipActivity.irdyhqob;
                        if (vrmdykexVar3 != null) {
                            vrmdykexVar3.vrmdykex(voiceRoomVipActivity.getString(R.string.voiceroom_text_recharge));
                        }
                        com.example.common.basemvp.dialog.vrmdykex vrmdykexVar4 = voiceRoomVipActivity.irdyhqob;
                        if (vrmdykexVar4 != null) {
                            vrmdykexVar4.irdyhqob = new akwqpsfx();
                        }
                    }
                    com.example.common.basemvp.dialog.vrmdykex vrmdykexVar5 = voiceRoomVipActivity.irdyhqob;
                    if (vrmdykexVar5 != null) {
                        vrmdykexVar5.show();
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    public void onClick(View v) {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(v, "v");
        if (v.getId() == R.id.fl_voice_room_vip_back) {
            finish();
        }
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void onDestroy() {
        super.onDestroy();
        TabLayoutMediator tabLayoutMediator = this.rmdnweqx;
        if (tabLayoutMediator != null) {
            tabLayoutMediator.detach();
        }
        this.rmdnweqx = null;
        adynwesg().ivramyku.setAdapter((RecyclerView.Adapter) null);
        this.cmdkheqj = null;
        com.example.common.basemvp.dialog.vrmdykex vrmdykexVar = this.irdyhqob;
        if (vrmdykexVar != null) {
            vrmdykexVar.dismiss();
        }
        this.irdyhqob = null;
    }

    @Override // com.voiceroom.base.BaseActivity
    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_activity_vip, (ViewGroup) null, false);
        int i = R.id.fl_voice_room_vip_back;
        FrameLayout frameLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.fl_voice_room_vip_back, constraintLayoutInflate);
        if (frameLayoutIcdkqoxt != null) {
            i = R.id.img_voice_room_vip_describe;
            ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.img_voice_room_vip_describe, constraintLayoutInflate);
            if (imageViewIcdkqoxt != null) {
                i = R.id.mi_voice_room_vip;
                CenteringTabLayout centeringTabLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.mi_voice_room_vip, constraintLayoutInflate);
                if (centeringTabLayoutIcdkqoxt != null) {
                    i = R.id.vp_voice_room_vip;
                    ViewPager2 viewPager2Icdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.vp_voice_room_vip, constraintLayoutInflate);
                    if (viewPager2Icdkqoxt != null) {
                        return new rhqgofbl(constraintLayoutInflate, frameLayoutIcdkqoxt, imageViewIcdkqoxt, centeringTabLayoutIcdkqoxt, viewPager2Icdkqoxt);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void rkepsjbu() {
        this.cmdkheqj = new com.voiceroom.ui.adapter.ivramyku(this, this.rmykpgbt, this.vryhnwqf, this.cdhnwfbx);
        adynwesg().ivramyku.setAdapter(this.cmdkheqj);
        adynwesg().ivramyku.setOffscreenPageLimit(2);
        adynwesg().rayksgxt.setBackgroundResource(R.mipmap.ic_tab_title_bg_vip1);
        rhqgofbl rhqgofblVarAdynwesg = adynwesg();
        rhqgofbl rhqgofblVarAdynwesg2 = adynwesg();
        TabLayoutMediator tabLayoutMediator = new TabLayoutMediator(rhqgofblVarAdynwesg.rayksgxt, rhqgofblVarAdynwesg2.ivramyku, new rayksgxt(this, 4));
        this.rmdnweqx = tabLayoutMediator;
        tabLayoutMediator.attach();
        rhqgofbl rhqgofblVarAdynwesg3 = adynwesg();
        rhqgofblVarAdynwesg3.rayksgxt.addOnTabSelectedListener(new neqsfblt(this));
        rhqgofbl rhqgofblVarAdynwesg4 = adynwesg();
        rhqgofblVarAdynwesg4.rayksgxt.setOnTouchListener(new rweobxtu(0));
        ((VoiceRoomVipViewModel) this.vrmdykex.getValue()).adhwqgfj();
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void vrahqpbl() {
        adynwesg().cmnpsoju.setOnClickListener(this);
        rhqgofbl rhqgofblVarAdynwesg = adynwesg();
        rhqgofblVarAdynwesg.ameqpsol.setOnClickListener(new com.showroom.ui.fragment.vmkneqpo(2));
    }
}