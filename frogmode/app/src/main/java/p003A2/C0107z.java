package p003A2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p029D2.InterfaceC0583x;
import p037E2.C0723e;
import p199X1.AbstractC5617G;
import p279g2.C7398A0;
import p279g2.C7415Q;

/* renamed from: A2.z */
/* loaded from: classes3.dex */
public final class C0107z implements InterfaceC0037F, InterfaceC0036E {

    /* renamed from: m */
    public final C0039H f412m;

    /* renamed from: n */
    public final long f413n;

    /* renamed from: o */
    public final C0723e f414o;

    /* renamed from: p */
    public AbstractC0057a f415p;

    /* renamed from: q */
    public InterfaceC0037F f416q;

    /* renamed from: r */
    public InterfaceC0036E f417r;

    /* renamed from: s */
    public long f418s = -9223372036854775807L;

    public C0107z(C0039H c0039h, C0723e c0723e, long j8) {
        this.f412m = c0039h;
        this.f414o = c0723e;
        this.f413n = j8;
    }

    /* renamed from: a */
    public final void m347a(C0039H c0039h) {
        long j8 = this.f418s;
        if (j8 == -9223372036854775807L) {
            j8 = this.f413n;
        }
        AbstractC0057a abstractC0057a = this.f415p;
        abstractC0057a.getClass();
        InterfaceC0037F mo51c = abstractC0057a.mo51c(c0039h, this.f414o, j8);
        this.f416q = mo51c;
        if (this.f417r != null) {
            mo51c.mo70d(this, j8);
        }
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: b */
    public final long mo69b(long j8, C7398A0 c7398a0) {
        InterfaceC0037F interfaceC0037F = this.f416q;
        String str = AbstractC5617G.f22445a;
        return interfaceC0037F.mo69b(j8, c7398a0);
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: d */
    public final void mo70d(InterfaceC0036E interfaceC0036E, long j8) {
        this.f417r = interfaceC0036E;
        InterfaceC0037F interfaceC0037F = this.f416q;
        if (interfaceC0037F != null) {
            long j9 = this.f418s;
            if (j9 == -9223372036854775807L) {
                j9 = this.f413n;
            }
            interfaceC0037F.mo70d(this, j9);
        }
    }

    @Override // p003A2.InterfaceC0092r0
    /* renamed from: f */
    public final boolean mo156f() {
        InterfaceC0037F interfaceC0037F = this.f416q;
        return interfaceC0037F != null && interfaceC0037F.mo156f();
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: g */
    public final long mo71g(InterfaceC0583x[] interfaceC0583xArr, boolean[] zArr, InterfaceC0088p0[] interfaceC0088p0Arr, boolean[] zArr2, long j8) {
        long j9 = this.f418s;
        long j10 = (j9 == -9223372036854775807L || j8 != this.f413n) ? j8 : j9;
        this.f418s = -9223372036854775807L;
        InterfaceC0037F interfaceC0037F = this.f416q;
        String str = AbstractC5617G.f22445a;
        return interfaceC0037F.mo71g(interfaceC0583xArr, zArr, interfaceC0088p0Arr, zArr2, j10);
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: h */
    public final List mo72h(ArrayList arrayList) {
        return Collections.EMPTY_LIST;
    }

    @Override // p003A2.InterfaceC0092r0
    /* renamed from: j */
    public final boolean mo157j(C7415Q c7415q) {
        InterfaceC0037F interfaceC0037F = this.f416q;
        return interfaceC0037F != null && interfaceC0037F.mo157j(c7415q);
    }

    @Override // p003A2.InterfaceC0036E
    /* renamed from: k */
    public final void mo68k(InterfaceC0037F interfaceC0037F) {
        InterfaceC0036E interfaceC0036E = this.f417r;
        String str = AbstractC5617G.f22445a;
        interfaceC0036E.mo68k(this);
    }

    @Override // p003A2.InterfaceC0092r0
    /* renamed from: l */
    public final long mo158l() {
        InterfaceC0037F interfaceC0037F = this.f416q;
        String str = AbstractC5617G.f22445a;
        return interfaceC0037F.mo158l();
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: m */
    public final long mo73m() {
        InterfaceC0037F interfaceC0037F = this.f416q;
        String str = AbstractC5617G.f22445a;
        return interfaceC0037F.mo73m();
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: o */
    public final C0031B0 mo74o() {
        InterfaceC0037F interfaceC0037F = this.f416q;
        String str = AbstractC5617G.f22445a;
        return interfaceC0037F.mo74o();
    }

    @Override // p003A2.InterfaceC0092r0
    /* renamed from: p */
    public final long mo159p() {
        InterfaceC0037F interfaceC0037F = this.f416q;
        String str = AbstractC5617G.f22445a;
        return interfaceC0037F.mo159p();
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: r */
    public final void mo75r() {
        InterfaceC0037F interfaceC0037F = this.f416q;
        if (interfaceC0037F != null) {
            interfaceC0037F.mo75r();
            return;
        }
        AbstractC0057a abstractC0057a = this.f415p;
        if (abstractC0057a != null) {
            abstractC0057a.mo162l();
        }
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: s */
    public final void mo76s(long j8, boolean z8) {
        InterfaceC0037F interfaceC0037F = this.f416q;
        String str = AbstractC5617G.f22445a;
        interfaceC0037F.mo76s(j8, z8);
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: t */
    public final long mo77t(long j8) {
        InterfaceC0037F interfaceC0037F = this.f416q;
        String str = AbstractC5617G.f22445a;
        return interfaceC0037F.mo77t(j8);
    }

    @Override // p003A2.InterfaceC0092r0
    /* renamed from: u */
    public final void mo160u(long j8) {
        InterfaceC0037F interfaceC0037F = this.f416q;
        String str = AbstractC5617G.f22445a;
        interfaceC0037F.mo160u(j8);
    }

    @Override // p003A2.InterfaceC0090q0
    /* renamed from: v */
    public final void mo161v(InterfaceC0092r0 interfaceC0092r0) {
        InterfaceC0036E interfaceC0036E = this.f417r;
        String str = AbstractC5617G.f22445a;
        interfaceC0036E.mo161v(this);
    }
}
