package p373q5;

import android.content.Context;
import p101L5.C2967i;
import p176U5.C4803b;
import p335m2.RunnableC10124e;
import p421w5.InterfaceC11833b;
import p429x5.C11897g;
import p429x5.C11898h;

/* renamed from: q5.n */
/* loaded from: classes3.dex */
public final class C10717n {

    /* renamed from: e */
    public static volatile C10713j f45639e;

    /* renamed from: a */
    public final C2967i f45640a;

    /* renamed from: b */
    public final C2967i f45641b;

    /* renamed from: c */
    public final InterfaceC11833b f45642c;

    /* renamed from: d */
    public final C11897g f45643d;

    public C10717n(C2967i c2967i, C2967i c2967i2, InterfaceC11833b interfaceC11833b, C11897g c11897g, C11898h c11898h) {
        this.f45640a = c2967i;
        this.f45641b = c2967i2;
        this.f45642c = interfaceC11833b;
        this.f45643d = c11897g;
        c11898h.getClass();
        c11898h.f50297a.execute(new RunnableC10124e(17, c11898h));
    }

    /* renamed from: a */
    public static C10717n m17193a() {
        C10713j c10713j = f45639e;
        if (c10713j != null) {
            return (C10717n) c10713j.f45634q.get();
        }
        throw new IllegalStateException("Not initialized!");
    }

    /* renamed from: b */
    public static void m17194b(Context context) {
        if (f45639e == null) {
            synchronized (C10717n.class) {
                try {
                    if (f45639e == null) {
                        C4803b c4803b = new C4803b();
                        context.getClass();
                        c4803b.f19059m = context;
                        f45639e = c4803b.m7957a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
