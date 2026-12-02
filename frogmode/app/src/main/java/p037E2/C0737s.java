package p037E2;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;
import p003A2.C0105y;
import p129P.AbstractC3489c;
import p199X1.AbstractC5617G;
import p225a2.C5872G;
import p225a2.C5887k;
import p225a2.C5889m;
import p225a2.InterfaceC5884h;

/* renamed from: E2.s */
/* loaded from: classes3.dex */
public final class C0737s implements InterfaceC0730l {

    /* renamed from: m */
    public final long f2572m;

    /* renamed from: n */
    public final C5889m f2573n;

    /* renamed from: o */
    public final int f2574o;

    /* renamed from: p */
    public final C5872G f2575p;

    /* renamed from: q */
    public final InterfaceC0736r f2576q;

    /* renamed from: r */
    public volatile Object f2577r;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C0737s(InterfaceC5884h interfaceC5884h, Uri uri, int i8, InterfaceC0736r interfaceC0736r) {
        this(interfaceC5884h, new C5889m(uri, 0L, 1, null, r6, 0L, -1L, null, 1), i8, interfaceC0736r);
        Map map = Collections.EMPTY_MAP;
        AbstractC3489c.m6428H(uri, "The uri must be set.");
    }

    @Override // p037E2.InterfaceC0730l
    /* renamed from: d */
    public final void mo175d() {
        this.f2575p.f23124n = 0L;
        C5887k c5887k = new C5887k(this.f2575p, this.f2573n);
        try {
            c5887k.m9747b();
            Uri mo342D = this.f2575p.f23123m.mo342D();
            mo342D.getClass();
            this.f2577r = this.f2576q.mo1600X(mo342D, c5887k);
        } finally {
            AbstractC5617G.m9294g(c5887k);
        }
    }

    public C0737s(InterfaceC5884h interfaceC5884h, C5889m c5889m, int i8, InterfaceC0736r interfaceC0736r) {
        this.f2575p = new C5872G(interfaceC5884h);
        this.f2573n = c5889m;
        this.f2574o = i8;
        this.f2576q = interfaceC0736r;
        this.f2572m = C0105y.f406d.getAndIncrement();
    }

    @Override // p037E2.InterfaceC0730l
    /* renamed from: k */
    public final void mo176k() {
    }
}
