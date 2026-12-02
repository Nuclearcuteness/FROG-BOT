package androidx.mediarouter.app;

import android.content.Context;
import android.content.pm.PackageManager;
import android.hardware.SensorManager;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.support.v4.media.session.HandlerC6053q;
import android.text.method.LinkMovementMethod;
import android.view.ContextThemeWrapper;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.frogmode.skeleton.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p141Q4.ViewOnClickListenerC3667H;
import p169T7.AbstractC4587d;
import p176U5.AbstractC4802a;
import p181V1.AbstractC4881d;
import p303j.AbstractDialogC8879w;
import p436y3.C12066A;
import p436y3.C12068C;
import p436y3.C12104p;

/* renamed from: androidx.mediarouter.app.e */
/* loaded from: classes3.dex */
public final class DialogC6255e extends AbstractDialogC8879w {

    /* renamed from: A */
    public LinearLayout f25124A;

    /* renamed from: B */
    public Button f25125B;

    /* renamed from: C */
    public ProgressBar f25126C;

    /* renamed from: D */
    public ListView f25127D;

    /* renamed from: E */
    public C6253c f25128E;

    /* renamed from: F */
    public boolean f25129F;

    /* renamed from: G */
    public long f25130G;

    /* renamed from: H */
    public final HandlerC6053q f25131H;

    /* renamed from: r */
    public final C12068C f25132r;

    /* renamed from: s */
    public final C6239F f25133s;

    /* renamed from: t */
    public C12104p f25134t;

    /* renamed from: u */
    public ArrayList f25135u;

    /* renamed from: v */
    public TextView f25136v;

    /* renamed from: w */
    public TextView f25137w;

    /* renamed from: x */
    public RelativeLayout f25138x;

    /* renamed from: y */
    public TextView f25139y;

    /* renamed from: z */
    public TextView f25140z;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public DialogC6255e(Context context) {
        super(r2, r0 == 0 ? AbstractC4881d.m8071E(r2) : r0);
        ContextThemeWrapper m8108l = AbstractC4881d.m8108l(context, false);
        int m8073G = AbstractC4881d.m8073G(m8108l, R.attr.mediaRouteTheme);
        this.f25134t = C12104p.f51059c;
        this.f25131H = new HandlerC6053q(1, this);
        this.f25132r = C12068C.m19245d(getContext());
        this.f25133s = new C6239F(this, 2);
    }

    /* renamed from: i */
    public final void m10651i(List list) {
        this.f25130G = SystemClock.uptimeMillis();
        this.f25135u.clear();
        this.f25135u.addAll(list);
        this.f25128E.notifyDataSetChanged();
        HandlerC6053q handlerC6053q = this.f25131H;
        handlerC6053q.removeMessages(3);
        handlerC6053q.removeMessages(2);
        if (!list.isEmpty()) {
            m10654l(1);
        } else {
            m10654l(0);
            handlerC6053q.sendMessageDelayed(handlerC6053q.obtainMessage(2), 5000L);
        }
    }

    /* renamed from: j */
    public final void m10652j() {
        if (this.f25129F) {
            this.f25132r.getClass();
            ArrayList arrayList = new ArrayList(C12068C.m19247f());
            int size = arrayList.size();
            while (true) {
                int i8 = size - 1;
                if (size <= 0) {
                    break;
                }
                C12066A c12066a = (C12066A) arrayList.get(i8);
                if (c12066a.m19227d() || !c12066a.f50913g || !c12066a.m19231h(this.f25134t)) {
                    arrayList.remove(i8);
                }
                size = i8;
            }
            Collections.sort(arrayList, C6254d.f25120n);
            if (SystemClock.uptimeMillis() - this.f25130G >= 300) {
                m10651i(arrayList);
                return;
            }
            HandlerC6053q handlerC6053q = this.f25131H;
            handlerC6053q.removeMessages(1);
            handlerC6053q.sendMessageAtTime(handlerC6053q.obtainMessage(1, arrayList), this.f25130G + 300);
        }
    }

