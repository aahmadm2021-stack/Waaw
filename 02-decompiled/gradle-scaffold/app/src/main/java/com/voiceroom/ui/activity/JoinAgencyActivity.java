package com.voiceroom.ui.activity;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.iramdesf;
import com.example.common.widget.MarqueeTextView;
import com.net.retrofit.bean.ApplyAgencyListBean;
import com.voiceroom.base.BaseActivity;
import com.voiceroom.ui.viewmodel.JoinAgencyViewModel;
import com.voiceroom.ui.viewmodel.agency.AgencyMemberInviteViewModel;
import dykhpgtu.vdwqojbx;
import kotlin.jvm.internal.Lambda;
import rykwsojt.hnqsgjbt;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Agency / Agent / Celebrity Role
 * Detected Roles: Agency / Agent / Celebrity / Official
 * Domain Role Signals: voiceroom
 */

public final class JoinAgencyActivity extends BaseActivity<hnqsgjbt> implements View.OnClickListener {
    public static final /* synthetic */ int rmdnweqx = 0;
    public ApplyAgencyListBean cmdkheqj;
    public final ViewModelLazy irdyhqob;
    public final ViewModelLazy vrmdykex;

    public static final class cmnpsoju implements androidx.lifecycle.neqsfblt, kotlin.jvm.internal.ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public cmnpsoju(irckwqgf.rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = (Lambda) rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof androidx.lifecycle.neqsfblt) || !(obj instanceof kotlin.jvm.internal.ihpsofjb)) {
                return false;
            }
            return this.vmkneqpo.equals(((kotlin.jvm.internal.ihpsofjb) obj).vmkneqpo());
        }

        public final int hashCode() {
            return this.vmkneqpo.hashCode();
        }

        @Override // kotlin.jvm.internal.ihpsofjb
        public final kotlin.cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    public static final class vmkneqpo implements com.example.common.basemvp.dialog.vrmdykex.vmkneqpo {
        public vmkneqpo() {
        }

        public final void vmkneqpo(boolean z) {
            JoinAgencyActivity joinAgencyActivity;
            ApplyAgencyListBean applyAgencyListBean;
            String strCmnpsoju;
            if (!z || (applyAgencyListBean = (joinAgencyActivity = JoinAgencyActivity.this).cmdkheqj) == null || (strCmnpsoju = applyAgencyListBean.cmnpsoju()) == null) {
                return;
            }
            ((AgencyMemberInviteViewModel) joinAgencyActivity.irdyhqob.getValue()).ikhwpfjl(strCmnpsoju);
        }
    }

    public JoinAgencyActivity() {
        final irckwqgf.vmkneqpo vmkneqpoVar = null;
        this.vrmdykex = new ViewModelLazy(kotlin.jvm.internal.ircmdwst.vmkneqpo(JoinAgencyViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.activity.JoinAgencyActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.activity.JoinAgencyActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.voiceroom.ui.activity.JoinAgencyActivity$special$$inlined$viewModels$default$3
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
        this.irdyhqob = new ViewModelLazy(kotlin.jvm.internal.ircmdwst.vmkneqpo(AgencyMemberInviteViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.activity.JoinAgencyActivity$special$$inlined$viewModels$default$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.activity.JoinAgencyActivity$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.voiceroom.ui.activity.JoinAgencyActivity$special$$inlined$viewModels$default$6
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
        ImageView imageView = adynwesg().cmnpsoju;
        ApplyAgencyListBean applyAgencyListBean = this.cmdkheqj;
        String strVmkneqpo = applyAgencyListBean != null ? applyAgencyListBean.vmkneqpo() : null;
        float f = 109;
        com.example.common.utils.myweqsfj.vrdkhpbx(imageView, strVmkneqpo, 14.0f, iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f), 48);
        hnqsgjbt hnqsgjbtVarAdynwesg = adynwesg();
        ApplyAgencyListBean applyAgencyListBean2 = this.cmdkheqj;
        hnqsgjbtVarAdynwesg.ivramyku.setText(applyAgencyListBean2 != null ? applyAgencyListBean2.getName() : null);
        hnqsgjbt hnqsgjbtVarAdynwesg2 = adynwesg();
        ApplyAgencyListBean applyAgencyListBean3 = this.cmdkheqj;
        hnqsgjbtVarAdynwesg2.adhwqgfj.setText(applyAgencyListBean3 != null ? applyAgencyListBean3.rayksgxt() : null);
        ViewModelLazy viewModelLazy = this.vrmdykex;
        final int i = 0;
        ((JoinAgencyViewModel) viewModelLazy.getValue()).ivramyku.adhwqgfj(this, new androidx.lifecycle.neqsfblt(this) { // from class: com.voiceroom.ui.activity.rmykpgbt
            public final /* synthetic */ JoinAgencyActivity cmnpsoju;

            {
                this.cmnpsoju = this;
            }

            public final void cmnpsoju(Object obj) {
                String id;
                JoinAgencyActivity this$0 = this.cmnpsoju;
                switch (i) {
                    case 0:
                        int i2 = JoinAgencyActivity.rmdnweqx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        ApplyAgencyListBean applyAgencyListBean4 = this$0.cmdkheqj;
                        if (applyAgencyListBean4 != null && (id = applyAgencyListBean4.getId()) != null) {
                            cmpsfbxt.vrmdykex.vryhnwqf("/module_voiceroom/activity/agency_sign_ceremony", "guildId", id, "inviteId", (String) null);
                            break;
                        }
                        break;
                    default:
                        int i3 = JoinAgencyActivity.rmdnweqx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        mdhnqpfx.ikhwpfjl.cmnpsoju(this$0.getString(R.string.text_success));
                        this$0.finish();
                        break;
                }
            }
        });
        ((JoinAgencyViewModel) viewModelLazy.getValue()).adhwqgfj.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<rcmqpgjt.imynwpfb, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.JoinAgencyActivity$initData$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(rcmqpgjt.imynwpfb imynwpfbVar) {
                rcmqpgjt.imynwpfb imynwpfbVar2 = imynwpfbVar;
                com.example.common.basemvp.dialog.vrmdykex vrmdykexVar = new com.example.common.basemvp.dialog.vrmdykex(this.rayksgxt, 1);
                vrmdykexVar.adhwqgfj(imynwpfbVar2 != null ? imynwpfbVar2.cmnpsoju() : null);
                vrmdykexVar.vrmdykex(StringExtKt.rayksgxt(R.string.text_ok));
                vrmdykexVar.show();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ViewModelLazy viewModelLazy2 = this.irdyhqob;
        ((AgencyMemberInviteViewModel) viewModelLazy2.getValue()).cmdkheqj.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<rcmqpgjt.imynwpfb, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.JoinAgencyActivity$initData$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(rcmqpgjt.imynwpfb imynwpfbVar) {
                rcmqpgjt.imynwpfb imynwpfbVar2 = imynwpfbVar;
                com.example.common.basemvp.dialog.vrmdykex vrmdykexVar = new com.example.common.basemvp.dialog.vrmdykex(this.rayksgxt, 1);
                vrmdykexVar.adhwqgfj(imynwpfbVar2 != null ? imynwpfbVar2.cmnpsoju() : null);
                vrmdykexVar.vrmdykex(StringExtKt.rayksgxt(R.string.text_ok));
                vrmdykexVar.show();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        final int i2 = 1;
        ((AgencyMemberInviteViewModel) viewModelLazy2.getValue()).irdyhqob.adhwqgfj(this, new androidx.lifecycle.neqsfblt(this) { // from class: com.voiceroom.ui.activity.rmykpgbt
            public final /* synthetic */ JoinAgencyActivity cmnpsoju;

            {
                this.cmnpsoju = this;
            }

            public final void cmnpsoju(Object obj) {
                String id;
                JoinAgencyActivity this$0 = this.cmnpsoju;
                switch (i2) {
                    case 0:
                        int i3 = JoinAgencyActivity.rmdnweqx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        ApplyAgencyListBean applyAgencyListBean4 = this$0.cmdkheqj;
                        if (applyAgencyListBean4 != null && (id = applyAgencyListBean4.getId()) != null) {
                            cmpsfbxt.vrmdykex.vryhnwqf("/module_voiceroom/activity/agency_sign_ceremony", "guildId", id, "inviteId", (String) null);
                            break;
                        }
                        break;
                    default:
                        int i4 = JoinAgencyActivity.rmdnweqx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        mdhnqpfx.ikhwpfjl.cmnpsoju(this$0.getString(R.string.text_success));
                        this$0.finish();
                        break;
                }
            }
        });
    }

    public void onClick(View v) {
        String id;
        String id2;
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(v, "v");
        int id3 = v.getId();
        if (id3 != R.id.tv_voice_room_join_agency_commit) {
            if (id3 != R.id.rejectInvite) {
                if (id3 == R.id.ibBack) {
                    finish();
                    return;
                }
                return;
            }
            com.example.common.basemvp.dialog.vrmdykex vrmdykexVar = new com.example.common.basemvp.dialog.vrmdykex(this, -1);
            vrmdykexVar.irdyhqob(getString(R.string.voiceroom_text_reject_invitation));
            vrmdykexVar.adhwqgfj(getString(R.string.voiceroom_text_sure_reject_invitation));
            vrmdykexVar.vrmdykex(StringExtKt.rayksgxt(R.string.text_Confirm));
            vrmdykexVar.ikhwpfjl(StringExtKt.rayksgxt(R.string.voiceroom_text_not_yet));
            vrmdykexVar.irdyhqob = new vmkneqpo();
            vrmdykexVar.show();
            return;
        }
        ApplyAgencyListBean applyAgencyListBean = this.cmdkheqj;
        if (!(applyAgencyListBean != null ? kotlin.jvm.internal.cdhnwfbx.vmkneqpo(applyAgencyListBean.ivramyku(), Boolean.TRUE) : false)) {
            ApplyAgencyListBean applyAgencyListBean2 = this.cmdkheqj;
            if (applyAgencyListBean2 == null || (id = applyAgencyListBean2.getId()) == null) {
                return;
            }
            ((JoinAgencyViewModel) this.vrmdykex.getValue()).ivramyku(id);
            return;
        }
        ApplyAgencyListBean applyAgencyListBean3 = this.cmdkheqj;
        if (applyAgencyListBean3 == null || (id2 = applyAgencyListBean3.getId()) == null) {
            return;
        }
        ApplyAgencyListBean applyAgencyListBean4 = this.cmdkheqj;
        cmpsfbxt.vrmdykex.vryhnwqf("/module_voiceroom/activity/agency_sign_ceremony", "guildId", id2, "inviteId", applyAgencyListBean4 != null ? applyAgencyListBean4.cmnpsoju() : null);
    }

    @Override // com.voiceroom.base.BaseActivity
    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_activity_join_agency, (ViewGroup) null, false);
        int i = R.id.cl_agency_members;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_agency_members, constraintLayoutInflate) != null) {
            i = R.id.img_voice_room_apply_agency_item_bg;
            ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.img_voice_room_apply_agency_item_bg, constraintLayoutInflate);
            if (imageViewIcdkqoxt != null) {
                i = R.id.include_join_agency_title;
                View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.include_join_agency_title, constraintLayoutInflate);
                if (viewIcdkqoxt != null) {
                    vdwqojbx vdwqojbxVarVmkneqpo = vdwqojbx.vmkneqpo(viewIcdkqoxt);
                    i = R.id.iv_voice_room_apply_item_members;
                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_voice_room_apply_item_members, constraintLayoutInflate) != null) {
                        i = R.id.rejectInvite;
                        TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rejectInvite, constraintLayoutInflate);
                        if (textViewIcdkqoxt != null) {
                            i = R.id.tv_voice_room_apply_agency_item_name;
                            MarqueeTextView marqueeTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_apply_agency_item_name, constraintLayoutInflate);
                            if (marqueeTextViewIcdkqoxt != null) {
                                i = R.id.tv_voice_room_apply_item_user_number;
                                TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_apply_item_user_number, constraintLayoutInflate);
                                if (textViewIcdkqoxt2 != null) {
                                    i = R.id.tv_voice_room_join_agency_commit;
                                    TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_join_agency_commit, constraintLayoutInflate);
                                    if (textViewIcdkqoxt3 != null) {
                                        return new hnqsgjbt(constraintLayoutInflate, imageViewIcdkqoxt, vdwqojbxVarVmkneqpo, textViewIcdkqoxt, marqueeTextViewIcdkqoxt, textViewIcdkqoxt2, textViewIcdkqoxt3);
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
        mdkepoxu(true);
        ApplyAgencyListBean serializableExtra = getIntent().getSerializableExtra("applyAgencyListBean");
        ApplyAgencyListBean applyAgencyListBean = serializableExtra instanceof ApplyAgencyListBean ? serializableExtra : null;
        this.cmdkheqj = applyAgencyListBean;
        if (applyAgencyListBean == null) {
            finish();
        }
        TextView textView = adynwesg().rayksgxt;
        ApplyAgencyListBean applyAgencyListBean2 = this.cmdkheqj;
        com.example.common.utils.hnqsgjbt.adhwqgfj(textView, applyAgencyListBean2 != null ? kotlin.jvm.internal.cdhnwfbx.vmkneqpo(applyAgencyListBean2.ivramyku(), Boolean.TRUE) : false);
        adynwesg().ameqpsol.ivramyku.setBackgroundColor(com.voiceroom.utils.vmkneqpo.vmkneqpo(R.color.color_white, this));
        adynwesg().ameqpsol.ameqpsol.setTextColor(com.voiceroom.utils.vmkneqpo.vmkneqpo(R.color.color_333333, this));
        adynwesg().ameqpsol.cmnpsoju.setColorFilter(com.voiceroom.utils.vmkneqpo.vmkneqpo(R.color.color_voice_black, this));
        adynwesg().ameqpsol.ameqpsol.setText(getString(R.string.voiceroom_text_join_agency));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void vrahqpbl() {
        adynwesg().ikhwpfjl.setOnClickListener(this);
        adynwesg().ameqpsol.cmnpsoju.setOnClickListener(this);
        adynwesg().rayksgxt.setOnClickListener(this);
    }
}