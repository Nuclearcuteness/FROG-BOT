package p162T;

import androidx.compose.foundation.layout.AbstractC6075a;
import com.frogmode.skeleton.R;
import java.util.WeakHashMap;
import p008B.C0194G0;
import p008B.C0222c;
import p008B.C0241l0;
import p026D.C0505m;
import p058G5.AbstractC1302e;
import p069I.AbstractC1517a;
import p121O0.AbstractC3225m;
import p179V.AbstractC4840u;
import p186V6.InterfaceC5042c;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p261e0.AbstractC6929b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;

/* renamed from: T.C */
/* loaded from: classes3.dex */
public final class C4223C {

    /* renamed from: a */
    public static final C4223C f15816a = new C4223C();

    /* renamed from: b */
    public static final float f15817b;

    static {
        float f8 = AbstractC4840u.f19398a;
        float f9 = AbstractC4840u.f19400c;
        f15817b = 640;
    }

    /* renamed from: b */
    public static C0241l0 m7380b(C5155q c5155q) {
        WeakHashMap weakHashMap = C0194G0.f664w;
        return new C0241l0(C0222c.m557f(c5155q).f675k, 32);
    }

    /* renamed from: a */
    public final void m7381a(C7735n c7735n, float f8, float f9, AbstractC1517a abstractC1517a, long j8, C5155q c5155q, int i8) {
        C7735n c7735n2;
        float f10;
        float f11;
        AbstractC1517a abstractC1517a2;
        long m7493d;
        AbstractC1517a abstractC1517a3;
        long j9;
        C7735n c7735n3;
        float f12;
        float f13;
        c5155q.m8509a0(-1364277227);
        if (((i8 | 9654) & 9363) == 9362 && c5155q.m8487E()) {
            c5155q.m8500S();
            c7735n3 = c7735n;
            f12 = f8;
            f13 = f9;
            abstractC1517a3 = abstractC1517a;
            j9 = j8;
        } else {
            c5155q.m8502U();
            if ((i8 & 1) == 0 || c5155q.m8485C()) {
                C7735n c7735n4 = C7735n.f31624m;
                float f14 = AbstractC4840u.f19399b;
                float f15 = AbstractC4840u.f19398a;
                c7735n2 = c7735n4;
                f10 = f14;
                f11 = f15;
                abstractC1517a2 = ((C4442w2) c5155q.m8530l(AbstractC4447x2.f17182a)).f17158e;
                m7493d = AbstractC4380k0.m7493d(19, c5155q);
            } else {
                c5155q.m8500S();
                c7735n2 = c7735n;
                f10 = f8;
                f11 = f9;
                abstractC1517a2 = abstractC1517a;
                m7493d = j8;
            }
            c5155q.m8537r();
            String m2700H = AbstractC1302e.m2700H(R.string.m3c_bottom_sheet_drag_handle_description, c5155q);
            InterfaceC7738q m10199j = AbstractC6075a.m10199j(c7735n2, 0.0f, AbstractC4216A2.f15801a, 1);
            boolean m8520g = c5155q.m8520g(m2700H);
            Object m8497O = c5155q.m8497O();
            if (m8520g || m8497O == C5145l.f20694a) {
                m8497O = new C0505m(m2700H, 3);
                c5155q.m8525i0(m8497O);
            }
            AbstractC4358f3.m7462a(AbstractC3225m.m5612a(m10199j, false, (InterfaceC5042c) m8497O), abstractC1517a2, m7493d, 0L, 0.0f, 0.0f, null, AbstractC6929b.m12224b(-1039573072, new C4213A(f10, f11), c5155q), c5155q, 12582912, 120);
            abstractC1517a3 = abstractC1517a2;
            j9 = m7493d;
            c7735n3 = c7735n2;
            f12 = f10;
            f13 = f11;
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4218B(this, c7735n3, f12, f13, abstractC1517a3, j9, i8);
        }
    }
}
