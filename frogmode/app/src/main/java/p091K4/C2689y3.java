package p091K4;

import android.net.Uri;
import com.anilili.data.model.SourceVariant;
import com.anilili.data.model.SourcesResult;
import com.anilili.data.model.StreamItem;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CancellationException;
import p005A4.AbstractC0165m;
import p008B.AbstractC0203L;
import p039E4.C0812O;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0913l;
import p093K6.InterfaceC2717d;
import p109M4.C3057n0;
import p117N4.C3172c;
import p133P4.C3531v;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5147m;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5444k;
import p247c4.C6491A;
import p266e7.AbstractC7049p;
import p293h7.C7636F0;
import p300i5.AbstractC7913L8;
import p300i5.C7851F6;
import p300i5.C7893J8;
import p300i5.C7997V1;
import p300i5.C8179n8;
import p300i5.C8189o8;
import p300i5.EnumC8193p2;
import p437y4.C12120B1;
import p437y4.C12144J1;
import p437y4.C12221l1;
import p437y4.C12263z1;
import p437y4.EnumC12162P1;

/* renamed from: K4.y3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C2689y3 extends AbstractC5442i implements InterfaceC5045f {

    /* renamed from: u */
    public final /* synthetic */ int f9624u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2689y3(int i8, Object obj, Class cls, String str, String str2, int i9, int i10) {
        super(i8, i9, cls, obj, str, str2);
        this.f9624u = i10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:111:0x016e, code lost:
    
        if (r15.f11449a == p117N4.EnumC3170a.f11388P) goto L53;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:90:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r16v5, types: [K6.d] */
    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        C7851F6 c7851f6;
        Object m7903z;
        long j8;
        Object obj4;
        SourceVariant sourceVariant;
        boolean m13534f;
        C0900B c0900b;
        C7851F6 c7851f62;
        String str;
        String str2;
        CancellationException cancellationException;
        EnumC8193p2 enumC8193p2;
        int i8;
        C7893J8 c7893j8;
        String str3;
        C7851F6 c7851f63;
        String str4;
        boolean z8;
        C0900B c0900b2 = C0900B.f3255a;
        Object obj5 = this.f22094n;
        switch (this.f9624u) {
            case 0:
                return ((C2382c4) obj5).m4553F((InterfaceC2717d) obj3, (String) obj, (Map) obj2);
            case 1:
                String str5 = (String) obj;
                long longValue = ((Number) obj2).longValue();
                long longValue2 = ((Number) obj3).longValue();
                AbstractC5444k.m9028h(str5, "p0");
                ((C7893J8) obj5).m13517S(longValue, longValue2, str5);
                return c0900b2;
            case 2:
                C3172c c3172c = (C3172c) obj;
                String str6 = (String) obj2;
                long longValue3 = ((Number) obj3).longValue();
                AbstractC5444k.m9028h(c3172c, "p0");
                AbstractC5444k.m9028h(str6, "p1");
                C7893J8 c7893j82 = (C7893J8) obj5;
                c7893j82.getClass();
                Object value = c7893j82.f32587c.getValue();
                C3531v c3531v = value instanceof C3531v ? (C3531v) value : null;
                if (c3531v != null && (c7851f6 = (C7851F6) c3531v.f12820a) != null && !c7851f6.f32285w) {
                    try {
                        m7903z = Uri.parse(str6).getHost();
                    } catch (Throwable th) {
                        m7903z = AbstractC4759u.m7903z(th);
                    }
                    if (m7903z instanceof C0913l) {
                        m7903z = null;
                    }
                    String str7 = (String) m7903z;
                    C3057n0 c3057n0 = C3057n0.f11008a;
                    String m5552a = c3172c.m5552a();
                    String displayNumber = c7851f6.m13462g().getDisplayNumber();
                    String str8 = str7 == null ? "unknown" : str7;
                    StringBuilder m8452w = AbstractC5147m.m8452w("Watch playback error code=", m5552a, " provider=");
                    String str9 = c7851f6.f32265c;
                    AbstractC0203L.m525z(m8452w, str9, " episode=", displayNumber, " streamHost=");
                    m8452w.append(str8);
                    m8452w.append(" positionMs=");
                    m8452w.append(longValue3);
                    c3057n0.m5415e(m8452w.toString());
                    double number = c7851f6.m13462g().getNumber();
                    SourceVariant sourceVariant2 = c7851f6.f32267e;
                    C7997V1 c7997v1 = new C7997V1(number, str9, sourceVariant2);
                    C12263z1 c12263z1 = C12263z1.f51811a;
                    String lowerCase = str9.toLowerCase(Locale.ROOT);
                    AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
                    if (C12263z1.f51817g.contains(lowerCase)) {
                        j8 = 0;
                        if (c7893j82.f32577T.add(c7997v1)) {
                            StringBuilder m519t = AbstractC0203L.m519t("Watch resolving again for a fresh link provider=", str9, " episode=", c7851f6.m13462g().getDisplayNumber(), " positionMs=");
                            m519t.append(longValue3);
                            c3057n0.m5415e(m519t.toString());
                            if (longValue3 > 0) {
                                C0812O c0812o = C0812O.f2913a;
                                C0812O.m1865v(c7893j82.f32595g, c7851f6.m13462g().getNumber(), longValue3, c7893j82.f32618r0);
                                c7893j82.f32614p0 = System.currentTimeMillis();
                            }
                            c7893j82.m13514P(c7851f6.m13462g().getNumber(), new C8179n8(c7893j82, c7851f6, null, 0));
                        }
                    } else {
                        j8 = 0;
                    }
                    SourcesResult sourcesResult = c7851f6.f32270h;
                    Iterator it = sourcesResult.getStreams().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            obj4 = it.next();
                            if (AbstractC5444k.m9023c(((StreamItem) obj4).getUrl(), str6)) {
                            }
                        } else {
                            obj4 = null;
                        }
                    }
                    StreamItem streamItem = (StreamItem) obj4;
                    LinkedHashSet linkedHashSet = c7893j82.f32562E;
                    if (streamItem == null || !streamItem.isEmbed()) {
                        break;
                    }
                    if (!linkedHashSet.contains(str6)) {
                        C12144J1 c12144j1 = C12144J1.f51226a;
                        sourceVariant = sourceVariant2;
                        C12144J1.m19372e(j8, str9, false);
                        C3057n0.f11008a.m5415e("Watch embed failure recorded for ranking provider=".concat(str9));
                        if (!AbstractC7049p.m12354c1(str6)) {
                            c7893j82.f32563F = Double.valueOf(c7851f6.m13462g().getNumber());
                            linkedHashSet.add(str6);
                            String m13544p = AbstractC7913L8.m13544p(str6);
                            if (m13544p != null) {
                                c7893j82.f32564G.add(m13544p);
                            }
                        }
                        m13534f = AbstractC7913L8.m13534f(sourcesResult, str6);
                        LinkedHashSet linkedHashSet2 = c7893j82.f32575R;
                        if (m13534f) {
                            c0900b = c0900b2;
                            c7851f62 = c7851f6;
                            str = str9;
                            str2 = " episode=";
                            cancellationException = null;
                            enumC8193p2 = EnumC8193p2.f35006n;
                        } else {
                            LinkedHashSet linkedHashSet3 = c7893j82.f32576S;
                            if (linkedHashSet3 == null || !linkedHashSet3.isEmpty()) {
                                Iterator it2 = linkedHashSet3.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        C7997V1 c7997v12 = (C7997V1) it2.next();
                                        c0900b = c0900b2;
                                        if (c7997v12.f33534a != c7851f6.m13462g().getNumber() || AbstractC5444k.m9023c(c7997v12.f33535b, str9) || linkedHashSet2.contains(c7997v12)) {
                                            c0900b2 = c0900b;
                                        } else {
                                            z8 = true;
                                        }
                                    } else {
                                        c0900b = c0900b2;
                                        z8 = false;
                                    }
                                }
                            } else {
                                c0900b = c0900b2;
                                z8 = false;
                            }
                            boolean z9 = !z8;
                            str2 = " episode=";
                            cancellationException = null;
                            str = str9;
                            enumC8193p2 = c7893j82.m13526c0(c7851f6, str6, longValue3, "failed", z9);
                            c7851f62 = c7851f6;
                        }
                        if (enumC8193p2 != EnumC8193p2.f35005m) {
                            return c0900b;
                        }
                        if (enumC8193p2 == EnumC8193p2.f35007o) {
                            c7893j82.f32574Q.add(new C12120B1(str, sourceVariant));
                            C7636F0 c7636f0 = c7893j82.f32594f0;
                            if (c7636f0 != null) {
                                c7636f0.mo13203c(cancellationException);
                            }
                            c7893j82.m13514P(c7851f62.m13462g().getNumber(), new C8189o8(c7893j82, c7851f62, c3172c, cancellationException, 0));
                            return c0900b;
                        }
                        SourceVariant sourceVariant3 = sourceVariant;
                        if (!c7893j82.f32572O.add(new C12120B1(str, sourceVariant3))) {
                            AbstractC0165m.m381D("Watch ignored duplicate source failure provider=", str, " variant=", sourceVariant3.getRoute(), C3057n0.f11008a);
                            return c0900b;
                        }
                        C7636F0 c7636f02 = c7893j82.f32594f0;
                        if (c7636f02 != null) {
                            c7636f02.mo13203c(cancellationException);
                        }
                        double number2 = c7851f62.m13462g().getNumber();
                        String str10 = c3172c.f11451c;
                        if (str10 == null) {
                            str10 = c3172c.f11450b;
                        }
                        C12221l1 c12221l1 = c7893j82.f32585b;
                        c12221l1.getClass();
                        AbstractC5444k.m9028h(str10, "message");
                        int i9 = (int) number2;
                        C2382c4 c2382c4 = c12221l1.f51590c;
                        boolean equals = str.equals("xfdm");
                        String str11 = str;
                        int i10 = c7851f62.f32269g;
                        if (equals) {
                            C2243Rc c2243Rc = c2382c4.f8608A;
                            c2243Rc.getClass();
                            i8 = i10;
                            c2243Rc.f8139f.put(new C0911j(Integer.valueOf(i10), Integer.valueOf(i9)), Long.valueOf(System.currentTimeMillis()));
                        } else {
                            i8 = i10;
                        }
                        EnumC12162P1 enumC12162P1 = EnumC12162P1.f51306p;
                        C6491A c6491a = c12221l1.f51600m;
                        String str12 = c3172c.f11452d;
                        long m11261P = C6491A.m11261P(c6491a, str11, i8, number2, enumC12162P1, null, sourceVariant3, str10, str12, 16);
                        int i11 = i8;
                        C3057n0 c3057n02 = C3057n0.f11008a;
                        String route = sourceVariant3.getRoute();
                        if (str12 == null) {
                            c7893j8 = c7893j82;
                            str3 = "none";
                        } else {
                            c7893j8 = c7893j82;
                            str3 = str12;
                        }
                        if (str7 == null) {
                            C7851F6 c7851f64 = c7851f62;
                            str4 = "unknown";
                            c7851f63 = c7851f64;
                        } else {
                            c7851f63 = c7851f62;
                            str4 = str7;
                        }
                        String m12332D1 = AbstractC7049p.m12332D1(160, str10);
                        StringBuilder m519t2 = AbstractC0203L.m519t("Source playback cooldown provider=", str11, " variant=", route, " id=");
                        m519t2.append(i11);
                        m519t2.append(str2);
                        m519t2.append(number2);
                        AbstractC0203L.m525z(m519t2, " platformCode=", str3, " host=", str4);
                        m519t2.append(" cooldownMs=");
                        m519t2.append(m11261P);
                        m519t2.append(" message=");
                        m519t2.append(m12332D1);
                        c3057n02.m5415e(m519t2.toString());
                        linkedHashSet2.add(new C7997V1(c7851f63.m13462g().getNumber(), str11, sourceVariant3));
                        C7893J8 c7893j83 = c7893j8;
                        c7893j83.m13514P(c7851f63.m13462g().getNumber(), new C8189o8(c7893j83, c7851f63, c3172c, null, 1));
                        return c0900b;
                    }
                    sourceVariant = sourceVariant2;
                    if (!AbstractC7049p.m12354c1(str6)) {
                    }
                    m13534f = AbstractC7913L8.m13534f(sourcesResult, str6);
                    LinkedHashSet linkedHashSet22 = c7893j82.f32575R;
                    if (m13534f) {
                    }
                    if (enumC8193p2 != EnumC8193p2.f35005m) {
                    }
                }
                return c0900b2;
            default:
                String str13 = (String) obj;
                long longValue4 = ((Number) obj2).longValue();
                long longValue5 = ((Number) obj3).longValue();
                AbstractC5444k.m9028h(str13, "p0");
                ((C7893J8) obj5).m13517S(longValue4, longValue5, str13);
                return c0900b2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2689y3(C2382c4 c2382c4) {
        super(3, 0, C2382c4.class, c2382c4, "getText", "getText(Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;");
        this.f9624u = 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2689y3(C7893J8 c7893j8) {
        super(3, 0, C7893J8.class, c7893j8, "onProgress", "onProgress(Ljava/lang/String;JJ)V");
        this.f9624u = 1;
    }
}
