package p086K;

import java.util.List;
import p009B0.C0281L;
import p009B0.C0293j;
import p009B0.C0304u;
import p009B0.C0305v;
import p009B0.EnumC0294k;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3102h;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p350o0.C10333c;
import p432y.AbstractC12018j1;

/* renamed from: K.a */
/* loaded from: classes3.dex */
public final class C1968a extends AbstractC3102h implements InterfaceC5044e {

    /* renamed from: o */
    public C0305v f7106o;

    /* renamed from: p */
    public EnumC0294k f7107p;

    /* renamed from: q */
    public int f7108q;

    /* renamed from: r */
    public /* synthetic */ Object f7109r;

    /* renamed from: s */
    public final /* synthetic */ C1971d f7110s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1968a(C1971d c1971d, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f7110s = c1971d;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C1968a) mo4m((InterfaceC2717d) obj2, (C0281L) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C1968a c1968a = new C1968a(this.f7110s, interfaceC2717d);
        c1968a.f7109r = obj;
        return c1968a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x014d, code lost:
    
        if (r6 == r1) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x014f, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00bc, code lost:
    
        if (r8 != r1) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0056, code lost:
    
        if (r11 == r1) goto L67;
     */
    /* JADX WARN: Type inference failed for: r6v22, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r8v10, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x014d -> B:7:0x0150). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x00bc -> B:28:0x00c0). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C0281L c0281l;
        Object m19206b;
        C0281L c0281l2;
        EnumC0294k enumC0294k;
        C0305v c0305v;
        Object m614a;
        C0281L c0281l3;
        Object obj2;
        C0281L c0281l4;
        C0305v c0305v2;
        Object m614a2;
        Object obj3;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f7108q;
        C1971d c1971d = this.f7110s;
        C0900B c0900b = C0900B.f3255a;
        EnumC0294k enumC0294k2 = EnumC0294k.f957m;
        int i9 = 2;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            c0281l = (C0281L) this.f7109r;
            this.f7109r = c0281l;
            this.f7108q = 1;
            m19206b = AbstractC12018j1.m19206b(c0281l, true, enumC0294k2, this);
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    if (i8 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c0305v2 = this.f7106o;
                    c0281l4 = (C0281L) this.f7109r;
                    AbstractC4759u.m7881Y(obj);
                    m614a2 = obj;
                    ?? r62 = ((C0293j) m614a2).f953a;
                    int size = r62.size();
                    int i10 = 0;
                    while (true) {
                        if (i10 >= size) {
                            obj3 = null;
                            break;
                        }
                        obj3 = r62.get(i10);
                        C0305v c0305v3 = (C0305v) obj3;
                        if (!c0305v3.m706m()) {
                            if (C0304u.m692a(c0305v3.f973a, c0305v2.f973a) && c0305v3.f976d) {
                                break;
                            }
                        }
                        i10++;
                    }
                    C0305v c0305v4 = (C0305v) obj3;
                    if (c0305v4 != null) {
                        c0305v4.m695a();
                        this.f7109r = c0281l4;
                        this.f7106o = c0305v2;
                        this.f7107p = null;
                        this.f7108q = 3;
                        m614a2 = c0281l4.m614a(enumC0294k2, this);
                    }
                    return c0900b;
                }
                enumC0294k = this.f7107p;
                c0305v = this.f7106o;
                c0281l2 = (C0281L) this.f7109r;
                AbstractC4759u.m7881Y(obj);
                m614a = obj;
                ?? r8 = ((C0293j) m614a).f953a;
                int size2 = r8.size();
                int i11 = 0;
                List list = r8;
                while (true) {
                    if (i11 >= size2) {
                        c0281l3 = c0281l2;
                        obj2 = null;
                        break;
                    }
                    obj2 = list.get(i11);
                    C0305v c0305v5 = (C0305v) obj2;
                    List list2 = list;
                    if (!c0305v5.m706m()) {
                        c0281l3 = c0281l2;
                        if (C0304u.m692a(c0305v5.f973a, c0305v.f973a) && c0305v5.f976d) {
                            break;
                        }
                    } else {
                        c0281l3 = c0281l2;
                    }
                    i11++;
                    c0281l2 = c0281l3;
                    list = list2;
                }
                C0305v c0305v6 = (C0305v) obj2;
                if (c0305v6 != null) {
                    if (c0305v6.f974b - c0305v.f974b < c0281l3.m618e().mo2832c()) {
                        if (C10333c.m16531d(C10333c.m16536i(c0305v6.f975c, c0305v.f975c)) <= c0281l3.m618e().mo2834e()) {
                            c0281l2 = c0281l3;
                            i9 = 2;
                            this.f7109r = c0281l2;
                            this.f7106o = c0305v;
                            this.f7107p = enumC0294k;
                            this.f7108q = i9;
                            m614a = c0281l2.m614a(enumC0294k, this);
                        }
                        if (c0305v6 != null && ((Boolean) c1971d.f7118B.mo15a()).booleanValue()) {
                            c0305v6.m695a();
                            c0281l4 = c0281l3;
                            c0305v2 = c0305v;
                            this.f7109r = c0281l4;
                            this.f7106o = c0305v2;
                            this.f7107p = null;
                            this.f7108q = 3;
                            m614a2 = c0281l4.m614a(enumC0294k2, this);
                        }
                        return c0900b;
                    }
                }
                c0305v6 = null;
                if (c0305v6 != null) {
                    c0305v6.m695a();
                    c0281l4 = c0281l3;
                    c0305v2 = c0305v;
                    this.f7109r = c0281l4;
                    this.f7106o = c0305v2;
                    this.f7107p = null;
                    this.f7108q = 3;
                    m614a2 = c0281l4.m614a(enumC0294k2, this);
                }
                return c0900b;
            }
            c0281l = (C0281L) this.f7109r;
            AbstractC4759u.m7881Y(obj);
            m19206b = obj;
        }
        C0305v c0305v7 = (C0305v) m19206b;
        int i12 = c0305v7.f981i;
        if (i12 == 3 || i12 == 4) {
            long j8 = c0305v7.f975c;
            c0281l2 = c0281l;
            enumC0294k = (c1971d.f7119C || ((C10333c.m16533f(j8) > 0.0f ? 1 : (C10333c.m16533f(j8) == 0.0f ? 0 : -1)) >= 0 && (C10333c.m16533f(j8) > ((float) ((int) (c0281l.f916q.f927I >> 32))) ? 1 : (C10333c.m16533f(j8) == ((float) ((int) (c0281l.f916q.f927I >> 32))) ? 0 : -1)) < 0 && (C10333c.m16534g(j8) > 0.0f ? 1 : (C10333c.m16534g(j8) == 0.0f ? 0 : -1)) >= 0 && (C10333c.m16534g(j8) > ((float) ((int) (c0281l.f916q.f927I & 4294967295L))) ? 1 : (C10333c.m16534g(j8) == ((float) ((int) (c0281l.f916q.f927I & 4294967295L))) ? 0 : -1)) < 0)) ? enumC0294k2 : EnumC0294k.f958n;
            c0305v = c0305v7;
            this.f7109r = c0281l2;
            this.f7106o = c0305v;
            this.f7107p = enumC0294k;
            this.f7108q = i9;
            m614a = c0281l2.m614a(enumC0294k, this);
        }
        return c0900b;
    }
}
