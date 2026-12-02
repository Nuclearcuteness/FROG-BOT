package p060G7;

import java.io.IOException;
import p042E7.C0940m;
import p136P7.C3569E;
import p136P7.C3577M;
import p136P7.C3588j;
import p136P7.C3597s;
import p136P7.InterfaceC3575K;
import p195W6.AbstractC5444k;

/* renamed from: G7.b */
/* loaded from: classes.dex */
public abstract class AbstractC1334b implements InterfaceC3575K {

    /* renamed from: m */
    public final C3597s f4601m;

    /* renamed from: n */
    public boolean f4602n;

    /* renamed from: o */
    public final /* synthetic */ C1340h f4603o;

    public AbstractC1334b(C1340h c1340h) {
        this.f4603o = c1340h;
        this.f4601m = new C3597s(((C3569E) c1340h.f4621d).f12941m.mo1176a());
    }

    @Override // p136P7.InterfaceC3575K
    /* renamed from: a */
    public final C3577M mo1176a() {
        return this.f4601m;
    }

    /* renamed from: b */
    public final void m2815b() {
        C1340h c1340h = this.f4603o;
        int i8 = c1340h.f4618a;
        if (i8 == 6) {
            return;
        }
        if (i8 != 5) {
            throw new IllegalStateException("state: " + c1340h.f4618a);
        }
        C3597s c3597s = this.f4601m;
        C3577M c3577m = c3597s.f13010e;
        c3597s.f13010e = C3577M.f12957d;
        c3577m.mo6611a();
        c3577m.mo6612b();
        c1340h.f4618a = 6;
    }

    @Override // p136P7.InterfaceC3575K
    /* renamed from: d */
    public long mo1177d(C3588j c3588j, long j8) {
        C1340h c1340h = this.f4603o;
        AbstractC5444k.m9028h(c3588j, "sink");
        try {
            return ((C3569E) c1340h.f4621d).mo1177d(c3588j, j8);
        } catch (IOException e3) {
            ((C0940m) c1340h.f4620c).m2027l();
            m2815b();
            throw e3;
        }
    }
}
