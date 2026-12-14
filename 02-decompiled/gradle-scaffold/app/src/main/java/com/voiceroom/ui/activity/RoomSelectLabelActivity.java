package com.voiceroom.ui.activity;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.adapter.BaseBindingAdapter;
import com.example.common.adapter.ViewBindingHolder;
import com.example.common.utils.hnqsgjbt;
import com.net.retrofit.bean.VoiceRoomCreateTag;
import com.voiceroom.base.BaseActivity;
import com.voiceroom.ui.viewmodel.VoiceRoomSelectLabelViewModel;
import java.util.List;
import rykwsojt.anwgbxtu;
import rykwsojt.rcmwqgoj;

public final class RoomSelectLabelActivity extends BaseActivity<anwgbxtu> {
    public static final /* synthetic */ int rmdnweqx = 0;
    public String cmdkheqj;
    public final LabelListAdapter irdyhqob = new LabelListAdapter();
    public final ViewModelLazy vrmdykex;

    public final class LabelListAdapter extends BaseBindingAdapter<VoiceRoomCreateTag, rcmwqgoj> {
        public LabelListAdapter() {
        }

        public final icdyhqxu.vmkneqpo imykhjxu(ViewGroup viewGroup, int i, LayoutInflater layoutInflater) {
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
            return rcmwqgoj.vmkneqpo(layoutInflater, viewGroup);
        }

        public final void vrmdykex(ivykpsjb.cmnpsoju cmnpsojuVar, Object obj) {
            ViewBindingHolder helper = (ViewBindingHolder) cmnpsojuVar;
            VoiceRoomCreateTag voiceRoomCreateTag = (VoiceRoomCreateTag) obj;
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(helper, "helper");
            boolean zVmkneqpo = kotlin.jvm.internal.cdhnwfbx.vmkneqpo(RoomSelectLabelActivity.this.cmdkheqj, voiceRoomCreateTag != null ? voiceRoomCreateTag.getId() : null);
            rcmwqgoj rcmwqgojVar = (rcmwqgoj) helper.ivramyku;
            rcmwqgojVar.vmkneqpo.setSelected(zVmkneqpo);
            ImageView imageView = rcmwqgojVar.cmnpsoju;
            kotlin.jvm.internal.cdhnwfbx.ivramyku(imageView, "helper.binding.ivSelectStatus");
            hnqsgjbt.adhwqgfj(imageView, zVmkneqpo);
            rcmwqgojVar.ameqpsol.setText(voiceRoomCreateTag != null ? voiceRoomCreateTag.vmkneqpo() : null);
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

    public RoomSelectLabelActivity() {
        final irckwqgf.vmkneqpo vmkneqpoVar = null;
        this.vrmdykex = new ViewModelLazy(kotlin.jvm.internal.ircmdwst.vmkneqpo(VoiceRoomSelectLabelViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.activity.RoomSelectLabelActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.activity.RoomSelectLabelActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.voiceroom.ui.activity.RoomSelectLabelActivity$special$$inlined$viewModels$default$3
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
    public final void idywqpfx() {
        this.cmdkheqj = getIntent().getStringExtra("selectLabelId");
        ((VoiceRoomSelectLabelViewModel) this.vrmdykex.getValue()).ivramyku();
    }

    @Override // com.voiceroom.base.BaseActivity
    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_activity_room_select_label, (ViewGroup) null, false);
        int i = R.id.rv_label_list;
        RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_label_list, constraintLayoutInflate);
        if (recyclerViewIcdkqoxt != null) {
            i = R.id.title_bar;
            ConstraintLayout constraintLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.title_bar, constraintLayoutInflate);
            if (constraintLayoutIcdkqoxt != null) {
                int i2 = R.id.iv_back;
                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_back, constraintLayoutIcdkqoxt) != null) {
                    i2 = R.id.tv_title;
                    TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_title, constraintLayoutIcdkqoxt);
                    if (textViewIcdkqoxt != null) {
                        return new anwgbxtu(new akeqsjxt.rayksgxt(constraintLayoutIcdkqoxt, textViewIcdkqoxt, 0), constraintLayoutInflate, recyclerViewIcdkqoxt);
                    }
                }
                throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutIcdkqoxt.getResources().getResourceName(i2)));
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void rkepsjbu() {
        adynwesg().ameqpsol.ameqpsol.setText(R.string.voiceroom_text_voice_label);
        anwgbxtu anwgbxtuVarAdynwesg = adynwesg();
        anwgbxtuVarAdynwesg.cmnpsoju.setLayoutManager(new LinearLayoutManager(this));
        adynwesg().cmnpsoju.setAdapter(this.irdyhqob);
        ((VoiceRoomSelectLabelViewModel) this.vrmdykex.getValue()).ivramyku.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<List<? extends VoiceRoomCreateTag>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.RoomSelectLabelActivity$initView$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends VoiceRoomCreateTag> list) {
                this.rayksgxt.irdyhqob.vmnepjlt(list);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void vrahqpbl() {
        ((com.chad.library.adapter.base.vmkneqpo) this.irdyhqob).irdyhqob = new rayksgxt(this, 2);
    }
}