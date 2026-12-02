package p005A4;

import android.graphics.Bitmap;
import androidx.work.impl.WorkDatabase;
import com.anilili.data.model.Category;
import com.anilili.data.model.EpisodeItem;
import com.anilili.data.model.Media;
import com.anilili.data.model.MediaListEntry;
import com.anilili.data.model.ProviderData;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.URI;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipOutputStream;
import org.chromium.net.UrlRequest;
import p003A2.C0064d0;
import p004A3.C0137k;
import p009B0.C0307x;
import p026D.C0482E;
import p026D.C0505m;
import p031D4.C0598L;
import p031D4.C0611Z;
import p031D4.C0633v;
import p039E4.C0799B;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0913l;
import p044F0.AbstractC1006T;
import p044F0.AbstractC1007U;
import p047F3.ExecutorC1083v;
import p050F6.AbstractC1132a;
import p050F6.AbstractC1138g;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.C1127I;
import p050F6.C1157z;
import p068H7.C1497g;
import p078J.C1883t;
import p091K4.AbstractC2659w1;
import p091K4.C2130Ja;
import p091K4.C2214Pa;
import p091K4.C2434g0;
import p100L4.C2792A;
import p109M4.C3055m0;
import p109M4.C3057n0;
import p121O0.AbstractC3234v;
import p121O0.C3223k;
import p125O4.AbstractC3362b3;
import p125O4.AbstractC3369d0;
import p125O4.C3374e0;
import p129P.AbstractC3487a;
import p129P.AbstractC3488b;
import p129P.AbstractC3489c;
import p140Q3.AbstractC3656a;
import p150R4.C3863b0;
import p172U1.C4708q0;
import p174U3.AbstractC4759u;
import p174U3.C4757s;
import p184V4.C4977g;
import p184V4.EnumC5007q;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5147m;
import p188W.C5089I;
import p188W.C5130d0;
import p193W4.AbstractC5275J0;
import p193W4.C5257D0;
import p193W4.C5318Y;
import p193W4.C5379n2;
import p193W4.C5387p2;
import p193W4.C5399s2;
import p193W4.C5411w;
import p195W6.AbstractC5444k;
import p241b7.C6433e;
import p241b7.C6434f;
import p247c4.C6507p;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7045l;
import p266e7.C7047n;
import p266e7.EnumC7048o;
import p290h4.C7583n;
import p301i6.AbstractC8318Q;
import p304j$.time.LocalDate;
import p333m0.AbstractC10102f;
import p333m0.AbstractC10108l;
import p349o.AbstractC10303E;
import p350o0.C10336f;
import p359p0.C10548x;
import p361p2.C10572m;
import p361p2.C10573n;
import p377r0.InterfaceC10742d;
import p395t2.C10983f;
import p423w7.C11837A;
import p442z0.AbstractC12295c;
import p449z7.C12476J;

