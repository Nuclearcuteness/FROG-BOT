package p118N5;

import java.util.Set;
import p101L5.C2959a;
import p110M5.InterfaceC3084c;
import p134P5.InterfaceC3539b;
import p134P5.InterfaceC3543f;
import p339m6.RunnableC10201z;

/* renamed from: N5.r */
/* loaded from: classes3.dex */
public final class C3198r implements InterfaceC3539b {

    /* renamed from: a */
    public final InterfaceC3084c f11550a;

    /* renamed from: b */
    public final C3182b f11551b;

    /* renamed from: c */
    public InterfaceC3543f f11552c = null;

    /* renamed from: d */
    public Set f11553d = null;

    /* renamed from: e */
    public boolean f11554e = false;

    /* renamed from: f */
    public final /* synthetic */ C3185e f11555f;

    public C3198r(C3185e c3185e, InterfaceC3084c interfaceC3084c, C3182b c3182b) {
        this.f11555f = c3185e;
        this.f11550a = interfaceC3084c;
        this.f11551b = c3182b;
    }

    @Override // p134P5.InterfaceC3539b
    /* renamed from: a */
    public final void mo5600a(C2959a c2959a) {
        this.f11555f.f11524y.post(new RunnableC10201z((Object) this, false, (Object) c2959a, 5));
    }

    /* renamed from: b */
    public final void m5601b(C2959a c2959a) {
        C3196p c3196p = (C3196p) this.f11555f.f11521v.get(this.f11551b);
        if (c3196p != null) {
            c3196p.m5598n(c2959a);
        }
    }
}
