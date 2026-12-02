package p091K4;

import com.anilili.data.model.Category;
import com.anilili.data.model.EpisodeItem;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import org.chromium.net.UrlRequest;
import p008B.AbstractC0203L;
import p013B4.C0340b;
import p017C.InterfaceC0425y;
import p026D.C0504l;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.C1157z;
import p059G6.C1325c;
import p059G6.C1326d;
import p059G6.C1329g;
import p100L4.C2880c2;
import p100L4.EnumC2941u;
import p109M4.C3057n0;
import p121O0.AbstractC3222j;
import p121O0.AbstractC3234v;
import p121O0.C3216d;
import p121O0.C3223k;
import p121O0.C3235w;
import p125O4.C3419n0;
import p125O4.C3467y0;
import p125O4.EnumC3394i0;
import p129P.AbstractC3487a;
import p159S4.C4095N0;
import p159S4.C4158j0;
import p159S4.C4164l0;
import p174U3.AbstractC4759u;
import p184V4.C4977g;
import p184V4.EnumC5007q;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5147m;
import p188W.C5130d0;
import p188W.InterfaceC5122Z;
import p193W4.C5414x;
import p195W6.AbstractC5444k;
import p211Y4.EnumC5776s;
import p228a5.C6017w0;
import p239b5.AbstractC6426z0;
import p249c7.InterfaceC6566e;
import p259d7.AbstractC6904o;
import p261e0.C6928a;
import p264e5.C6976W;
import p266e7.AbstractC7056w;
import p266e7.C7045l;
import p266e7.C7047n;
import p273f5.C7210J0;
import p273f5.C7295r1;
import p277g0.C7365r;
import p302i7.C8382d;
import p320k5.C9071I4;
import p320k5.C9132P2;
import p320k5.C9180U6;
import p320k5.C9181U7;
import p320k5.C9193W1;
import p320k5.C9399r6;
import p320k5.C9472z7;
import p329l5.AbstractC9802X7;
import p329l5.C9631E6;
import p329l5.C9647G4;
import p329l5.C9912j5;

