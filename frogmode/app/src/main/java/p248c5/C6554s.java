package p248c5;

import android.content.Context;
import android.database.sqlite.SQLiteStatement;
import android.net.Uri;
import android.os.Handler;
import androidx.compose.p231ui.focus.C6094b;
import com.anilili.data.model.DiscoverOptions;
import com.anilili.data.model.Media;
import java.io.EOFException;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.chromium.net.UrlRequest;
import p004A3.C0145s;
import p008B.AbstractC0203L;
import p017C.InterfaceC0425y;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0913l;
import p041E6.C0914m;
import p044F0.C1012Z;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.C1127I;
import p070I0.C1655x0;
import p070I0.InterfaceC1599e1;
import p078J.C1854e0;
import p100L4.C2880c2;
import p100L4.EnumC2892f2;
import p109M4.C3057n0;
import p121O0.AbstractC3234v;
import p121O0.C3223k;
import p125O4.C3282I;
import p125O4.C3306O;
import p129P.AbstractC3487a;
import p129P.AbstractC3488b;
import p137Q0.C3617M;
import p137Q0.C3625f;
import p150R4.C3920m2;
import p159S4.C4108S;
import p174U3.AbstractC4759u;
import p184V4.C5000n1;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5147m;
import p188W.C5089I;
import p188W.C5128c0;
import p188W.C5132e0;
import p188W.C5136g0;
import p188W.InterfaceC5113U0;
import p188W.InterfaceC5122Z;
import p193W4.C5398s1;
import p195W6.AbstractC5444k;
import p228a5.C5945M0;
import p228a5.C5963W;
import p241b7.C6438j;
import p244c1.C6450e;
import p261e0.C6928a;
import p264e5.C6961I0;
import p264e5.C7015r0;
import p266e7.AbstractC7034a;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7045l;
import p270f2.RunnableC7125f0;
import p277g0.C7365r;
import p300i5.AbstractC7979T1;
import p300i5.AbstractC8276x5;
import p300i5.C7851F6;
import p300i5.C7893J8;
import p300i5.C7995V;
import p300i5.C8004W;
import p300i5.C8031Z;
import p300i5.C8061c0;
import p320k5.AbstractC9136P6;
import p320k5.AbstractC9375p0;
import p320k5.C9051G2;
import p320k5.C9092K7;
import p320k5.C9132P2;
import p320k5.C9168T3;
import p320k5.C9177U3;
import p320k5.C9181U7;
import p320k5.C9186V3;
import p320k5.C9285f7;
import p320k5.C9311i3;
import p320k5.C9352m4;
import p320k5.C9370o4;
import p320k5.C9379p4;
import p320k5.C9402s0;
import p320k5.EnumC9062H4;
import p320k5.EnumC9336k8;
import p320k5.InterfaceC9110M7;
import p329l5.C9786W0;
import p329l5.C9795X0;
import p333m0.AbstractC10102f;
import p342n0.EnumC10262u;
import p342n0.InterfaceC10248g;
import p349o.AbstractC10303E;
import p350o0.C10333c;
import p350o0.C10336f;
import p359p0.AbstractC10543s;
import p359p0.C10516Y;
import p377r0.InterfaceC10742d;
import p396t3.C11122w;
import p407v.C11363c;
import p423w7.C11862s;
import p442z0.AbstractC12295c;
import p449z7.AbstractC12477K;
import p449z7.C12476J;

