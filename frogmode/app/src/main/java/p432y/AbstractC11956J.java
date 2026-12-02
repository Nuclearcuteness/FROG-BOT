package p432y;

import com.google.android.gms.internal.cast.AbstractC6581D;
import p008B.C0236j;
import p009B0.AbstractC0277H;
import p009B0.C0281L;
import p009B0.C0283N;
import p009B0.C0293j;
import p009B0.C0295l;
import p009B0.C0304u;
import p009B0.C0305v;
import p009B0.EnumC0294k;
import p038E3.C0767b;
import p041E6.C0900B;
import p044F0.C1043t;
import p070I0.InterfaceC1614j1;
import p102L6.EnumC2975a;
import p111M6.AbstractC3095a;
import p111M6.AbstractC3097c;
import p111M6.AbstractC3103i;
import p112N.C3122T;
import p150R4.C3797K2;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p195W6.C5456w;
import p195W6.C5457x;
import p350o0.C10333c;

/* renamed from: y.J */
/* loaded from: classes3.dex */
public abstract class AbstractC11956J {

    /* renamed from: a */
    public static final float f50512a = ((float) 0.125d) / 18;

    /* JADX WARN: Code restructure failed: missing block: B:44:0x00b7, code lost:
    
        if (p009B0.AbstractC0277H.m608m(r11) != false) goto L47;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x005d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0084 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x005e -> B:10:0x0063). Please report as a decompilation issue!!! */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m19181a(C0281L c0281l, long j8, AbstractC3097c abstractC3097c) {
        C12046w c12046w;
        int i8;
        C0281L c0281l2;
        C5456w c5456w;
        Object m614a;
        Object obj;
        Object obj2;
        if (abstractC3097c instanceof C12046w) {
            c12046w = (C12046w) abstractC3097c;
            int i9 = c12046w.f50817s;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c12046w.f50817s = i9 - Integer.MIN_VALUE;
                Object obj3 = c12046w.f50816r;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c12046w.f50817s;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj3);
                    c0281l2 = c0281l;
                    if (!m19189i(c0281l2.f916q.f923E, j8)) {
                        C5456w c5456w2 = new C5456w();
                        c5456w2.f22112m = j8;
                        c5456w = c5456w2;
                        c12046w.f50814p = c0281l2;
                        c12046w.f50815q = c5456w;
                        c12046w.f50817s = 1;
                        m614a = c0281l2.m614a(EnumC0294k.f958n, c12046w);
                        if (m614a != enumC2975a) {
                        }
                    }
                    return null;
                }
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c5456w = c12046w.f50815q;
                C0281L c0281l3 = c12046w.f50814p;
                AbstractC4759u.m7881Y(obj3);
                C0293j c0293j = (C0293j) obj3;
                ?? r52 = c0293j.f953a;
                int size = r52.size();
                int i10 = 0;
                int i11 = 0;
                while (true) {
                    if (i11 < size) {
                        obj = null;
                        break;
                    }
                    obj = r52.get(i11);
                    if (C0304u.m692a(((C0305v) obj).f973a, c5456w.f22112m)) {
                        break;
                    }
                    i11++;
                }
                C0305v c0305v = (C0305v) obj;
                if (c0305v == null) {
                    if (AbstractC0277H.m599d(c0305v)) {
                        ?? r22 = c0293j.f953a;
                        int size2 = r22.size();
                        while (true) {
                            if (i10 >= size2) {
                                obj2 = null;
                                break;
                            }
                            obj2 = r22.get(i10);
                            if (((C0305v) obj2).f976d) {
                                break;
                            }
                            i10++;
                        }
                        C0305v c0305v2 = (C0305v) obj2;
                        if (c0305v2 != null) {
                            c5456w.f22112m = c0305v2.f973a;
                            c0281l2 = c0281l3;
                            c12046w.f50814p = c0281l2;
                            c12046w.f50815q = c5456w;
                            c12046w.f50817s = 1;
                            m614a = c0281l2.m614a(EnumC0294k.f958n, c12046w);
                            if (m614a != enumC2975a) {
                                return enumC2975a;
                            }
                            C0281L c0281l4 = c0281l2;
                            obj3 = m614a;
                            c0281l3 = c0281l4;
                        }
                    }
                    C0293j c0293j2 = (C0293j) obj3;
                    ?? r522 = c0293j2.f953a;
                    int size3 = r522.size();
                    int i102 = 0;
                    int i112 = 0;
                    while (true) {
                        if (i112 < size3) {
                        }
                        i112++;
                    }
                    C0305v c0305v3 = (C0305v) obj;
                    if (c0305v3 == null) {
                        c0305v3 = null;
                    }
                }
                if (c0305v3 == null || c0305v3.m706m()) {
                    return null;
                }
                return c0305v3;
            }
        }
        c12046w = new C12046w(abstractC3097c);
        Object obj32 = c12046w.f50816r;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c12046w.f50817s;
        if (i8 != 0) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x00a6, code lost:
    
        if (r2 == r4) goto L62;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v11, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x0142 -> B:11:0x0146). Please report as a decompilation issue!!! */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m19182b(C0281L c0281l, long j8, int i8, C0236j c0236j, AbstractC3095a abstractC3095a) {
        C12048x c12048x;
        int i9;
        C0281L c0281l2;
        float mo2833d;
        C5456w c5456w;
        C0767b c0767b;
        InterfaceC5044e interfaceC5044e;
        C0305v c0305v;
        C5456w c5456w2;
        C0281L c0281l3;
        C0767b c0767b2;
        C0305v c0305v2;
        Object obj;
        if (abstractC3095a instanceof C12048x) {
            c12048x = (C12048x) abstractC3095a;
            int i10 = c12048x.f50827w;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c12048x.f50827w = i10 - Integer.MIN_VALUE;
                Object obj2 = c12048x.f50826v;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i9 = c12048x.f50827w;
                int i11 = 1;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj2);
                    EnumC11999d0 enumC11999d0 = EnumC11999d0.f50657n;
                    c0281l2 = c0281l;
                    if (!m19189i(c0281l2.f916q.f923E, j8)) {
                        InterfaceC1614j1 m618e = c0281l2.m618e();
                        mo2833d = i8 == 2 ? m618e.mo2833d() * f50512a : m618e.mo2833d();
                        c5456w = new C5456w();
                        c5456w.f22112m = j8;
                        c0767b = new C0767b(enumC11999d0);
                        interfaceC5044e = c0236j;
                        c12048x.f50820p = interfaceC5044e;
                        c12048x.f50821q = c0281l2;
                        c12048x.f50822r = c5456w;
                        c12048x.f50823s = c0767b;
                        c12048x.f50824t = null;
                        c12048x.f50825u = mo2833d;
                        c12048x.f50827w = i11;
                        obj2 = c0281l2.m614a(EnumC0294k.f958n, c12048x);
                    }
                    return null;
                }
                if (i9 != 1) {
                    if (i9 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    float f8 = c12048x.f50825u;
                    c0305v2 = c12048x.f50824t;
                    c0767b2 = c12048x.f50823s;
                    C5456w c5456w3 = c12048x.f50822r;
                    c0281l3 = c12048x.f50821q;
                    InterfaceC5044e interfaceC5044e2 = c12048x.f50820p;
                    AbstractC4759u.m7881Y(obj2);
                    c5456w2 = c5456w3;
                    mo2833d = f8;
                    interfaceC5044e = interfaceC5044e2;
                    if (!c0305v2.m706m()) {
                        c0767b = c0767b2;
                        c0281l2 = c0281l3;
                        i11 = 1;
                        c5456w = c5456w2;
                        c12048x.f50820p = interfaceC5044e;
                        c12048x.f50821q = c0281l2;
                        c12048x.f50822r = c5456w;
                        c12048x.f50823s = c0767b;
                        c12048x.f50824t = null;
                        c12048x.f50825u = mo2833d;
                        c12048x.f50827w = i11;
                        obj2 = c0281l2.m614a(EnumC0294k.f958n, c12048x);
                    }
                    return null;
                }
                float f9 = c12048x.f50825u;
                c0767b = c12048x.f50823s;
                C5456w c5456w4 = c12048x.f50822r;
                C0281L c0281l4 = c12048x.f50821q;
                InterfaceC5044e interfaceC5044e3 = c12048x.f50820p;
                AbstractC4759u.m7881Y(obj2);
                mo2833d = f9;
                interfaceC5044e = interfaceC5044e3;
                c5456w = c5456w4;
                c0281l2 = c0281l4;
                C0293j c0293j = (C0293j) obj2;
                ?? r11 = c0293j.f953a;
                int size = r11.size();
                int i12 = 0;
                while (true) {
                    if (i12 >= size) {
                        c0305v = 0;
                        break;
                    }
                    c0305v = r11.get(i12);
                    int i13 = i12;
                    if (C0304u.m692a(((C0305v) c0305v).f973a, c5456w.f22112m)) {
                        break;
                    }
                    i12 = i13 + 1;
                }
                C0305v c0305v3 = c0305v;
                if (c0305v3 != null && !c0305v3.m706m()) {
                    if (AbstractC0277H.m599d(c0305v3)) {
                        ?? r22 = c0293j.f953a;
                        int size2 = r22.size();
                        int i14 = 0;
                        while (true) {
                            if (i14 >= size2) {
                                obj = null;
                                break;
                            }
                            obj = r22.get(i14);
                            if (((C0305v) obj).f976d) {
                                break;
                            }
                            i14++;
                        }
                        C0305v c0305v4 = (C0305v) obj;
                        if (c0305v4 != null) {
                            c5456w.f22112m = c0305v4.f973a;
                            i11 = 1;
                        }
                    } else {
                        C10333c m1743Q = c0767b.m1743Q(c0305v3, mo2833d);
                        if (m1743Q == null) {
                            EnumC0294k enumC0294k = EnumC0294k.f959o;
                            c12048x.f50820p = interfaceC5044e;
                            c12048x.f50821q = c0281l2;
                            c12048x.f50822r = c5456w;
                            c12048x.f50823s = c0767b;
                            c12048x.f50824t = c0305v3;
                            c12048x.f50825u = mo2833d;
                            c12048x.f50827w = 2;
                            if (c0281l2.m614a(enumC0294k, c12048x) != enumC2975a) {
                                c5456w2 = c5456w;
                                c0281l3 = c0281l2;
                                c0767b2 = c0767b;
                                c0305v2 = c0305v3;
                                if (!c0305v2.m706m()) {
                                }
                            }
                            return enumC2975a;
                        }
                        interfaceC5044e.mo3i(c0305v3, new Float(C10333c.m16533f(m1743Q.f44133a)));
                        if (c0305v3.m706m()) {
                            return c0305v3;
                        }
                        c0767b.f2693n = 0L;
                        i11 = 1;
                    }
                    c12048x.f50820p = interfaceC5044e;
                    c12048x.f50821q = c0281l2;
                    c12048x.f50822r = c5456w;
                    c12048x.f50823s = c0767b;
                    c12048x.f50824t = null;
                    c12048x.f50825u = mo2833d;
                    c12048x.f50827w = i11;
                    obj2 = c0281l2.m614a(EnumC0294k.f958n, c12048x);
                }
                return null;
            }
        }
        c12048x = new C12048x(abstractC3095a);
        Object obj22 = c12048x.f50826v;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c12048x.f50827w;
        int i112 = 1;
        if (i9 != 0) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x009d, code lost:
    
        if (r2 == r4) goto L58;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v11, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x0143 -> B:11:0x0147). Please report as a decompilation issue!!! */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m19183c(C0281L c0281l, long j8, C3797K2 c3797k2, AbstractC3095a abstractC3095a) {
        C12050y c12050y;
        int i8;
        C0281L c0281l2;
        float mo2833d;
        C5456w c5456w;
        C0767b c0767b;
        InterfaceC5044e interfaceC5044e;
        C0305v c0305v;
        C0305v c0305v2;
        C5456w c5456w2;
        C0281L c0281l3;
        C0767b c0767b2;
        C0305v c0305v3;
        Object obj;
        if (abstractC3095a instanceof C12050y) {
            c12050y = (C12050y) abstractC3095a;
            int i9 = c12050y.f50838w;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c12050y.f50838w = i9 - Integer.MIN_VALUE;
                Object obj2 = c12050y.f50837v;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c12050y.f50838w;
                int i10 = 1;
                C0305v c0305v4 = null;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj2);
                    EnumC11999d0 enumC11999d0 = EnumC11999d0.f50657n;
                    c0281l2 = c0281l;
                    if (m19189i(c0281l2.f916q.f923E, j8)) {
                        return null;
                    }
                    mo2833d = c0281l2.m618e().mo2833d();
                    c5456w = new C5456w();
                    c5456w.f22112m = j8;
                    c0767b = new C0767b(enumC11999d0);
                    interfaceC5044e = c3797k2;
                    c12050y.f50831p = interfaceC5044e;
                    c12050y.f50832q = c0281l2;
                    c12050y.f50833r = c5456w;
                    c12050y.f50834s = c0767b;
                    c12050y.f50835t = c0305v4;
                    c12050y.f50836u = mo2833d;
                    c12050y.f50838w = i10;
                    obj2 = c0281l2.m614a(EnumC0294k.f958n, c12050y);
                } else if (i8 == 1) {
                    float f8 = c12050y.f50836u;
                    c0767b = c12050y.f50834s;
                    C5456w c5456w3 = c12050y.f50833r;
                    C0281L c0281l4 = c12050y.f50832q;
                    InterfaceC5044e interfaceC5044e2 = c12050y.f50831p;
                    AbstractC4759u.m7881Y(obj2);
                    mo2833d = f8;
                    interfaceC5044e = interfaceC5044e2;
                    c5456w = c5456w3;
                    c0281l2 = c0281l4;
                    C0293j c0293j = (C0293j) obj2;
                    ?? r11 = c0293j.f953a;
                    int size = r11.size();
                    int i11 = 0;
                    while (true) {
                        if (i11 >= size) {
                            c0305v = c0305v4;
                            c0305v2 = c0305v;
                            break;
                        }
                        c0305v2 = r11.get(i11);
                        int i12 = i11;
                        c0305v = c0305v4;
                        if (C0304u.m692a(((C0305v) c0305v2).f973a, c5456w.f22112m)) {
                            break;
                        }
                        i11 = i12 + 1;
                        c0305v4 = c0305v;
                    }
                    C0305v c0305v5 = c0305v2;
                    if (c0305v5 == null || c0305v5.m706m()) {
                        return c0305v;
                    }
                    if (AbstractC0277H.m599d(c0305v5)) {
                        ?? r22 = c0293j.f953a;
                        int size2 = r22.size();
                        int i13 = 0;
                        while (true) {
                            if (i13 >= size2) {
                                obj = c0305v;
                                break;
                            }
                            obj = r22.get(i13);
                            if (((C0305v) obj).f976d) {
                                break;
                            }
                            i13++;
                        }
                        C0305v c0305v6 = (C0305v) obj;
                        if (c0305v6 == null) {
                            return c0305v;
                        }
                        c5456w.f22112m = c0305v6.f973a;
                        c0305v4 = c0305v;
                        i10 = 1;
                    } else {
                        C10333c m1743Q = c0767b.m1743Q(c0305v5, mo2833d);
                        if (m1743Q == null) {
                            EnumC0294k enumC0294k = EnumC0294k.f959o;
                            c12050y.f50831p = interfaceC5044e;
                            c12050y.f50832q = c0281l2;
                            c12050y.f50833r = c5456w;
                            c12050y.f50834s = c0767b;
                            c12050y.f50835t = c0305v5;
                            c12050y.f50836u = mo2833d;
                            c12050y.f50838w = 2;
                            if (c0281l2.m614a(enumC0294k, c12050y) != enumC2975a) {
                                c5456w2 = c5456w;
                                c0281l3 = c0281l2;
                                c0767b2 = c0767b;
                                c0305v3 = c0305v5;
                                if (!c0305v3.m706m()) {
                                }
                            }
                            return enumC2975a;
                        }
                        interfaceC5044e.mo3i(c0305v5, new Float(C10333c.m16533f(m1743Q.f44133a)));
                        if (c0305v5.m706m()) {
                            return c0305v5;
                        }
                        c0767b.f2693n = 0L;
                        c0305v4 = c0305v;
                        i10 = 1;
                    }
                    c12050y.f50831p = interfaceC5044e;
                    c12050y.f50832q = c0281l2;
                    c12050y.f50833r = c5456w;
                    c12050y.f50834s = c0767b;
                    c12050y.f50835t = c0305v4;
                    c12050y.f50836u = mo2833d;
                    c12050y.f50838w = i10;
                    obj2 = c0281l2.m614a(EnumC0294k.f958n, c12050y);
                } else {
                    if (i8 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    float f9 = c12050y.f50836u;
                    c0305v3 = c12050y.f50835t;
                    c0767b2 = c12050y.f50834s;
                    C5456w c5456w4 = c12050y.f50833r;
                    c0281l3 = c12050y.f50832q;
                    InterfaceC5044e interfaceC5044e3 = c12050y.f50831p;
                    AbstractC4759u.m7881Y(obj2);
                    c0305v = null;
                    c5456w2 = c5456w4;
                    mo2833d = f9;
                    interfaceC5044e = interfaceC5044e3;
                    if (!c0305v3.m706m()) {
                        return c0305v;
                    }
                    c0767b = c0767b2;
                    c0281l2 = c0281l3;
                    c0305v4 = c0305v;
                    i10 = 1;
                    c5456w = c5456w2;
                    c12050y.f50831p = interfaceC5044e;
                    c12050y.f50832q = c0281l2;
                    c12050y.f50833r = c5456w;
                    c12050y.f50834s = c0767b;
                    c12050y.f50835t = c0305v4;
                    c12050y.f50836u = mo2833d;
                    c12050y.f50838w = i10;
                    obj2 = c0281l2.m614a(EnumC0294k.f958n, c12050y);
                }
            }
        }
        c12050y = new C12050y(abstractC3095a);
        Object obj22 = c12050y.f50837v;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c12050y.f50838w;
        int i102 = 1;
        C0305v c0305v42 = null;
        if (i8 != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* JADX WARN: Type inference failed for: r12v7, types: [java.lang.Object, java.util.List] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m19184d(C0281L c0281l, long j8, AbstractC3095a abstractC3095a) {
        C12052z c12052z;
        int i8;
        Object obj;
        C0305v c0305v;
        C5457x c5457x;
        if (abstractC3095a instanceof C12052z) {
            c12052z = (C12052z) abstractC3095a;
            int i9 = c12052z.f50844s;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c12052z.f50844s = i9 - Integer.MIN_VALUE;
                Object obj2 = c12052z.f50843r;
                Object obj3 = EnumC2975a.f10724m;
                i8 = c12052z.f50844s;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj2);
                    if (!m19189i(c0281l.f916q.f923E, j8)) {
                        ?? r12 = c0281l.f916q.f923E.f953a;
                        int size = r12.size();
                        int i10 = 0;
                        while (true) {
                            if (i10 >= size) {
                                obj = null;
                                break;
                            }
                            obj = r12.get(i10);
                            if (C0304u.m692a(((C0305v) obj).f973a, j8)) {
                                break;
                            }
                            i10++;
                        }
                        c0305v = (C0305v) obj;
                        if (c0305v != null) {
                            C5457x c5457x2 = new C5457x();
                            C5457x c5457x3 = new C5457x();
                            c5457x3.f22113m = c0305v;
                            long mo2832c = c0281l.m618e().mo2832c();
                            try {
                                InterfaceC5044e c11938a = new C11938A(c5457x3, c5457x2, null);
                                c12052z.f50841p = c0305v;
                                c12052z.f50842q = c5457x2;
                                c12052z.f50844s = 1;
                                if (c0281l.m619f(mo2832c, c11938a, c12052z) == obj3) {
                                    return obj3;
                                }
                            } catch (C0295l unused) {
                                c5457x = c5457x2;
                            }
                        }
                    }
                    return null;
                }
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c5457x = c12052z.f50842q;
                c0305v = c12052z.f50841p;
                try {
                    AbstractC4759u.m7881Y(obj2);
                    return null;
                } catch (C0295l unused2) {
                }
                C0305v c0305v2 = (C0305v) c5457x.f22113m;
                return c0305v2 != null ? c0305v : c0305v2;
            }
        }
        c12052z = new C12052z(abstractC3095a);
        Object obj22 = c12052z.f50843r;
        Object obj32 = EnumC2975a.f10724m;
        i8 = c12052z.f50844s;
        if (i8 != 0) {
        }
        C0305v c0305v22 = (C0305v) c5457x.f22113m;
        if (c0305v22 != null) {
        }
    }

    /* renamed from: e */
    public static final Object m19185e(C0283N c0283n, InterfaceC5042c interfaceC5042c, InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, InterfaceC5044e interfaceC5044e, AbstractC3103i abstractC3103i) {
        Object m11788m = AbstractC6581D.m11788m(c0283n, new C11942C(C11940B.f50429o, new C5456w(), null, new C1043t(6, interfaceC5042c), interfaceC5044e, interfaceC5040a2, new C3122T(5, interfaceC5040a), null), abstractC3103i);
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        C0900B c0900b = C0900B.f3255a;
        if (m11788m != enumC2975a) {
            m11788m = c0900b;
        }
        return m11788m == enumC2975a ? m11788m : c0900b;
    }

    /* renamed from: f */
    public static final Object m19186f(C0283N c0283n, InterfaceC5042c interfaceC5042c, InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, InterfaceC5044e interfaceC5044e, AbstractC3103i abstractC3103i) {
        Object m11788m = AbstractC6581D.m11788m(c0283n, new C11950G(null, interfaceC5040a, interfaceC5040a2, interfaceC5042c, interfaceC5044e), abstractC3103i);
        return m11788m == EnumC2975a.f10724m ? m11788m : C0900B.f3255a;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0044 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0042 -> B:10:0x0045). Please report as a decompilation issue!!! */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m19187g(C0281L c0281l, long j8, InterfaceC5042c interfaceC5042c, AbstractC3095a abstractC3095a) {
        C11952H c11952h;
        int i8;
        C0305v c0305v;
        if (abstractC3095a instanceof C11952H) {
            c11952h = (C11952H) abstractC3095a;
            int i9 = c11952h.f50499s;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c11952h.f50499s = i9 - Integer.MIN_VALUE;
                Object obj = c11952h.f50498r;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c11952h.f50499s;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    c11952h.f50496p = c0281l;
                    c11952h.f50497q = interfaceC5042c;
                    c11952h.f50499s = 1;
                    obj = m19181a(c0281l, j8, c11952h);
                    if (obj == enumC2975a) {
                    }
                    c0305v = (C0305v) obj;
                    if (c0305v == null) {
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    InterfaceC5042c interfaceC5042c2 = c11952h.f50497q;
                    C0281L c0281l2 = c11952h.f50496p;
                    AbstractC4759u.m7881Y(obj);
                    interfaceC5042c = interfaceC5042c2;
                    c0281l = c0281l2;
                    c0305v = (C0305v) obj;
                    if (c0305v == null) {
                        if (AbstractC0277H.m599d(c0305v)) {
                            return Boolean.TRUE;
                        }
                        interfaceC5042c.mo350c(c0305v);
                        j8 = c0305v.f973a;
                        c11952h.f50496p = c0281l;
                        c11952h.f50497q = interfaceC5042c;
                        c11952h.f50499s = 1;
                        obj = m19181a(c0281l, j8, c11952h);
                        if (obj == enumC2975a) {
                            return enumC2975a;
                        }
                        c0305v = (C0305v) obj;
                        if (c0305v == null) {
                            return Boolean.FALSE;
                        }
                    }
                }
            }
        }
        c11952h = new C11952H(abstractC3095a);
        Object obj2 = c11952h.f50498r;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c11952h.f50499s;
        if (i8 != 0) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x00f1, code lost:
    
        if ((r8 != null ? r8 == p432y.EnumC11999d0.f50656m ? p350o0.C10333c.m16534g(r0) : p350o0.C10333c.m16533f(r0) : p350o0.C10333c.m16531d(r0)) == 0.0f) goto L55;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:39:0x00b3, B:51:0x00d6], limit reached: 68 */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0076 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Type inference failed for: r0v17, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v3, types: [V6.c] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0077 -> B:10:0x007d). Please report as a decompilation issue!!! */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m19188h(C0281L c0281l, long j8, C11944D c11944d, AbstractC3095a abstractC3095a) {
        C11954I c11954i;
        int i8;
        C0281L c0281l2;
        long j9;
        C11954I c11954i2;
        EnumC11999d0 enumC11999d0;
        C11944D c11944d2;
        C0305v c0305v;
        C5456w c5456w;
        EnumC11999d0 enumC11999d02;
        C0281L c0281l3;
        Object m614a;
        C11954I c11954i3;
        EnumC2975a enumC2975a;
        Object obj;
        Object obj2;
        if (abstractC3095a instanceof C11954I) {
            c11954i = (C11954I) abstractC3095a;
            int i9 = c11954i.f50507v;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c11954i.f50507v = i9 - Integer.MIN_VALUE;
                Object obj3 = c11954i.f50506u;
                EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
                i8 = c11954i.f50507v;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj3);
                    EnumC11999d0 enumC11999d03 = EnumC11999d0.f50657n;
                    c0281l2 = c0281l;
                    j9 = j8;
                    if (!m19189i(c0281l2.f916q.f923E, j9)) {
                        c11954i2 = c11954i;
                        enumC11999d0 = enumC11999d03;
                        c11944d2 = c11944d;
                        c5456w = new C5456w();
                        c5456w.f22112m = j9;
                        enumC11999d02 = enumC11999d0;
                        c11954i = c11954i2;
                        c0281l3 = c0281l2;
                        c11954i.f50501p = c11944d2;
                        c11954i.f50502q = c0281l2;
                        c11954i.f50503r = enumC11999d02;
                        c11954i.f50504s = c0281l3;
                        c11954i.f50505t = c5456w;
                        c11954i.f50507v = 1;
                        m614a = c0281l3.m614a(EnumC0294k.f958n, c11954i);
                        if (m614a == enumC2975a2) {
                        }
                    }
                    c0305v = null;
                    return Boolean.valueOf(c0305v != null);
                }
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C5456w c5456w2 = c11954i.f50505t;
                c0281l3 = c11954i.f50504s;
                enumC11999d02 = c11954i.f50503r;
                C0281L c0281l4 = c11954i.f50502q;
                InterfaceC5042c interfaceC5042c = c11954i.f50501p;
                AbstractC4759u.m7881Y(obj3);
                C5456w c5456w3 = c5456w2;
                c0281l2 = c0281l4;
                ?? r10 = interfaceC5042c;
                C0293j c0293j = (C0293j) obj3;
                ?? r11 = c0293j.f953a;
                int size = r11.size();
                int i10 = 0;
                while (true) {
                    if (i10 < size) {
                        c11954i3 = c11954i;
                        enumC2975a = enumC2975a2;
                        obj = null;
                        break;
                    }
                    obj = r11.get(i10);
                    c11954i3 = c11954i;
                    enumC2975a = enumC2975a2;
                    if (C0304u.m692a(((C0305v) obj).f973a, c5456w3.f22112m)) {
                        break;
                    }
                    i10++;
                    c11954i = c11954i3;
                    enumC2975a2 = enumC2975a;
                }
                C0305v c0305v2 = (C0305v) obj;
                if (c0305v2 == null) {
                    if (AbstractC0277H.m599d(c0305v2)) {
                        ?? r02 = c0293j.f953a;
                        int size2 = r02.size();
                        int i11 = 0;
                        while (true) {
                            if (i11 >= size2) {
                                obj2 = null;
                                break;
                            }
                            obj2 = r02.get(i11);
                            if (((C0305v) obj2).f976d) {
                                break;
                            }
                            i11++;
                        }
                        C0305v c0305v3 = (C0305v) obj2;
                        if (c0305v3 != null) {
                            c5456w3.f22112m = c0305v3.f973a;
                            c11954i = c11954i3;
                            c11944d2 = r10;
                            enumC2975a2 = enumC2975a;
                            c5456w = c5456w3;
                            c11954i.f50501p = c11944d2;
                            c11954i.f50502q = c0281l2;
                            c11954i.f50503r = enumC11999d02;
                            c11954i.f50504s = c0281l3;
                            c11954i.f50505t = c5456w;
                            c11954i.f50507v = 1;
                            m614a = c0281l3.m614a(EnumC0294k.f958n, c11954i);
                            if (m614a == enumC2975a2) {
                                return enumC2975a2;
                            }
                            C5456w c5456w4 = c5456w;
                            r10 = c11944d2;
                            obj3 = m614a;
                            c5456w3 = c5456w4;
                            C0293j c0293j2 = (C0293j) obj3;
                            ?? r112 = c0293j2.f953a;
                            int size3 = r112.size();
                            int i102 = 0;
                            while (true) {
                                if (i102 < size3) {
                                }
                                i102++;
                                c11954i = c11954i3;
                                enumC2975a2 = enumC2975a;
                            }
                            C0305v c0305v22 = (C0305v) obj;
                            if (c0305v22 == null) {
                                c0305v22 = null;
                            }
                        }
                    } else {
                        long m607l = AbstractC0277H.m607l(c0305v22, true);
                    }
                }
                if (c0305v22 != null && !c0305v22.m706m()) {
                    if (AbstractC0277H.m599d(c0305v22)) {
                        c0305v = c0305v22;
                        return Boolean.valueOf(c0305v != null);
                    }
                    r10.mo350c(c0305v22);
                    enumC11999d0 = enumC11999d02;
                    j9 = c0305v22.f973a;
                    c11954i2 = c11954i3;
                    c11944d2 = r10;
                    enumC2975a2 = enumC2975a;
                    c5456w = new C5456w();
                    c5456w.f22112m = j9;
                    enumC11999d02 = enumC11999d0;
                    c11954i = c11954i2;
                    c0281l3 = c0281l2;
                    c11954i.f50501p = c11944d2;
                    c11954i.f50502q = c0281l2;
                    c11954i.f50503r = enumC11999d02;
                    c11954i.f50504s = c0281l3;
                    c11954i.f50505t = c5456w;
                    c11954i.f50507v = 1;
                    m614a = c0281l3.m614a(EnumC0294k.f958n, c11954i);
                    if (m614a == enumC2975a2) {
                    }
                }
                c0305v = null;
                return Boolean.valueOf(c0305v != null);
            }
        }
        c11954i = new C11954I(abstractC3095a);
        Object obj32 = c11954i.f50506u;
        EnumC2975a enumC2975a22 = EnumC2975a.f10724m;
        i8 = c11954i.f50507v;
        if (i8 != 0) {
        }
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Object, java.util.List] */
    /* renamed from: i */
    public static final boolean m19189i(C0293j c0293j, long j8) {
        Object obj;
        ?? r62 = c0293j.f953a;
        int size = r62.size();
        boolean z8 = false;
        int i8 = 0;
        while (true) {
            if (i8 >= size) {
                obj = null;
                break;
            }
            obj = r62.get(i8);
            if (C0304u.m692a(((C0305v) obj).f973a, j8)) {
                break;
            }
            i8++;
        }
        C0305v c0305v = (C0305v) obj;
        if (c0305v != null && c0305v.f976d) {
            z8 = true;
        }
        return true ^ z8;
    }
}
