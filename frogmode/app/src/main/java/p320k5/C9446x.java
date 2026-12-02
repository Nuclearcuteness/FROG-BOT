package p320k5;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import p041E6.C0900B;
import p041E6.C0907f;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p050F6.AbstractC1154w;
import p050F6.C1157z;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p129P.AbstractC3487a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p241b7.C6433e;
import p241b7.C6434f;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p293h7.InterfaceC7641I;

/* renamed from: k5.x */
/* loaded from: classes3.dex */
public final class C9446x extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ EnumC9348m0 f39887A;

    /* renamed from: B */
    public final /* synthetic */ EnumC9257d f39888B;

    /* renamed from: q */
    public Object f39889q;

    /* renamed from: r */
    public Object f39890r;

    /* renamed from: s */
    public Object[] f39891s;

    /* renamed from: t */
    public int f39892t;

    /* renamed from: u */
    public int f39893u;

    /* renamed from: v */
    public int f39894v;

    /* renamed from: w */
    public /* synthetic */ Object f39895w;

    /* renamed from: x */
    public final /* synthetic */ int f39896x;

    /* renamed from: y */
    public final /* synthetic */ String f39897y;

    /* renamed from: z */
    public final /* synthetic */ String f39898z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9446x(int i8, String str, String str2, EnumC9348m0 enumC9348m0, EnumC9257d enumC9257d, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f39896x = i8;
        this.f39897y = str;
        this.f39898z = str2;
        this.f39887A = enumC9348m0;
        this.f39888B = enumC9257d;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9446x) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C9446x c9446x = new C9446x(this.f39896x, this.f39897y, this.f39898z, this.f39887A, this.f39888B, interfaceC2717d);
        c9446x.f39895w = obj;
        return c9446x;
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x0281, code lost:
    
        if (r9 == r7) goto L143;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x028b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x0281 -> B:33:0x0285). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        int i8;
        String str;
        List list;
        Object m15440H;
        String str2;
        Object m15440H2;
        List[] listArr;
        String str3;
        Object[] objArr;
        int i9;
        C9278f0 c9278f0;
        int i10;
        Iterator it;
        Collection collection;
        int i11;
        String str4;
        Object m15440H3;
        Object m15441g;
        String str5;
        Object m15442l;
        Object m15437z;
        int i12;
        Object mo13253A;
        Object m15440H4;
        Object[] objArr2;
        String str6;
        int i13;
        int size;
        Object obj2 = EnumC2975a.f10724m;
        int i14 = 0;
        switch (this.f39894v) {
            case 0:
                AbstractC4759u.m7881Y(obj);
                InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f39895w;
                i8 = this.f39896x;
                if (i8 < 1) {
                    i8 = 1;
                }
                String obj3 = AbstractC7049p.m12333E1(this.f39897y).toString();
                String str7 = null;
                str = this.f39898z;
                if (str == null || AbstractC7049p.m12354c1(str)) {
                    str = null;
                }
                int ordinal = this.f39887A.ordinal();
                list = C1157z.f3959m;
                if (ordinal == 0) {
                    C9366o0 c9366o0 = C9366o0.f39506a;
                    if (C9366o0.m15587b("lilypad-video")) {
                        String str8 = (str == null || AbstractC1130L.m2244W("Quick", "Longform").contains(str)) ? null : str;
                        if (!AbstractC7049p.m12354c1(obj3)) {
                            C9278f0 c9278f02 = C9278f0.f39110a;
                            this.f39895w = str;
                            this.f39892t = i8;
                            this.f39894v = 1;
                            m15440H3 = c9278f02.m15440H(i8, this, obj3, str8);
                            if (m15440H3 != obj2) {
                                str2 = str;
                                list = (List) m15440H3;
                                str = str2;
                            }
                        } else if (AbstractC1147p.m2294F0(AbstractC1130L.m2244W("Quick", "Longform"), str)) {
                            int i15 = (i8 - 1) * 4;
                            C6434f m6345m0 = AbstractC3487a.m6345m0(i15 + 1, i15 + 5);
                            ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(m6345m0, 10));
                            C6433e it2 = m6345m0.iterator();
                            while (it2.f25940o) {
                                arrayList.add(AbstractC7635F.m13224e(interfaceC7631D, null, null, new C9437w(it2.mo2221a(), null), 3));
                            }
                            ArrayList arrayList2 = new ArrayList();
                            it = arrayList.iterator();
                            collection = arrayList2;
                            i11 = i8;
                            str4 = str;
                            if (!it.hasNext()) {
                                InterfaceC7641I interfaceC7641I = (InterfaceC7641I) it.next();
                                this.f39895w = str4;
                                this.f39889q = collection;
                                this.f39890r = it;
                                this.f39892t = i11;
                                this.f39894v = 2;
                                mo13253A = interfaceC7641I.mo13253A(this);
                                break;
                            } else {
                                list = (List) collection;
                                i12 = i11;
                                str = str4;
                            }
                        } else if (AbstractC7056w.m12384B0(str, "LGBTQ+", true)) {
                            C9278f0 c9278f03 = C9278f0.f39110a;
                            List[] listArr2 = new List[2];
                            this.f39895w = str;
                            this.f39889q = listArr2;
                            this.f39890r = c9278f03;
                            this.f39891s = listArr2;
                            this.f39892t = i8;
                            this.f39893u = 0;
                            this.f39894v = 3;
                            m15440H2 = c9278f03.m15440H(i8, this, "gay", "LGBTQ+");
                            if (m15440H2 != obj2) {
                                listArr = listArr2;
                                str3 = str;
                                objArr = listArr;
                                i9 = i8;
                                c9278f0 = c9278f03;
                                i10 = 0;
                                objArr[i10] = m15440H2;
                                C9278f0 c9278f04 = C9278f0.f39110a;
                                this.f39895w = str3;
                                this.f39889q = listArr;
                                this.f39890r = c9278f0;
                                this.f39891s = listArr;
                                this.f39892t = i9;
                                this.f39893u = 1;
                                this.f39894v = 4;
                                m15440H4 = c9278f04.m15440H(i9, this, "trans", "LGBTQ+");
                                if (m15440H4 != obj2) {
                                    objArr2 = listArr;
                                    str6 = str3;
                                    i13 = 1;
                                    objArr2[i13] = m15440H4;
                                    C9278f0 c9278f05 = C9278f0.f39110a;
                                    c9278f0.getClass();
                                    list = C9278f0.m15430s(listArr);
                                    i12 = i9;
                                    str = str6;
                                }
                            }
                        } else {
                            C9278f0 c9278f06 = C9278f0.f39110a;
                            if (str8 != null) {
                                str7 = str8.toLowerCase(Locale.ROOT);
                                AbstractC5444k.m9027g(str7, "toLowerCase(...)");
                            }
                            if (str7 == null) {
                                str7 = "";
                            }
                            if (AbstractC7049p.m12354c1(str7)) {
                                str7 = "popular";
                            }
                            this.f39895w = str;
                            this.f39892t = i8;
                            this.f39894v = 5;
                            m15440H = c9278f06.m15440H(i8, this, str7, str8);
                            if (m15440H != obj2) {
                                str2 = str;
                                list = (List) m15440H;
                                str = str2;
                            }
                        }
                        return obj2;
                    }
                    i12 = i8;
                } else if (ordinal == 1) {
                    int ordinal2 = this.f39888B.ordinal();
                    if (ordinal2 == 0) {
                        C9278f0 c9278f07 = C9278f0.f39110a;
                        if (!C9278f0.m15416a().isEmpty()) {
                            this.f39895w = str;
                            this.f39892t = i8;
                            this.f39894v = 6;
                            m15441g = c9278f07.m15441g(i8, this, obj3, str);
                            if (m15441g != obj2) {
                                str2 = str;
                                list = (List) m15441g;
                                str = str2;
                            }
                            return obj2;
                        }
                        i12 = i8;
                    } else {
                        if (ordinal2 != 1) {
                            throw new C0907f();
                        }
                        C9366o0 c9366o02 = C9366o0.f39506a;
                        if (C9366o0.m15587b("hentaifox")) {
                            if (str != null) {
                                str5 = str.toLowerCase(Locale.ROOT);
                                AbstractC5444k.m9027g(str5, "toLowerCase(...)");
                            } else {
                                str5 = null;
                            }
                            if (str5 != null) {
                                switch (str5.hashCode()) {
                                    case -579602161:
                                        if (str5.equals("doujinshi")) {
                                            str7 = "/category/doujinshi/";
                                            break;
                                        }
                                        break;
                                    case 108960:
                                        if (str5.equals("new")) {
                                            str7 = "/";
                                            break;
                                        }
                                        break;
                                    case 94843483:
                                        if (str5.equals("comic")) {
                                            str7 = "/tag/comic/";
                                            break;
                                        }
                                        break;
                                    case 103662516:
                                        if (str5.equals("manga")) {
                                            str7 = "/category/manga/";
                                            break;
                                        }
                                        break;
                                    case 2028732050:
                                        if (str5.equals("full color")) {
                                            str7 = "/tag/full-color/";
                                            break;
                                        }
                                        break;
                                }
                            }
                            C9278f0 c9278f08 = C9278f0.f39110a;
                            this.f39895w = str;
                            this.f39892t = i8;
                            this.f39894v = 7;
                            int i16 = i8;
                            String str9 = str;
                            m15442l = c9278f08.m15442l(i16, this, obj3, str9, str7);
                            i8 = i16;
                            if (m15442l != obj2) {
                                str2 = str9;
                                list = (List) m15442l;
                                str = str2;
                            }
                            return obj2;
                        }
                        i12 = i8;
                    }
                } else {
                    if (ordinal != 2) {
                        throw new C0907f();
                    }
                    C9366o0 c9366o03 = C9366o0.f39506a;
                    if (C9366o0.m15587b("models-public")) {
                        int i17 = str == null ? 1 : 4;
                        int i18 = (i8 - 1) * 50 * i17;
                        C9278f0 c9278f09 = C9278f0.f39110a;
                        ArrayList arrayList3 = new ArrayList(i17);
                        for (int i19 = 0; i19 < i17; i19++) {
                            arrayList3.add(new Integer((i19 * 50) + i18));
                        }
                        this.f39895w = str;
                        this.f39892t = i8;
                        this.f39894v = 8;
                        m15437z = C9278f0.m15437z(obj3, arrayList3, this, 4);
                        if (m15437z != obj2) {
                            str2 = str;
                            list = (List) m15437z;
                            str = str2;
                        }
                        return obj2;
                    }
                    i12 = i8;
                }
                ArrayList m15596g = AbstractC9375p0.m15596g(list);
                ArrayList arrayList4 = new ArrayList();
                size = m15596g.size();
                while (i14 < size) {
                    Object obj4 = m15596g.get(i14);
                    i14++;
                    C9132P2 c9132p2 = (C9132P2) obj4;
                    if (str == null || AbstractC9202X1.m15360a(str, c9132p2)) {
                        arrayList4.add(obj4);
                    }
                }
                return new C9190V7(arrayList4, i12, !m15596g.isEmpty(), (Integer) null, 24);
            case 1:
                int i20 = this.f39892t;
                str2 = (String) this.f39895w;
                AbstractC4759u.m7881Y(obj);
                i8 = i20;
                m15440H3 = obj;
                list = (List) m15440H3;
                str = str2;
                i12 = i8;
                ArrayList m15596g2 = AbstractC9375p0.m15596g(list);
                ArrayList arrayList42 = new ArrayList();
                size = m15596g2.size();
                while (i14 < size) {
                }
                return new C9190V7(arrayList42, i12, !m15596g2.isEmpty(), (Integer) null, 24);
            case 2:
                i11 = this.f39892t;
                it = (Iterator) this.f39890r;
                collection = (Collection) this.f39889q;
                str4 = (String) this.f39895w;
                AbstractC4759u.m7881Y(obj);
                mo13253A = obj;
                AbstractC1154w.m2361v0(collection, (Iterable) mo13253A);
                if (!it.hasNext()) {
                }
                break;
            case 3:
                i10 = this.f39893u;
                i9 = this.f39892t;
                Object[] objArr3 = (List[]) this.f39891s;
                C9278f0 c9278f010 = (C9278f0) this.f39890r;
                listArr = (List[]) this.f39889q;
                String str10 = (String) this.f39895w;
                AbstractC4759u.m7881Y(obj);
                str3 = str10;
                objArr = objArr3;
                c9278f0 = c9278f010;
                m15440H2 = obj;
                objArr[i10] = m15440H2;
                C9278f0 c9278f042 = C9278f0.f39110a;
                this.f39895w = str3;
                this.f39889q = listArr;
                this.f39890r = c9278f0;
                this.f39891s = listArr;
                this.f39892t = i9;
                this.f39893u = 1;
                this.f39894v = 4;
                m15440H4 = c9278f042.m15440H(i9, this, "trans", "LGBTQ+");
                if (m15440H4 != obj2) {
                }
                return obj2;
            case 4:
                int i21 = this.f39893u;
                int i22 = this.f39892t;
                Object[] objArr4 = (List[]) this.f39891s;
                C9278f0 c9278f011 = (C9278f0) this.f39890r;
                List[] listArr3 = (List[]) this.f39889q;
                str6 = (String) this.f39895w;
                AbstractC4759u.m7881Y(obj);
                listArr = listArr3;
                c9278f0 = c9278f011;
                i9 = i22;
                i13 = i21;
                m15440H4 = obj;
                objArr2 = objArr4;
                objArr2[i13] = m15440H4;
                C9278f0 c9278f052 = C9278f0.f39110a;
                c9278f0.getClass();
                list = C9278f0.m15430s(listArr);
                i12 = i9;
                str = str6;
                ArrayList m15596g22 = AbstractC9375p0.m15596g(list);
                ArrayList arrayList422 = new ArrayList();
                size = m15596g22.size();
                while (i14 < size) {
                }
                return new C9190V7(arrayList422, i12, !m15596g22.isEmpty(), (Integer) null, 24);
            case 5:
                int i23 = this.f39892t;
                str2 = (String) this.f39895w;
                AbstractC4759u.m7881Y(obj);
                i8 = i23;
                m15440H = obj;
                list = (List) m15440H;
                str = str2;
                i12 = i8;
                ArrayList m15596g222 = AbstractC9375p0.m15596g(list);
                ArrayList arrayList4222 = new ArrayList();
                size = m15596g222.size();
                while (i14 < size) {
                }
                return new C9190V7(arrayList4222, i12, !m15596g222.isEmpty(), (Integer) null, 24);
            case 6:
                int i24 = this.f39892t;
                str2 = (String) this.f39895w;
                AbstractC4759u.m7881Y(obj);
                i8 = i24;
                m15441g = obj;
                list = (List) m15441g;
                str = str2;
                i12 = i8;
                ArrayList m15596g2222 = AbstractC9375p0.m15596g(list);
                ArrayList arrayList42222 = new ArrayList();
                size = m15596g2222.size();
                while (i14 < size) {
                }
                return new C9190V7(arrayList42222, i12, !m15596g2222.isEmpty(), (Integer) null, 24);
            case 7:
                int i25 = this.f39892t;
                str2 = (String) this.f39895w;
                AbstractC4759u.m7881Y(obj);
                i8 = i25;
                m15442l = obj;
                list = (List) m15442l;
                str = str2;
                i12 = i8;
                ArrayList m15596g22222 = AbstractC9375p0.m15596g(list);
                ArrayList arrayList422222 = new ArrayList();
                size = m15596g22222.size();
                while (i14 < size) {
                }
                return new C9190V7(arrayList422222, i12, !m15596g22222.isEmpty(), (Integer) null, 24);
            case 8:
                int i26 = this.f39892t;
                str2 = (String) this.f39895w;
                AbstractC4759u.m7881Y(obj);
                i8 = i26;
                m15437z = obj;
                list = (List) m15437z;
                str = str2;
                i12 = i8;
                ArrayList m15596g222222 = AbstractC9375p0.m15596g(list);
                ArrayList arrayList4222222 = new ArrayList();
                size = m15596g222222.size();
                while (i14 < size) {
                }
                return new C9190V7(arrayList4222222, i12, !m15596g222222.isEmpty(), (Integer) null, 24);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
