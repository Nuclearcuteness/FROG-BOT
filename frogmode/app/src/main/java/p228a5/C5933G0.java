package p228a5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1148q;
import p059G6.C1326d;
import p091K4.C2078G0;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p194W5.AbstractC5427e;
import p195W6.C5457x;
import p273f5.C7261g0;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7631D;
import p437y4.C12221l1;

/* renamed from: a5.G0 */
/* loaded from: classes3.dex */
public final class C5933G0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public int f23447A;

    /* renamed from: B */
    public final /* synthetic */ ArrayList f23448B;

    /* renamed from: C */
    public final /* synthetic */ C7261g0 f23449C;

    /* renamed from: D */
    public final /* synthetic */ C5457x f23450D;

    /* renamed from: E */
    public final /* synthetic */ C5945M0 f23451E;

    /* renamed from: F */
    public final /* synthetic */ C1326d f23452F;

    /* renamed from: q */
    public InterfaceC5042c f23453q;

    /* renamed from: r */
    public C5457x f23454r;

    /* renamed from: s */
    public List f23455s;

    /* renamed from: t */
    public C5945M0 f23456t;

    /* renamed from: u */
    public List f23457u;

    /* renamed from: v */
    public Iterator f23458v;

    /* renamed from: w */
    public List f23459w;

    /* renamed from: x */
    public int f23460x;

    /* renamed from: y */
    public int f23461y;

    /* renamed from: z */
    public long f23462z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5933G0(ArrayList arrayList, C7261g0 c7261g0, C5457x c5457x, C5945M0 c5945m0, C1326d c1326d, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f23448B = arrayList;
        this.f23449C = c7261g0;
        this.f23450D = c5457x;
        this.f23451E = c5945m0;
        this.f23452F = c1326d;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5933G0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C5933G0(this.f23448B, this.f23449C, this.f23450D, this.f23451E, this.f23452F, interfaceC2717d);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01f8  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x01e8 -> B:7:0x01ed). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        char c6;
        char c8;
        List list;
        C5945M0 c5945m0;
        List list2;
        InterfaceC5042c interfaceC5042c;
        C5457x c5457x;
        int i8;
        Iterator it;
        char c9;
        char c10;
        List list3;
        Iterator it2;
        long j8;
        InterfaceC5042c interfaceC5042c2;
        int i9;
        C5457x c5457x2;
        int i10;
        List list4;
        Object obj2;
        C5946N c5946n;
        List list5;
        List list6;
        int i11 = 2;
        int i12 = 1;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i13 = this.f23447A;
        if (i13 == 0) {
            c6 = 0;
            c8 = 3;
            AbstractC4759u.m7881Y(obj);
            ArrayList arrayList = this.f23448B;
            Iterator it3 = arrayList.iterator();
            C7261g0 c7261g0 = this.f23449C;
            C5457x c5457x3 = this.f23450D;
            list = this.f23452F;
            c5945m0 = this.f23451E;
            list2 = arrayList;
            interfaceC5042c = c7261g0;
            c5457x = c5457x3;
            i8 = 0;
            it = it3;
            if (it.hasNext()) {
            }
        } else {
            if (i13 == 1) {
                c6 = 0;
                c8 = 3;
                int i14 = this.f23461y;
                i10 = this.f23460x;
                List list7 = this.f23459w;
                it = this.f23458v;
                list = this.f23457u;
                c5945m0 = this.f23456t;
                List list8 = this.f23455s;
                c5457x = this.f23454r;
                interfaceC5042c = this.f23453q;
                AbstractC4759u.m7881Y(obj);
                i9 = i14;
                list6 = list8;
                list5 = list7;
                long nanoTime = System.nanoTime();
                C12221l1 c12221l1 = c5945m0.f23519b;
                this.f23453q = interfaceC5042c;
                this.f23454r = c5457x;
                c10 = 1;
                this.f23455s = list6;
                this.f23456t = c5945m0;
                this.f23457u = list;
                this.f23458v = it;
                this.f23459w = list5;
                this.f23460x = i10;
                this.f23461y = i9;
                this.f23462z = nanoTime;
                this.f23447A = i11;
                c9 = 2;
                List list9 = list6;
                obj2 = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2078G0(c12221l1.f51588a, list5, null), this);
                if (obj2 != enumC2975a) {
                }
                return enumC2975a;
            }
            if (i13 == 2) {
                j8 = this.f23462z;
                i9 = this.f23461y;
                int i15 = this.f23460x;
                List list10 = this.f23459w;
                it2 = this.f23458v;
                list3 = this.f23457u;
                C5945M0 c5945m02 = this.f23456t;
                List list11 = this.f23455s;
                c6 = 0;
                C5457x c5457x4 = this.f23454r;
                c8 = 3;
                InterfaceC5042c interfaceC5042c3 = this.f23453q;
                AbstractC4759u.m7881Y(obj);
                c5457x2 = c5457x4;
                interfaceC5042c2 = interfaceC5042c3;
                i10 = i15;
                list4 = list10;
                c5945m0 = c5945m02;
                list2 = list11;
                c10 = 1;
                c9 = 2;
                obj2 = obj;
                List list12 = (List) obj2;
                list3.addAll(list12);
                C3057n0 c3057n0 = C3057n0.f11008a;
                int i16 = i9 + 1;
                List list13 = list4;
                C0911j c0911j = new C0911j("batch", new Integer(i16));
                C0911j c0911j2 = new C0911j("batches", new Integer(list2.size()));
                C0911j c0911j3 = new C0911j("requested", new Integer(list13.size()));
                C0911j c0911j4 = new C0911j("matched", new Integer(list12.size()));
                C0911j c0911j5 = new C0911j("durationMs", new Long((System.nanoTime() - j8) / 1000000));
                C0911j[] c0911jArr = new C0911j[5];
                c0911jArr[c6] = c0911j;
                c0911jArr[c10] = c0911j2;
                c0911jArr[c9] = c0911j3;
                c0911jArr[c8] = c0911j4;
                c0911jArr[4] = c0911j5;
                C3057n0.m5402f(c3057n0, "mal_import", "matching.batch_completed", AbstractC1125G.m2226e0(c0911jArr), 8);
                c5946n = new C5946N((EnumC5948O) c5457x2.f22113m, i16, list2.size());
                this.f23453q = interfaceC5042c2;
                this.f23454r = c5457x2;
                this.f23455s = list2;
                this.f23456t = c5945m0;
                this.f23457u = list3;
                this.f23458v = it2;
                this.f23459w = null;
                this.f23460x = i10;
                this.f23447A = 3;
                if (AbstractC5427e.m8918c(interfaceC5042c2, c5946n, this) != enumC2975a) {
                }
                return enumC2975a;
            }
            if (i13 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i17 = this.f23460x;
            it = this.f23458v;
            list = this.f23457u;
            c5945m0 = this.f23456t;
            list2 = this.f23455s;
            c5457x = this.f23454r;
            interfaceC5042c = this.f23453q;
            AbstractC4759u.m7881Y(obj);
            i8 = i17;
            c6 = 0;
            i11 = 2;
            i12 = 1;
            c8 = 3;
            if (it.hasNext()) {
                Object next = it.next();
                int i18 = i8 + 1;
                if (i8 < 0) {
                    AbstractC1148q.m2353p0();
                    throw null;
                }
                List list14 = (List) next;
                C5946N c5946n2 = new C5946N((EnumC5948O) c5457x.f22113m, i8, list2.size());
                this.f23453q = interfaceC5042c;
                this.f23454r = c5457x;
                this.f23455s = list2;
                this.f23456t = c5945m0;
                this.f23457u = list;
                this.f23458v = it;
                this.f23459w = list14;
                this.f23460x = i18;
                this.f23461y = i8;
                this.f23447A = i12;
                if (AbstractC5427e.m8918c(interfaceC5042c, c5946n2, this) != enumC2975a) {
                    i9 = i8;
                    list6 = list2;
                    list5 = list14;
                    i10 = i18;
                    long nanoTime2 = System.nanoTime();
                    C12221l1 c12221l12 = c5945m0.f23519b;
                    this.f23453q = interfaceC5042c;
                    this.f23454r = c5457x;
                    c10 = 1;
                    this.f23455s = list6;
                    this.f23456t = c5945m0;
                    this.f23457u = list;
                    this.f23458v = it;
                    this.f23459w = list5;
                    this.f23460x = i10;
                    this.f23461y = i9;
                    this.f23462z = nanoTime2;
                    this.f23447A = i11;
                    c9 = 2;
                    List list92 = list6;
                    obj2 = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2078G0(c12221l12.f51588a, list5, null), this);
                    if (obj2 != enumC2975a) {
                        list4 = list5;
                        c5457x2 = c5457x;
                        interfaceC5042c2 = interfaceC5042c;
                        list2 = list92;
                        it2 = it;
                        list3 = list;
                        j8 = nanoTime2;
                        List list122 = (List) obj2;
                        list3.addAll(list122);
                        C3057n0 c3057n02 = C3057n0.f11008a;
                        int i162 = i9 + 1;
                        List list132 = list4;
                        C0911j c0911j6 = new C0911j("batch", new Integer(i162));
                        C0911j c0911j22 = new C0911j("batches", new Integer(list2.size()));
                        C0911j c0911j32 = new C0911j("requested", new Integer(list132.size()));
                        C0911j c0911j42 = new C0911j("matched", new Integer(list122.size()));
                        C0911j c0911j52 = new C0911j("durationMs", new Long((System.nanoTime() - j8) / 1000000));
                        C0911j[] c0911jArr2 = new C0911j[5];
                        c0911jArr2[c6] = c0911j6;
                        c0911jArr2[c10] = c0911j22;
                        c0911jArr2[c9] = c0911j32;
                        c0911jArr2[c8] = c0911j42;
                        c0911jArr2[4] = c0911j52;
                        C3057n0.m5402f(c3057n02, "mal_import", "matching.batch_completed", AbstractC1125G.m2226e0(c0911jArr2), 8);
                        c5946n = new C5946N((EnumC5948O) c5457x2.f22113m, i162, list2.size());
                        this.f23453q = interfaceC5042c2;
                        this.f23454r = c5457x2;
                        this.f23455s = list2;
                        this.f23456t = c5945m0;
                        this.f23457u = list3;
                        this.f23458v = it2;
                        this.f23459w = null;
                        this.f23460x = i10;
                        this.f23447A = 3;
                        if (AbstractC5427e.m8918c(interfaceC5042c2, c5946n, this) != enumC2975a) {
                            i8 = i10;
                            it = it2;
                            list = list3;
                            c5457x = c5457x2;
                            interfaceC5042c = interfaceC5042c2;
                            i11 = 2;
                            i12 = 1;
                            c8 = 3;
                            if (it.hasNext()) {
                                return C0900B.f3255a;
                            }
                        }
                    }
                }
                return enumC2975a;
            }
        }
    }
}