    /* renamed from: k */
    public final void m10653k(C12104p c12104p) {
        if (c12104p == null) {
            throw new IllegalArgumentException("selector must not be null");
        }
        if (this.f25134t.equals(c12104p)) {
            return;
        }
        this.f25134t = c12104p;
        if (this.f25129F) {
            C12068C c12068c = this.f25132r;
            C6239F c6239f = this.f25133s;
            c12068c.m19253j(c6239f);
            c12068c.m19252a(c12104p, c6239f, 1);
        }
        m10652j();
    }

    /* renamed from: l */
    public final void m10654l(int i8) {
        if (i8 == 0) {
            setTitle(R.string.mr_chooser_title);
            this.f25127D.setVisibility(8);
            this.f25137w.setVisibility(0);
            this.f25126C.setVisibility(0);
            this.f25124A.setVisibility(8);
            this.f25125B.setVisibility(8);
            this.f25140z.setVisibility(8);
            this.f25138x.setVisibility(8);
            return;
        }
        if (i8 == 1) {
            setTitle(R.string.mr_chooser_title);
            this.f25127D.setVisibility(0);
            this.f25137w.setVisibility(8);
            this.f25126C.setVisibility(8);
            this.f25124A.setVisibility(8);
            this.f25125B.setVisibility(8);
            this.f25140z.setVisibility(8);
            this.f25138x.setVisibility(8);
            return;
        }
        if (i8 == 2) {
            setTitle(R.string.mr_chooser_title);
            this.f25127D.setVisibility(8);
            this.f25137w.setVisibility(8);
            this.f25126C.setVisibility(0);
            this.f25124A.setVisibility(8);
            this.f25125B.setVisibility(8);
            this.f25140z.setVisibility(4);
            this.f25138x.setVisibility(0);
            return;
        }
        if (i8 != 3) {
            return;
        }
        setTitle(R.string.mr_chooser_zero_routes_found_title);
        this.f25127D.setVisibility(8);
        this.f25137w.setVisibility(8);
        this.f25126C.setVisibility(8);
        this.f25124A.setVisibility(0);
        this.f25125B.setVisibility(0);
        this.f25140z.setVisibility(0);
        this.f25138x.setVisibility(0);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f25129F = true;
        this.f25132r.m19252a(this.f25134t, this.f25133s, 1);
        m10652j();
        HandlerC6053q handlerC6053q = this.f25131H;
        handlerC6053q.removeMessages(2);
        handlerC6053q.removeMessages(3);
        handlerC6053q.removeMessages(1);
        handlerC6053q.sendMessageDelayed(handlerC6053q.obtainMessage(2), 5000L);
    }

