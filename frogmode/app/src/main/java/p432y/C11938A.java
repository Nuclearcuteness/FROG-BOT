package p432y;

import p009B0.AbstractC0277H;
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
import p195W6.C5457x;

/* renamed from: y.A */
/* loaded from: classes3.dex */
public final class C11938A extends AbstractC3102h implements InterfaceC5044e {

    /* renamed from: o */
    public C0293j f50419o;

    /* renamed from: p */
    public int f50420p;

    /* renamed from: q */
    public int f50421q;

    /* renamed from: r */
    public /* synthetic */ Object f50422r;

    /* renamed from: s */
    public final /* synthetic */ C5457x f50423s;

    /* renamed from: t */
    public final /* synthetic */ C5457x f50424t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11938A(C5457x c5457x, C5457x c5457x2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f50423s = c5457x;
        this.f50424t = c5457x2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C11938A) mo4m((InterfaceC2717d) obj2, (C0281L) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C11938A c11938a = new C11938A(this.f50423s, this.f50424t, interfaceC2717d);
        c11938a.f50422r = obj;
        return c11938a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x004b, code lost:
    
        if (r8 == r1) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0092, code lost:
    
        r2 = 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c3 A[EDGE_INSN: B:67:0x00c3->B:13:0x00c3 BREAK  A[LOOP:0: B:7:0x00b0->B:10:0x00c0], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x00b2  */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x00a4 -> B:6:0x00a7). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C0281L c0281l;
        int i8;
        Object obj2;
        Object m614a;
        C0281L c0281l2;
        C0293j c0293j;
        int size;
        int i9;
        boolean m19189i;
        Object obj3;
        Object obj4;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i10 = this.f50421q;
        int i11 = 1;
        int i12 = 2;
        C0293j c0293j2 = null;
        if (i10 == 0) {
            AbstractC4759u.m7881Y(obj);
            c0281l = (C0281L) this.f50422r;
            i8 = 0;
            if (i8 == 0) {
            }
        } else {
            if (i10 == 1) {
                i8 = this.f50420p;
                c0281l = (C0281L) this.f50422r;
                AbstractC4759u.m7881Y(obj);
                obj2 = obj;
                C0293j c0293j3 = (C0293j) obj2;
                ?? r9 = c0293j3.f953a;
                int size2 = r9.size();
                int i13 = 0;
                while (true) {
                    if (i13 >= size2) {
                        i8 = 1;
                        break;
                    }
                    if (!AbstractC0277H.m599d((C0305v) r9.get(i13))) {
                        break;
                    }
                    i13++;
                }
                ?? r92 = c0293j3.f953a;
                int size3 = r92.size();
                for (int i14 = 0; i14 < size3; i14++) {
                    C0305v c0305v = (C0305v) r92.get(i14);
                    if (c0305v.m706m() || AbstractC0277H.m604i(c0305v, c0281l.f916q.f927I, c0281l.m617d())) {
                        break;
                    }
                }
                EnumC0294k enumC0294k = EnumC0294k.f959o;
                this.f50422r = c0281l;
                this.f50419o = c0293j3;
                this.f50420p = i8;
                this.f50421q = i12;
                m614a = c0281l.m614a(enumC0294k, this);
                if (m614a != enumC2975a) {
                    c0281l2 = c0281l;
                    c0293j = c0293j3;
                    ?? r52 = ((C0293j) m614a).f953a;
                    size = r52.size();
                    i9 = 0;
                    while (true) {
                        if (i9 >= size) {
                        }
                        i9++;
                    }
                    C5457x c5457x = this.f50423s;
                    m19189i = AbstractC11956J.m19189i(c0293j, ((C0305v) c5457x.f22113m).f973a);
                    C5457x c5457x2 = this.f50424t;
                    ?? r72 = c0293j.f953a;
                    if (m19189i) {
                    }
                    c0281l = c0281l2;
                    i11 = 1;
                    i12 = 2;
                    c0293j2 = null;
                    if (i8 == 0) {
                    }
                }
                return enumC2975a;
            }
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i8 = this.f50420p;
            c0293j = this.f50419o;
            c0281l2 = (C0281L) this.f50422r;
            AbstractC4759u.m7881Y(obj);
            m614a = obj;
            ?? r522 = ((C0293j) m614a).f953a;
            size = r522.size();
            i9 = 0;
            while (true) {
                if (i9 >= size) {
                    break;
                }
                if (((C0305v) r522.get(i9)).m706m()) {
                    i8 = 1;
                    break;
                }
                i9++;
            }
            C5457x c5457x3 = this.f50423s;
            m19189i = AbstractC11956J.m19189i(c0293j, ((C0305v) c5457x3.f22113m).f973a);
            C5457x c5457x22 = this.f50424t;
            ?? r722 = c0293j.f953a;
            if (m19189i) {
                int size4 = r722.size();
                int i15 = 0;
                while (true) {
                    if (i15 >= size4) {
                        obj3 = null;
                        break;
                    }
                    obj3 = r722.get(i15);
                    if (C0304u.m692a(((C0305v) obj3).f973a, ((C0305v) c5457x3.f22113m).f973a)) {
                        break;
                    }
                    i15++;
                }
                c5457x22.f22113m = obj3;
            } else {
                int size5 = r722.size();
                int i16 = 0;
                while (true) {
                    if (i16 >= size5) {
                        obj4 = null;
                        break;
                    }
                    obj4 = r722.get(i16);
                    if (((C0305v) obj4).f976d) {
                        break;
                    }
                    i16++;
                }
                C0305v c0305v2 = (C0305v) obj4;
                if (c0305v2 != null) {
                    c5457x3.f22113m = c0305v2;
                    c5457x22.f22113m = c0305v2;
                } else {
                    c0281l = c0281l2;
                    i8 = 1;
                    c0293j2 = null;
                    if (i8 == 0) {
                        return C0900B.f3255a;
                    }
                    EnumC0294k enumC0294k2 = EnumC0294k.f958n;
                    this.f50422r = c0281l;
                    this.f50419o = c0293j2;
                    this.f50420p = i8;
                    this.f50421q = i11;
                    obj2 = c0281l.m614a(enumC0294k2, this);
                }
            }
            c0281l = c0281l2;
            i11 = 1;
            i12 = 2;
            c0293j2 = null;
            if (i8 == 0) {
            }
        }
    }
}
