package p290h4;

import android.content.Context;
import android.os.Trace;
import androidx.compose.p231ui.platform.AndroidCompositionLocals_androidKt;
import coil.compose.ContentPainterElement;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import p013B4.C0340b;
import p041E6.C0900B;
import p044F0.InterfaceC1031j;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p070I0.AbstractC1555K0;
import p091K4.C2679x7;
import p121O0.AbstractC3225m;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5115V0;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p273f5.C7267i0;
import p281g4.C7484a;
import p281g4.C7494k;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7730i;
import p295i0.InterfaceC7725d;
import p295i0.InterfaceC7738q;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p359p0.C10532h;
import p380r4.C10780g;
import p380r4.C10781h;
import p389s4.C10883e;
import p389s4.InterfaceC10887i;
import p400u0.AbstractC11205b;
import p408v0.C11428g;

/* renamed from: h4.p */
/* loaded from: classes.dex */
public abstract class AbstractC7585p {

    /* renamed from: a */
    public static final C7584o f31322a = new C7584o();

    /* renamed from: b */
    public static final C7593x f31323b = new C7593x();

    /* renamed from: a */
    public static final void m13182a(final C7586q c7586q, final String str, final InterfaceC7738q interfaceC7738q, final InterfaceC5042c interfaceC5042c, final C7267i0 c7267i0, final InterfaceC7725d interfaceC7725d, final InterfaceC1031j interfaceC1031j, final float f8, C5155q c5155q, final int i8, final int i9) {
        int i10;
        InterfaceC5042c interfaceC5042c2;
        int i11;
        c5155q.m8509a0(-421592773);
        if ((i8 & 14) == 0) {
            i10 = (c5155q.m8520g(c7586q) ? 4 : 2) | i8;
        } else {
            i10 = i8;
        }
        if ((i8 & 112) == 0) {
            i10 |= c5155q.m8520g(str) ? 32 : 16;
        }
        if ((i8 & 896) == 0) {
            i10 |= c5155q.m8520g(interfaceC7738q) ? 256 : 128;
        }
        if ((i8 & 7168) == 0) {
            interfaceC5042c2 = interfaceC5042c;
            i10 |= c5155q.m8524i(interfaceC5042c2) ? 2048 : 1024;
        } else {
            interfaceC5042c2 = interfaceC5042c;
        }
        if ((i8 & 57344) == 0) {
            i10 |= c5155q.m8524i(c7267i0) ? 16384 : 8192;
        }
        if ((i8 & 458752) == 0) {
            i10 |= c5155q.m8520g(interfaceC7725d) ? 131072 : 65536;
        }
        if ((i8 & 3670016) == 0) {
            i10 |= c5155q.m8520g(interfaceC1031j) ? 1048576 : 524288;
        }
        if ((i8 & 29360128) == 0) {
            i10 |= c5155q.m8514d(f8) ? 8388608 : 4194304;
        }
        if ((234881024 & i8) == 0) {
            i10 |= c5155q.m8520g(null) ? 67108864 : 33554432;
        }
        if ((1879048192 & i8) == 0) {
            i10 |= c5155q.m8516e(1) ? 536870912 : 268435456;
        }
        if ((i9 & 14) == 0) {
            i11 = i9 | (c5155q.m8522h(true) ? 4 : 2);
        } else {
            i11 = i9;
        }
        if ((1533916891 & i10) == 306783378 && (i11 & 11) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C10781h m13174b = AbstractC7569D.m13174b(c7586q.f31324a, interfaceC1031j, c5155q);
            int i12 = i10 >> 3;
            int i13 = i10 >> 6;
            int i14 = i13 & 57344;
            C7583n m13187f = m13187f(m13174b, c7586q.f31326c, interfaceC5042c2, c7267i0, interfaceC1031j, c7586q.f31325b, c5155q, (i12 & 7168) | (i12 & 896) | 72 | i14 | ((i10 >> 12) & 458752), 0);
            InterfaceC10887i interfaceC10887i = m13174b.f45928x;
            m13185d(interfaceC10887i instanceof C7590u ? interfaceC7738q.mo483j((InterfaceC7738q) interfaceC10887i) : interfaceC7738q, m13187f, str, interfaceC7725d, interfaceC1031j, f8, c5155q, ((i10 << 3) & 896) | (i13 & 7168) | i14 | (i13 & 458752) | (i13 & 3670016) | ((i11 << 21) & 29360128));
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new InterfaceC5044e() { // from class: h4.a
                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int m8587h0 = AbstractC5157r.m8587h0(i8 | 1);
                    int m8587h02 = AbstractC5157r.m8587h0(i9);
                    C7586q c7586q2 = C7586q.this;
                    InterfaceC1031j interfaceC1031j2 = interfaceC1031j;
                    float f9 = f8;
                    AbstractC7585p.m13182a(c7586q2, str, interfaceC7738q, interfaceC5042c, c7267i0, interfaceC7725d, interfaceC1031j2, f9, (C5155q) obj, m8587h0, m8587h02);
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: b */
    public static final void m13183b(Object obj, String str, InterfaceC7738q interfaceC7738q, AbstractC11205b abstractC11205b, AbstractC11205b abstractC11205b2, AbstractC11205b abstractC11205b3, InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2, InterfaceC5042c interfaceC5042c3, InterfaceC7725d interfaceC7725d, InterfaceC1031j interfaceC1031j, C5155q c5155q, int i8, int i9, int i10) {
        int i11 = 3;
        c5155q.m8507Z(1693837359);
        AbstractC11205b abstractC11205b4 = (i10 & 8) != 0 ? null : abstractC11205b;
        AbstractC11205b abstractC11205b5 = (i10 & 16) != 0 ? null : abstractC11205b2;
        AbstractC11205b abstractC11205b6 = (i10 & 32) != 0 ? abstractC11205b5 : abstractC11205b3;
        InterfaceC5042c interfaceC5042c4 = (i10 & 64) != 0 ? null : interfaceC5042c;
        InterfaceC5042c interfaceC5042c5 = (i10 & 128) != 0 ? null : interfaceC5042c2;
        InterfaceC5042c interfaceC5042c6 = (i10 & 256) != 0 ? null : interfaceC5042c3;
        InterfaceC7725d interfaceC7725d2 = (i10 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) != 0 ? C7723b.f31603q : interfaceC7725d;
        C7593x c7593x = f31323b;
        C7494k m13186e = m13186e(AbstractC7594y.f31349a, c5155q);
        int i12 = i8 << 3;
        int i13 = (i8 & 112) | 2392584 | (i12 & 7168) | (i12 & 29360128) | (i12 & 234881024) | (i12 & 1879048192);
        int i14 = i9 << 3;
        int i15 = (i14 & 3670016) | ((i8 >> 27) & 14) | (i14 & 112) | (i14 & 896) | (i14 & 7168) | (57344 & i14) | (i14 & 458752);
        c5155q.m8507Z(-1481548872);
        InterfaceC7725d interfaceC7725d3 = interfaceC7725d2;
        C7586q c7586q = new C7586q(obj, c7593x, m13186e);
        C10883e c10883e = AbstractC7569D.f31270b;
        InterfaceC5042c c7267i0 = (abstractC11205b4 == null && abstractC11205b5 == null && abstractC11205b6 == null) ? C7583n.f31306F : new C7267i0(abstractC11205b4, abstractC11205b6, abstractC11205b5, i11);
        int i16 = i15 << 15;
        m13182a(c7586q, str, interfaceC7738q, c7267i0, (interfaceC5042c4 == null && interfaceC5042c5 == null && interfaceC5042c6 == null) ? null : new C7267i0(interfaceC5042c4, interfaceC5042c5, interfaceC5042c6, 2), interfaceC7725d3, interfaceC1031j, 1.0f, c5155q, ((i13 >> 3) & 896) | (i13 & 112) | (i16 & 458752) | (i16 & 3670016) | (i16 & 29360128) | (i16 & 234881024) | (i16 & 1879048192), (i15 >> 15) & 14);
        c5155q.m8536q(false);
        c5155q.m8536q(false);
    }

    /* renamed from: c */
    public static final void m13184c(Object obj, String str, InterfaceC7738q interfaceC7738q, C7730i c7730i, InterfaceC1031j interfaceC1031j, C5155q c5155q, int i8, int i9) {
        c5155q.m8507Z(1451072229);
        C0340b c0340b = C7583n.f31306F;
        C7730i c7730i2 = (i9 & 32) != 0 ? C7723b.f31603q : c7730i;
        float f8 = (i9 & 128) != 0 ? 1.0f : 0.18f;
        C7593x c7593x = f31323b;
        C7494k m13186e = m13186e(AbstractC7594y.f31349a, c5155q);
        int i10 = i8 << 3;
        int i11 = (i8 & 112) | 520 | (i10 & 7168) | (i10 & 57344) | (i10 & 458752) | (i10 & 3670016) | (i10 & 29360128) | (i10 & 234881024) | (i10 & 1879048192);
        c5155q.m8507Z(2032051394);
        C7586q c7586q = new C7586q(obj, c7593x, m13186e);
        int i12 = i11 >> 3;
        m13182a(c7586q, str, interfaceC7738q, c0340b, null, c7730i2, interfaceC1031j, f8, c5155q, (i11 & 112) | (i12 & 896) | (i12 & 7168) | (i12 & 57344) | (i12 & 458752) | (i12 & 3670016) | (i12 & 29360128) | (i12 & 234881024) | ((((i8 >> 27) & 14) << 27) & 1879048192), 0);
        c5155q.m8536q(false);
        c5155q.m8536q(false);
    }

    /* renamed from: d */
    public static final void m13185d(final InterfaceC7738q interfaceC7738q, final C7583n c7583n, final String str, final InterfaceC7725d interfaceC7725d, final InterfaceC1031j interfaceC1031j, final float f8, C5155q c5155q, final int i8) {
        int i9;
        int i10 = 0;
        c5155q.m8509a0(777774312);
        if ((i8 & 14) == 0) {
            i9 = (c5155q.m8520g(interfaceC7738q) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 112) == 0) {
            i9 |= c5155q.m8520g(c7583n) ? 32 : 16;
        }
        if ((i8 & 896) == 0) {
            i9 |= c5155q.m8520g(str) ? 256 : 128;
        }
        if ((i8 & 7168) == 0) {
            i9 |= c5155q.m8520g(interfaceC7725d) ? 2048 : 1024;
        }
        if ((57344 & i8) == 0) {
            i9 |= c5155q.m8520g(interfaceC1031j) ? 16384 : 8192;
        }
        if ((458752 & i8) == 0) {
            i9 |= c5155q.m8514d(f8) ? 131072 : 65536;
        }
        if ((3670016 & i8) == 0) {
            i9 |= c5155q.m8520g(null) ? 1048576 : 524288;
        }
        if ((29360128 & i8) == 0) {
            i9 |= c5155q.m8522h(true) ? 8388608 : 4194304;
        }
        if ((i9 & 23967451) == 4793490 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C10883e c10883e = AbstractC7569D.f31270b;
            InterfaceC7738q mo483j = AbstractC10102f.m16048O(str != null ? AbstractC3225m.m5612a(interfaceC7738q, false, new C2679x7(8, str)) : interfaceC7738q).mo483j(new ContentPainterElement(c7583n, interfaceC7725d, interfaceC1031j, f8));
            C7573d c7573d = C7573d.f31290a;
            c5155q.m8507Z(544976794);
            int i11 = c5155q.f20740P;
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, mo483j);
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q.m8507Z(1405779621);
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(new C7572c(i10, c1388j));
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, c7573d);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i11))) {
                AbstractC10303E.m16437A(i11, c5155q, i11, c1386i);
            }
            AbstractC5147m.m8422A(c5155q, true, false, false);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new InterfaceC5044e() { // from class: h4.b
                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int m8587h0 = AbstractC5157r.m8587h0(i8 | 1);
                    C7583n c7583n2 = c7583n;
                    InterfaceC1031j interfaceC1031j2 = interfaceC1031j;
                    float f9 = f8;
                    AbstractC7585p.m13185d(InterfaceC7738q.this, c7583n2, str, interfaceC7725d, interfaceC1031j2, f9, (C5155q) obj, m8587h0);
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: e */
    public static final C7494k m13186e(C5115V0 c5115v0, C5155q c5155q) {
        C7494k c7494k = (C7494k) c5155q.m8530l(c5115v0);
        return c7494k == null ? C7484a.m13007a((Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b)) : c7494k;
    }

    /* renamed from: f */
    public static final C7583n m13187f(Object obj, C7494k c7494k, InterfaceC5042c interfaceC5042c, C7267i0 c7267i0, InterfaceC1031j interfaceC1031j, C7593x c7593x, C5155q c5155q, int i8, int i9) {
        c5155q.m8507Z(1645646697);
        if ((i9 & 64) != 0) {
            c7593x = f31323b;
        }
        C7583n m13188g = m13188g(new C7586q(obj, c7593x, c7494k), interfaceC5042c, c7267i0, interfaceC1031j, c5155q);
        c5155q.m8536q(false);
        return m13188g;
    }

    /* renamed from: g */
    public static final C7583n m13188g(C7586q c7586q, InterfaceC5042c interfaceC5042c, C7267i0 c7267i0, InterfaceC1031j interfaceC1031j, C5155q c5155q) {
        c5155q.m8507Z(952940650);
        Trace.beginSection("rememberAsyncImagePainter");
        try {
            C10781h m13173a = AbstractC7569D.m13173a(c7586q.f31324a, c5155q);
            m13190i(m13173a);
            c5155q.m8507Z(1094691773);
            Object m8497O = c5155q.m8497O();
            C5112U c5112u = C5145l.f20694a;
            C7494k c7494k = c7586q.f31326c;
            if (m8497O == c5112u) {
                m8497O = new C7583n(m13173a, c7494k);
                c5155q.m8525i0(m8497O);
            }
            C7583n c7583n = (C7583n) m8497O;
            c5155q.m8536q(false);
            c7583n.f31319x = interfaceC5042c;
            c7583n.f31320y = c7267i0;
            c7583n.f31321z = interfaceC1031j;
            c7583n.f31307A = 1;
            c7583n.f31308B = ((Boolean) c5155q.m8530l(AbstractC1555K0.f5456a)).booleanValue();
            c7583n.f31311E.setValue(c7494k);
            c7583n.f31310D.setValue(m13173a);
            c7583n.mo1540b();
            c5155q.m8536q(false);
            return c7583n;
        } finally {
            Trace.endSection();
        }
    }

    /* renamed from: h */
    public static void m13189h(String str) {
        throw new IllegalArgumentException(AbstractC5147m.m8444o("Unsupported type: ", str, ". ", AbstractC5147m.m8443n("If you wish to display this ", str, ", use androidx.compose.foundation.Image.")));
    }

    /* renamed from: i */
    public static final void m13190i(C10781h c10781h) {
        Object obj = c10781h.f45906b;
        if (obj instanceof C10780g) {
            throw new IllegalArgumentException("Unsupported type: ImageRequest.Builder. Did you forget to call ImageRequest.Builder.build()?");
        }
        if (obj instanceof C10532h) {
            m13189h("ImageBitmap");
            throw null;
        }
        if (obj instanceof C11428g) {
            m13189h("ImageVector");
            throw null;
        }
        if (obj instanceof AbstractC11205b) {
            m13189h("Painter");
            throw null;
        }
        if (c10781h.f45907c != null) {
            throw new IllegalArgumentException("request.target must be null.");
        }
    }
}