/* renamed from: c5.s */
/* loaded from: classes3.dex */
public final /* synthetic */ class C6554s implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f26486m;

    /* renamed from: n */
    public final /* synthetic */ Object f26487n;

    /* renamed from: o */
    public final /* synthetic */ Object f26488o;

    public /* synthetic */ C6554s(Object obj, int i8, Object obj2) {
        this.f26486m = i8;
        this.f26487n = obj;
        this.f26488o = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:187:0x0475, code lost:
    
        if (r6 == null) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x017d, code lost:
    
        if (r6 == 0) goto L51;
     */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0646  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0649 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:305:0x068b  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0690  */
    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo350c(Object obj) {
        int i8;
        Object m7903z;
        Object m7903z2;
        Integer num;
        C7995V c7995v;
        C8004W c8004w;
        String m15575z;
        int i9;
        int i10;
        C7365r c7365r;
        int i11 = 9;
        int i12 = 3;
        int i13 = 0;
        int i14 = 1;
        C0900B c0900b = C0900B.f3255a;
        Object obj2 = this.f26488o;
        Object obj3 = this.f26487n;
        switch (this.f26486m) {
            case 0:
                if (((C6542g) obj3).f26435d != null) {
                    ((InterfaceC5040a) obj2).mo15a();
                }
                return c0900b;
            case 1:
                ((InterfaceC5042c) obj3).mo350c((Media) obj2);
                return c0900b;
            case 2:
                return new C0911j((C3625f) obj3, C3617M.m6723a((C3617M) obj2, 0L, AbstractC3488b.m6380U(((Float) obj).floatValue(), 4294967296L), null, null, 0L, null, null, 0, 0L, null, 16777213));
            case 3:
                String str = (String) obj;
                AbstractC5444k.m9028h(str, "term");
                ((C6961I0) obj3).m12255f(str);
                ((C6094b) ((InterfaceC10248g) obj2)).m10262d(6);
                return c0900b;
            case 4:
                InterfaceC0425y interfaceC0425y = (InterfaceC0425y) obj;
                AbstractC5444k.m9028h(interfaceC0425y, "$this$LazyRow");
                C6961I0 c6961i0 = (C6961I0) obj3;
                boolean z8 = c6961i0.f27922b;
                if (z8) {
                    i8 = 2;
                } else {
                    i8 = 2;
                    AbstractC0203L.m501b(interfaceC0425y, "season", new C6928a(new C7015r0(c6961i0, i14), true, 1737039552), 2);
                }
                if (!z8) {
                    AbstractC0203L.m501b(interfaceC0425y, "format-movie", new C6928a(new C7015r0(c6961i0, i8), true, 592352169), i8);
                }
                List m2326l1 = AbstractC1147p.m2326l1(((DiscoverOptions) obj2).getGenres(), 14);
                interfaceC0425y.mo988c(m2326l1.size(), new C5000n1(new C5963W(26), 18, m2326l1), new C4108S(26, m2326l1, false), new C6928a(new C5398s1(m2326l1, c6961i0, i12), true, -632812321));
                return c0900b;
            case 5:
                InterfaceC0425y interfaceC0425y2 = (InterfaceC0425y) obj;
                AbstractC5444k.m9028h(interfaceC0425y2, "<this>");
                interfaceC0425y2.mo987b(obj3, (C6928a) obj2);
                return c0900b;
            case 6:
                Uri uri = (Uri) obj;
                if (uri != null) {
                    C3306O c3306o = C3306O.f11891a;
                    Context applicationContext = ((Context) obj3).getApplicationContext();
                    try {
                        applicationContext.getContentResolver().takePersistableUriPermission(uri, 3);
                        String uri2 = uri.toString();
                        AbstractC5444k.m9027g(uri2, "toString(...)");
                        c3306o.m5883l(applicationContext, new C3282I(uri2));
                        m7903z = Boolean.TRUE;
                    } catch (Throwable th) {
                        m7903z = AbstractC4759u.m7903z(th);
                    }
                    Throwable m1988a = C0914m.m1988a(m7903z);
                    if (m1988a != null) {
                        C3057n0.f11008a.m5419t("Download folder grant could not be kept", m1988a);
                    }
                    Boolean bool = Boolean.FALSE;
                    if (m7903z instanceof C0913l) {
                        m7903z = bool;
                    }
                    ((C5136g0) obj2).setValue(((Boolean) m7903z).booleanValue() ? null : "That folder could not be kept as the save location. Try another one.");
                }
                return c0900b;
            case 7:
                String str2 = (String) obj;
                AbstractC5444k.m9028h(str2, "it");
                ((C5136g0) obj2).setValue(null);
                ((C5945M0) obj3).m9853i(str2);
                return c0900b;
            case 8:
                EnumC2892f2 enumC2892f2 = (EnumC2892f2) obj;
                AbstractC5444k.m9028h(enumC2892f2, "accent");
                return new C6928a(new C3920m2(enumC2892f2, (Integer) obj3, (InterfaceC5122Z) obj2, 12), true, 204714282);
            case 9:
                C10516Y c10516y = (C10516Y) obj;
                AbstractC5444k.m9028h(c10516y, "$this$graphicsLayer");
                float mo615b = (c10516y.f44640E.mo615b() * ((C6450e) ((InterfaceC5113U0) obj3).getValue()).f25985m) - ((C5128c0) obj2).m8386f();
                c10516y.m16937u(mo615b >= 0.0f ? mo615b : 0.0f);
                return c0900b;
            case 10:
                InterfaceC10742d interfaceC10742d = (InterfaceC10742d) obj;
                AbstractC5444k.m9028h(interfaceC10742d, "$this$drawBehind");
                AbstractC10303E.m16457k(interfaceC10742d, (AbstractC10543s) obj3, 0L, 0L, AbstractC3487a.m6300D(((Number) ((InterfaceC5040a) obj2).mo15a()).floatValue(), 0.0f, 1.0f), null, null, 118);
                return c0900b;
            case 11:
                String str3 = (String) obj;
                AbstractC5444k.m9028h(str3, "report");
                Set set = AbstractC7979T1.f33363a;
                if (AbstractC7049p.m12354c1(str3)) {
                    str3 = null;
                }
                if (str3 != null) {
                    try {
                        C11862s c11862s = AbstractC7979T1.f33370h;
                        c11862s.getClass();
                        m7903z2 = (C8061c0) c11862s.m19038b(str3, C8061c0.Companion.serializer());
                    } catch (Throwable th2) {
                        m7903z2 = AbstractC4759u.m7903z(th2);
                    }
                    if (m7903z2 instanceof C0913l) {
                        m7903z2 = null;
                    }
                    C8061c0 c8061c0 = (C8061c0) m7903z2;
                    if (c8061c0 != null) {
                        List m2326l12 = AbstractC1147p.m2326l1(c8061c0.f33966d, 12);
                        ArrayList arrayList = new ArrayList();
                        int i15 = 0;
                        for (Object obj4 : m2326l12) {
                            int i16 = i15 + 1;
                            if (i15 < 0) {
                                AbstractC1148q.m2353p0();
                                throw null;
                            }
                            C8031Z c8031z = (C8031Z) obj4;
                            if (c8031z.f33759a == i15) {
                                String m12332D1 = AbstractC7049p.m12332D1(24, AbstractC7049p.m12333E1(c8031z.f33760b).toString());
                                boolean m12354c1 = AbstractC7049p.m12354c1(m12332D1);
                                int i17 = c8031z.f33761c;
                                if (m12354c1) {
                                    Integer valueOf = Integer.valueOf(i17);
                                    if (i17 <= 0) {
                                        valueOf = null;
                                    }
                                    m12332D1 = valueOf != null ? AbstractC0203L.m511l(valueOf.intValue(), "p") : null;
                                }
                                if (m12332D1 != null) {
                                    Integer valueOf2 = Integer.valueOf(i17);
                                    if (i17 <= 0) {
                                        valueOf2 = null;
                                    }
                                    c8004w = new C8004W(i15, valueOf2, m12332D1);
                                    if (c8004w == null) {
                                        arrayList.add(c8004w);
                                    }
                                    i15 = i16;
                                }
                            }
                            c8004w = null;
                            if (c8004w == null) {
                            }
                            i15 = i16;
                        }
                        if (arrayList.size() >= 2) {
                            String m12332D12 = AbstractC7049p.m12332D1(24, AbstractC7049p.m12333E1(c8061c0.f33963a).toString());
                            int i18 = c8061c0.f33965c;
                            Integer valueOf3 = Integer.valueOf(i18);
                            if (!arrayList.isEmpty()) {
                                int size = arrayList.size();
                                while (i13 < size) {
                                    Object obj5 = arrayList.get(i13);
                                    i13++;
                                    if (((C8004W) obj5).f33569a == i18) {
                                        num = valueOf3;
                                        c7995v = new C7995V(m12332D12, c8061c0.f33964b, num == null ? num.intValue() : -1, arrayList);
                                        ((Handler) obj3).post(new RunnableC7125f0(c7995v, 11, (InterfaceC5122Z) obj2));
                                        return c0900b;
                                    }
                                }
                            }
                            num = null;
                            c7995v = new C7995V(m12332D12, c8061c0.f33964b, num == null ? num.intValue() : -1, arrayList);
                            ((Handler) obj3).post(new RunnableC7125f0(c7995v, 11, (InterfaceC5122Z) obj2));
                            return c0900b;
                        }
                    }
                }
                c7995v = null;
                ((Handler) obj3).post(new RunnableC7125f0(c7995v, 11, (InterfaceC5122Z) obj2));
                return c0900b;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                Integer num2 = (Integer) obj;
                num2.getClass();
                Set set2 = AbstractC7979T1.f33363a;
                ((C5136g0) obj2).setValue(Boolean.FALSE);
                ((InterfaceC5042c) obj3).mo350c(num2);
                return c0900b;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                float floatValue = ((Float) obj).floatValue();
                List list = AbstractC8276x5.f35673a;
                ((C5128c0) obj2).m8387g(floatValue);
                ((C11122w) obj3).mo5706e(floatValue);
                C2880c2 c2880c2 = C2880c2.f10210a;
                C2880c2.m5172k0(floatValue);
                return c0900b;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                EnumC10262u enumC10262u = (EnumC10262u) obj;
                AbstractC5444k.m9028h(enumC10262u, "it");
                if (enumC10262u.m16368b()) {
                    ((InterfaceC5042c) obj3).mo350c((String) obj2);
                }
                return c0900b;
            case AbstractC12295c.f51960e /* 15 */:
                AbstractC5444k.m9028h((C5089I) obj, "$this$DisposableEffect");
                return new C0145s((C7893J8) obj3, 7, (InterfaceC5122Z) obj2);
            case 16:
                return ((C7893J8) obj3).m13512M((C7851F6) obj2, ((Long) obj).longValue());
            case 17:
                C7045l c7045l = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l, "anchor");
                String str4 = (String) ((C1127I) c7045l.m12317a()).get(1);
                if (C9352m4.f39423n.m12322a(str4)) {
                    C7045l m12323b = C9352m4.f39424o.m12323b(str4, 0);
                    String str5 = m12323b != null ? (String) AbstractC1147p.m2302N0(1, m12323b.m12317a()) : null;
                    if (str5 == null) {
                        str5 = "";
                    }
                    if (!AbstractC7049p.m12354c1(str5)) {
                        C7045l m12323b2 = C9352m4.f39425p.m12323b((CharSequence) ((C1127I) c7045l.m12317a()).get(2), 0);
                        String str6 = m12323b2 != null ? (String) AbstractC1147p.m2302N0(1, m12323b2.m12317a()) : null;
                        if (str6 == null) {
                            str6 = "";
                        }
                        C9352m4 c9352m4 = C9352m4.f39410a;
                        String m15560i = C9352m4.m15560i(str6);
                        if (!AbstractC7049p.m12354c1(m15560i)) {
                            C9168T3 c9168t3 = (C9168T3) ((LinkedHashMap) obj3).get(C9352m4.m15575z(m15560i));
                            String str7 = c9168t3 != null ? c9168t3.f38562d : null;
                            if (str7 == null) {
                                str7 = "";
                            }
                            String m15548A = C9352m4.m15548A(str7, m15560i);
                            if (c9168t3 != null) {
                                m15575z = c9168t3.f38561c;
                                if (AbstractC7049p.m12354c1(m15575z)) {
                                    m15575z = C9352m4.m15575z(m15560i);
                                    break;
                                }
                            }
                            m15575z = C9352m4.m15575z(m15560i);
                            String str8 = m15575z;
                            String str9 = c9168t3 != null ? c9168t3.f38560b : null;
                            String str10 = str9 == null ? "" : str9;
                            String str11 = c9168t3 != null ? c9168t3.f38562d : null;
                            if (str11 == null) {
                                str11 = "";
                            }
                            Locale locale = Locale.ROOT;
                            String m516q = AbstractC0203L.m516q(locale, "ROOT", str11, locale, "toLowerCase(...)");
                            String str12 = (AbstractC7049p.m12340O0(m516q, "usa", false) || AbstractC7049p.m12340O0(m516q, "united states", false)) ? "United States" : (AbstractC7049p.m12340O0(m516q, "uk", false) || AbstractC7049p.m12340O0(m516q, "united kingdom", false)) ? "United Kingdom" : AbstractC7049p.m12340O0(m516q, "canada", false) ? "Canada" : AbstractC7049p.m12340O0(m516q, "australia", false) ? "Australia" : AbstractC7049p.m12340O0(m516q, "india", false) ? "India" : "";
                            C9370o4 c9370o4 = (C9370o4) obj2;
                            if (AbstractC7049p.m12354c1(str12)) {
                                str12 = c9370o4.f39538d;
                            }
                            String str13 = str12;
                            String str14 = c9168t3 != null ? c9168t3.f38561c : null;
                            return new C9177U3(str8, m15560i, str10, m15548A, str13, str14 == null ? "" : str14, new C9186V3(AbstractC5147m.m8428G(c9370o4.f39535a, "-", str5), c9370o4.f39535a, c9370o4.f39536b, "https://thedaddy.li/watch.php?id=".concat(str5), "https://thedaddy.li/", (String) null, "Directory metadata", "catalog", (List) null, 800), "");
                        }
                    }
                }
                return null;
            case 18:
                File file = (File) obj3;
                InterfaceC5042c interfaceC5042c = (InterfaceC5042c) obj2;
                C12476J c12476j = (C12476J) obj;
                AbstractC5444k.m9028h(c12476j, "response");
                AbstractC9136P6.m15274d(c12476j);
                AbstractC12477K abstractC12477K = c12476j.f52606s;
                if (abstractC12477K == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                long mo2382e = abstractC12477K.mo2382e();
                InputStream m19742b = abstractC12477K.m19742b();
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        byte[] bArr = new byte[65536];
                        long j8 = 0;
                        int i19 = 0;
                        while (true) {
                            int read = m19742b.read(bArr);
                            if (read < 0) {
                                fileOutputStream.close();
                                m19742b.close();
                                if (j8 <= 0 || (mo2382e >= 0 && j8 != mo2382e)) {
                                    throw new EOFException("The transfer was incomplete.");
                                }
                                return c0900b;
                            }
                            fileOutputStream.write(bArr, 0, read);
                            j8 += read;
                            if (mo2382e > 0) {
                                i9 = 100;
                                int i20 = (int) ((100 * j8) / mo2382e);
                                if (i20 <= 100) {
                                    i9 = i20;
                                }
                            } else {
                                i9 = 0;
                            }
                            if (i9 - i19 >= 2) {
                                interfaceC5042c.mo350c(Integer.valueOf(i9));
                                i19 = i9;
                            }
                        }
                    } finally {
                    }
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        AbstractC3488b.m6408s(m19742b, th3);
                        throw th4;
                    }
                }
                break;
            case 19:
                String str15 = (String) obj;
                AbstractC5444k.m9028h(str15, "line");
                byte[] bytes = str15.concat("\n").getBytes(AbstractC7034a.f28352a);
                AbstractC5444k.m9027g(bytes, "getBytes(...)");
                ((MessageDigest) obj3).update(bytes);
                List m12369r1 = AbstractC7049p.m12369r1(str15, new char[]{'\t'}, 0, 6);
                String str16 = (String) AbstractC1147p.m2301M0(m12369r1);
                Long m12395M0 = str16 != null ? AbstractC7056w.m12395M0(str16) : null;
                if (m12369r1.size() == 4 && m12395M0 != null && new C6438j(1L, 6L).m11051j(m12395M0.longValue())) {
                    List m2296H0 = AbstractC1147p.m2296H0(m12369r1, 1);
                    if (!(m2296H0 instanceof Collection) || !m2296H0.isEmpty()) {
                        Iterator it = m2296H0.iterator();
                        while (it.hasNext()) {
                            if (!AbstractC7049p.m12354c1((String) it.next())) {
                            }
                        }
                    }
                    if (!C9285f7.f39142o.contains(m12369r1.get(3))) {
                        SQLiteStatement sQLiteStatement = (SQLiteStatement) obj2;
                        sQLiteStatement.bindLong(1, m12395M0.longValue());
                        int i21 = 1;
                        while (i21 < 4) {
                            int i22 = i21 + 1;
                            sQLiteStatement.bindString(i22, (String) m12369r1.get(i21));
                            i21 = i22;
                        }
                        sQLiteStatement.executeInsert();
                    }
                    return c0900b;
                }
                throw new IOException("Invalid master playback route");
            case 20:
                C3223k c3223k = (C3223k) obj;
                AbstractC5444k.m9028h(c3223k, "$this$semantics");
                StringBuilder m8452w = AbstractC5147m.m8452w("Open ", AbstractC9375p0.m15594e((C9132P2) obj3), ", ");
                m8452w.append((String) obj2);
                m8452w.append(" post");
                AbstractC3234v.m5635f(c3223k, m8452w.toString());
                return c0900b;
            case 21:
                InterfaceC0425y interfaceC0425y3 = (InterfaceC0425y) obj;
                AbstractC5444k.m9028h(interfaceC0425y3, "$this$LazyRow");
                C9786W0 c9786w0 = C9786W0.f41495t;
                ArrayList arrayList2 = (ArrayList) obj3;
                interfaceC0425y3.mo988c(arrayList2.size(), new C1012Z(18, arrayList2), new C1012Z(19, arrayList2, false), new C6928a(new C9795X0(i13, arrayList2, (C9181U7) obj2), true, -632812321));
                return c0900b;
            case 22:
                float floatValue2 = ((Float) obj).floatValue();
                C11122w c11122w = (C11122w) ((InterfaceC5122Z) obj3).getValue();
                if (c11122w != null) {
                    c11122w.mo5720l((long) (((C5132e0) obj2).m8391f() * floatValue2));
                }
                return c0900b;
            case 23:
                C10516Y c10516y2 = (C10516Y) obj;
                AbstractC5444k.m9028h(c10516y2, "$this$graphicsLayer");
                float floatValue3 = ((Number) ((InterfaceC5113U0) obj3).getValue()).floatValue();
                if (floatValue3 > 0.0f) {
                    InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) obj2;
                    if (AbstractC10102f.m16064l0(((C10333c) interfaceC5122Z.getValue()).f44133a) && C10336f.m16555e(c10516y2.f44639D) > 0.0f) {
                        c10516y2.m16928j(((C10333c.m16533f(((C10333c) interfaceC5122Z.getValue()).f44133a) / C10336f.m16555e(c10516y2.f44639D)) - 0.5f) * 20.0f * floatValue3);
                        c10516y2.m16927i((-((C10333c.m16534g(((C10333c) interfaceC5122Z.getValue()).f44133a) / C10336f.m16552b(c10516y2.f44639D)) - 0.5f)) * 14.0f * floatValue3);
                        float f8 = 1.0f - (floatValue3 * 0.05f);
                        c10516y2.m16930l(f8);
                        c10516y2.m16931m(f8);
                        c10516y2.m16923e(c10516y2.f44640E.mo615b() * 14.0f);
                        return c0900b;
                    }
                }
                c10516y2.m16928j(0.0f);
                c10516y2.m16927i(0.0f);
                float f82 = 1.0f - (floatValue3 * 0.05f);
                c10516y2.m16930l(f82);
                c10516y2.m16931m(f82);
                c10516y2.m16923e(c10516y2.f44640E.mo615b() * 14.0f);
                return c0900b;
            case 24:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                C9379p4 c9379p4 = C9379p4.f39575a;
                String str17 = ((C9370o4) obj3).f39535a;
                AbstractC5444k.m9028h(str17, "id");
                if (!booleanValue) {
                    ArrayList m15600c = C9379p4.m15600c();
                    if (m15600c.isEmpty()) {
                        i10 = 0;
                        break;
                    } else {
                        int size2 = m15600c.size();
                        i10 = 0;
                        int i23 = 0;
                        while (i23 < size2) {
                            Object obj6 = m15600c.get(i23);
                            i23++;
                            if (!AbstractC5444k.m9023c(((C9370o4) obj6).f39535a, str17) && (i10 = i10 + 1) < 0) {
                                AbstractC1148q.m2352o0();
                                throw null;
                            }
                        }
                        break;
                    }
                }
                C9379p4.f39581g = booleanValue ? AbstractC1130L.m2240S(C9379p4.f39581g, str17) : AbstractC1130L.m2243V(C9379p4.f39581g, str17);
                C9379p4.m15603g();
                ((C9181U7) obj2).f38640b.m15353w(false);
                return c0900b;
            case 25:
                C9402s0 c9402s0 = (C9402s0) obj3;
                C9051G2 m15169d = c9402s0.m15633c().m15169d((EnumC9062H4) obj2, ((Boolean) obj).booleanValue());
                if (!m15169d.equals(c9402s0.m15633c())) {
                    c9402s0.f39688g.f37924a = 0;
                    c9402s0.f39687f.setValue(m15169d);
                    c9402s0.m15641k();
                    if (!m15169d.m15168c(c9402s0.m15636f())) {
                        C9181U7 c9181u7 = (C9181U7) c9402s0.f39684c.get(c9402s0.m15636f());
                        boolean m9023c = AbstractC5444k.m9023c((c9181u7 == null || (c7365r = c9181u7.f38650l) == null) ? null : (InterfaceC9110M7) AbstractC1147p.m2308T0(c7365r), new C9092K7("App"));
                        EnumC9062H4 enumC9062H4 = (EnumC9062H4) AbstractC1147p.m2299K0(m15169d.m15167b());
                        if (m9023c) {
                            C9181U7 m15643m = c9402s0.m15643m(enumC9062H4);
                            m15643m.m15325v(EnumC9336k8.f39329p);
                            m15643m.m15319p(new C9092K7("App"));
                        }
                        c9402s0.m15644n(enumC9062H4);
                    }
                }
                return c0900b;
            case 26:
                AbstractC5444k.m9028h((C5089I) obj, "$this$DisposableEffect");
                C9311i3 c9311i3 = new C9311i3(i14, (InterfaceC5122Z) obj2);
                C11122w c11122w2 = (C11122w) obj3;
                c11122w2.mo5656E0(c9311i3);
                return new C0145s(c11122w2, i11, c9311i3);
            case 27:
                C10516Y c10516y3 = (C10516Y) obj;
                AbstractC5444k.m9028h(c10516y3, "$this$graphicsLayer");
                C5128c0 c5128c0 = (C5128c0) obj3;
                c10516y3.m16930l(c5128c0.m8386f());
                c10516y3.m16931m(c5128c0.m8386f());
                InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) obj2;
                c10516y3.m16936s(C10333c.m16533f(((C10333c) interfaceC5122Z2.getValue()).f44133a));
                c10516y3.m16937u(C10333c.m16534g(((C10333c) interfaceC5122Z2.getValue()).f44133a));
                return c0900b;
            case 28:
                C10516Y c10516y4 = (C10516Y) obj;
                AbstractC5444k.m9028h(c10516y4, "$this$graphicsLayer");
                InterfaceC5113U0 interfaceC5113U0 = (InterfaceC5113U0) obj2;
                c10516y4.m16930l(((Number) interfaceC5113U0.getValue()).floatValue());
                c10516y4.m16931m(((Number) ((C11363c) obj3).m18567d()).floatValue() * ((Number) interfaceC5113U0.getValue()).floatValue());
                return c0900b;
            default:
                AbstractC5444k.m9028h((C1854e0) obj, "$this$KeyboardActions");
                InterfaceC1599e1 interfaceC1599e1 = (InterfaceC1599e1) obj3;
                if (interfaceC1599e1 != null) {
                    ((C1655x0) interfaceC1599e1).m3563a();
                }
                ((InterfaceC5040a) obj2).mo15a();
                return c0900b;
        }
    }
}
