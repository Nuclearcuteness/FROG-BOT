package p320k5;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import p050F6.C1144m;
import p050F6.C1157z;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5046g;
import p195W6.AbstractC5444k;

/* renamed from: k5.b6 */
/* loaded from: classes3.dex */
public final class C9244b6 {

    /* renamed from: a */
    public final C9132P2 f38970a;

    /* renamed from: b */
    public final InterfaceC5046g f38971b;

    /* renamed from: c */
    public Integer f38972c;

    /* renamed from: d */
    public Integer f38973d;

    /* renamed from: e */
    public int f38974e;

    /* renamed from: f */
    public int f38975f;

    /* renamed from: g */
    public final C1144m f38976g;

    /* renamed from: h */
    public final LinkedHashSet f38977h;

    /* renamed from: i */
    public final LinkedHashSet f38978i;

    public C9244b6(C9132P2 c9132p2) {
        C9224Z5 c9224z5 = new C9224Z5(4, 0, C9314i6.class, C9314i6.f39245a, "collection", "collection(Lcom/frogmode/skeleton/Item;ZILkotlin/coroutines/Continuation;)Ljava/lang/Object;");
        this.f38970a = c9132p2;
        this.f38971b = c9224z5;
        this.f38972c = 0;
        this.f38973d = 0;
        this.f38976g = new C1144m();
        this.f38977h = new LinkedHashSet();
        this.f38978i = new LinkedHashSet();
    }

    /* JADX WARN: Code restructure failed: missing block: B:73:0x00d8, code lost:
    
        if (r1 == r3) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0150, code lost:
    
        if (r1 == r3) goto L63;
     */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0052  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:63:0x00d8 -> B:46:0x00dc). Please report as a decompilation issue!!! */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15393a(AbstractC3097c abstractC3097c) {
        C9234a6 c9234a6;
        int i8;
        Integer num;
        Integer num2;
        Integer num3;
        if (abstractC3097c instanceof C9234a6) {
            c9234a6 = (C9234a6) abstractC3097c;
            int i9 = c9234a6.f38923t;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c9234a6.f38923t = i9 - Integer.MIN_VALUE;
                Object obj = c9234a6.f38921r;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c9234a6.f38923t;
                LinkedHashSet linkedHashSet = this.f38978i;
                int i10 = 2;
                C9132P2 c9132p2 = this.f38970a;
                InterfaceC5046g interfaceC5046g = this.f38971b;
                C1144m c1144m = this.f38976g;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    Integer num4 = this.f38972c;
                    if (num4 != null) {
                        Boolean bool = Boolean.FALSE;
                        c9234a6.f38919p = num4;
                        c9234a6.f38923t = 1;
                        Object mo358l = interfaceC5046g.mo358l(c9132p2, bool, num4, c9234a6);
                        if (mo358l != enumC2975a) {
                            num = num4;
                            obj = mo358l;
                        }
                        return enumC2975a;
                    }
                    if (c1144m.isEmpty()) {
                    }
                    return enumC2975a;
                }
                if (i8 != 1) {
                    if (i8 != 2) {
                        if (i8 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC4759u.m7881Y(obj);
                        C9264d6 c9264d6 = (C9264d6) obj;
                        List list = c9264d6.f39046a;
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : list) {
                            C9132P2 c9132p22 = (C9132P2) obj2;
                            C9042F2 c9042f2 = C9042F2.f37831a;
                            if (AbstractC5444k.m9023c(C9042F2.m15150l(c9132p22.f38367r), C9042F2.m15150l(c9132p2.f38352c)) && linkedHashSet.add(new Integer(c9132p22.f38350a))) {
                                arrayList.add(obj2);
                            }
                        }
                        Integer num5 = c9264d6.f39047b;
                        if (num5 == null || num5.intValue() <= this.f38974e) {
                            num5 = null;
                        }
                        if (num5 == null) {
                            c1144m.removeFirst();
                            this.f38974e = 0;
                        } else {
                            this.f38974e = num5.intValue();
                        }
                        boolean z8 = (c1144m.isEmpty() && this.f38973d == null) ? false : true;
                        if (z8) {
                            int i11 = this.f38975f + 1;
                            this.f38975f = i11;
                            num3 = new Integer(i11);
                        } else {
                            num3 = null;
                        }
                        return new C9264d6(num3, z8 ? null : new Integer(linkedHashSet.size()), arrayList);
                    }
                    int intValue = c9234a6.f38920q;
                    AbstractC4759u.m7881Y(obj);
                    C9264d6 c9264d62 = (C9264d6) obj;
                    List list2 = c9264d62.f39046a;
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj3 : list2) {
                        if (this.f38977h.add(new Integer(((C9132P2) obj3).f38350a))) {
                            arrayList2.add(obj3);
                        }
                    }
                    c1144m.addAll(arrayList2);
                    Integer num6 = c9264d62.f39047b;
                    if (num6 == null || num6.intValue() <= intValue) {
                        num6 = null;
                    }
                    this.f38973d = num6;
                    i10 = 2;
                    if (c1144m.isEmpty()) {
                        Integer num7 = this.f38973d;
                        if (num7 == null) {
                            return new C9264d6(null, new Integer(linkedHashSet.size()), C1157z.f3959m);
                        }
                        intValue = num7.intValue();
                        Boolean bool2 = Boolean.TRUE;
                        Integer num8 = new Integer(intValue);
                        c9234a6.f38920q = intValue;
                        c9234a6.f38923t = i10;
                        obj = interfaceC5046g.mo358l(c9132p2, bool2, num8, c9234a6);
                    } else {
                        C9132P2 c9132p23 = (C9132P2) c1144m.first();
                        Boolean bool3 = Boolean.FALSE;
                        Integer num9 = new Integer(this.f38974e);
                        c9234a6.f38923t = 3;
                        obj = interfaceC5046g.mo358l(c9132p23, bool3, num9, c9234a6);
                    }
                    return enumC2975a;
                }
                num = c9234a6.f38919p;
                AbstractC4759u.m7881Y(obj);
                C9264d6 c9264d63 = (C9264d6) obj;
                num2 = c9264d63.f39047b;
                if (num2 != null || num2.intValue() <= num.intValue()) {
                    num2 = null;
                }
                this.f38972c = num2;
                List list3 = c9264d63.f39046a;
                ArrayList arrayList3 = new ArrayList();
                for (Object obj4 : list3) {
                    if (linkedHashSet.add(new Integer(((C9132P2) obj4).f38350a))) {
                        arrayList3.add(obj4);
                    }
                }
                int i12 = this.f38975f + 1;
                this.f38975f = i12;
                return new C9264d6(new Integer(i12), null, arrayList3);
            }
        }
        c9234a6 = new C9234a6(this, abstractC3097c);
        Object obj5 = c9234a6.f38921r;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c9234a6.f38923t;
        LinkedHashSet linkedHashSet2 = this.f38978i;
        int i102 = 2;
        C9132P2 c9132p24 = this.f38970a;
        InterfaceC5046g interfaceC5046g2 = this.f38971b;
        C1144m c1144m2 = this.f38976g;
        if (i8 != 0) {
        }
        C9264d6 c9264d632 = (C9264d6) obj5;
        num2 = c9264d632.f39047b;
        if (num2 != null) {
        }
        num2 = null;
        this.f38972c = num2;
        List list32 = c9264d632.f39046a;
        ArrayList arrayList32 = new ArrayList();
        while (r1.hasNext()) {
        }
        int i122 = this.f38975f + 1;
        this.f38975f = i122;
        return new C9264d6(new Integer(i122), null, arrayList32);
    }
}
