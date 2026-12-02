package p402u2;

import p003A2.C0086o0;
import p037E2.C0734p;
import p349o.AbstractC10303E;
import p358p.C10463l;

/* renamed from: u2.p */
/* loaded from: classes3.dex */
public final class C11244p {

    /* renamed from: a */
    public final C11243o f47809a;

    /* renamed from: b */
    public final C0734p f47810b;

    /* renamed from: c */
    public final C0086o0 f47811c;

    /* renamed from: d */
    public boolean f47812d;

    /* renamed from: e */
    public boolean f47813e;

    /* renamed from: f */
    public final /* synthetic */ C11245q f47814f;

    public C11244p(C11245q c11245q, C11248t c11248t, int i8, C10463l c10463l) {
        this.f47814f = c11245q;
        this.f47810b = new C0734p(AbstractC10303E.m16467u(i8, "ExoPlayer:RtspMediaPeriod:RtspLoaderWrapper "));
        C0086o0 c0086o0 = new C0086o0(c11245q.f47823m, null, null);
        this.f47811c = c0086o0;
        this.f47809a = new C11243o(c11245q, c11248t, i8, c0086o0, c10463l);
        c0086o0.f307f = c11245q.f47825o;
    }

    /* renamed from: a */
    public final void m18454a() {
        if (this.f47812d) {
            return;
        }
        this.f47809a.f47806b.f47743v = true;
        this.f47812d = true;
        C11245q.m18455a(this.f47814f);
    }
}