/* renamed from: A4.f */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0158f implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f569m;

    /* renamed from: n */
    public final /* synthetic */ Object f570n;

    public /* synthetic */ C0158f(int i8, Object obj) {
        this.f569m = i8;
        this.f570n = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:160:0x04bb, code lost:
    
        if (r2 != r0) goto L154;
     */
    /* JADX WARN: Type inference failed for: r2v19, types: [java.lang.Object, java.util.Map] */
    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo350c(Object obj) {
        Object obj2;
        Bitmap copy;
        String str;
        Object obj3;
        String str2;
        String m8801a;
        Object obj4;
        int i8 = 6;
        r13 = false;
        r13 = false;
        boolean z8 = false;
        int i9 = 0;
        int i10 = 1;
        switch (this.f569m) {
            case 0:
                ((Integer) obj).getClass();
                C6434f c6434f = new C6434f(1, 4, 1);
                ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(c6434f, 10));
                C6433e it = c6434f.iterator();
                while (it.f25940o) {
                    it.mo2221a();
                    arrayList.add(Character.valueOf("23456789ABCDEFGHJKMNPQRSTVWXYZ".charAt(((SecureRandom) this.f570n).nextInt(30))));
                }
                return AbstractC1147p.m2306R0(arrayList, "", null, null, 0, null, null, 62);
            case 1:
                C0633v c0633v = (C0633v) this.f570n;
                C0611Z c0611z = (C0611Z) obj;
                AbstractC5444k.m9028h(c0611z, "closed");
                if (C0598L.f2135h == c0633v) {
                    C0598L.f2135h = null;
                    C0598L.f2136i = null;
                    if (c0611z.m1468a()) {
                        C0598L.f2128a.m1453e();
                    }
                }
                return C0900B.f3255a;
            case 2:
                return Boolean.valueOf(((Double) obj).doubleValue() < ((C0799B) this.f570n).f2864d);
            case 3:
                return Boolean.valueOf(((Double) obj).doubleValue() <= ((double) ((MediaListEntry) this.f570n).getProgress()));
            case 4:
                return obj == ((AbstractC1132a) this.f570n) ? "(this Collection)" : String.valueOf(obj);
            case 5:
                Map.Entry entry = (Map.Entry) obj;
                AbstractC5444k.m9028h(entry, "it");
                AbstractC1138g abstractC1138g = (AbstractC1138g) this.f570n;
                StringBuilder sb = new StringBuilder();
                Object key = entry.getKey();
                sb.append(key == abstractC1138g ? "(this Map)" : String.valueOf(key));
                sb.append('=');
                Object value = entry.getValue();
                sb.append(value != abstractC1138g ? String.valueOf(value) : "(this Map)");
                return sb.toString();
            case 6:
                String name = ((NetworkInterface) this.f570n).getName();
                String hostAddress = ((InetAddress) obj).getHostAddress();
                return new C0911j(name, hostAddress != null ? hostAddress : "");
            case 7:
                String str3 = (String) obj;
                AbstractC5444k.m9028h(str3, "it");
                String str4 = (String) this.f570n.get(str3);
                return str4 == null ? "" : str4;
            case 8:
                C11837A c11837a = (C11837A) obj;
                AbstractC5444k.m9028h(c11837a, "$this$putJsonObject");
                AbstractC10108l.m16138q0(c11837a, "version", 1);
                ((C2434g0) this.f570n).f8810c.getClass();
                AbstractC10108l.m16139r0(c11837a, "sha256Hash", "d405d0edd690624b66baba3068e0edc3ac90f1597d898a1ec8db4e5c43c00fec");
                return C0900B.f3255a;
            case 9:
                C0064d0 c0064d0 = (C0064d0) this.f570n;
                String str5 = (String) obj;
                AbstractC5444k.m9028h(str5, "title");
                try {
                    List list = AbstractC2659w1.f9521a;
                    obj2 = AbstractC2659w1.m4895f(c0064d0.m209e("catalogo", new C0911j("search", str5)));
                } catch (Throwable th) {
                    obj2 = AbstractC4759u.m7903z(th);
                }
                C1157z c1157z = C1157z.f3959m;
                boolean z9 = obj2 instanceof C0913l;
                Object obj5 = obj2;
                if (z9) {
                    obj5 = c1157z;
                }
                return AbstractC1147p.m2292D0((Iterable) obj5);
            case 10:
                C0911j c0911j = (C0911j) obj;
                AbstractC5444k.m9028h(c0911j, "<destruct>");
                return (List) ((C2214Pa) this.f570n).mo350c((C2130Ja) c0911j.f3269n);
            case 11:
                String str6 = (String) obj;
                AbstractC5444k.m9028h(str6, "line");
                Charset charset = StandardCharsets.UTF_8;
                AbstractC5444k.m9027g(charset, "UTF_8");
                byte[] bytes = str6.getBytes(charset);
                AbstractC5444k.m9027g(bytes, "getBytes(...)");
                ZipOutputStream zipOutputStream = (ZipOutputStream) this.f570n;
                zipOutputStream.write(bytes);
                zipOutputStream.write(10);
                return C0900B.f3255a;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                String str7 = (String) obj;
                AbstractC5444k.m9028h(str7, "tag");
                C4757s c4757s = (C4757s) this.f570n;
                WorkDatabase workDatabase = c4757s.f18820c;
                C6507p c6507p = c4757s.f18821d;
                AbstractC5444k.m9028h(workDatabase, "<this>");
                AbstractC5444k.m9028h(c6507p, "executor");
                C0505m c0505m = new C0505m(str7, i8);
                ExecutorC1083v executorC1083v = (ExecutorC1083v) c6507p.f26249a;
                AbstractC5444k.m9027g(executorC1083v, "executor.serialTaskExecutor");
                List list2 = (List) AbstractC3489c.m6436P(executorC1083v, "loadStatusFuture", new C0137k(c0505m, workDatabase)).f31026n.get(2L, TimeUnit.SECONDS);
                AbstractC5444k.m9025e(list2);
                Map m6814u = AbstractC3656a.m6814u(new C3055m0(list2, false ? 1 : 0));
                return str7 + ": total=" + list2.size() + " states=" + m6814u;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                Bitmap bitmap = (Bitmap) obj;
                if (bitmap == null || bitmap.isRecycled()) {
                    C3057n0.f11008a.m5415e("Artwork bitmap was recycled before the session could copy it");
                    throw new IllegalStateException("Artwork bitmap was already recycled");
                }
                C0482E c0482e = (C0482E) this.f570n;
                c0482e.getClass();
                int max = Math.max(bitmap.getWidth(), bitmap.getHeight());
                int i11 = c0482e.f1710n;
                if (max > i11) {
                    float f8 = i11 / max;
                    int width = (int) (bitmap.getWidth() * f8);
                    if (width < 1) {
                        width = 1;
                    }
                    int height = (int) (bitmap.getHeight() * f8);
                    if (height < 1) {
                        height = 1;
                    }
                    copy = Bitmap.createScaledBitmap(bitmap, width, height, true);
                    AbstractC5444k.m9027g(copy, "createScaledBitmap(...)");
                    break;
                }
                Bitmap.Config config = bitmap.getConfig();
                if (config == null) {
                    config = Bitmap.Config.ARGB_8888;
                }
                copy = bitmap.copy(config, false);
                if (copy == null) {
                    throw new IllegalStateException("Artwork bitmap could not be copied");
                }
                return copy;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                return AbstractC1147p.m2292D0(((ProviderData) obj).episodes((Category) this.f570n));
            case AbstractC12295c.f51960e /* 15 */:
                return Integer.valueOf(((C4708q0) this.f570n).f18452d[((Integer) obj).intValue()].f18572v);
            case 16:
                AbstractC8318Q abstractC8318Q = ((C10983f) this.f570n).m17947f(((Integer) obj).intValue()).f18708a;
                AbstractC5444k.m9027g(abstractC8318Q, "getGroups(...)");
                return AbstractC1147p.m2292D0(abstractC8318Q);
            case 17:
                int intValue = ((Integer) obj).intValue();
                if (intValue > 0) {
                    C3057n0.f11008a.m5415e("Episode export dropped backward audio id=" + ((C3374e0) this.f570n).f12175a + " samples=" + intValue);
                }
                return C0900B.f3255a;
            case 18:
                C7045l c7045l = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l, "match");
                List m12369r1 = AbstractC7049p.m12369r1((CharSequence) ((C1127I) c7045l.m12317a()).get(2), new char[]{','}, 0, 6);
                ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(m12369r1, 10));
                Iterator it2 = m12369r1.iterator();
                while (it2.hasNext()) {
                    AbstractC0165m.m382E((String) it2.next(), arrayList2);
                }
                ArrayList arrayList3 = new ArrayList(AbstractC1149r.m2354q0(arrayList2, 10));
                int size = arrayList2.size();
                int i12 = 0;
                while (i12 < size) {
                    Object obj6 = arrayList2.get(i12);
                    i12++;
                    int i13 = i9 + 1;
                    if (i9 < 0) {
                        AbstractC1148q.m2353p0();
                        throw null;
                    }
                    String str8 = (String) obj6;
                    if (i9 < 4) {
                        int i14 = i9 % 2;
                        C0911j c0911j2 = (C0911j) this.f570n;
                        str8 = AbstractC3362b3.m6007k(((Number) (i14 == 0 ? c0911j2.f3268m : c0911j2.f3269n)).doubleValue(), str8);
                    }
                    arrayList3.add(str8);
                    i9 = i13;
                }
                return "\\" + ((C1127I) c7045l.m12317a()).get(1) + "(" + AbstractC1147p.m2306R0(arrayList3, ",", null, null, 0, null, null, 62) + ")";
            case 19:
                C10572m c10572m = (C10572m) obj;
                AbstractC5444k.m9028h(c10572m, "it");
                if (AbstractC5444k.m9023c(c10572m.f44847c, ((C10573n) this.f570n).f44852d) && c10572m.f44845a != null && AbstractC3369d0.m6019b(c10572m.f44846b.f18554d, c10572m.f44848d, false)) {
                    z8 = true;
                }
                return Boolean.valueOf(z8);
            case 20:
                AbstractC5444k.m9028h((C5089I) obj, "$this$DisposableEffect");
                C3863b0 c3863b0 = (C3863b0) this.f570n;
                C5130d0 c5130d0 = c3863b0.f14052a;
                c5130d0.m8390g(c5130d0.m8389f() + 1);
                return new C1883t(i10, c3863b0);
            case 21:
                C3223k c3223k = (C3223k) obj;
                AbstractC5444k.m9028h(c3223k, "$this$semantics");
                AbstractC3234v.m5632c(c3223k);
                AbstractC3234v.m5635f(c3223k, "Episode " + ((EpisodeItem) this.f570n).getDisplayNumber() + ", not released yet");
                return C0900B.f3255a;
            case 22:
                InterfaceC10742d interfaceC10742d = (InterfaceC10742d) obj;
                AbstractC5444k.m9028h(interfaceC10742d, "$this$drawBehind");
                C7583n c7583n = (C7583n) this.f570n;
                long mo13178i = c7583n.mo13178i();
                if (mo13178i != 9205357640488583168L && C10336f.m16555e(mo13178i) > 0.0f && C10336f.m16552b(mo13178i) > 0.0f) {
                    long mo2902c = interfaceC10742d.mo2902c();
                    float max2 = Math.max(C10336f.m16552b(mo2902c) / C10336f.m16552b(mo13178i), (C10336f.m16555e(mo2902c) * 0.5f) / C10336f.m16555e(mo13178i));
                    float m16555e = C10336f.m16555e(mo13178i) * max2;
                    float m16555e2 = C10336f.m16555e(mo2902c) * 0.35f;
                    float m6300D = AbstractC3487a.m6300D(((C10336f.m16555e(mo2902c) * 1.35f) / 2.0f) - (m16555e / 2.0f), C10336f.m16555e(mo2902c) - m16555e, Math.max(C10336f.m16555e(mo2902c) - m16555e, m16555e2));
                    float max3 = Math.max(m6300D, m16555e2);
                    float m16555e3 = (C10336f.m16555e(mo2902c) * 0.1f) + max3;
                    ((C0307x) interfaceC10742d.mo2890C().f26214n).m724P(m6300D, 0.0f);
                    try {
                        c7583n.m18416g(interfaceC10742d, AbstractC10102f.m16043J(C10336f.m16555e(mo13178i) * max2, C10336f.m16552b(mo13178i) * max2), 1.0f, null);
                        ((C0307x) interfaceC10742d.mo2890C().f26214n).m724P(-m6300D, -0.0f);
                        AbstractC10303E.m16457k(interfaceC10742d, C2792A.m5114t(new C0911j[]{new C0911j(Float.valueOf(0.0f), new C10548x(C10548x.f44720h)), new C0911j(Float.valueOf(1.0f), new C10548x(C10548x.f44714b))}, max3, m16555e3, 8), 0L, 0L, 0.0f, null, null, 62);
                    } catch (Throwable th2) {
                        ((C0307x) interfaceC10742d.mo2890C().f26214n).m724P(-m6300D, -0.0f);
                        throw th2;
                    }
                } else {
                    c7583n.m18416g(interfaceC10742d, interfaceC10742d.mo2902c(), 1.0f, null);
                }
                return C0900B.f3255a;
            case 23:
                return ((Media) ((ArrayList) this.f570n).get(((Integer) obj).intValue())).getSeasonYear();
            case 24:
                AbstractC1006T abstractC1006T = (AbstractC1006T) obj;
                AbstractC5444k.m9028h(abstractC1006T, "$this$layout");
                AbstractC1006T.m2108d(0, 0, abstractC1006T, (AbstractC1007U) this.f570n);
                return C0900B.f3255a;
            case 25:
                EnumC5007q enumC5007q = (EnumC5007q) obj;
                AbstractC5444k.m9028h(enumC5007q, "it");
                boolean contains = ((C4977g) this.f570n).f20054b.contains(enumC5007q);
                String str9 = enumC5007q.f20266m;
                return contains ? AbstractC5147m.m8427F("-", str9) : str9;
            case 26:
                C5399s2 c5399s2 = (C5399s2) obj;
                AbstractC5444k.m9028h(c5399s2, "it");
                return Boolean.valueOf(c5399s2.f21973a.f21844a == ((C5379n2) this.f570n).f21844a);
            case 27:
                C5411w c5411w = (C5411w) this.f570n;
                C7045l c7045l2 = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l2, "image");
                String str10 = (String) ((C1127I) c7045l2.m12317a()).get(1);
                Iterator it3 = AbstractC1148q.m2345h0("data-src", "data-lazy-src", "src").iterator();
                while (true) {
                    if (it3.hasNext()) {
                        String m8442m = AbstractC5147m.m8442m((String) it3.next(), "=[\"']\\s*([^\"']+)[\"']");
                        EnumC7048o enumC7048o = EnumC7048o.f28389n;
                        AbstractC5444k.m9028h(m8442m, "pattern");
                        Pattern compile = Pattern.compile(m8442m, C2792A.m5099a(2));
                        AbstractC5444k.m9027g(compile, "compile(...)");
                        AbstractC5444k.m9028h(str10, "input");
                        Matcher matcher = compile.matcher(str10);
                        AbstractC5444k.m9027g(matcher, "matcher(...)");
                        C7045l m6403k = AbstractC3488b.m6403k(matcher, 0, str10);
                        str = (m6403k == null || (str2 = (String) ((C1127I) m6403k.m12317a()).get(1)) == null) ? null : AbstractC7049p.m12333E1(str2).toString();
                        if (str != null) {
                        }
                    } else {
                        str = null;
                    }
                }
                if (str == null) {
                    return null;
                }
                try {
                    obj3 = new URI(c5411w.f22018b).resolve(str).toString();
                } catch (Throwable th3) {
                    obj3 = AbstractC4759u.m7903z(th3);
                }
                boolean z10 = obj3 instanceof C0913l;
                Object obj7 = obj3;
                if (z10) {
                    obj7 = null;
                }
                String str11 = (String) obj7;
                if (str11 == null || !AbstractC7056w.m12391I0(str11, "https://", false)) {
                    return null;
                }
                return str11;
            case 28:
                C12476J c12476j = (C12476J) obj;
                AbstractC5444k.m9028h(c12476j, "it");
                C5257D0 c5257d0 = C5257D0.f21180a;
                return C5257D0.m8771s((C1497g) this.f570n, c12476j);
            default:
                C7045l c7045l3 = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l3, "match");
                String m8801a2 = AbstractC5275J0.m8801a((String) ((C1127I) c7045l3.m12317a()).get(1), "class");
                if (!new C7047n("\\s+").m12328h(m8801a2 != null ? m8801a2 : "", 0).contains("o_chapter-container") || (m8801a = AbstractC5275J0.m8801a((String) ((C1127I) c7045l3.m12317a()).get(1), "name")) == null) {
                    return null;
                }
                String m8806f = AbstractC5275J0.m8806f((String) ((C1127I) c7045l3.m12317a()).get(2));
                Pattern compile2 = Pattern.compile("[A-Z][a-z]+ \\d{1,2}, \\d{4}");
                AbstractC5444k.m9027g(compile2, "compile(...)");
                AbstractC5444k.m9028h(m8806f, "input");
                Matcher matcher2 = compile2.matcher(m8806f);
                AbstractC5444k.m9027g(matcher2, "matcher(...)");
                C7045l m6403k2 = AbstractC3488b.m6403k(matcher2, 0, m8806f);
                if (m6403k2 == null) {
                    return null;
                }
                try {
                    obj4 = LocalDate.parse(m6403k2.m12319c(), AbstractC5275J0.f21305b);
                } catch (Throwable th4) {
                    obj4 = AbstractC4759u.m7903z(th4);
                }
                boolean z11 = obj4 instanceof C0913l;
                Object obj8 = obj4;
                if (z11) {
                    obj8 = null;
                }
                LocalDate localDate = (LocalDate) obj8;
                if (localDate == null) {
                    return null;
                }
                C5387p2 c5387p2 = (C5387p2) this.f570n;
                String m8872a = c5387p2.m8872a();
                String localDate2 = localDate.toString();
                AbstractC5444k.m9027g(localDate2, "toString(...)");
                return new C5318Y(c5387p2.f21901a, c5387p2.f21903c, c5387p2.f21902b, m8872a, localDate2, "Chapter ".concat(m8801a), false, (String) null, (Long) null, (String) null, 896);
        }
    }
}