/* renamed from: K4.c */
/* loaded from: classes3.dex */
public final /* synthetic */ class C2377c implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f8563m;

    /* renamed from: n */
    public final /* synthetic */ int f8564n;

    /* renamed from: o */
    public final /* synthetic */ Object f8565o;

    /* renamed from: p */
    public final /* synthetic */ Object f8566p;

    /* renamed from: q */
    public final /* synthetic */ Object f8567q;

    public /* synthetic */ C2377c(int i8, C1329g c1329g, LinkedHashMap linkedHashMap, C1329g c1329g2) {
        this.f8563m = 0;
        this.f8564n = i8;
        this.f8565o = c1329g;
        this.f8567q = linkedHashMap;
        this.f8566p = c1329g2;
    }

    /* JADX WARN: Type inference failed for: r13v0, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r3v37, types: [java.lang.Object, java.util.List] */
    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        Object m7903z;
        int i8 = 5;
        int i9 = 10;
        final int i10 = 0;
        C0900B c0900b = C0900B.f3255a;
        int i11 = this.f8564n;
        ?? r13 = this.f8567q;
        Object obj2 = this.f8566p;
        Object obj3 = this.f8565o;
        switch (this.f8563m) {
            case 0:
                C7045l c7045l = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l, "call");
                C2447h c2447h = C2447h.f8863a;
                return C2447h.m4656c(c7045l.m12319c(), i11, (C1329g) obj3, (LinkedHashMap) r13, (C1329g) obj2);
            case 1:
                C2107I1 c2107i1 = (C2107I1) obj3;
                String str = (String) obj2;
                C2009B1 c2009b1 = (C2009B1) r13;
                int intValue = ((Integer) obj).intValue();
                try {
                    String str2 = "https://animedekho.app/?trdekho=" + intValue + "&trid=" + str + "&trtype=" + c2009b1.f7256c;
                    C7047n c7047n = AbstractC2051E1.f7446a;
                    m7903z = AbstractC6904o.m12199B0(AbstractC6904o.m12204q0(AbstractC6904o.m12211x0(C7047n.m12321c(AbstractC2051E1.f7452g, c2107i1.m4257c(str2, c2009b1.f7255b)), new C2601s(21)), new C0340b(22)));
                } catch (Throwable th) {
                    m7903z = AbstractC4759u.m7903z(th);
                }
                Throwable m1988a = C0914m.m1988a(m7903z);
                if (m1988a != null) {
                    C3057n0.f11008a.m5419t("AnimeDekho mirror failed ep=" + i11 + " index=" + intValue, m1988a);
                }
                C1157z c1157z = C1157z.f3959m;
                if (m7903z instanceof C0913l) {
                    m7903z = c1157z;
                }
                return (List) m7903z;
            case 2:
                InterfaceC0425y interfaceC0425y = (InterfaceC0425y) obj;
                AbstractC5444k.m9028h(interfaceC0425y, "$this$LazyRow");
                ArrayList arrayList = (ArrayList) obj3;
                AbstractC0203L.m502c(interfaceC0425y, arrayList.size(), null, new C6928a(new C4164l0(arrayList, i11, (InterfaceC5042c) obj2, (Map) r13), true, 503847765), 6);
                return c0900b;
            case 3:
                EpisodeItem episodeItem = (EpisodeItem) obj;
                AbstractC5444k.m9028h(episodeItem, "episode");
                String str3 = (String) ((InterfaceC5042c) obj3).mo350c(episodeItem);
                Map map = (Map) obj2;
                C3419n0 c3419n0 = (C3419n0) map.get(str3);
                if (c3419n0 != null) {
                    return new C4095N0(episodeItem, str3, c3419n0);
                }
                C3467y0 c3467y0 = C3467y0.f12539a;
                String m6264o = C3467y0.m6264o(((Category) r13) == Category.DUB ? "sub" : "dub", i11, episodeItem.getDisplayNumber());
                C3419n0 c3419n02 = (C3419n0) map.get(m6264o);
                if (c3419n02 != null) {
                    if (c3419n02.f12354a != EnumC3394i0.f12266q) {
                        c3419n02 = null;
                    }
                    if (c3419n02 != null) {
                        return new C4095N0(episodeItem, m6264o, c3419n02);
                    }
                }
                return new C4095N0(episodeItem, str3, null);
            case 4:
                C3223k c3223k = (C3223k) obj;
                AbstractC5444k.m9028h(c3223k, "$this$semantics");
                C1326d m7859A = AbstractC4759u.m7859A();
                ArrayList arrayList2 = (ArrayList) obj3;
                final EnumC5007q enumC5007q = (EnumC5007q) AbstractC1147p.m2302N0(i11 - 1, arrayList2);
                final EnumC5007q enumC5007q2 = (EnumC5007q) obj2;
                final C4977g c4977g = (C4977g) r13;
                if (enumC5007q != null) {
                    m7859A.add(new C3216d(AbstractC5147m.m8443n("Move ", enumC5007q2.f20267n, " up"), new InterfaceC5040a() { // from class: V4.r
                        @Override // p186V6.InterfaceC5040a
                        /* renamed from: a */
                        public final Object mo15a() {
                            EnumC5007q enumC5007q3 = enumC5007q2;
                            C4977g c4977g2 = c4977g;
                            EnumC5007q enumC5007q4 = enumC5007q;
                            switch (i10) {
                                case 0:
                                    C2880c2 c2880c2 = C2880c2.f10210a;
                                    C2880c2.m5184q0(c4977g2.m8216e(enumC5007q3, enumC5007q4, false).m8213b());
                                    break;
                                default:
                                    C2880c2 c2880c22 = C2880c2.f10210a;
                                    C2880c2.m5184q0(c4977g2.m8216e(enumC5007q3, enumC5007q4, true).m8213b());
                                    break;
                            }
                            return Boolean.TRUE;
                        }
                    }));
                }
                final EnumC5007q enumC5007q3 = (EnumC5007q) AbstractC1147p.m2302N0(i11 + 1, arrayList2);
                if (enumC5007q3 != null) {
                    m7859A.add(new C3216d(AbstractC5147m.m8443n("Move ", enumC5007q2.f20267n, " down"), new InterfaceC5040a() { // from class: V4.r
                        @Override // p186V6.InterfaceC5040a
                        /* renamed from: a */
                        public final Object mo15a() {
                            EnumC5007q enumC5007q32 = enumC5007q2;
                            C4977g c4977g2 = c4977g;
                            EnumC5007q enumC5007q4 = enumC5007q3;
                            switch (r4) {
                                case 0:
                                    C2880c2 c2880c2 = C2880c2.f10210a;
                                    C2880c2.m5184q0(c4977g2.m8216e(enumC5007q32, enumC5007q4, false).m8213b());
                                    break;
                                default:
                                    C2880c2 c2880c22 = C2880c2.f10210a;
                                    C2880c2.m5184q0(c4977g2.m8216e(enumC5007q32, enumC5007q4, true).m8213b());
                                    break;
                            }
                            return Boolean.TRUE;
                        }
                    }));
                }
                C1326d m7898t = AbstractC4759u.m7898t(m7859A);
                InterfaceC6566e[] interfaceC6566eArr = AbstractC3234v.f11684a;
                C3235w c3235w = AbstractC3222j.f11617v;
                InterfaceC6566e interfaceC6566e = AbstractC3234v.f11684a[25];
                c3235w.m5642a(c3223k, m7898t);
                return c0900b;
            case 5:
                InterfaceC0425y interfaceC0425y2 = (InterfaceC0425y) obj;
                AbstractC5444k.m9028h(interfaceC0425y2, "$this$LazyRow");
                AbstractC0203L.m502c(interfaceC0425y2, EnumC5776s.f22883p.mo2237a(), null, new C6928a(new C4164l0((List) obj3, (EnumC5776s) obj2, (InterfaceC5042c) r13, i11), true, 488860233), 6);
                return c0900b;
            case 6:
                String str4 = (String) obj;
                AbstractC5444k.m9028h(str4, "pin");
                AbstractC6426z0.m10978d((String) obj3, i11, (InterfaceC5040a) obj2, (InterfaceC5122Z) r13, str4);
                return c0900b;
            case 7:
                InterfaceC0425y interfaceC0425y3 = (InterfaceC0425y) obj;
                AbstractC5444k.m9028h(interfaceC0425y3, "<this>");
                interfaceC0425y3.mo988c(i11, (InterfaceC5042c) obj3, (InterfaceC5042c) obj2, (C6928a) r13);
                return c0900b;
            case 8:
                int intValue2 = ((Integer) obj).intValue();
                ((C5130d0) r13).m8390g(intValue2);
                ((C9181U7) obj3).f38641c.m15212k((C9132P2) obj2, 1, (intValue2 + 1.0f) / i11, false);
                return c0900b;
            case 9:
                InterfaceC0425y interfaceC0425y4 = (InterfaceC0425y) obj;
                AbstractC5444k.m9028h(interfaceC0425y4, "$this$LazyRow");
                List m2332r1 = AbstractC1147p.m2332r1(((EnumC2941u) ((InterfaceC5122Z) obj3).getValue()) == EnumC2941u.f10624p ? AbstractC3487a.m6325c0(AbstractC3487a.m6345m0(0, i11)) : AbstractC3487a.m6345m0(0, i11));
                interfaceC0425y4.mo988c(m2332r1.size(), null, new C7295r1(6, m2332r1, false), new C6928a(new C4158j0(m2332r1, (C9132P2) obj2, (C5130d0) r13, i8), true, -632812321));
                return c0900b;
            case 10:
                InterfaceC0425y interfaceC0425y5 = (InterfaceC0425y) obj;
                AbstractC5444k.m9028h(interfaceC0425y5, "$this$LazyColumn");
                ?? r3 = ((C9472z7) obj3).f39995a;
                interfaceC0425y5.mo988c(r3.size(), new C8382d(new C6976W(13), 5, r3), new C0504l(1, r3), new C6928a(new C7210J0(r3, this.f8564n, (C9180U6) obj2, (InterfaceC5042c) r13, 2), true, -1091073711));
                return c0900b;
            case 11:
                InterfaceC0425y interfaceC0425y6 = (InterfaceC0425y) obj;
                AbstractC5444k.m9028h(interfaceC0425y6, "$this$LazyRow");
                List list = (List) obj3;
                interfaceC0425y6.mo988c(list.size(), new C8382d(new C6976W(25), 10, list), new C7295r1(23, list, false), new C6928a(new C7210J0(list, this.f8564n, (InterfaceC5122Z) obj2, (C5130d0) r13, 3), true, -1091073711));
                return c0900b;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                List list2 = (List) obj;
                AbstractC5444k.m9028h(list2, "local");
                int m8389f = ((C5130d0) obj2).m8389f() + 1;
                C9181U7 c9181u7 = (C9181U7) obj3;
                C7365r c7365r = c9181u7.f38641c.f38004l;
                if ((c7365r == null ? 0 : 1) == 0 || !c7365r.isEmpty()) {
                    ListIterator listIterator = c7365r.listIterator();
                    while (true) {
                        C1325c c1325c = (C1325c) listIterator;
                        if (c1325c.hasNext()) {
                            C9399r6 c9399r6 = (C9399r6) c1325c.next();
                            if (c9399r6.f39667a != i11 || c9399r6.f39668b != m8389f) {
                            }
                        }
                    }
                }
                C9071I4 c9071i4 = c9181u7.f38641c;
                c9071i4.getClass();
                C9399r6 c9399r62 = new C9399r6(i11, m8389f);
                C7365r c7365r2 = c9071i4.f38004l;
                if (!c7365r2.remove(c9399r62)) {
                    c7365r2.add(0, c9399r62);
                }
                c9071i4.m15205d();
                ((InterfaceC5122Z) r13).setValue(new C5414x(2, list2));
                return c0900b;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                InterfaceC0425y interfaceC0425y7 = (InterfaceC0425y) obj;
                AbstractC5444k.m9028h(interfaceC0425y7, "$this$LazyRow");
                List list3 = AbstractC9802X7.f41588c;
                interfaceC0425y7.mo988c(list3.size(), new C9631E6(new C9912j5(2), i9, list3), new C9647G4(19, list3), new C6928a(new C6017w0(list3, (C9071I4) obj3, this.f8564n, (C9181U7) obj2, (C9193W1) r13, 1), true, -1091073711));
                return c0900b;
            default:
                int intValue3 = ((Integer) obj).intValue();
                String str5 = ((String[]) obj3)[i11 + intValue3];
                ArrayList arrayList3 = (ArrayList) obj2;
                return (intValue3 == AbstractC1148q.m2344g0(arrayList3) && AbstractC7056w.m12391I0(str5, (String) r13, false)) ? (String) arrayList3.get(intValue3) : str5;
        }
    }

    public /* synthetic */ C2377c(int i8, Object obj, Object obj2, Object obj3, int i9) {
        this.f8563m = i9;
        this.f8564n = i8;
        this.f8565o = obj;
        this.f8566p = obj2;
        this.f8567q = obj3;
    }

    public /* synthetic */ C2377c(Object obj, int i8, Object obj2, Object obj3, int i9) {
        this.f8563m = i9;
        this.f8565o = obj;
        this.f8564n = i8;
        this.f8566p = obj2;
        this.f8567q = obj3;
    }

    public /* synthetic */ C2377c(Object obj, Object obj2, int i8, Object obj3, int i9) {
        this.f8563m = i9;
        this.f8565o = obj;
        this.f8566p = obj2;
        this.f8564n = i8;
        this.f8567q = obj3;
    }

    public /* synthetic */ C2377c(Object obj, Object obj2, Object obj3, int i8, int i9) {
        this.f8563m = i9;
        this.f8565o = obj;
        this.f8566p = obj2;
        this.f8567q = obj3;
        this.f8564n = i8;
    }
}
