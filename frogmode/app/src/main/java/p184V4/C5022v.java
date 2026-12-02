package p184V4;

import androidx.compose.p231ui.input.pointer.SuspendPointerInputElement;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import p008B.InterfaceC0262w;
import p009B0.AbstractC0276G;
import p009B0.C0293j;
import p041E6.C0900B;
import p070I0.AbstractC1652w0;
import p091K4.C2377c;
import p121O0.AbstractC3225m;
import p133P4.C3531v;
import p133P4.InterfaceC3532w;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5157r;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p244c1.InterfaceC6447b;
import p257d5.AbstractC6858D;
import p295i0.InterfaceC7738q;
import p425x0.InterfaceC11884a;

/* renamed from: V4.v */
/* loaded from: classes3.dex */
public final class C5022v implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f20368m = 1;

    /* renamed from: n */
    public final /* synthetic */ float f20369n;

    /* renamed from: o */
    public final /* synthetic */ Object f20370o;

    /* renamed from: p */
    public final /* synthetic */ Collection f20371p;

    /* renamed from: q */
    public final /* synthetic */ Object f20372q;

    /* renamed from: r */
    public final /* synthetic */ Object f20373r;

    /* renamed from: s */
    public final /* synthetic */ Object f20374s;

    public C5022v(InterfaceC3532w interfaceC3532w, Set set, InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2, float f8, String str) {
        this.f20370o = interfaceC3532w;
        this.f20371p = set;
        this.f20372q = interfaceC5042c;
        this.f20373r = interfaceC5042c2;
        this.f20369n = f8;
        this.f20374s = str;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        Object[] objArr;
        int i8;
        Object obj4 = this.f20373r;
        Collection collection = this.f20371p;
        Object obj5 = this.f20370o;
        Object obj6 = this.f20372q;
        switch (this.f20368m) {
            case 0:
                InterfaceC7738q interfaceC7738q = (InterfaceC7738q) obj;
                C5155q c5155q = (C5155q) obj2;
                ((Number) obj3).intValue();
                AbstractC5444k.m9028h(interfaceC7738q, "$this$composed");
                c5155q.m8506Y(-174957554);
                InterfaceC11884a interfaceC11884a = (InterfaceC11884a) c5155q.m8530l(AbstractC1652w0.f5730j);
                Object obj7 = (C4977g) obj5;
                InterfaceC5122Z m8571Z = AbstractC5157r.m8571Z(obj7, c5155q);
                InterfaceC6447b interfaceC6447b = (InterfaceC6447b) c5155q.m8530l(AbstractC1652w0.f5726f);
                ArrayList arrayList = (ArrayList) collection;
                EnumC5007q enumC5007q = (EnumC5007q) obj6;
                int indexOf = arrayList.indexOf(enumC5007q);
                C4902B c4902b = (C4902B) obj4;
                Object obj8 = this.f20374s;
                Object[] objArr2 = {c4902b, enumC5007q, obj8};
                c5155q.m8506Y(-1224400529);
                boolean m8514d = c5155q.m8514d(this.f20369n) | c5155q.m8524i(interfaceC11884a) | c5155q.m8520g(c4902b) | c5155q.m8516e(enumC5007q.ordinal()) | c5155q.m8524i(obj8) | c5155q.m8520g(m8571Z) | c5155q.m8520g(interfaceC6447b);
                Object m8497O = c5155q.m8497O();
                Object obj9 = C5145l.f20694a;
                if (m8514d || m8497O == obj9) {
                    objArr = objArr2;
                    i8 = -1224400529;
                    Object c5019u = new C5019u(interfaceC11884a, c4902b, (EnumC5007q) obj6, obj8, interfaceC6447b, m8571Z, this.f20369n, null);
                    c5155q.m8525i0(c5019u);
                    m8497O = c5019u;
                } else {
                    objArr = objArr2;
                    i8 = -1224400529;
                }
                c5155q.m8536q(false);
                C0293j c0293j = AbstractC0276G.f900a;
                InterfaceC7738q mo483j = interfaceC7738q.mo483j(new SuspendPointerInputElement(null, null, objArr, (InterfaceC5044e) m8497O, 3));
                c5155q.m8506Y(i8);
                boolean m8524i = c5155q.m8524i(arrayList) | c5155q.m8516e(indexOf) | c5155q.m8516e(enumC5007q.ordinal()) | c5155q.m8524i(obj7);
                Object m8497O2 = c5155q.m8497O();
                if (m8524i || m8497O2 == obj9) {
                    Object c2377c = new C2377c(arrayList, indexOf, enumC5007q, obj7, 4);
                    c5155q.m8525i0(c2377c);
                    m8497O2 = c2377c;
                }
                c5155q.m8536q(false);
                InterfaceC7738q m5612a = AbstractC3225m.m5612a(mo483j, false, (InterfaceC5042c) m8497O2);
                c5155q.m8536q(false);
                return m5612a;
            default:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0262w) obj, "$this$PullRefreshContainer");
                if ((intValue & 17) == 16 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    AbstractC6858D.m12173f((List) ((C3531v) ((InterfaceC3532w) obj5)).f12820a, (Set) collection, (InterfaceC5042c) obj6, (InterfaceC5042c) obj4, this.f20369n, (String) this.f20374s, c5155q2, 0);
                }
                return C0900B.f3255a;
        }
    }

    public C5022v(C4977g c4977g, ArrayList arrayList, EnumC5007q enumC5007q, C4902B c4902b, Object obj, float f8) {
        this.f20370o = c4977g;
        this.f20371p = arrayList;
        this.f20372q = enumC5007q;
        this.f20373r = c4902b;
        this.f20374s = obj;
        this.f20369n = f8;
    }
}
