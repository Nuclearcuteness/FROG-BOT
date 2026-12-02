package p134P5;

import p101L5.C2959a;
import p110M5.InterfaceC3089h;
import p274f6.C7320a;

/* renamed from: P5.h */
/* loaded from: classes3.dex */
public final class C3545h implements InterfaceC3539b {

    /* renamed from: b */
    public static C3545h f12880b;

    /* renamed from: c */
    public static final C3546i f12881c = new C3546i(0, 0, 0, false, false);

    /* renamed from: a */
    public Object f12882a;

    public /* synthetic */ C3545h(Object obj) {
        this.f12882a = obj;
    }

    /* renamed from: b */
    public static synchronized C3545h m6528b() {
        C3545h c3545h;
        synchronized (C3545h.class) {
            try {
                if (f12880b == null) {
                    f12880b = new C3545h();
                }
                c3545h = f12880b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c3545h;
    }

    @Override // p134P5.InterfaceC3539b
    /* renamed from: a */
    public void mo5600a(C2959a c2959a) {
        boolean z8 = c2959a.f10692n == 0;
        C7320a c7320a = (C7320a) this.f12882a;
        if (z8) {
            c7320a.mo5469y(null, c7320a.f26723J);
            return;
        }
        C3545h c3545h = c7320a.f26715B;
        if (c3545h != null) {
            ((InterfaceC3089h) c3545h.f12882a).mo5475D0(c2959a);
        }
    }
}
