package p320k5;

import android.os.SystemClock;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import p008B.AbstractC0203L;
import p041E6.C0900B;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.C1157z;
import p068H7.C1497g;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p111M6.AbstractC3103i;
import p129P.AbstractC3487a;
import p152R6.AbstractC4000l;
import p167T4.C4539N;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p195W6.C5456w;
import p195W6.C5457x;
import p266e7.AbstractC7034a;
import p266e7.AbstractC7049p;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p301i6.AbstractC8318Q;
import p304j$.time.Instant;
import p349o.AbstractC10303E;
import p361p2.AbstractC10575p;
import p361p2.C10568i;
import p361p2.C10571l;
import p361p2.C10572m;
import p361p2.C10573n;
import p361p2.C10574o;
import p449z7.C12470D;
import p449z7.C12472F;
import p449z7.C12504y;
import p449z7.C12505z;

/* renamed from: k5.M2 */
/* loaded from: classes3.dex */
public final class C9105M2 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f38221q;

    /* renamed from: r */
    public final /* synthetic */ File f38222r;

    /* renamed from: s */
    public final /* synthetic */ C9162S6 f38223s;

    /* renamed from: t */
    public final /* synthetic */ long f38224t;

    /* renamed from: u */
    public final /* synthetic */ C9127O6 f38225u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9105M2(File file, C9162S6 c9162s6, long j8, C9127O6 c9127o6, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f38222r = file;
        this.f38223s = c9162s6;
        this.f38224t = j8;
        this.f38225u = c9127o6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x094e  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0a2a  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0ab5  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0b60  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0a4d  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x09f1  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x08f4  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0a67  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x07fc  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0791  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x07c4  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x064a  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x05de  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0b69  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x045b  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0b71  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0450  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0477  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x04a1  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x05d7  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0634  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0650  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0772  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x07f7  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0824  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x08c5  */
    /* JADX WARN: Type inference failed for: r0v120, types: [V6.e] */
    /* JADX WARN: Type inference failed for: r0v14, types: [V6.e] */
    /* JADX WARN: Type inference failed for: r0v231, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v237, types: [V6.e] */
    /* JADX WARN: Type inference failed for: r0v42, types: [V6.e] */
    /* JADX WARN: Type inference failed for: r0v70, types: [V6.e] */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v17, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v49, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v55 */
    /* JADX WARN: Type inference failed for: r3v17, types: [V6.e] */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:112:0x0b2f -> B:12:0x0b40). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:118:0x0a4d -> B:30:0x049b). Please report as a decompilation issue!!! */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m15228s(File file, AbstractC10575p abstractC10575p, long j8, C9127O6 c9127o6, C9162S6 c9162s6, String str, String str2, boolean z8, AbstractC3097c abstractC3097c) {
        C9087K2 c9087k2;
        char c6;
        boolean z9;
        C10571l c10571l;
        Collection collection;
        LinkedHashMap linkedHashMap;
        EnumC2975a enumC2975a;
        String str3;
        C5457x c5457x;
        String str4;
        long j9;
        Long l8;
        Integer num;
        String str5;
        C9127O6 c9127o62;
        C9162S6 c9162s62;
        C5456w c5456w;
        long j10;
        C5456w c5456w2;
        long j11;
        File file2;
        C9087K2 c9087k22;
        String str6;
        Integer num2;
        boolean z10;
        C5456w c5456w3;
        String str7;
        C9162S6 c9162s63;
        long j12;
        C5457x c5457x2;
        EnumC2975a enumC2975a2;
        long j13;
        Object obj;
        String str8;
        String str9;
        File file3;
        String str10;
        C10568i c10568i;
        C9127O6 c9127o63;
        long j14;
        boolean z11;
        long j15;
        long j16;
        int i8;
        String str11;
        C5456w c5456w4;
        Map map;
        Iterator it;
        C12505z c12505z;
        String str12;
        Integer num3;
        Collection collection2;
        C9162S6 c9162s64;
        C5456w c5456w5;
        long j17;
        C10571l c10571l2;
        EnumC2975a enumC2975a3;
        C5457x c5457x3;
        boolean z12;
        String str13;
        int i9;
        String str14;
        File file4;
        String str15;
        C10568i c10568i2;
        String str16;
        long j18;
        long j19;
        long j20;
        long j21;
        String str17;
        C5457x c5457x4;
        Collection collection3;
        C9127O6 c9127o64;
        C9087K2 c9087k23;
        EnumC2975a enumC2975a4;
        Map map2;
        C9162S6 c9162s65;
        Iterator it2;
        C12505z c12505z2;
        File file5;
        C10568i c10568i3;
        boolean z13;
        long j22;
        long j23;
        int i10;
        C5456w c5456w6;
        Map map3;
        Iterator it3;
        String str18;
        long j24;
        String str19;
        String str20;
        Collection collection4;
        ?? r3;
        C9087K2 c9087k24;
        EnumC2975a enumC2975a5;
        C10571l c10571l3;
        C5457x c5457x5;
        Integer num4;
        C12505z c12505z3;
        long j25;
        C9162S6 c9162s66;
        C5456w c5456w7;
        Collection collection5;
        C9162S6 c9162s67;
        int i11;
        C5457x c5457x6;
        long j26;
        boolean z14;
        long j27;
        long j28;
        Iterator it4;
        Map map4;
        C10571l c10571l4;
        Integer num5;
        C9127O6 c9127o65;
        long j29;
        C12505z c12505z4;
        C5456w c5456w8;
        Long l9;
        Collection collection6;
        long j30;
        long j31;
        long j32;
        Collection collection7;
        EnumC2975a enumC2975a6;
        String str21;
        C9087K2 c9087k25;
        C5456w c5456w9;
        Long l10;
        C10571l c10571l5;
        boolean z15;
        String str22;
        Integer num6;
        C9127O6 c9127o66;
        int i12;
        File file6;
        File file7;
        boolean z16;
        EnumC2975a enumC2975a7;
        LinkedHashMap linkedHashMap2;
        Integer num7;
        String str23;
        C5456w c5456w10;
        C9087K2 c9087k26;
        long j33;
        long j34;
        Map map5;
        C9127O6 c9127o67;
        int i13;
        long j35;
        Integer num8;
        Long l11;
        File file8;
        long j36;
        boolean z17;
        int i14;
        EnumC2975a enumC2975a8;
        long j37;
        Integer num9;
        Map map6;
        long j38;
        long j39;
        boolean z18;
        long j40;
        C10571l c10571l6;
        Iterator it5;
        C9087K2 c9087k27;
        C9162S6 c9162s68;
        C12505z c12505z5;
        C9127O6 c9127o68;
        long j41;
        String str24;
        Integer num10;
        C10568i c10568i4;
        C12505z m19796k;
        String str25;
        long j42;
        long j43;
        long j44;
        long j45;
        boolean z19;
        Integer num11;
        C5456w c5456w11;
        C9087K2 c9087k28;
        C5456w c5456w12;
        C10571l c10571l7;
        C9162S6 c9162s69;
        Iterator it6;
        C12505z c12505z6;
        String str26;
        Map map7;
        C10568i c10568i5;
        C10568i c10568i6;
        C9127O6 c9127o69;
        String str27;
        C9162S6 c9162s610;
        Iterator it7;
        Map map8;
        C10568i c10568i7;
        String str28;
        Iterator it8;
        C10568i c10568i8;
        String str29;
        Map map9;
        C9127O6 c9127o610;
        Collection collection8;
        File file9;
        String str30;
        Integer num12;
        long j46;
        String str31;
        C10568i c10568i9;
        String str32;
        String l12;
        String str33;
        C5457x c5457x7;
        LinkedHashMap linkedHashMap3;
        C9087K2 c9087k29;
        String str34;
        Long l13;
        long j47;
        int size;
        long j48;
        if (abstractC3097c instanceof C9087K2) {
            c9087k2 = (C9087K2) abstractC3097c;
            int i15 = c9087k2.f38124O;
            if ((i15 & Integer.MIN_VALUE) != 0) {
                c9087k2.f38124O = i15 - Integer.MIN_VALUE;
                Object obj2 = c9087k2.f38123N;
                EnumC2975a enumC2975a9 = EnumC2975a.f10724m;
                switch (c9087k2.f38124O) {
                    case 0:
                        c6 = 0;
                        AbstractC4759u.m7881Y(obj2);
                        File file10 = new File(file, str2);
                        file10.mkdirs();
                        Collection arrayList = new ArrayList();
                        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                        C5456w c5456w13 = new C5456w();
                        C5456w c5456w14 = new C5456w();
                        c5456w14.f22112m = 1L;
                        C5457x c5457x8 = new C5457x();
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        z9 = z8;
                        c10571l = abstractC10575p instanceof C10571l ? (C10571l) abstractC10575p : null;
                        collection = arrayList;
                        linkedHashMap = linkedHashMap4;
                        enumC2975a = enumC2975a9;
                        str3 = "url";
                        c5457x = c5457x8;
                        str4 = "Required value was null.";
                        j9 = elapsedRealtime;
                        l8 = null;
                        num = null;
                        str5 = null;
                        c9127o62 = c9127o6;
                        c9162s62 = c9162s6;
                        c5456w = c5456w14;
                        j10 = j8;
                        c5456w2 = c5456w13;
                        j11 = 0;
                        file2 = file10;
                        c9087k22 = c9087k2;
                        str6 = str;
                        if (j11 >= 1000 * j10) {
                            collection6 = collection;
                            File file11 = new File(file2, "media.m3u8");
                            AbstractC4000l.m7140B0(file11, AbstractC1147p.m2306R0(AbstractC1147p.m2318d1(AbstractC1147p.m2317c1(AbstractC1148q.m2345h0("#EXTM3U", "#EXT-X-VERSION:6", AbstractC10303E.m16468v(c5456w.f22112m, "#EXT-X-TARGETDURATION:"), AbstractC10303E.m16468v(c5456w2.f22112m, "#EXT-X-MEDIA-SEQUENCE:")), collection6), "#EXT-X-ENDLIST"), "\n", null, "\n", 0, null, null, 58), AbstractC7034a.f28352a);
                            return file11;
                        }
                        if (c10571l == null) {
                            c9087k22.f38129t = c9127o62;
                            c9087k22.f38130u = c9162s62;
                            c9087k22.f38131v = str6;
                            c9087k22.f38132w = file2;
                            c9087k22.f38133x = (List) collection;
                            c9087k22.f38134y = linkedHashMap;
                            c9087k22.f38135z = l8;
                            c9087k22.f38110A = c5456w2;
                            c9087k22.f38111B = c5456w;
                            c9087k22.f38112C = num;
                            c9087k22.f38113D = c5457x;
                            c9087k22.f38114E = str5;
                            long j49 = j10;
                            c9087k22.f38125p = j49;
                            boolean z20 = z9;
                            c9087k22.f38121L = z20;
                            long j50 = j11;
                            c9087k22.f38126q = j50;
                            j12 = j50;
                            c9087k22.f38127r = j9;
                            c9087k22.f38124O = 1;
                            obj = m15230u(c9162s62, str6, c9087k22);
                            enumC2975a2 = enumC2975a;
                            if (obj == enumC2975a2) {
                                return enumC2975a2;
                            }
                            z10 = z20;
                            c5456w3 = c5456w2;
                            c9162s63 = c9162s62;
                            str7 = str6;
                            c5457x2 = c5457x;
                            c9087k2 = c9087k22;
                            j13 = j49;
                            num2 = num;
                            Collection collection9 = collection;
                            AbstractC5444k.m9026f(obj, "null cannot be cast to non-null type androidx.media3.exoplayer.hls.playlist.HlsMediaPlaylist");
                            String str35 = str7;
                            c9087k29 = c9087k2;
                            str6 = str35;
                            c5457x7 = c5457x2;
                            l13 = l8;
                            c9162s62 = c9162s63;
                            c10571l2 = (C10571l) obj;
                            linkedHashMap3 = linkedHashMap;
                            file8 = file2;
                            str34 = str5;
                            c5456w4 = c5456w;
                            c5456w5 = c5456w3;
                            collection7 = collection9;
                            long j51 = j12;
                            C9127O6 c9127o611 = c9127o62;
                            String str36 = c10571l2.f44864a;
                            AbstractC5444k.m9027g(str36, "baseUri");
                            C12504y c12504y = new C12504y();
                            C9162S6 c9162s611 = c9162s62;
                            c12504y.m19782i(null, str36);
                            C12505z m19777d = c12504y.m19777d();
                            AbstractC8318Q abstractC8318Q = c10571l2.f44839r;
                            long j52 = c10571l2.f44832k;
                            if (l13 != null) {
                                j47 = j52;
                                j48 = l13.longValue();
                            } else {
                                j47 = j52;
                                if (c10571l2.f44836o || abstractC8318Q.size() - 1 < 0) {
                                    size = 0;
                                }
                                j48 = j47 + size;
                                c5456w5.f22112m = j48;
                            }
                            if (j48 < j47) {
                                throw new IllegalStateException("Part of the live recording expired.");
                            }
                            it = abstractC8318Q.iterator();
                            enumC2975a8 = enumC2975a2;
                            j27 = j51;
                            j35 = j9;
                            int i16 = 0;
                            c5457x3 = c5457x7;
                            c12505z = m19777d;
                            String str37 = str34;
                            Integer num13 = num2;
                            j36 = j13;
                            z17 = z10;
                            c9162s64 = c9162s611;
                            Long l14 = l13;
                            c9087k23 = c9087k29;
                            long j53 = j48;
                            C9127O6 c9127o612 = c9127o611;
                            ?? r22 = linkedHashMap3;
                            j37 = j53;
                            while (it.hasNext()) {
                                z11 = z17;
                                i8 = i16 + 1;
                                Object next = it.next();
                                j16 = j36;
                                AbstractC5444k.m9027g(next, "next(...)");
                                C10568i c10568i10 = (C10568i) next;
                                long j54 = c10571l2.f44832k + i16;
                                if (j54 < j37) {
                                    z17 = z11;
                                    i16 = i8;
                                    j36 = j16;
                                    c6 = 0;
                                } else {
                                    if (c10568i10.f44819w || c10568i10.f44814r != null) {
                                        throw new IllegalStateException("This part of the broadcast cannot be saved.");
                                    }
                                    int i17 = c10571l2.f44831j + c10568i10.f44812p;
                                    j14 = j54;
                                    if (num13 != null && num13.intValue() != i17) {
                                        collection7.add("#EXT-X-DISCONTINUITY");
                                    }
                                    num3 = new Integer(i17);
                                    String str38 = c10568i10.f44815s;
                                    if (str38 == null) {
                                        str33 = null;
                                    } else {
                                        C12505z m19796k2 = c12505z.m19796k(str38);
                                        if (m19796k2 == null) {
                                            throw new IllegalStateException(str4);
                                        }
                                        str33 = m19796k2.f52740i;
                                    }
                                    String str39 = str4;
                                    if (str33 == null) {
                                        C9127O6 c9127o613 = c9127o612;
                                        str4 = str39;
                                        str27 = str37;
                                        c9162s610 = c9162s64;
                                        j45 = j14;
                                        c10568i7 = c10568i10;
                                        str28 = null;
                                        it7 = it;
                                        map8 = r22;
                                        c9127o64 = c9127o613;
                                        j44 = j37;
                                        j43 = j27;
                                        z19 = z11;
                                        i9 = i8;
                                        j42 = j16;
                                        if (AbstractC5444k.m9023c(str28, str27)) {
                                            Collection collection10 = collection7;
                                            if (str28 == null) {
                                                it8 = it7;
                                                str29 = "#EXT-X-KEY:METHOD=NONE";
                                            } else {
                                                it8 = it7;
                                                str29 = str28;
                                            }
                                            collection10.add(str29);
                                        } else {
                                            it8 = it7;
                                        }
                                        c10568i8 = c10568i7.f44810n;
                                        if (c10568i8 == null) {
                                            String str40 = c10568i8.f44809m;
                                            C10568i c10568i11 = c10568i7;
                                            String str41 = str3;
                                            AbstractC5444k.m9027g(str40, str41);
                                            C12505z m19796k3 = c12505z.m19796k(str40);
                                            if (m19796k3 == null) {
                                                throw new IllegalStateException(str4);
                                            }
                                            str3 = str41;
                                            StringBuilder sb = new StringBuilder();
                                            String str42 = m19796k3.f52740i;
                                            sb.append(str42);
                                            sb.append("|");
                                            C5457x c5457x9 = c5457x3;
                                            c12505z2 = c12505z;
                                            sb.append(c10568i8.f44817u);
                                            sb.append("|");
                                            sb.append(c10568i8.f44818v);
                                            String sb2 = sb.toString();
                                            str26 = (String) map8.get(sb2);
                                            if (str26 == null) {
                                                String m513n = AbstractC0203L.m513n("init-", map8.size(), ".mp4");
                                                File file12 = new File(file8, m513n);
                                                c9087k23.f38129t = c9127o64;
                                                c9087k23.f38130u = c9162s610;
                                                c9087k23.f38131v = str6;
                                                c9087k23.f38132w = file8;
                                                c9087k23.f38133x = (List) collection7;
                                                c9087k23.f38134y = map8;
                                                c9087k23.f38135z = c5456w5;
                                                c9087k23.f38110A = c5456w4;
                                                c9087k23.f38111B = num3;
                                                c5457x4 = c5457x9;
                                                c9087k23.f38112C = c5457x4;
                                                c9087k23.f38113D = str28;
                                                c9087k23.f38114E = c10571l2;
                                                str16 = str28;
                                                c9087k23.f38115F = c12505z2;
                                                c9087k23.f38116G = it8;
                                                c9087k23.f38117H = c10568i11;
                                                c9087k23.f38118I = sb2;
                                                c9087k23.f38119J = m513n;
                                                c9087k23.f38120K = m513n;
                                                c10568i2 = c10568i11;
                                                c9087k23.f38125p = j42;
                                                j21 = j42;
                                                c9087k23.f38121L = z19;
                                                c9087k23.f38126q = j43;
                                                j20 = j43;
                                                c9087k23.f38127r = j44;
                                                j19 = j44;
                                                c9087k23.f38122M = i9;
                                                long j55 = j45;
                                                c9087k23.f38128s = j55;
                                                j18 = j55;
                                                c9087k23.f38124O = 3;
                                                C9162S6 c9162s612 = c9162s610;
                                                Object m15229t = m15229t(c9162s612, str42, file12, c10568i8.f44817u, c10568i8.f44818v, c9087k23);
                                                c9162s65 = c9162s612;
                                                enumC2975a4 = enumC2975a8;
                                                if (m15229t == enumC2975a4) {
                                                    return enumC2975a4;
                                                }
                                                map2 = map8;
                                                collection3 = collection7;
                                                z12 = z19;
                                                str17 = sb2;
                                                str15 = str6;
                                                str14 = m513n;
                                                it2 = it8;
                                                file4 = file8;
                                                str13 = str14;
                                                map2.put(str17, str13);
                                                z19 = z12;
                                                num11 = num3;
                                                str26 = str14;
                                                collection7 = collection3;
                                                c5456w11 = c5456w4;
                                                map7 = map2;
                                                c9087k28 = c9087k23;
                                                c5456w12 = c5456w5;
                                                c10571l7 = c10571l2;
                                                c9162s69 = c9162s65;
                                                it6 = it2;
                                                str6 = str15;
                                                c12505z6 = c12505z2;
                                                str25 = str16;
                                                c10568i5 = c10568i2;
                                                j42 = j21;
                                                j43 = j20;
                                                j44 = j19;
                                                j45 = j18;
                                                if (AbstractC5444k.m9023c(str26, c5457x4.f22113m)) {
                                                    c10568i6 = c10568i5;
                                                    c9127o69 = c9127o64;
                                                } else {
                                                    c10568i6 = c10568i5;
                                                    c9127o69 = c9127o64;
                                                    collection7.add("#EXT-X-MAP:URI=\"" + str26 + "\"");
                                                }
                                                c5457x4.f22113m = str26;
                                                File file13 = file4;
                                                c10571l6 = c10571l7;
                                                file5 = file13;
                                                str24 = str25;
                                                c10568i4 = c10568i6;
                                                c9127o68 = c9127o69;
                                                enumC2975a8 = enumC2975a4;
                                                c5456w6 = c5456w11;
                                                num10 = num11;
                                                z18 = z19;
                                                j39 = j44;
                                                j40 = j43;
                                                j38 = j42;
                                                c5456w7 = c5456w12;
                                                c9087k27 = c9087k28;
                                                collection4 = collection7;
                                                it5 = it6;
                                                c9162s68 = c9162s69;
                                                str20 = str6;
                                                c12505z5 = c12505z6;
                                                map3 = map7;
                                                j41 = j45;
                                                String str43 = str24;
                                                C5457x c5457x10 = c5457x4;
                                                String str44 = "segment-" + j41 + "." + (c10568i4.f44810n != null ? "ts" : "m4s");
                                                String str45 = c10568i4.f44809m;
                                                String str46 = str3;
                                                AbstractC5444k.m9027g(str45, str46);
                                                m19796k = c12505z5.m19796k(str45);
                                                if (m19796k != null) {
                                                    throw new IllegalStateException(str4);
                                                }
                                                str3 = str46;
                                                File file14 = new File(file5, str44);
                                                c9087k27.f38129t = c9127o68;
                                                c9087k27.f38130u = c9162s68;
                                                c9087k27.f38131v = str20;
                                                c9087k27.f38132w = file5;
                                                C9127O6 c9127o614 = c9127o68;
                                                c9087k27.f38133x = (List) collection4;
                                                c9087k27.f38134y = map3;
                                                c9087k27.f38135z = c5456w7;
                                                c9087k27.f38110A = c5456w6;
                                                c9087k27.f38111B = num10;
                                                c5457x5 = c5457x10;
                                                c9087k27.f38112C = c5457x5;
                                                Integer num14 = num10;
                                                c9087k27.f38113D = str43;
                                                c9087k27.f38114E = c10571l6;
                                                c9087k27.f38115F = c12505z5;
                                                c9087k27.f38116G = it5;
                                                c9087k27.f38117H = c10568i4;
                                                c9087k27.f38118I = str44;
                                                c9087k27.f38119J = null;
                                                c9087k27.f38120K = null;
                                                long j56 = j38;
                                                c9087k27.f38125p = j56;
                                                boolean z21 = z18;
                                                c9087k27.f38121L = z21;
                                                long j57 = j40;
                                                c9087k27.f38126q = j57;
                                                j23 = j57;
                                                long j58 = j39;
                                                c9087k27.f38127r = j58;
                                                int i18 = i9;
                                                c9087k27.f38122M = i18;
                                                c9087k27.f38128s = j41;
                                                c9087k27.f38124O = 4;
                                                C9162S6 c9162s613 = c9162s68;
                                                C9087K2 c9087k210 = c9087k27;
                                                Object m15229t2 = m15229t(c9162s613, m19796k.f52740i, file14, c10568i4.f44817u, c10568i4.f44818v, c9087k210);
                                                c9162s66 = c9162s613;
                                                EnumC2975a enumC2975a10 = enumC2975a8;
                                                if (m15229t2 == enumC2975a10) {
                                                    return enumC2975a10;
                                                }
                                                c10568i3 = c10568i4;
                                                enumC2975a5 = enumC2975a10;
                                                c9087k24 = c9087k210;
                                                it3 = it5;
                                                c10571l3 = c10571l6;
                                                str19 = str44;
                                                j25 = j56;
                                                z13 = z21;
                                                j22 = j58;
                                                j24 = j41;
                                                c12505z3 = c12505z5;
                                                str18 = str43;
                                                num4 = num14;
                                                r3 = c9127o614;
                                                i10 = i18;
                                                if (c10571l3.f44837p) {
                                                    num9 = num4;
                                                    c5457x6 = c5457x5;
                                                    map6 = map3;
                                                } else {
                                                    num9 = num4;
                                                    c5457x6 = c5457x5;
                                                    map6 = map3;
                                                    collection4.add("#EXT-X-PROGRAM-DATE-TIME:" + Instant.ofEpochMilli((c10571l3.f44829h + c10568i3.f44813q) / 1000));
                                                }
                                                Collection collection11 = collection4;
                                                Locale locale = Locale.US;
                                                Iterator it9 = it3;
                                                Object[] objArr = new Object[1];
                                                objArr[c6] = new Double(c10568i3.f44811o / 1000000.0d);
                                                collection11.add(String.format(locale, "#EXTINF:%.6f,", Arrays.copyOf(objArr, 1)));
                                                collection11.add(str19);
                                                long j59 = c5456w6.f22112m;
                                                long j60 = c10568i3.f44811o;
                                                c5456w6.f22112m = Math.max(j59, (999999 + j60) / 1000000);
                                                long j61 = j23 + j60;
                                                l9 = new Long(j24 + 1);
                                                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                                                if (z13) {
                                                    enumC2975a9 = enumC2975a5;
                                                    c10571l4 = c10571l3;
                                                    C12505z c12505z7 = c12505z3;
                                                    Map map10 = map6;
                                                    j26 = j22;
                                                    boolean z22 = z13;
                                                    long j62 = j25;
                                                    i13 = i10;
                                                    c9127o67 = r3;
                                                    map5 = map10;
                                                    j27 = j61;
                                                    c9087k23 = c9087k24;
                                                    c12505z = c12505z7;
                                                    it = it9;
                                                    l11 = l9;
                                                    str6 = str20;
                                                    c5456w4 = c5456w6;
                                                    file8 = file5;
                                                    c5456w5 = c5456w7;
                                                    c9162s64 = c9162s66;
                                                    j36 = j62;
                                                    j35 = elapsedRealtime2;
                                                    i14 = 1000;
                                                    z17 = z22;
                                                    num8 = num9;
                                                    if (j27 >= i14 * j36) {
                                                    }
                                                } else {
                                                    Integer num15 = new Integer(AbstractC3487a.m6301E((int) (j61 / (10 * j25)), 0, 100));
                                                    c9087k24.f38129t = r3;
                                                    c9087k24.f38130u = c9162s66;
                                                    c9087k24.f38131v = str20;
                                                    c9087k24.f38132w = file5;
                                                    c9087k24.f38133x = (List) collection4;
                                                    map4 = map6;
                                                    c9087k24.f38134y = map4;
                                                    c9087k24.f38135z = l9;
                                                    c9087k24.f38110A = c5456w7;
                                                    c9087k24.f38111B = c5456w6;
                                                    num5 = num9;
                                                    c9087k24.f38112C = num5;
                                                    c9087k24.f38113D = c5457x6;
                                                    c9087k24.f38114E = str18;
                                                    c9087k24.f38115F = c10571l3;
                                                    c10571l4 = c10571l3;
                                                    C12505z c12505z8 = c12505z3;
                                                    c9087k24.f38116G = c12505z8;
                                                    c9087k24.f38117H = it9;
                                                    c9087k24.f38118I = null;
                                                    long j63 = j25;
                                                    c9087k24.f38125p = j63;
                                                    j28 = j63;
                                                    boolean z23 = z13;
                                                    c9087k24.f38121L = z23;
                                                    c9087k24.f38126q = j61;
                                                    z14 = z23;
                                                    c9087k24.f38127r = elapsedRealtime2;
                                                    long j64 = j22;
                                                    c9087k24.f38128s = j64;
                                                    j26 = j64;
                                                    int i19 = i10;
                                                    c9087k24.f38122M = i19;
                                                    c9087k24.f38124O = 5;
                                                    Object mo3i = r3.mo3i(num15, c9087k24);
                                                    enumC2975a9 = enumC2975a5;
                                                    if (mo3i == enumC2975a9) {
                                                        return enumC2975a9;
                                                    }
                                                    i11 = i19;
                                                    c5456w8 = c5456w6;
                                                    j27 = j61;
                                                    c12505z4 = c12505z8;
                                                    collection5 = collection4;
                                                    j29 = elapsedRealtime2;
                                                    c9162s67 = c9162s66;
                                                    it4 = it9;
                                                    c9127o65 = r3;
                                                    Collection collection12 = collection5;
                                                    l11 = l9;
                                                    str6 = str20;
                                                    c9162s64 = c9162s67;
                                                    collection4 = collection12;
                                                    i13 = i11;
                                                    c9127o67 = c9127o65;
                                                    map5 = map4;
                                                    c12505z = c12505z4;
                                                    it = it4;
                                                    long j65 = j29;
                                                    c5456w4 = c5456w8;
                                                    c9087k23 = c9087k24;
                                                    file8 = file5;
                                                    c5456w5 = c5456w7;
                                                    j36 = j28;
                                                    j35 = j65;
                                                    z17 = z14;
                                                    num8 = num5;
                                                    i14 = 1000;
                                                    if (j27 >= i14 * j36) {
                                                        c9127o66 = c9127o67;
                                                        r22 = map5;
                                                        str22 = str6;
                                                        str21 = str18;
                                                        j31 = j36;
                                                        file6 = file8;
                                                        l10 = l11;
                                                        collection7 = collection4;
                                                        num6 = num8;
                                                        c9087k25 = c9087k23;
                                                        c5456w9 = c5456w4;
                                                        c10571l5 = c10571l4;
                                                        enumC2975a6 = enumC2975a9;
                                                        z15 = z17;
                                                        c5457x3 = c5457x6;
                                                        j32 = j27;
                                                        j30 = j35;
                                                        i12 = 1000;
                                                        if (j32 >= i12 * j31) {
                                                            c5456w2 = c5456w5;
                                                            c5456w = c5456w9;
                                                            collection6 = collection7;
                                                            file2 = file6;
                                                            File file112 = new File(file2, "media.m3u8");
                                                            AbstractC4000l.m7140B0(file112, AbstractC1147p.m2306R0(AbstractC1147p.m2318d1(AbstractC1147p.m2317c1(AbstractC1148q.m2345h0("#EXTM3U", "#EXT-X-VERSION:6", AbstractC10303E.m16468v(c5456w.f22112m, "#EXT-X-TARGETDURATION:"), AbstractC10303E.m16468v(c5456w2.f22112m, "#EXT-X-MEDIA-SEQUENCE:")), collection6), "#EXT-X-ENDLIST"), "\n", null, "\n", 0, null, null, 58), AbstractC7034a.f28352a);
                                                            return file112;
                                                        }
                                                        if (!c10571l5.f44836o) {
                                                            long elapsedRealtime3 = SystemClock.elapsedRealtime() - j30;
                                                            long j66 = c10571l5.f44834m;
                                                            boolean z24 = z15;
                                                            if (elapsedRealtime3 < Math.max(30000L, j66 / 250)) {
                                                                long m6303G = AbstractC3487a.m6303G(j66 / 2000, 300L, 4000L);
                                                                c9087k25.f38129t = c9127o66;
                                                                c9087k25.f38130u = c9162s64;
                                                                c9087k25.f38131v = str22;
                                                                c9087k25.f38132w = file6;
                                                                c9087k25.f38133x = (List) collection7;
                                                                c9087k25.f38134y = r22;
                                                                c9087k25.f38135z = l10;
                                                                c9087k25.f38110A = c5456w5;
                                                                c9087k25.f38111B = c5456w9;
                                                                c9087k25.f38112C = num6;
                                                                c9087k25.f38113D = c5457x3;
                                                                String str47 = str21;
                                                                c9087k25.f38114E = str47;
                                                                c9087k25.f38115F = null;
                                                                c9087k25.f38116G = null;
                                                                c9087k25.f38117H = null;
                                                                c9087k25.f38118I = null;
                                                                Long l15 = l10;
                                                                long j67 = j31;
                                                                c9087k25.f38125p = j67;
                                                                c9087k25.f38121L = z24;
                                                                file7 = file6;
                                                                z16 = z24;
                                                                long j68 = j32;
                                                                c9087k25.f38126q = j68;
                                                                long j69 = j30;
                                                                c9087k25.f38127r = j69;
                                                                c9087k25.f38124O = 6;
                                                                Object m13231l = AbstractC7635F.m13231l(m6303G, c9087k25);
                                                                enumC2975a7 = enumC2975a6;
                                                                if (m13231l == enumC2975a7) {
                                                                    return enumC2975a7;
                                                                }
                                                                C5457x c5457x11 = c5457x3;
                                                                linkedHashMap2 = r22;
                                                                c9127o62 = c9127o66;
                                                                c9162s62 = c9162s64;
                                                                c5457x = c5457x11;
                                                                num7 = num6;
                                                                str6 = str22;
                                                                str23 = str47;
                                                                c5456w10 = c5456w9;
                                                                c9087k26 = c9087k25;
                                                                l8 = l15;
                                                                j33 = j67;
                                                                j34 = j68;
                                                                j9 = j69;
                                                                enumC2975a = enumC2975a7;
                                                                c5456w2 = c5456w5;
                                                                c5456w = c5456w10;
                                                                j11 = j34;
                                                                j10 = j33;
                                                                collection = collection7;
                                                                file2 = file7;
                                                                z9 = z16;
                                                                c10571l = null;
                                                                c6 = 0;
                                                                num = num7;
                                                                c9087k22 = c9087k26;
                                                                linkedHashMap = linkedHashMap2;
                                                                str5 = str23;
                                                                if (j11 >= 1000 * j10) {
                                                                }
                                                            }
                                                        }
                                                        throw new IllegalStateException("The broadcast ended before the recording finished.");
                                                    }
                                                    i16 = i13;
                                                    c9127o612 = c9127o67;
                                                    r22 = map5;
                                                    enumC2975a8 = enumC2975a9;
                                                    str37 = str18;
                                                    c10571l2 = c10571l4;
                                                    l14 = l11;
                                                    collection7 = collection4;
                                                    c5457x3 = c5457x6;
                                                    c6 = 0;
                                                    num13 = num8;
                                                    j37 = j26;
                                                    while (it.hasNext()) {
                                                    }
                                                }
                                            } else {
                                                C9162S6 c9162s614 = c9162s610;
                                                c5457x4 = c5457x9;
                                                enumC2975a4 = enumC2975a8;
                                                C10571l c10571l8 = c10571l2;
                                                c9162s69 = c9162s614;
                                                it6 = it8;
                                                file4 = file8;
                                                num11 = num3;
                                                c5456w11 = c5456w4;
                                                c9087k28 = c9087k23;
                                                c5456w12 = c5456w5;
                                                c10571l7 = c10571l8;
                                                c12505z6 = c12505z2;
                                                str25 = str28;
                                                c10568i5 = c10568i11;
                                                map7 = map8;
                                                if (AbstractC5444k.m9023c(str26, c5457x4.f22113m)) {
                                                }
                                                c5457x4.f22113m = str26;
                                                File file132 = file4;
                                                c10571l6 = c10571l7;
                                                file5 = file132;
                                                str24 = str25;
                                                c10568i4 = c10568i6;
                                                c9127o68 = c9127o69;
                                                enumC2975a8 = enumC2975a4;
                                                c5456w6 = c5456w11;
                                                num10 = num11;
                                                z18 = z19;
                                                j39 = j44;
                                                j40 = j43;
                                                j38 = j42;
                                                c5456w7 = c5456w12;
                                                c9087k27 = c9087k28;
                                                collection4 = collection7;
                                                it5 = it6;
                                                c9162s68 = c9162s69;
                                                str20 = str6;
                                                c12505z5 = c12505z6;
                                                map3 = map7;
                                                j41 = j45;
                                                if (c10568i4.f44810n != null) {
                                                }
                                                String str432 = str24;
                                                C5457x c5457x102 = c5457x4;
                                                String str442 = "segment-" + j41 + "." + (c10568i4.f44810n != null ? "ts" : "m4s");
                                                String str452 = c10568i4.f44809m;
                                                String str462 = str3;
                                                AbstractC5444k.m9027g(str452, str462);
                                                m19796k = c12505z5.m19796k(str452);
                                                if (m19796k != null) {
                                                }
                                            }
                                        } else {
                                            C10568i c10568i12 = c10568i7;
                                            c5457x4 = c5457x3;
                                            C12505z c12505z9 = c12505z;
                                            C9162S6 c9162s615 = c9162s610;
                                            c9127o68 = c9127o64;
                                            map3 = map8;
                                            c5456w6 = c5456w4;
                                            num10 = num3;
                                            z18 = z19;
                                            str24 = str28;
                                            c10568i4 = c10568i12;
                                            j38 = j42;
                                            j40 = j43;
                                            j39 = j44;
                                            c5456w7 = c5456w5;
                                            file5 = file8;
                                            collection4 = collection7;
                                            it5 = it8;
                                            c10571l6 = c10571l2;
                                            c9087k27 = c9087k23;
                                            c12505z5 = c12505z9;
                                            c9162s68 = c9162s615;
                                            str20 = str6;
                                            j41 = j45;
                                            if (c10568i4.f44810n != null) {
                                            }
                                            String str4322 = str24;
                                            C5457x c5457x1022 = c5457x4;
                                            String str4422 = "segment-" + j41 + "." + (c10568i4.f44810n != null ? "ts" : "m4s");
                                            String str4522 = c10568i4.f44809m;
                                            String str4622 = str3;
                                            AbstractC5444k.m9027g(str4522, str4622);
                                            m19796k = c12505z5.m19796k(str4522);
                                            if (m19796k != null) {
                                            }
                                        }
                                    } else {
                                        String str48 = (String) r22.get(str33);
                                        if (str48 == null) {
                                            str4 = str39;
                                            String str49 = str33;
                                            c10568i = c10568i10;
                                            String m513n2 = AbstractC0203L.m513n("key-", r22.size(), ".bin");
                                            File file15 = new File(file8, m513n2);
                                            c9087k23.f38129t = c9127o612;
                                            c9087k23.f38130u = c9162s64;
                                            c9087k23.f38131v = str6;
                                            c9087k23.f38132w = file8;
                                            c9087k23.f38133x = (List) collection7;
                                            c9087k23.f38134y = r22;
                                            c9087k23.f38135z = c5456w5;
                                            c9087k23.f38110A = c5456w4;
                                            c9087k23.f38111B = num3;
                                            c9087k23.f38112C = c5457x3;
                                            str12 = str37;
                                            c9087k23.f38113D = str12;
                                            c9087k23.f38114E = c10571l2;
                                            c9087k23.f38115F = c12505z;
                                            c9087k23.f38116G = it;
                                            c9127o63 = c9127o612;
                                            c9087k23.f38117H = c10568i;
                                            c9087k23.f38118I = str49;
                                            c9087k23.f38119J = m513n2;
                                            c9087k23.f38120K = m513n2;
                                            c9087k23.f38125p = j16;
                                            c9087k23.f38121L = z11;
                                            c9087k23.f38126q = j27;
                                            c9087k23.f38127r = j37;
                                            c9087k23.f38122M = i8;
                                            c9087k23.f38128s = j14;
                                            c9087k23.f38124O = 2;
                                            Object m15229t3 = m15229t(c9162s64, str49, file15, 0L, -1L, c9087k23);
                                            str11 = str49;
                                            enumC2975a3 = enumC2975a8;
                                            if (m15229t3 == enumC2975a3) {
                                                return enumC2975a3;
                                            }
                                            map = r22;
                                            collection2 = collection7;
                                            j15 = j27;
                                            str10 = str6;
                                            c9087k2 = c9087k23;
                                            str9 = m513n2;
                                            j17 = j37;
                                            file3 = file8;
                                            str8 = str9;
                                            map.put(str11, str8);
                                            map9 = map;
                                            c9087k23 = c9087k2;
                                            str31 = str9;
                                            file9 = file3;
                                            str6 = str10;
                                            j37 = j17;
                                            j27 = j15;
                                            collection8 = collection2;
                                            num12 = num3;
                                            str30 = str12;
                                            j46 = j14;
                                            c10568i9 = c10568i;
                                            c9127o610 = c9127o63;
                                            str32 = c10568i9.f44816t;
                                            C10568i c10568i13 = c10568i9;
                                            if (str32 != null) {
                                                l12 = AbstractC7049p.m12363l1(str32, "0x");
                                            } else {
                                                AbstractC3487a.m6356w(16);
                                                l12 = Long.toString(j46, 16);
                                                AbstractC5444k.m9027g(l12, "toString(...)");
                                            }
                                            Iterator it10 = it;
                                            str28 = AbstractC5147m.m8444o("#EXT-X-KEY:METHOD=AES-128,URI=\"", str31, "\",IV=0x", AbstractC7049p.m12361j1(32, l12));
                                            c9127o64 = c9127o610;
                                            map8 = map9;
                                            enumC2975a8 = enumC2975a3;
                                            j45 = j46;
                                            num3 = num12;
                                            str27 = str30;
                                            file8 = file9;
                                            collection7 = collection8;
                                            c10568i7 = c10568i13;
                                            c9162s610 = c9162s64;
                                            it7 = it10;
                                            j44 = j37;
                                            j43 = j27;
                                            z19 = z11;
                                            i9 = i8;
                                            j42 = j16;
                                            if (AbstractC5444k.m9023c(str28, str27)) {
                                            }
                                            c10568i8 = c10568i7.f44810n;
                                            if (c10568i8 == null) {
                                            }
                                        } else {
                                            C9127O6 c9127o615 = c9127o612;
                                            str4 = str39;
                                            String str50 = str37;
                                            enumC2975a3 = enumC2975a8;
                                            map9 = r22;
                                            str31 = str48;
                                            collection8 = collection7;
                                            file9 = file8;
                                            c10568i9 = c10568i10;
                                            c9127o610 = c9127o615;
                                            str30 = str50;
                                            num12 = num3;
                                            j46 = j14;
                                            str32 = c10568i9.f44816t;
                                            C10568i c10568i132 = c10568i9;
                                            if (str32 != null) {
                                            }
                                            Iterator it102 = it;
                                            str28 = AbstractC5147m.m8444o("#EXT-X-KEY:METHOD=AES-128,URI=\"", str31, "\",IV=0x", AbstractC7049p.m12361j1(32, l12));
                                            c9127o64 = c9127o610;
                                            map8 = map9;
                                            enumC2975a8 = enumC2975a3;
                                            j45 = j46;
                                            num3 = num12;
                                            str27 = str30;
                                            file8 = file9;
                                            collection7 = collection8;
                                            c10568i7 = c10568i132;
                                            c9162s610 = c9162s64;
                                            it7 = it102;
                                            j44 = j37;
                                            j43 = j27;
                                            z19 = z11;
                                            i9 = i8;
                                            j42 = j16;
                                            if (AbstractC5444k.m9023c(str28, str27)) {
                                            }
                                            c10568i8 = c10568i7.f44810n;
                                            if (c10568i8 == null) {
                                            }
                                        }
                                    }
                                }
                            }
                            long j70 = j36;
                            str22 = str6;
                            str21 = str37;
                            file6 = file8;
                            l10 = l14;
                            num6 = num13;
                            j31 = j70;
                            c9127o66 = c9127o612;
                            enumC2975a6 = enumC2975a8;
                            c9087k25 = c9087k23;
                            c5456w9 = c5456w4;
                            z15 = z17;
                            c10571l5 = c10571l2;
                            j32 = j27;
                            j30 = j35;
                            i12 = 1000;
                            if (j32 >= i12 * j31) {
                            }
                        } else {
                            j12 = j11;
                            enumC2975a2 = enumC2975a;
                            boolean z25 = z9;
                            collection7 = collection;
                            z10 = z25;
                            Long l16 = l8;
                            c10571l2 = c10571l;
                            c5457x7 = c5457x;
                            C5456w c5456w15 = c5456w;
                            c5456w5 = c5456w2;
                            j13 = j10;
                            c9087k29 = c9087k22;
                            linkedHashMap3 = linkedHashMap;
                            num2 = num;
                            file8 = file2;
                            l13 = l16;
                            str34 = str5;
                            c5456w4 = c5456w15;
                            long j512 = j12;
                            C9127O6 c9127o6112 = c9127o62;
                            String str362 = c10571l2.f44864a;
                            AbstractC5444k.m9027g(str362, "baseUri");
                            C12504y c12504y2 = new C12504y();
                            C9162S6 c9162s6112 = c9162s62;
                            c12504y2.m19782i(null, str362);
                            C12505z m19777d2 = c12504y2.m19777d();
                            AbstractC8318Q abstractC8318Q2 = c10571l2.f44839r;
                            long j522 = c10571l2.f44832k;
                            if (l13 != null) {
                            }
                            if (j48 < j47) {
                            }
                        }
                        break;
                    case 1:
                        c6 = 0;
                        long j71 = c9087k2.f38127r;
                        long j72 = c9087k2.f38126q;
                        boolean z26 = c9087k2.f38121L;
                        long j73 = c9087k2.f38125p;
                        String str51 = (String) c9087k2.f38114E;
                        C5457x c5457x12 = (C5457x) c9087k2.f38113D;
                        num2 = (Integer) c9087k2.f38112C;
                        C5456w c5456w16 = (C5456w) c9087k2.f38111B;
                        z10 = z26;
                        c5456w3 = c9087k2.f38110A;
                        Long l17 = (Long) c9087k2.f38135z;
                        ?? r02 = c9087k2.f38134y;
                        collection = (List) c9087k2.f38133x;
                        File file16 = c9087k2.f38132w;
                        str7 = c9087k2.f38131v;
                        c9162s63 = c9087k2.f38130u;
                        ?? r03 = c9087k2.f38129t;
                        AbstractC4759u.m7881Y(obj2);
                        j9 = j71;
                        j12 = j72;
                        c5457x2 = c5457x12;
                        file2 = file16;
                        l8 = l17;
                        c9127o62 = r03;
                        enumC2975a2 = enumC2975a9;
                        str4 = "Required value was null.";
                        c5456w = c5456w16;
                        linkedHashMap = r02;
                        str3 = "url";
                        j13 = j73;
                        str5 = str51;
                        obj = obj2;
                        Collection collection92 = collection;
                        AbstractC5444k.m9026f(obj, "null cannot be cast to non-null type androidx.media3.exoplayer.hls.playlist.HlsMediaPlaylist");
                        String str352 = str7;
                        c9087k29 = c9087k2;
                        str6 = str352;
                        c5457x7 = c5457x2;
                        l13 = l8;
                        c9162s62 = c9162s63;
                        c10571l2 = (C10571l) obj;
                        linkedHashMap3 = linkedHashMap;
                        file8 = file2;
                        str34 = str5;
                        c5456w4 = c5456w;
                        c5456w5 = c5456w3;
                        collection7 = collection92;
                        long j5122 = j12;
                        C9127O6 c9127o61122 = c9127o62;
                        String str3622 = c10571l2.f44864a;
                        AbstractC5444k.m9027g(str3622, "baseUri");
                        C12504y c12504y22 = new C12504y();
                        C9162S6 c9162s61122 = c9162s62;
                        c12504y22.m19782i(null, str3622);
                        C12505z m19777d22 = c12504y22.m19777d();
                        AbstractC8318Q abstractC8318Q22 = c10571l2.f44839r;
                        long j5222 = c10571l2.f44832k;
                        if (l13 != null) {
                        }
                        if (j48 < j47) {
                        }
                        break;
                    case 2:
                        c6 = 0;
                        long j74 = c9087k2.f38128s;
                        int i20 = c9087k2.f38122M;
                        long j75 = c9087k2.f38127r;
                        long j76 = c9087k2.f38126q;
                        boolean z27 = c9087k2.f38121L;
                        long j77 = c9087k2.f38125p;
                        str8 = c9087k2.f38120K;
                        str9 = c9087k2.f38119J;
                        String str52 = c9087k2.f38118I;
                        C10568i c10568i14 = (C10568i) c9087k2.f38117H;
                        Iterator it11 = (Iterator) c9087k2.f38116G;
                        C12505z c12505z10 = (C12505z) c9087k2.f38115F;
                        C10571l c10571l9 = (C10571l) c9087k2.f38114E;
                        String str53 = (String) c9087k2.f38113D;
                        C5457x c5457x13 = (C5457x) c9087k2.f38112C;
                        Integer num16 = (Integer) c9087k2.f38111B;
                        C5456w c5456w17 = c9087k2.f38110A;
                        C5456w c5456w18 = (C5456w) c9087k2.f38135z;
                        Map map11 = c9087k2.f38134y;
                        Collection collection13 = (List) c9087k2.f38133x;
                        file3 = c9087k2.f38132w;
                        str10 = c9087k2.f38131v;
                        C9162S6 c9162s616 = c9087k2.f38130u;
                        ?? r04 = c9087k2.f38129t;
                        AbstractC4759u.m7881Y(obj2);
                        c10568i = c10568i14;
                        c9127o63 = r04;
                        j14 = j74;
                        z11 = z27;
                        j15 = j76;
                        j16 = j77;
                        i8 = i20;
                        str11 = str52;
                        c5456w4 = c5456w17;
                        map = map11;
                        it = it11;
                        c12505z = c12505z10;
                        str12 = str53;
                        num3 = num16;
                        collection2 = collection13;
                        str3 = "url";
                        str4 = "Required value was null.";
                        c9162s64 = c9162s616;
                        c5456w5 = c5456w18;
                        j17 = j75;
                        c10571l2 = c10571l9;
                        enumC2975a3 = enumC2975a9;
                        c5457x3 = c5457x13;
                        map.put(str11, str8);
                        map9 = map;
                        c9087k23 = c9087k2;
                        str31 = str9;
                        file9 = file3;
                        str6 = str10;
                        j37 = j17;
                        j27 = j15;
                        collection8 = collection2;
                        num12 = num3;
                        str30 = str12;
                        j46 = j14;
                        c10568i9 = c10568i;
                        c9127o610 = c9127o63;
                        str32 = c10568i9.f44816t;
                        C10568i c10568i1322 = c10568i9;
                        if (str32 != null) {
                        }
                        Iterator it1022 = it;
                        str28 = AbstractC5147m.m8444o("#EXT-X-KEY:METHOD=AES-128,URI=\"", str31, "\",IV=0x", AbstractC7049p.m12361j1(32, l12));
                        c9127o64 = c9127o610;
                        map8 = map9;
                        enumC2975a8 = enumC2975a3;
                        j45 = j46;
                        num3 = num12;
                        str27 = str30;
                        file8 = file9;
                        collection7 = collection8;
                        c10568i7 = c10568i1322;
                        c9162s610 = c9162s64;
                        it7 = it1022;
                        j44 = j37;
                        j43 = j27;
                        z19 = z11;
                        i9 = i8;
                        j42 = j16;
                        if (AbstractC5444k.m9023c(str28, str27)) {
                        }
                        c10568i8 = c10568i7.f44810n;
                        if (c10568i8 == null) {
                        }
                        break;
                    case 3:
                        c6 = 0;
                        long j78 = c9087k2.f38128s;
                        int i21 = c9087k2.f38122M;
                        long j79 = c9087k2.f38127r;
                        long j80 = c9087k2.f38126q;
                        z12 = c9087k2.f38121L;
                        long j81 = c9087k2.f38125p;
                        str13 = c9087k2.f38120K;
                        i9 = i21;
                        str14 = c9087k2.f38119J;
                        String str54 = c9087k2.f38118I;
                        C10568i c10568i15 = (C10568i) c9087k2.f38117H;
                        Iterator it12 = (Iterator) c9087k2.f38116G;
                        C12505z c12505z11 = (C12505z) c9087k2.f38115F;
                        C10571l c10571l10 = (C10571l) c9087k2.f38114E;
                        String str55 = (String) c9087k2.f38113D;
                        C5457x c5457x14 = (C5457x) c9087k2.f38112C;
                        Integer num17 = (Integer) c9087k2.f38111B;
                        C5456w c5456w19 = c9087k2.f38110A;
                        C5456w c5456w20 = (C5456w) c9087k2.f38135z;
                        Map map12 = c9087k2.f38134y;
                        Collection collection14 = (List) c9087k2.f38133x;
                        file4 = c9087k2.f38132w;
                        str15 = c9087k2.f38131v;
                        C9162S6 c9162s617 = c9087k2.f38130u;
                        ?? r05 = c9087k2.f38129t;
                        AbstractC4759u.m7881Y(obj2);
                        c10568i2 = c10568i15;
                        str16 = str55;
                        j18 = j78;
                        j19 = j79;
                        j20 = j80;
                        j21 = j81;
                        str17 = str54;
                        c5456w4 = c5456w19;
                        c10571l2 = c10571l10;
                        c5457x4 = c5457x14;
                        num3 = num17;
                        collection3 = collection14;
                        c9127o64 = r05;
                        c9087k23 = c9087k2;
                        enumC2975a4 = enumC2975a9;
                        str3 = "url";
                        str4 = "Required value was null.";
                        map2 = map12;
                        c9162s65 = c9162s617;
                        it2 = it12;
                        c12505z2 = c12505z11;
                        c5456w5 = c5456w20;
                        map2.put(str17, str13);
                        z19 = z12;
                        num11 = num3;
                        str26 = str14;
                        collection7 = collection3;
                        c5456w11 = c5456w4;
                        map7 = map2;
                        c9087k28 = c9087k23;
                        c5456w12 = c5456w5;
                        c10571l7 = c10571l2;
                        c9162s69 = c9162s65;
                        it6 = it2;
                        str6 = str15;
                        c12505z6 = c12505z2;
                        str25 = str16;
                        c10568i5 = c10568i2;
                        j42 = j21;
                        j43 = j20;
                        j44 = j19;
                        j45 = j18;
                        if (AbstractC5444k.m9023c(str26, c5457x4.f22113m)) {
                        }
                        c5457x4.f22113m = str26;
                        File file1322 = file4;
                        c10571l6 = c10571l7;
                        file5 = file1322;
                        str24 = str25;
                        c10568i4 = c10568i6;
                        c9127o68 = c9127o69;
                        enumC2975a8 = enumC2975a4;
                        c5456w6 = c5456w11;
                        num10 = num11;
                        z18 = z19;
                        j39 = j44;
                        j40 = j43;
                        j38 = j42;
                        c5456w7 = c5456w12;
                        c9087k27 = c9087k28;
                        collection4 = collection7;
                        it5 = it6;
                        c9162s68 = c9162s69;
                        str20 = str6;
                        c12505z5 = c12505z6;
                        map3 = map7;
                        j41 = j45;
                        if (c10568i4.f44810n != null) {
                        }
                        String str43222 = str24;
                        C5457x c5457x10222 = c5457x4;
                        String str44222 = "segment-" + j41 + "." + (c10568i4.f44810n != null ? "ts" : "m4s");
                        String str45222 = c10568i4.f44809m;
                        String str46222 = str3;
                        AbstractC5444k.m9027g(str45222, str46222);
                        m19796k = c12505z5.m19796k(str45222);
                        if (m19796k != null) {
                        }
                        break;
                    case 4:
                        c6 = 0;
                        long j82 = c9087k2.f38128s;
                        int i22 = c9087k2.f38122M;
                        long j83 = c9087k2.f38127r;
                        long j84 = c9087k2.f38126q;
                        boolean z28 = c9087k2.f38121L;
                        long j85 = c9087k2.f38125p;
                        String str56 = c9087k2.f38118I;
                        C10568i c10568i16 = (C10568i) c9087k2.f38117H;
                        Iterator it13 = (Iterator) c9087k2.f38116G;
                        C12505z c12505z12 = (C12505z) c9087k2.f38115F;
                        C10571l c10571l11 = (C10571l) c9087k2.f38114E;
                        String str57 = (String) c9087k2.f38113D;
                        C5457x c5457x15 = (C5457x) c9087k2.f38112C;
                        Integer num18 = (Integer) c9087k2.f38111B;
                        C5456w c5456w21 = c9087k2.f38110A;
                        C5456w c5456w22 = (C5456w) c9087k2.f38135z;
                        Map map13 = c9087k2.f38134y;
                        Collection collection15 = (List) c9087k2.f38133x;
                        File file17 = c9087k2.f38132w;
                        String str58 = c9087k2.f38131v;
                        C9162S6 c9162s618 = c9087k2.f38130u;
                        InterfaceC5044e interfaceC5044e = c9087k2.f38129t;
                        AbstractC4759u.m7881Y(obj2);
                        str4 = "Required value was null.";
                        file5 = file17;
                        c10568i3 = c10568i16;
                        z13 = z28;
                        j22 = j83;
                        j23 = j84;
                        i10 = i22;
                        c5456w6 = c5456w21;
                        map3 = map13;
                        it3 = it13;
                        str18 = str57;
                        j24 = j82;
                        str3 = "url";
                        str19 = str56;
                        str20 = str58;
                        collection4 = collection15;
                        r3 = interfaceC5044e;
                        c9087k24 = c9087k2;
                        enumC2975a5 = enumC2975a9;
                        c10571l3 = c10571l11;
                        c5457x5 = c5457x15;
                        num4 = num18;
                        c12505z3 = c12505z12;
                        j25 = j85;
                        c9162s66 = c9162s618;
                        c5456w7 = c5456w22;
                        if (c10571l3.f44837p) {
                        }
                        Collection collection112 = collection4;
                        Locale locale2 = Locale.US;
                        Iterator it92 = it3;
                        Object[] objArr2 = new Object[1];
                        objArr2[c6] = new Double(c10568i3.f44811o / 1000000.0d);
                        collection112.add(String.format(locale2, "#EXTINF:%.6f,", Arrays.copyOf(objArr2, 1)));
                        collection112.add(str19);
                        long j592 = c5456w6.f22112m;
                        long j602 = c10568i3.f44811o;
                        c5456w6.f22112m = Math.max(j592, (999999 + j602) / 1000000);
                        long j612 = j23 + j602;
                        l9 = new Long(j24 + 1);
                        long elapsedRealtime22 = SystemClock.elapsedRealtime();
                        if (z13) {
                        }
                        break;
                    case 5:
                        int i23 = c9087k2.f38122M;
                        long j86 = c9087k2.f38128s;
                        long j87 = c9087k2.f38127r;
                        long j88 = c9087k2.f38126q;
                        boolean z29 = c9087k2.f38121L;
                        long j89 = c9087k2.f38125p;
                        Iterator it14 = (Iterator) c9087k2.f38117H;
                        C12505z c12505z13 = (C12505z) c9087k2.f38116G;
                        C10571l c10571l12 = (C10571l) c9087k2.f38115F;
                        String str59 = (String) c9087k2.f38114E;
                        C5457x c5457x16 = (C5457x) c9087k2.f38113D;
                        Integer num19 = (Integer) c9087k2.f38112C;
                        C5456w c5456w23 = (C5456w) c9087k2.f38111B;
                        C5456w c5456w24 = c9087k2.f38110A;
                        Long l18 = (Long) c9087k2.f38135z;
                        Map map14 = c9087k2.f38134y;
                        collection5 = (List) c9087k2.f38133x;
                        File file18 = c9087k2.f38132w;
                        String str60 = c9087k2.f38131v;
                        c9162s67 = c9087k2.f38130u;
                        ?? r06 = c9087k2.f38129t;
                        AbstractC4759u.m7881Y(obj2);
                        str3 = "url";
                        str20 = str60;
                        str4 = "Required value was null.";
                        file5 = file18;
                        i11 = i23;
                        c5457x6 = c5457x16;
                        j26 = j86;
                        z14 = z29;
                        j27 = j88;
                        j28 = j89;
                        it4 = it14;
                        map4 = map14;
                        c10571l4 = c10571l12;
                        num5 = num19;
                        c5456w7 = c5456w24;
                        c9127o65 = r06;
                        c9087k24 = c9087k2;
                        j29 = j87;
                        c12505z4 = c12505z13;
                        str18 = str59;
                        c5456w8 = c5456w23;
                        l9 = l18;
                        Collection collection122 = collection5;
                        l11 = l9;
                        str6 = str20;
                        c9162s64 = c9162s67;
                        collection4 = collection122;
                        i13 = i11;
                        c9127o67 = c9127o65;
                        map5 = map4;
                        c12505z = c12505z4;
                        it = it4;
                        long j652 = j29;
                        c5456w4 = c5456w8;
                        c9087k23 = c9087k24;
                        file8 = file5;
                        c5456w5 = c5456w7;
                        j36 = j28;
                        j35 = j652;
                        z17 = z14;
                        num8 = num5;
                        i14 = 1000;
                        if (j27 >= i14 * j36) {
                        }
                        break;
                    case 6:
                        long j90 = c9087k2.f38127r;
                        j34 = c9087k2.f38126q;
                        boolean z30 = c9087k2.f38121L;
                        j33 = c9087k2.f38125p;
                        str23 = (String) c9087k2.f38114E;
                        C5457x c5457x17 = (C5457x) c9087k2.f38113D;
                        Integer num20 = (Integer) c9087k2.f38112C;
                        c5456w10 = (C5456w) c9087k2.f38111B;
                        C5456w c5456w25 = c9087k2.f38110A;
                        l8 = (Long) c9087k2.f38135z;
                        ?? r07 = c9087k2.f38134y;
                        Collection collection16 = (List) c9087k2.f38133x;
                        File file19 = c9087k2.f38132w;
                        String str61 = c9087k2.f38131v;
                        C9162S6 c9162s619 = c9087k2.f38130u;
                        ?? r08 = c9087k2.f38129t;
                        AbstractC4759u.m7881Y(obj2);
                        j9 = j90;
                        z16 = z30;
                        collection7 = collection16;
                        file7 = file19;
                        c9087k26 = c9087k2;
                        str3 = "url";
                        str4 = "Required value was null.";
                        str6 = str61;
                        c5457x = c5457x17;
                        c5456w5 = c5456w25;
                        c9127o62 = r08;
                        num7 = num20;
                        enumC2975a7 = enumC2975a9;
                        linkedHashMap2 = r07;
                        c9162s62 = c9162s619;
                        enumC2975a = enumC2975a7;
                        c5456w2 = c5456w5;
                        c5456w = c5456w10;
                        j11 = j34;
                        j10 = j33;
                        collection = collection7;
                        file2 = file7;
                        z9 = z16;
                        c10571l = null;
                        c6 = 0;
                        num = num7;
                        c9087k22 = c9087k26;
                        linkedHashMap = linkedHashMap2;
                        str5 = str23;
                        if (j11 >= 1000 * j10) {
                        }
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        c9087k2 = new C9087K2(abstractC3097c);
        Object obj22 = c9087k2.f38123N;
        EnumC2975a enumC2975a92 = EnumC2975a.f10724m;
        switch (c9087k2.f38124O) {
        }
    }

    /* renamed from: t */
    public static final Object m15229t(C9162S6 c9162s6, String str, File file, long j8, long j9, C9087K2 c9087k2) {
        C12472F m15231v = m15231v(c9162s6, str);
        if (j9 > 0) {
            StringBuilder m8449t = AbstractC5147m.m8449t(j8, "bytes=", "-");
            m8449t.append((j8 + j9) - 1);
            m15231v.m19715e("Range", m8449t.toString());
        }
        Object m15176g = AbstractC9053G4.m15176g(AbstractC9136P6.f38383a, m15231v.m19712b(), new C4539N(j9, j8, file), c9087k2);
        return m15176g == EnumC2975a.f10724m ? m15176g : C0900B.f3255a;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m15230u(C9162S6 c9162s6, String str, AbstractC3097c abstractC3097c) {
        C9096L2 c9096l2;
        int i8;
        if (abstractC3097c instanceof C9096L2) {
            c9096l2 = (C9096L2) abstractC3097c;
            int i9 = c9096l2.f38168q;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c9096l2.f38168q = i9 - Integer.MIN_VALUE;
                Object obj = c9096l2.f38167p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c9096l2.f38168q;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C12470D c12470d = AbstractC9136P6.f38383a;
                    C1497g m19712b = m15231v(c9162s6, str).m19712b();
                    C9023D1 c9023d1 = new C9023D1(7);
                    c9096l2.f38168q = 1;
                    obj = AbstractC9053G4.m15176g(c12470d, m19712b, c9023d1, c9096l2);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                AbstractC5444k.m9027g(obj, "awaitMediaResponse(...)");
                return obj;
            }
        }
        c9096l2 = new C9096L2(abstractC3097c);
        Object obj2 = c9096l2.f38167p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c9096l2.f38168q;
        if (i8 != 0) {
        }
        AbstractC5444k.m9027g(obj2, "awaitMediaResponse(...)");
        return obj2;
    }

    /* renamed from: v */
    public static final C12472F m15231v(C9162S6 c9162s6, String str) {
        C12472F c12472f = new C12472F();
        c12472f.m19719i(str);
        for (Map.Entry entry : c9162s6.f38520d.entrySet()) {
            c12472f.m19715e((String) entry.getKey(), (String) entry.getValue());
        }
        return c12472f;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9105M2) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9105M2(this.f38222r, this.f38223s, this.f38224t, this.f38225u, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:124:0x0040, code lost:
    
        if (r14 == r0) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00b0, code lost:
    
        if (r3 == null) goto L50;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01a6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01a7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x015c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f9  */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C10573n c10573n;
        List list;
        Object next;
        C10573n c10573n2;
        List list2;
        int size;
        int i8;
        Object obj2;
        C10572m c10572m;
        List list3;
        Object next2;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i9 = this.f38221q;
        File file = this.f38222r;
        if (i9 == 0) {
            AbstractC4759u.m7881Y(obj);
            if (!file.mkdirs() && !file.isDirectory()) {
                throw new IllegalStateException("Check failed.");
            }
            C9162S6 c9162s6 = this.f38223s;
            String str = c9162s6.f38518b;
            this.f38221q = 1;
            obj = m15230u(c9162s6, str, this);
        } else {
            if (i9 != 1) {
                if (i9 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                return obj;
            }
            AbstractC4759u.m7881Y(obj);
        }
        AbstractC10575p abstractC10575p = (AbstractC10575p) obj;
        Object obj3 = null;
        C10574o c10574o = abstractC10575p instanceof C10574o ? (C10574o) abstractC10575p : null;
        if (c10574o != null && (list3 = c10574o.f44857e) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj4 : list3) {
                if (((C10573n) obj4).f44850b.f18572v <= 1080) {
                    arrayList.add(obj4);
                }
            }
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                next2 = it.next();
                if (it.hasNext()) {
                    int i10 = ((C10573n) next2).f44850b.f18560j;
                    do {
                        Object next3 = it.next();
                        int i11 = ((C10573n) next3).f44850b.f18560j;
                        if (i10 < i11) {
                            next2 = next3;
                            i10 = i11;
                        }
                    } while (it.hasNext());
                }
            } else {
                next2 = null;
            }
            c10573n2 = (C10573n) next2;
        }
        if (c10574o == null || (list = c10574o.f44857e) == null) {
            c10573n = null;
            String str2 = c10573n == null ? c10573n.f44852d : null;
            list2 = c10574o == null ? c10574o.f44858f : null;
            if (list2 == null) {
                list2 = C1157z.f3959m;
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj5 : list2) {
                if (((C10572m) obj5).f44847c.equals(str2)) {
                    arrayList2.add(obj5);
                }
            }
            size = arrayList2.size();
            int i12 = 0;
            i8 = 0;
            while (true) {
                if (i8 < size) {
                    obj2 = null;
                    break;
                }
                obj2 = arrayList2.get(i8);
                i8++;
                Set m2244W = AbstractC1130L.m2244W("en", "eng");
                String str3 = ((C10572m) obj2).f44846b.f18554d;
                if (AbstractC1147p.m2294F0(m2244W, str3 != null ? AbstractC7049p.m12376y1('-', str3, str3) : null)) {
                    break;
                }
            }
            c10572m = (C10572m) obj2;
            if (c10572m == null) {
                int size2 = arrayList2.size();
                while (i12 < size2) {
                    Object obj6 = arrayList2.get(i12);
                    i12++;
                    String str4 = ((C10572m) obj6).f44846b.f18554d;
                    if (str4 == null || AbstractC7049p.m12354c1(str4)) {
                        obj3 = obj6;
                        break;
                    }
                }
                c10572m = (C10572m) obj3;
            }
            if (c10572m != null && !arrayList2.isEmpty()) {
                throw new IllegalStateException("The feed did not offer an English recording track.");
            }
            C9078J2 c9078j2 = new C9078J2(c10572m, c10573n, this.f38223s, file, abstractC10575p, this.f38224t, this.f38225u, null);
            this.f38221q = 2;
            Object m13230k = AbstractC7635F.m13230k(c9078j2, this);
            return m13230k != enumC2975a ? enumC2975a : m13230k;
        }
        Iterator it2 = list.iterator();
        if (it2.hasNext()) {
            next = it2.next();
            if (it2.hasNext()) {
                int i13 = ((C10573n) next).f44850b.f18560j;
                do {
                    Object next4 = it2.next();
                    int i14 = ((C10573n) next4).f44850b.f18560j;
                    if (i13 > i14) {
                        next = next4;
                        i13 = i14;
                    }
                } while (it2.hasNext());
            }
        } else {
            next = null;
        }
        c10573n2 = (C10573n) next;
        c10573n = c10573n2;
        if (c10573n == null) {
        }
        if (c10574o == null) {
        }
        if (list2 == null) {
        }
        ArrayList arrayList22 = new ArrayList();
        while (r14.hasNext()) {
        }
        size = arrayList22.size();
        int i122 = 0;
        i8 = 0;
        while (true) {
            if (i8 < size) {
            }
        }
        c10572m = (C10572m) obj2;
        if (c10572m == null) {
        }
        if (c10572m != null) {
        }
        C9078J2 c9078j22 = new C9078J2(c10572m, c10573n, this.f38223s, file, abstractC10575p, this.f38224t, this.f38225u, null);
        this.f38221q = 2;
        Object m13230k2 = AbstractC7635F.m13230k(c9078j22, this);
        if (m13230k2 != enumC2975a) {
        }
    }
}
