package com.voiceroom.ui.activity;

import com.bufallobill.pikatburungributmerdu.R;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.adapter.BaseBindingAdapter;
import com.example.common.adapter.ViewBindingHolder;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.hnqsgjbt;
import com.example.common.utils.iramdesf;
import com.example.common.widget.MarqueeTextView;
import com.gyf.immersionbar.BarHide;
import com.net.retrofit.bean.MicModeWithGroupBean;
import com.ss.bytertc.engine.type.UserMessageSendResult;
import com.voiceroom.base.BaseActivity;
import com.voiceroom.ui.viewmodel.RoomModeSetViewModel;
import com.voiceroom.widgets.CustomRadiusFrameLayout;
import eightbitlab.com.blurview.BlurView;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.EmptyList;
import rykwsojt.icdysgbt;
import rykwsojt.iykwgfbx;

public final class RoomModeSetActivity extends BaseActivity<iykwgfbx> {
    public static final /* synthetic */ int rmykpgbt = 0;
    public String cmdkheqj;
    public final MicModeAdapter irdyhqob = new MicModeAdapter();
    public MicModeWithGroupBean.MicMode rmdnweqx;
    public final ViewModelLazy vrmdykex;

    public final class MicModeAdapter extends BaseBindingAdapter<MicModeWithGroupBean.MicMode, icdysgbt> {
        public final int iramdesf = (com.example.common.utils.ikhwpfjl.ameqpsol() - com.example.common.utils.ikhwpfjl.vmkneqpo(28.0f)) / 3;

        public MicModeAdapter() {
        }

