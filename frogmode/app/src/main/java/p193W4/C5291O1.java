package p193W4;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;

/* renamed from: W4.O1 */
/* loaded from: classes3.dex */
public final class C5291O1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public String f21410q;

    /* renamed from: r */
    public String f21411r;

    /* renamed from: s */
    public int f21412s;

    /* renamed from: t */
    public final /* synthetic */ String f21413t;

    /* renamed from: u */
    public final /* synthetic */ C5274J f21414u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5042c f21415v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5122Z f21416w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5122Z f21417x;

    /* renamed from: y */
    public final /* synthetic */ InterfaceC5122Z f21418y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5291O1(String str, C5274J c5274j, InterfaceC5042c interfaceC5042c, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f21413t = str;
        this.f21414u = c5274j;
        this.f21415v = interfaceC5042c;
        this.f21416w = interfaceC5122Z;
        this.f21417x = interfaceC5122Z2;
        this.f21418y = interfaceC5122Z3;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5291O1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C5291O1(this.f21413t, this.f21414u, this.f21415v, this.f21416w, this.f21417x, this.f21418y, interfaceC2717d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0122 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x013d A[Catch: all -> 0x0022, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0022, blocks: (B:6:0x0016, B:24:0x0122, B:27:0x0135, B:31:0x013d), top: B:5:0x0016 }] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.Object] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        String str;
        C0900B c0900b;
        Object obj2;
        C5379n2 c5379n2;
        Object obj3;
        Object m8760g;
        String str2;
        String str3;
        C5379n2 c5379n22;
        C5274J c5274j = this.f21414u;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f21412s;
        C0900B c0900b2 = C0900B.f3255a;
        InterfaceC5042c interfaceC5042c = this.f21415v;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            str = this.f21413t;
            if (str == null) {
                return c0900b2;
            }
            try {
                try {
                    String m8807g = AbstractC5275J0.m8807g(str);
                    List m8797k = c5274j.m8797k();
                    List m8792f = c5274j.m8792f();
                    ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(m8792f, 10));
                    Iterator it = m8792f.iterator();
                    while (it.hasNext()) {
                        try {
                            arrayList.add(((C5399s2) it.next()).f21973a);
                        } catch (Exception e3) {
                            e = e3;
                            str3 = str;
                            c0900b = c0900b2;
                            if (e instanceof CancellationException) {
                            }
                        }
                    }
                    ArrayList m2317c1 = AbstractC1147p.m2317c1(m8797k, arrayList);
                    InterfaceC5122Z interfaceC5122Z = this.f21416w;
                    int i9 = AbstractC5343e2.f21676c;
                    ArrayList m2317c12 = AbstractC1147p.m2317c1(m2317c1, (List) interfaceC5122Z.getValue());
                    int size = m2317c12.size();
                    int i10 = 0;
                    while (true) {
                        if (i10 >= size) {
                            obj2 = null;
                            break;
                        }
                        obj2 = m2317c12.get(i10);
                        i10++;
                        C5379n2 c5379n23 = (C5379n2) obj2;
                        if (AbstractC5275J0.m8807g(c5379n23.f21845b).equals(m8807g) || AbstractC5275J0.m8807g(c5379n23.f21846c).equals(m8807g)) {
                            break;
                        }
                    }
                    c5379n2 = (C5379n2) obj2;
                    if (c5379n2 != null) {
                        c0900b = c0900b2;
                        obj3 = null;
                        str3 = str;
                        if (c5379n2 != null) {
                            try {
                                InterfaceC5122Z interfaceC5122Z2 = this.f21417x;
                                int i11 = AbstractC5343e2.f21676c;
                                interfaceC5122Z2.setValue(obj3);
                                this.f21418y.setValue(c5379n2);
                            } catch (Exception e8) {
                                e = e8;
                                if (e instanceof CancellationException) {
                                }
                            }
                        }
                        interfaceC5042c.mo350c(str3);
                        return c0900b;
                    }
                    C5257D0 c5257d0 = C5257D0.f21180a;
                    this.f21410q = str;
                    this.f21411r = m8807g;
                    this.f21412s = 1;
                    c0900b = c0900b2;
                    obj3 = null;
                    try {
                        m8760g = C5257D0.m8760g(c5257d0, 0, str, null, null, null, null, null, null, null, null, this, 1021);
                        if (m8760g == enumC2975a) {
                            return enumC2975a;
                        }
                        str2 = m8807g;
                    } catch (Exception e9) {
                        e = e9;
                        str3 = str;
                        if (e instanceof CancellationException) {
                            throw e;
                        }
                        interfaceC5042c.mo350c(str3);
                        return c0900b;
                    }
                } catch (Exception e10) {
                    e = e10;
                    c0900b = c0900b2;
                    str3 = str;
                    if (e instanceof CancellationException) {
                    }
                }
            } catch (Throwable th) {
                th = th;
                str3 = str;
                interfaceC5042c.mo350c(str3);
                throw th;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str4 = this.f21411r;
            str3 = this.f21410q;
            try {
                try {
                    AbstractC4759u.m7881Y(obj);
                    str = str3;
                    c0900b = c0900b2;
                    str2 = str4;
                    obj3 = null;
                    m8760g = obj;
                } catch (Throwable th2) {
                    th = th2;
                    interfaceC5042c.mo350c(str3);
                    throw th;
                }
            } catch (Exception e11) {
                e = e11;
                c0900b = c0900b2;
                if (e instanceof CancellationException) {
                }
            }
        }
        Iterator it2 = ((Iterable) m8760g).iterator();
        while (true) {
            if (!it2.hasNext()) {
                c5379n22 = obj3;
                break;
            }
            c5379n22 = it2.next();
            C5379n2 c5379n24 = (C5379n2) c5379n22;
            if (AbstractC5275J0.m8807g(c5379n24.f21845b).equals(str2) || AbstractC5275J0.m8807g(c5379n24.f21846c).equals(str2)) {
                break;
            }
        }
        c5379n2 = c5379n22;
        str3 = str;
        if (c5379n2 != null) {
        }
        interfaceC5042c.mo350c(str3);
        return c0900b;
    }
}
