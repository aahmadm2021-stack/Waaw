package com.wanxing.module_main.ui.activity;

import com.bufallobill.pikatburungributmerdu.R;

import android.graphics.Rect;
import android.os.SystemClock;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.vmnepjlt;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.basemvp.dialog.AppLoadingDialog;
import com.voiceroom.base.BaseActivity;
import com.wanxing.module_main.ui.adapter.ChatReportSelectPictureAdapter;
import com.wanxing.module_main.viewModel.ChatReportViewModel;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Lambda;

public final class ChatReportActivity extends BaseActivity<vradygfx.rayksgxt> {
    public static final /* synthetic */ int ihpsofjb = 0;
    public String cmdkheqj;
    public final ViewModelLazy irdyhqob;
    public String rmdnweqx;
    public boolean rmykpgbt;
    public final ChatReportSelectPictureAdapter vrmdykex = new ChatReportSelectPictureAdapter();

    public static final class ameqpsol implements androidx.lifecycle.neqsfblt, kotlin.jvm.internal.ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public ameqpsol(irckwqgf.rmykpgbt rmykpgbtVar) {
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

    public static final class cmnpsoju extends androidx.activity.cdhnwfbx {
        public cmnpsoju() {
            super(true);
        }

        public final void vmkneqpo() throws IllegalStateException, NullPointerException {
            int i = ChatReportActivity.ihpsofjb;
            ChatReportActivity chatReportActivity = ChatReportActivity.this;
            ChatReportViewModel chatReportViewModelDkqsgfxu = chatReportActivity.dkqsgfxu();
            if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(chatReportViewModelDkqsgfxu.adhwqgfj.rayksgxt(), Boolean.TRUE)) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                Long l = chatReportViewModelDkqsgfxu.vrdkhpbx;
                if (l == null || jElapsedRealtime - l.longValue() > 2000) {
                    chatReportViewModelDkqsgfxu.vrdkhpbx = Long.valueOf(jElapsedRealtime);
                    return;
                } else {
                    chatReportViewModelDkqsgfxu.ikhwpfjl();
                    return;
                }
            }
            ((androidx.activity.cdhnwfbx) this).vmkneqpo = false;
            Serializable serializable = ((androidx.activity.cdhnwfbx) this).ameqpsol;
            if (serializable != null) {
                serializable.invoke();
            }
            try {
                chatReportActivity.getOnBackPressedDispatcher().ameqpsol();
            } finally {
                ((androidx.activity.cdhnwfbx) this).vmkneqpo = true;
                Serializable serializable2 = ((androidx.activity.cdhnwfbx) this).ameqpsol;
                if (serializable2 != null) {
                    serializable2.invoke();
                }
            }
        }
    }

    public ChatReportActivity() {
        final irckwqgf.vmkneqpo vmkneqpoVar = null;
        this.irdyhqob = new ViewModelLazy(kotlin.jvm.internal.ircmdwst.vmkneqpo(ChatReportViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.wanxing.module_main.ui.activity.ChatReportActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.wanxing.module_main.ui.activity.ChatReportActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.wanxing.module_main.ui.activity.ChatReportActivity$special$$inlined$viewModels$default$3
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

    public final boolean dispatchTouchEvent(MotionEvent event) {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(event, "event");
        if (event.getAction() == 0 && adynwesg().cmnpsoju.hasFocus()) {
            Rect rect = new Rect();
            adynwesg().cmnpsoju.getGlobalVisibleRect(rect);
            if (!rect.contains((int) event.getRawX(), (int) event.getRawY())) {
                adynwesg().cmnpsoju.clearFocus();
                EditText editText = adynwesg().cmnpsoju;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(editText, "mBinding.edtReason");
                Object systemService = getSystemService("input_method");
                kotlin.jvm.internal.cdhnwfbx.rayksgxt(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                ((InputMethodManager) systemService).hideSoftInputFromWindow(editText.getWindowToken(), 0);
            }
        }
        return super/*android.app.Activity*/.dispatchTouchEvent(event);
    }

    public final ChatReportViewModel dkqsgfxu() {
        return (ChatReportViewModel) this.irdyhqob.getValue();
    }

    @Override // com.voiceroom.base.BaseActivity
    public final androidx.activity.cdhnwfbx iadhwegf() {
        return new cmnpsoju();
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void idywqpfx() {
        ChatReportViewModel chatReportViewModelDkqsgfxu = dkqsgfxu();
        String string = this.rmdnweqx;
        androidx.lifecycle.rweobxtu<String> rweobxtuVar = chatReportViewModelDkqsgfxu.vrmdykex;
        if (string == null) {
            adkhejbu.vmkneqpo.rayksgxt.getClass();
            string = adkhejbu.vmkneqpo.vmkneqpo.vmkneqpo().getString(R.string.text_chat_report_page_title);
        }
        rweobxtuVar.ihpsofjb(string);
        dkqsgfxu().cmdkheqj = this.rmykpgbt;
        androidx.lifecycle.rweobxtu<List<ChatReportSelectPictureAdapter.vmkneqpo>> rweobxtuVar2 = dkqsgfxu().irdyhqob;
        if (rweobxtuVar2.rayksgxt() == null) {
            rweobxtuVar2.ihpsofjb(kotlin.collections.rachnptu.ameqpsol(new ChatReportSelectPictureAdapter.vmkneqpo(null, null)));
        }
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void onDestroy() {
        rmykpgbt(false);
        super.onDestroy();
    }

    public final void onResume() {
        super/*androidx.fragment.app.FragmentActivity*/.onResume();
        rmykpgbt(kotlin.jvm.internal.cdhnwfbx.vmkneqpo(dkqsgfxu().adhwqgfj.rayksgxt(), Boolean.TRUE));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        LinearLayout linearLayoutInflate = layoutInflater.inflate(R.layout.chat_activity_report, (ViewGroup) null, false);
        LinearLayout linearLayout = linearLayoutInflate;
        int i = R.id.edt_reason;
        EditText editTextIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.edt_reason, linearLayoutInflate);
        if (editTextIcdkqoxt != null) {
            i = R.id.iv_report_type_arrow;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_report_type_arrow, linearLayoutInflate) != null) {
                i = R.id.report_type_row;
                ConstraintLayout constraintLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.report_type_row, linearLayoutInflate);
                if (constraintLayoutIcdkqoxt != null) {
                    i = R.id.rv_pic;
                    RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_pic, linearLayoutInflate);
                    if (recyclerViewIcdkqoxt != null) {
                        i = R.id.tb;
                        View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tb, linearLayoutInflate);
                        if (viewIcdkqoxt != null) {
                            akeqsjxt.ameqpsol ameqpsolVarVmkneqpo = akeqsjxt.ameqpsol.vmkneqpo(viewIcdkqoxt);
                            i = R.id.tv_reason_title;
                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_reason_title, linearLayoutInflate) != null) {
                                i = R.id.tv_report_type_label;
                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_report_type_label, linearLayoutInflate) != null) {
                                    i = R.id.tv_report_type_value;
                                    TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_report_type_value, linearLayoutInflate);
                                    if (textViewIcdkqoxt != null) {
                                        i = R.id.tv_select_pic_title;
                                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_select_pic_title, linearLayoutInflate) != null) {
                                            i = R.id.tv_select_tips;
                                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_select_tips, linearLayoutInflate) != null) {
                                                i = R.id.tv_submit;
                                                TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_submit, linearLayoutInflate);
                                                if (textViewIcdkqoxt2 != null) {
                                                    i = R.id.tv_text_count;
                                                    TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_text_count, linearLayoutInflate);
                                                    if (textViewIcdkqoxt3 != null) {
                                                        i = R.id.v_select_pic_bg;
                                                        View viewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.v_select_pic_bg, linearLayoutInflate);
                                                        if (viewIcdkqoxt2 != null) {
                                                            i = R.id.v_top_bg;
                                                            View viewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.v_top_bg, linearLayoutInflate);
                                                            if (viewIcdkqoxt3 != null) {
                                                                return new vradygfx.rayksgxt(linearLayout, editTextIcdkqoxt, constraintLayoutIcdkqoxt, recyclerViewIcdkqoxt, ameqpsolVarVmkneqpo, textViewIcdkqoxt, textViewIcdkqoxt2, textViewIcdkqoxt3, viewIcdkqoxt2, viewIcdkqoxt3);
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
        throw new NullPointerException("Missing required view with ID: ".concat(linearLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void rkepsjbu() {
        mdkepoxu(true);
        vradygfx.rayksgxt rayksgxtVarAdynwesg = adynwesg();
        com.voiceroom.ui.dialog.cmnpsoju cmnpsojuVar = new com.voiceroom.ui.dialog.cmnpsoju(11);
        WeakHashMap weakHashMap = vmnepjlt.vmkneqpo;
        vmnepjlt.vrmdykex.icdkqoxt(rayksgxtVarAdynwesg.vmkneqpo, cmnpsojuVar);
        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
        imdkhjlx.vmkneqpo.ameqpsol(this);
        vradygfx.rayksgxt rayksgxtVarAdynwesg2 = adynwesg();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(0);
        RecyclerView recyclerView = rayksgxtVarAdynwesg2.rayksgxt;
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setAdapter(this.vrmdykex);
    }

    @Override // com.voiceroom.base.BaseActivity, com.voiceroom.base.cmnpsoju
    public final void rmykpgbt(boolean z) {
        AppLoadingDialog appLoadingDialog;
        AppLoadingDialog.ivramyku.getClass();
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.cdhnwfbx.ivramyku(supportFragmentManager, "activity.supportFragmentManager");
        WeakHashMap weakHashMap = AppLoadingDialog.adhwqgfj;
        WeakReference weakReference = (WeakReference) weakHashMap.get(supportFragmentManager);
        if (weakReference == null || (appLoadingDialog = (AppLoadingDialog) weakReference.get()) == null) {
            AppLoadingDialog appLoadingDialogIvhgbltu = supportFragmentManager.ivhgbltu("AppLoadingDialog");
            appLoadingDialog = appLoadingDialogIvhgbltu instanceof AppLoadingDialog ? appLoadingDialogIvhgbltu : null;
        }
        if (!z || isFinishing() || isDestroyed()) {
            weakHashMap.remove(supportFragmentManager);
            if (appLoadingDialog != null) {
                appLoadingDialog.dismissAllowingStateLoss();
                return;
            }
            return;
        }
        if (appLoadingDialog == null && !supportFragmentManager.imykhjxu()) {
            AppLoadingDialog appLoadingDialog2 = new AppLoadingDialog();
            weakHashMap.put(supportFragmentManager, new WeakReference(appLoadingDialog2));
            appLoadingDialog2.show(supportFragmentManager, "AppLoadingDialog");
        }
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void vrahqpbl() {
        final int i = 0;
        adynwesg().ivramyku.ameqpsol.setOnClickListener(new View.OnClickListener(this) { // from class: com.wanxing.module_main.ui.activity.ameqpsol
            public final /* synthetic */ ChatReportActivity ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                ChatReportActivity this$0 = this.ivramyku;
                switch (i) {
                    case 0:
                        int i2 = ChatReportActivity.ihpsofjb;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.finish();
                        break;
                    case 1:
                        int i3 = ChatReportActivity.ihpsofjb;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.dkqsgfxu().cmdkheqj(this$0.cmdkheqj, this$0.adynwesg().cmnpsoju.getText().toString());
                        break;
                    default:
                        int i4 = ChatReportActivity.ihpsofjb;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        if (this$0.getSupportFragmentManager().ivhgbltu("/module_voiceroom/dialog/report") == null) {
                            ((DialogFragment) com.voiceroom.ui.dialog.cmnpsoju.cmdkheqj("/module_voiceroom/dialog/report", "selectionResultKey", "report_type", "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).show(this$0.getSupportFragmentManager(), "/module_voiceroom/dialog/report");
                        }
                        break;
                }
            }
        });
        adynwesg().cmnpsoju.addTextChangedListener(new vmkneqpo());
        vradygfx.rayksgxt rayksgxtVarAdynwesg = adynwesg();
        final int i2 = 1;
        rayksgxtVarAdynwesg.ikhwpfjl.setOnClickListener(new View.OnClickListener(this) { // from class: com.wanxing.module_main.ui.activity.ameqpsol
            public final /* synthetic */ ChatReportActivity ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                ChatReportActivity this$0 = this.ivramyku;
                switch (i2) {
                    case 0:
                        int i3 = ChatReportActivity.ihpsofjb;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.finish();
                        break;
                    case 1:
                        int i4 = ChatReportActivity.ihpsofjb;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.dkqsgfxu().cmdkheqj(this$0.cmdkheqj, this$0.adynwesg().cmnpsoju.getText().toString());
                        break;
                    default:
                        int i5 = ChatReportActivity.ihpsofjb;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        if (this$0.getSupportFragmentManager().ivhgbltu("/module_voiceroom/dialog/report") == null) {
                            ((DialogFragment) com.voiceroom.ui.dialog.cmnpsoju.cmdkheqj("/module_voiceroom/dialog/report", "selectionResultKey", "report_type", "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).show(this$0.getSupportFragmentManager(), "/module_voiceroom/dialog/report");
                        }
                        break;
                }
            }
        });
        ((com.chad.library.adapter.base.vmkneqpo) this.vrmdykex).rmdnweqx = new rayksgxt(this);
        getSupportFragmentManager().acyesfbt("report_type", this, new rayksgxt(this));
        dkqsgfxu().cdhnwfbx.adhwqgfj(this, new ameqpsol(new irckwqgf.rmykpgbt<Integer, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.ChatReportActivity$initListener$6
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Integer num) {
                Integer typeRes = num;
                vradygfx.rayksgxt rayksgxtVarAdynwesg2 = this.rayksgxt.adynwesg();
                kotlin.jvm.internal.cdhnwfbx.ivramyku(typeRes, "typeRes");
                rayksgxtVarAdynwesg2.adhwqgfj.setText(typeRes.intValue());
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        vradygfx.rayksgxt rayksgxtVarAdynwesg2 = adynwesg();
        final int i3 = 2;
        rayksgxtVarAdynwesg2.ameqpsol.setOnClickListener(new View.OnClickListener(this) { // from class: com.wanxing.module_main.ui.activity.ameqpsol
            public final /* synthetic */ ChatReportActivity ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                ChatReportActivity this$0 = this.ivramyku;
                switch (i3) {
                    case 0:
                        int i4 = ChatReportActivity.ihpsofjb;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.finish();
                        break;
                    case 1:
                        int i5 = ChatReportActivity.ihpsofjb;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.dkqsgfxu().cmdkheqj(this$0.cmdkheqj, this$0.adynwesg().cmnpsoju.getText().toString());
                        break;
                    default:
                        int i6 = ChatReportActivity.ihpsofjb;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        if (this$0.getSupportFragmentManager().ivhgbltu("/module_voiceroom/dialog/report") == null) {
                            ((DialogFragment) com.voiceroom.ui.dialog.cmnpsoju.cmdkheqj("/module_voiceroom/dialog/report", "selectionResultKey", "report_type", "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).show(this$0.getSupportFragmentManager(), "/module_voiceroom/dialog/report");
                        }
                        break;
                }
            }
        });
        ChatReportViewModel chatReportViewModelDkqsgfxu = dkqsgfxu();
        chatReportViewModelDkqsgfxu.adhwqgfj.adhwqgfj(this, new ameqpsol(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.ChatReportActivity$initListener$8
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                this.rayksgxt.rmykpgbt(bool.booleanValue());
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        dkqsgfxu().vrmdykex.adhwqgfj(this, new ameqpsol(new irckwqgf.rmykpgbt<String, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.ChatReportActivity$initListener$9
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(String str) {
                this.rayksgxt.adynwesg().ivramyku.rayksgxt.setText(str);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        dkqsgfxu().irdyhqob.adhwqgfj(this, new ameqpsol(new irckwqgf.rmykpgbt<List<? extends ChatReportSelectPictureAdapter.vmkneqpo>, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.ChatReportActivity$initListener$10
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends ChatReportSelectPictureAdapter.vmkneqpo> list) {
                List<? extends ChatReportSelectPictureAdapter.vmkneqpo> it = list;
                ChatReportSelectPictureAdapter chatReportSelectPictureAdapter = this.rayksgxt.vrmdykex;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(it, "it");
                chatReportSelectPictureAdapter.vmnepjlt(kotlin.collections.neqsfblt.ivmyhnfx((Collection) it));
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ChatReportViewModel chatReportViewModelDkqsgfxu2 = dkqsgfxu();
        chatReportViewModelDkqsgfxu2.ikhwpfjl.adhwqgfj(this, new ameqpsol(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.ChatReportActivity$initListener$11
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                if (bool.booleanValue()) {
                    ChatReportActivity chatReportActivity = this.rayksgxt;
                    mdhnqpfx.ikhwpfjl.cmnpsoju(chatReportActivity.getString(R.string.text_successful_operation));
                    chatReportActivity.finish();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    public static final class vmkneqpo implements TextWatcher {
        public vmkneqpo() {
        }

        public final void afterTextChanged(Editable editable) {
            ChatReportActivity.this.adynwesg().vrmdykex.setText((editable != null ? editable.length() : 0) + "/200");
        }

        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }
}