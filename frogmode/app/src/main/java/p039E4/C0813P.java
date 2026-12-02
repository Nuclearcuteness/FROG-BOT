package p039E4;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p091K4.AbstractC2209P5;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p266e7.C7047n;
import p293h7.InterfaceC7631D;
import p333m0.AbstractC10102f;
import p437y4.C12221l1;
import p446z4.EnumC12436d;

/* renamed from: E4.P */
/* loaded from: classes3.dex */
public final class C0813P extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public Set f2932q;

    /* renamed from: r */
    public EnumC12436d f2933r;

    /* renamed from: s */
    public Iterator f2934s;

    /* renamed from: t */
    public C0844k0 f2935t;

    /* renamed from: u */
    public int f2936u;

    /* renamed from: v */
    public /* synthetic */ Object f2937v;

    /* renamed from: w */
    public final /* synthetic */ C0838h0 f2938w;

    /* renamed from: x */
    public final /* synthetic */ EnumC12436d f2939x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0813P(C0838h0 c0838h0, EnumC12436d enumC12436d, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f2938w = c0838h0;
        this.f2939x = enumC12436d;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C0813P) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C0813P c0813p = new C0813P(this.f2938w, this.f2939x, interfaceC2717d);
        c0813p.f2937v = obj;
        return c0813p;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x00c9 A[Catch: all -> 0x0071, TryCatch #0 {all -> 0x0071, blocks: (B:9:0x00c5, B:11:0x00c9, B:12:0x00e2, B:16:0x0084, B:18:0x008a, B:32:0x0113, B:34:0x012c, B:37:0x015b, B:39:0x0182, B:42:0x0137, B:43:0x013d, B:45:0x0143, B:48:0x0150, B:54:0x0155, B:55:0x0158, B:14:0x00e8, B:62:0x00c1, B:67:0x0041, B:69:0x0056, B:72:0x006d, B:77:0x0074, B:7:0x0020, B:21:0x009b, B:23:0x009f, B:27:0x00bb, B:28:0x00c0), top: B:2:0x000c, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00e8 A[Catch: all -> 0x0071, TryCatch #0 {all -> 0x0071, blocks: (B:9:0x00c5, B:11:0x00c9, B:12:0x00e2, B:16:0x0084, B:18:0x008a, B:32:0x0113, B:34:0x012c, B:37:0x015b, B:39:0x0182, B:42:0x0137, B:43:0x013d, B:45:0x0143, B:48:0x0150, B:54:0x0155, B:55:0x0158, B:14:0x00e8, B:62:0x00c1, B:67:0x0041, B:69:0x0056, B:72:0x006d, B:77:0x0074, B:7:0x0020, B:21:0x009b, B:23:0x009f, B:27:0x00bb, B:28:0x00c0), top: B:2:0x000c, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x008a A[Catch: all -> 0x0071, TRY_LEAVE, TryCatch #0 {all -> 0x0071, blocks: (B:9:0x00c5, B:11:0x00c9, B:12:0x00e2, B:16:0x0084, B:18:0x008a, B:32:0x0113, B:34:0x012c, B:37:0x015b, B:39:0x0182, B:42:0x0137, B:43:0x013d, B:45:0x0143, B:48:0x0150, B:54:0x0155, B:55:0x0158, B:14:0x00e8, B:62:0x00c1, B:67:0x0041, B:69:0x0056, B:72:0x006d, B:77:0x0074, B:7:0x0020, B:21:0x009b, B:23:0x009f, B:27:0x00bb, B:28:0x00c0), top: B:2:0x000c, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0182 A[Catch: all -> 0x0071, TRY_LEAVE, TryCatch #0 {all -> 0x0071, blocks: (B:9:0x00c5, B:11:0x00c9, B:12:0x00e2, B:16:0x0084, B:18:0x008a, B:32:0x0113, B:34:0x012c, B:37:0x015b, B:39:0x0182, B:42:0x0137, B:43:0x013d, B:45:0x0143, B:48:0x0150, B:54:0x0155, B:55:0x0158, B:14:0x00e8, B:62:0x00c1, B:67:0x0041, B:69:0x0056, B:72:0x006d, B:77:0x0074, B:7:0x0020, B:21:0x009b, B:23:0x009f, B:27:0x00bb, B:28:0x00c0), top: B:2:0x000c, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0143 A[Catch: all -> 0x0071, TryCatch #0 {all -> 0x0071, blocks: (B:9:0x00c5, B:11:0x00c9, B:12:0x00e2, B:16:0x0084, B:18:0x008a, B:32:0x0113, B:34:0x012c, B:37:0x015b, B:39:0x0182, B:42:0x0137, B:43:0x013d, B:45:0x0143, B:48:0x0150, B:54:0x0155, B:55:0x0158, B:14:0x00e8, B:62:0x00c1, B:67:0x0041, B:69:0x0056, B:72:0x006d, B:77:0x0074, B:7:0x0020, B:21:0x009b, B:23:0x009f, B:27:0x00bb, B:28:0x00c0), top: B:2:0x000c, inners: #1 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x00b6 -> B:8:0x00b9). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x00c1 -> B:9:0x00c5). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        InterfaceC7631D interfaceC7631D;
        Iterator it;
        EnumC12436d enumC12436d;
        Set set;
        Object m7903z;
        Iterable iterable;
        Iterator it2;
        int i8;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i9 = this.f2936u;
        C0900B c0900b = C0900B.f3255a;
        EnumC12436d enumC12436d2 = this.f2939x;
        try {
            if (i9 == 0) {
                AbstractC4759u.m7881Y(obj);
                InterfaceC7631D interfaceC7631D2 = (InterfaceC7631D) this.f2937v;
                if (C0814Q.f2944e.m17200e()) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    ArrayList arrayList = this.f2938w.f3000a;
                    ArrayList arrayList2 = new ArrayList();
                    int size = arrayList.size();
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj2 = arrayList.get(i10);
                        i10++;
                        if (!C0814Q.f2945f.contains(new Integer(((C0844k0) obj2).f3009a))) {
                            arrayList2.add(obj2);
                        }
                    }
                    interfaceC7631D = interfaceC7631D2;
                    it = AbstractC1147p.m2326l1(arrayList2, 20).iterator();
                    enumC12436d = enumC12436d2;
                    set = linkedHashSet;
                    while (it.hasNext()) {
                    }
                    C0814Q.f2940a.m1875b(set);
                    C3057n0 c3057n0 = C3057n0.f11008a;
                    String str = enumC12436d2.f52431m;
                    int size2 = set.size();
                    iterable = (Iterable) C0814Q.f2946g.getValue();
                    if (iterable instanceof Collection) {
                    }
                    it2 = iterable.iterator();
                    int i11 = 0;
                    while (it2.hasNext()) {
                    }
                    i8 = i11;
                    c3057n0.m5415e(str + " local watched delivered titles=" + size2 + " outstanding=" + i8);
                    if (!set.isEmpty()) {
                    }
                    C0814Q.f2944e.m17201f(null);
                }
                return c0900b;
            }
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C0844k0 c0844k0 = this.f2935t;
            it = this.f2934s;
            enumC12436d = this.f2933r;
            set = this.f2932q;
            interfaceC7631D = (InterfaceC7631D) this.f2937v;
            try {
                AbstractC4759u.m7881Y(obj);
            } catch (Throwable th) {
                m7903z = AbstractC4759u.m7903z(th);
            }
            m7903z = c0900b;
            if (!(m7903z instanceof C0913l)) {
                set.add(new Integer(c0844k0.f3009a));
                C0812O c0812o = C0812O.f2913a;
                C0812O.m1866w(c0844k0.f3009a, "COMPLETED");
            }
            Throwable m1988a = C0914m.m1988a(m7903z);
            if (m1988a != null) {
                C0814Q.f2945f.add(new Integer(c0844k0.f3009a));
                C3057n0.f11008a.m5419t(enumC12436d.f52431m + " local watched delivery failed id=" + c0844k0.f3009a, m1988a);
            }
            while (it.hasNext()) {
                c0844k0 = (C0844k0) it.next();
                C0814Q c0814q = C0814Q.f2940a;
                if (C0814Q.m1872g(c0844k0.f3009a)) {
                    C12221l1 c12221l1 = AbstractC10102f.f43269a;
                    if (c12221l1 == null) {
                        AbstractC5444k.m9032l("repository");
                        throw null;
                    }
                    int i12 = c0844k0.f3009a;
                    Integer num = c0844k0.f3014f;
                    this.f2937v = interfaceC7631D;
                    this.f2932q = set;
                    this.f2933r = enumC12436d;
                    this.f2934s = it;
                    this.f2935t = c0844k0;
                    this.f2936u = 1;
                    if (c12221l1.m19419X(i12, true, num, this) == enumC2975a) {
                        return enumC2975a;
                    }
                    m7903z = c0900b;
                    if (!(m7903z instanceof C0913l)) {
                    }
                    Throwable m1988a2 = C0914m.m1988a(m7903z);
                    if (m1988a2 != null) {
                    }
                    while (it.hasNext()) {
                    }
                }
            }
            C0814Q.f2940a.m1875b(set);
            C3057n0 c3057n02 = C3057n0.f11008a;
            String str2 = enumC12436d2.f52431m;
            int size22 = set.size();
            iterable = (Iterable) C0814Q.f2946g.getValue();
            if ((iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                it2 = iterable.iterator();
                int i112 = 0;
                while (it2.hasNext()) {
                    int i13 = ((C0844k0) it2.next()).f3009a;
                    C7047n c7047n = AbstractC2209P5.f8035a;
                    if (i13 >= 0 && (i112 = i112 + 1) < 0) {
                        AbstractC1148q.m2352o0();
                        throw null;
                    }
                }
                i8 = i112;
            } else {
                i8 = 0;
            }
            c3057n02.m5415e(str2 + " local watched delivered titles=" + size22 + " outstanding=" + i8);
            if (!set.isEmpty()) {
                C0812O.f2913a.m1868q(true);
            }
            C0814Q.f2944e.m17201f(null);
            return c0900b;
        } catch (Throwable th2) {
            C0814Q.f2944e.m17201f(null);
            throw th2;
        }
    }
}