        public final icdyhqxu.vmkneqpo imykhjxu(ViewGroup viewGroup, int i, LayoutInflater layoutInflater) throws NullPointerException {
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
            ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_item_room_mic_mode, viewGroup, false);
            int i2 = R.id.iv_fg;
            ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_fg, constraintLayoutInflate);
            if (imageViewIcdkqoxt != null) {
                i2 = R.id.iv_preview_mode;
                ImageView imageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_preview_mode, constraintLayoutInflate);
                if (imageViewIcdkqoxt2 != null) {
                    i2 = R.id.iv_select_icon;
                    ImageView imageViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_select_icon, constraintLayoutInflate);
                    if (imageViewIcdkqoxt3 != null) {
                        i2 = R.id.tv_mic_num;
                        TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_mic_num, constraintLayoutInflate);
                        if (textViewIcdkqoxt != null) {
                            i2 = R.id.tv_mode_name;
                            MarqueeTextView marqueeTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_mode_name, constraintLayoutInflate);
                            if (marqueeTextViewIcdkqoxt != null) {
                                ConstraintLayout constraintLayout = constraintLayoutInflate;
                                icdysgbt icdysgbtVar = new icdysgbt(constraintLayout, imageViewIcdkqoxt, imageViewIcdkqoxt2, imageViewIcdkqoxt3, textViewIcdkqoxt, marqueeTextViewIcdkqoxt);
                                constraintLayout.getLayoutParams().width = this.iramdesf;
                                return icdysgbtVar;
                            }
                        }
                    }
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i2)));
        }

        public final void vrmdykex(ivykpsjb.cmnpsoju cmnpsojuVar, Object obj) {
            ViewBindingHolder helper = (ViewBindingHolder) cmnpsojuVar;
            MicModeWithGroupBean.MicMode micMode = (MicModeWithGroupBean.MicMode) obj;
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(helper, "helper");
            icdysgbt icdysgbtVar = (icdysgbt) helper.ivramyku;
            RoomModeSetActivity roomModeSetActivity = RoomModeSetActivity.this;
            boolean zVmkneqpo = kotlin.jvm.internal.cdhnwfbx.vmkneqpo(roomModeSetActivity.rmdnweqx, micMode);
            icdysgbtVar.cmnpsoju.setSelected(zVmkneqpo);
            hnqsgjbt.adhwqgfj(icdysgbtVar.rayksgxt, icdysgbtVar.cmnpsoju.isSelected());
            com.example.common.utils.myweqsfj.vrdkhpbx(icdysgbtVar.ameqpsol, micMode != null ? micMode.ivramyku() : null, 8.0f, iramdesf.vmkneqpo(UserMessageSendResult.USER_MESSAGE_SEND_RESULT_EMPTY_USER), iramdesf.vmkneqpo(151), 48);
            String strCmnpsoju = micMode != null ? micMode.cmnpsoju() : null;
            MarqueeTextView marqueeTextView = icdysgbtVar.adhwqgfj;
            marqueeTextView.setText(strCmnpsoju);
            icdysgbtVar.ivramyku.setText(String.format(StringExtKt.rayksgxt(R.string.voiceroom_mic_mode_num), Arrays.copyOf(new Object[]{micMode != null ? micMode.ameqpsol() : null}, 1)));
            marqueeTextView.setTextColor(com.voiceroom.utils.vmkneqpo.vmkneqpo(zVmkneqpo ? R.color.color_white : R.color.voiceroom_color_7e7e7e, roomModeSetActivity));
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

    public RoomModeSetActivity() {
        final irckwqgf.vmkneqpo vmkneqpoVar = null;
        this.vrmdykex = new ViewModelLazy(kotlin.jvm.internal.ircmdwst.vmkneqpo(RoomModeSetViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.activity.RoomModeSetActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.activity.RoomModeSetActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.voiceroom.ui.activity.RoomModeSetActivity$special$$inlined$viewModels$default$3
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
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void iamhqsgx() throws IllegalStateException {
        rdywejbl.adhwqgfj adhwqgfjVarRachnptu = rdywejbl.adhwqgfj.rachnptu(this);
        kotlin.jvm.internal.cdhnwfbx.cmnpsoju(adhwqgfjVarRachnptu, "this");
        adhwqgfjVarRachnptu.ameqpsol(false);
        adhwqgfjVarRachnptu.vryhnwqf(false);
        adhwqgfjVarRachnptu.rmdnweqx(true);
        adhwqgfjVarRachnptu.ikhwpfjl(BarHide.ikhwpfjl);
        adhwqgfjVarRachnptu.cmdkheqj(R.color.color_black);
        adhwqgfjVarRachnptu.vrmdykex();
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void idywqpfx() {
        ((RoomModeSetViewModel) this.vrmdykex.getValue()).rayksgxt();
    }

    @Override // com.voiceroom.base.BaseActivity
    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_activity_room_mode_set, (ViewGroup) null, false);
        int i = R.id.blur_view;
        BlurView blurViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.blur_view, constraintLayoutInflate);
        if (blurViewIcdkqoxt != null) {
            i = R.id.crf_bg;
            CustomRadiusFrameLayout customRadiusFrameLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.crf_bg, constraintLayoutInflate);
            if (customRadiusFrameLayoutIcdkqoxt != null) {
                i = R.id.fl_bg;
                FrameLayout frameLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.fl_bg, constraintLayoutInflate);
                if (frameLayoutIcdkqoxt != null) {
                    i = R.id.iv_big_preview;
                    ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_big_preview, constraintLayoutInflate);
                    if (imageViewIcdkqoxt != null) {
                        i = R.id.ll_select_mode;
                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ll_select_mode, constraintLayoutInflate) != null) {
                            i = R.id.rdg_mic_type;
                            RadioGroup radioGroupIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rdg_mic_type, constraintLayoutInflate);
                            if (radioGroupIcdkqoxt != null) {
                                i = R.id.rv_mic_mode;
                                RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_mic_mode, constraintLayoutInflate);
                                if (recyclerViewIcdkqoxt != null) {
                                    i = R.id.tv_cancel;
                                    TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_cancel, constraintLayoutInflate);
                                    if (textViewIcdkqoxt != null) {
                                        i = R.id.tv_title;
                                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_title, constraintLayoutInflate) != null) {
                                            i = R.id.tv_use;
                                            TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_use, constraintLayoutInflate);
                                            if (textViewIcdkqoxt2 != null) {
                                                return new iykwgfbx(constraintLayoutInflate, blurViewIcdkqoxt, customRadiusFrameLayoutIcdkqoxt, frameLayoutIcdkqoxt, imageViewIcdkqoxt, radioGroupIcdkqoxt, recyclerViewIcdkqoxt, textViewIcdkqoxt, textViewIcdkqoxt2);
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

    @Override // com.voiceroom.base.BaseActivity
    public final void rkepsjbu() {
        adynwesg().ameqpsol.setWillNotDraw(false);
        BlurView blurView = adynwesg().cmnpsoju;
        FrameLayout frameLayout = adynwesg().rayksgxt;
        Drawable background = frameLayout.getBackground();
        if (Build.VERSION.SDK_INT >= 31) {
            aywqojlx.ivramyku ivramykuVarAmeqpsol = blurView.ameqpsol(frameLayout, new aywqojlx.ikhwpfjl());
            ivramykuVarAmeqpsol.rmykpgbt = background;
            ivramykuVarAmeqpsol.vmkneqpo = 20.0f;
        } else {
            adkhejbu.vmkneqpo.rayksgxt.getClass();
            aywqojlx.ivramyku ivramykuVarAmeqpsol2 = blurView.ameqpsol(frameLayout, new aywqojlx.vrmdykex(adkhejbu.vmkneqpo.vmkneqpo.vmkneqpo()));
            ivramykuVarAmeqpsol2.rmykpgbt = background;
            ivramykuVarAmeqpsol2.vmkneqpo = 20.0f;
        }
        iykwgfbx iykwgfbxVarAdynwesg = adynwesg();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this, 0, false);
        RecyclerView recyclerView = iykwgfbxVarAdynwesg.ikhwpfjl;
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setAdapter(this.irdyhqob);
        this.cmdkheqj = getIntent().getStringExtra("micMode");
        ((RoomModeSetViewModel) this.vrmdykex.getValue()).ivramyku.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<List<? extends MicModeWithGroupBean>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.RoomModeSetActivity$initView$2
            {
                super(1);
            }

            /* JADX WARN: Code duplicated, block: B:49:0x013e  */
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends MicModeWithGroupBean> list) {
                Object next;
                List listVmkneqpo;
                MicModeWithGroupBean.MicMode micMode;
                Object next2;
                List<? extends MicModeWithGroupBean> it = list;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(it, "it");
                int i = RoomModeSetActivity.rmykpgbt;
                final RoomModeSetActivity roomModeSetActivity = this.rayksgxt;
                roomModeSetActivity.adynwesg().adhwqgfj.removeAllViews();
                final LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                Iterable<MicModeWithGroupBean> iterable = (Iterable) it;
                Iterator it2 = iterable.iterator();
                while (true) {
                    String str = "";
                    if (!it2.hasNext()) {
                        break;
                    }
                    MicModeWithGroupBean micModeWithGroupBean = (MicModeWithGroupBean) it2.next();
                    int iGenerateViewId = View.generateViewId();
                    Integer numValueOf = Integer.valueOf(iGenerateViewId);
                    Object objVmkneqpo = micModeWithGroupBean.vmkneqpo();
                    if (objVmkneqpo == null) {
                        objVmkneqpo = EmptyList.rayksgxt;
                    }
                    linkedHashMap.put(numValueOf, objVmkneqpo);
                    String strCmnpsoju = micModeWithGroupBean.cmnpsoju();
                    if (strCmnpsoju != null) {
                        str = strCmnpsoju;
                    }
                    linkedHashMap2.put(str, Integer.valueOf(iGenerateViewId));
                    RadioButton radioButton = new RadioButton(roomModeSetActivity);
                    radioButton.setLayoutParams(new RadioGroup.LayoutParams(com.example.common.utils.ikhwpfjl.vmkneqpo(90.0f), com.example.common.utils.ikhwpfjl.vmkneqpo(33.0f)));
                    radioButton.setBackgroundResource(R.drawable.voiceroom_selector_mic_type_group);
                    radioButton.setButtonDrawable(0);
                    radioButton.setGravity(17);
                    radioButton.setText(micModeWithGroupBean.ameqpsol());
                    radioButton.setTextColor(radioButton.getResources().getColorStateList(R.color.voiceroom_mic_type_group));
                    radioButton.setId(iGenerateViewId);
                    roomModeSetActivity.adynwesg().adhwqgfj.addView(radioButton);
                }
                roomModeSetActivity.adynwesg().adhwqgfj.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: com.voiceroom.ui.activity.vrdkhpbx
                    public final void onCheckedChanged(RadioGroup group, int i2) {
                        int i3 = RoomModeSetActivity.rmykpgbt;
                        RoomModeSetActivity this$0 = roomModeSetActivity;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        LinkedHashMap linkedHashMap3 = linkedHashMap;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(group, "group");
                        List list2 = (List) linkedHashMap3.get(Integer.valueOf(i2));
                        if (list2 == null) {
                            list2 = EmptyList.rayksgxt;
                        }
                        this$0.irdyhqob.vmnepjlt(list2);
                    }
                });
                String strCmnpsoju2 = null;
                for (MicModeWithGroupBean micModeWithGroupBean2 : iterable) {
                    Iterable iterableVmkneqpo = micModeWithGroupBean2.vmkneqpo();
                    if (iterableVmkneqpo != null) {
                        Iterator it3 = iterableVmkneqpo.iterator();
                        do {
                            if (!it3.hasNext()) {
                                next2 = null;
                                break;
                            }
                            next2 = it3.next();
                        } while (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo(((MicModeWithGroupBean.MicMode) next2).vmkneqpo(), roomModeSetActivity.cmdkheqj));
                        micMode = (MicModeWithGroupBean.MicMode) next2;
                    } else {
                        micMode = null;
                    }
                    if (micMode != null) {
                        roomModeSetActivity.rmdnweqx = micMode;
                        strCmnpsoju2 = micModeWithGroupBean2.cmnpsoju();
                        if (strCmnpsoju2 == null) {
                            strCmnpsoju2 = "";
                        }
                    }
                }
                if (roomModeSetActivity.rmdnweqx == null) {
                    MicModeWithGroupBean micModeWithGroupBean3 = (MicModeWithGroupBean) kotlin.collections.neqsfblt.rmkwqpsb(it);
                    roomModeSetActivity.rmdnweqx = (micModeWithGroupBean3 == null || (listVmkneqpo = micModeWithGroupBean3.vmkneqpo()) == null) ? null : (MicModeWithGroupBean.MicMode) kotlin.collections.neqsfblt.rmkwqpsb(listVmkneqpo);
                    strCmnpsoju2 = micModeWithGroupBean3 != null ? micModeWithGroupBean3.cmnpsoju() : null;
                }
                Integer num = (Integer) linkedHashMap2.get(strCmnpsoju2);
                if (num == null) {
                    List listKeySet = linkedHashMap.keySet();
                    kotlin.jvm.internal.cdhnwfbx.adhwqgfj(listKeySet, "<this>");
                    if (listKeySet instanceof List) {
                        List list2 = listKeySet;
                        if (list2.isEmpty()) {
                            next = null;
                        } else {
                            next = list2.get(0);
                        }
                    } else {
                        Iterator it4 = listKeySet.iterator();
                        if (it4.hasNext()) {
                            next = it4.next();
                        } else {
                            next = null;
                        }
                    }
                    num = (Integer) next;
                }
                if (num != null) {
                    roomModeSetActivity.adynwesg().adhwqgfj.check(num.intValue());
                }
                ImageView imageView = roomModeSetActivity.adynwesg().ivramyku;
                MicModeWithGroupBean.MicMode micMode2 = roomModeSetActivity.rmdnweqx;
                com.example.common.utils.rcmdsgjl.ikhwpfjl(imageView, micMode2 != null ? micMode2.rayksgxt() : null, iramdesf.vmkneqpo(250), iramdesf.vmkneqpo(541), (Integer) null, (Integer) null, false, 3952);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void vrahqpbl() {
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(adynwesg().irdyhqob, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.RoomModeSetActivity$initListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                RoomModeSetActivity roomModeSetActivity = this.rayksgxt;
                MicModeWithGroupBean.MicMode micMode = roomModeSetActivity.rmdnweqx;
                if (micMode != null) {
                    Intent intent = new Intent();
                    intent.putExtra("roomMicMode", micMode);
                    kotlin.cdhnwfbx cdhnwfbxVar = kotlin.cdhnwfbx.vmkneqpo;
                    roomModeSetActivity.setResult(-1, intent);
                    roomModeSetActivity.finish();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(adynwesg().vrmdykex, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.RoomModeSetActivity$initListener$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                this.rayksgxt.finish();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        ((com.chad.library.adapter.base.vmkneqpo) this.irdyhqob).irdyhqob = new rayksgxt(this, 1);
    }
}