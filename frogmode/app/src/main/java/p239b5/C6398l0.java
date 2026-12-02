package p239b5;

import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.FillElement;
import java.util.List;
import java.util.Locale;
import p008B.AbstractC0254s;
import p041E6.C0900B;
import p044F0.InterfaceC0997J;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p129P.AbstractC3488b;
import p162T.AbstractC4237E3;
import p180V0.C4871t;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.InterfaceC7738q;
import p349o.AbstractC10303E;
import p359p0.AbstractC10513V;
import p359p0.C10548x;

/* renamed from: b5.l0 */
/* loaded from: classes3.dex */
public final class C6398l0 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f25830m;

    /* renamed from: n */
    public final /* synthetic */ String f25831n;

    /* renamed from: o */
    public final /* synthetic */ float f25832o;

    public C6398l0(int i8, String str, float f8) {
        this.f25830m = i8;
        this.f25831n = str;
        this.f25832o = f8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        String str;
        C5155q c5155q = (C5155q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            FillElement fillElement = AbstractC6079e.f24408c;
            List list = AbstractC6426z0.f25929a;
            int size = list.size();
            int i8 = this.f25830m % size;
            InterfaceC7738q m10176b = AbstractC6065a.m10176b(fillElement, ((C10548x) list.get(i8 + (size & (((i8 ^ size) & ((-i8) | i8)) >> 31)))).f44723a, AbstractC10513V.f44630a);
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31603q, false);
            int i9 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10176b);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m587e);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i9))) {
                AbstractC10303E.m16437A(i9, c5155q, i9, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            String obj3 = AbstractC7049p.m12333E1(this.f25831n).toString();
            AbstractC5444k.m9028h(obj3, "<this>");
            Character valueOf = obj3.length() == 0 ? null : Character.valueOf(obj3.charAt(0));
            if (valueOf != null) {
                String valueOf2 = String.valueOf(valueOf.charValue());
                AbstractC5444k.m9026f(valueOf2, "null cannot be cast to non-null type java.lang.String");
                str = valueOf2.toUpperCase(Locale.ROOT);
                AbstractC5444k.m9027g(str, "toUpperCase(...)");
            } else {
                str = "?";
            }
            AbstractC4237E3.m7395b(str, null, C10548x.f44717e, AbstractC3488b.m6380U(this.f25832o * 0.42f, 4294967296L), C4871t.f19476w, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q, 196992, 0, 131026);
            c5155q.m8536q(true);
        }
        return C0900B.f3255a;
    }
}
