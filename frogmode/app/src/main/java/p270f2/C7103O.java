package p270f2;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.util.SparseArray;
import java.util.concurrent.Executor;
import p003A2.C0070g0;
import p029D2.C0580u;
import p129P.AbstractC3489c;
import p172U1.C4681d;
import p172U1.C4689h;
import p172U1.InterfaceC4717v;
import p189W0.C5179E;
import p199X1.AbstractC5617G;
import p199X1.C5640w;
import p279g2.InterfaceC7463t0;
import p297i2.C7746B;
import p297i2.C7752b;
import p297i2.C7753c;
import p297i2.C7754d;
import p297i2.C7776z;
import p304j$.util.Objects;

/* renamed from: f2.O */
/* loaded from: classes3.dex */
public final class C7103O {

    /* renamed from: a */
    public final Context f28566a;

    /* renamed from: b */
    public boolean f28567b;

    /* renamed from: c */
    public final Object f28568c;

    /* renamed from: d */
    public final Object f28569d;

    /* renamed from: e */
    public final Object f28570e;

    /* renamed from: f */
    public final Object f28571f;

    /* renamed from: g */
    public final Object f28572g;

    /* renamed from: h */
    public Object f28573h;

    /* renamed from: i */
    public Object f28574i;

    /* renamed from: j */
    public Object f28575j;

    public C7103O(Context context, C4689h c4689h, InterfaceC4717v interfaceC4717v, C7147q0 c7147q0, Executor executor, C7149s c7149s, boolean z8, boolean z9, boolean z10) {
        this.f28566a = context;
        this.f28568c = c4689h;
        this.f28569d = interfaceC4717v;
        this.f28570e = c7147q0;
        this.f28572g = executor;
        this.f28571f = c7149s;
        SparseArray sparseArray = new SparseArray();
        this.f28573h = sparseArray;
        this.f28567b = z9;
        C7102N c7102n = new C7102N(new C7092D(interfaceC4717v, c7147q0, z8, z9));
        sparseArray.put(1, c7102n);
        sparseArray.put(4, c7102n);
        sparseArray.put(2, new C7102N(new C7122e(interfaceC4717v, c7147q0, z10)));
        sparseArray.put(3, new C7102N(new C7131i0(interfaceC4717v, c7147q0)));
    }

    /* renamed from: a */
    public void m12439a(C7752b c7752b) {
        InterfaceC7463t0 interfaceC7463t0;
        if (!this.f28567b || c7752b.equals((C7752b) this.f28573h)) {
            return;
        }
        this.f28573h = c7752b;
        C7776z c7776z = (C7776z) ((C0070g0) this.f28568c).f232n;
        c7776z.getClass();
        Looper myLooper = Looper.myLooper();
        boolean z8 = c7776z.f31855i0 == myLooper;
        StringBuilder sb = new StringBuilder("Current looper (");
        sb.append(myLooper == null ? "null" : myLooper.getThread().getName());
        sb.append(") is not the playback looper (");
        Looper looper = c7776z.f31855i0;
        sb.append(looper == null ? "null" : looper.getThread().getName());
        sb.append(")");
        AbstractC3489c.m6425E(sb.toString(), z8);
        C7752b c7752b2 = c7776z.f31876y;
        if (c7752b2 == null || c7752b.equals(c7752b2)) {
            return;
        }
        c7776z.f31876y = c7752b;
        C5179E c5179e = c7776z.f31871t;
        if (c5179e != null) {
            C7746B c7746b = (C7746B) c5179e.f20878n;
            synchronized (c7746b.f30581m) {
                interfaceC7463t0 = c7746b.f30580D;
            }
            if (interfaceC7463t0 != null) {
                ((C0580u) interfaceC7463t0).m1429o(c7746b);
            }
        }
    }

    /* renamed from: b */
    public void m12440b() {
        int i8 = 0;
        while (true) {
            SparseArray sparseArray = (SparseArray) this.f28573h;
            if (i8 >= sparseArray.size()) {
                return;
            }
            C7102N c7102n = (C7102N) sparseArray.get(sparseArray.keyAt(i8));
            if (!c7102n.f28565d) {
                c7102n.f28565d = true;
                c7102n.f28562a.mo12418h();
                C7136l c7136l = c7102n.f28563b;
                if (c7136l != null) {
                    c7136l.mo12425a();
                }
            }
            i8++;
        }
    }

    /* renamed from: c */
    public void m12441c(AudioDeviceInfo audioDeviceInfo) {
        C5179E c5179e = (C5179E) this.f28574i;
        if (Objects.equals(audioDeviceInfo, c5179e == null ? null : (AudioDeviceInfo) c5179e.f20878n)) {
            return;
        }
        C5179E c5179e2 = audioDeviceInfo != null ? new C5179E(14, audioDeviceInfo) : null;
        this.f28574i = c5179e2;
        m12439a(C7752b.m13376b(this.f28566a, (C4681d) this.f28575j, c5179e2));
    }

    public C7103O(Context context, C0070g0 c0070g0, C4681d c4681d, C5179E c5179e) {
        Context applicationContext = context.getApplicationContext();
        this.f28566a = applicationContext;
        this.f28568c = c0070g0;
        this.f28575j = c4681d;
        this.f28574i = c5179e;
        Handler m9309o = AbstractC5617G.m9309o(null);
        this.f28569d = m9309o;
        this.f28570e = Build.VERSION.SDK_INT >= 23 ? new C7753c(this) : null;
        this.f28571f = new C5640w(1, this);
        C7752b c7752b = C7752b.f31701c;
        String str = Build.MANUFACTURER;
        Uri uriFor = (str.equals("Amazon") || str.equals("Xiaomi")) ? Settings.Global.getUriFor("external_surround_sound_enabled") : null;
        this.f28572g = uriFor != null ? new C7754d(this, m9309o, applicationContext.getContentResolver(), uriFor) : null;
    }
}
