package androidx.media3.exoplayer.smoothstreaming;

import java.util.List;
import p003A2.AbstractC0057a;
import p003A2.InterfaceC0038G;
import p003A2.InterfaceC0049S;
import p037E2.InterfaceC0736r;
import p101L5.C2967i;
import p112N.C3113J;
import p125O4.C3317Q2;
import p129P.AbstractC3489c;
import p172U1.C4662M;
import p194W5.C5429g;
import p225a2.InterfaceC5883g;
import p288h2.C7541b;
import p335m2.C10127h;
import p335m2.InterfaceC10135p;
import p335m2.InterfaceC10136q;
import p395t2.AbstractC10980c;
import p419w3.C11728C;
import p427x2.C11889c;

/* loaded from: classes3.dex */
public final class SsMediaSource$Factory implements InterfaceC0049S {

    /* renamed from: a */
    public final C3113J f24937a;

    /* renamed from: b */
    public final InterfaceC5883g f24938b;

    /* renamed from: c */
    public final C2967i f24939c;

    /* renamed from: d */
    public InterfaceC10136q f24940d;

    /* renamed from: e */
    public C2967i f24941e;

    /* renamed from: f */
    public final long f24942f;

    public SsMediaSource$Factory(InterfaceC5883g interfaceC5883g) {
        C3113J c3113j = new C3113J(interfaceC5883g);
        this.f24937a = c3113j;
        this.f24938b = interfaceC5883g;
        this.f24940d = new C10127h(0);
        this.f24941e = new C2967i(8);
        this.f24942f = 30000L;
        this.f24939c = new C2967i(1);
        c3113j.f11144n = true;
    }

    @Override // p003A2.InterfaceC0038G
    /* renamed from: b */
    public final InterfaceC0038G mo78b() {
        return this;
    }

    @Override // p003A2.InterfaceC0038G
    /* renamed from: e */
    public final InterfaceC0038G mo79e(C5429g c5429g) {
        this.f24937a.f11146p = c5429g;
        return this;
    }

    @Override // p003A2.InterfaceC0038G
    /* renamed from: f */
    public final InterfaceC0038G mo80f(boolean z8) {
        this.f24937a.f11144n = z8;
        return this;
    }

    @Override // p003A2.InterfaceC0038G
    /* renamed from: g */
    public final InterfaceC0038G mo81g(AbstractC10980c abstractC10980c) {
        AbstractC3489c.m6424D(abstractC10980c, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
        this.f24940d = abstractC10980c;
        return this;
    }

    @Override // p003A2.InterfaceC0038G
    /* renamed from: h */
    public final AbstractC0057a mo82h(C4662M c4662m) {
        c4662m.f18121b.getClass();
        InterfaceC0736r c11728c = new C11728C(2);
        List list = c4662m.f18121b.f18074e;
        InterfaceC0736r c7541b = !list.isEmpty() ? new C7541b(c11728c, list) : c11728c;
        InterfaceC10135p mo16230f = this.f24940d.mo16230f(c4662m);
        C2967i c2967i = this.f24941e;
        return new C11889c(c4662m, this.f24938b, c7541b, this.f24937a, this.f24939c, mo16230f, c2967i, this.f24942f);
    }

    @Override // p003A2.InterfaceC0038G
    /* renamed from: i */
    public final InterfaceC0038G mo83i(C3317Q2 c3317q2) {
        AbstractC3489c.m6424D(c3317q2, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
        this.f24941e = c3317q2;
        return this;
    }
}
