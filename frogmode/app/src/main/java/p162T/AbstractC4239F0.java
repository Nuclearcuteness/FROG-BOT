package p162T;

import android.graphics.PorterDuffColorFilter;
import android.os.Build;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.p231ui.draw.AbstractC6092a;
import p008B.AbstractC0254s;
import p017C.C0410j;
import p044F0.C1029i;
import p121O0.AbstractC3225m;
import p179V.AbstractC4831l;
import p186V6.InterfaceC5042c;
import p188W.C5112U;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p333m0.AbstractC10108l;
import p350o0.C10336f;
import p359p0.AbstractC10513V;
import p359p0.AbstractC10549y;
import p359p0.C10539o;
import p359p0.C10540p;
import p359p0.C10548x;
import p400u0.AbstractC11205b;
import p408v0.C11428g;

/* renamed from: T.F0 */
/* loaded from: classes.dex */
public abstract class AbstractC4239F0 {

    /* renamed from: a */
    public static final InterfaceC7738q f15933a = AbstractC6079e.m10221l(C7735n.f31624m, AbstractC4831l.f19310a);

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0085, code lost:
    
        if ((r23 & 8) != 0) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x013d, code lost:
    
        if (java.lang.Float.isInfinite(p350o0.C10336f.m16552b(r9)) != false) goto L91;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v20, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m7397a(AbstractC11205b abstractC11205b, String str, InterfaceC7738q interfaceC7738q, long j8, C5155q c5155q, int i8, int i9) {
        int i10;
        long j9;
        C10539o c10539o;
        ?? r42;
        InterfaceC7738q interfaceC7738q2;
        long j10;
        c5155q.m8509a0(-2142239481);
        if ((i8 & 6) == 0) {
            i10 = (c5155q.m8524i(abstractC11205b) ? 4 : 2) | i8;
        } else {
            i10 = i8;
        }
        if ((i8 & 48) == 0) {
            i10 |= c5155q.m8520g(str) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i10 |= c5155q.m8520g(interfaceC7738q) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            j9 = j8;
            i10 |= ((i9 & 8) == 0 && c5155q.m8518f(j9)) ? 2048 : 1024;
        } else {
            j9 = j8;
        }
        if ((i10 & 1171) == 1170 && c5155q.m8487E()) {
            c5155q.m8500S();
            j10 = j9;
        } else {
            c5155q.m8502U();
            int i11 = i8 & 1;
            InterfaceC7738q interfaceC7738q3 = C7735n.f31624m;
            if (i11 == 0 || c5155q.m8485C()) {
                if ((i9 & 8) != 0) {
                    j9 = ((C10548x) c5155q.m8530l(AbstractC4425t0.f17068a)).f44723a;
                    i10 &= -7169;
                }
                long j11 = j9;
                c5155q.m8537r();
                boolean z8 = (((i10 & 7168) ^ 3072) > 2048 && c5155q.m8518f(j11)) || (i10 & 3072) == 2048;
                Object m8497O = c5155q.m8497O();
                C5112U c5112u = C5145l.f20694a;
                if (z8 || m8497O == c5112u) {
                    if (C10548x.m17062d(j11, C10548x.f44721i)) {
                        c10539o = null;
                    } else {
                        c10539o = new C10539o(j11, 5, Build.VERSION.SDK_INT >= 29 ? C10540p.f44706a.m17056a(j11, 5) : new PorterDuffColorFilter(AbstractC10513V.m16884E(j11), AbstractC10513V.m16886G(5)));
                    }
                    m8497O = c10539o;
                    c5155q.m8525i0(m8497O);
                }
                AbstractC10549y abstractC10549y = (AbstractC10549y) m8497O;
                c5155q.m8506Y(-2144891392);
                if (str != null) {
                    boolean z9 = (i10 & 112) == 32;
                    Object m8497O2 = c5155q.m8497O();
                    if (z9 || m8497O2 == c5112u) {
                        m8497O2 = new C0410j(str, 1);
                        c5155q.m8525i0(m8497O2);
                    }
                    r42 = 0;
                    interfaceC7738q2 = AbstractC3225m.m5612a(interfaceC7738q3, false, (InterfaceC5042c) m8497O2);
                } else {
                    r42 = 0;
                    interfaceC7738q2 = interfaceC7738q3;
                }
                c5155q.m8536q(r42);
                if (!C10336f.m16551a(abstractC11205b.mo13178i(), 9205357640488583168L)) {
                    long mo13178i = abstractC11205b.mo13178i();
                    if (Float.isInfinite(C10336f.m16555e(mo13178i))) {
                    }
                    AbstractC0254s.m583a(AbstractC6092a.m10255d(interfaceC7738q.mo483j(interfaceC7738q3), abstractC11205b, null, C1029i.f3680b, 0.0f, abstractC10549y, 22).mo483j(interfaceC7738q2), c5155q, r42);
                    j10 = j11;
                }
                interfaceC7738q3 = f15933a;
                AbstractC0254s.m583a(AbstractC6092a.m10255d(interfaceC7738q.mo483j(interfaceC7738q3), abstractC11205b, null, C1029i.f3680b, 0.0f, abstractC10549y, 22).mo483j(interfaceC7738q2), c5155q, r42);
                j10 = j11;
            } else {
                c5155q.m8500S();
            }
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4234E0(abstractC11205b, str, interfaceC7738q, j10, i8, i9, 1);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0077, code lost:
    
        if ((r16 & 8) != 0) goto L49;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m7398b(C11428g c11428g, String str, InterfaceC7738q interfaceC7738q, long j8, C5155q c5155q, int i8, int i9) {
        int i10;
        long j9;
        InterfaceC7738q interfaceC7738q2;
        c5155q.m8509a0(-126890956);
        if ((i8 & 6) == 0) {
            i10 = (c5155q.m8520g(c11428g) ? 4 : 2) | i8;
        } else {
            i10 = i8;
        }
        if ((i8 & 48) == 0) {
            i10 |= c5155q.m8520g(str) ? 32 : 16;
        }
        int i11 = i9 & 4;
        if (i11 != 0) {
            i10 |= 384;
        } else if ((i8 & 384) == 0) {
            i10 |= c5155q.m8520g(interfaceC7738q) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            i10 |= ((i9 & 8) == 0 && c5155q.m8518f(j8)) ? 2048 : 1024;
        }
        if ((i10 & 1171) == 1170 && c5155q.m8487E()) {
            c5155q.m8500S();
            interfaceC7738q2 = interfaceC7738q;
            j9 = j8;
        } else {
            c5155q.m8502U();
            if ((i8 & 1) == 0 || c5155q.m8485C()) {
                if (i11 != 0) {
                    interfaceC7738q = C7735n.f31624m;
                }
                if ((i9 & 8) != 0) {
                    j8 = ((C10548x) c5155q.m8530l(AbstractC4425t0.f17068a)).f44723a;
                    i10 &= -7169;
                }
                InterfaceC7738q interfaceC7738q3 = interfaceC7738q;
                long j10 = j8;
                c5155q.m8537r();
                m7397a(AbstractC10108l.m16140s0(c11428g, c5155q), str, interfaceC7738q3, j10, c5155q, (i10 & 112) | 8 | (i10 & 896) | (i10 & 7168), 0);
                j9 = j10;
                interfaceC7738q2 = interfaceC7738q3;
            } else {
                c5155q.m8500S();
            }
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4234E0(c11428g, str, interfaceC7738q2, j9, i8, i9, 0);
        }
    }
}
