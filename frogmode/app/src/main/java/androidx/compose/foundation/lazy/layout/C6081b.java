package androidx.compose.foundation.lazy.layout;

import android.view.View;
import androidx.compose.p231ui.platform.AndroidCompositionLocals_androidKt;
import p004A3.C0126S;
import p004A3.C0149w;
import p035E.AbstractC0678e0;
import p035E.AbstractC0708t0;
import p035E.C0656M;
import p035E.C0661S;
import p035E.C0676d0;
import p035E.RunnableC0671b;
import p041E6.C0900B;
import p044F0.AbstractC1022e0;
import p044F0.C1028h0;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5157r;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5445l;
import p247c4.C6505n;
import p268f0.InterfaceC7061c;
import p295i0.InterfaceC7738q;

/* renamed from: androidx.compose.foundation.lazy.layout.b */
/* loaded from: classes.dex */
public final class C6081b extends AbstractC5445l implements InterfaceC5045f {

    /* renamed from: n */
    public final /* synthetic */ C0676d0 f24434n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC7738q f24435o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5044e f24436p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5122Z f24437q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6081b(C0676d0 c0676d0, InterfaceC7738q interfaceC7738q, InterfaceC5044e interfaceC5044e, InterfaceC5122Z interfaceC5122Z) {
        super(3);
        this.f24434n = c0676d0;
        this.f24435o = interfaceC7738q;
        this.f24436p = interfaceC5044e;
        this.f24437q = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        InterfaceC7738q mo483j;
        InterfaceC7061c interfaceC7061c = (InterfaceC7061c) obj;
        C5155q c5155q = (C5155q) obj2;
        ((Number) obj3).intValue();
        Object m8497O = c5155q.m8497O();
        Object obj4 = C5145l.f20694a;
        if (m8497O == obj4) {
            m8497O = new C0656M(interfaceC7061c, new C0126S(2, this.f24437q));
            c5155q.m8525i0(m8497O);
        }
        C0656M c0656m = (C0656M) m8497O;
        Object m8497O2 = c5155q.m8497O();
        if (m8497O2 == obj4) {
            m8497O2 = new C1028h0(new C6505n(c0656m));
            c5155q.m8525i0(m8497O2);
        }
        C1028h0 c1028h0 = (C1028h0) m8497O2;
        C0676d0 c0676d0 = this.f24434n;
        if (c0676d0 != null) {
            c5155q.m8506Y(205264983);
            c5155q.m8506Y(6622915);
            Object obj5 = AbstractC0708t0.f2490a;
            if (obj5 != null) {
                c5155q.m8506Y(1213893039);
                c5155q.m8536q(false);
            } else {
                c5155q.m8506Y(1213931944);
                View view = (View) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24552f);
                boolean m8520g = c5155q.m8520g(view);
                Object m8497O3 = c5155q.m8497O();
                if (m8520g || m8497O3 == obj4) {
                    m8497O3 = new RunnableC0671b(view);
                    c5155q.m8525i0(m8497O3);
                }
                obj5 = (RunnableC0671b) m8497O3;
                c5155q.m8536q(false);
            }
            Object obj6 = obj5;
            c5155q.m8536q(false);
            Object[] objArr = {c0676d0, c0656m, c1028h0, obj6};
            boolean m8520g2 = c5155q.m8520g(c0676d0) | c5155q.m8524i(c0656m) | c5155q.m8524i(c1028h0) | c5155q.m8524i(obj6);
            Object m8497O4 = c5155q.m8497O();
            if (m8520g2 || m8497O4 == obj4) {
                Object c0661s = new C0661S(c0676d0, c0656m, c1028h0, obj6, 0);
                c5155q.m8525i0(c0661s);
                m8497O4 = c0661s;
            }
            AbstractC5157r.m8582f(objArr, (InterfaceC5042c) m8497O4, c5155q);
            c5155q.m8536q(false);
        } else {
            c5155q.m8506Y(205858881);
            c5155q.m8536q(false);
        }
        int i8 = AbstractC0678e0.f2390b;
        InterfaceC7738q interfaceC7738q = this.f24435o;
        if (c0676d0 != null && (mo483j = interfaceC7738q.mo483j(new TraversablePrefetchStateModifierElement(c0676d0))) != null) {
            interfaceC7738q = mo483j;
        }
        boolean m8520g3 = c5155q.m8520g(c0656m);
        Object obj7 = this.f24436p;
        boolean m8520g4 = m8520g3 | c5155q.m8520g(obj7);
        Object m8497O5 = c5155q.m8497O();
        if (m8520g4 || m8497O5 == obj4) {
            m8497O5 = new C0149w(c0656m, 5, obj7);
            c5155q.m8525i0(m8497O5);
        }
        AbstractC1022e0.m2124b(c1028h0, interfaceC7738q, (InterfaceC5044e) m8497O5, c5155q, 8);
        return C0900B.f3255a;
    }
}
