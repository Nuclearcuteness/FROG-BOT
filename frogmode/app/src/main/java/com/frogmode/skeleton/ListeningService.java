package com.frogmode.skeleton;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.TimeUnit;
import p003A2.C0097u;
import p008B.AbstractC0203L;
import p037E2.RunnableC0732n;
import p041E6.C0911j;
import p055G2.RunnableC1218c;
import p129P.AbstractC3489c;
import p172U1.C4662M;
import p172U1.C4665P;
import p172U1.C4681d;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p225a2.C5885i;
import p247c4.C6491A;
import p247c4.C6496e;
import p279g2.C7402D;
import p279g2.C7456q;
import p288h2.C7546g;
import p301i6.AbstractC8318Q;
import p301i6.C8316O;
import p301i6.C8354n0;
import p317k2.C8991t;
import p320k5.AbstractC9053G4;
import p320k5.C9189V6;
import p320k5.C9235a7;
import p320k5.C9301h3;
import p320k5.C9311i3;
import p322k7.AbstractC9502Z;
import p322k7.C9528m0;
import p358p.C10463l;
import p396t3.AbstractServiceC11034O0;
import p396t3.C11114t0;
import p396t3.C11120v0;
import p403u3.C11272S;
import p449z7.C12469C;
import p449z7.C12470D;

/* loaded from: classes3.dex */
public final class ListeningService extends AbstractServiceC11034O0 {

    /* renamed from: B */
    public static String f26592B;

    /* renamed from: z */
    public static ListeningService f26595z;

    /* renamed from: s */
    public C7402D f26596s;

    /* renamed from: t */
    public C11120v0 f26597t;

    /* renamed from: u */
    public C0911j f26598u;

    /* renamed from: v */
    public final Handler f26599v = new Handler(Looper.getMainLooper());

    /* renamed from: w */
    public final RunnableC0732n f26600w = new RunnableC0732n(14, this);

    /* renamed from: x */
    public final RunnableC1218c f26601x = new RunnableC1218c(29, this);

    /* renamed from: y */
    public static final C9301h3 f26594y = new C9301h3();

    /* renamed from: A */
    public static final C9528m0 f26591A = AbstractC9502Z.m15748b(0L);

    /* renamed from: C */
    public static final C9528m0 f26593C = AbstractC9502Z.m15748b(null);

    @Override // p396t3.AbstractServiceC11034O0
    /* renamed from: e */
    public final C11120v0 mo11589e(C11114t0 c11114t0) {
        C11120v0 c11120v0 = this.f26597t;
        if (c11120v0 == null) {
            AbstractC5444k.m9032l("session");
            throw null;
        }
        if (AbstractC5444k.m9023c(c11114t0.f47308a.f47931a.f47932a, getPackageName()) || c11114t0.f47311d) {
            return c11120v0;
        }
        return null;
    }

    /* renamed from: h */
    public final void m11597h(C4662M c4662m, long j8) {
        C4665P c4665p;
        Bundle bundle;
        if (c4662m == null || (c4665p = c4662m.f18123d) == null || (bundle = c4665p.f18207I) == null) {
            return;
        }
        String m509j = AbstractC0203L.m509j(bundle.getInt("mode"), bundle.getInt("item"), "m", "i");
        SharedPreferences.Editor edit = getSharedPreferences("listening_positions", 0).edit();
        String m8442m = AbstractC5147m.m8442m(m509j, "_track");
        CharSequence charSequence = c4665p.f18209a;
        String obj = charSequence != null ? charSequence.toString() : null;
        if (obj == null) {
            obj = "";
        }
        SharedPreferences.Editor putInt = edit.putString(m8442m, obj).putInt(AbstractC5147m.m8442m(m509j, "_entry"), bundle.getInt("entry"));
        String m8442m2 = AbstractC5147m.m8442m(m509j, "_ms");
        if (j8 < 0) {
            j8 = 0;
        }
        putInt.putLong(m8442m2, j8).apply();
    }

    /* renamed from: i */
    public final void m11598i() {
        C7402D c7402d = this.f26596s;
        if (c7402d == null) {
            AbstractC5444k.m9032l("player");
            throw null;
        }
        C4662M mo5676O0 = c7402d.mo5676O0();
        C7402D c7402d2 = this.f26596s;
        if (c7402d2 == null) {
            AbstractC5444k.m9032l("player");
            throw null;
        }
        long mo5670L0 = c7402d2.mo5670L0();
        C7402D c7402d3 = this.f26596s;
        if (c7402d3 == null) {
            AbstractC5444k.m9032l("player");
            throw null;
        }
        long mo5731q0 = c7402d3.mo5731q0();
        C7402D c7402d4 = this.f26596s;
        if (c7402d4 != null) {
            m11597h(mo5676O0, AbstractC9053G4.m15175f(mo5670L0, mo5731q0, c7402d4.mo5700b() == 4));
        } else {
            AbstractC5444k.m9032l("player");
            throw null;
        }
    }

    @Override // p396t3.AbstractServiceC11034O0, android.app.Service
    public final void onCreate() {
        super.onCreate();
        C9235a7.f38924a.m15391d(this);
        C12469C c12469c = new C12469C();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c12469c.m19706b(10L, timeUnit);
        c12469c.m19708d(25L, timeUnit);
        c12469c.f52518d.add(new C9189V6());
        C6491A c6491a = new C6491A(new C12470D(c12469c), 16);
        c6491a.f26216p = "FrogMode/1.0";
        C6496e c6496e = new C6496e(new C11272S(this, c6491a), 8, new C7546g(29));
        C7456q c7456q = new C7456q(this);
        c7456q.m12965c(new C0097u(c6496e));
        C4681d c4681d = new C4681d(2, 0, 1, 1, 0, false);
        AbstractC3489c.m6426F(!c7456q.f30736y);
        c7456q.f30722k = c4681d;
        c7456q.f30723l = true;
        AbstractC3489c.m6426F(!c7456q.f30736y);
        c7456q.f30724m = true;
        C7402D m12963a = c7456q.m12963a();
        this.f26596s = m12963a;
        C10463l c10463l = new C10463l(9);
        Bundle bundle = new Bundle();
        Bundle bundle2 = new Bundle();
        C8316O c8316o = AbstractC8318Q.f35904n;
        C8354n0 c8354n0 = C8354n0.f35980q;
        this.f26597t = new C11120v0(this, "frog-listening", m12963a, null, c8354n0, c8354n0, c8354n0, c10463l, bundle, bundle2, new C8991t(new C5885i(this)), true, true);
        f26595z = this;
        C7402D c7402d = this.f26596s;
        if (c7402d == null) {
            AbstractC5444k.m9032l("player");
            throw null;
        }
        c7402d.f30393z.m9382a(new C9311i3(0, this));
    }

    @Override // p396t3.AbstractServiceC11034O0, android.app.Service
    public final void onDestroy() {
        m11598i();
        this.f26599v.removeCallbacksAndMessages(null);
        if (f26595z == this) {
            f26595z = null;
            C9528m0 c9528m0 = f26591A;
            c9528m0.getClass();
            c9528m0.m15773k(null, 0L);
            f26592B = null;
            f26593C.m15772i(null);
        }
        C11120v0 c11120v0 = this.f26597t;
        if (c11120v0 == null) {
            AbstractC5444k.m9032l("session");
            throw null;
        }
        c11120v0.m18379g();
        C7402D c7402d = this.f26596s;
        if (c7402d == null) {
            AbstractC5444k.m9032l("player");
            throw null;
        }
        c7402d.m12804q1();
        super.onDestroy();
    }
}
