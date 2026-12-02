package p162T;

import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.BorderModifierNodeElement;
import androidx.compose.p231ui.graphics.AbstractC6096a;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import p000A.C0013n;
import p008B.AbstractC0203L;
import p186V6.InterfaceC5040a;
import p188W.AbstractC5157r;
import p188W.C5150n0;
import p188W.C5155q;
import p188W.C5173z;
import p244c1.C6450e;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p333m0.AbstractC10102f;
import p359p0.AbstractC10513V;
import p359p0.C10548x;
import p359p0.InterfaceC10521b0;
import p415w.C11700w;

/* renamed from: T.f3 */
/* loaded from: classes.dex */
public abstract class AbstractC4358f3 {

    /* renamed from: a */
    public static final C5173z f16663a = new C5173z(C4375j0.f16826x);

    /* renamed from: a */
    public static final void m7462a(InterfaceC7738q interfaceC7738q, InterfaceC10521b0 interfaceC10521b0, long j8, long j9, float f8, float f9, C11700w c11700w, C6928a c6928a, C5155q c5155q, int i8, int i9) {
        if ((i9 & 1) != 0) {
            interfaceC7738q = C7735n.f31624m;
        }
        if ((i9 & 2) != 0) {
            interfaceC10521b0 = AbstractC10513V.f44630a;
        }
        if ((i9 & 8) != 0) {
            j9 = AbstractC4380k0.m7491b(j8, c5155q);
        }
        if ((i9 & 16) != 0) {
            f8 = 0;
        }
        if ((i9 & 32) != 0) {
            f9 = 0;
        }
        if ((i9 & 64) != 0) {
            c11700w = null;
        }
        C5173z c5173z = f16663a;
        float f10 = f8 + ((C6450e) c5155q.m8530l(c5173z)).f25985m;
        AbstractC5157r.m8574b(new C5150n0[]{AbstractC0203L.m505f(j9, AbstractC4425t0.f17068a), c5173z.mo8381a(new C6450e(f10))}, AbstractC6929b.m12224b(-70914509, new C4343c3(interfaceC7738q, interfaceC10521b0, j8, f10, c11700w, f9, c6928a), c5155q), c5155q, 56);
    }

    /* renamed from: b */
    public static final void m7463b(InterfaceC5040a interfaceC5040a, InterfaceC7738q interfaceC7738q, boolean z8, InterfaceC10521b0 interfaceC10521b0, long j8, long j9, float f8, C11700w c11700w, C0013n c0013n, C6928a c6928a, C5155q c5155q, int i8, int i9) {
        boolean z9 = (i9 & 4) != 0 ? true : z8;
        long m7491b = (i9 & 32) != 0 ? AbstractC4380k0.m7491b(j8, c5155q) : j9;
        float f9 = 0;
        float f10 = (i9 & 128) != 0 ? 0 : f8;
        C11700w c11700w2 = (i9 & 256) != 0 ? null : c11700w;
        C0013n c0013n2 = (i9 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) != 0 ? null : c0013n;
        C5173z c5173z = f16663a;
        float f11 = ((C6450e) c5155q.m8530l(c5173z)).f25985m + f9;
        AbstractC5157r.m8574b(new C5150n0[]{AbstractC0203L.m505f(m7491b, AbstractC4425t0.f17068a), c5173z.mo8381a(new C6450e(f11))}, AbstractC6929b.m12224b(1279702876, new C4348d3(interfaceC7738q, interfaceC10521b0, j8, f11, c11700w2, c0013n2, z9, interfaceC5040a, f10, c6928a), c5155q), c5155q, 56);
    }

    /* renamed from: c */
    public static final InterfaceC7738q m7464c(InterfaceC7738q interfaceC7738q, InterfaceC10521b0 interfaceC10521b0, long j8, C11700w c11700w, float f8) {
        InterfaceC10521b0 interfaceC10521b02;
        InterfaceC7738q interfaceC7738q2;
        InterfaceC7738q interfaceC7738q3 = C7735n.f31624m;
        if (f8 > 0.0f) {
            interfaceC10521b02 = interfaceC10521b0;
            interfaceC7738q2 = AbstractC6096a.m10267b(interfaceC7738q3, 0.0f, 0.0f, 0.0f, f8, 0.0f, interfaceC10521b02, false, 124895);
        } else {
            interfaceC10521b02 = interfaceC10521b0;
            interfaceC7738q2 = interfaceC7738q3;
        }
        InterfaceC7738q mo483j = interfaceC7738q.mo483j(interfaceC7738q2);
        if (c11700w != null) {
            interfaceC7738q3 = new BorderModifierNodeElement(c11700w.f49528a, c11700w.f49529b, interfaceC10521b02);
        }
        return AbstractC10102f.m16047N(AbstractC6065a.m10176b(mo483j.mo483j(interfaceC7738q3), j8, interfaceC10521b02), interfaceC10521b02);
    }

    /* renamed from: d */
    public static final long m7465d(long j8, float f8, C5155q c5155q) {
        C4370i0 c4370i0 = (C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a);
        boolean booleanValue = ((Boolean) c5155q.m8530l(AbstractC4380k0.f16861b)).booleanValue();
        if (!C10548x.m17062d(j8, c4370i0.f16783p) || !booleanValue) {
            return j8;
        }
        boolean m11067b = C6450e.m11067b(f8, 0);
        long j9 = c4370i0.f16783p;
        return m11067b ? j9 : AbstractC10513V.m16905o(C10548x.m17061c(((((float) Math.log(f8 + 1)) * 4.5f) + 2.0f) / 100.0f, c4370i0.f16787t), j9);
    }
}
