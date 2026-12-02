package p003A2;

import java.io.IOException;
import p037E2.C0734p;
import p037E2.HandlerC0729k;
import p262e2.C6939f;
import p403u3.C11272S;

/* renamed from: A2.b0 */
/* loaded from: classes3.dex */
public final class C0060b0 implements InterfaceC0088p0 {

    /* renamed from: m */
    public final int f154m;

    /* renamed from: n */
    public final /* synthetic */ C0066e0 f155n;

    public C0060b0(C0066e0 c0066e0, int i8) {
        this.f155n = c0066e0;
        this.f154m = i8;
    }

    @Override // p003A2.InterfaceC0088p0
    /* renamed from: c */
    public final void mo177c() {
        C0066e0 c0066e0 = this.f155n;
        c0066e0.f182G[this.f154m].m318z();
        int m5261z = c0066e0.f207p.m5261z(c0066e0.f192Q);
        C0734p c0734p = c0066e0.f216y;
        IOException iOException = c0734p.f2571o;
        if (iOException != null) {
            throw iOException;
        }
        HandlerC0729k handlerC0729k = c0734p.f2570n;
        if (handlerC0729k != null) {
            if (m5261z == Integer.MIN_VALUE) {
                m5261z = handlerC0729k.f2554m;
            }
            IOException iOException2 = handlerC0729k.f2558q;
            if (iOException2 != null && handlerC0729k.f2559r > m5261z) {
                throw iOException2;
            }
        }
    }

    @Override // p003A2.InterfaceC0088p0
    /* renamed from: e */
    public final boolean mo178e() {
        C0066e0 c0066e0 = this.f155n;
        return !c0066e0.m238G() && c0066e0.f182G[this.f154m].m316x(c0066e0.f202a0);
    }

    @Override // p003A2.InterfaceC0088p0
    /* renamed from: i */
    public final int mo179i(C11272S c11272s, C6939f c6939f, int i8) {
        C0066e0 c0066e0 = this.f155n;
        if (c0066e0.m238G()) {
            return -3;
        }
        int i9 = this.f154m;
        c0066e0.m232A(i9);
        int m286C = c0066e0.f182G[i9].m286C(c11272s, c6939f, i8, c0066e0.f202a0);
        if (m286C == -3) {
            c0066e0.m234C(i9);
        }
        return m286C;
    }

    @Override // p003A2.InterfaceC0088p0
    /* renamed from: w */
    public final int mo180w(long j8) {
        C0066e0 c0066e0 = this.f155n;
        if (c0066e0.m238G()) {
            return 0;
        }
        int i8 = this.f154m;
        c0066e0.m232A(i8);
        C0086o0 c0086o0 = c0066e0.f182G[i8];
        int m314v = c0086o0.m314v(j8, c0066e0.f202a0);
        c0086o0.m292I(m314v);
        if (m314v == 0) {
            c0066e0.m234C(i8);
        }
        return m314v;
    }
}
