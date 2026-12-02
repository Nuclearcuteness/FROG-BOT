package p193W4;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1147p;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5130d0;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;
import p349o.AbstractC10303E;

/* renamed from: W4.Q1 */
/* loaded from: classes3.dex */
public final class C5297Q1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f21435q;

    /* renamed from: r */
    public /* synthetic */ Object f21436r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f21437s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f21438t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f21439u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f21440v;

    /* renamed from: w */
    public final /* synthetic */ C5130d0 f21441w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5122Z f21442x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5297Q1(InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4, C5130d0 c5130d0, InterfaceC5122Z interfaceC5122Z5, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f21437s = interfaceC5122Z;
        this.f21438t = interfaceC5122Z2;
        this.f21439u = interfaceC5122Z3;
        this.f21440v = interfaceC5122Z4;
        this.f21441w = c5130d0;
        this.f21442x = interfaceC5122Z5;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5297Q1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C5297Q1 c5297q1 = new C5297Q1(this.f21437s, this.f21438t, this.f21439u, this.f21440v, this.f21441w, this.f21442x, interfaceC2717d);
        c5297q1.f21436r = obj;
        return c5297q1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x00c5, code lost:
    
        if (p266e7.AbstractC7049p.m12354c1((java.lang.String) r15.getValue()) == false) goto L35;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0113  */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C5130d0 c5130d0;
        InterfaceC5122Z interfaceC5122Z;
        InterfaceC5122Z interfaceC5122Z2;
        InterfaceC5122Z interfaceC5122Z3;
        Object m7903z;
        InterfaceC5122Z interfaceC5122Z4;
        Throwable m1988a;
        Object m8760g;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f21435q;
        InterfaceC5122Z interfaceC5122Z5 = this.f21442x;
        C0900B c0900b = C0900B.f3255a;
        C5130d0 c5130d02 = this.f21441w;
        InterfaceC5122Z interfaceC5122Z6 = this.f21440v;
        InterfaceC5122Z interfaceC5122Z7 = this.f21439u;
        InterfaceC5122Z interfaceC5122Z8 = this.f21438t;
        try {
        } catch (Throwable th) {
            th = th;
            c5130d0 = c5130d02;
            interfaceC5122Z = interfaceC5122Z6;
            interfaceC5122Z2 = interfaceC5122Z7;
            interfaceC5122Z3 = interfaceC5122Z8;
        }
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            int i9 = AbstractC5343e2.f21676c;
            if (((EnumC5375m2) this.f21437s.getValue()) == EnumC5375m2.f21811m) {
                interfaceC5122Z7.setValue(Boolean.valueOf(((List) interfaceC5122Z8.getValue()).isEmpty()));
                interfaceC5122Z6.setValue(null);
                C5257D0 c5257d0 = C5257D0.f21180a;
                try {
                    int m8389f = c5130d02.m8389f();
                    String str = (String) interfaceC5122Z5.getValue();
                    this.f21435q = 1;
                    interfaceC5122Z6 = null;
                    interfaceC5122Z8 = null;
                    String str2 = str;
                    interfaceC5122Z3 = interfaceC5122Z8;
                    c5130d0 = c5130d02;
                    interfaceC5122Z2 = interfaceC5122Z7;
                    interfaceC5122Z = interfaceC5122Z6;
                    try {
                        m8760g = C5257D0.m8760g(c5257d0, m8389f, null, str2, null, null, null, null, null, null, null, this, 1018);
                        c5130d02 = m8389f;
                        interfaceC5122Z7 = str2;
                        if (m8760g == enumC2975a) {
                            return enumC2975a;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        m7903z = AbstractC4759u.m7903z(th);
                        if (!(m7903z instanceof C0913l)) {
                        }
                        interfaceC5122Z4 = interfaceC5122Z3;
                        m1988a = C0914m.m1988a(m7903z);
                        if (m1988a != null) {
                        }
                        int i10 = AbstractC5343e2.f21676c;
                        interfaceC5122Z2.setValue(Boolean.FALSE);
                        return c0900b;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    interfaceC5122Z = interfaceC5122Z6;
                    interfaceC5122Z2 = interfaceC5122Z7;
                    interfaceC5122Z3 = interfaceC5122Z8;
                    c5130d0 = c5130d02;
                    m7903z = AbstractC4759u.m7903z(th);
                    if (!(m7903z instanceof C0913l)) {
                    }
                    interfaceC5122Z4 = interfaceC5122Z3;
                    m1988a = C0914m.m1988a(m7903z);
                    if (m1988a != null) {
                    }
                    int i102 = AbstractC5343e2.f21676c;
                    interfaceC5122Z2.setValue(Boolean.FALSE);
                    return c0900b;
                }
            }
            return c0900b;
        }
        if (i8 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC4759u.m7881Y(obj);
        m8760g = obj;
        c5130d0 = c5130d02;
        interfaceC5122Z = interfaceC5122Z6;
        interfaceC5122Z2 = interfaceC5122Z7;
        interfaceC5122Z3 = interfaceC5122Z8;
        c5130d02 = c5130d02;
        interfaceC5122Z7 = interfaceC5122Z7;
        m7903z = (List) m8760g;
        if (!(m7903z instanceof C0913l)) {
            List list = (List) m7903z;
            if (list.isEmpty()) {
                int i11 = AbstractC5343e2.f21676c;
            }
            int i12 = AbstractC5343e2.f21676c;
            if (c5130d0.m8389f() != 1) {
                ArrayList m2317c1 = AbstractC1147p.m2317c1((List) interfaceC5122Z3.getValue(), list);
                HashSet hashSet = new HashSet();
                ArrayList arrayList = new ArrayList();
                int size = m2317c1.size();
                int i13 = 0;
                while (i13 < size) {
                    Object obj2 = m2317c1.get(i13);
                    i13++;
                    if (AbstractC10303E.m16444H(((C5379n2) obj2).f21844a, hashSet)) {
                        arrayList.add(obj2);
                    }
                }
                list = arrayList;
            }
            interfaceC5122Z4 = interfaceC5122Z3;
            interfaceC5122Z4.setValue(list);
            m1988a = C0914m.m1988a(m7903z);
            if (m1988a != null) {
                if (m1988a instanceof CancellationException) {
                    throw m1988a;
                }
                int i14 = AbstractC5343e2.f21676c;
                if (((List) interfaceC5122Z4.getValue()).isEmpty()) {
                    String message = m1988a.getMessage();
                    if (message == null) {
                        message = "Catalog unavailable";
                    }
                    interfaceC5122Z.setValue(message);
                }
            }
            int i1022 = AbstractC5343e2.f21676c;
            interfaceC5122Z2.setValue(Boolean.FALSE);
            return c0900b;
        }
        interfaceC5122Z4 = interfaceC5122Z3;
        m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
        }
        int i10222 = AbstractC5343e2.f21676c;
        interfaceC5122Z2.setValue(Boolean.FALSE);
        return c0900b;
    }
}
