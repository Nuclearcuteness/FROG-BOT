package p050F6;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3102h;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p259d7.C6903n;

/* renamed from: F6.M */
/* loaded from: classes3.dex */
public final class C1131M extends AbstractC3102h implements InterfaceC5044e {

    /* renamed from: o */
    public Object f3929o;

    /* renamed from: p */
    public Iterator f3930p;

    /* renamed from: q */
    public int f3931q;

    /* renamed from: r */
    public int f3932r;

    /* renamed from: s */
    public /* synthetic */ InterfaceC2717d f3933s;

    /* renamed from: t */
    public final /* synthetic */ int f3934t;

    /* renamed from: u */
    public final /* synthetic */ int f3935u;

    /* renamed from: v */
    public final /* synthetic */ Iterator f3936v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1131M(int i8, int i9, Iterator it, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f3934t = i8;
        this.f3935u = i9;
        this.f3936v = it;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C1131M) mo4m((InterfaceC2717d) obj2, (C6903n) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C1131M c1131m = new C1131M(this.f3934t, this.f3935u, this.f3936v, interfaceC2717d);
        c1131m.f3933s = (InterfaceC2717d) obj;
        return c1131m;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ab  */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        int i8;
        C1129K c1129k;
        C6903n c6903n;
        Iterator it;
        ArrayList arrayList;
        C6903n c6903n2;
        Iterator it2;
        int i9;
        C1129K c1129k2;
        C6903n c6903n3;
        Object[] array;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i10 = this.f3932r;
        int i11 = this.f3935u;
        int i12 = this.f3934t;
        if (i10 != 0) {
            if (i10 == 1) {
                i9 = this.f3931q;
                it2 = this.f3930p;
                c6903n2 = (C6903n) this.f3933s;
                AbstractC4759u.m7881Y(obj);
                arrayList = new ArrayList(i12);
                i8 = i9;
                while (it2.hasNext()) {
                    Object next = it2.next();
                    if (i9 > 0) {
                        i9--;
                    } else {
                        arrayList.add(next);
                        if (arrayList.size() == i12) {
                            this.f3933s = c6903n2;
                            this.f3929o = arrayList;
                            this.f3930p = it2;
                            this.f3931q = i8;
                            this.f3932r = 1;
                            c6903n2.m12197d(arrayList, this);
                            EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
                            return enumC2975a;
                        }
                    }
                }
                if (!arrayList.isEmpty()) {
                    this.f3933s = null;
                    this.f3929o = null;
                    this.f3930p = null;
                    this.f3932r = 2;
                    c6903n2.m12197d(arrayList, this);
                    EnumC2975a enumC2975a3 = EnumC2975a.f10724m;
                    return enumC2975a;
                }
                return C0900B.f3255a;
            }
            if (i10 != 2) {
                if (i10 == 3) {
                    it = this.f3930p;
                    c1129k = (C1129K) this.f3929o;
                    c6903n = (C6903n) this.f3933s;
                    AbstractC4759u.m7881Y(obj);
                    c1129k.m2239h(i11);
                    while (it.hasNext()) {
                        Object next2 = it.next();
                        int mo2237a = c1129k.mo2237a();
                        int i13 = c1129k.f3926n;
                        if (mo2237a == i13) {
                            throw new IllegalStateException("ring buffer is full");
                        }
                        int i14 = c1129k.f3927o;
                        int i15 = c1129k.f3928p;
                        Object[] objArr = c1129k.f3925m;
                        objArr[(i14 + i15) % i13] = next2;
                        c1129k.f3928p = i15 + 1;
                        if (c1129k.mo2237a() == i13) {
                            if (c1129k.f3928p >= i12) {
                                ArrayList arrayList2 = new ArrayList(c1129k);
                                this.f3933s = c6903n;
                                this.f3929o = c1129k;
                                this.f3930p = it;
                                this.f3932r = 3;
                                c6903n.m12197d(arrayList2, this);
                                EnumC2975a enumC2975a4 = EnumC2975a.f10724m;
                                return enumC2975a;
                            }
                            int i16 = i13 + (i13 >> 1) + 1;
                            if (i16 > i12) {
                                i16 = i12;
                            }
                            if (c1129k.f3927o == 0) {
                                array = Arrays.copyOf(objArr, i16);
                                AbstractC5444k.m9027g(array, "copyOf(...)");
                            } else {
                                array = c1129k.toArray(new Object[i16]);
                            }
                            c1129k = new C1129K(c1129k.f3928p, array);
                        }
                    }
                    c1129k2 = c1129k;
                    c6903n3 = c6903n;
                    if (c1129k2.f3928p > i11) {
                    }
                } else {
                    if (i10 == 4) {
                        c1129k2 = (C1129K) this.f3929o;
                        c6903n3 = (C6903n) this.f3933s;
                        AbstractC4759u.m7881Y(obj);
                        c1129k2.m2239h(i11);
                        if (c1129k2.f3928p > i11) {
                            ArrayList arrayList3 = new ArrayList(c1129k2);
                            this.f3933s = c6903n3;
                            this.f3929o = c1129k2;
                            this.f3930p = null;
                            this.f3932r = 4;
                            c6903n3.m12197d(arrayList3, this);
                            EnumC2975a enumC2975a5 = EnumC2975a.f10724m;
                            return enumC2975a;
                        }
                        if (!c1129k2.isEmpty()) {
                            this.f3933s = null;
                            this.f3929o = null;
                            this.f3930p = null;
                            this.f3932r = 5;
                            c6903n3.m12197d(c1129k2, this);
                            EnumC2975a enumC2975a6 = EnumC2975a.f10724m;
                            return enumC2975a;
                        }
                        return C0900B.f3255a;
                    }
                    if (i10 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
            }
            AbstractC4759u.m7881Y(obj);
            return C0900B.f3255a;
        }
        AbstractC4759u.m7881Y(obj);
        C6903n c6903n4 = (C6903n) this.f3933s;
        int i17 = i12 <= 1024 ? i12 : 1024;
        i8 = i11 - i12;
        Iterator it3 = this.f3936v;
        if (i8 >= 0) {
            arrayList = new ArrayList(i17);
            c6903n2 = c6903n4;
            it2 = it3;
            i9 = 0;
            while (it2.hasNext()) {
            }
            if (!arrayList.isEmpty()) {
            }
            return C0900B.f3255a;
        }
        c1129k = new C1129K(0, new Object[i17]);
        c6903n = c6903n4;
        it = it3;
        while (it.hasNext()) {
        }
        c1129k2 = c1129k;
        c6903n3 = c6903n;
        if (c1129k2.f3928p > i11) {
        }
    }
}
