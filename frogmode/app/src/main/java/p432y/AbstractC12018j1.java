package p432y;

import p009B0.AbstractC0277H;
import p009B0.C0281L;
import p009B0.C0283N;
import p009B0.C0293j;
import p009B0.C0305v;
import p009B0.EnumC0294k;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3095a;
import p111M6.AbstractC3103i;
import p162T.C4293Q2;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p293h7.AbstractC7635F;
import p300i5.C8214r3;
import p329l5.C9730P6;

/* renamed from: y.j1 */
/* loaded from: classes3.dex */
public abstract class AbstractC12018j1 {

    /* renamed from: a */
    public static final C8214r3 f50733a = new C8214r3(3, null, 3);

    /* JADX WARN: Removed duplicated region for block: B:12:0x004b A[LOOP:0: B:11:0x0049->B:12:0x004b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x003c -> B:10:0x003f). Please report as a decompilation issue!!! */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m19205a(C0281L c0281l, AbstractC3095a abstractC3095a) {
        C11965N0 c11965n0;
        int i8;
        int size;
        int i9;
        int i10;
        int size2;
        if (abstractC3095a instanceof C11965N0) {
            c11965n0 = (C11965N0) abstractC3095a;
            int i11 = c11965n0.f50556r;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c11965n0.f50556r = i11 - Integer.MIN_VALUE;
                Object obj = c11965n0.f50555q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c11965n0.f50556r;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    c11965n0.f50554p = c0281l;
                    c11965n0.f50556r = 1;
                    obj = c0281l.m614a(EnumC0294k.f958n, c11965n0);
                    if (obj == enumC2975a) {
                    }
                    C0293j c0293j = (C0293j) obj;
                    ?? r22 = c0293j.f953a;
                    size = r22.size();
                    i9 = 0;
                    while (i10 < size) {
                    }
                    ?? r9 = c0293j.f953a;
                    size2 = r9.size();
                    while (i9 < size2) {
                    }
                    return C0900B.f3255a;
                }
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c0281l = c11965n0.f50554p;
                AbstractC4759u.m7881Y(obj);
                C0293j c0293j2 = (C0293j) obj;
                ?? r222 = c0293j2.f953a;
                size = r222.size();
                i9 = 0;
                for (i10 = 0; i10 < size; i10++) {
                    ((C0305v) r222.get(i10)).m695a();
                }
                ?? r92 = c0293j2.f953a;
                size2 = r92.size();
                while (i9 < size2) {
                    if (((C0305v) r92.get(i9)).f976d) {
                        c11965n0.f50554p = c0281l;
                        c11965n0.f50556r = 1;
                        obj = c0281l.m614a(EnumC0294k.f958n, c11965n0);
                        if (obj == enumC2975a) {
                            return enumC2975a;
                        }
                        C0293j c0293j22 = (C0293j) obj;
                        ?? r2222 = c0293j22.f953a;
                        size = r2222.size();
                        i9 = 0;
                        while (i10 < size) {
                        }
                        ?? r922 = c0293j22.f953a;
                        size2 = r922.size();
                        while (i9 < size2) {
                        }
                    } else {
                        i9++;
                    }
                }
                return C0900B.f3255a;
            }
        }
        c11965n0 = new C11965N0(abstractC3095a);
        Object obj2 = c11965n0.f50555q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c11965n0.f50556r;
        if (i8 != 0) {
        }
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007c A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0048 -> B:10:0x004b). Please report as a decompilation issue!!! */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final java.lang.Object m19206b(p009B0.C0281L r10, boolean r11, p009B0.EnumC0294k r12, p093K6.InterfaceC2717d r13) {
        /*
            boolean r0 = r13 instanceof p432y.C11961L0
            if (r0 == 0) goto L13
            r0 = r13
            y.L0 r0 = (p432y.C11961L0) r0
            int r1 = r0.f50542t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f50542t = r1
            goto L18
        L13:
            y.L0 r0 = new y.L0
            r0.<init>(r13)
        L18:
            java.lang.Object r13 = r0.f50541s
            L6.a r1 = p102L6.EnumC2975a.f10724m
            int r2 = r0.f50542t
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            boolean r10 = r0.f50540r
            B0.k r11 = r0.f50539q
            B0.L r12 = r0.f50538p
            p174U3.AbstractC4759u.m7881Y(r13)
            r9 = r11
            r11 = r10
            r10 = r12
            r12 = r9
            goto L4b
        L31:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L39:
            p174U3.AbstractC4759u.m7881Y(r13)
        L3c:
            r0.f50538p = r10
            r0.f50539q = r12
            r0.f50540r = r11
            r0.f50542t = r3
            java.lang.Object r13 = r10.m614a(r12, r0)
            if (r13 != r1) goto L4b
            return r1
        L4b:
            B0.j r13 = (p009B0.C0293j) r13
            java.lang.Object r2 = r13.f953a
            int r4 = r2.size()
            r5 = 0
            r6 = 0
        L55:
            if (r6 >= r4) goto L7c
            java.lang.Object r7 = r2.get(r6)
            B0.v r7 = (p009B0.C0305v) r7
            if (r11 == 0) goto L71
            boolean r8 = r7.m706m()
            if (r8 != 0) goto L6f
            boolean r8 = r7.f980h
            if (r8 != 0) goto L6f
            boolean r7 = r7.f976d
            if (r7 == 0) goto L6f
            r7 = 1
            goto L75
        L6f:
            r7 = 0
            goto L75
        L71:
            boolean r7 = p009B0.AbstractC0277H.m597b(r7)
        L75:
            if (r7 != 0) goto L79
            r2 = 0
            goto L7d
        L79:
            int r6 = r6 + 1
            goto L55
        L7c:
            r2 = 1
        L7d:
            if (r2 == 0) goto L3c
            java.lang.Object r10 = r13.f953a
            java.lang.Object r10 = r10.get(r5)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: p432y.AbstractC12018j1.m19206b(B0.L, boolean, B0.k, K6.d):java.lang.Object");
    }

    /* renamed from: d */
    public static final Object m19208d(C0283N c0283n, InterfaceC5045f interfaceC5045f, InterfaceC5042c interfaceC5042c, AbstractC3103i abstractC3103i) {
        Object m13230k = AbstractC7635F.m13230k(new C11976T0(c0283n, interfaceC5045f, interfaceC5042c, new C12008g0(c0283n), null), abstractC3103i);
        return m13230k == EnumC2975a.f10724m ? m13230k : C0900B.f3255a;
    }

    /* renamed from: e */
    public static final Object m19209e(C0283N c0283n, InterfaceC2717d interfaceC2717d, InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2, InterfaceC5042c interfaceC5042c3, InterfaceC5045f interfaceC5045f) {
        Object m13230k = AbstractC7635F.m13230k(new C12012h1(c0283n, null, interfaceC5042c2, interfaceC5042c, interfaceC5042c3, interfaceC5045f), interfaceC2717d);
        return m13230k == EnumC2975a.f10724m ? m13230k : C0900B.f3255a;
    }

    /* renamed from: f */
    public static /* synthetic */ Object m19210f(C0283N c0283n, C9730P6 c9730p6, C4293Q2 c4293q2, InterfaceC5042c interfaceC5042c, InterfaceC2717d interfaceC2717d, int i8) {
        if ((i8 & 1) != 0) {
            c9730p6 = null;
        }
        C9730P6 c9730p62 = c9730p6;
        InterfaceC5045f interfaceC5045f = c4293q2;
        if ((i8 & 4) != 0) {
            interfaceC5045f = f50733a;
        }
        return m19209e(c0283n, interfaceC2717d, c9730p62, null, interfaceC5042c, interfaceC5045f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x007f, code lost:
    
        r0 = r11.size();
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0084, code lost:
    
        if (r8 >= r0) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0086, code lost:
    
        r9 = (p009B0.C0305v) r11.get(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0090, code lost:
    
        if (r9.m706m() != false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x009e, code lost:
    
        if (p009B0.AbstractC0277H.m604i(r9, r7.f916q.f927I, r7.m617d()) == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00a1, code lost:
    
        r8 = r8 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:?, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:?, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00a4, code lost:
    
        r0 = p009B0.EnumC0294k.f959o;
        r1.f50721p = r7;
        r1.f50722q = r3;
        r1.f50724s = 2;
        r0 = r7.m614a(r0, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00b0, code lost:
    
        if (r0 != r2) goto L13;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* JADX WARN: Type inference failed for: r0v15, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00b0 -> B:11:0x0030). Please report as a decompilation issue!!! */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m19211g(C0281L c0281l, EnumC0294k enumC0294k, AbstractC3095a abstractC3095a) {
        C12015i1 c12015i1;
        int i8;
        C0281L c0281l2;
        C12015i1 c12015i12;
        EnumC0294k enumC0294k2;
        C0281L c0281l3;
        EnumC0294k enumC0294k3;
        C0293j c0293j;
        int size;
        int i9;
        Object m614a;
        if (abstractC3095a instanceof C12015i1) {
            c12015i1 = (C12015i1) abstractC3095a;
            int i10 = c12015i1.f50724s;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c12015i1.f50724s = i10 - Integer.MIN_VALUE;
                Object obj = c12015i1.f50723r;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c12015i1.f50724s;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    c0281l2 = c0281l;
                    c12015i12 = c12015i1;
                    enumC0294k2 = enumC0294k;
                    c12015i12.f50721p = c0281l2;
                    c12015i12.f50722q = enumC0294k2;
                    c12015i12.f50724s = 1;
                    m614a = c0281l2.m614a(enumC0294k2, c12015i12);
                    if (m614a != enumC2975a) {
                    }
                    return enumC2975a;
                }
                if (i8 == 1) {
                    enumC0294k3 = c12015i1.f50722q;
                    c0281l3 = c12015i1.f50721p;
                    AbstractC4759u.m7881Y(obj);
                    c0293j = (C0293j) obj;
                    ?? r8 = c0293j.f953a;
                    size = r8.size();
                    i9 = 0;
                    while (true) {
                        ?? r11 = c0293j.f953a;
                        if (i9 >= size) {
                        }
                        i9++;
                    }
                    return enumC2975a;
                }
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                enumC0294k3 = c12015i1.f50722q;
                c0281l3 = c12015i1.f50721p;
                AbstractC4759u.m7881Y(obj);
                EnumC0294k enumC0294k4 = enumC0294k3;
                c12015i12 = c12015i1;
                enumC0294k2 = enumC0294k4;
                ?? r02 = ((C0293j) obj).f953a;
                int size2 = r02.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    if (((C0305v) r02.get(i11)).m706m()) {
                        return null;
                    }
                }
                c0281l2 = c0281l3;
                c12015i12.f50721p = c0281l2;
                c12015i12.f50722q = enumC0294k2;
                c12015i12.f50724s = 1;
                m614a = c0281l2.m614a(enumC0294k2, c12015i12);
                if (m614a != enumC2975a) {
                    c0281l3 = c0281l2;
                    obj = m614a;
                    C12015i1 c12015i13 = c12015i12;
                    enumC0294k3 = enumC0294k2;
                    c12015i1 = c12015i13;
                    c0293j = (C0293j) obj;
                    ?? r82 = c0293j.f953a;
                    size = r82.size();
                    i9 = 0;
                    while (true) {
                        ?? r112 = c0293j.f953a;
                        if (i9 >= size) {
                            return r112.get(0);
                        }
                        if (!AbstractC0277H.m598c((C0305v) r82.get(i9))) {
                            break;
                        }
                        i9++;
                    }
                }
                return enumC2975a;
            }
        }
        c12015i1 = new C12015i1(abstractC3095a);
        Object obj2 = c12015i1.f50723r;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c12015i1.f50724s;
        if (i8 != 0) {
        }
    }
}
