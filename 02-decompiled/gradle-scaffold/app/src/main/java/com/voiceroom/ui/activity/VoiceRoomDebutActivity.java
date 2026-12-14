package com.voiceroom.ui.activity;

import com.bufallobill.pikatburungributmerdu.R;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.utils.EnterVoiceRoomUtils;
import com.example.common.widget.RoundImageView;
import com.net.retrofit.bean.MicModeWithGroupBean;
import com.net.retrofit.bean.RoomBackgroundItemBean;
import com.net.retrofit.bean.VoiceRoomCreateTag;
import com.voiceroom.base.BaseActivity;
import com.voiceroom.bean.SeatsPreviewType;
import com.voiceroom.ui.adapter.voiceRoomSet.VoiceRoomChooseBackgroundAdapter;
import com.voiceroom.ui.adapter.voiceRoomSet.VoiceRoomChooseBackgroundTypeAdapter;
import com.voiceroom.ui.adapter.voiceRoomSet.VoiceRoomChooseMicListAdapter;
import com.voiceroom.ui.adapter.voiceRoomSet.VoiceRoomChooseMicTypeAdapter;
import com.voiceroom.ui.dialog.VoiceRoomSetTitleDialog;
import com.voiceroom.ui.dialog.voiceroom.VoiceRoomTipDialog;
import com.voiceroom.ui.viewmodel.VoiceRoomDebutViewModel;
import com.voiceroom.widgets.RoomLabelChoosePopupWindow;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Lambda;
import rcmqpgjt.irdhweju;
import rykwsojt.ivmyhnfx;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomDebutActivity extends BaseActivity<ivmyhnfx> {
    public static final /* synthetic */ int cdhnwfbx = 0;
    public com.example.common.utils.pictureSelector.ivramyku cmdkheqj;
    public VoiceRoomCreateTag irdyhqob;
    public final ViewModelLazy vrmdykex;
    public final VoiceRoomChooseMicListAdapter rmdnweqx = new VoiceRoomChooseMicListAdapter();
    public final VoiceRoomChooseMicTypeAdapter rmykpgbt = new VoiceRoomChooseMicTypeAdapter();
    public final VoiceRoomChooseBackgroundTypeAdapter ihpsofjb = new VoiceRoomChooseBackgroundTypeAdapter();
    public final VoiceRoomChooseBackgroundAdapter vrdkhpbx = new VoiceRoomChooseBackgroundAdapter();
    public final int vryhnwqf = 520;

    public static final class vmkneqpo implements androidx.lifecycle.neqsfblt, kotlin.jvm.internal.ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public vmkneqpo(irckwqgf.rmykpgbt rmykpgbtVar) {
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

    public VoiceRoomDebutActivity() {
        final irckwqgf.vmkneqpo vmkneqpoVar = null;
        this.vrmdykex = new ViewModelLazy(kotlin.jvm.internal.ircmdwst.vmkneqpo(VoiceRoomDebutViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.activity.VoiceRoomDebutActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.activity.VoiceRoomDebutActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.voiceroom.ui.activity.VoiceRoomDebutActivity$special$$inlined$viewModels$default$3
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

    public final String dkqsgfxu() {
        Object next;
        String strVmkneqpo;
        Iterable iterable = ((com.chad.library.adapter.base.vmkneqpo) this.rmdnweqx).neqsfblt;
        kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable, "voiceRoomChooseMicListAdapter.data");
        Iterator it = iterable.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo(((MicModeWithGroupBean.MicMode) next).adhwqgfj(), Boolean.TRUE));
        MicModeWithGroupBean.MicMode micMode = (MicModeWithGroupBean.MicMode) next;
        return (micMode == null || (strVmkneqpo = micMode.vmkneqpo()) == null) ? "" : strVmkneqpo;
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void idywqpfx() {
        VoiceRoomDebutViewModel voiceRoomDebutViewModelIrmysgfb = irmysgfb();
        voiceRoomDebutViewModelIrmysgfb.ivramyku.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.VoiceRoomDebutActivity$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                this.rayksgxt.rmykpgbt(bool.booleanValue());
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        irmysgfb().adhwqgfj.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<List<? extends MicModeWithGroupBean>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.VoiceRoomDebutActivity$initData$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends MicModeWithGroupBean> list) {
                List<? extends MicModeWithGroupBean> list2 = list;
                if (list2 != null) {
                    MicModeWithGroupBean micModeWithGroupBean = (MicModeWithGroupBean) list2.get(0);
                    Boolean bool = Boolean.TRUE;
                    micModeWithGroupBean.ivramyku(bool);
                    List listVmkneqpo = ((MicModeWithGroupBean) list2.get(0)).vmkneqpo();
                    MicModeWithGroupBean.MicMode micMode = listVmkneqpo != null ? (MicModeWithGroupBean.MicMode) listVmkneqpo.get(0) : null;
                    if (micMode != null) {
                        micMode.ikhwpfjl(bool);
                    }
                    VoiceRoomDebutActivity voiceRoomDebutActivity = this.rayksgxt;
                    voiceRoomDebutActivity.rmykpgbt.vmnepjlt(list2);
                    voiceRoomDebutActivity.rmdnweqx.vmnepjlt(listVmkneqpo);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        irmysgfb().ikhwpfjl.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<List<? extends irdhweju.vmkneqpo>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.VoiceRoomDebutActivity$initData$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends irdhweju.vmkneqpo> list) {
                List<? extends irdhweju.vmkneqpo> list2 = list;
                if (list2 != null) {
                    Iterator it = ((Iterable) list2).iterator();
                    while (it.hasNext()) {
                        ((irdhweju.vmkneqpo) it.next()).adhwqgfj(Boolean.FALSE);
                    }
                    irdhweju.vmkneqpo vmkneqpoVar = (irdhweju.vmkneqpo) list2.get(0);
                    if (vmkneqpoVar != null) {
                        vmkneqpoVar.adhwqgfj(Boolean.TRUE);
                    }
                    Iterable<RoomBackgroundItemBean> iterableAmeqpsol = ((irdhweju.vmkneqpo) list2.get(0)).ameqpsol();
                    if (iterableAmeqpsol != null) {
                        for (RoomBackgroundItemBean roomBackgroundItemBean : iterableAmeqpsol) {
                            if (roomBackgroundItemBean != null) {
                                roomBackgroundItemBean.cmdkheqj(Boolean.FALSE);
                            }
                        }
                    }
                    RoomBackgroundItemBean roomBackgroundItemBean2 = iterableAmeqpsol != null ? (RoomBackgroundItemBean) iterableAmeqpsol.get(0) : null;
                    if (roomBackgroundItemBean2 != null) {
                        roomBackgroundItemBean2.cmdkheqj(Boolean.TRUE);
                    }
                    VoiceRoomDebutActivity voiceRoomDebutActivity = this.rayksgxt;
                    voiceRoomDebutActivity.ihpsofjb.vmnepjlt(list2);
                    voiceRoomDebutActivity.vrdkhpbx.vmnepjlt(iterableAmeqpsol);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    public final String ircdkpjt(com.example.common.utils.pictureSelector.ivramyku ivramykuVar) {
        String str;
        if (ivramykuVar == null || !ivramykuVar.cdhnwfbx) {
            return (ivramykuVar == null || (str = ivramykuVar.cmnpsoju) == null) ? "" : str;
        }
        return kotlin.text.rachnptu.rmdnweqx(ivramykuVar.ikhwpfjl, "image/gif", true) ? ivramykuVar.cmnpsoju : ivramykuVar.rayksgxt;
    }

    public final VoiceRoomDebutViewModel irmysgfb() {
        return (VoiceRoomDebutViewModel) this.vrmdykex.getValue();
    }

    public final void onActivityResult(int i, int i2, Intent intent) {
        super/*androidx.fragment.app.FragmentActivity*/.onActivityResult(i, i2, intent);
        if (i == this.vryhnwqf && i2 == -1) {
            Serializable serializableExtra = intent != null ? intent.getSerializableExtra("selectTag") : null;
            VoiceRoomCreateTag voiceRoomCreateTag = serializableExtra instanceof VoiceRoomCreateTag ? (VoiceRoomCreateTag) serializableExtra : null;
            if (voiceRoomCreateTag == null) {
                return;
            }
            this.irdyhqob = voiceRoomCreateTag;
            ivmyhnfx ivmyhnfxVarAdynwesg = adynwesg();
            VoiceRoomCreateTag voiceRoomCreateTag2 = this.irdyhqob;
            ivmyhnfxVarAdynwesg.ihpsofjb.setText(voiceRoomCreateTag2 != null ? voiceRoomCreateTag2.vmkneqpo() : null);
            vayhefxu();
        }
    }

    public final void onStart() {
        super.onStart();
        irmysgfb().ikhwpfjl();
        irmysgfb().adhwqgfj();
        irmysgfb().vrmdykex();
    }

    @Override // com.voiceroom.base.BaseActivity
    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_activity_debut, (ViewGroup) null, false);
        int i = R.id.btn_commit;
        TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.btn_commit, constraintLayoutInflate);
        if (textViewIcdkqoxt != null) {
            i = R.id.edit_debut_voice_room_title;
            TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.edit_debut_voice_room_title, constraintLayoutInflate);
            if (textViewIcdkqoxt2 != null) {
                i = R.id.group_replace;
                Group groupIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.group_replace, constraintLayoutInflate);
                if (groupIcdkqoxt != null) {
                    i = R.id.ib_debut_picture_add;
                    RoundImageView roundImageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ib_debut_picture_add, constraintLayoutInflate);
                    if (roundImageViewIcdkqoxt != null) {
                        i = R.id.iv_back;
                        ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_back, constraintLayoutInflate);
                        if (imageViewIcdkqoxt != null) {
                            i = R.id.iv_replace;
                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_replace, constraintLayoutInflate) != null) {
                                i = R.id.rv_room_background_list;
                                RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_room_background_list, constraintLayoutInflate);
                                if (recyclerViewIcdkqoxt != null) {
                                    i = R.id.rv_room_background_type;
                                    RecyclerView recyclerViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_room_background_type, constraintLayoutInflate);
                                    if (recyclerViewIcdkqoxt2 != null) {
                                        i = R.id.rv_room_mic_type;
                                        RecyclerView recyclerViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_room_mic_type, constraintLayoutInflate);
                                        if (recyclerViewIcdkqoxt3 != null) {
                                            i = R.id.rv_room_mic_type_list;
                                            RecyclerView recyclerViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_room_mic_type_list, constraintLayoutInflate);
                                            if (recyclerViewIcdkqoxt4 != null) {
                                                i = R.id.tv_debut_voice_room_title_number;
                                                TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_debut_voice_room_title_number, constraintLayoutInflate);
                                                if (textViewIcdkqoxt3 != null) {
                                                    i = R.id.tv_replace;
                                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_replace, constraintLayoutInflate) != null) {
                                                        i = R.id.tv_room_background;
                                                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_room_background, constraintLayoutInflate) != null) {
                                                            i = R.id.tv_room_label;
                                                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_room_label, constraintLayoutInflate) != null) {
                                                                i = R.id.tv_room_mic_type;
                                                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_room_mic_type, constraintLayoutInflate) != null) {
                                                                    i = R.id.tv_room_name;
                                                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_room_name, constraintLayoutInflate) != null) {
                                                                        i = R.id.tv_room_name_icon;
                                                                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_room_name_icon, constraintLayoutInflate) != null) {
                                                                            i = R.id.v_input_room_name;
                                                                            View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.v_input_room_name, constraintLayoutInflate);
                                                                            if (viewIcdkqoxt != null) {
                                                                                i = R.id.voice_room_btn_room_set_label;
                                                                                TextView textViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_btn_room_set_label, constraintLayoutInflate);
                                                                                if (textViewIcdkqoxt4 != null) {
                                                                                    return new ivmyhnfx(constraintLayoutInflate, textViewIcdkqoxt, textViewIcdkqoxt2, groupIcdkqoxt, roundImageViewIcdkqoxt, imageViewIcdkqoxt, recyclerViewIcdkqoxt, recyclerViewIcdkqoxt2, recyclerViewIcdkqoxt3, recyclerViewIcdkqoxt4, textViewIcdkqoxt3, viewIcdkqoxt, textViewIcdkqoxt4);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void rkepsjbu() {
        vayhefxu();
        irmysgfb().vrmdykex.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<String, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.VoiceRoomDebutActivity$initView$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(String str) {
                String str2 = str;
                if (str2 != null) {
                    final VoiceRoomDebutActivity voiceRoomDebutActivity = this.rayksgxt;
                    FragmentManager supportFragmentManager = voiceRoomDebutActivity.getSupportFragmentManager();
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(supportFragmentManager, "supportFragmentManager");
                    EnterVoiceRoomUtils.vmkneqpo(supportFragmentManager, str2, "", new irckwqgf.vmkneqpo<kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.VoiceRoomDebutActivity$initView$1$1$1
                        {
                            super(0);
                        }

                        @Override // irckwqgf.vmkneqpo
                        public final kotlin.cdhnwfbx invoke() {
                            voiceRoomDebutActivity.finish();
                            return kotlin.cdhnwfbx.vmkneqpo;
                        }
                    }, new irckwqgf.vmkneqpo<kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.VoiceRoomDebutActivity$initView$1$1$2
                        {
                            super(0);
                        }

                        @Override // irckwqgf.vmkneqpo
                        public final kotlin.cdhnwfbx invoke() {
                            voiceRoomDebutActivity.finish();
                            return kotlin.cdhnwfbx.vmkneqpo;
                        }
                    });
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ivmyhnfx ivmyhnfxVarAdynwesg = adynwesg();
        ivmyhnfxVarAdynwesg.irdyhqob.setLayoutManager(new LinearLayoutManager(this, 0, false));
        adynwesg().irdyhqob.setAdapter(this.rmykpgbt);
        ivmyhnfx ivmyhnfxVarAdynwesg2 = adynwesg();
        ivmyhnfxVarAdynwesg2.cmdkheqj.setLayoutManager(new LinearLayoutManager(this, 0, false));
        adynwesg().cmdkheqj.setAdapter(this.rmdnweqx);
        ivmyhnfx ivmyhnfxVarAdynwesg3 = adynwesg();
        ivmyhnfxVarAdynwesg3.vrmdykex.setLayoutManager(new LinearLayoutManager(this, 0, false));
        adynwesg().vrmdykex.setAdapter(this.ihpsofjb);
        ivmyhnfx ivmyhnfxVarAdynwesg4 = adynwesg();
        ivmyhnfxVarAdynwesg4.ikhwpfjl.setLayoutManager(new LinearLayoutManager(this, 0, false));
        adynwesg().ikhwpfjl.setAdapter(this.vrdkhpbx);
        new VoiceRoomTipDialog().show(getSupportFragmentManager(), "VoiceRoomTipDialog");
    }

    public final void vayhefxu() {
        ivmyhnfx ivmyhnfxVarAdynwesg = adynwesg();
        CharSequence text = adynwesg().ameqpsol.getText();
        kotlin.jvm.internal.cdhnwfbx.ivramyku(text, "mBinding.editDebutVoiceRoomTitle.text");
        ivmyhnfxVarAdynwesg.cmnpsoju.setEnabled((text.length() <= 0 || this.irdyhqob == null || this.cmdkheqj == null || irmysgfb().ikhwpfjl.rayksgxt() == null || irmysgfb().adhwqgfj.rayksgxt() == null) ? false : true);
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void vrahqpbl() {
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(adynwesg().adhwqgfj, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.VoiceRoomDebutActivity$initListener$1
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
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(adynwesg().ameqpsol, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.VoiceRoomDebutActivity$initListener$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                final VoiceRoomDebutActivity voiceRoomDebutActivity = this.rayksgxt;
                String string = voiceRoomDebutActivity.adynwesg().ameqpsol.getText().toString();
                VoiceRoomSetTitleDialog voiceRoomSetTitleDialog = new VoiceRoomSetTitleDialog();
                FragmentManager supportFragmentManager = voiceRoomDebutActivity.getSupportFragmentManager();
                kotlin.jvm.internal.cdhnwfbx.ivramyku(supportFragmentManager, "supportFragmentManager");
                voiceRoomSetTitleDialog.mdkepoxu(supportFragmentManager, string, new irckwqgf.rmykpgbt<String, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.VoiceRoomDebutActivity$initListener$2.1
                    {
                        super(1);
                    }

                    @Override // irckwqgf.rmykpgbt
                    public final kotlin.cdhnwfbx invoke(String str) {
                        String it2 = str;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it2, "it");
                        VoiceRoomDebutActivity voiceRoomDebutActivity2 = voiceRoomDebutActivity;
                        voiceRoomDebutActivity2.adynwesg().ameqpsol.setText(it2);
                        voiceRoomDebutActivity2.vayhefxu();
                        voiceRoomDebutActivity2.adynwesg().rmdnweqx.setText(it2.length() + "/30");
                        return kotlin.cdhnwfbx.vmkneqpo;
                    }
                });
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(adynwesg().ivramyku, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.VoiceRoomDebutActivity$initListener$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                int i = VoiceRoomDebutActivity.cdhnwfbx;
                VoiceRoomDebutActivity voiceRoomDebutActivity = this.rayksgxt;
                voiceRoomDebutActivity.getClass();
                com.example.common.utils.pictureSelector.cmdkheqj.cmnpsoju(voiceRoomDebutActivity, 1, true, 1, (ArrayList) null, false, false, 170.0f, 218.0f, 680, 872, new rwefjblt.ivramyku(voiceRoomDebutActivity, 9), 28864);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(adynwesg().cmnpsoju, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.VoiceRoomDebutActivity$initListener$4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                boolean zBooleanValue;
                Object next;
                String id;
                String id2;
                Boolean boolVmkneqpo;
                RoomBackgroundItemBean roomBackgroundItemBean;
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                VoiceRoomDebutActivity voiceRoomDebutActivity = this.rayksgxt;
                com.example.common.utils.pictureSelector.ivramyku ivramykuVar = voiceRoomDebutActivity.cmdkheqj;
                if (ivramykuVar != null) {
                    Iterable iterable = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomDebutActivity.vrdkhpbx).neqsfblt;
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable, "voiceRoomChooseBackgroundAdapter.data");
                    Iterator it2 = iterable.iterator();
                    do {
                        zBooleanValue = false;
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                        roomBackgroundItemBean = (RoomBackgroundItemBean) next;
                    } while (!(roomBackgroundItemBean != null ? kotlin.jvm.internal.cdhnwfbx.vmkneqpo(roomBackgroundItemBean.ikhwpfjl(), Boolean.TRUE) : false));
                    RoomBackgroundItemBean roomBackgroundItemBean2 = (RoomBackgroundItemBean) next;
                    if (roomBackgroundItemBean2 == null || (id = roomBackgroundItemBean2.getId()) == null) {
                        id = "";
                    }
                    if (roomBackgroundItemBean2 != null && (boolVmkneqpo = roomBackgroundItemBean2.vmkneqpo()) != null) {
                        zBooleanValue = boolVmkneqpo.booleanValue();
                    }
                    boolean z = zBooleanValue;
                    String string = voiceRoomDebutActivity.adynwesg().ameqpsol.getText().toString();
                    String str = "";
                    VoiceRoomDebutViewModel voiceRoomDebutViewModelIrmysgfb = voiceRoomDebutActivity.irmysgfb();
                    VoiceRoomCreateTag voiceRoomCreateTag = voiceRoomDebutActivity.irdyhqob;
                    if (voiceRoomCreateTag != null && (id2 = voiceRoomCreateTag.getId()) != null) {
                        str = id2;
                    }
                    voiceRoomDebutViewModelIrmysgfb.ivramyku(ivramykuVar, string, str, id, z, voiceRoomDebutActivity.dkqsgfxu());
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(adynwesg().ihpsofjb, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.VoiceRoomDebutActivity$initListener$5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                final VoiceRoomDebutActivity voiceRoomDebutActivity = this.rayksgxt;
                new RoomLabelChoosePopupWindow(voiceRoomDebutActivity, voiceRoomDebutActivity.adynwesg().ihpsofjb).vmkneqpo(voiceRoomDebutActivity.irmysgfb().irdyhqob, new irckwqgf.rmykpgbt<VoiceRoomCreateTag, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.VoiceRoomDebutActivity$initListener$5.1
                    {
                        super(1);
                    }

                    @Override // irckwqgf.rmykpgbt
                    public final kotlin.cdhnwfbx invoke(VoiceRoomCreateTag voiceRoomCreateTag) {
                        VoiceRoomCreateTag it2 = voiceRoomCreateTag;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it2, "it");
                        VoiceRoomDebutActivity voiceRoomDebutActivity2 = voiceRoomDebutActivity;
                        voiceRoomDebutActivity2.irdyhqob = it2;
                        ivmyhnfx ivmyhnfxVarAdynwesg = voiceRoomDebutActivity2.adynwesg();
                        VoiceRoomCreateTag voiceRoomCreateTag2 = voiceRoomDebutActivity2.irdyhqob;
                        ivmyhnfxVarAdynwesg.ihpsofjb.setText(voiceRoomCreateTag2 != null ? voiceRoomCreateTag2.vmkneqpo() : null);
                        voiceRoomDebutActivity2.vayhefxu();
                        return kotlin.cdhnwfbx.vmkneqpo;
                    }
                }, new irckwqgf.vmkneqpo<kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.VoiceRoomDebutActivity$initListener$5.2
                    {
                        super(0);
                    }

                    @Override // irckwqgf.vmkneqpo
                    public final kotlin.cdhnwfbx invoke() {
                        VoiceRoomDebutActivity voiceRoomDebutActivity2 = voiceRoomDebutActivity;
                        voiceRoomDebutActivity2.adynwesg().ihpsofjb.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, voiceRoomDebutActivity2.getDrawable(R.mipmap.icon_voice_room_label_show), (Drawable) null);
                        return kotlin.cdhnwfbx.vmkneqpo;
                    }
                }, new irckwqgf.vmkneqpo<kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.VoiceRoomDebutActivity$initListener$5.3
                    {
                        super(0);
                    }

                    @Override // irckwqgf.vmkneqpo
                    public final kotlin.cdhnwfbx invoke() {
                        VoiceRoomDebutActivity voiceRoomDebutActivity2 = voiceRoomDebutActivity;
                        voiceRoomDebutActivity2.adynwesg().ihpsofjb.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, voiceRoomDebutActivity2.getDrawable(R.mipmap.icon_voice_room_label_hide), (Drawable) null);
                        return kotlin.cdhnwfbx.vmkneqpo;
                    }
                });
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        final int i = 0;
        ((com.chad.library.adapter.base.vmkneqpo) this.rmykpgbt).irdyhqob = new com.chad.library.adapter.base.vmkneqpo.adhwqgfj(this) { // from class: com.voiceroom.ui.activity.icdkqoxt
            public final /* synthetic */ VoiceRoomDebutActivity ivramyku;

            {
                this.ivramyku = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final void adhwqgfj(com.chad.library.adapter.base.vmkneqpo vmkneqpoVar, View view, int i2) {
                Object obj = null;
                RoomBackgroundItemBean roomBackgroundItemBean = null;
                int i3 = 0;
                VoiceRoomDebutActivity this$0 = this.ivramyku;
                switch (i) {
                    case 0:
                        int i4 = VoiceRoomDebutActivity.cdhnwfbx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        VoiceRoomChooseMicTypeAdapter voiceRoomChooseMicTypeAdapter = this$0.rmykpgbt;
                        Iterable iterable = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseMicTypeAdapter).neqsfblt;
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable, "voiceRoomChooseMicTypeAdapter.data");
                        int i5 = 0;
                        for (Object obj2 : iterable) {
                            int i6 = i5 + 1;
                            if (i5 < 0) {
                                kotlin.collections.rachnptu.irdyhqob();
                                throw null;
                            }
                            if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(((MicModeWithGroupBean) obj2).rayksgxt(), Boolean.TRUE) && i5 == i2) {
                                return;
                            } else {
                                i5 = i6;
                            }
                        }
                        Iterable iterable2 = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseMicTypeAdapter).neqsfblt;
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable2, "voiceRoomChooseMicTypeAdapter.data");
                        Iterator it = iterable2.iterator();
                        while (it.hasNext()) {
                            ((MicModeWithGroupBean) it.next()).ivramyku(Boolean.FALSE);
                        }
                        MicModeWithGroupBean micModeWithGroupBean = (MicModeWithGroupBean) voiceRoomChooseMicTypeAdapter.getItem(i2);
                        if (micModeWithGroupBean != null) {
                            micModeWithGroupBean.ivramyku(Boolean.TRUE);
                        }
                        voiceRoomChooseMicTypeAdapter.notifyDataSetChanged();
                        MicModeWithGroupBean micModeWithGroupBean2 = (MicModeWithGroupBean) voiceRoomChooseMicTypeAdapter.getItem(i2);
                        List listVmkneqpo = micModeWithGroupBean2 != null ? micModeWithGroupBean2.vmkneqpo() : null;
                        if (listVmkneqpo != null) {
                            Iterator it2 = ((Iterable) listVmkneqpo).iterator();
                            while (it2.hasNext()) {
                                ((MicModeWithGroupBean.MicMode) it2.next()).ikhwpfjl(Boolean.FALSE);
                            }
                        }
                        MicModeWithGroupBean.MicMode micMode = listVmkneqpo != null ? (MicModeWithGroupBean.MicMode) listVmkneqpo.get(0) : null;
                        if (micMode != null) {
                            micMode.ikhwpfjl(Boolean.TRUE);
                        }
                        this$0.rmdnweqx.vmnepjlt(listVmkneqpo);
                        SeatsPreviewType.vmkneqpo vmkneqpoVar2 = SeatsPreviewType.cmdkheqj;
                        String strDkqsgfxu = this$0.dkqsgfxu();
                        vmkneqpoVar2.getClass();
                        if (SeatsPreviewType.vmkneqpo.vmkneqpo(strDkqsgfxu) == null) {
                            this$0.irmysgfb().ikhwpfjl.ihpsofjb((List) this$0.irmysgfb().ikhwpfjl.rayksgxt());
                            return;
                        }
                        return;
                    case 1:
                        int i7 = VoiceRoomDebutActivity.cdhnwfbx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        VoiceRoomChooseMicListAdapter voiceRoomChooseMicListAdapter = this$0.rmdnweqx;
                        Iterable iterable3 = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseMicListAdapter).neqsfblt;
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable3, "voiceRoomChooseMicListAdapter.data");
                        for (Object obj3 : iterable3) {
                            int i8 = i3 + 1;
                            if (i3 < 0) {
                                kotlin.collections.rachnptu.irdyhqob();
                                throw null;
                            }
                            if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(((MicModeWithGroupBean.MicMode) obj3).adhwqgfj(), Boolean.TRUE) && i3 == i2) {
                                return;
                            } else {
                                i3 = i8;
                            }
                        }
                        Iterable iterable4 = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseMicListAdapter).neqsfblt;
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable4, "voiceRoomChooseMicListAdapter.data");
                        Iterator it3 = iterable4.iterator();
                        while (it3.hasNext()) {
                            ((MicModeWithGroupBean.MicMode) it3.next()).ikhwpfjl(Boolean.FALSE);
                        }
                        MicModeWithGroupBean.MicMode micMode2 = (MicModeWithGroupBean.MicMode) voiceRoomChooseMicListAdapter.getItem(i2);
                        if (micMode2 != null) {
                            micMode2.ikhwpfjl(Boolean.TRUE);
                        }
                        voiceRoomChooseMicListAdapter.notifyDataSetChanged();
                        return;
                    case 2:
                        int i9 = VoiceRoomDebutActivity.cdhnwfbx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        VoiceRoomChooseBackgroundTypeAdapter voiceRoomChooseBackgroundTypeAdapter = this$0.ihpsofjb;
                        irdhweju.vmkneqpo vmkneqpoVar3 = (irdhweju.vmkneqpo) voiceRoomChooseBackgroundTypeAdapter.getItem(i2);
                        if (vmkneqpoVar3 != null ? kotlin.jvm.internal.cdhnwfbx.vmkneqpo(vmkneqpoVar3.cmnpsoju(), Boolean.TRUE) : false) {
                            SeatsPreviewType.vmkneqpo vmkneqpoVar4 = SeatsPreviewType.cmdkheqj;
                            String strDkqsgfxu2 = this$0.dkqsgfxu();
                            vmkneqpoVar4.getClass();
                            if (SeatsPreviewType.vmkneqpo.vmkneqpo(strDkqsgfxu2) == null) {
                                mdhnqpfx.ikhwpfjl.cmnpsoju(this$0.getString(R.string.voiceroom_the_mode_is_currently_not_supported));
                                return;
                            }
                        }
                        Iterable iterable5 = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseBackgroundTypeAdapter).neqsfblt;
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable5, "voiceRoomChooseBackgroundTypeAdapter.data");
                        int i10 = 0;
                        for (Object obj4 : iterable5) {
                            int i11 = i10 + 1;
                            if (i10 < 0) {
                                kotlin.collections.rachnptu.irdyhqob();
                                throw null;
                            }
                            irdhweju.vmkneqpo vmkneqpoVar5 = (irdhweju.vmkneqpo) obj4;
                            if ((vmkneqpoVar5 != null ? kotlin.jvm.internal.cdhnwfbx.vmkneqpo(vmkneqpoVar5.ivramyku(), Boolean.TRUE) : false) && i10 == i2) {
                                return;
                            } else {
                                i10 = i11;
                            }
                        }
                        Iterable iterable6 = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseBackgroundTypeAdapter).neqsfblt;
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable6, "voiceRoomChooseBackgroundTypeAdapter.data");
                        Iterator it4 = iterable6.iterator();
                        while (it4.hasNext()) {
                            ((irdhweju.vmkneqpo) it4.next()).adhwqgfj(Boolean.FALSE);
                        }
                        irdhweju.vmkneqpo vmkneqpoVar6 = (irdhweju.vmkneqpo) voiceRoomChooseBackgroundTypeAdapter.getItem(i2);
                        if (vmkneqpoVar6 != null) {
                            vmkneqpoVar6.adhwqgfj(Boolean.TRUE);
                        }
                        voiceRoomChooseBackgroundTypeAdapter.notifyDataSetChanged();
                        irdhweju.vmkneqpo vmkneqpoVar7 = (irdhweju.vmkneqpo) voiceRoomChooseBackgroundTypeAdapter.getItem(i2);
                        List listAmeqpsol = vmkneqpoVar7 != null ? vmkneqpoVar7.ameqpsol() : null;
                        if (listAmeqpsol != null) {
                            for (RoomBackgroundItemBean roomBackgroundItemBean2 : (Iterable) listAmeqpsol) {
                                if (roomBackgroundItemBean2 != null) {
                                    roomBackgroundItemBean2.cmdkheqj(Boolean.FALSE);
                                }
                            }
                        }
                        irdhweju.vmkneqpo vmkneqpoVar8 = (irdhweju.vmkneqpo) voiceRoomChooseBackgroundTypeAdapter.getItem(i2);
                        if (vmkneqpoVar8 != null ? kotlin.jvm.internal.cdhnwfbx.vmkneqpo(vmkneqpoVar8.cmnpsoju(), Boolean.TRUE) : false) {
                            if (listAmeqpsol != null) {
                                for (Object obj5 : (Iterable) listAmeqpsol) {
                                    RoomBackgroundItemBean roomBackgroundItemBean3 = (RoomBackgroundItemBean) obj5;
                                    if ((roomBackgroundItemBean3 != null && roomBackgroundItemBean3.vrmdykex()) != false) {
                                        obj = obj5;
                                        roomBackgroundItemBean = (RoomBackgroundItemBean) obj;
                                    }
                                }
                                roomBackgroundItemBean = (RoomBackgroundItemBean) obj;
                            }
                            if (roomBackgroundItemBean != null) {
                                roomBackgroundItemBean.cmdkheqj(Boolean.TRUE);
                            }
                        } else {
                            RoomBackgroundItemBean roomBackgroundItemBean4 = listAmeqpsol != null ? (RoomBackgroundItemBean) listAmeqpsol.get(0) : null;
                            if (roomBackgroundItemBean4 != null) {
                                roomBackgroundItemBean4.cmdkheqj(Boolean.TRUE);
                            }
                        }
                        this$0.vrdkhpbx.vmnepjlt(listAmeqpsol);
                        return;
                    default:
                        int i12 = VoiceRoomDebutActivity.cdhnwfbx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        VoiceRoomChooseBackgroundAdapter voiceRoomChooseBackgroundAdapter = this$0.vrdkhpbx;
                        if (i2 == 0 && ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseBackgroundAdapter).neqsfblt.get(0) == null) {
                            SeatsPreviewType.vmkneqpo vmkneqpoVar9 = SeatsPreviewType.cmdkheqj;
                            String strDkqsgfxu3 = this$0.dkqsgfxu();
                            vmkneqpoVar9.getClass();
                            if (SeatsPreviewType.vmkneqpo.vmkneqpo(strDkqsgfxu3) != null) {
                                String strDkqsgfxu4 = this$0.dkqsgfxu();
                                if (SeatsPreviewType.vmkneqpo.vmkneqpo(strDkqsgfxu4) == null) {
                                    mdhnqpfx.ikhwpfjl.cmnpsoju(this$0.getString(R.string.voiceroom_the_mode_is_currently_not_supported));
                                    return;
                                }
                                String strIrcdkpjt = this$0.ircdkpjt(this$0.cmdkheqj);
                                String string = this$0.adynwesg().ameqpsol.getText().toString();
                                imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                                imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/activity/room_set_background_upload").withString("roomCover", strIrcdkpjt).withString("roomName", string).withString("micMode", strDkqsgfxu4).withString("freeMicType", (String) null).navigation();
                                return;
                            }
                        }
                        RoomBackgroundItemBean roomBackgroundItemBean5 = (RoomBackgroundItemBean) voiceRoomChooseBackgroundAdapter.getItem(i2);
                        if (roomBackgroundItemBean5 != null ? kotlin.jvm.internal.cdhnwfbx.vmkneqpo(roomBackgroundItemBean5.vmkneqpo(), Boolean.TRUE) : false) {
                            RoomBackgroundItemBean roomBackgroundItemBean6 = (RoomBackgroundItemBean) voiceRoomChooseBackgroundAdapter.getItem(i2);
                            if (roomBackgroundItemBean6 != null && !roomBackgroundItemBean6.vrmdykex()) {
                                i3 = 1;
                            }
                            if (i3 != 0) {
                                mdhnqpfx.ikhwpfjl.cmnpsoju(this$0.getString(R.string.voiceroom_not_yet_approved_for_review));
                                return;
                            }
                        }
                        Iterable<RoomBackgroundItemBean> iterable7 = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseBackgroundAdapter).neqsfblt;
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable7, "voiceRoomChooseBackgroundAdapter.data");
                        for (RoomBackgroundItemBean roomBackgroundItemBean7 : iterable7) {
                            if (roomBackgroundItemBean7 != null) {
                                roomBackgroundItemBean7.cmdkheqj(Boolean.FALSE);
                            }
                        }
                        RoomBackgroundItemBean roomBackgroundItemBean8 = (RoomBackgroundItemBean) voiceRoomChooseBackgroundAdapter.getItem(i2);
                        if (roomBackgroundItemBean8 != null) {
                            roomBackgroundItemBean8.cmdkheqj(Boolean.TRUE);
                        }
                        voiceRoomChooseBackgroundAdapter.notifyDataSetChanged();
                        return;
                }
            }
        };
        final int i2 = 1;
        ((com.chad.library.adapter.base.vmkneqpo) this.rmdnweqx).irdyhqob = new com.chad.library.adapter.base.vmkneqpo.adhwqgfj(this) { // from class: com.voiceroom.ui.activity.icdkqoxt
            public final /* synthetic */ VoiceRoomDebutActivity ivramyku;

            {
                this.ivramyku = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final void adhwqgfj(com.chad.library.adapter.base.vmkneqpo vmkneqpoVar, View view, int i3) {
                Object obj = null;
                RoomBackgroundItemBean roomBackgroundItemBean = null;
                int i4 = 0;
                VoiceRoomDebutActivity this$0 = this.ivramyku;
                switch (i2) {
                    case 0:
                        int i5 = VoiceRoomDebutActivity.cdhnwfbx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        VoiceRoomChooseMicTypeAdapter voiceRoomChooseMicTypeAdapter = this$0.rmykpgbt;
                        Iterable iterable = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseMicTypeAdapter).neqsfblt;
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable, "voiceRoomChooseMicTypeAdapter.data");
                        int i6 = 0;
                        for (Object obj2 : iterable) {
                            int i7 = i6 + 1;
                            if (i6 < 0) {
                                kotlin.collections.rachnptu.irdyhqob();
                                throw null;
                            }
                            if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(((MicModeWithGroupBean) obj2).rayksgxt(), Boolean.TRUE) && i6 == i3) {
                                return;
                            } else {
                                i6 = i7;
                            }
                        }
                        Iterable iterable2 = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseMicTypeAdapter).neqsfblt;
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable2, "voiceRoomChooseMicTypeAdapter.data");
                        Iterator it = iterable2.iterator();
                        while (it.hasNext()) {
                            ((MicModeWithGroupBean) it.next()).ivramyku(Boolean.FALSE);
                        }
                        MicModeWithGroupBean micModeWithGroupBean = (MicModeWithGroupBean) voiceRoomChooseMicTypeAdapter.getItem(i3);
                        if (micModeWithGroupBean != null) {
                            micModeWithGroupBean.ivramyku(Boolean.TRUE);
                        }
                        voiceRoomChooseMicTypeAdapter.notifyDataSetChanged();
                        MicModeWithGroupBean micModeWithGroupBean2 = (MicModeWithGroupBean) voiceRoomChooseMicTypeAdapter.getItem(i3);
                        List listVmkneqpo = micModeWithGroupBean2 != null ? micModeWithGroupBean2.vmkneqpo() : null;
                        if (listVmkneqpo != null) {
                            Iterator it2 = ((Iterable) listVmkneqpo).iterator();
                            while (it2.hasNext()) {
                                ((MicModeWithGroupBean.MicMode) it2.next()).ikhwpfjl(Boolean.FALSE);
                            }
                        }
                        MicModeWithGroupBean.MicMode micMode = listVmkneqpo != null ? (MicModeWithGroupBean.MicMode) listVmkneqpo.get(0) : null;
                        if (micMode != null) {
                            micMode.ikhwpfjl(Boolean.TRUE);
                        }
                        this$0.rmdnweqx.vmnepjlt(listVmkneqpo);
                        SeatsPreviewType.vmkneqpo vmkneqpoVar2 = SeatsPreviewType.cmdkheqj;
                        String strDkqsgfxu = this$0.dkqsgfxu();
                        vmkneqpoVar2.getClass();
                        if (SeatsPreviewType.vmkneqpo.vmkneqpo(strDkqsgfxu) == null) {
                            this$0.irmysgfb().ikhwpfjl.ihpsofjb((List) this$0.irmysgfb().ikhwpfjl.rayksgxt());
                            return;
                        }
                        return;
                    case 1:
                        int i8 = VoiceRoomDebutActivity.cdhnwfbx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        VoiceRoomChooseMicListAdapter voiceRoomChooseMicListAdapter = this$0.rmdnweqx;
                        Iterable iterable3 = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseMicListAdapter).neqsfblt;
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable3, "voiceRoomChooseMicListAdapter.data");
                        for (Object obj3 : iterable3) {
                            int i9 = i4 + 1;
                            if (i4 < 0) {
                                kotlin.collections.rachnptu.irdyhqob();
                                throw null;
                            }
                            if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(((MicModeWithGroupBean.MicMode) obj3).adhwqgfj(), Boolean.TRUE) && i4 == i3) {
                                return;
                            } else {
                                i4 = i9;
                            }
                        }
                        Iterable iterable4 = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseMicListAdapter).neqsfblt;
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable4, "voiceRoomChooseMicListAdapter.data");
                        Iterator it3 = iterable4.iterator();
                        while (it3.hasNext()) {
                            ((MicModeWithGroupBean.MicMode) it3.next()).ikhwpfjl(Boolean.FALSE);
                        }
                        MicModeWithGroupBean.MicMode micMode2 = (MicModeWithGroupBean.MicMode) voiceRoomChooseMicListAdapter.getItem(i3);
                        if (micMode2 != null) {
                            micMode2.ikhwpfjl(Boolean.TRUE);
                        }
                        voiceRoomChooseMicListAdapter.notifyDataSetChanged();
                        return;
                    case 2:
                        int i10 = VoiceRoomDebutActivity.cdhnwfbx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        VoiceRoomChooseBackgroundTypeAdapter voiceRoomChooseBackgroundTypeAdapter = this$0.ihpsofjb;
                        irdhweju.vmkneqpo vmkneqpoVar3 = (irdhweju.vmkneqpo) voiceRoomChooseBackgroundTypeAdapter.getItem(i3);
                        if (vmkneqpoVar3 != null ? kotlin.jvm.internal.cdhnwfbx.vmkneqpo(vmkneqpoVar3.cmnpsoju(), Boolean.TRUE) : false) {
                            SeatsPreviewType.vmkneqpo vmkneqpoVar4 = SeatsPreviewType.cmdkheqj;
                            String strDkqsgfxu2 = this$0.dkqsgfxu();
                            vmkneqpoVar4.getClass();
                            if (SeatsPreviewType.vmkneqpo.vmkneqpo(strDkqsgfxu2) == null) {
                                mdhnqpfx.ikhwpfjl.cmnpsoju(this$0.getString(R.string.voiceroom_the_mode_is_currently_not_supported));
                                return;
                            }
                        }
                        Iterable iterable5 = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseBackgroundTypeAdapter).neqsfblt;
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable5, "voiceRoomChooseBackgroundTypeAdapter.data");
                        int i11 = 0;
                        for (Object obj4 : iterable5) {
                            int i12 = i11 + 1;
                            if (i11 < 0) {
                                kotlin.collections.rachnptu.irdyhqob();
                                throw null;
                            }
                            irdhweju.vmkneqpo vmkneqpoVar5 = (irdhweju.vmkneqpo) obj4;
                            if ((vmkneqpoVar5 != null ? kotlin.jvm.internal.cdhnwfbx.vmkneqpo(vmkneqpoVar5.ivramyku(), Boolean.TRUE) : false) && i11 == i3) {
                                return;
                            } else {
                                i11 = i12;
                            }
                        }
                        Iterable iterable6 = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseBackgroundTypeAdapter).neqsfblt;
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable6, "voiceRoomChooseBackgroundTypeAdapter.data");
                        Iterator it4 = iterable6.iterator();
                        while (it4.hasNext()) {
                            ((irdhweju.vmkneqpo) it4.next()).adhwqgfj(Boolean.FALSE);
                        }
                        irdhweju.vmkneqpo vmkneqpoVar6 = (irdhweju.vmkneqpo) voiceRoomChooseBackgroundTypeAdapter.getItem(i3);
                        if (vmkneqpoVar6 != null) {
                            vmkneqpoVar6.adhwqgfj(Boolean.TRUE);
                        }
                        voiceRoomChooseBackgroundTypeAdapter.notifyDataSetChanged();
                        irdhweju.vmkneqpo vmkneqpoVar7 = (irdhweju.vmkneqpo) voiceRoomChooseBackgroundTypeAdapter.getItem(i3);
                        List listAmeqpsol = vmkneqpoVar7 != null ? vmkneqpoVar7.ameqpsol() : null;
                        if (listAmeqpsol != null) {
                            for (RoomBackgroundItemBean roomBackgroundItemBean2 : (Iterable) listAmeqpsol) {
                                if (roomBackgroundItemBean2 != null) {
                                    roomBackgroundItemBean2.cmdkheqj(Boolean.FALSE);
                                }
                            }
                        }
                        irdhweju.vmkneqpo vmkneqpoVar8 = (irdhweju.vmkneqpo) voiceRoomChooseBackgroundTypeAdapter.getItem(i3);
                        if (vmkneqpoVar8 != null ? kotlin.jvm.internal.cdhnwfbx.vmkneqpo(vmkneqpoVar8.cmnpsoju(), Boolean.TRUE) : false) {
                            if (listAmeqpsol != null) {
                                for (Object obj5 : (Iterable) listAmeqpsol) {
                                    RoomBackgroundItemBean roomBackgroundItemBean3 = (RoomBackgroundItemBean) obj5;
                                    if ((roomBackgroundItemBean3 != null && roomBackgroundItemBean3.vrmdykex()) != false) {
                                        obj = obj5;
                                        roomBackgroundItemBean = (RoomBackgroundItemBean) obj;
                                    }
                                }
                                roomBackgroundItemBean = (RoomBackgroundItemBean) obj;
                            }
                            if (roomBackgroundItemBean != null) {
                                roomBackgroundItemBean.cmdkheqj(Boolean.TRUE);
                            }
                        } else {
                            RoomBackgroundItemBean roomBackgroundItemBean4 = listAmeqpsol != null ? (RoomBackgroundItemBean) listAmeqpsol.get(0) : null;
                            if (roomBackgroundItemBean4 != null) {
                                roomBackgroundItemBean4.cmdkheqj(Boolean.TRUE);
                            }
                        }
                        this$0.vrdkhpbx.vmnepjlt(listAmeqpsol);
                        return;
                    default:
                        int i13 = VoiceRoomDebutActivity.cdhnwfbx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        VoiceRoomChooseBackgroundAdapter voiceRoomChooseBackgroundAdapter = this$0.vrdkhpbx;
                        if (i3 == 0 && ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseBackgroundAdapter).neqsfblt.get(0) == null) {
                            SeatsPreviewType.vmkneqpo vmkneqpoVar9 = SeatsPreviewType.cmdkheqj;
                            String strDkqsgfxu3 = this$0.dkqsgfxu();
                            vmkneqpoVar9.getClass();
                            if (SeatsPreviewType.vmkneqpo.vmkneqpo(strDkqsgfxu3) != null) {
                                String strDkqsgfxu4 = this$0.dkqsgfxu();
                                if (SeatsPreviewType.vmkneqpo.vmkneqpo(strDkqsgfxu4) == null) {
                                    mdhnqpfx.ikhwpfjl.cmnpsoju(this$0.getString(R.string.voiceroom_the_mode_is_currently_not_supported));
                                    return;
                                }
                                String strIrcdkpjt = this$0.ircdkpjt(this$0.cmdkheqj);
                                String string = this$0.adynwesg().ameqpsol.getText().toString();
                                imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                                imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/activity/room_set_background_upload").withString("roomCover", strIrcdkpjt).withString("roomName", string).withString("micMode", strDkqsgfxu4).withString("freeMicType", (String) null).navigation();
                                return;
                            }
                        }
                        RoomBackgroundItemBean roomBackgroundItemBean5 = (RoomBackgroundItemBean) voiceRoomChooseBackgroundAdapter.getItem(i3);
                        if (roomBackgroundItemBean5 != null ? kotlin.jvm.internal.cdhnwfbx.vmkneqpo(roomBackgroundItemBean5.vmkneqpo(), Boolean.TRUE) : false) {
                            RoomBackgroundItemBean roomBackgroundItemBean6 = (RoomBackgroundItemBean) voiceRoomChooseBackgroundAdapter.getItem(i3);
                            if (roomBackgroundItemBean6 != null && !roomBackgroundItemBean6.vrmdykex()) {
                                i4 = 1;
                            }
                            if (i4 != 0) {
                                mdhnqpfx.ikhwpfjl.cmnpsoju(this$0.getString(R.string.voiceroom_not_yet_approved_for_review));
                                return;
                            }
                        }
                        Iterable<RoomBackgroundItemBean> iterable7 = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseBackgroundAdapter).neqsfblt;
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable7, "voiceRoomChooseBackgroundAdapter.data");
                        for (RoomBackgroundItemBean roomBackgroundItemBean7 : iterable7) {
                            if (roomBackgroundItemBean7 != null) {
                                roomBackgroundItemBean7.cmdkheqj(Boolean.FALSE);
                            }
                        }
                        RoomBackgroundItemBean roomBackgroundItemBean8 = (RoomBackgroundItemBean) voiceRoomChooseBackgroundAdapter.getItem(i3);
                        if (roomBackgroundItemBean8 != null) {
                            roomBackgroundItemBean8.cmdkheqj(Boolean.TRUE);
                        }
                        voiceRoomChooseBackgroundAdapter.notifyDataSetChanged();
                        return;
                }
            }
        };
        final int i3 = 2;
        ((com.chad.library.adapter.base.vmkneqpo) this.ihpsofjb).irdyhqob = new com.chad.library.adapter.base.vmkneqpo.adhwqgfj(this) { // from class: com.voiceroom.ui.activity.icdkqoxt
            public final /* synthetic */ VoiceRoomDebutActivity ivramyku;

            {
                this.ivramyku = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final void adhwqgfj(com.chad.library.adapter.base.vmkneqpo vmkneqpoVar, View view, int i4) {
                Object obj = null;
                RoomBackgroundItemBean roomBackgroundItemBean = null;
                int i5 = 0;
                VoiceRoomDebutActivity this$0 = this.ivramyku;
                switch (i3) {
                    case 0:
                        int i6 = VoiceRoomDebutActivity.cdhnwfbx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        VoiceRoomChooseMicTypeAdapter voiceRoomChooseMicTypeAdapter = this$0.rmykpgbt;
                        Iterable iterable = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseMicTypeAdapter).neqsfblt;
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable, "voiceRoomChooseMicTypeAdapter.data");
                        int i7 = 0;
                        for (Object obj2 : iterable) {
                            int i8 = i7 + 1;
                            if (i7 < 0) {
                                kotlin.collections.rachnptu.irdyhqob();
                                throw null;
                            }
                            if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(((MicModeWithGroupBean) obj2).rayksgxt(), Boolean.TRUE) && i7 == i4) {
                                return;
                            } else {
                                i7 = i8;
                            }
                        }
                        Iterable iterable2 = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseMicTypeAdapter).neqsfblt;
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable2, "voiceRoomChooseMicTypeAdapter.data");
                        Iterator it = iterable2.iterator();
                        while (it.hasNext()) {
                            ((MicModeWithGroupBean) it.next()).ivramyku(Boolean.FALSE);
                        }
                        MicModeWithGroupBean micModeWithGroupBean = (MicModeWithGroupBean) voiceRoomChooseMicTypeAdapter.getItem(i4);
                        if (micModeWithGroupBean != null) {
                            micModeWithGroupBean.ivramyku(Boolean.TRUE);
                        }
                        voiceRoomChooseMicTypeAdapter.notifyDataSetChanged();
                        MicModeWithGroupBean micModeWithGroupBean2 = (MicModeWithGroupBean) voiceRoomChooseMicTypeAdapter.getItem(i4);
                        List listVmkneqpo = micModeWithGroupBean2 != null ? micModeWithGroupBean2.vmkneqpo() : null;
                        if (listVmkneqpo != null) {
                            Iterator it2 = ((Iterable) listVmkneqpo).iterator();
                            while (it2.hasNext()) {
                                ((MicModeWithGroupBean.MicMode) it2.next()).ikhwpfjl(Boolean.FALSE);
                            }
                        }
                        MicModeWithGroupBean.MicMode micMode = listVmkneqpo != null ? (MicModeWithGroupBean.MicMode) listVmkneqpo.get(0) : null;
                        if (micMode != null) {
                            micMode.ikhwpfjl(Boolean.TRUE);
                        }
                        this$0.rmdnweqx.vmnepjlt(listVmkneqpo);
                        SeatsPreviewType.vmkneqpo vmkneqpoVar2 = SeatsPreviewType.cmdkheqj;
                        String strDkqsgfxu = this$0.dkqsgfxu();
                        vmkneqpoVar2.getClass();
                        if (SeatsPreviewType.vmkneqpo.vmkneqpo(strDkqsgfxu) == null) {
                            this$0.irmysgfb().ikhwpfjl.ihpsofjb((List) this$0.irmysgfb().ikhwpfjl.rayksgxt());
                            return;
                        }
                        return;
                    case 1:
                        int i9 = VoiceRoomDebutActivity.cdhnwfbx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        VoiceRoomChooseMicListAdapter voiceRoomChooseMicListAdapter = this$0.rmdnweqx;
                        Iterable iterable3 = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseMicListAdapter).neqsfblt;
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable3, "voiceRoomChooseMicListAdapter.data");
                        for (Object obj3 : iterable3) {
                            int i10 = i5 + 1;
                            if (i5 < 0) {
                                kotlin.collections.rachnptu.irdyhqob();
                                throw null;
                            }
                            if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(((MicModeWithGroupBean.MicMode) obj3).adhwqgfj(), Boolean.TRUE) && i5 == i4) {
                                return;
                            } else {
                                i5 = i10;
                            }
                        }
                        Iterable iterable4 = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseMicListAdapter).neqsfblt;
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable4, "voiceRoomChooseMicListAdapter.data");
                        Iterator it3 = iterable4.iterator();
                        while (it3.hasNext()) {
                            ((MicModeWithGroupBean.MicMode) it3.next()).ikhwpfjl(Boolean.FALSE);
                        }
                        MicModeWithGroupBean.MicMode micMode2 = (MicModeWithGroupBean.MicMode) voiceRoomChooseMicListAdapter.getItem(i4);
                        if (micMode2 != null) {
                            micMode2.ikhwpfjl(Boolean.TRUE);
                        }
                        voiceRoomChooseMicListAdapter.notifyDataSetChanged();
                        return;
                    case 2:
                        int i11 = VoiceRoomDebutActivity.cdhnwfbx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        VoiceRoomChooseBackgroundTypeAdapter voiceRoomChooseBackgroundTypeAdapter = this$0.ihpsofjb;
                        irdhweju.vmkneqpo vmkneqpoVar3 = (irdhweju.vmkneqpo) voiceRoomChooseBackgroundTypeAdapter.getItem(i4);
                        if (vmkneqpoVar3 != null ? kotlin.jvm.internal.cdhnwfbx.vmkneqpo(vmkneqpoVar3.cmnpsoju(), Boolean.TRUE) : false) {
                            SeatsPreviewType.vmkneqpo vmkneqpoVar4 = SeatsPreviewType.cmdkheqj;
                            String strDkqsgfxu2 = this$0.dkqsgfxu();
                            vmkneqpoVar4.getClass();
                            if (SeatsPreviewType.vmkneqpo.vmkneqpo(strDkqsgfxu2) == null) {
                                mdhnqpfx.ikhwpfjl.cmnpsoju(this$0.getString(R.string.voiceroom_the_mode_is_currently_not_supported));
                                return;
                            }
                        }
                        Iterable iterable5 = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseBackgroundTypeAdapter).neqsfblt;
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable5, "voiceRoomChooseBackgroundTypeAdapter.data");
                        int i12 = 0;
                        for (Object obj4 : iterable5) {
                            int i13 = i12 + 1;
                            if (i12 < 0) {
                                kotlin.collections.rachnptu.irdyhqob();
                                throw null;
                            }
                            irdhweju.vmkneqpo vmkneqpoVar5 = (irdhweju.vmkneqpo) obj4;
                            if ((vmkneqpoVar5 != null ? kotlin.jvm.internal.cdhnwfbx.vmkneqpo(vmkneqpoVar5.ivramyku(), Boolean.TRUE) : false) && i12 == i4) {
                                return;
                            } else {
                                i12 = i13;
                            }
                        }
                        Iterable iterable6 = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseBackgroundTypeAdapter).neqsfblt;
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable6, "voiceRoomChooseBackgroundTypeAdapter.data");
                        Iterator it4 = iterable6.iterator();
                        while (it4.hasNext()) {
                            ((irdhweju.vmkneqpo) it4.next()).adhwqgfj(Boolean.FALSE);
                        }
                        irdhweju.vmkneqpo vmkneqpoVar6 = (irdhweju.vmkneqpo) voiceRoomChooseBackgroundTypeAdapter.getItem(i4);
                        if (vmkneqpoVar6 != null) {
                            vmkneqpoVar6.adhwqgfj(Boolean.TRUE);
                        }
                        voiceRoomChooseBackgroundTypeAdapter.notifyDataSetChanged();
                        irdhweju.vmkneqpo vmkneqpoVar7 = (irdhweju.vmkneqpo) voiceRoomChooseBackgroundTypeAdapter.getItem(i4);
                        List listAmeqpsol = vmkneqpoVar7 != null ? vmkneqpoVar7.ameqpsol() : null;
                        if (listAmeqpsol != null) {
                            for (RoomBackgroundItemBean roomBackgroundItemBean2 : (Iterable) listAmeqpsol) {
                                if (roomBackgroundItemBean2 != null) {
                                    roomBackgroundItemBean2.cmdkheqj(Boolean.FALSE);
                                }
                            }
                        }
                        irdhweju.vmkneqpo vmkneqpoVar8 = (irdhweju.vmkneqpo) voiceRoomChooseBackgroundTypeAdapter.getItem(i4);
                        if (vmkneqpoVar8 != null ? kotlin.jvm.internal.cdhnwfbx.vmkneqpo(vmkneqpoVar8.cmnpsoju(), Boolean.TRUE) : false) {
                            if (listAmeqpsol != null) {
                                for (Object obj5 : (Iterable) listAmeqpsol) {
                                    RoomBackgroundItemBean roomBackgroundItemBean3 = (RoomBackgroundItemBean) obj5;
                                    if ((roomBackgroundItemBean3 != null && roomBackgroundItemBean3.vrmdykex()) != false) {
                                        obj = obj5;
                                        roomBackgroundItemBean = (RoomBackgroundItemBean) obj;
                                    }
                                }
                                roomBackgroundItemBean = (RoomBackgroundItemBean) obj;
                            }
                            if (roomBackgroundItemBean != null) {
                                roomBackgroundItemBean.cmdkheqj(Boolean.TRUE);
                            }
                        } else {
                            RoomBackgroundItemBean roomBackgroundItemBean4 = listAmeqpsol != null ? (RoomBackgroundItemBean) listAmeqpsol.get(0) : null;
                            if (roomBackgroundItemBean4 != null) {
                                roomBackgroundItemBean4.cmdkheqj(Boolean.TRUE);
                            }
                        }
                        this$0.vrdkhpbx.vmnepjlt(listAmeqpsol);
                        return;
                    default:
                        int i14 = VoiceRoomDebutActivity.cdhnwfbx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        VoiceRoomChooseBackgroundAdapter voiceRoomChooseBackgroundAdapter = this$0.vrdkhpbx;
                        if (i4 == 0 && ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseBackgroundAdapter).neqsfblt.get(0) == null) {
                            SeatsPreviewType.vmkneqpo vmkneqpoVar9 = SeatsPreviewType.cmdkheqj;
                            String strDkqsgfxu3 = this$0.dkqsgfxu();
                            vmkneqpoVar9.getClass();
                            if (SeatsPreviewType.vmkneqpo.vmkneqpo(strDkqsgfxu3) != null) {
                                String strDkqsgfxu4 = this$0.dkqsgfxu();
                                if (SeatsPreviewType.vmkneqpo.vmkneqpo(strDkqsgfxu4) == null) {
                                    mdhnqpfx.ikhwpfjl.cmnpsoju(this$0.getString(R.string.voiceroom_the_mode_is_currently_not_supported));
                                    return;
                                }
                                String strIrcdkpjt = this$0.ircdkpjt(this$0.cmdkheqj);
                                String string = this$0.adynwesg().ameqpsol.getText().toString();
                                imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                                imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/activity/room_set_background_upload").withString("roomCover", strIrcdkpjt).withString("roomName", string).withString("micMode", strDkqsgfxu4).withString("freeMicType", (String) null).navigation();
                                return;
                            }
                        }
                        RoomBackgroundItemBean roomBackgroundItemBean5 = (RoomBackgroundItemBean) voiceRoomChooseBackgroundAdapter.getItem(i4);
                        if (roomBackgroundItemBean5 != null ? kotlin.jvm.internal.cdhnwfbx.vmkneqpo(roomBackgroundItemBean5.vmkneqpo(), Boolean.TRUE) : false) {
                            RoomBackgroundItemBean roomBackgroundItemBean6 = (RoomBackgroundItemBean) voiceRoomChooseBackgroundAdapter.getItem(i4);
                            if (roomBackgroundItemBean6 != null && !roomBackgroundItemBean6.vrmdykex()) {
                                i5 = 1;
                            }
                            if (i5 != 0) {
                                mdhnqpfx.ikhwpfjl.cmnpsoju(this$0.getString(R.string.voiceroom_not_yet_approved_for_review));
                                return;
                            }
                        }
                        Iterable<RoomBackgroundItemBean> iterable7 = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseBackgroundAdapter).neqsfblt;
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable7, "voiceRoomChooseBackgroundAdapter.data");
                        for (RoomBackgroundItemBean roomBackgroundItemBean7 : iterable7) {
                            if (roomBackgroundItemBean7 != null) {
                                roomBackgroundItemBean7.cmdkheqj(Boolean.FALSE);
                            }
                        }
                        RoomBackgroundItemBean roomBackgroundItemBean8 = (RoomBackgroundItemBean) voiceRoomChooseBackgroundAdapter.getItem(i4);
                        if (roomBackgroundItemBean8 != null) {
                            roomBackgroundItemBean8.cmdkheqj(Boolean.TRUE);
                        }
                        voiceRoomChooseBackgroundAdapter.notifyDataSetChanged();
                        return;
                }
            }
        };
        final int i4 = 3;
        ((com.chad.library.adapter.base.vmkneqpo) this.vrdkhpbx).irdyhqob = new com.chad.library.adapter.base.vmkneqpo.adhwqgfj(this) { // from class: com.voiceroom.ui.activity.icdkqoxt
            public final /* synthetic */ VoiceRoomDebutActivity ivramyku;

            {
                this.ivramyku = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final void adhwqgfj(com.chad.library.adapter.base.vmkneqpo vmkneqpoVar, View view, int i5) {
                Object obj = null;
                RoomBackgroundItemBean roomBackgroundItemBean = null;
                int i6 = 0;
                VoiceRoomDebutActivity this$0 = this.ivramyku;
                switch (i4) {
                    case 0:
                        int i7 = VoiceRoomDebutActivity.cdhnwfbx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        VoiceRoomChooseMicTypeAdapter voiceRoomChooseMicTypeAdapter = this$0.rmykpgbt;
                        Iterable iterable = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseMicTypeAdapter).neqsfblt;
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable, "voiceRoomChooseMicTypeAdapter.data");
                        int i8 = 0;
                        for (Object obj2 : iterable) {
                            int i9 = i8 + 1;
                            if (i8 < 0) {
                                kotlin.collections.rachnptu.irdyhqob();
                                throw null;
                            }
                            if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(((MicModeWithGroupBean) obj2).rayksgxt(), Boolean.TRUE) && i8 == i5) {
                                return;
                            } else {
                                i8 = i9;
                            }
                        }
                        Iterable iterable2 = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseMicTypeAdapter).neqsfblt;
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable2, "voiceRoomChooseMicTypeAdapter.data");
                        Iterator it = iterable2.iterator();
                        while (it.hasNext()) {
                            ((MicModeWithGroupBean) it.next()).ivramyku(Boolean.FALSE);
                        }
                        MicModeWithGroupBean micModeWithGroupBean = (MicModeWithGroupBean) voiceRoomChooseMicTypeAdapter.getItem(i5);
                        if (micModeWithGroupBean != null) {
                            micModeWithGroupBean.ivramyku(Boolean.TRUE);
                        }
                        voiceRoomChooseMicTypeAdapter.notifyDataSetChanged();
                        MicModeWithGroupBean micModeWithGroupBean2 = (MicModeWithGroupBean) voiceRoomChooseMicTypeAdapter.getItem(i5);
                        List listVmkneqpo = micModeWithGroupBean2 != null ? micModeWithGroupBean2.vmkneqpo() : null;
                        if (listVmkneqpo != null) {
                            Iterator it2 = ((Iterable) listVmkneqpo).iterator();
                            while (it2.hasNext()) {
                                ((MicModeWithGroupBean.MicMode) it2.next()).ikhwpfjl(Boolean.FALSE);
                            }
                        }
                        MicModeWithGroupBean.MicMode micMode = listVmkneqpo != null ? (MicModeWithGroupBean.MicMode) listVmkneqpo.get(0) : null;
                        if (micMode != null) {
                            micMode.ikhwpfjl(Boolean.TRUE);
                        }
                        this$0.rmdnweqx.vmnepjlt(listVmkneqpo);
                        SeatsPreviewType.vmkneqpo vmkneqpoVar2 = SeatsPreviewType.cmdkheqj;
                        String strDkqsgfxu = this$0.dkqsgfxu();
                        vmkneqpoVar2.getClass();
                        if (SeatsPreviewType.vmkneqpo.vmkneqpo(strDkqsgfxu) == null) {
                            this$0.irmysgfb().ikhwpfjl.ihpsofjb((List) this$0.irmysgfb().ikhwpfjl.rayksgxt());
                            return;
                        }
                        return;
                    case 1:
                        int i10 = VoiceRoomDebutActivity.cdhnwfbx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        VoiceRoomChooseMicListAdapter voiceRoomChooseMicListAdapter = this$0.rmdnweqx;
                        Iterable iterable3 = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseMicListAdapter).neqsfblt;
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable3, "voiceRoomChooseMicListAdapter.data");
                        for (Object obj3 : iterable3) {
                            int i11 = i6 + 1;
                            if (i6 < 0) {
                                kotlin.collections.rachnptu.irdyhqob();
                                throw null;
                            }
                            if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(((MicModeWithGroupBean.MicMode) obj3).adhwqgfj(), Boolean.TRUE) && i6 == i5) {
                                return;
                            } else {
                                i6 = i11;
                            }
                        }
                        Iterable iterable4 = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseMicListAdapter).neqsfblt;
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable4, "voiceRoomChooseMicListAdapter.data");
                        Iterator it3 = iterable4.iterator();
                        while (it3.hasNext()) {
                            ((MicModeWithGroupBean.MicMode) it3.next()).ikhwpfjl(Boolean.FALSE);
                        }
                        MicModeWithGroupBean.MicMode micMode2 = (MicModeWithGroupBean.MicMode) voiceRoomChooseMicListAdapter.getItem(i5);
                        if (micMode2 != null) {
                            micMode2.ikhwpfjl(Boolean.TRUE);
                        }
                        voiceRoomChooseMicListAdapter.notifyDataSetChanged();
                        return;
                    case 2:
                        int i12 = VoiceRoomDebutActivity.cdhnwfbx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        VoiceRoomChooseBackgroundTypeAdapter voiceRoomChooseBackgroundTypeAdapter = this$0.ihpsofjb;
                        irdhweju.vmkneqpo vmkneqpoVar3 = (irdhweju.vmkneqpo) voiceRoomChooseBackgroundTypeAdapter.getItem(i5);
                        if (vmkneqpoVar3 != null ? kotlin.jvm.internal.cdhnwfbx.vmkneqpo(vmkneqpoVar3.cmnpsoju(), Boolean.TRUE) : false) {
                            SeatsPreviewType.vmkneqpo vmkneqpoVar4 = SeatsPreviewType.cmdkheqj;
                            String strDkqsgfxu2 = this$0.dkqsgfxu();
                            vmkneqpoVar4.getClass();
                            if (SeatsPreviewType.vmkneqpo.vmkneqpo(strDkqsgfxu2) == null) {
                                mdhnqpfx.ikhwpfjl.cmnpsoju(this$0.getString(R.string.voiceroom_the_mode_is_currently_not_supported));
                                return;
                            }
                        }
                        Iterable iterable5 = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseBackgroundTypeAdapter).neqsfblt;
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable5, "voiceRoomChooseBackgroundTypeAdapter.data");
                        int i13 = 0;
                        for (Object obj4 : iterable5) {
                            int i14 = i13 + 1;
                            if (i13 < 0) {
                                kotlin.collections.rachnptu.irdyhqob();
                                throw null;
                            }
                            irdhweju.vmkneqpo vmkneqpoVar5 = (irdhweju.vmkneqpo) obj4;
                            if ((vmkneqpoVar5 != null ? kotlin.jvm.internal.cdhnwfbx.vmkneqpo(vmkneqpoVar5.ivramyku(), Boolean.TRUE) : false) && i13 == i5) {
                                return;
                            } else {
                                i13 = i14;
                            }
                        }
                        Iterable iterable6 = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseBackgroundTypeAdapter).neqsfblt;
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable6, "voiceRoomChooseBackgroundTypeAdapter.data");
                        Iterator it4 = iterable6.iterator();
                        while (it4.hasNext()) {
                            ((irdhweju.vmkneqpo) it4.next()).adhwqgfj(Boolean.FALSE);
                        }
                        irdhweju.vmkneqpo vmkneqpoVar6 = (irdhweju.vmkneqpo) voiceRoomChooseBackgroundTypeAdapter.getItem(i5);
                        if (vmkneqpoVar6 != null) {
                            vmkneqpoVar6.adhwqgfj(Boolean.TRUE);
                        }
                        voiceRoomChooseBackgroundTypeAdapter.notifyDataSetChanged();
                        irdhweju.vmkneqpo vmkneqpoVar7 = (irdhweju.vmkneqpo) voiceRoomChooseBackgroundTypeAdapter.getItem(i5);
                        List listAmeqpsol = vmkneqpoVar7 != null ? vmkneqpoVar7.ameqpsol() : null;
                        if (listAmeqpsol != null) {
                            for (RoomBackgroundItemBean roomBackgroundItemBean2 : (Iterable) listAmeqpsol) {
                                if (roomBackgroundItemBean2 != null) {
                                    roomBackgroundItemBean2.cmdkheqj(Boolean.FALSE);
                                }
                            }
                        }
                        irdhweju.vmkneqpo vmkneqpoVar8 = (irdhweju.vmkneqpo) voiceRoomChooseBackgroundTypeAdapter.getItem(i5);
                        if (vmkneqpoVar8 != null ? kotlin.jvm.internal.cdhnwfbx.vmkneqpo(vmkneqpoVar8.cmnpsoju(), Boolean.TRUE) : false) {
                            if (listAmeqpsol != null) {
                                for (Object obj5 : (Iterable) listAmeqpsol) {
                                    RoomBackgroundItemBean roomBackgroundItemBean3 = (RoomBackgroundItemBean) obj5;
                                    if ((roomBackgroundItemBean3 != null && roomBackgroundItemBean3.vrmdykex()) != false) {
                                        obj = obj5;
                                        roomBackgroundItemBean = (RoomBackgroundItemBean) obj;
                                    }
                                }
                                roomBackgroundItemBean = (RoomBackgroundItemBean) obj;
                            }
                            if (roomBackgroundItemBean != null) {
                                roomBackgroundItemBean.cmdkheqj(Boolean.TRUE);
                            }
                        } else {
                            RoomBackgroundItemBean roomBackgroundItemBean4 = listAmeqpsol != null ? (RoomBackgroundItemBean) listAmeqpsol.get(0) : null;
                            if (roomBackgroundItemBean4 != null) {
                                roomBackgroundItemBean4.cmdkheqj(Boolean.TRUE);
                            }
                        }
                        this$0.vrdkhpbx.vmnepjlt(listAmeqpsol);
                        return;
                    default:
                        int i15 = VoiceRoomDebutActivity.cdhnwfbx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        VoiceRoomChooseBackgroundAdapter voiceRoomChooseBackgroundAdapter = this$0.vrdkhpbx;
                        if (i5 == 0 && ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseBackgroundAdapter).neqsfblt.get(0) == null) {
                            SeatsPreviewType.vmkneqpo vmkneqpoVar9 = SeatsPreviewType.cmdkheqj;
                            String strDkqsgfxu3 = this$0.dkqsgfxu();
                            vmkneqpoVar9.getClass();
                            if (SeatsPreviewType.vmkneqpo.vmkneqpo(strDkqsgfxu3) != null) {
                                String strDkqsgfxu4 = this$0.dkqsgfxu();
                                if (SeatsPreviewType.vmkneqpo.vmkneqpo(strDkqsgfxu4) == null) {
                                    mdhnqpfx.ikhwpfjl.cmnpsoju(this$0.getString(R.string.voiceroom_the_mode_is_currently_not_supported));
                                    return;
                                }
                                String strIrcdkpjt = this$0.ircdkpjt(this$0.cmdkheqj);
                                String string = this$0.adynwesg().ameqpsol.getText().toString();
                                imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                                imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/activity/room_set_background_upload").withString("roomCover", strIrcdkpjt).withString("roomName", string).withString("micMode", strDkqsgfxu4).withString("freeMicType", (String) null).navigation();
                                return;
                            }
                        }
                        RoomBackgroundItemBean roomBackgroundItemBean5 = (RoomBackgroundItemBean) voiceRoomChooseBackgroundAdapter.getItem(i5);
                        if (roomBackgroundItemBean5 != null ? kotlin.jvm.internal.cdhnwfbx.vmkneqpo(roomBackgroundItemBean5.vmkneqpo(), Boolean.TRUE) : false) {
                            RoomBackgroundItemBean roomBackgroundItemBean6 = (RoomBackgroundItemBean) voiceRoomChooseBackgroundAdapter.getItem(i5);
                            if (roomBackgroundItemBean6 != null && !roomBackgroundItemBean6.vrmdykex()) {
                                i6 = 1;
                            }
                            if (i6 != 0) {
                                mdhnqpfx.ikhwpfjl.cmnpsoju(this$0.getString(R.string.voiceroom_not_yet_approved_for_review));
                                return;
                            }
                        }
                        Iterable<RoomBackgroundItemBean> iterable7 = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseBackgroundAdapter).neqsfblt;
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable7, "voiceRoomChooseBackgroundAdapter.data");
                        for (RoomBackgroundItemBean roomBackgroundItemBean7 : iterable7) {
                            if (roomBackgroundItemBean7 != null) {
                                roomBackgroundItemBean7.cmdkheqj(Boolean.FALSE);
                            }
                        }
                        RoomBackgroundItemBean roomBackgroundItemBean8 = (RoomBackgroundItemBean) voiceRoomChooseBackgroundAdapter.getItem(i5);
                        if (roomBackgroundItemBean8 != null) {
                            roomBackgroundItemBean8.cmdkheqj(Boolean.TRUE);
                        }
                        voiceRoomChooseBackgroundAdapter.notifyDataSetChanged();
                        return;
                }
            }
        };
    }
}