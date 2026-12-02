package p329l5;

import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import java.util.Locale;
import p041E6.C0900B;
import p070I0.AbstractC1652w0;
import p076I6.AbstractC1790a;
import p121O0.AbstractC3225m;
import p129P.AbstractC3487a;
import p129P.AbstractC3488b;
import p137Q0.C3615K;
import p137Q0.C3617M;
import p141Q4.C3697u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p194W5.AbstractC5427e;
import p244c1.C6450e;
import p244c1.InterfaceC6447b;
import p261e0.AbstractC6929b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p304j$.time.LocalTime;
import p304j$.time.format.DateTimeFormatter;
import p316k1.AbstractC8970b;
import p320k5.C9180U6;
import p442z0.AbstractC12295c;

/* renamed from: l5.F1 */
/* loaded from: classes3.dex */
public abstract class AbstractC9635F1 {

    /* renamed from: a */
    public static final DateTimeFormatter f40647a = DateTimeFormatter.ofPattern("HH:mm", Locale.ROOT);

    /* renamed from: a */
    public static final void m15901a(int i8, int i9, C7735n c7735n, C5155q c5155q, final int i10) {
        int i11;
        final C7735n c7735n2;
        final int i12;
        final int i13;
        c5155q.m8509a0(1311320268);
        if ((i10 & 6) == 0) {
            i11 = (c5155q.m8516e(i8) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c5155q.m8516e(i9) ? 32 : 16;
        }
        if (((i11 | 384) & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
            c7735n2 = c7735n;
            i12 = i8;
            i13 = i9;
        } else {
            c7735n2 = C7735n.f31624m;
            C9180U6 c9180u6 = (C9180U6) c5155q.m8530l(AbstractC9778V1.f41423a);
            String format = LocalTime.now().format(f40647a);
            c5155q.m8506Y(1849434622);
            Object m8497O = c5155q.m8497O();
            if (m8497O == C5145l.f20694a) {
                m8497O = new C9626E1(2, null);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            String m8427F = AbstractC5147m.m8427F("SYS ", (String) AbstractC5157r.m8566U((InterfaceC5044e) m8497O, c5155q, format).getValue());
            C3617M m6723a = C3617M.m6723a(AbstractC9820Z7.f41710i, 0L, AbstractC3488b.m6368I(10), null, null, AbstractC3488b.m6368I(1), null, null, 0, 0L, null, 16777085);
            C3615K m8899L = AbstractC5427e.m8899L(c5155q);
            InterfaceC6447b interfaceC6447b = (InterfaceC6447b) c5155q.m8530l(AbstractC1652w0.f5726f);
            float f8 = 20;
            InterfaceC7738q m10201l = AbstractC6075a.m10201l(AbstractC6079e.m10214e(c7735n2, 1.0f), f8, 10, f8, 0.0f, 8);
            C9617D1 c9617d1 = new C9617D1(interfaceC6447b, m8899L, m8427F, m6723a, i8, i9, c9180u6);
            i12 = i8;
            i13 = i9;
            AbstractC12295c.m19524a(m10201l, null, false, AbstractC6929b.m12224b(-828403274, c9617d1, c5155q), c5155q, 3072, 6);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new InterfaceC5044e() { // from class: l5.A1
                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int m8587h0 = AbstractC5157r.m8587h0(i10 | 1);
                    int i14 = i13;
                    C7735n c7735n3 = c7735n2;
                    AbstractC9635F1.m15901a(i12, i14, c7735n3, (C5155q) obj, m8587h0);
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: b */
    public static final void m15902b(final int i8, final int i9, final float f8, C5155q c5155q, final int i10) {
        c5155q.m8509a0(1579347232);
        int i11 = (c5155q.m8516e(i8) ? 4 : 2) | i10 | (c5155q.m8516e(i9) ? 32 : 16) | (c5155q.m8514d(f8) ? 256 : 128);
        if ((i11 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            if (i9 <= 0 || Float.compare(f8, 0) <= 0) {
                C5154p0 m8541v = c5155q.m8541v();
                if (m8541v != null) {
                    final int i12 = 0;
                    m8541v.f20721d = new InterfaceC5044e(i8, i9, f8, i10, i12) { // from class: l5.B1

                        /* renamed from: m */
                        public final /* synthetic */ int f40457m;

                        /* renamed from: n */
                        public final /* synthetic */ int f40458n;

                        /* renamed from: o */
                        public final /* synthetic */ int f40459o;

                        /* renamed from: p */
                        public final /* synthetic */ float f40460p;

                        {
                            this.f40457m = i12;
                        }

                        @Override // p186V6.InterfaceC5044e
                        /* renamed from: i */
                        public final Object mo3i(Object obj, Object obj2) {
                            int i13 = this.f40457m;
                            C5155q c5155q2 = (C5155q) obj;
                            ((Integer) obj2).getClass();
                            switch (i13) {
                                case 0:
                                    int m8587h0 = AbstractC5157r.m8587h0(1);
                                    AbstractC9635F1.m15902b(this.f40458n, this.f40459o, this.f40460p, c5155q2, m8587h0);
                                    break;
                                default:
                                    int m8587h02 = AbstractC5157r.m8587h0(1);
                                    AbstractC9635F1.m15902b(this.f40458n, this.f40459o, this.f40460p, c5155q2, m8587h02);
                                    break;
                            }
                            return C0900B.f3255a;
                        }
                    };
                    return;
                }
                return;
            }
            C9180U6 c9180u6 = (C9180U6) c5155q.m8530l(AbstractC9778V1.f41423a);
            int m6301E = AbstractC3487a.m6301E(i8, 0, i9 - 1);
            float f9 = (i9 * 2) - 1;
            float f10 = ((C6450e) AbstractC1790a.m3865S(new C6450e(6), new C6450e(f8 / f9))).f25985m;
            InterfaceC7738q m10216g = AbstractC6079e.m10216g(AbstractC6079e.m10225p(C7735n.f31624m, f9 * f10), f10);
            c5155q.m8506Y(-1633490746);
            int i13 = i11 & 112;
            boolean m8516e = c5155q.m8516e(m6301E) | (i13 == 32);
            Object m8497O = c5155q.m8497O();
            Object obj = C5145l.f20694a;
            if (m8516e || m8497O == obj) {
                m8497O = new C9608C1(m6301E, i9, 0);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            InterfaceC7738q m5612a = AbstractC3225m.m5612a(m10216g, false, (InterfaceC5042c) m8497O);
            c5155q.m8506Y(-1746271574);
            boolean m8516e2 = c5155q.m8516e(m6301E) | (i13 == 32) | c5155q.m8520g(c9180u6);
            Object m8497O2 = c5155q.m8497O();
            if (m8516e2 || m8497O2 == obj) {
                m8497O2 = new C3697u(i9, m6301E, c9180u6);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            AbstractC8970b.m15016a(0, (InterfaceC5042c) m8497O2, c5155q, m5612a);
        }
        C5154p0 m8541v2 = c5155q.m8541v();
        if (m8541v2 != null) {
            final int i14 = 1;
            m8541v2.f20721d = new InterfaceC5044e(i8, i9, f8, i10, i14) { // from class: l5.B1

                /* renamed from: m */
                public final /* synthetic */ int f40457m;

                /* renamed from: n */
                public final /* synthetic */ int f40458n;

                /* renamed from: o */
                public final /* synthetic */ int f40459o;

                /* renamed from: p */
                public final /* synthetic */ float f40460p;

                {
                    this.f40457m = i14;
                }

                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj2, Object obj22) {
                    int i132 = this.f40457m;
                    C5155q c5155q2 = (C5155q) obj2;
                    ((Integer) obj22).getClass();
                    switch (i132) {
                        case 0:
                            int m8587h0 = AbstractC5157r.m8587h0(1);
                            AbstractC9635F1.m15902b(this.f40458n, this.f40459o, this.f40460p, c5155q2, m8587h0);
                            break;
                        default:
                            int m8587h02 = AbstractC5157r.m8587h0(1);
                            AbstractC9635F1.m15902b(this.f40458n, this.f40459o, this.f40460p, c5155q2, m8587h02);
                            break;
                    }
                    return C0900B.f3255a;
                }
            };
        }
    }
}