    @Override // p303j.AbstractDialogC8879w, p251d.DialogC6804n, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        String string;
        boolean z8;
        super.onCreate(bundle);
        setContentView(R.layout.mr_chooser_dialog);
        this.f25135u = new ArrayList();
        this.f25128E = new C6253c(getContext(), this.f25135u);
        this.f25136v = (TextView) findViewById(R.id.mr_chooser_title);
        this.f25137w = (TextView) findViewById(R.id.mr_chooser_searching);
        this.f25138x = (RelativeLayout) findViewById(R.id.mr_chooser_wifi_warning_container);
        this.f25139y = (TextView) findViewById(R.id.mr_chooser_wifi_warning_description);
        this.f25140z = (TextView) findViewById(R.id.mr_chooser_wifi_learn_more);
        this.f25124A = (LinearLayout) findViewById(R.id.mr_chooser_ok_button_container);
        this.f25125B = (Button) findViewById(R.id.mr_chooser_ok_button);
        this.f25126C = (ProgressBar) findViewById(R.id.mr_chooser_search_progress_bar);
        Context context = getContext();
        boolean z9 = false;
        if (AbstractC4587d.f17808o == null) {
            if (!AbstractC4587d.m7664z(context)) {
                PackageManager packageManager = context.getPackageManager();
                if (AbstractC4587d.f17812s == null) {
                    AbstractC4587d.f17812s = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
                }
                if (!AbstractC4587d.f17812s.booleanValue() && !AbstractC4587d.m7662x(context) && !AbstractC4587d.m7626D(context)) {
                    z8 = true;
                    AbstractC4587d.f17808o = Boolean.valueOf(z8);
                }
            }
            z8 = false;
            AbstractC4587d.f17808o = Boolean.valueOf(z8);
        }
        if (!AbstractC4587d.f17808o.booleanValue()) {
            if (AbstractC4587d.f17810q == null) {
                SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
                if (Build.VERSION.SDK_INT >= 30 && sensorManager != null && sensorManager.getDefaultSensor(36) != null) {
                    z9 = true;
                }
                AbstractC4587d.f17810q = Boolean.valueOf(z9);
            }
            if (!AbstractC4587d.f17810q.booleanValue()) {
                if (AbstractC4587d.m7664z(context) || AbstractC4587d.m7663y(context.getResources())) {
                    string = context.getString(R.string.mr_chooser_wifi_warning_description_tablet);
                } else if (AbstractC4587d.m7626D(context)) {
                    string = context.getString(R.string.mr_chooser_wifi_warning_description_tv);
                } else {
                    PackageManager packageManager2 = context.getPackageManager();
                    if (AbstractC4587d.f17812s == null) {
                        AbstractC4587d.f17812s = Boolean.valueOf(packageManager2.hasSystemFeature("android.hardware.type.watch"));
                    }
                    string = AbstractC4587d.f17812s.booleanValue() ? context.getString(R.string.mr_chooser_wifi_warning_description_watch) : AbstractC4587d.m7662x(context) ? context.getString(R.string.mr_chooser_wifi_warning_description_car) : context.getString(R.string.mr_chooser_wifi_warning_description_unknown);
                }
                this.f25139y.setText(string);
                this.f25140z.setMovementMethod(LinkMovementMethod.getInstance());
                this.f25125B.setOnClickListener(new ViewOnClickListenerC3667H(1, this));
                ListView listView = (ListView) findViewById(R.id.mr_chooser_list);
                this.f25127D = listView;
                listView.setAdapter((ListAdapter) this.f25128E);
                this.f25127D.setOnItemClickListener(this.f25128E);
                this.f25127D.setEmptyView(findViewById(android.R.id.empty));
                getWindow().setLayout(AbstractC4802a.m7945p(getContext()), -2);
            }
        }
        string = context.getString(R.string.mr_chooser_wifi_warning_description_phone);
        this.f25139y.setText(string);
        this.f25140z.setMovementMethod(LinkMovementMethod.getInstance());
        this.f25125B.setOnClickListener(new ViewOnClickListenerC3667H(1, this));
        ListView listView2 = (ListView) findViewById(R.id.mr_chooser_list);
        this.f25127D = listView2;
        listView2.setAdapter((ListAdapter) this.f25128E);
        this.f25127D.setOnItemClickListener(this.f25128E);
        this.f25127D.setEmptyView(findViewById(android.R.id.empty));
        getWindow().setLayout(AbstractC4802a.m7945p(getContext()), -2);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        this.f25129F = false;
        this.f25132r.m19253j(this.f25133s);
        HandlerC6053q handlerC6053q = this.f25131H;
        handlerC6053q.removeMessages(1);
        handlerC6053q.removeMessages(2);
        handlerC6053q.removeMessages(3);
        super.onDetachedFromWindow();
    }

    @Override // p303j.AbstractDialogC8879w, android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        this.f25136v.setText(charSequence);
    }

    @Override // p303j.AbstractDialogC8879w, android.app.Dialog
    public final void setTitle(int i8) {
        this.f25136v.setText(i8);
    }
}
