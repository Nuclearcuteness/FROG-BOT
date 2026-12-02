package androidx.compose.foundation;

import android.view.View;
import p062H0.AbstractC1368Y;
import p062H0.AbstractC1382g;
import p112N.C3122T;
import p112N.C3123U;
import p121O0.C3235w;
import p195W6.AbstractC5444k;
import p244c1.C6450e;
import p244c1.InterfaceC6447b;
import p271f3.AbstractC7166j;
import p295i0.AbstractC7737p;
import p395t2.AbstractC10980c;
import p415w.AbstractC11675j0;
import p415w.C11673i0;
import p415w.InterfaceC11697u0;

/* loaded from: classes3.dex */
public final class MagnifierElement extends AbstractC1368Y {

    /* renamed from: m */
    public final C3122T f24324m;

    /* renamed from: n */
    public final C3123U f24325n;

    /* renamed from: o */
    public final InterfaceC11697u0 f24326o;

    public MagnifierElement(C3122T c3122t, C3123U c3123u, InterfaceC11697u0 interfaceC11697u0) {
        this.f24324m = c3122t;
        this.f24325n = c3123u;
        this.f24326o = interfaceC11697u0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MagnifierElement)) {
            return false;
        }
        C3122T c3122t = ((MagnifierElement) obj).f24324m;
        return false;
    }

    public final int hashCode() {
        return this.f24326o.hashCode() + ((this.f24325n.hashCode() + ((((Float.floatToIntBits(Float.NaN) + AbstractC10980c.m17928j(Float.NaN, (AbstractC7166j.m12518l(9205357640488583168L) + ((((Float.floatToIntBits(Float.NaN) + (this.f24324m.hashCode() * 961)) * 31) + 1231) * 31)) * 31, 31)) * 31) + 1231) * 31)) * 31);
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: i */
    public final AbstractC7737p mo2971i() {
        return new C11673i0(this.f24324m, this.f24325n, this.f24326o);
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: o */
    public final void mo2972o(AbstractC7737p abstractC7737p) {
        C11673i0 c11673i0 = (C11673i0) abstractC7737p;
        c11673i0.getClass();
        InterfaceC11697u0 interfaceC11697u0 = c11673i0.f49411B;
        View view = c11673i0.f49412C;
        InterfaceC6447b interfaceC6447b = c11673i0.f49413D;
        c11673i0.f49420z = this.f24324m;
        c11673i0.f49410A = this.f24325n;
        InterfaceC11697u0 interfaceC11697u02 = this.f24326o;
        c11673i0.f49411B = interfaceC11697u02;
        View m3018s = AbstractC1382g.m3018s(c11673i0);
        InterfaceC6447b interfaceC6447b2 = AbstractC1382g.m3016q(c11673i0).f4646E;
        if (c11673i0.f49414E != null) {
            C3235w c3235w = AbstractC11675j0.f49424a;
            if (((!Float.isNaN(Float.NaN) || !Float.isNaN(Float.NaN)) && !interfaceC11697u02.mo18915b()) || !C6450e.m11067b(Float.NaN, Float.NaN) || !C6450e.m11067b(Float.NaN, Float.NaN) || !interfaceC11697u02.equals(interfaceC11697u0) || !m3018s.equals(view) || !AbstractC5444k.m9023c(interfaceC6447b2, interfaceC6447b)) {
                c11673i0.m18890z0();
            }
        }
        c11673i0.m18887A0();
    }
}
