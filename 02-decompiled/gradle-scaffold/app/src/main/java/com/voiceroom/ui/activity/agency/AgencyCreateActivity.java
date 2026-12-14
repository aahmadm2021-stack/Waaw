package com.voiceroom.ui.activity.agency;

import com.bufallobill.pikatburungributmerdu.R;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.iramdesf;
import com.example.common.utils.rcmdsgjl;
import com.example.common.widget.RoundImageView;
import com.voiceroom.base.BaseActivity;
import com.voiceroom.ui.activity.rweobxtu;
import com.voiceroom.ui.adapter.AgencyCountryAdapter;
import com.voiceroom.ui.viewmodel.ApplyAgencyViewModel;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ircmdwst;
import org.json.JSONException;
import rcmqpgjt.imynwpfb;
import rykwsojt.myweqsfj;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Agency / Agent / Celebrity Role
 * Detected Roles: Agency / Agent / Celebrity / Official
 * Domain Role Signals: voiceroom
 */

public final class AgencyCreateActivity extends BaseActivity<myweqsfj> {
    public static final /* synthetic */ int vrdkhpbx = 0;
    public String cmdkheqj;
    public boolean ihpsofjb;
    public final kotlin.rayksgxt irdyhqob = kotlin.ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<AgencyCountryAdapter>() { // from class: com.voiceroom.ui.activity.agency.AgencyCreateActivity$countryListAdapter$2
        @Override // irckwqgf.vmkneqpo
        public final AgencyCountryAdapter invoke() {
            return new AgencyCountryAdapter();
        }
    });
    public String rmdnweqx;
    public String rmykpgbt;
    public final ViewModelLazy vrmdykex;

    public static final class ivramyku implements neqsfblt, kotlin.jvm.internal.ihpsofjb {
        public final /* synthetic */ irckwqgf.rmykpgbt vmkneqpo;

        public ivramyku(irckwqgf.rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof neqsfblt) || !(obj instanceof kotlin.jvm.internal.ihpsofjb)) {
                return false;
            }
            return cdhnwfbx.vmkneqpo(this.vmkneqpo, ((kotlin.jvm.internal.ihpsofjb) obj).vmkneqpo());
        }

        public final int hashCode() {
            return this.vmkneqpo.hashCode();
        }

        @Override // kotlin.jvm.internal.ihpsofjb
        public final kotlin.cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    public static final class rayksgxt {
        public rayksgxt() {
        }
    }

    public AgencyCreateActivity() {
        final irckwqgf.vmkneqpo vmkneqpoVar = null;
        this.vrmdykex = new ViewModelLazy(ircmdwst.vmkneqpo(ApplyAgencyViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.activity.agency.AgencyCreateActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.activity.agency.AgencyCreateActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.voiceroom.ui.activity.agency.AgencyCreateActivity$special$$inlined$viewModels$default$3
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

    public static final void dkqsgfxu(AgencyCreateActivity agencyCreateActivity) {
        if (agencyCreateActivity.cmdkheqj == null) {
            agencyCreateActivity.adynwesg().cmnpsoju.setEnabled(false);
            return;
        }
        if (agencyCreateActivity.adynwesg().vrdkhpbx.getText().toString().length() == 0) {
            agencyCreateActivity.adynwesg().cmnpsoju.setEnabled(false);
            return;
        }
        if (agencyCreateActivity.adynwesg().rmdnweqx.getText().toString().length() == 0) {
            agencyCreateActivity.adynwesg().cmnpsoju.setEnabled(false);
            return;
        }
        if (agencyCreateActivity.adynwesg().cdhnwfbx.getText().toString().length() == 0) {
            agencyCreateActivity.adynwesg().cmnpsoju.setEnabled(false);
            return;
        }
        if (agencyCreateActivity.rmdnweqx == null) {
            agencyCreateActivity.adynwesg().cmnpsoju.setEnabled(false);
        } else if (agencyCreateActivity.rmykpgbt == null) {
            agencyCreateActivity.adynwesg().cmnpsoju.setEnabled(false);
        } else {
            agencyCreateActivity.adynwesg().cmnpsoju.setEnabled(true);
        }
    }

    public final void ircdkpjt(boolean z) {
        this.ihpsofjb = z;
        if (z) {
            adynwesg().rcmdsgjl.setVisibility(0);
            adynwesg().ircmdwst.setSelected(true);
        } else {
            adynwesg().rcmdsgjl.setVisibility(8);
            adynwesg().ircmdwst.setSelected(false);
        }
    }

    public final void irmysgfb(rmwflxtu.cmnpsoju cmnpsojuVar) {
        if (cmnpsojuVar != null) {
            adynwesg().rachnptu.setText("+" + cmnpsojuVar.cmnpsoju);
            rcmdsgjl.ikhwpfjl(adynwesg().myweqsfj, Integer.valueOf(cmnpsojuVar.adhwqgfj), iramdesf.vmkneqpo((float) 24), iramdesf.vmkneqpo((float) 18), (Integer) null, Integer.valueOf(iramdesf.vmkneqpo((float) 3)), false, 4048);
            ircdkpjt(false);
        }
    }

    @Override // com.voiceroom.base.BaseActivity
    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_activity_agency_create, (ViewGroup) null, false);
        int i = R.id.apply;
        TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.apply, constraintLayoutInflate);
        if (textViewIcdkqoxt != null) {
            i = R.id.bg_idCard;
            View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bg_idCard, constraintLayoutInflate);
            if (viewIcdkqoxt != null) {
                i = R.id.bg_invite;
                View viewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bg_invite, constraintLayoutInflate);
                if (viewIcdkqoxt2 != null) {
                    i = R.id.bg_phone;
                    View viewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bg_phone, constraintLayoutInflate);
                    if (viewIcdkqoxt3 != null) {
                        i = R.id.centerGuide;
                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.centerGuide, constraintLayoutInflate) != null) {
                            i = R.id.cover;
                            RoundImageView roundImageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cover, constraintLayoutInflate);
                            if (roundImageViewIcdkqoxt != null) {
                                i = R.id.idBottom;
                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.idBottom, constraintLayoutInflate) != null) {
                                    i = R.id.idCardBackDel;
                                    ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.idCardBackDel, constraintLayoutInflate);
                                    if (imageViewIcdkqoxt != null) {
                                        i = R.id.idCardBackImg;
                                        RoundImageView roundImageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.idCardBackImg, constraintLayoutInflate);
                                        if (roundImageViewIcdkqoxt2 != null) {
                                            i = R.id.idCardBackText;
                                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.idCardBackText, constraintLayoutInflate) != null) {
                                                i = R.id.idCardFrontDel;
                                                ImageView imageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.idCardFrontDel, constraintLayoutInflate);
                                                if (imageViewIcdkqoxt2 != null) {
                                                    i = R.id.idCardFrontImg;
                                                    RoundImageView roundImageViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.idCardFrontImg, constraintLayoutInflate);
                                                    if (roundImageViewIcdkqoxt3 != null) {
                                                        i = R.id.idCardFrontText;
                                                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.idCardFrontText, constraintLayoutInflate) != null) {
                                                            i = R.id.idCardTips;
                                                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.idCardTips, constraintLayoutInflate) != null) {
                                                                i = R.id.idCardTitle;
                                                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.idCardTitle, constraintLayoutInflate) != null) {
                                                                    i = R.id.idIcon;
                                                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.idIcon, constraintLayoutInflate) != null) {
                                                                        i = R.id.introduction;
                                                                        EditText editTextIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.introduction, constraintLayoutInflate);
                                                                        if (editTextIcdkqoxt != null) {
                                                                            i = R.id.introductionSize;
                                                                            TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.introductionSize, constraintLayoutInflate);
                                                                            if (textViewIcdkqoxt2 != null) {
                                                                                i = R.id.invite;
                                                                                EditText editTextIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.invite, constraintLayoutInflate);
                                                                                if (editTextIcdkqoxt2 != null) {
                                                                                    i = R.id.inviteTitle;
                                                                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.inviteTitle, constraintLayoutInflate) != null) {
                                                                                        i = R.id.name;
                                                                                        EditText editTextIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.name, constraintLayoutInflate);
                                                                                        if (editTextIcdkqoxt3 != null) {
                                                                                            i = R.id.nameSize;
                                                                                            TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.nameSize, constraintLayoutInflate);
                                                                                            if (textViewIcdkqoxt3 != null) {
                                                                                                i = R.id.phone;
                                                                                                EditText editTextIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.phone, constraintLayoutInflate);
                                                                                                if (editTextIcdkqoxt4 != null) {
                                                                                                    i = R.id.phoneCode;
                                                                                                    TextView textViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.phoneCode, constraintLayoutInflate);
                                                                                                    if (textViewIcdkqoxt4 != null) {
                                                                                                        i = R.id.phoneCodeChoose;
                                                                                                        ImageView imageViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.phoneCodeChoose, constraintLayoutInflate);
                                                                                                        if (imageViewIcdkqoxt3 != null) {
                                                                                                            i = R.id.phoneCodeCountry;
                                                                                                            RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.phoneCodeCountry, constraintLayoutInflate);
                                                                                                            if (recyclerViewIcdkqoxt != null) {
                                                                                                                i = R.id.phoneCodeImg;
                                                                                                                ImageView imageViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.phoneCodeImg, constraintLayoutInflate);
                                                                                                                if (imageViewIcdkqoxt4 != null) {
                                                                                                                    i = R.id.phoneCodeLin;
                                                                                                                    ConstraintLayout constraintLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.phoneCodeLin, constraintLayoutInflate);
                                                                                                                    if (constraintLayoutIcdkqoxt != null) {
                                                                                                                        i = R.id.phoneTitle;
                                                                                                                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.phoneTitle, constraintLayoutInflate) != null) {
                                                                                                                            i = R.id.scrollView;
                                                                                                                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.scrollView, constraintLayoutInflate) != null) {
                                                                                                                                i = R.id.titleBar;
                                                                                                                                View viewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.titleBar, constraintLayoutInflate);
                                                                                                                                if (viewIcdkqoxt4 != null) {
                                                                                                                                    akeqsjxt.cmnpsoju cmnpsojuVarVmkneqpo = akeqsjxt.cmnpsoju.vmkneqpo(viewIcdkqoxt4);
                                                                                                                                    i = R.id.tv_voice_room_agency_edit_agency_introduction;
                                                                                                                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_agency_edit_agency_introduction, constraintLayoutInflate) != null) {
                                                                                                                                        i = R.id.tv_voice_room_agency_edit_agency_name;
                                                                                                                                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_agency_edit_agency_name, constraintLayoutInflate) != null) {
                                                                                                                                            i = R.id.v_select_change_helper;
                                                                                                                                            View viewIcdkqoxt5 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.v_select_change_helper, constraintLayoutInflate);
                                                                                                                                            if (viewIcdkqoxt5 != null) {
                                                                                                                                                i = R.id.v_space_min_height;
                                                                                                                                                View viewIcdkqoxt6 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.v_space_min_height, constraintLayoutInflate);
                                                                                                                                                if (viewIcdkqoxt6 != null) {
                                                                                                                                                    i = R.id.view_agency_desc;
                                                                                                                                                    View viewIcdkqoxt7 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.view_agency_desc, constraintLayoutInflate);
                                                                                                                                                    if (viewIcdkqoxt7 != null) {
                                                                                                                                                        i = R.id.view_agency_name;
                                                                                                                                                        View viewIcdkqoxt8 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.view_agency_name, constraintLayoutInflate);
                                                                                                                                                        if (viewIcdkqoxt8 != null) {
                                                                                                                                                            return new myweqsfj(constraintLayoutInflate, textViewIcdkqoxt, viewIcdkqoxt, viewIcdkqoxt2, viewIcdkqoxt3, roundImageViewIcdkqoxt, imageViewIcdkqoxt, roundImageViewIcdkqoxt2, imageViewIcdkqoxt2, roundImageViewIcdkqoxt3, editTextIcdkqoxt, textViewIcdkqoxt2, editTextIcdkqoxt2, editTextIcdkqoxt3, textViewIcdkqoxt3, editTextIcdkqoxt4, textViewIcdkqoxt4, imageViewIcdkqoxt3, recyclerViewIcdkqoxt, imageViewIcdkqoxt4, constraintLayoutIcdkqoxt, cmnpsojuVarVmkneqpo, viewIcdkqoxt5, viewIcdkqoxt6, viewIcdkqoxt7, viewIcdkqoxt8);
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
    public final void rkepsjbu() throws JSONException, IOException {
        vcdkgjlt();
        akeqsjxt.cmnpsoju cmnpsojuVar = adynwesg().rmkwqpsb;
        ImageView imageView = cmnpsojuVar.adhwqgfj;
        imageView.setImageResource(R.mipmap.icon_white_back);
        TextView textView = cmnpsojuVar.cmnpsoju;
        textView.setTextColor(-1);
        textView.setText(getString(R.string.voiceroom_agency_create_agency));
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(imageView, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyCreateActivity$initView$1$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                this.rayksgxt.finish();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        rmwflxtu.cmnpsoju.cmnpsoju(this);
        kotlin.rayksgxt rayksgxtVar = this.irdyhqob;
        ((AgencyCountryAdapter) rayksgxtVar.getValue()).vmnepjlt(new ArrayList(rmwflxtu.cmnpsoju.ikhwpfjl));
        irmysgfb((rmwflxtu.cmnpsoju) ((AgencyCountryAdapter) rayksgxtVar.getValue()).getItem(0));
        myweqsfj myweqsfjVarAdynwesg = adynwesg();
        myweqsfjVarAdynwesg.rcmdsgjl.setLayoutManager(new LinearLayoutManager(this));
        adynwesg().rcmdsgjl.setAdapter((AgencyCountryAdapter) rayksgxtVar.getValue());
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void vrahqpbl() {
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(adynwesg().adhwqgfj, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyCreateActivity$initListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                final AgencyCreateActivity agencyCreateActivity = this.rayksgxt;
                com.example.common.utils.pictureSelector.cmdkheqj.cmnpsoju(agencyCreateActivity, 1, false, 1, (ArrayList) null, false, false, 0.0f, 0.0f, 400, 400, new com.example.common.utils.pictureSelector.irdyhqob<com.example.common.utils.pictureSelector.ivramyku>() { // from class: com.voiceroom.ui.activity.agency.AgencyCreateActivity$initListener$1.1
                    /* JADX WARN: Multi-variable type inference failed */
                    public final void ameqpsol(ArrayList<com.example.common.utils.pictureSelector.ivramyku> arrayList) {
                        com.example.common.utils.pictureSelector.ivramyku ivramykuVar = (com.example.common.utils.pictureSelector.ivramyku) kotlin.collections.neqsfblt.rmkwqpsb(arrayList);
                        if (ivramykuVar == null) {
                            return;
                        }
                        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                        ref$ObjectRef.rayksgxt = ivramykuVar.cdhnwfbx ? ivramykuVar.rayksgxt : ivramykuVar.cmnpsoju;
                        AgencyCreateActivity agencyCreateActivity2 = agencyCreateActivity;
                        agencyCreateActivity2.rmykpgbt(true);
                        kotlinx.coroutines.iramdesf.cdhnwfbx(androidx.lifecycle.irdyhqob.ameqpsol(agencyCreateActivity2), null, null, new AgencyCreateActivity$initListener$1$1$onResult$1(ref$ObjectRef, agencyCreateActivity2, null), 3);
                    }

                    public final void vmkneqpo() {
                    }
                }, 29632);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        adynwesg().vrdkhpbx.addTextChangedListener(new vmkneqpo());
        adynwesg().rmdnweqx.addTextChangedListener(new cmnpsoju());
        myweqsfj myweqsfjVarAdynwesg = adynwesg();
        myweqsfjVarAdynwesg.rmdnweqx.setOnTouchListener(new rweobxtu(1));
        adynwesg().cdhnwfbx.addTextChangedListener(new ameqpsol());
        ((AgencyCountryAdapter) this.irdyhqob.getValue()).iramdesf = new rayksgxt();
        myweqsfj myweqsfjVarAdynwesg2 = adynwesg();
        myweqsfjVarAdynwesg2.icdkqoxt.setOnClickListener(new irdyhqob(this, 2));
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(adynwesg().cmdkheqj, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyCreateActivity$initListener$8
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                final AgencyCreateActivity agencyCreateActivity = this.rayksgxt;
                com.example.common.utils.pictureSelector.cmdkheqj.cmnpsoju(agencyCreateActivity, 1, false, 1, (ArrayList) null, true, true, 0.0f, 0.0f, (Integer) null, (Integer) null, new com.example.common.utils.pictureSelector.irdyhqob<com.example.common.utils.pictureSelector.ivramyku>() { // from class: com.voiceroom.ui.activity.agency.AgencyCreateActivity$initListener$8.1
                    /* JADX WARN: Multi-variable type inference failed */
                    public final void ameqpsol(ArrayList<com.example.common.utils.pictureSelector.ivramyku> arrayList) {
                        com.example.common.utils.pictureSelector.ivramyku ivramykuVar = (com.example.common.utils.pictureSelector.ivramyku) kotlin.collections.neqsfblt.rmkwqpsb(arrayList);
                        if (ivramykuVar == null) {
                            return;
                        }
                        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                        ref$ObjectRef.rayksgxt = ivramykuVar.cdhnwfbx ? ivramykuVar.rayksgxt : ivramykuVar.cmnpsoju;
                        AgencyCreateActivity agencyCreateActivity2 = agencyCreateActivity;
                        agencyCreateActivity2.rmykpgbt(true);
                        kotlinx.coroutines.iramdesf.cdhnwfbx(androidx.lifecycle.irdyhqob.ameqpsol(agencyCreateActivity2), null, null, new AgencyCreateActivity$initListener$8$1$onResult$1(ref$ObjectRef, agencyCreateActivity2, null), 3);
                    }

                    public final void vmkneqpo() {
                    }
                }, 32512);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(adynwesg().irdyhqob, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyCreateActivity$initListener$9
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                AgencyCreateActivity agencyCreateActivity = this.rayksgxt;
                agencyCreateActivity.rmdnweqx = null;
                agencyCreateActivity.adynwesg().cmdkheqj.setImageResource(R.mipmap.ic_agency_id_card_add);
                agencyCreateActivity.adynwesg().irdyhqob.setVisibility(8);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(adynwesg().vrmdykex, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyCreateActivity$initListener$10
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                final AgencyCreateActivity agencyCreateActivity = this.rayksgxt;
                com.example.common.utils.pictureSelector.cmdkheqj.cmnpsoju(agencyCreateActivity, 1, false, 1, (ArrayList) null, true, true, 0.0f, 0.0f, (Integer) null, (Integer) null, new com.example.common.utils.pictureSelector.irdyhqob<com.example.common.utils.pictureSelector.ivramyku>() { // from class: com.voiceroom.ui.activity.agency.AgencyCreateActivity$initListener$10.1
                    /* JADX WARN: Multi-variable type inference failed */
                    public final void ameqpsol(ArrayList<com.example.common.utils.pictureSelector.ivramyku> arrayList) {
                        com.example.common.utils.pictureSelector.ivramyku ivramykuVar = (com.example.common.utils.pictureSelector.ivramyku) kotlin.collections.neqsfblt.rmkwqpsb(arrayList);
                        if (ivramykuVar == null) {
                            return;
                        }
                        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                        ref$ObjectRef.rayksgxt = ivramykuVar.cdhnwfbx ? ivramykuVar.rayksgxt : ivramykuVar.cmnpsoju;
                        AgencyCreateActivity agencyCreateActivity2 = agencyCreateActivity;
                        agencyCreateActivity2.rmykpgbt(true);
                        kotlinx.coroutines.iramdesf.cdhnwfbx(androidx.lifecycle.irdyhqob.ameqpsol(agencyCreateActivity2), null, null, new AgencyCreateActivity$initListener$10$1$onResult$1(ref$ObjectRef, agencyCreateActivity2, null), 3);
                    }

                    public final void vmkneqpo() {
                    }
                }, 32512);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(adynwesg().ikhwpfjl, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyCreateActivity$initListener$11
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                AgencyCreateActivity agencyCreateActivity = this.rayksgxt;
                agencyCreateActivity.rmykpgbt = null;
                agencyCreateActivity.adynwesg().vrmdykex.setImageResource(R.mipmap.ic_agency_id_card_add);
                agencyCreateActivity.adynwesg().ikhwpfjl.setVisibility(8);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(adynwesg().cmnpsoju, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyCreateActivity$initListener$12
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) throws NullPointerException {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                AgencyCreateActivity agencyCreateActivity = this.rayksgxt;
                String string = agencyCreateActivity.adynwesg().vrdkhpbx.getText().toString();
                String string2 = agencyCreateActivity.adynwesg().rmdnweqx.getText().toString();
                CharSequence text = agencyCreateActivity.adynwesg().rachnptu.getText();
                Editable text2 = agencyCreateActivity.adynwesg().cdhnwfbx.getText();
                StringBuilder sb = new StringBuilder();
                sb.append(text);
                sb.append(text2);
                String string3 = sb.toString();
                String string4 = agencyCreateActivity.adynwesg().ihpsofjb.getText().toString();
                ApplyAgencyViewModel applyAgencyViewModel = (ApplyAgencyViewModel) agencyCreateActivity.vrmdykex.getValue();
                String str = agencyCreateActivity.cmdkheqj;
                cdhnwfbx.ameqpsol(str);
                String str2 = agencyCreateActivity.rmdnweqx;
                cdhnwfbx.ameqpsol(str2);
                String str3 = agencyCreateActivity.rmykpgbt;
                cdhnwfbx.ameqpsol(str3);
                applyAgencyViewModel.ikhwpfjl(str, string, string2, string3, str2, str3, string4);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        ViewModelLazy viewModelLazy = this.vrmdykex;
        ((ApplyAgencyViewModel) viewModelLazy.getValue()).cmdkheqj.adhwqgfj(this, new rmykpgbt(this, 1));
        ((ApplyAgencyViewModel) viewModelLazy.getValue()).rmdnweqx.adhwqgfj(this, new ivramyku(new irckwqgf.rmykpgbt<imynwpfb, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyCreateActivity$initListener$14
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(imynwpfb imynwpfbVar) {
                com.example.common.basemvp.dialog.vrmdykex vrmdykexVar = new com.example.common.basemvp.dialog.vrmdykex(this.rayksgxt, 1);
                vrmdykexVar.adhwqgfj(imynwpfbVar.cmnpsoju());
                vrmdykexVar.vrmdykex(StringExtKt.rayksgxt(R.string.text_ok));
                vrmdykexVar.show();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void idywqpfx() {
    }

    public static final class ameqpsol implements TextWatcher {
        public ameqpsol() {
        }

        public final void afterTextChanged(Editable editable) {
            AgencyCreateActivity.dkqsgfxu(AgencyCreateActivity.this);
        }

        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    public static final class cmnpsoju implements TextWatcher {
        public cmnpsoju() {
        }

        public final void afterTextChanged(Editable editable) {
            AgencyCreateActivity agencyCreateActivity = AgencyCreateActivity.this;
            agencyCreateActivity.adynwesg().rmykpgbt.setText((editable != null ? editable.length() : 0) + "/200");
            AgencyCreateActivity.dkqsgfxu(agencyCreateActivity);
        }

        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    public static final class vmkneqpo implements TextWatcher {
        public vmkneqpo() {
        }

        public final void afterTextChanged(Editable editable) {
            AgencyCreateActivity agencyCreateActivity = AgencyCreateActivity.this;
            agencyCreateActivity.adynwesg().vryhnwqf.setText((editable != null ? editable.length() : 0) + "/30");
            AgencyCreateActivity.dkqsgfxu(agencyCreateActivity);
        }

        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }
}