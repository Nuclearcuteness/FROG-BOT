package p329l5;

import androidx.compose.foundation.layout.AbstractC6079e;
import com.google.android.gms.internal.cast.AbstractC6577C;
import p008B.AbstractC0254s;
import p017C.C0404d;
import p041E6.C0900B;
import p044F0.InterfaceC0997J;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p349o.AbstractC10303E;

/* renamed from: l5.l5 */
/* loaded from: classes3.dex */
public final class C9930l5 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ float f42428m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5040a f42429n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5040a f42430o;

    public C9930l5(float f8, InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2) {
        this.f42428m = f8;
        this.f42429n = interfaceC5040a;
        this.f42430o = interfaceC5040a2;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h((C0404d) obj, "$this$item");
        if ((intValue & 17) == 16 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            InterfaceC7738q m10212c = AbstractC6079e.m10212c(AbstractC6079e.m10225p(C7735n.f31624m, this.f42428m), 1.0f);
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31603q, false);
            int i8 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10212c);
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
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i8))) {
                AbstractC10303E.m16437A(i8, c5155q, i8, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            AbstractC6577C.m11721i(this.f42429n, this.f42430o, c5155q, 0);
            c5155q.m8536q(true);
        }
        return C0900B.f3255a;
    }
}
