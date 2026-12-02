package p170U;

import java.util.LinkedHashMap;
import p000A.C0013n;
import p000A.InterfaceC0012m;
import p322k7.InterfaceC9517h;

/* renamed from: U.E */
/* loaded from: classes3.dex */
public final class C4593E implements InterfaceC0012m {

    /* renamed from: a */
    public final long f17825a;

    /* renamed from: b */
    public final LinkedHashMap f17826b = new LinkedHashMap();

    /* renamed from: c */
    public final C4592D f17827c;

    public C4593E(C0013n c0013n, long j8) {
        this.f17825a = j8;
        this.f17827c = new C4592D(c0013n.f16a, this);
    }

    @Override // p000A.InterfaceC0012m
    /* renamed from: a */
    public final InterfaceC9517h mo6a() {
        return this.f17827c;
    }
}
