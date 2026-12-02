package p317k2;

import java.util.ArrayList;
import p172U1.C4711s;
import p301i6.AbstractC8318Q;
import p308j2.InterfaceC8919h;

/* renamed from: k2.k */
/* loaded from: classes3.dex */
public final class C8982k extends AbstractC8984m implements InterfaceC8919h {

    /* renamed from: r */
    public final AbstractC8985n f37612r;

    public C8982k(C4711s c4711s, AbstractC8318Q abstractC8318Q, AbstractC8985n abstractC8985n, ArrayList arrayList) {
        super(c4711s, abstractC8318Q, abstractC8985n, arrayList);
        this.f37612r = abstractC8985n;
    }

    @Override // p308j2.InterfaceC8919h
    /* renamed from: C */
    public final long mo1733C() {
        return this.f37612r.f37620d;
    }

    @Override // p308j2.InterfaceC8919h
    /* renamed from: E */
    public final long mo1734E(long j8) {
        return this.f37612r.mo15079d(j8);
    }

    @Override // p308j2.InterfaceC8919h
    /* renamed from: G */
    public final long mo1736G(long j8, long j9) {
        return this.f37612r.m15077b(j8, j9);
    }

    @Override // p317k2.AbstractC8984m
    /* renamed from: a */
    public final String mo15074a() {
        return null;
    }

    @Override // p308j2.InterfaceC8919h
    /* renamed from: c */
    public final long mo1754c(long j8) {
        return this.f37612r.m15082g(j8);
    }

    @Override // p317k2.AbstractC8984m
    /* renamed from: d */
    public final C8981j mo15076d() {
        return null;
    }

    @Override // p308j2.InterfaceC8919h
    /* renamed from: e */
    public final long mo1755e(long j8, long j9) {
        return this.f37612r.m15081f(j8, j9);
    }

    @Override // p308j2.InterfaceC8919h
    /* renamed from: j */
    public final long mo1757j(long j8, long j9) {
        return this.f37612r.m15080e(j8, j9);
    }

    @Override // p308j2.InterfaceC8919h
    /* renamed from: q */
    public final long mo1762q(long j8, long j9) {
        return this.f37612r.m15078c(j8, j9);
    }

    @Override // p308j2.InterfaceC8919h
    /* renamed from: t */
    public final long mo1763t(long j8, long j9) {
        AbstractC8985n abstractC8985n = this.f37612r;
        if (abstractC8985n.f37622f != null) {
            return -9223372036854775807L;
        }
        long m15077b = abstractC8985n.m15077b(j8, j9) + abstractC8985n.m15078c(j8, j9);
        return (abstractC8985n.m15080e(m15077b, j8) + abstractC8985n.m15082g(m15077b)) - abstractC8985n.f37625i;
    }

    @Override // p308j2.InterfaceC8919h
    /* renamed from: u */
    public final C8981j mo1764u(long j8) {
        return this.f37612r.mo15083h(this, j8);
    }

    @Override // p308j2.InterfaceC8919h
    /* renamed from: z */
    public final boolean mo1767z() {
        return this.f37612r.mo15084i();
    }

    @Override // p317k2.AbstractC8984m
    /* renamed from: b */
    public final InterfaceC8919h mo15075b() {
        return this;
    }
}
