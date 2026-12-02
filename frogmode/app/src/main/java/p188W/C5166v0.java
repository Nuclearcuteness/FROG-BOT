package p188W;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5045f;
import p206Y.C5709f;
import p384s.AbstractC10816G;
import p384s.C10812C;

/* renamed from: W.v0 */
/* loaded from: classes.dex */
public final class C5166v0 extends AbstractC3103i implements InterfaceC5045f {

    /* renamed from: A */
    public final /* synthetic */ C5168w0 f20821A;

    /* renamed from: q */
    public List f20822q;

    /* renamed from: r */
    public List f20823r;

    /* renamed from: s */
    public List f20824s;

    /* renamed from: t */
    public C10812C f20825t;

    /* renamed from: u */
    public C10812C f20826u;

    /* renamed from: v */
    public C10812C f20827v;

    /* renamed from: w */
    public Set f20828w;

    /* renamed from: x */
    public C10812C f20829x;

    /* renamed from: y */
    public int f20830y;

    /* renamed from: z */
    public /* synthetic */ InterfaceC5114V f20831z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5166v0(C5168w0 c5168w0, InterfaceC2717d interfaceC2717d) {
        super(3, interfaceC2717d);
        this.f20821A = c5168w0;
    }

    /* renamed from: s */
    public static final void m8631s(C5168w0 c5168w0, List list, List list2, List list3, C10812C c10812c, C10812C c10812c2, C10812C c10812c3, C10812C c10812c4) {
        char c6;
        long j8;
        long j9;
        synchronized (c5168w0.f20837b) {
            try {
                list.clear();
                list2.clear();
                int size = list3.size();
                for (int i8 = 0; i8 < size; i8++) {
                    C5165v c5165v = (C5165v) list3.get(i8);
                    c5165v.m8607a();
                    c5168w0.m8646G(c5165v);
                }
                list3.clear();
                Object[] objArr = c10812c.f46015b;
                long[] jArr = c10812c.f46014a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i9 = 0;
                    j8 = 255;
                    while (true) {
                        long j10 = jArr[i9];
                        c6 = 7;
                        j9 = -9187201950435737472L;
                        if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i10 = 8 - ((~(i9 - length)) >>> 31);
                            for (int i11 = 0; i11 < i10; i11++) {
                                if ((j10 & 255) < 128) {
                                    C5165v c5165v2 = (C5165v) objArr[(i9 << 3) + i11];
                                    c5165v2.m8607a();
                                    c5168w0.m8646G(c5165v2);
                                }
                                j10 >>= 8;
                            }
                            if (i10 != 8) {
                                break;
                            }
                        }
                        if (i9 == length) {
                            break;
                        } else {
                            i9++;
                        }
                    }
                } else {
                    c6 = 7;
                    j8 = 255;
                    j9 = -9187201950435737472L;
                }
                c10812c.m17352b();
                Object[] objArr2 = c10812c2.f46015b;
                long[] jArr2 = c10812c2.f46014a;
                int length2 = jArr2.length - 2;
                if (length2 >= 0) {
                    int i12 = 0;
                    while (true) {
                        long j11 = jArr2[i12];
                        if ((((~j11) << c6) & j11 & j9) != j9) {
                            int i13 = 8 - ((~(i12 - length2)) >>> 31);
                            for (int i14 = 0; i14 < i13; i14++) {
                                if ((j11 & j8) < 128) {
                                    ((C5165v) objArr2[(i12 << 3) + i14]).m8613g();
                                }
                                j11 >>= 8;
                            }
                            if (i13 != 8) {
                                break;
                            }
                        }
                        if (i12 == length2) {
                            break;
                        } else {
                            i12++;
                        }
                    }
                }
                c10812c2.m17352b();
                c10812c3.m17352b();
                Object[] objArr3 = c10812c4.f46015b;
                long[] jArr3 = c10812c4.f46014a;
                int length3 = jArr3.length - 2;
                if (length3 >= 0) {
                    int i15 = 0;
                    while (true) {
                        long j12 = jArr3[i15];
                        if ((((~j12) << c6) & j12 & j9) != j9) {
                            int i16 = 8 - ((~(i15 - length3)) >>> 31);
                            for (int i17 = 0; i17 < i16; i17++) {
                                if ((j12 & j8) < 128) {
                                    C5165v c5165v3 = (C5165v) objArr3[(i15 << 3) + i17];
                                    c5165v3.m8607a();
                                    c5168w0.m8646G(c5165v3);
                                }
                                j12 >>= 8;
                            }
                            if (i16 != 8) {
                                break;
                            }
                        }
                        if (i15 == length3) {
                            break;
                        } else {
                            i15++;
                        }
                    }
                }
                c10812c4.m17352b();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: t */
    public static final void m8632t(List list, C5168w0 c5168w0) {
        list.clear();
        synchronized (c5168w0.f20837b) {
            try {
                ArrayList arrayList = c5168w0.f20845j;
                int size = arrayList.size();
                for (int i8 = 0; i8 < size; i8++) {
                    list.add((AbstractC5118X) arrayList.get(i8));
                }
                c5168w0.f20845j.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        C5166v0 c5166v0 = new C5166v0(this.f20821A, (InterfaceC2717d) obj3);
        c5166v0.f20831z = (InterfaceC5114V) obj2;
        c5166v0.mo5p(C0900B.f3255a);
        return EnumC2975a.f10724m;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x009d A[DONT_GENERATE] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0103 -> B:6:0x010b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0111 -> B:7:0x0098). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        InterfaceC5114V interfaceC5114V;
        C10812C c10812c;
        C10812C c10812c2;
        List list;
        Set set;
        List list2;
        C10812C c10812c3;
        List list3;
        C10812C c10812c4;
        List list4;
        C10812C c10812c5;
        List list5;
        C10812C c10812c6;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f20830y;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            interfaceC5114V = this.f20831z;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            int i9 = AbstractC10816G.f46022a;
            c10812c = new C10812C();
            C10812C c10812c7 = new C10812C();
            C10812C c10812c8 = new C10812C();
            C5709f c5709f = new C5709f(c10812c8);
            c10812c2 = new C10812C();
            list = arrayList;
            set = c5709f;
            list2 = arrayList2;
            c10812c3 = c10812c8;
            list3 = arrayList3;
            c10812c4 = c10812c7;
            synchronized (this.f20821A.f20837b) {
            }
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C10812C c10812c9 = this.f20829x;
                set = this.f20828w;
                c10812c3 = this.f20827v;
                c10812c4 = this.f20826u;
                c10812c = this.f20825t;
                list3 = this.f20824s;
                list2 = this.f20823r;
                list = this.f20822q;
                InterfaceC5114V interfaceC5114V2 = this.f20831z;
                AbstractC4759u.m7881Y(obj);
                c10812c2 = c10812c9;
                interfaceC5114V = interfaceC5114V2;
                C5168w0.m8635q(this.f20821A);
                synchronized (this.f20821A.f20837b) {
                }
                C5168w0 c5168w0 = this.f20821A;
                this.f20831z = interfaceC5114V;
                this.f20822q = list;
                this.f20823r = list2;
                this.f20824s = list3;
                this.f20825t = c10812c;
                this.f20826u = c10812c4;
                this.f20827v = c10812c3;
                this.f20828w = set;
                this.f20829x = c10812c2;
                this.f20830y = 1;
                if (C5168w0.m8634p(c5168w0, this) != enumC2975a) {
                    List list6 = list;
                    c10812c5 = c10812c;
                    c10812c6 = c10812c2;
                    list4 = list3;
                    list5 = list6;
                    Set set2 = set;
                    C10812C c10812c10 = c10812c4;
                    C10812C c10812c11 = c10812c3;
                    if (C5168w0.m8638t(this.f20821A)) {
                        List list7 = list4;
                        c10812c2 = c10812c6;
                        c10812c = c10812c5;
                        list = list5;
                        list3 = list7;
                        c10812c3 = c10812c11;
                        c10812c4 = c10812c10;
                        set = set2;
                        synchronized (this.f20821A.f20837b) {
                        }
                    } else {
                        C5164u0 c5164u0 = new C5164u0(this.f20821A, c10812c11, c10812c6, list5, list2, c10812c5, list4, c10812c10, set2);
                        this.f20831z = interfaceC5114V;
                        this.f20822q = list5;
                        this.f20823r = list2;
                        this.f20824s = list4;
                        this.f20825t = c10812c5;
                        this.f20826u = c10812c10;
                        this.f20827v = c10812c11;
                        this.f20828w = set2;
                        this.f20829x = c10812c6;
                        this.f20830y = 2;
                        if (interfaceC5114V.mo3548O(c5164u0, this) != enumC2975a) {
                            List list8 = list4;
                            c10812c2 = c10812c6;
                            c10812c = c10812c5;
                            list = list5;
                            list3 = list8;
                            c10812c3 = c10812c11;
                            c10812c4 = c10812c10;
                            set = set2;
                            C5168w0.m8635q(this.f20821A);
                            synchronized (this.f20821A.f20837b) {
                            }
                        }
                    }
                }
                return enumC2975a;
            }
            C10812C c10812c12 = this.f20829x;
            set = this.f20828w;
            c10812c3 = this.f20827v;
            c10812c4 = this.f20826u;
            C10812C c10812c13 = this.f20825t;
            List list9 = this.f20824s;
            list2 = this.f20823r;
            List list10 = this.f20822q;
            InterfaceC5114V interfaceC5114V3 = this.f20831z;
            AbstractC4759u.m7881Y(obj);
            c10812c6 = c10812c12;
            interfaceC5114V = interfaceC5114V3;
            list4 = list9;
            list5 = list10;
            c10812c5 = c10812c13;
            Set set22 = set;
            C10812C c10812c102 = c10812c4;
            C10812C c10812c112 = c10812c3;
            if (C5168w0.m8638t(this.f20821A)) {
            }
        }
    }
}
