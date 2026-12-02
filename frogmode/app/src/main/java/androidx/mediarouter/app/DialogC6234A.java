package androidx.mediarouter.app;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.support.v4.media.session.HandlerC6053q;
import android.view.ContextThemeWrapper;
import android.widget.ImageButton;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.frogmode.skeleton.R;
import java.util.ArrayList;
import java.util.Collections;
import p176U5.AbstractC4802a;
import p181V1.AbstractC4881d;
import p303j.AbstractDialogC8879w;
import p316k1.AbstractC8970b;
import p436y3.C12066A;
import p436y3.C12068C;
import p436y3.C12104p;

/* renamed from: androidx.mediarouter.app.A */
/* loaded from: classes3.dex */
public final class DialogC6234A extends AbstractDialogC8879w {

    /* renamed from: A */
    public final long f24969A;

    /* renamed from: B */
    public long f24970B;

    /* renamed from: C */
    public final HandlerC6053q f24971C;

    /* renamed from: r */
    public final C12068C f24972r;

    /* renamed from: s */
    public final C6239F f24973s;

    /* renamed from: t */
    public final Context f24974t;

    /* renamed from: u */
    public C12104p f24975u;

    /* renamed from: v */
    public ArrayList f24976v;

    /* renamed from: w */
    public C6276z f24977w;

    /* renamed from: x */
    public RecyclerView f24978x;

    /* renamed from: y */
    public boolean f24979y;

    /* renamed from: z */
    public C12066A f24980z;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public DialogC6234A(Context context) {
        super(r3, r0 == 0 ? AbstractC4881d.m8071E(r3) : r0);
        ContextThemeWrapper m8108l = AbstractC4881d.m8108l(context, false);
        int m8073G = AbstractC4881d.m8073G(m8108l, R.attr.mediaRouteTheme);
        this.f24975u = C12104p.f51059c;
        this.f24971C = new HandlerC6053q(2, this);
        Context context2 = getContext();
        this.f24972r = C12068C.m19245d(context2);
        this.f24973s = new C6239F(this, 4);
        this.f24974t = context2;
        this.f24969A = context2.getResources().getInteger(R.integer.mr_update_routes_delay_ms);
    }

    /* renamed from: i */
    public final void m10613i() {
        if (this.f24980z == null && this.f24979y) {
            this.f24972r.getClass();
            ArrayList arrayList = new ArrayList(C12068C.m19247f());
            int size = arrayList.size();
            while (true) {
                int i8 = size - 1;
                if (size <= 0) {
                    break;
                }
                C12066A c12066a = (C12066A) arrayList.get(i8);
                if (c12066a.m19227d() || !c12066a.f50913g || !c12066a.m19231h(this.f24975u)) {
                    arrayList.remove(i8);
                }
                size = i8;
            }
            Collections.sort(arrayList, C6254d.f25121o);
            long uptimeMillis = SystemClock.uptimeMillis() - this.f24970B;
            long j8 = this.f24969A;
            if (uptimeMillis < j8) {
                HandlerC6053q handlerC6053q = this.f24971C;
                handlerC6053q.removeMessages(1);
                handlerC6053q.sendMessageAtTime(handlerC6053q.obtainMessage(1, arrayList), this.f24970B + j8);
            } else {
                this.f24970B = SystemClock.uptimeMillis();
                this.f24976v.clear();
                this.f24976v.addAll(arrayList);
                this.f24977w.m10686f();
            }
        }
    }

    /* renamed from: j */
    public final void m10614j(C12104p c12104p) {
        if (c12104p == null) {
            throw new IllegalArgumentException("selector must not be null");
        }
        if (this.f24975u.equals(c12104p)) {
            return;
        }
        this.f24975u = c12104p;
        if (this.f24979y) {
            C12068C c12068c = this.f24972r;
            C6239F c6239f = this.f24973s;
            c12068c.m19253j(c6239f);
            c12068c.m19252a(c12104p, c6239f, 1);
        }
        m10613i();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f24979y = true;
        this.f24972r.m19252a(this.f24975u, this.f24973s, 1);
        m10613i();
    }

    @Override // p303j.AbstractDialogC8879w, p251d.DialogC6804n, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.mr_picker_dialog);
        Context context = this.f24974t;
        getWindow().getDecorView().setBackgroundColor(AbstractC8970b.m15037v(context, AbstractC4881d.m8079M(context) ? R.color.mr_dynamic_dialog_background_light : R.color.mr_dynamic_dialog_background_dark));
        this.f24976v = new ArrayList();
        ((ImageButton) findViewById(R.id.mr_picker_close_button)).setOnClickListener(new ViewOnClickListenerC6237D(2, this));
        this.f24977w = new C6276z(this);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.mr_picker_list);
        this.f24978x = recyclerView;
        recyclerView.setAdapter(this.f24977w);
        this.f24978x.setLayoutManager(new LinearLayoutManager());
        Context context2 = this.f24974t;
        getWindow().setLayout(!context2.getResources().getBoolean(R.bool.is_tablet) ? -1 : AbstractC4802a.m7945p(context2), context2.getResources().getBoolean(R.bool.is_tablet) ? -2 : -1);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f24979y = false;
        this.f24972r.m19253j(this.f24973s);
        this.f24971C.removeMessages(1);
    }
}
