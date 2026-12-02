package p329l5;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p195W6.C5455v;
import p293h7.InterfaceC7631D;
import p320k5.C9132P2;
import p320k5.C9244b6;
import p320k5.C9264d6;
import p320k5.C9314i6;

/* renamed from: l5.i6 */
/* loaded from: classes3.dex */
public final class C9904i6 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ InterfaceC5122Z f42243A;

    /* renamed from: q */
    public C5455v f42244q;

    /* renamed from: r */
    public int f42245r;

    /* renamed from: s */
    public final /* synthetic */ C9244b6 f42246s;

    /* renamed from: t */
    public final /* synthetic */ C9132P2 f42247t;

    /* renamed from: u */
    public final /* synthetic */ boolean f42248u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f42249v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5122Z f42250w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5122Z f42251x;

    /* renamed from: y */
    public final /* synthetic */ InterfaceC5122Z f42252y;

    /* renamed from: z */
    public final /* synthetic */ InterfaceC5122Z f42253z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9904i6(C9244b6 c9244b6, C9132P2 c9132p2, boolean z8, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4, InterfaceC5122Z interfaceC5122Z5, InterfaceC5122Z interfaceC5122Z6, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f42246s = c9244b6;
        this.f42247t = c9132p2;
        this.f42248u = z8;
        this.f42249v = interfaceC5122Z;
        this.f42250w = interfaceC5122Z2;
        this.f42251x = interfaceC5122Z3;
        this.f42252y = interfaceC5122Z4;
        this.f42253z = interfaceC5122Z5;
        this.f42243A = interfaceC5122Z6;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9904i6) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9904i6(this.f42246s, this.f42247t, this.f42248u, this.f42249v, this.f42250w, this.f42251x, this.f42252y, this.f42253z, this.f42243A, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x006e, code lost:
    
        if (r11 != null) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0086, code lost:
    
        if (r11 != r2) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0061 A[Catch: all -> 0x0022, Exception -> 0x0025, CancellationException -> 0x0029, TryCatch #2 {CancellationException -> 0x0029, blocks: (B:7:0x001c, B:9:0x0089, B:10:0x008b, B:12:0x0090, B:15:0x009a, B:18:0x00a5, B:23:0x00cc, B:25:0x00e6, B:36:0x010b, B:38:0x0112, B:40:0x011a, B:41:0x012c, B:43:0x0137, B:47:0x005d, B:49:0x0061, B:53:0x006c, B:55:0x0070, B:57:0x0154, B:59:0x0160, B:61:0x0168, B:65:0x012a, B:66:0x00f5, B:72:0x0036, B:77:0x0055), top: B:2:0x0014, outer: #0 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x006e -> B:10:0x008b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x0086 -> B:9:0x0089). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C0900B c0900b;
        C5455v c5455v;
        Object m15530b;
        Object obj2;
        C9264d6 c9264d6;
        C9244b6 c9244b6;
        EnumC2975a enumC2975a;
        InterfaceC5122Z interfaceC5122Z;
        ArrayList m2317c1;
        int i8 = 1;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        int i9 = this.f42245r;
        C0900B c0900b2 = C0900B.f3255a;
        C9132P2 c9132p2 = this.f42247t;
        InterfaceC5122Z interfaceC5122Z2 = this.f42252y;
        InterfaceC5122Z interfaceC5122Z3 = this.f42251x;
        int i10 = 2;
        InterfaceC5122Z interfaceC5122Z4 = this.f42250w;
        InterfaceC5122Z interfaceC5122Z5 = this.f42249v;
        try {
            try {
                try {
                    if (i9 == 0) {
                        AbstractC4759u.m7881Y(obj);
                        Integer num = (Integer) interfaceC5122Z5.getValue();
                        if (num == null) {
                            return c0900b2;
                        }
                        int intValue = num.intValue();
                        interfaceC5122Z4.setValue(Boolean.TRUE);
                        interfaceC5122Z3.setValue(Boolean.FALSE);
                        C5455v c5455v2 = new C5455v();
                        c5455v2.f22111m = intValue;
                        c5455v = c5455v2;
                        c9244b6 = this.f42246s;
                        if (c9244b6 != null) {
                        }
                        C9314i6 c9314i6 = C9314i6.f39245a;
                        boolean booleanValue = ((Boolean) interfaceC5122Z2.getValue()).booleanValue();
                        int i11 = c5455v.f22111m;
                        this.f42244q = c5455v;
                        this.f42245r = i10;
                        m15530b = c9314i6.m15530b(c9132p2, booleanValue, i11, this);
                    } else {
                        if (i9 != 1) {
                            if (i9 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            c5455v = this.f42244q;
                            AbstractC4759u.m7881Y(obj);
                            m15530b = obj;
                            c9264d6 = (C9264d6) m15530b;
                            Integer num2 = c9264d6.f39047b;
                            if (num2 == null || num2.intValue() <= c5455v.f22111m) {
                                num2 = null;
                            }
                            interfaceC5122Z5.setValue(num2);
                            List list = c9264d6.f39046a;
                            boolean z8 = this.f42248u;
                            InterfaceC5122Z interfaceC5122Z6 = this.f42253z;
                            if (z8) {
                                ArrayList m2317c12 = AbstractC1147p.m2317c1((List) interfaceC5122Z6.getValue(), list);
                                HashSet hashSet = new HashSet();
                                m2317c1 = new ArrayList();
                                int size = m2317c12.size();
                                enumC2975a = enumC2975a2;
                                int i12 = 0;
                                while (i12 < size) {
                                    c0900b = c0900b2;
                                    try {
                                        Object obj3 = m2317c12.get(i12);
                                        int i13 = i12 + 1;
                                        InterfaceC5122Z interfaceC5122Z7 = interfaceC5122Z2;
                                        if (hashSet.add(new Integer(((C9132P2) obj3).f38350a))) {
                                            m2317c1.add(obj3);
                                        }
                                        i12 = i13;
                                        c0900b2 = c0900b;
                                        interfaceC5122Z2 = interfaceC5122Z7;
                                    } catch (Exception unused) {
                                        interfaceC5122Z3.setValue(Boolean.TRUE);
                                        return c0900b;
                                    }
                                }
                                c0900b = c0900b2;
                                interfaceC5122Z = interfaceC5122Z2;
                            } else {
                                enumC2975a = enumC2975a2;
                                c0900b = c0900b2;
                                interfaceC5122Z = interfaceC5122Z2;
                                m2317c1 = AbstractC1147p.m2317c1((List) interfaceC5122Z6.getValue(), list);
                            }
                            interfaceC5122Z6.setValue(m2317c1);
                            this.f42243A.setValue((z8 && ((Integer) interfaceC5122Z5.getValue()) == null) ? new Integer(((List) interfaceC5122Z6.getValue()).size()) : c9264d6.f39048c);
                            Integer num3 = (Integer) interfaceC5122Z5.getValue();
                            if (num3 != null) {
                                c5455v.f22111m = num3.intValue();
                                if (((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                                    c0900b2 = c0900b;
                                    enumC2975a2 = enumC2975a;
                                    interfaceC5122Z2 = interfaceC5122Z;
                                    i8 = 1;
                                    i10 = 2;
                                    c9244b6 = this.f42246s;
                                    if (c9244b6 != null) {
                                        this.f42244q = c5455v;
                                        this.f42245r = i8;
                                        obj2 = c9244b6.m15393a(this);
                                        if (obj2 == enumC2975a2) {
                                            return enumC2975a2;
                                        }
                                        c9264d6 = (C9264d6) obj2;
                                    }
                                    C9314i6 c9314i62 = C9314i6.f39245a;
                                    boolean booleanValue2 = ((Boolean) interfaceC5122Z2.getValue()).booleanValue();
                                    int i112 = c5455v.f22111m;
                                    this.f42244q = c5455v;
                                    this.f42245r = i10;
                                    m15530b = c9314i62.m15530b(c9132p2, booleanValue2, i112, this);
                                }
                            }
                            if (((Boolean) interfaceC5122Z.getValue()).booleanValue() && ((Integer) interfaceC5122Z5.getValue()) == null) {
                                C9314i6 c9314i63 = C9314i6.f39245a;
                                C9314i6.m15525a(c9132p2, (List) interfaceC5122Z6.getValue());
                            }
                            return c0900b;
                        }
                        c5455v = this.f42244q;
                        AbstractC4759u.m7881Y(obj);
                        obj2 = obj;
                        c9264d6 = (C9264d6) obj2;
                    }
                } finally {
                    interfaceC5122Z4.setValue(Boolean.FALSE);
                }
            } catch (CancellationException e3) {
                throw e3;
            }
        } catch (Exception unused2) {
            c0900b = c0900b2;
        }
    }
}
