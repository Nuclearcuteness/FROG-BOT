package p402u2;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.google.android.gms.internal.cast.AbstractC6581D;
import org.chromium.net.UrlRequest;
import p003A2.C0047P;
import p072I2.AbstractC1730b;
import p072I2.C1726K;
import p072I2.C1729a;
import p129P.AbstractC3489c;
import p172U1.C4670V;
import p172U1.C4689h;
import p172U1.C4709r;
import p172U1.C4711s;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5623f;
import p199X1.C5642y;
import p208Y1.AbstractC5735p;
import p208Y1.C5728i;
import p208Y1.C5731l;
import p208Y1.C5734o;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8321U;
import p301i6.AbstractC8367u;
import p301i6.C8354n0;
import p301i6.C8364s0;
import p442z0.AbstractC12295c;

/* renamed from: u2.t */
/* loaded from: classes3.dex */
public final class C11248t {

    /* renamed from: a */
    public final C11238j f47846a;

    /* renamed from: b */
    public final Uri f47847b;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:35:0x06f6  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0731  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x06f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C11248t(C11241m c11241m, C11231c c11231c, Uri uri) {
        String str;
        char c6;
        String str2;
        C11230b c11230b;
        int i8;
        AbstractC8321U abstractC8321U;
        Object obj;
        int i9;
        AbstractC8321U mo106c;
        char c8;
        int i10;
        boolean z8;
        Uri parse;
        AbstractC8321U abstractC8321U2 = c11231c.f47732i;
        AbstractC3489c.m6488y("missing attribute control", abstractC8321U2.containsKey("control"));
        C4709r c4709r = new C4709r();
        int i11 = c11231c.f47728e;
        if (i11 > 0) {
            c4709r.f18475h = i11;
        }
        C11230b c11230b2 = c11231c.f47733j;
        String str3 = c11230b2.f47721b;
        String m11774B = AbstractC6581D.m11774B(str3);
        m11774B.getClass();
        switch (m11774B.hashCode()) {
            case -1922091719:
                str = "audio/3gpp";
                if (m11774B.equals("MPEG4-GENERIC")) {
                    c6 = 0;
                    break;
                }
                c6 = 65535;
                break;
            case 2412:
                str = "audio/3gpp";
                if (m11774B.equals("L8")) {
                    c6 = 1;
                    break;
                }
                c6 = 65535;
                break;
            case 64593:
                str = "audio/3gpp";
                if (m11774B.equals("AC3")) {
                    c6 = 2;
                    break;
                }
                c6 = 65535;
                break;
            case 64934:
                str = "audio/3gpp";
                if (m11774B.equals("AMR")) {
                    c6 = 3;
                    break;
                }
                c6 = 65535;
                break;
            case 74609:
                str = "audio/3gpp";
                if (m11774B.equals("L16")) {
                    c6 = 4;
                    break;
                }
                c6 = 65535;
                break;
            case 85182:
                str = "audio/3gpp";
                if (m11774B.equals("VP8")) {
                    c6 = 5;
                    break;
                }
                c6 = 65535;
                break;
            case 85183:
                str = "audio/3gpp";
                if (m11774B.equals("VP9")) {
                    c6 = 6;
                    break;
                }
                c6 = 65535;
                break;
            case 2194728:
                str = "audio/3gpp";
                if (m11774B.equals("H264")) {
                    c6 = 7;
                    break;
                }
                c6 = 65535;
                break;
            case 2194729:
                str = "audio/3gpp";
                if (m11774B.equals("H265")) {
                    c6 = '\b';
                    break;
                }
                c6 = 65535;
                break;
            case 2433087:
                str = "audio/3gpp";
                if (m11774B.equals("OPUS")) {
                    c6 = '\t';
                    break;
                }
                c6 = 65535;
                break;
            case 2450119:
                str = "audio/3gpp";
                if (m11774B.equals("PCMA")) {
                    c6 = '\n';
                    break;
                }
                c6 = 65535;
                break;
            case 2450139:
                str = "audio/3gpp";
                if (m11774B.equals("PCMU")) {
                    c6 = 11;
                    break;
                }
                c6 = 65535;
                break;
            case 1061166827:
                str = "audio/3gpp";
                if (m11774B.equals("MP4A-LATM")) {
                    c6 = '\f';
                    break;
                }
                c6 = 65535;
                break;
            case 1934494802:
                str = "audio/3gpp";
                if (m11774B.equals("AMR-WB")) {
                    c6 = '\r';
                    break;
                }
                c6 = 65535;
                break;
            case 1959269366:
                str = "audio/3gpp";
                if (m11774B.equals("MP4V-ES")) {
                    c6 = 14;
                    break;
                }
                c6 = 65535;
                break;
            case 2137188397:
                str = "audio/3gpp";
                if (m11774B.equals("H263-1998")) {
                    c6 = 15;
                    break;
                }
                c6 = 65535;
                break;
            case 2137209252:
                str = "audio/3gpp";
                if (m11774B.equals("H263-2000")) {
                    c6 = 16;
                    break;
                }
                c6 = 65535;
                break;
            default:
                str = "audio/3gpp";
                c6 = 65535;
                break;
        }
        switch (c6) {
            case 0:
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                str2 = "audio/mp4a-latm";
                break;
            case 1:
            case 4:
                str2 = "audio/raw";
                break;
            case 2:
                str2 = "audio/ac3";
                break;
            case 3:
                str2 = str;
                break;
            case 5:
                str2 = "video/x-vnd.on2.vp8";
                break;
            case 6:
                str2 = "video/x-vnd.on2.vp9";
                break;
            case 7:
                str2 = "video/avc";
                break;
            case '\b':
                str2 = "video/hevc";
                break;
            case '\t':
                str2 = "audio/opus";
                break;
            case '\n':
                str2 = "audio/g711-alaw";
                break;
            case 11:
                str2 = "audio/g711-mlaw";
                break;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                str2 = "audio/amr-wb";
                break;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                str2 = "video/mp4v-es";
                break;
            case AbstractC12295c.f51960e /* 15 */:
            case 16:
                str2 = "video/3gpp";
                break;
            default:
                throw new IllegalArgumentException(str3);
        }
        c4709r.m7807d(str2);
        boolean equals = "audio".equals(c11231c.f47724a);
        int i12 = c11230b2.f47722c;
        if (equals) {
            int i13 = c11230b2.f47723d;
            c11230b = c11230b2;
            i13 = i13 == -1 ? str2.equals("audio/ac3") ? 6 : 1 : i13;
            c4709r.f18459F = i12;
            c4709r.f18458E = i13;
            i8 = i13;
        } else {
            c11230b = c11230b2;
            i8 = -1;
        }
        String str4 = (String) abstractC8321U2.get("fmtp");
        if (str4 == null) {
            mo106c = C8364s0.f35999s;
            abstractC8321U = abstractC8321U2;
            obj = "MP4A-LATM";
            i9 = i12;
        } else {
            String str5 = AbstractC5617G.f22445a;
            abstractC8321U = abstractC8321U2;
            obj = "MP4A-LATM";
            String[] split = str4.split(" ", 2);
            i9 = i12;
            AbstractC3489c.m6488y(str4, split.length == 2);
            String[] split2 = split[1].split(";\\s?", 0);
            C0047P c0047p = new C0047P(4, 11);
            int i14 = 0;
            for (int length = split2.length; i14 < length; length = length) {
                String[] strArr = split2;
                String[] split3 = strArr[i14].split("=", 2);
                c0047p.mo96C(split3[0], split3[1]);
                i14++;
                split2 = strArr;
            }
            mo106c = c0047p.mo106c();
        }
        switch (str2.hashCode()) {
            case -1664118616:
                if (str2.equals("video/3gpp")) {
                    c8 = 5;
                    break;
                }
                c8 = 65535;
                break;
            case -1662541442:
                if (str2.equals("video/hevc")) {
                    c8 = 7;
                    break;
                }
                c8 = 65535;
                break;
            case -1606874997:
                if (str2.equals("audio/amr-wb")) {
                    c8 = 2;
                    break;
                }
                c8 = 65535;
                break;
            case -53558318:
                if (str2.equals("audio/mp4a-latm")) {
                    c8 = 0;
                    break;
                }
                c8 = 65535;
                break;
            case 187078296:
                if (str2.equals("audio/ac3")) {
                    c8 = 11;
                    break;
                }
                c8 = 65535;
                break;
            case 187094639:
                if (str2.equals("audio/raw")) {
                    c8 = '\n';
                    break;
                }
                c8 = 65535;
                break;
            case 1187890754:
                if (str2.equals("video/mp4v-es")) {
                    c8 = 4;
                    break;
                }
                c8 = 65535;
                break;
            case 1331836730:
                if (str2.equals("video/avc")) {
                    c8 = 6;
                    break;
                }
                c8 = 65535;
                break;
            case 1503095341:
                if (str2.equals(str)) {
                    c8 = 1;
                    break;
                }
                c8 = 65535;
                break;
            case 1504891608:
                if (str2.equals("audio/opus")) {
                    c8 = 3;
                    break;
                }
                c8 = 65535;
                break;
            case 1599127256:
                if (str2.equals("video/x-vnd.on2.vp8")) {
                    c8 = '\b';
                    break;
                }
                c8 = 65535;
                break;
            case 1599127257:
                if (str2.equals("video/x-vnd.on2.vp9")) {
                    c8 = '\t';
                    break;
                }
                c8 = 65535;
                break;
            case 1903231877:
                if (str2.equals("audio/g711-alaw")) {
                    c8 = '\f';
                    break;
                }
                c8 = 65535;
                break;
            case 1903589369:
                if (str2.equals("audio/g711-mlaw")) {
                    c8 = '\r';
                    break;
                }
                c8 = 65535;
                break;
            default:
                c8 = 65535;
                break;
        }
        switch (c8) {
            case 0:
                i10 = i9;
                AbstractC3489c.m6489z(i8 != -1);
                AbstractC3489c.m6488y("missing attribute fmtp", !mo106c.isEmpty());
                Object obj2 = obj;
                if (str3.equals(obj2)) {
                    AbstractC3489c.m6488y("Only supports cpresent=0 in AAC audio.", mo106c.containsKey("cpresent") && ((String) mo106c.get("cpresent")).equals("0"));
                    String str6 = (String) mo106c.get("config");
                    AbstractC3489c.m6424D(str6, "AAC audio stream must include config fmtp parameter");
                    AbstractC3489c.m6488y("Malformat MPEG4 config: ".concat(str6), str6.length() % 2 == 0);
                    byte[] m9317w = AbstractC5617G.m9317w(str6);
                    C1726K c1726k = new C1726K(m9317w.length, m9317w);
                    AbstractC3489c.m6488y("Only supports audio mux version 0.", c1726k.m3776i(1) == 0);
                    AbstractC3489c.m6488y("Only supports allStreamsSameTimeFraming.", c1726k.m3776i(1) == 1);
                    c1726k.m3787t(6);
                    AbstractC3489c.m6488y("Only supports one program.", c1726k.m3776i(4) == 0);
                    AbstractC3489c.m6488y("Only supports one numLayer.", c1726k.m3776i(3) == 0);
                    try {
                        C1729a m3808r = AbstractC1730b.m3808r(c1726k, false);
                        c4709r.f18459F = m3808r.f6145b;
                        c4709r.f18458E = m3808r.f6146c;
                        c4709r.f18477j = m3808r.f6144a;
                    } catch (C4670V e3) {
                        throw new IllegalArgumentException(e3);
                    }
                }
                String str7 = (String) mo106c.get("profile-level-id");
                if (str7 == null && str3.equals(obj2)) {
                    str7 = "30";
                }
                AbstractC3489c.m6488y("missing profile-level-id param", (str7 == null || str7.isEmpty()) ? false : true);
                c4709r.f18477j = "mp4a.40." + str7;
                c4709r.f18483p = AbstractC8318Q.m13924t(AbstractC1730b.m3791a(i10, i8));
                AbstractC3489c.m6489z(i10 > 0);
                this.f47846a = new C11238j(new C4711s(c4709r), c11230b.f47720a, i10, (C8364s0) mo106c, str3);
                String str8 = (String) abstractC8321U.get("control");
                parse = Uri.parse(str8);
                if (!parse.isAbsolute()) {
                    parse = !TextUtils.isEmpty(c11241m.m18453b("Content-Base")) ? Uri.parse(c11241m.m18453b("Content-Base")) : !TextUtils.isEmpty(c11241m.m18453b("Content-Location")) ? Uri.parse(c11241m.m18453b("Content-Location")) : uri;
                    if (!str8.equals("*")) {
                        parse = parse.buildUpon().appendEncodedPath(str8).build();
                    }
                }
                this.f47847b = parse;
                return;
            case 1:
            case 2:
                i10 = i9;
                AbstractC3489c.m6488y("Multi channel AMR is not currently supported.", i8 == 1);
                AbstractC3489c.m6488y("fmtp parameters must include octet-align.", !mo106c.isEmpty());
                AbstractC3489c.m6488y("Only octet aligned mode is currently supported.", mo106c.containsKey("octet-align"));
                AbstractC3489c.m6488y("Interleaving mode is not currently supported.", !mo106c.containsKey("interleaving"));
                AbstractC3489c.m6489z(i10 > 0);
                this.f47846a = new C11238j(new C4711s(c4709r), c11230b.f47720a, i10, (C8364s0) mo106c, str3);
                String str82 = (String) abstractC8321U.get("control");
                parse = Uri.parse(str82);
                if (!parse.isAbsolute()) {
                }
                this.f47847b = parse;
                return;
            case 3:
                AbstractC3489c.m6489z(i8 != -1);
                i10 = i9;
                AbstractC3489c.m6488y("Invalid OPUS clock rate.", i10 == 48000);
                AbstractC3489c.m6489z(i10 > 0);
                this.f47846a = new C11238j(new C4711s(c4709r), c11230b.f47720a, i10, (C8364s0) mo106c, str3);
                String str822 = (String) abstractC8321U.get("control");
                parse = Uri.parse(str822);
                if (!parse.isAbsolute()) {
                }
                this.f47847b = parse;
                return;
            case 4:
                AbstractC3489c.m6489z(!mo106c.isEmpty());
                String str9 = (String) mo106c.get("config");
                if (str9 != null) {
                    byte[] m9317w2 = AbstractC5617G.m9317w(str9);
                    c4709r.f18483p = AbstractC8318Q.m13924t(m9317w2);
                    byte[] bArr = AbstractC5623f.f22470a;
                    C5642y c5642y = new C5642y(m9317w2);
                    int i15 = 0;
                    while (true) {
                        int i16 = i15 + 3;
                        if (i16 >= m9317w2.length) {
                            z8 = false;
                        } else if (c5642y.m9399E() == 1 && (m9317w2[i16] & 240) == 32) {
                            z8 = true;
                        } else {
                            c5642y.m9408N(c5642y.f22536b - 2);
                            i15++;
                        }
                    }
                    AbstractC3489c.m6488y("Invalid input: VOL not found.", z8);
                    C1726K c1726k2 = new C1726K(m9317w2.length, m9317w2);
                    c1726k2.m3787t((i15 + 4) * 8);
                    c1726k2.m3787t(1);
                    c1726k2.m3787t(8);
                    if (c1726k2.m3775h()) {
                        c1726k2.m3787t(4);
                        c1726k2.m3787t(3);
                    }
                    if (c1726k2.m3776i(4) == 15) {
                        c1726k2.m3787t(8);
                        c1726k2.m3787t(8);
                    }
                    if (c1726k2.m3775h()) {
                        c1726k2.m3787t(2);
                        c1726k2.m3787t(1);
                        if (c1726k2.m3775h()) {
                            c1726k2.m3787t(79);
                        }
                    }
                    AbstractC3489c.m6488y("Only supports rectangular video object layer shape.", c1726k2.m3776i(2) == 0);
                    AbstractC3489c.m6489z(c1726k2.m3775h());
                    int m3776i = c1726k2.m3776i(16);
                    AbstractC3489c.m6489z(c1726k2.m3775h());
                    if (c1726k2.m3775h()) {
                        AbstractC3489c.m6489z(m3776i > 0);
                        int i17 = 0;
                        for (int i18 = m3776i - 1; i18 > 0; i18 >>= 1) {
                            i17++;
                        }
                        c1726k2.m3787t(i17);
                    }
                    AbstractC3489c.m6489z(c1726k2.m3775h());
                    int m3776i2 = c1726k2.m3776i(13);
                    AbstractC3489c.m6489z(c1726k2.m3775h());
                    int m3776i3 = c1726k2.m3776i(13);
                    AbstractC3489c.m6489z(c1726k2.m3775h());
                    c1726k2.m3787t(1);
                    Pair create = Pair.create(Integer.valueOf(m3776i2), Integer.valueOf(m3776i3));
                    c4709r.f18487t = ((Integer) create.first).intValue();
                    c4709r.f18488u = ((Integer) create.second).intValue();
                } else {
                    c4709r.f18487t = 352;
                    c4709r.f18488u = 288;
                }
                String str10 = (String) mo106c.get("profile-level-id");
                c4709r.f18477j = "mp4v.".concat(str10 == null ? "1" : str10);
                i10 = i9;
                AbstractC3489c.m6489z(i10 > 0);
                this.f47846a = new C11238j(new C4711s(c4709r), c11230b.f47720a, i10, (C8364s0) mo106c, str3);
                String str8222 = (String) abstractC8321U.get("control");
                parse = Uri.parse(str8222);
                if (!parse.isAbsolute()) {
                }
                this.f47847b = parse;
                return;
            case 5:
                c4709r.f18487t = 352;
                c4709r.f18488u = 288;
                i10 = i9;
                AbstractC3489c.m6489z(i10 > 0);
                this.f47846a = new C11238j(new C4711s(c4709r), c11230b.f47720a, i10, (C8364s0) mo106c, str3);
                String str82222 = (String) abstractC8321U.get("control");
                parse = Uri.parse(str82222);
                if (!parse.isAbsolute()) {
                }
                this.f47847b = parse;
                return;
            case 6:
                AbstractC3489c.m6488y("missing attribute fmtp", !mo106c.isEmpty());
                AbstractC3489c.m6488y("missing sprop parameter", mo106c.containsKey("sprop-parameter-sets"));
                String str11 = (String) mo106c.get("sprop-parameter-sets");
                str11.getClass();
                String str12 = AbstractC5617G.f22445a;
                String[] split4 = str11.split(",", -1);
                AbstractC3489c.m6488y("empty sprop value", split4.length == 2);
                C8354n0 m13925u = AbstractC8318Q.m13925u(m18462a(split4[0]), m18462a(split4[1]));
                c4709r.f18483p = m13925u;
                byte[] bArr2 = (byte[]) m13925u.get(0);
                C5734o m9542j = AbstractC5735p.m9542j(bArr2, 4, bArr2.length);
                c4709r.f18493z = m9542j.f22727g;
                c4709r.f18488u = m9542j.f22726f;
                c4709r.f18487t = m9542j.f22725e;
                c4709r.f18456C = new C4689h(m9542j.f22736p, m9542j.f22737q, m9542j.f22738r, m9542j.f22728h + 8, m9542j.f22729i + 8, null);
                String str13 = (String) mo106c.get("profile-level-id");
                if (str13 != null) {
                    c4709r.f18477j = "avc1.".concat(str13);
                } else {
                    c4709r.f18477j = AbstractC5623f.m9366a(m9542j.f22721a, m9542j.f22722b, m9542j.f22723c);
                }
                i10 = i9;
                AbstractC3489c.m6489z(i10 > 0);
                this.f47846a = new C11238j(new C4711s(c4709r), c11230b.f47720a, i10, (C8364s0) mo106c, str3);
                String str822222 = (String) abstractC8321U.get("control");
                parse = Uri.parse(str822222);
                if (!parse.isAbsolute()) {
                }
                this.f47847b = parse;
                return;
            case 7:
                AbstractC3489c.m6488y("missing attribute fmtp", !mo106c.isEmpty());
                if (mo106c.containsKey("sprop-max-don-diff")) {
                    String str14 = (String) mo106c.get("sprop-max-don-diff");
                    str14.getClass();
                    int parseInt = Integer.parseInt(str14);
                    AbstractC3489c.m6488y("non-zero sprop-max-don-diff " + parseInt + " is not supported", parseInt == 0);
                }
                AbstractC3489c.m6488y("missing sprop-vps parameter", mo106c.containsKey("sprop-vps"));
                String str15 = (String) mo106c.get("sprop-vps");
                str15.getClass();
                AbstractC3489c.m6488y("missing sprop-sps parameter", mo106c.containsKey("sprop-sps"));
                String str16 = (String) mo106c.get("sprop-sps");
                str16.getClass();
                AbstractC3489c.m6488y("missing sprop-pps parameter", mo106c.containsKey("sprop-pps"));
                String str17 = (String) mo106c.get("sprop-pps");
                str17.getClass();
                Object[] objArr = {m18462a(str15), m18462a(str16), m18462a(str17)};
                AbstractC8367u.m13977e(objArr);
                C8354n0 m13920n = AbstractC8318Q.m13920n(3, objArr);
                c4709r.f18483p = m13920n;
                byte[] bArr3 = (byte[]) m13920n.get(1);
                C5731l m9540h = AbstractC5735p.m9540h(bArr3, 4, bArr3.length, null);
                c4709r.f18493z = m9540h.f22711i;
                c4709r.f18488u = m9540h.f22708f;
                c4709r.f18487t = m9540h.f22707e;
                c4709r.f18456C = new C4689h(m9540h.f22713k, m9540h.f22714l, m9540h.f22715m, m9540h.f22705c + 8, m9540h.f22706d + 8, null);
                C5728i c5728i = m9540h.f22704b;
                if (c5728i != null) {
                    c4709r.f18477j = AbstractC5623f.m9367b(c5728i.f22690a, c5728i.f22692c, c5728i.f22693d, c5728i.f22695f, c5728i.f22691b, c5728i.f22694e);
                }
                i10 = i9;
                AbstractC3489c.m6489z(i10 > 0);
                this.f47846a = new C11238j(new C4711s(c4709r), c11230b.f47720a, i10, (C8364s0) mo106c, str3);
                String str8222222 = (String) abstractC8321U.get("control");
                parse = Uri.parse(str8222222);
                if (!parse.isAbsolute()) {
                }
                this.f47847b = parse;
                return;
            case '\b':
                c4709r.f18487t = 320;
                c4709r.f18488u = 240;
                i10 = i9;
                AbstractC3489c.m6489z(i10 > 0);
                this.f47846a = new C11238j(new C4711s(c4709r), c11230b.f47720a, i10, (C8364s0) mo106c, str3);
                String str82222222 = (String) abstractC8321U.get("control");
                parse = Uri.parse(str82222222);
                if (!parse.isAbsolute()) {
                }
                this.f47847b = parse;
                return;
            case '\t':
                c4709r.f18487t = 320;
                c4709r.f18488u = 240;
                i10 = i9;
                AbstractC3489c.m6489z(i10 > 0);
                this.f47846a = new C11238j(new C4711s(c4709r), c11230b.f47720a, i10, (C8364s0) mo106c, str3);
                String str822222222 = (String) abstractC8321U.get("control");
                parse = Uri.parse(str822222222);
                if (!parse.isAbsolute()) {
                }
                this.f47847b = parse;
                return;
            case '\n':
                AbstractC3489c.m6489z(str3.equals("L8") || str3.equals("L16"));
                c4709r.f18460G = str3.equals("L8") ? 3 : 268435456;
                i10 = i9;
                AbstractC3489c.m6489z(i10 > 0);
                this.f47846a = new C11238j(new C4711s(c4709r), c11230b.f47720a, i10, (C8364s0) mo106c, str3);
                String str8222222222 = (String) abstractC8321U.get("control");
                parse = Uri.parse(str8222222222);
                if (!parse.isAbsolute()) {
                }
                this.f47847b = parse;
                return;
            default:
                i10 = i9;
                AbstractC3489c.m6489z(i10 > 0);
                this.f47846a = new C11238j(new C4711s(c4709r), c11230b.f47720a, i10, (C8364s0) mo106c, str3);
                String str82222222222 = (String) abstractC8321U.get("control");
                parse = Uri.parse(str82222222222);
                if (!parse.isAbsolute()) {
                }
                this.f47847b = parse;
                return;
        }
    }

    /* renamed from: a */
    public static byte[] m18462a(String str) {
        byte[] decode = Base64.decode(str, 0);
        byte[] bArr = new byte[decode.length + 4];
        System.arraycopy(AbstractC5735p.f22740a, 0, bArr, 0, 4);
        System.arraycopy(decode, 0, bArr, 4, decode.length);
        return bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C11248t.class == obj.getClass()) {
            C11248t c11248t = (C11248t) obj;
            if (this.f47846a.equals(c11248t.f47846a) && this.f47847b.equals(c11248t.f47847b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f47847b.hashCode() + ((this.f47846a.hashCode() + 217) * 31);
    }
}
