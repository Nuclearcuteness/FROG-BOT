package p300i5;

import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import androidx.lifecycle.AbstractC6195S;
import androidx.lifecycle.AbstractC6201Y;
import com.anilili.data.model.Category;
import com.anilili.data.model.EpisodeItem;
import com.anilili.data.model.EpisodesResult;
import com.anilili.data.model.Media;
import com.anilili.data.model.PipeModelsKt;
import com.anilili.data.model.ProviderData;
import com.anilili.data.model.SkipTimes;
import com.anilili.data.model.SourceVariant;
import com.anilili.data.model.SourcesResult;
import com.anilili.data.model.StreamItem;
import com.anilili.data.model.SubtitleItem;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import p005A4.AbstractC0165m;
import p008B.AbstractC0203L;
import p031D4.C0588B;
import p031D4.C0598L;
import p031D4.C0610Y;
import p031D4.C0624m;
import p039E4.AbstractC0802E;
import p039E4.C0799B;
import p039E4.C0812O;
import p039E4.C0861w;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p050F6.AbstractC1154w;
import p050F6.C1119A;
import p050F6.C1120B;
import p050F6.C1157z;
import p059G6.C1325c;
import p059G6.C1329g;
import p100L4.C2880c2;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3097c;
import p117N4.C3172c;
import p117N4.EnumC3170a;
import p122O1.C3236a;
import p125O4.AbstractC3362b3;
import p125O4.C3283I0;
import p125O4.C3440r1;
import p125O4.C3467y0;
import p133P4.C3529t;
import p133P4.C3530u;
import p133P4.C3531v;
import p140Q3.AbstractC3656a;
import p150R4.C3906j3;
import p159S4.AbstractC4092M0;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p259d7.AbstractC6904o;
import p259d7.C6897h;
import p259d7.C6898i;
import p259d7.C6899j;
import p259d7.C6900k;
import p259d7.C6908s;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p293h7.AbstractC7635F;
import p293h7.C7636F0;
import p293h7.EnumC7633E;
import p293h7.InterfaceC7641I;
import p304j$.util.Map;
import p320k5.C9245b7;
import p320k5.C9285f7;
import p320k5.EnumC9062H4;
import p322k7.AbstractC9502Z;
import p322k7.C9496T;
import p322k7.C9497U;
import p322k7.C9501Y;
import p322k7.C9528m0;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p395t2.AbstractC10980c;
import p437y4.C12120B1;
import p437y4.C12130F;
import p437y4.C12133G;
import p437y4.C12221l1;
import p437y4.C12263z1;
import p437y4.EnumC12257x1;

/* renamed from: i5.J8 */
/* loaded from: classes3.dex */
public final class C7893J8 extends AbstractC6201Y {

    /* renamed from: A */
    public final LinkedHashSet f32558A;

    /* renamed from: B */
    public final LinkedHashSet f32559B;

    /* renamed from: C */
    public final LinkedHashSet f32560C;

    /* renamed from: D */
    public double f32561D;

    /* renamed from: E */
    public final LinkedHashSet f32562E;

    /* renamed from: F */
    public Double f32563F;

    /* renamed from: G */
    public final LinkedHashSet f32564G;

    /* renamed from: H */
    public boolean f32565H;

    /* renamed from: I */
    public C0911j f32566I;

    /* renamed from: J */
    public C8243u2 f32567J;

    /* renamed from: K */
    public C7636F0 f32568K;

    /* renamed from: L */
    public boolean f32569L;

    /* renamed from: M */
    public final C9501Y f32570M;

    /* renamed from: N */
    public final C9496T f32571N;

    /* renamed from: O */
    public final LinkedHashSet f32572O;

    /* renamed from: P */
    public final LinkedHashSet f32573P;

    /* renamed from: Q */
    public final LinkedHashSet f32574Q;

    /* renamed from: R */
    public final LinkedHashSet f32575R;

    /* renamed from: S */
    public final LinkedHashSet f32576S;

    /* renamed from: T */
    public final LinkedHashSet f32577T;

    /* renamed from: U */
    public final LinkedHashMap f32578U;

    /* renamed from: V */
    public final LinkedHashSet f32579V;

    /* renamed from: W */
    public List f32580W;

    /* renamed from: X */
    public C7636F0 f32581X;

    /* renamed from: Y */
    public C7636F0 f32582Y;

    /* renamed from: Z */
    public C7636F0 f32583Z;

    /* renamed from: a0 */
    public C7636F0 f32584a0;

    /* renamed from: b */
    public final C12221l1 f32585b;

    /* renamed from: b0 */
    public C7636F0 f32586b0;

    /* renamed from: c */
    public final C9528m0 f32587c;

    /* renamed from: c0 */
    public C7636F0 f32588c0;

    /* renamed from: d */
    public final C9497U f32589d;

    /* renamed from: d0 */
    public boolean f32590d0;

    /* renamed from: e */
    public final C9528m0 f32591e;

    /* renamed from: e0 */
    public boolean f32592e0;

    /* renamed from: f */
    public final C9497U f32593f;

    /* renamed from: f0 */
    public C7636F0 f32594f0;

    /* renamed from: g */
    public int f32595g;

    /* renamed from: g0 */
    public boolean f32596g0;

    /* renamed from: h */
    public Category f32597h;

    /* renamed from: h0 */
    public C7636F0 f32598h0;

    /* renamed from: i */
    public SourceVariant f32599i;

    /* renamed from: i0 */
    public C7870H5 f32600i0;

    /* renamed from: j */
    public boolean f32601j;

    /* renamed from: j0 */
    public C7636F0 f32602j0;

    /* renamed from: k */
    public EnumC9062H4 f32603k;

    /* renamed from: k0 */
    public C7636F0 f32604k0;

    /* renamed from: l */
    public C9285f7 f32605l;

    /* renamed from: l0 */
    public boolean f32606l0;

    /* renamed from: m */
    public C0911j f32607m;

    /* renamed from: m0 */
    public boolean f32608m0;

    /* renamed from: n */
    public String f32609n;

    /* renamed from: n0 */
    public EpisodesResult f32610n0;

    /* renamed from: o */
    public String f32611o;

    /* renamed from: o0 */
    public C0911j f32612o0;

    /* renamed from: p */
    public List f32613p;

    /* renamed from: p0 */
    public long f32614p0;

    /* renamed from: q */
    public String f32615q;

    /* renamed from: q0 */
    public long f32616q0;

    /* renamed from: r */
    public String f32617r;

    /* renamed from: r0 */
    public long f32618r0;

    /* renamed from: s */
    public String f32619s;

    /* renamed from: s0 */
    public Double f32620s0;

    /* renamed from: t */
    public String f32621t;

    /* renamed from: t0 */
    public String f32622t0;

    /* renamed from: u */
    public String f32623u;

    /* renamed from: u0 */
    public int f32624u0;

    /* renamed from: v */
    public Integer f32625v;

    /* renamed from: w */
    public Integer f32626w;

    /* renamed from: x */
    public String f32627x;

    /* renamed from: y */
    public Integer f32628y;

    /* renamed from: z */
    public String f32629z;

    /* JADX WARN: Multi-variable type inference failed */
    public C7893J8() {
        C12221l1 c12221l1 = AbstractC10102f.f43269a;
        List list = null;
        Object[] objArr = 0;
        if (c12221l1 == null) {
            AbstractC5444k.m9032l("repository");
            throw null;
        }
        this.f32585b = c12221l1;
        C9528m0 m15748b = AbstractC9502Z.m15748b(C3530u.f12819a);
        this.f32587c = m15748b;
        this.f32589d = new C9497U(m15748b);
        C9528m0 m15748b2 = AbstractC9502Z.m15748b(null);
        this.f32591e = m15748b2;
        this.f32593f = new C9497U(m15748b2);
        AbstractC7635F.m13243x(AbstractC6195S.m10581j(this), null, null, new C8012W7(this, null), 3);
        this.f32597h = Category.SUB;
        this.f32599i = SourceVariant.GENERIC_SUB;
        this.f32609n = "auto";
        this.f32611o = "";
        C1157z c1157z = C1157z.f3959m;
        this.f32613p = c1157z;
        this.f32617r = "Anime";
        this.f32558A = new LinkedHashSet();
        this.f32559B = new LinkedHashSet();
        this.f32560C = new LinkedHashSet();
        this.f32561D = 1.0d;
        this.f32562E = new LinkedHashSet();
        this.f32564G = new LinkedHashSet();
        C9501Y m15747a = AbstractC9502Z.m15747a(1, 5, null);
        this.f32570M = m15747a;
        this.f32571N = new C9496T(m15747a);
        this.f32572O = new LinkedHashSet();
        this.f32573P = new LinkedHashSet();
        this.f32574Q = new LinkedHashSet();
        this.f32575R = new LinkedHashSet();
        this.f32576S = new LinkedHashSet();
        this.f32577T = new LinkedHashSet();
        this.f32578U = new LinkedHashMap();
        this.f32579V = new LinkedHashSet();
        this.f32580W = c1157z;
        this.f32610n0 = new EpisodesResult(c1157z, list, 2, objArr == true ? 1 : 0);
    }

    /* renamed from: L */
    public static String m13485L(StreamItem streamItem) {
        Object m7903z;
        String str = streamItem.isEmbed() ? "embed" : streamItem.isHls() ? "hls" : streamItem.isDash() ? "dash" : "direct";
        String m12332D1 = AbstractC7049p.m12332D1(48, streamItem.getLabel());
        String audio = streamItem.getAudio();
        if (audio == null) {
            audio = "unknown";
        }
        Object height = streamItem.getHeight();
        if (height == null) {
            height = "auto";
        }
        try {
            m7903z = Uri.parse(streamItem.getUrl()).getHost();
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (m7903z instanceof C0913l) {
            m7903z = null;
        }
        String str2 = (String) m7903z;
        return str + " label=" + m12332D1 + " audio=" + audio + " height=" + height + " host=" + (str2 != null ? str2 : "unknown");
    }

    /* renamed from: N */
    public static String m13486N(double d8) {
        return d8 % 1.0d == 0.0d ? String.valueOf((int) d8) : String.valueOf(d8);
    }

    /* renamed from: U */
    public static void m13487U(C7893J8 c7893j8, int i8, boolean z8, boolean z9, int i9) {
        if ((i9 & 2) != 0) {
            z8 = false;
        }
        if ((i9 & 4) != 0) {
            z9 = c7893j8.f32601j;
        }
        c7893j8.getClass();
        C3057n0 c3057n0 = C3057n0.f11008a;
        StringBuilder m517r = AbstractC0203L.m517r(i8, c7893j8.f32613p.size(), "Watch playIndex requested index=", " spineSize=", " autoAdvance=");
        m517r.append(z8);
        c3057n0.m5415e(m517r.toString());
        if (i8 < 0 || i8 >= c7893j8.f32613p.size()) {
            AbstractC10303E.m16439C("Watch playIndex ignored out of bounds index=", i8, c3057n0);
            return;
        }
        c7893j8.f32572O.clear();
        c7893j8.f32573P.clear();
        c7893j8.f32574Q.clear();
        c7893j8.f32601j = z9;
        c7893j8.f32565H = z8;
        c7893j8.m13514P(((EpisodeItem) c7893j8.f32613p.get(i8)).getNumber(), null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0035  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m13488e(C7893J8 c7893j8, int i8, EpisodesResult episodesResult, Double d8, AbstractC3097c abstractC3097c) {
        C8021X7 c8021x7;
        int i9;
        String str;
        String str2;
        EpisodesResult episodesResult2;
        Double lastEpisodeNumber;
        String m13486N;
        int i10 = i8;
        EpisodesResult episodesResult3 = episodesResult;
        Double d9 = d8;
        c7893j8.getClass();
        if (abstractC3097c instanceof C8021X7) {
            c8021x7 = (C8021X7) abstractC3097c;
            int i11 = c8021x7.f33656u;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c8021x7.f33656u = i11 - Integer.MIN_VALUE;
                Object obj = c8021x7.f33654s;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i9 = c8021x7.f33656u;
                str = "none";
                List list = null;
                Object[] objArr = 0;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    if (d9 == null || episodesResult3.isEmpty() || episodesResult3.carriesEpisode(d9.doubleValue())) {
                        return episodesResult3;
                    }
                    C3057n0 c3057n0 = C3057n0.f11008a;
                    String m13486N2 = m13486N(d9.doubleValue());
                    Double lastEpisodeNumber2 = episodesResult3.getLastEpisodeNumber();
                    if (lastEpisodeNumber2 == null || (str2 = m13486N(lastEpisodeNumber2.doubleValue())) == null) {
                        str2 = "none";
                    }
                    c3057n0.m5415e("Watch catalog behind requested episode id=" + i10 + " episode=" + m13486N2 + " last=" + str2);
                    C8059b8 c8059b8 = new C8059b8(i10, null, c7893j8);
                    c8021x7.f33652q = episodesResult3;
                    c8021x7.f33653r = d9;
                    c8021x7.f33651p = i10;
                    c8021x7.f33656u = 1;
                    obj = AbstractC7635F.m13218J(8000L, c8059b8, c8021x7);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i10 = c8021x7.f33651p;
                    Double d10 = c8021x7.f33653r;
                    EpisodesResult episodesResult4 = c8021x7.f33652q;
                    AbstractC4759u.m7881Y(obj);
                    d9 = d10;
                    episodesResult3 = episodesResult4;
                }
                episodesResult2 = (EpisodesResult) obj;
                if (episodesResult2 == null) {
                    episodesResult2 = new EpisodesResult(C1157z.f3959m, list, 2, objArr == true ? 1 : 0);
                    C3057n0.f11008a.m5415e("Watch catalog refresh timed out id=" + i10 + " afterMs=8000");
                }
                c7893j8.f32585b.getClass();
                EpisodesResult m19385E = C12221l1.m19385E(episodesResult3, episodesResult2);
                C3057n0 c3057n02 = C3057n0.f11008a;
                String m13486N3 = m13486N(d9.doubleValue());
                boolean carriesEpisode = m19385E.carriesEpisode(d9.doubleValue());
                lastEpisodeNumber = m19385E.getLastEpisodeNumber();
                if (lastEpisodeNumber != null && (m13486N = m13486N(lastEpisodeNumber.doubleValue())) != null) {
                    str = m13486N;
                }
                String m2306R0 = AbstractC1147p.m2306R0(episodesResult2.getProviderNames(), null, null, null, 0, null, null, 63);
                StringBuilder sb = new StringBuilder("Watch catalog refreshed id=");
                sb.append(i10);
                sb.append(" episode=");
                sb.append(m13486N3);
                sb.append(" reached=");
                sb.append(carriesEpisode);
                sb.append(" last=");
                sb.append(str);
                sb.append(" refetched=");
                AbstractC10303E.m16442F(sb, m2306R0, c3057n02);
                return m19385E;
            }
        }
        c8021x7 = new C8021X7(c7893j8, abstractC3097c);
        Object obj2 = c8021x7.f33654s;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c8021x7.f33656u;
        str = "none";
        List list2 = null;
        Object[] objArr2 = 0;
        if (i9 != 0) {
        }
        episodesResult2 = (EpisodesResult) obj2;
        if (episodesResult2 == null) {
        }
        c7893j8.f32585b.getClass();
        EpisodesResult m19385E2 = C12221l1.m19385E(episodesResult3, episodesResult2);
        C3057n0 c3057n022 = C3057n0.f11008a;
        String m13486N32 = m13486N(d9.doubleValue());
        boolean carriesEpisode2 = m19385E2.carriesEpisode(d9.doubleValue());
        lastEpisodeNumber = m19385E2.getLastEpisodeNumber();
        if (lastEpisodeNumber != null) {
            str = m13486N;
        }
        String m2306R02 = AbstractC1147p.m2306R0(episodesResult2.getProviderNames(), null, null, null, 0, null, null, 63);
        StringBuilder sb2 = new StringBuilder("Watch catalog refreshed id=");
        sb2.append(i10);
        sb2.append(" episode=");
        sb2.append(m13486N32);
        sb2.append(" reached=");
        sb2.append(carriesEpisode2);
        sb2.append(" last=");
        sb2.append(str);
        sb2.append(" refetched=");
        AbstractC10303E.m16442F(sb2, m2306R02, c3057n022);
        return m19385E2;
    }

    /* renamed from: f */
    public static final String m13489f(C7893J8 c7893j8, String str, C3172c c3172c) {
        c7893j8.getClass();
        C12263z1 c12263z1 = C12263z1.f51811a;
        return C12263z1.m19477e(str) + " failed (" + c3172c.m5552a() + "). Trying another source…";
    }

    /* renamed from: m */
    public static final void m13496m(C7893J8 c7893j8, int i8) {
        C7636F0 c7636f0 = c7893j8.f32583Z;
        if (c7636f0 != null) {
            c7636f0.mo13203c(null);
        }
        if (c7893j8.f32608m0) {
            C3057n0.f11008a.m5415e("Watch supplemental catalog deferred id=" + i8 + " episodes=" + c7893j8.f32613p.size());
        }
        c7893j8.f32583Z = AbstractC7635F.m13243x(AbstractC6195S.m10581j(c7893j8), null, c7893j8.f32608m0 ? EnumC7633E.f31444n : EnumC7633E.f31443m, new C8069c8(i8, null, c7893j8), 1);
    }

    /* renamed from: n */
    public static final void m13497n(C7893J8 c7893j8, int i8, InterfaceC7641I interfaceC7641I) {
        C7636F0 c7636f0 = c7893j8.f32586b0;
        if (c7636f0 != null) {
            c7636f0.mo13203c(null);
        }
        c7893j8.f32586b0 = AbstractC7635F.m13243x(AbstractC6195S.m10581j(c7893j8), null, null, new C8089e8(interfaceC7641I, c7893j8, i8, null), 3);
    }

    /* renamed from: o */
    public static final void m13498o(C7893J8 c7893j8, Media media) {
        C7636F0 c7636f0 = c7893j8.f32568K;
        if (c7636f0 != null) {
            c7636f0.mo13203c(null);
        }
        if (!AbstractC5444k.m9023c(media.getStatus(), "FINISHED") || AbstractC5444k.m9023c(media.getFormat(), "MOVIE")) {
            return;
        }
        c7893j8.f32568K = AbstractC7635F.m13243x(AbstractC6195S.m10581j(c7893j8), null, null, new C8099f8(media, c7893j8, null), 3);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:0|1|(2:3|(12:5|6|7|(1:(2:10|11)(2:36|37))(3:38|39|(1:41))|12|13|(1:15)|16|(1:18)|19|(3:23|(1:25)(1:32)|(2:29|(1:31)))|33))|44|6|7|(0)(0)|12|13|(0)|16|(0)|19|(4:21|23|(0)(0)|(3:27|29|(0)))|33) */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0032, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x004f, code lost:
    
        r0 = p174U3.AbstractC4759u.m7903z(r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002a  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m13499p(C7893J8 c7893j8, int i8, AbstractC3097c abstractC3097c) {
        C8149k8 c8149k8;
        int i9;
        Object m7903z;
        Throwable m1988a;
        List list;
        boolean isEmpty;
        C3531v c3531v;
        C7851F6 c7851f6;
        List list2;
        int i10 = i8;
        c7893j8.getClass();
        if (abstractC3097c instanceof C8149k8) {
            c8149k8 = (C8149k8) abstractC3097c;
            int i11 = c8149k8.f34732s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c8149k8.f34732s = i11 - Integer.MIN_VALUE;
                Object obj = c8149k8.f34730q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i9 = c8149k8.f34732s;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C12221l1 c12221l1 = c7893j8.f32585b;
                    c8149k8.f34729p = i10;
                    c8149k8.f34732s = 1;
                    obj = c12221l1.m19442o(i10, c8149k8);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i10 = c8149k8.f34729p;
                    AbstractC4759u.m7881Y(obj);
                }
                m7903z = (List) obj;
                m1988a = C0914m.m1988a(m7903z);
                if (m1988a != null) {
                    AbstractC10303E.m16440D("Watch episode metadata failed id=", i10, C3057n0.f11008a, m1988a);
                }
                C1157z c1157z = C1157z.f3959m;
                if (m7903z instanceof C0913l) {
                    m7903z = c1157z;
                }
                list = (List) m7903z;
                isEmpty = list.isEmpty();
                C0900B c0900b = C0900B.f3255a;
                if (!isEmpty && i10 == c7893j8.f32595g) {
                    c7893j8.f32580W = list;
                    c7893j8.f32613p = c7893j8.m13527d0(c7893j8.f32613p);
                    C9528m0 c9528m0 = c7893j8.f32587c;
                    Object value = c9528m0.getValue();
                    c3531v = !(value instanceof C3531v) ? (C3531v) value : null;
                    if (c3531v != null && (c7851f6 = (C7851F6) c3531v.f12820a) != null) {
                        list2 = c7851f6.f32263a;
                        if (!list2.isEmpty()) {
                            c9528m0.m15773k(null, new C3531v(C7851F6.m13456b(c7851f6, AbstractC4092M0.m7267f(i10, list2, list), 0, null, null, null, null, null, 0L, null, 0, null, false, false, false, null, null, 268435454)));
                        }
                    }
                }
                return c0900b;
            }
        }
        c8149k8 = new C8149k8(c7893j8, abstractC3097c);
        Object obj2 = c8149k8.f34730q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c8149k8.f34732s;
        if (i9 != 0) {
        }
        m7903z = (List) obj2;
        m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
        }
        C1157z c1157z2 = C1157z.f3959m;
        if (m7903z instanceof C0913l) {
        }
        list = (List) m7903z;
        isEmpty = list.isEmpty();
        C0900B c0900b2 = C0900B.f3255a;
        if (!isEmpty) {
            c7893j8.f32580W = list;
            c7893j8.f32613p = c7893j8.m13527d0(c7893j8.f32613p);
            C9528m0 c9528m02 = c7893j8.f32587c;
            Object value2 = c9528m02.getValue();
            if (!(value2 instanceof C3531v)) {
            }
            if (c3531v != null) {
                list2 = c7851f6.f32263a;
                if (!list2.isEmpty()) {
                }
            }
        }
        return c0900b2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:(2:3|(10:5|6|7|(1:(2:10|11)(2:25|26))(3:27|28|(1:30))|12|(1:23)(1:16)|17|(1:19)|20|21))|7|(0)(0)|12|(1:14)|23|17|(0)|20|21) */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0033, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0054, code lost:
    
        if ((r9 instanceof java.util.concurrent.CancellationException) == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0056, code lost:
    
        p109M4.C3057n0.f11008a.m5419t("Watch miruro " + r8 + " retry failed id=" + r7, r9);
        r9 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x009f, code lost:
    
        throw r9;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0099 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m13501r(C7893J8 c7893j8, int i8, String str, AbstractC3097c abstractC3097c) {
        C8259v8 c8259v8;
        int i9;
        EpisodesResult episodesResult;
        c7893j8.getClass();
        try {
            if (abstractC3097c instanceof C8259v8) {
                c8259v8 = (C8259v8) abstractC3097c;
                int i10 = c8259v8.f35555t;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c8259v8.f35555t = i10 - Integer.MIN_VALUE;
                    Object obj = c8259v8.f35553r;
                    EnumC2975a enumC2975a = EnumC2975a.f10724m;
                    i9 = c8259v8.f35555t;
                    if (i9 != 0) {
                        AbstractC4759u.m7881Y(obj);
                        C12221l1 c12221l1 = c7893j8.f32585b;
                        c8259v8.f35552q = str;
                        c8259v8.f35551p = i8;
                        c8259v8.f35555t = 1;
                        obj = c12221l1.m19407F(i8, true, c8259v8);
                        if (obj == enumC2975a) {
                            return enumC2975a;
                        }
                    } else {
                        if (i9 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        i8 = c8259v8.f35551p;
                        str = c8259v8.f35552q;
                        AbstractC4759u.m7881Y(obj);
                    }
                    episodesResult = (EpisodesResult) obj;
                    if (episodesResult != null || episodesResult.isEmpty()) {
                        C3057n0.f11008a.m5415e("Watch miruro " + str + " retry returned no providers id=" + i8);
                    } else {
                        c7893j8.m13510J(i8, episodesResult, str, true);
                    }
                    return C0900B.f3255a;
                }
            }
            if (i9 != 0) {
            }
            episodesResult = (EpisodesResult) obj;
            if (episodesResult != null) {
            }
            C3057n0.f11008a.m5415e("Watch miruro " + str + " retry returned no providers id=" + i8);
            return C0900B.f3255a;
        } finally {
            if (i8 == c7893j8.f32595g) {
                c7893j8.m13523Z(false);
            }
        }
        c8259v8 = new C8259v8(c7893j8, abstractC3097c);
        Object obj2 = c8259v8.f35553r;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c8259v8.f35555t;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0794  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x07e0  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x07e5  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0735  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0562  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x055d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x052b  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x04f4  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02dc A[LOOP:2: B:154:0x02d6->B:156:0x02dc, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:173:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x035e A[LOOP:0: B:15:0x0358->B:17:0x035e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0429  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x04cf  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0526  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0548  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0560  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0567  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x05da  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0681  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x06dd  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0732  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003d  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m13502s(C7893J8 c7893j8, double d8, AbstractC3097c abstractC3097c) {
        C8279x8 c8279x8;
        int i8;
        LinkedHashSet linkedHashSet;
        LinkedHashSet linkedHashSet2;
        C7851F6 c7851f6;
        Object obj;
        C9528m0 c9528m0;
        String str;
        C9528m0 c9528m02;
        Object m13522Y;
        EnumC2975a enumC2975a;
        SourceVariant sourceVariant;
        C7851F6 c7851f62;
        String str2;
        int i9;
        boolean z8;
        double d9;
        List list;
        EpisodeItem episodeItem;
        Set<C12120B1> m2336v1;
        C12130F c12130f;
        boolean z9;
        String str3;
        C9528m0 c9528m03;
        EnumC2975a enumC2975a2;
        double d10;
        int i10;
        String str4;
        EnumC2975a enumC2975a3;
        double d11;
        int i11;
        C7851F6 c7851f63;
        String str5;
        EnumC2975a enumC2975a4;
        int i12;
        Object m13522Y2;
        String str6;
        int i13;
        double d12;
        Set set;
        SourceVariant sourceVariant2;
        LinkedHashSet linkedHashSet3;
        String str7;
        String str8;
        double d13;
        int i14;
        C12130F c12130f2;
        C7851F6 c7851f64;
        C7851F6 c7851f65;
        double d14;
        LinkedHashMap linkedHashMap;
        C0900B c0900b;
        C9528m0 c9528m04;
        String str9;
        String str10;
        Object obj2;
        Object obj3;
        String str11;
        SourcesResult sourcesResult;
        SkipTimes skip;
        SourcesResult sourcesResult2;
        Iterator it;
        int i15;
        int i16;
        C0911j c0911j;
        long j8;
        C0861w m1844j;
        StreamItem m13533e;
        Category category;
        boolean z10;
        C7636F0 c7636f0;
        C7893J8 c7893j82;
        CancellationException cancellationException;
        C12130F c12130f3;
        double d15;
        C7636F0 c7636f02;
        String str12;
        C7636F0 c7636f03;
        Object c3529t;
        c7893j8.getClass();
        if (abstractC3097c instanceof C8279x8) {
            c8279x8 = (C8279x8) abstractC3097c;
            int i17 = c8279x8.f35705y;
            if ((i17 & Integer.MIN_VALUE) != 0) {
                c8279x8.f35705y = i17 - Integer.MIN_VALUE;
                C8279x8 c8279x82 = c8279x8;
                Object obj4 = c8279x82.f35703w;
                EnumC2975a enumC2975a5 = EnumC2975a.f10724m;
                i8 = c8279x82.f35705y;
                LinkedHashSet linkedHashSet4 = c7893j8.f32562E;
                LinkedHashSet linkedHashSet5 = c7893j8.f32575R;
                C9528m0 c9528m05 = c7893j8.f32591e;
                C9528m0 c9528m06 = c7893j8.f32587c;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj4);
                    c7893j8.f32579V.clear();
                    if (!AbstractC5444k.m9021a(d8, c7893j8.f32563F)) {
                        linkedHashSet4.clear();
                        c7893j8.f32563F = new Double(d8);
                    }
                    C7636F0 c7636f04 = c7893j8.f32598h0;
                    if (c7636f04 != null) {
                        c7636f04.mo13203c(null);
                    }
                    c7893j8.f32598h0 = null;
                    c7893j8.f32600i0 = null;
                    String str13 = c7893j8.f32611o;
                    SourceVariant sourceVariant3 = c7893j8.f32599i;
                    C3057n0 c3057n0 = C3057n0.f11008a;
                    int i18 = c7893j8.f32595g;
                    String m13486N = m13486N(d8);
                    String api = c7893j8.f32597h.getApi();
                    linkedHashSet = linkedHashSet4;
                    String route = sourceVariant3.getRoute();
                    linkedHashSet2 = linkedHashSet5;
                    String m2306R0 = AbstractC1147p.m2306R0(c7893j8.f32572O, null, null, null, 0, null, new C8077d6(8), 31);
                    StringBuilder sb = new StringBuilder("Watch resolve start id=");
                    sb.append(i18);
                    sb.append(" episode=");
                    sb.append(m13486N);
                    sb.append(" preferred=");
                    AbstractC0203L.m525z(sb, str13, " category=", api, " variant=");
                    sb.append(route);
                    sb.append(" excluded=");
                    sb.append(m2306R0);
                    c3057n0.m5415e(sb.toString());
                    c7893j8.f32561D = d8;
                    Object value = c9528m06.getValue();
                    C3531v c3531v = value instanceof C3531v ? (C3531v) value : null;
                    C7851F6 c7851f66 = c3531v != null ? (C7851F6) c3531v.f12820a : null;
                    int i19 = (c7893j8.f32565H || (c7851f66 != null && c7851f66.f32281s && AbstractC5444k.m9022b((c7851f66 == null || (list = c7851f66.f32263a) == null || (episodeItem = (EpisodeItem) AbstractC1147p.m2302N0(c7851f66.f32264b, list)) == null) ? null : new Double(episodeItem.getNumber()), d8))) ? 1 : 0;
                    c7893j8.f32565H = false;
                    if (c7851f66 != null) {
                        C7851F6 c7851f67 = c7851f66;
                        c7851f6 = c7851f67;
                        obj = new C3531v(C7851F6.m13456b(c7851f67, null, 0, null, null, null, null, null, 0L, null, 0, null, true, false, false, null, null, 197132287));
                    } else {
                        c7851f6 = c7851f66;
                        obj = C3530u.f12819a;
                    }
                    c9528m06.m15773k(null, obj);
                    boolean z11 = c7893j8.f32606l0;
                    EpisodesResult episodesResult = c7893j8.f32610n0;
                    c8279x82.f35697q = str13;
                    c8279x82.f35698r = sourceVariant3;
                    c8279x82.f35699s = c7851f6;
                    c8279x82.f35696p = d8;
                    c8279x82.f35701u = i19;
                    c8279x82.f35702v = z11;
                    c8279x82.f35705y = 1;
                    c9528m0 = c9528m06;
                    str = " episode=";
                    c9528m02 = c9528m05;
                    m13522Y = c7893j8.m13522Y(d8, str13, sourceVariant3, episodesResult, 5, c8279x82);
                    enumC2975a = enumC2975a5;
                    if (m13522Y == enumC2975a) {
                        return enumC2975a;
                    }
                    C7851F6 c7851f68 = c7851f6;
                    sourceVariant = sourceVariant3;
                    c7851f62 = c7851f68;
                    str2 = str13;
                    i9 = i19;
                    z8 = z11;
                    d9 = d8;
                } else if (i8 == 1) {
                    boolean z12 = c8279x82.f35702v;
                    int i20 = c8279x82.f35701u;
                    d9 = c8279x82.f35696p;
                    c7851f62 = c8279x82.f35699s;
                    sourceVariant = c8279x82.f35698r;
                    String str14 = c8279x82.f35697q;
                    AbstractC4759u.m7881Y(obj4);
                    linkedHashSet = linkedHashSet4;
                    linkedHashSet2 = linkedHashSet5;
                    str = " episode=";
                    c9528m0 = c9528m06;
                    str2 = str14;
                    m13522Y = obj4;
                    i9 = i20;
                    z8 = z12;
                    enumC2975a = enumC2975a5;
                    c9528m02 = c9528m05;
                } else if (i8 == 2) {
                    i12 = c8279x82.f35701u;
                    d9 = c8279x82.f35696p;
                    Set set2 = c8279x82.f35700t;
                    c7851f62 = c8279x82.f35699s;
                    sourceVariant = c8279x82.f35698r;
                    String str15 = c8279x82.f35697q;
                    AbstractC4759u.m7881Y(obj4);
                    c9528m03 = c9528m06;
                    str2 = str15;
                    linkedHashSet = linkedHashSet4;
                    linkedHashSet2 = linkedHashSet5;
                    m2336v1 = set2;
                    str = " episode=";
                    enumC2975a4 = enumC2975a5;
                    c9528m02 = c9528m05;
                    str3 = " variant=";
                    enumC2975a3 = enumC2975a4;
                    double d16 = d9;
                    i11 = i12;
                    d11 = d16;
                    str5 = str2;
                    c7851f63 = c7851f62;
                    SourceVariant sourceVariant4 = sourceVariant;
                    EpisodesResult episodesResult2 = c7893j8.f32610n0;
                    c8279x82.f35697q = str5;
                    c8279x82.f35698r = sourceVariant4;
                    c8279x82.f35699s = c7851f63;
                    c8279x82.f35700t = m2336v1;
                    c8279x82.f35696p = d11;
                    c8279x82.f35701u = i11;
                    c8279x82.f35705y = 3;
                    enumC2975a2 = enumC2975a3;
                    m13522Y2 = c7893j8.m13522Y(d11, str5, sourceVariant4, episodesResult2, Integer.MAX_VALUE, c8279x82);
                    if (m13522Y2 == enumC2975a2) {
                        return enumC2975a2;
                    }
                    sourceVariant = sourceVariant4;
                    c7851f62 = c7851f63;
                    Set set3 = m2336v1;
                    str6 = str5;
                    obj4 = m13522Y2;
                    double d17 = d11;
                    i13 = i11;
                    d12 = d17;
                    set = set3;
                    C12133G c12133g = (C12133G) obj4;
                    AbstractC1154w.m2361v0(set, c12133g.f51188b);
                    c12130f = c12133g.f51187a;
                    str4 = str6;
                    m2336v1 = set;
                    double d18 = d12;
                    i10 = i13;
                    d10 = d18;
                    C7851F6 c7851f69 = c7851f62;
                    sourceVariant2 = sourceVariant;
                    while (r6.hasNext()) {
                    }
                    linkedHashSet3 = linkedHashSet2;
                    if (c12130f == null) {
                    }
                    str7 = str;
                    str8 = str4;
                    d13 = d10;
                    i14 = i10;
                    c12130f2 = c12130f;
                    c7851f64 = c7851f69;
                    LinkedHashMap linkedHashMap2 = c7893j8.f32578U;
                    C0900B c0900b2 = C0900B.f3255a;
                    if (c12130f2 != null) {
                    }
                } else if (i8 == 3) {
                    i13 = c8279x82.f35701u;
                    d12 = c8279x82.f35696p;
                    set = c8279x82.f35700t;
                    c7851f62 = c8279x82.f35699s;
                    sourceVariant = c8279x82.f35698r;
                    str6 = c8279x82.f35697q;
                    AbstractC4759u.m7881Y(obj4);
                    c9528m02 = c9528m05;
                    str3 = " variant=";
                    enumC2975a2 = enumC2975a5;
                    c9528m03 = c9528m06;
                    linkedHashSet = linkedHashSet4;
                    linkedHashSet2 = linkedHashSet5;
                    str = " episode=";
                    C12133G c12133g2 = (C12133G) obj4;
                    AbstractC1154w.m2361v0(set, c12133g2.f51188b);
                    c12130f = c12133g2.f51187a;
                    str4 = str6;
                    m2336v1 = set;
                    double d182 = d12;
                    i10 = i13;
                    d10 = d182;
                    C7851F6 c7851f692 = c7851f62;
                    sourceVariant2 = sourceVariant;
                    for (C12120B1 c12120b1 : m2336v1) {
                        linkedHashSet2.add(new C7997V1(d10, c12120b1.f51141a, c12120b1.f51142b));
                    }
                    linkedHashSet3 = linkedHashSet2;
                    if (c12130f == null) {
                        LinkedHashSet linkedHashSet6 = c7893j8.f32574Q;
                        if (!linkedHashSet6.isEmpty()) {
                            str7 = str;
                            AbstractC0165m.m381D("Watch restoring deferred embeds episode=", m13486N(d10), " sources=", AbstractC1147p.m2306R0(linkedHashSet6, null, null, null, 0, null, new C8077d6(9), 31), C3057n0.f11008a);
                            linkedHashSet6.clear();
                            EpisodesResult episodesResult3 = c7893j8.f32610n0;
                            c8279x82.f35697q = str4;
                            c8279x82.f35698r = sourceVariant2;
                            c8279x82.f35699s = c7851f692;
                            c8279x82.f35700t = null;
                            c8279x82.f35696p = d10;
                            c8279x82.f35701u = i10;
                            c8279x82.f35705y = 4;
                            Object m13522Y3 = c7893j8.m13522Y(d10, str4, sourceVariant2, episodesResult3, Integer.MAX_VALUE, c8279x82);
                            if (m13522Y3 == enumC2975a2) {
                                return enumC2975a2;
                            }
                            str8 = str4;
                            obj4 = m13522Y3;
                            double d19 = d10;
                            i14 = i10;
                            c7851f65 = c7851f692;
                            d14 = d19;
                            C12133G c12133g3 = (C12133G) obj4;
                            while (r5.hasNext()) {
                            }
                            c7851f64 = c7851f65;
                            d13 = d14;
                            c12130f2 = c12133g3.f51187a;
                            LinkedHashMap linkedHashMap22 = c7893j8.f32578U;
                            C0900B c0900b22 = C0900B.f3255a;
                            if (c12130f2 != null) {
                            }
                        }
                    }
                    str7 = str;
                    str8 = str4;
                    d13 = d10;
                    i14 = i10;
                    c12130f2 = c12130f;
                    c7851f64 = c7851f692;
                    LinkedHashMap linkedHashMap222 = c7893j8.f32578U;
                    C0900B c0900b222 = C0900B.f3255a;
                    if (c12130f2 != null) {
                    }
                } else {
                    if (i8 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i14 = c8279x82.f35701u;
                    d14 = c8279x82.f35696p;
                    c7851f65 = c8279x82.f35699s;
                    sourceVariant2 = c8279x82.f35698r;
                    str8 = c8279x82.f35697q;
                    AbstractC4759u.m7881Y(obj4);
                    c9528m02 = c9528m05;
                    str7 = " episode=";
                    c9528m03 = c9528m06;
                    str3 = " variant=";
                    linkedHashSet = linkedHashSet4;
                    linkedHashSet3 = linkedHashSet5;
                    C12133G c12133g32 = (C12133G) obj4;
                    for (C12120B1 c12120b12 : c12133g32.f51188b) {
                        linkedHashSet3.add(new C7997V1(d14, c12120b12.f51141a, c12120b12.f51142b));
                    }
                    c7851f64 = c7851f65;
                    d13 = d14;
                    c12130f2 = c12133g32.f51187a;
                    LinkedHashMap linkedHashMap2222 = c7893j8.f32578U;
                    C0900B c0900b2222 = C0900B.f3255a;
                    if (c12130f2 != null) {
                        c9528m02.m15772i(null);
                        C3172c m6791P = AbstractC3656a.m6791P(c7893j8.f32601j ? EnumC3170a.f11372H : EnumC3170a.f11366E, new Object[0], null, null, AbstractC1125G.m2226e0(new C0911j("anilistId", new Integer(c7893j8.f32595g)), new C0911j("episode", m13486N(d13)), new C0911j("requestedProvider", str8)), 6);
                        if (c7851f64 != null) {
                            C7851F6 c7851f610 = !c7893j8.f32601j ? c7851f64 : null;
                            if (c7851f610 != null) {
                                c3529t = new C3531v(C7851F6.m13456b(c7851f610, null, 0, c7893j8.m13524a0(d13), null, null, null, null, 0L, null, 0, null, false, false, false, AbstractC1125G.m2233l0(linkedHashMap2222), m6791P.m5556e(null), 163577823));
                                c9528m03.getClass();
                                c9528m03.m15773k(null, c3529t);
                                return c0900b2222;
                            }
                        }
                        c3529t = new C3529t(m6791P);
                        c9528m03.getClass();
                        c9528m03.m15773k(null, c3529t);
                        return c0900b2222;
                    }
                    C9528m0 c9528m07 = c9528m03;
                    String str16 = c12130f2.f51170b;
                    int i21 = i14;
                    SourceVariant sourceVariant5 = c12130f2.f51171c;
                    linkedHashSet3.remove(new C7997V1(d13, str16, sourceVariant5));
                    c7893j8.f32576S.add(new C7997V1(d13, str16, sourceVariant5));
                    if (str16.equals(str8) || AbstractC5444k.m9023c(str8, "auto")) {
                        linkedHashMap = linkedHashMap2222;
                        c0900b = c0900b2222;
                        c9528m04 = c9528m07;
                        if (str16.equals(str8) && sourceVariant2.isExactSubtitleVariant() && sourceVariant5 != sourceVariant2) {
                            C12263z1 c12263z1 = C12263z1.f51811a;
                            str10 = C12263z1.m19477e(str8) + " " + sourceVariant2.getLabel() + " is unavailable. Playing " + sourceVariant5.getLabel() + " from the same server instead.";
                        } else {
                            str9 = null;
                            if (str9 == null) {
                                C3057n0 c3057n02 = C3057n0.f11008a;
                                String route2 = sourceVariant2.getRoute();
                                String route3 = sourceVariant5.getRoute();
                                String m13486N2 = m13486N(d13);
                                obj2 = "episode";
                                obj3 = "anilistId";
                                StringBuilder m519t = AbstractC0203L.m519t("Watch source fallback requested=", str8, ":", route2, " actual=");
                                str11 = str7;
                                AbstractC0203L.m525z(m519t, str16, ":", route3, str11);
                                AbstractC10303E.m16442F(m519t, m13486N2, c3057n02);
                            } else {
                                obj2 = "episode";
                                obj3 = "anilistId";
                                str11 = str7;
                            }
                            sourcesResult = c12130f2.f51169a;
                            skip = sourcesResult.getSkip();
                            if (skip == null && PipeModelsKt.hasUsableWindow(skip)) {
                                sourcesResult2 = sourcesResult;
                            } else {
                                sourcesResult2 = sourcesResult;
                                sourcesResult = SourcesResult.copy$default(sourcesResult2, null, null, null, null, 0L, 27, null);
                            }
                            EnumC7890J5 enumC7890J5 = sourcesResult.getSkip() == null ? EnumC7890J5.f32539n : d13 % 1.0d == 0.0d ? EnumC7890J5.f32540o : EnumC7890J5.f32543r;
                            it = c7893j8.f32613p.iterator();
                            i15 = 0;
                            while (true) {
                                if (it.hasNext()) {
                                    i16 = -1;
                                    break;
                                }
                                if (((EpisodeItem) it.next()).getNumber() == d13) {
                                    i16 = i15;
                                    break;
                                }
                                i15++;
                            }
                            int i22 = i16 >= 0 ? 0 : i16;
                            c0911j = c7893j8.f32566I;
                            if (c0911j != null) {
                                if (((Number) c0911j.f3268m).doubleValue() != d13) {
                                    c0911j = null;
                                }
                                if (c0911j != null) {
                                    j8 = ((Number) c0911j.f3269n).longValue();
                                    m13533e = AbstractC7913L8.m13533e(str16, sourcesResult, linkedHashSet, c7893j8.f32564G);
                                    c7893j8.f32597h = sourceVariant5.getCategory();
                                    c7893j8.f32599i = sourceVariant5;
                                    c7893j8.m13519V(sourceVariant5, sourcesResult, str16);
                                    C3057n0 c3057n03 = C3057n0.f11008a;
                                    String route4 = sourceVariant5.getRoute();
                                    String m13486N3 = m13486N(d13);
                                    int size = sourcesResult2.getHlsStreams().size();
                                    SourcesResult sourcesResult3 = sourcesResult;
                                    int size2 = sourcesResult2.getStreams().size();
                                    C12130F c12130f4 = c12130f2;
                                    int size3 = sourcesResult2.getEmbedStreams().size();
                                    double d20 = d13;
                                    int size4 = sourcesResult2.getSubtitles().size();
                                    if (m13533e != null || (r3 = m13485L(m13533e)) == null) {
                                        String str17 = "none";
                                    }
                                    C9528m0 c9528m08 = c9528m02;
                                    String lowerCase = enumC7890J5.name().toLowerCase(Locale.ROOT);
                                    AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
                                    String m13529a = AbstractC7913L8.m13529a(sourcesResult3.getSkip());
                                    StringBuilder m519t2 = AbstractC0203L.m519t("Watch resolve success provider=", str16, str3, route4, str11);
                                    m519t2.append(m13486N3);
                                    m519t2.append(" index=");
                                    m519t2.append(i22);
                                    m519t2.append(" hls=");
                                    AbstractC5147m.m8424C(m519t2, size, " total=", size2, " embed=");
                                    AbstractC5147m.m8424C(m519t2, size3, " subtitles=", size4, " chosen=");
                                    m519t2.append(str17);
                                    m519t2.append(" resumeMs=");
                                    m519t2.append(j8);
                                    m519t2.append(" skip=");
                                    m519t2.append(lowerCase);
                                    m519t2.append(" ");
                                    m519t2.append(m13529a);
                                    c3057n03.m5415e(m519t2.toString());
                                    AbstractC0165m.m381D("Watch source inventory provider=", str16, " ", AbstractC1147p.m2306R0(sourcesResult2.getStreams(), ",", null, null, 16, "...", new C8003V7(c7893j8, 0), 6), c3057n03);
                                    c9528m08.m15772i(null);
                                    if (c7893j8.f32613p.isEmpty()) {
                                        C3529t c3529t2 = new C3529t(AbstractC3656a.m6791P(EnumC3170a.f11364D, new Object[0], null, null, AbstractC1125G.m2226e0(new C0911j(obj3, new Integer(c7893j8.f32595g)), new C0911j(obj2, m13486N(d20)), new C0911j("provider", str16), new C0911j("stage", "resolved")), 6));
                                        c9528m04.getClass();
                                        c9528m04.m15773k(null, c3529t2);
                                        return c0900b;
                                    }
                                    C9528m0 c9528m09 = c9528m04;
                                    List list2 = c7893j8.f32613p;
                                    Category category2 = c7893j8.f32597h;
                                    SourceVariant sourceVariant6 = c7893j8.f32599i;
                                    ArrayList m13524a0 = c7893j8.m13524a0(d20);
                                    Map m2233l0 = AbstractC1125G.m2233l0(linkedHashMap);
                                    int i23 = c7893j8.f32595g;
                                    String str18 = c7893j8.f32617r;
                                    String str19 = c7893j8.f32619s;
                                    String str20 = c7893j8.f32621t;
                                    String str21 = c7893j8.f32623u;
                                    Integer num = c7893j8.f32625v;
                                    Integer num2 = c7893j8.f32626w;
                                    String str22 = c7893j8.f32627x;
                                    C8243u2 c8243u2 = c7893j8.f32567J;
                                    String str23 = c7893j8.f32609n;
                                    if (c7893j8.f32606l0 || (c7636f03 = c7893j8.f32583Z) == null) {
                                        category = category2;
                                    } else {
                                        category = category2;
                                        if (c7636f03.mo13202b()) {
                                            z10 = true;
                                            C3531v c3531v2 = new C3531v(new C7851F6(list2, i22, c12130f4.f51170b, category, sourceVariant6, m13524a0, i23, sourcesResult3, m13533e, enumC7890J5, EnumC7880I5.f32460o, str18, str19, str20, num, num2, str22, j8, i21 == 0, c8243u2, 0, str23, false, z10, c7893j8.f32592e0, m2233l0, str9, str21));
                                            c9528m09.getClass();
                                            c9528m09.m15773k(null, c3531v2);
                                            if (((Boolean) ((C9528m0) C2880c2.f10252h.f40064m).getValue()).booleanValue() && !c7893j8.f32601j && i21 == 0) {
                                                c7893j8.f32612o0 = new C0911j(new Double(d20), str16);
                                            } else {
                                                c7893j8.m13520W(d20, str16);
                                            }
                                            c7893j8.m13515Q(d20, false);
                                            c7636f0 = c7893j8.f32604k0;
                                            if (c7636f0 != null) {
                                                c7636f0.mo13203c(null);
                                            }
                                            if (m13533e != null && !m13533e.isEmbed()) {
                                                str12 = c12130f4.f51170b;
                                                if (AbstractC5444k.m9023c(str12, "xfdm") && sourcesResult3.getSubtitles().isEmpty()) {
                                                    c12130f3 = c12130f4;
                                                    d15 = d20;
                                                    c7893j82 = c7893j8;
                                                    cancellationException = null;
                                                    c7893j82.f32604k0 = AbstractC7635F.m13243x(AbstractC6195S.m10581j(c7893j8), null, null, new C8079d8(c7893j8, d15, str12, c12130f4.f51171c, null), 3);
                                                    c7636f02 = c7893j82.f32602j0;
                                                    if (c7636f02 != null) {
                                                        c7636f02.mo13203c(cancellationException);
                                                    }
                                                    if (m13533e != null && !m13533e.isEmbed() && !C8160m.m13773b(sourcesResult3.getSubtitles()).isEmpty()) {
                                                        c7893j8.f32602j0 = AbstractC7635F.m13243x(AbstractC6195S.m10581j(c7893j82), null, null, new C8139j8(sourcesResult3, m13533e, c7893j8, d15, c12130f3.f51170b, c12130f3.f51171c, null), 3);
                                                    }
                                                    return c0900b;
                                                }
                                            }
                                            c7893j82 = c7893j8;
                                            cancellationException = null;
                                            c12130f3 = c12130f4;
                                            d15 = d20;
                                            c7636f02 = c7893j82.f32602j0;
                                            if (c7636f02 != null) {
                                            }
                                            if (m13533e != null) {
                                                c7893j8.f32602j0 = AbstractC7635F.m13243x(AbstractC6195S.m10581j(c7893j82), null, null, new C8139j8(sourcesResult3, m13533e, c7893j8, d15, c12130f3.f51170b, c12130f3.f51171c, null), 3);
                                            }
                                            return c0900b;
                                        }
                                    }
                                    z10 = false;
                                    C3531v c3531v22 = new C3531v(new C7851F6(list2, i22, c12130f4.f51170b, category, sourceVariant6, m13524a0, i23, sourcesResult3, m13533e, enumC7890J5, EnumC7880I5.f32460o, str18, str19, str20, num, num2, str22, j8, i21 == 0, c8243u2, 0, str23, false, z10, c7893j8.f32592e0, m2233l0, str9, str21));
                                    c9528m09.getClass();
                                    c9528m09.m15773k(null, c3531v22);
                                    if (((Boolean) ((C9528m0) C2880c2.f10252h.f40064m).getValue()).booleanValue()) {
                                    }
                                    c7893j8.m13520W(d20, str16);
                                    c7893j8.m13515Q(d20, false);
                                    c7636f0 = c7893j8.f32604k0;
                                    if (c7636f0 != null) {
                                    }
                                    if (m13533e != null) {
                                        str12 = c12130f4.f51170b;
                                        if (AbstractC5444k.m9023c(str12, "xfdm")) {
                                            c12130f3 = c12130f4;
                                            d15 = d20;
                                            c7893j82 = c7893j8;
                                            cancellationException = null;
                                            c7893j82.f32604k0 = AbstractC7635F.m13243x(AbstractC6195S.m10581j(c7893j8), null, null, new C8079d8(c7893j8, d15, str12, c12130f4.f51171c, null), 3);
                                            c7636f02 = c7893j82.f32602j0;
                                            if (c7636f02 != null) {
                                            }
                                            if (m13533e != null) {
                                            }
                                            return c0900b;
                                        }
                                    }
                                    c7893j82 = c7893j8;
                                    cancellationException = null;
                                    c12130f3 = c12130f4;
                                    d15 = d20;
                                    c7636f02 = c7893j82.f32602j0;
                                    if (c7636f02 != null) {
                                    }
                                    if (m13533e != null) {
                                    }
                                    return c0900b;
                                }
                            }
                            C0812O c0812o = C0812O.f2913a;
                            C0799B m1853i = C0812O.m1853i(c7893j8.f32595g);
                            j8 = (m1853i != null || (m1844j = AbstractC0802E.m1844j(m1853i, d13)) == null) ? 0L : m1844j.f3054a;
                            m13533e = AbstractC7913L8.m13533e(str16, sourcesResult, linkedHashSet, c7893j8.f32564G);
                            c7893j8.f32597h = sourceVariant5.getCategory();
                            c7893j8.f32599i = sourceVariant5;
                            c7893j8.m13519V(sourceVariant5, sourcesResult, str16);
                            C3057n0 c3057n032 = C3057n0.f11008a;
                            String route42 = sourceVariant5.getRoute();
                            String m13486N32 = m13486N(d13);
                            int size5 = sourcesResult2.getHlsStreams().size();
                            SourcesResult sourcesResult32 = sourcesResult;
                            int size22 = sourcesResult2.getStreams().size();
                            C12130F c12130f42 = c12130f2;
                            int size32 = sourcesResult2.getEmbedStreams().size();
                            double d202 = d13;
                            int size42 = sourcesResult2.getSubtitles().size();
                            if (m13533e != null) {
                            }
                            String str172 = "none";
                            C9528m0 c9528m082 = c9528m02;
                            String lowerCase2 = enumC7890J5.name().toLowerCase(Locale.ROOT);
                            AbstractC5444k.m9027g(lowerCase2, "toLowerCase(...)");
                            String m13529a2 = AbstractC7913L8.m13529a(sourcesResult32.getSkip());
                            StringBuilder m519t22 = AbstractC0203L.m519t("Watch resolve success provider=", str16, str3, route42, str11);
                            m519t22.append(m13486N32);
                            m519t22.append(" index=");
                            m519t22.append(i22);
                            m519t22.append(" hls=");
                            AbstractC5147m.m8424C(m519t22, size5, " total=", size22, " embed=");
                            AbstractC5147m.m8424C(m519t22, size32, " subtitles=", size42, " chosen=");
                            m519t22.append(str172);
                            m519t22.append(" resumeMs=");
                            m519t22.append(j8);
                            m519t22.append(" skip=");
                            m519t22.append(lowerCase2);
                            m519t22.append(" ");
                            m519t22.append(m13529a2);
                            c3057n032.m5415e(m519t22.toString());
                            AbstractC0165m.m381D("Watch source inventory provider=", str16, " ", AbstractC1147p.m2306R0(sourcesResult2.getStreams(), ",", null, null, 16, "...", new C8003V7(c7893j8, 0), 6), c3057n032);
                            c9528m082.m15772i(null);
                            if (c7893j8.f32613p.isEmpty()) {
                            }
                        }
                    } else {
                        C12263z1 c12263z12 = C12263z1.f51811a;
                        linkedHashMap = linkedHashMap2222;
                        c0900b = c0900b2222;
                        c9528m04 = c9528m07;
                        str10 = C12263z1.m19477e(str8) + " is unavailable for this episode. Playing " + C12263z1.m19477e(str16) + " " + sourceVariant5.getLabel() + " instead.";
                    }
                    str9 = str10;
                    if (str9 == null) {
                    }
                    sourcesResult = c12130f2.f51169a;
                    skip = sourcesResult.getSkip();
                    if (skip == null) {
                    }
                    sourcesResult2 = sourcesResult;
                    sourcesResult = SourcesResult.copy$default(sourcesResult2, null, null, null, null, 0L, 27, null);
                    EnumC7890J5 enumC7890J52 = sourcesResult.getSkip() == null ? EnumC7890J5.f32539n : d13 % 1.0d == 0.0d ? EnumC7890J5.f32540o : EnumC7890J5.f32543r;
                    it = c7893j8.f32613p.iterator();
                    i15 = 0;
                    while (true) {
                        if (it.hasNext()) {
                        }
                        i15++;
                    }
                    if (i16 >= 0) {
                    }
                    c0911j = c7893j8.f32566I;
                    if (c0911j != null) {
                    }
                    C0812O c0812o2 = C0812O.f2913a;
                    C0799B m1853i2 = C0812O.m1853i(c7893j8.f32595g);
                    if (m1853i2 != null) {
                    }
                    m13533e = AbstractC7913L8.m13533e(str16, sourcesResult, linkedHashSet, c7893j8.f32564G);
                    c7893j8.f32597h = sourceVariant5.getCategory();
                    c7893j8.f32599i = sourceVariant5;
                    c7893j8.m13519V(sourceVariant5, sourcesResult, str16);
                    C3057n0 c3057n0322 = C3057n0.f11008a;
                    String route422 = sourceVariant5.getRoute();
                    String m13486N322 = m13486N(d13);
                    int size52 = sourcesResult2.getHlsStreams().size();
                    SourcesResult sourcesResult322 = sourcesResult;
                    int size222 = sourcesResult2.getStreams().size();
                    C12130F c12130f422 = c12130f2;
                    int size322 = sourcesResult2.getEmbedStreams().size();
                    double d2022 = d13;
                    int size422 = sourcesResult2.getSubtitles().size();
                    if (m13533e != null) {
                    }
                    String str1722 = "none";
                    C9528m0 c9528m0822 = c9528m02;
                    String lowerCase22 = enumC7890J52.name().toLowerCase(Locale.ROOT);
                    AbstractC5444k.m9027g(lowerCase22, "toLowerCase(...)");
                    String m13529a22 = AbstractC7913L8.m13529a(sourcesResult322.getSkip());
                    StringBuilder m519t222 = AbstractC0203L.m519t("Watch resolve success provider=", str16, str3, route422, str11);
                    m519t222.append(m13486N322);
                    m519t222.append(" index=");
                    m519t222.append(i22);
                    m519t222.append(" hls=");
                    AbstractC5147m.m8424C(m519t222, size52, " total=", size222, " embed=");
                    AbstractC5147m.m8424C(m519t222, size322, " subtitles=", size422, " chosen=");
                    m519t222.append(str1722);
                    m519t222.append(" resumeMs=");
                    m519t222.append(j8);
                    m519t222.append(" skip=");
                    m519t222.append(lowerCase22);
                    m519t222.append(" ");
                    m519t222.append(m13529a22);
                    c3057n0322.m5415e(m519t222.toString());
                    AbstractC0165m.m381D("Watch source inventory provider=", str16, " ", AbstractC1147p.m2306R0(sourcesResult2.getStreams(), ",", null, null, 16, "...", new C8003V7(c7893j8, 0), 6), c3057n0322);
                    c9528m0822.m15772i(null);
                    if (c7893j8.f32613p.isEmpty()) {
                    }
                }
                C12133G c12133g4 = (C12133G) m13522Y;
                m2336v1 = AbstractC1147p.m2336v1(c12133g4.f51188b);
                c12130f = c12133g4.f51187a;
                z9 = c12130f == null;
                Set set4 = AbstractC7913L8.f32795a;
                if (!z9 || z8) {
                    str3 = " variant=";
                    c9528m03 = c9528m0;
                    enumC2975a2 = enumC2975a;
                    d10 = d9;
                    i10 = i9;
                    str4 = str2;
                    C7851F6 c7851f6922 = c7851f62;
                    sourceVariant2 = sourceVariant;
                    while (r6.hasNext()) {
                    }
                    linkedHashSet3 = linkedHashSet2;
                    if (c12130f == null) {
                    }
                    str7 = str;
                    str8 = str4;
                    d13 = d10;
                    i14 = i10;
                    c12130f2 = c12130f;
                    c7851f64 = c7851f6922;
                    LinkedHashMap linkedHashMap22222 = c7893j8.f32578U;
                    C0900B c0900b22222 = C0900B.f3255a;
                    if (c12130f2 != null) {
                    }
                } else {
                    str3 = " variant=";
                    c9528m03 = c9528m0;
                    enumC2975a3 = enumC2975a;
                    C3057n0.f11008a.m5415e("Watch resolve retry pending full catalog id=" + c7893j8.f32595g + str + m13486N(d9));
                    c9528m02.getClass();
                    c9528m02.m15773k(null, "Still looking — checking the remaining servers…");
                    C7636F0 c7636f05 = c7893j8.f32583Z;
                    if (c7636f05 != null) {
                        c8279x82.f35697q = str2;
                        c8279x82.f35698r = sourceVariant;
                        c8279x82.f35699s = c7851f62;
                        c8279x82.f35700t = m2336v1;
                        c8279x82.f35696p = d9;
                        c8279x82.f35701u = i9;
                        c8279x82.f35705y = 2;
                        enumC2975a4 = enumC2975a3;
                        if (c7636f05.mo13201F(c8279x82) == enumC2975a4) {
                            return enumC2975a4;
                        }
                        i12 = i9;
                        enumC2975a3 = enumC2975a4;
                        double d162 = d9;
                        i11 = i12;
                        d11 = d162;
                        str5 = str2;
                        c7851f63 = c7851f62;
                        SourceVariant sourceVariant42 = sourceVariant;
                        EpisodesResult episodesResult22 = c7893j8.f32610n0;
                        c8279x82.f35697q = str5;
                        c8279x82.f35698r = sourceVariant42;
                        c8279x82.f35699s = c7851f63;
                        c8279x82.f35700t = m2336v1;
                        c8279x82.f35696p = d11;
                        c8279x82.f35701u = i11;
                        c8279x82.f35705y = 3;
                        enumC2975a2 = enumC2975a3;
                        m13522Y2 = c7893j8.m13522Y(d11, str5, sourceVariant42, episodesResult22, Integer.MAX_VALUE, c8279x82);
                        if (m13522Y2 == enumC2975a2) {
                        }
                    } else {
                        d11 = d9;
                        i11 = i9;
                        c7851f63 = c7851f62;
                        str5 = str2;
                        SourceVariant sourceVariant422 = sourceVariant;
                        EpisodesResult episodesResult222 = c7893j8.f32610n0;
                        c8279x82.f35697q = str5;
                        c8279x82.f35698r = sourceVariant422;
                        c8279x82.f35699s = c7851f63;
                        c8279x82.f35700t = m2336v1;
                        c8279x82.f35696p = d11;
                        c8279x82.f35701u = i11;
                        c8279x82.f35705y = 3;
                        enumC2975a2 = enumC2975a3;
                        m13522Y2 = c7893j8.m13522Y(d11, str5, sourceVariant422, episodesResult222, Integer.MAX_VALUE, c8279x82);
                        if (m13522Y2 == enumC2975a2) {
                        }
                    }
                }
            }
        }
        c8279x8 = new C8279x8(c7893j8, abstractC3097c);
        C8279x8 c8279x822 = c8279x8;
        Object obj42 = c8279x822.f35703w;
        EnumC2975a enumC2975a52 = EnumC2975a.f10724m;
        i8 = c8279x822.f35705y;
        LinkedHashSet linkedHashSet42 = c7893j8.f32562E;
        LinkedHashSet linkedHashSet52 = c7893j8.f32575R;
        C9528m0 c9528m052 = c7893j8.f32591e;
        C9528m0 c9528m062 = c7893j8.f32587c;
        if (i8 != 0) {
        }
        C12133G c12133g42 = (C12133G) m13522Y;
        m2336v1 = AbstractC1147p.m2336v1(c12133g42.f51188b);
        c12130f = c12133g42.f51187a;
        if (c12130f == null) {
        }
        Set set42 = AbstractC7913L8.f32795a;
        if (z9) {
        }
        str3 = " variant=";
        c9528m03 = c9528m0;
        enumC2975a2 = enumC2975a;
        d10 = d9;
        i10 = i9;
        str4 = str2;
        C7851F6 c7851f69222 = c7851f62;
        sourceVariant2 = sourceVariant;
        while (r6.hasNext()) {
        }
        linkedHashSet3 = linkedHashSet2;
        if (c12130f == null) {
        }
        str7 = str;
        str8 = str4;
        d13 = d10;
        i14 = i10;
        c12130f2 = c12130f;
        c7851f64 = c7851f69222;
        LinkedHashMap linkedHashMap222222 = c7893j8.f32578U;
        C0900B c0900b222222 = C0900B.f3255a;
        if (c12130f2 != null) {
        }
    }

    /* renamed from: t */
    public static final void m13503t(C7893J8 c7893j8, int i8, String str) {
        if (i8 != c7893j8.f32595g || c7893j8.f32590d0) {
            return;
        }
        C7636F0 c7636f0 = c7893j8.f32588c0;
        if (c7636f0 == null || !c7636f0.mo13202b()) {
            if (AbstractC10102f.f43275g && Build.VERSION.SDK_INT < 26) {
                C3057n0.f11008a.m5415e("Watch miruro recovery deferred id=" + i8 + " reason=" + str + " cause=renderer-crash-fatal");
                return;
            }
            c7893j8.f32590d0 = true;
            c7893j8.m13523Z(true);
            C3057n0.f11008a.m5415e("Watch miruro recovery scheduled id=" + i8 + " delayMs=15000 reason=" + str);
            c7893j8.f32588c0 = AbstractC7635F.m13243x(AbstractC6195S.m10581j(c7893j8), null, null, new C7803A8(i8, null, c7893j8), 3);
        }
    }

    /* renamed from: J */
    public final void m13510J(int i8, EpisodesResult episodesResult, String str, boolean z8) {
        C7851F6 c7851f6;
        if (i8 != this.f32595g || episodesResult.isEmpty()) {
            return;
        }
        Set m2337w1 = AbstractC1147p.m2337w1(episodesResult.getProviderNames());
        AbstractC1154w.m2365z0(this.f32575R, new C3283I0(1, m2337w1));
        EpisodesResult episodesResult2 = this.f32610n0;
        this.f32585b.getClass();
        EpisodesResult m19385E = C12221l1.m19385E(episodesResult, episodesResult2);
        this.f32610n0 = m19385E;
        this.f32613p = AbstractC7913L8.m13542n(this.f32613p, m13518T(m19385E, Double.valueOf(this.f32561D)));
        AbstractC10303E.m16442F(AbstractC5147m.m8450u("Watch catalog ", i8, str, " merge applied id=", " providers="), AbstractC1147p.m2306R0(AbstractC1147p.m2323i1(m2337w1), null, null, null, 0, null, null, 63), C3057n0.f11008a);
        C9528m0 c9528m0 = this.f32587c;
        Object value = c9528m0.getValue();
        C3531v c3531v = value instanceof C3531v ? (C3531v) value : null;
        if (c3531v == null || (c7851f6 = (C7851F6) c3531v.f12820a) == null) {
            return;
        }
        double number = c7851f6.m13462g().getNumber();
        Iterator it = this.f32613p.iterator();
        int i9 = 0;
        while (true) {
            if (!it.hasNext()) {
                i9 = -1;
                break;
            } else if (((EpisodeItem) it.next()).getNumber() == number) {
                break;
            } else {
                i9++;
            }
        }
        if (i9 < 0) {
            i9 = 0;
        }
        C3531v c3531v2 = new C3531v(C7851F6.m13456b(c7851f6, this.f32613p, i9, m13524a0(number), null, null, null, null, 0L, null, 0, null, false, false, z8 ? false : c7851f6.f32287y, AbstractC1125G.m2233l0(this.f32578U), null, 218103772));
        c9528m0.getClass();
        c9528m0.m15773k(null, c3531v2);
        m13515Q(number, false);
    }

    /* renamed from: K */
    public final void m13511K() {
        C7851F6 c7851f6;
        Double d8;
        C9528m0 c9528m0 = this.f32587c;
        Object value = c9528m0.getValue();
        C3531v c3531v = value instanceof C3531v ? (C3531v) value : null;
        if (c3531v == null || (c7851f6 = (C7851F6) c3531v.f12820a) == null || (d8 = this.f32620s0) == null) {
            return;
        }
        double doubleValue = d8.doubleValue();
        if (doubleValue != c7851f6.m13462g().getNumber() || this.f32616q0 <= 0) {
            return;
        }
        this.f32614p0 = System.currentTimeMillis();
        C0812O c0812o = C0812O.f2913a;
        C0812O.m1865v(this.f32595g, doubleValue, this.f32616q0, this.f32618r0);
        C3057n0.f11008a.m5415e("Watch commit position episode=" + m13486N(doubleValue) + " positionMs=" + this.f32616q0);
        C3531v c3531v2 = new C3531v(C7851F6.m13456b(c7851f6, null, 0, null, null, null, null, null, this.f32616q0, null, 0, null, false, false, false, null, null, 268304383));
        c9528m0.getClass();
        c9528m0.m15773k(null, c3531v2);
    }

    /* renamed from: M */
    public final C3440r1 m13512M(C7851F6 c7851f6, long j8) {
        Integer m13470o = c7851f6.m13470o(((Boolean) ((C9528m0) C2880c2.f10085B.f40064m).getValue()).booleanValue());
        EpisodeItem episodeItem = m13470o != null ? (EpisodeItem) AbstractC1147p.m2302N0(m13470o.intValue(), c7851f6.f32263a) : null;
        int i8 = this.f32595g;
        double number = c7851f6.m13462g().getNumber();
        Integer num = this.f32628y;
        return new C3440r1(i8, number, j8, (num == null || num.intValue() <= 0) ? null : num, episodeItem != null ? Double.valueOf(episodeItem.getNumber()) : null, episodeItem != null ? episodeItem.getDistinctTitle() : null);
    }

    /* renamed from: O */
    public final C9245b7 m13513O(double d8, Category category) {
        EnumC9062H4 enumC9062H4 = this.f32603k;
        if (enumC9062H4 != null) {
            return new C9245b7(enumC9062H4, String.valueOf(this.f32595g), AbstractC5147m.m8444o("anime:", m13486N(d8), ":", category.getApi()));
        }
        return null;
    }

    /* renamed from: P */
    public final void m13514P(double d8, InterfaceC5042c interfaceC5042c) {
        AbstractC10980c.m17938t("Watch launchResolve episode=", m13486N(d8), C3057n0.f11008a);
        C7636F0 c7636f0 = this.f32594f0;
        if (c7636f0 != null) {
            c7636f0.mo13203c(null);
        }
        this.f32596g0 = false;
        C7636F0 c7636f02 = this.f32581X;
        if (c7636f02 != null) {
            c7636f02.mo13203c(null);
        }
        this.f32581X = AbstractC7635F.m13243x(AbstractC6195S.m10581j(this), null, null, new C8109g8(interfaceC5042c, this, d8, null), 3);
    }

    /* renamed from: Q */
    public final void m13515Q(double d8, boolean z8) {
        C7636F0 c7636f0;
        if (!this.f32608m0 || z8) {
            if (this.f32596g0 && (c7636f0 = this.f32594f0) != null && c7636f0.mo13202b()) {
                return;
            }
            C7636F0 c7636f02 = this.f32594f0;
            if (c7636f02 != null) {
                c7636f02.mo13203c(null);
            }
            this.f32596g0 = z8;
            this.f32594f0 = AbstractC7635F.m13243x(AbstractC6195S.m10581j(this), null, null, new C8129i8(z8, this, d8, null), 3);
        }
    }

    /* renamed from: R */
    public final void m13516R(C7851F6 c7851f6, boolean z8, boolean z9) {
        if (c7851f6.m13457a(z9)) {
            m13521X(c7851f6, z8);
            return;
        }
        Integer m13470o = c7851f6.m13470o(z9);
        if (m13470o != null) {
            int intValue = m13470o.intValue();
            if (intValue > c7851f6.f32264b + 1) {
                AbstractC10303E.m16441E(AbstractC0203L.m519t("Watch skipping filler from=", m13486N(c7851f6.m13462g().getNumber()), " to=", m13486N(((EpisodeItem) c7851f6.f32263a.get(intValue)).getNumber()), " skipped="), (intValue - r0) - 1, C3057n0.f11008a);
            }
            m13487U(this, intValue, z8, false, 4);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:122:0x0382, code lost:
    
        if (java.lang.Math.abs(r35 - ((android.os.SystemClock.elapsedRealtime() - p031D4.C0598L.f2138k) + p031D4.C0598L.f2137j)) > 10000) goto L158;
     */
    /* JADX WARN: Removed duplicated region for block: B:133:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:135:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x023c  */
    /* renamed from: S */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m13517S(long j8, long j9, String str) {
        C7851F6 c7851f6;
        int i8;
        C7893J8 c7893j8;
        C7851F6 c7851f62;
        long currentTimeMillis;
        Integer m13470o;
        EpisodeItem episodeItem;
        Object m7903z;
        boolean z8;
        Object m7903z2;
        AbstractC5444k.m9028h(str, "streamUrl");
        Object value = this.f32587c.getValue();
        C3531v c3531v = value instanceof C3531v ? (C3531v) value : null;
        if (c3531v != null && (c7851f6 = (C7851F6) c3531v.f12820a) != null) {
            StreamItem streamItem = c7851f6.f32271i;
            String url = streamItem != null ? streamItem.getUrl() : null;
            if (url == null || str.equals(url)) {
                if (!AbstractC5444k.m9023c(this.f32622t0, str)) {
                    this.f32622t0 = str;
                    this.f32624u0 = 0;
                }
                this.f32624u0++;
                this.f32616q0 = j8;
                this.f32618r0 = j9;
                this.f32620s0 = Double.valueOf(c7851f6.m13462g().getNumber());
                SkipTimes skip = c7851f6.f32270h.getSkip();
                if ((skip == null || !PipeModelsKt.hasUsableWindow(skip)) && c7851f6.m13462g().getNumber() % 1.0d == 0.0d && j9 >= 60000) {
                    int m9569L = AbstractC5779a.m9569L(j9 / 1000.0d);
                    int i9 = m9569L < 1 ? 1 : m9569L;
                    C7870H5 c7870h5 = new C7870H5(c7851f6.m13462g().getNumber(), i9, c7851f6.f32267e, c7851f6.f32265c);
                    int i10 = i9;
                    if (!AbstractC5444k.m9023c(this.f32600i0, c7870h5)) {
                        C7636F0 c7636f0 = this.f32598h0;
                        if (c7636f0 != null) {
                            c7636f0.mo13203c(null);
                        }
                        this.f32600i0 = c7870h5;
                        C3057n0 c3057n0 = C3057n0.f11008a;
                        String displayNumber = c7851f6.m13462g().getDisplayNumber();
                        StringBuilder sb = new StringBuilder("Watch skip lookup start provider=");
                        AbstractC0203L.m525z(sb, c7851f6.f32265c, " episode=", displayNumber, " durationSec=");
                        AbstractC10303E.m16441E(sb, i10, c3057n0);
                        C9528m0 c9528m0 = this.f32587c;
                        C3531v c3531v2 = new C3531v(C7851F6.m13456b(c7851f6, null, 0, null, null, null, EnumC7890J5.f32541p, EnumC7880I5.f32460o, 0L, null, 0, null, false, false, false, null, null, 268433919));
                        c9528m0.getClass();
                        c9528m0.m15773k(null, c3531v2);
                        C3236a m10581j = AbstractC6195S.m10581j(this);
                        i8 = 3;
                        C8159l8 c8159l8 = new C8159l8(this, c7870h5, c7851f6, i10, null);
                        c7893j8 = this;
                        c7851f62 = c7851f6;
                        c7893j8.f32598h0 = AbstractC7635F.m13243x(m10581j, null, null, c8159l8, 3);
                        if (c7893j8.f32624u0 > 1) {
                            C9245b7 m13513O = c7893j8.m13513O(c7851f62.m13462g().getNumber(), c7893j8.f32597h);
                            C0911j c0911j = m13513O != null ? new C0911j(m13513O, c7851f62.f32265c) : null;
                            C9285f7 c9285f7 = c7893j8.f32605l;
                            if (j8 > 0 && c0911j != null && c9285f7 != null && !c0911j.equals(c7893j8.f32607m)) {
                                c7893j8.f32607m = c0911j;
                                AbstractC7635F.m13243x(AbstractC6195S.m10581j(c7893j8), null, null, new C8199p8(c9285f7, c0911j, null), i8);
                            }
                            c7893j8.f32566I = null;
                            double number = c7851f62.m13462g().getNumber();
                            C0911j c0911j2 = c7893j8.f32612o0;
                            if (c0911j2 != null) {
                                double doubleValue = ((Number) c0911j2.f3268m).doubleValue();
                                String str2 = (String) c0911j2.f3269n;
                                if (doubleValue == number) {
                                    c7893j8.f32612o0 = null;
                                    c7893j8.m13520W(doubleValue, str2);
                                }
                            }
                            double number2 = c7851f62.m13462g().getNumber();
                            if (AbstractC7913L8.m13543o(number2, j8, j9)) {
                                int i11 = (int) number2;
                                if (c7893j8.f32558A.add(Integer.valueOf(i11))) {
                                    Integer m13470o2 = c7851f62.m13470o(((Boolean) ((C9528m0) C2880c2.f10085B.f40064m).getValue()).booleanValue());
                                    EpisodeItem episodeItem2 = m13470o2 != null ? (EpisodeItem) AbstractC1147p.m2302N0(m13470o2.intValue(), c7851f62.f32263a) : null;
                                    Integer num = c7893j8.f32628y;
                                    if (num != null) {
                                        if (num.intValue() <= 0) {
                                            num = null;
                                        }
                                        if (num != null && i11 >= num.intValue()) {
                                            z8 = true;
                                            C0812O c0812o = C0812O.f2913a;
                                            EpisodeItem episodeItem3 = episodeItem2;
                                            C0812O.m1857m(c7893j8.f32595g, number2, episodeItem3 == null ? Double.valueOf(episodeItem3.getNumber()) : null, episodeItem3 == null ? episodeItem3.getDistinctTitle() : null, z8, c7893j8.f32628y);
                                        }
                                    }
                                    z8 = false;
                                    C0812O c0812o2 = C0812O.f2913a;
                                    EpisodeItem episodeItem32 = episodeItem2;
                                    C0812O.m1857m(c7893j8.f32595g, number2, episodeItem32 == null ? Double.valueOf(episodeItem32.getNumber()) : null, episodeItem32 == null ? episodeItem32.getDistinctTitle() : null, z8, c7893j8.f32628y);
                                }
                            }
                            double number3 = c7851f62.m13462g().getNumber();
                            C0812O c0812o3 = C0812O.f2913a;
                            if (C0812O.m1847c(c7893j8.f32595g) && AbstractC7913L8.m13543o(number3, j8, j9)) {
                                int i12 = (int) number3;
                                LinkedHashSet linkedHashSet = c7893j8.f32559B;
                                if (linkedHashSet.add(Integer.valueOf(i12))) {
                                    try {
                                        C0812O.m1851g(c7893j8.f32595g, i12, c7893j8.f32628y);
                                        m7903z = C0900B.f3255a;
                                    } catch (Throwable th) {
                                        m7903z = AbstractC4759u.m7903z(th);
                                    }
                                    Throwable m1988a = C0914m.m1988a(m7903z);
                                    if (m1988a != null) {
                                        linkedHashSet.remove(Integer.valueOf(i12));
                                        C3057n0.f11008a.m5419t("Watch progress enqueue failed id=" + c7893j8.f32595g + " episode=" + m13486N(number3), m1988a);
                                    }
                                }
                            }
                            if (!AbstractC10102f.f43275g && j8 >= 90000 && (m13470o = c7851f62.m13470o(((Boolean) ((C9528m0) C2880c2.f10085B.f40064m).getValue()).booleanValue())) != null && (episodeItem = (EpisodeItem) AbstractC1147p.m2302N0(m13470o.intValue(), c7851f62.f32263a)) != null && c7893j8.f32560C.add(Double.valueOf(episodeItem.getNumber()))) {
                                AbstractC7635F.m13243x(AbstractC6195S.m10581j(c7893j8), null, null, new C8169m8(c7893j8, episodeItem, c7851f62, null), i8);
                            }
                            C0598L c0598l = C0598L.f2128a;
                            C0610Y c0610y = new C0610Y(c7851f62.f32274l, c7851f62.m13462g().getDisplayNumber(), c7851f62.m13462g().getDistinctTitle(), c7893j8.f32628y, c7851f62.f32275m, c7851f62.f32269g, j8, j9, false);
                            if (C0598L.f2132e && C0624m.f2222i.getValue() != null) {
                                C0598L.f2134g = SystemClock.elapsedRealtime();
                                C0598L.f2133f = c0610y;
                                synchronized (c0598l) {
                                    C7636F0 c7636f02 = C0598L.f2141n;
                                    if (c7636f02 == null || !c7636f02.mo13202b()) {
                                        C0598L.f2141n = AbstractC7635F.m13243x(C0598L.f2129b, null, null, new C0588B(2, null), 3);
                                    }
                                }
                                if (AbstractC5444k.m9023c(c0610y.m1464c(), C0598L.f2136i) && C0598L.f2138k != 0) {
                                }
                                c0598l.m1452d();
                            }
                        }
                        currentTimeMillis = System.currentTimeMillis();
                        if (currentTimeMillis - c7893j8.f32614p0 >= 8000) {
                            return;
                        }
                        c7893j8.f32614p0 = currentTimeMillis;
                        C0812O c0812o4 = C0812O.f2913a;
                        C0812O.m1865v(c7893j8.f32595g, c7851f62.m13462g().getNumber(), j8, j9);
                        return;
                    }
                }
                c7893j8 = this;
                c7851f62 = c7851f6;
                i8 = 3;
                if (c7893j8.f32624u0 > 1) {
                }
                currentTimeMillis = System.currentTimeMillis();
                if (currentTimeMillis - c7893j8.f32614p0 >= 8000) {
                }
            } else if (!AbstractC5444k.m9023c(this.f32622t0, str)) {
                C3057n0 c3057n02 = C3057n0.f11008a;
                String m13486N = m13486N(c7851f6.m13462g().getNumber());
                try {
                    m7903z2 = Uri.parse(str).getHost();
                } catch (Throwable th2) {
                    m7903z2 = AbstractC4759u.m7903z(th2);
                }
                String str3 = (String) (m7903z2 instanceof C0913l ? null : m7903z2);
                if (str3 == null) {
                    str3 = "unknown";
                }
                AbstractC0165m.m381D("Watch progress ignored from stale stream episode=", m13486N, " reportedHost=", str3, c3057n02);
                this.f32622t0 = str;
                this.f32624u0 = 0;
            }
        }
    }

    /* renamed from: T */
    public final List m13518T(EpisodesResult episodesResult, Double d8) {
        String str = this.f32611o;
        Category category = this.f32597h;
        Set set = AbstractC7913L8.f32795a;
        AbstractC5444k.m9028h(episodesResult, "episodes");
        AbstractC5444k.m9028h(str, "preferred");
        AbstractC5444k.m9028h(category, "category");
        List m13536h = AbstractC7913L8.m13536h(episodesResult, category, str);
        boolean m13535g = AbstractC7913L8.m13535g(d8, m13536h);
        List<String> providerNames = episodesResult.getProviderNames();
        ArrayList arrayList = new ArrayList();
        for (Object obj : providerNames) {
            if (!AbstractC5444k.m9023c((String) obj, str)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(arrayList, 10));
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj2 = arrayList.get(i8);
            i8++;
            String str2 = (String) obj2;
            arrayList2.add(new C0911j(str2, Integer.valueOf(AbstractC7913L8.m13537i(episodesResult, category, str2).size())));
        }
        for (C0911j c0911j : AbstractC1147p.m2324j1(arrayList2, new C7926N1(2))) {
            String str3 = (String) c0911j.f3268m;
            int intValue = ((Number) c0911j.f3269n).intValue();
            if (m13535g && intValue <= m13536h.size()) {
                break;
            }
            boolean m13535g2 = AbstractC7913L8.m13535g(d8, AbstractC7913L8.m13537i(episodesResult, category, str3));
            if (!m13535g || m13535g2) {
                List m13536h2 = AbstractC7913L8.m13536h(episodesResult, category, str3);
                if ((m13535g2 && !m13535g) || m13536h2.size() > m13536h.size()) {
                    m13535g = m13535g2;
                    m13536h = m13536h2;
                }
            }
        }
        Integer num = this.f32628y;
        if (!AbstractC5444k.m9023c(this.f32629z, "FINISHED")) {
            num = null;
        }
        return m13527d0(AbstractC7913L8.m13532d(m13536h, num, d8));
    }

    /* renamed from: V */
    public final void m13519V(SourceVariant sourceVariant, SourcesResult sourcesResult, String str) {
        boolean z8;
        boolean z9;
        List<StreamItem> streams = sourcesResult.getStreams();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = streams.iterator();
        while (it.hasNext()) {
            String audio = ((StreamItem) it.next()).getAudio();
            if (audio != null) {
                arrayList.add(audio);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            String m13569b = AbstractC7939O5.m13569b((String) obj);
            if (m13569b != null) {
                arrayList2.add(m13569b);
            }
        }
        Set m2337w1 = AbstractC1147p.m2337w1(arrayList2);
        List<SubtitleItem> subtitles = sourcesResult.getSubtitles();
        ArrayList arrayList3 = new ArrayList();
        for (SubtitleItem subtitleItem : subtitles) {
            String language = subtitleItem.getLanguage();
            if (AbstractC7049p.m12354c1(language)) {
                language = subtitleItem.getLabel();
            }
            String m13569b2 = AbstractC7939O5.m13569b(language);
            if (m13569b2 != null) {
                arrayList3.add(m13569b2);
            }
        }
        Set m2337w12 = AbstractC1147p.m2337w1(arrayList3);
        LinkedHashMap linkedHashMap = this.f32578U;
        C0911j c0911j = new C0911j(str, sourceVariant);
        List<StreamItem> streams2 = sourcesResult.getStreams();
        C3467y0 c3467y0 = C3467y0.f12539a;
        if (!(streams2 instanceof Collection) || !streams2.isEmpty()) {
            Iterator<T> it2 = streams2.iterator();
            while (it2.hasNext()) {
                if (C3467y0.m6258f((StreamItem) it2.next())) {
                    z8 = true;
                    break;
                }
            }
        }
        z8 = false;
        List<SubtitleItem> subtitles2 = sourcesResult.getSubtitles();
        if (!(subtitles2 instanceof Collection) || !subtitles2.isEmpty()) {
            Iterator<T> it3 = subtitles2.iterator();
            while (it3.hasNext()) {
                if (AbstractC3362b3.m6003g(((SubtitleItem) it3.next()).getLabel())) {
                    z9 = true;
                    break;
                }
            }
        }
        z9 = false;
        linkedHashMap.put(c0911j, new C7910L5(m2337w1, m2337w12, z8, z9, true));
    }

    /* renamed from: W */
    public final void m13520W(double d8, String str) {
        Object obj;
        Iterator it = this.f32613p.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it.next();
                if (((EpisodeItem) obj).getNumber() == d8) {
                    break;
                }
            }
        }
        EpisodeItem episodeItem = (EpisodeItem) obj;
        C0812O c0812o = C0812O.f2913a;
        C0799B m1853i = C0812O.m1853i(this.f32595g);
        C0861w m1844j = m1853i != null ? AbstractC0802E.m1844j(m1853i, d8) : null;
        int i8 = this.f32595g;
        String str2 = this.f32617r;
        String str3 = this.f32619s;
        String title = episodeItem != null ? episodeItem.getTitle() : null;
        String route = this.f32599i.getRoute();
        long j8 = m1844j != null ? m1844j.f3054a : 0L;
        long j9 = m1844j != null ? m1844j.f3055b : 0L;
        Set set = m1853i != null ? m1853i.f2871k : null;
        if (set == null) {
            set = C1120B.f3914m;
        }
        Set set2 = set;
        Map map = m1853i != null ? m1853i.f2873m : null;
        if (map == null) {
            map = C1119A.f3913m;
        }
        C0812O.m1867x(new C0799B(i8, str2, str3, d8, title, str, route, j8, j9, 0L, set2, map, 2560));
    }

    /* renamed from: X */
    public final void m13521X(C7851F6 c7851f6, boolean z8) {
        C8243u2 c8243u2 = c7851f6.f32282t;
        if (c8243u2 == null || this.f32569L) {
            return;
        }
        this.f32569L = true;
        C3057n0 c3057n0 = C3057n0.f11008a;
        StringBuilder sb = new StringBuilder("Watch next season requested from=");
        sb.append(c7851f6.f32269g);
        sb.append(" to=");
        int i8 = c8243u2.f35393a;
        sb.append(i8);
        sb.append(" label=");
        sb.append(c8243u2.f35394b);
        sb.append(" autoAdvance=");
        sb.append(z8);
        c3057n0.m5415e(sb.toString());
        C9501Y c9501y = this.f32570M;
        String str = this.f32611o;
        if (AbstractC7049p.m12354c1(str)) {
            str = "auto";
        }
        c9501y.m15741r(new C8253v2(i8, str, c7851f6.f32267e.getRoute(), z8));
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x007a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x0151 -> B:11:0x015d). Please report as a decompilation issue!!! */
    /* renamed from: Y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m13522Y(double d8, String str, SourceVariant sourceVariant, EpisodesResult episodesResult, int i8, AbstractC3097c abstractC3097c) {
        C8289y8 c8289y8;
        int i9;
        LinkedHashSet linkedHashSet;
        LinkedHashSet linkedHashSet2;
        String str2;
        SourceVariant sourceVariant2;
        EpisodesResult episodesResult2;
        int i10;
        String str3;
        C9285f7 c9285f7;
        Object m15446c;
        int i11;
        boolean m12384B0;
        LinkedHashSet linkedHashSet3;
        LinkedHashSet linkedHashSet4;
        EnumC2975a enumC2975a;
        LinkedHashSet linkedHashSet5;
        C12133G c12133g;
        boolean z8;
        EpisodesResult episodesResult3;
        int i12;
        Object m19390P;
        EnumC2975a enumC2975a2;
        String str4;
        boolean z9;
        SourceVariant sourceVariant3;
        boolean z10;
        boolean z11;
        double d9 = d8;
        if (abstractC3097c instanceof C8289y8) {
            c8289y8 = (C8289y8) abstractC3097c;
            int i13 = c8289y8.f35792D;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                c8289y8.f35792D = i13 - Integer.MIN_VALUE;
                Object obj = c8289y8.f35790B;
                EnumC2975a enumC2975a3 = EnumC2975a.f10724m;
                i9 = c8289y8.f35792D;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    linkedHashSet = new LinkedHashSet();
                    linkedHashSet2 = new LinkedHashSet();
                    C9245b7 m13513O = m13513O(d9, this.f32597h);
                    if (m13513O == null || (c9285f7 = this.f32605l) == null) {
                        str2 = str;
                        sourceVariant2 = sourceVariant;
                        episodesResult2 = episodesResult;
                        i10 = i8;
                        str3 = null;
                        if (!this.f32601j) {
                            boolean z12 = AbstractC10102f.f43275g;
                            boolean z13 = AbstractC10102f.f43276h;
                            int i14 = AbstractC10102f.f43277i;
                            if (z12 && (z13 || (1 <= i14 && i14 < 257))) {
                                i11 = 1;
                                m12384B0 = AbstractC7056w.m12384B0(str2, "auto", true);
                                LinkedHashSet linkedHashSet6 = linkedHashSet;
                                linkedHashSet3 = linkedHashSet2;
                                linkedHashSet4 = linkedHashSet6;
                                enumC2975a = enumC2975a3;
                                linkedHashSet5 = new LinkedHashSet();
                                c12133g = null;
                                int i15 = this.f32595g;
                                Category category = this.f32597h;
                                boolean z14 = m12384B0;
                                LinkedHashSet m2242U = AbstractC1130L.m2242U(AbstractC1130L.m2242U(AbstractC1130L.m2242U(AbstractC1130L.m2242U(this.f32572O, this.f32573P), this.f32574Q), linkedHashSet4), linkedHashSet5);
                                if (this.f32603k == null) {
                                }
                                c8289y8.f35794q = str2;
                                c8289y8.f35795r = sourceVariant2;
                                c8289y8.f35796s = episodesResult2;
                                c8289y8.f35797t = linkedHashSet4;
                                c8289y8.f35798u = linkedHashSet3;
                                c8289y8.f35799v = str3;
                                c8289y8.f35800w = linkedHashSet5;
                                c8289y8.f35801x = c12133g;
                                c8289y8.f35793p = d9;
                                c8289y8.f35802y = i10;
                                c8289y8.f35803z = i11;
                                z8 = z14;
                                c8289y8.f35789A = z8;
                                c8289y8.f35792D = 2;
                                double d10 = d9;
                                C8289y8 c8289y82 = c8289y8;
                                String str5 = str3;
                                String str6 = str2;
                                SourceVariant sourceVariant4 = sourceVariant2;
                                episodesResult3 = episodesResult2;
                                i12 = i10;
                                m19390P = C12221l1.m19390P(this.f32585b, i15, d10, str6, category, sourceVariant4, episodesResult3, null, m2242U, i12, r27, str5, c8289y82, 576);
                                enumC2975a2 = enumC2975a;
                                if (m19390P != enumC2975a2) {
                                }
                            }
                        }
                        i11 = 0;
                        m12384B0 = AbstractC7056w.m12384B0(str2, "auto", true);
                        LinkedHashSet linkedHashSet62 = linkedHashSet;
                        linkedHashSet3 = linkedHashSet2;
                        linkedHashSet4 = linkedHashSet62;
                        enumC2975a = enumC2975a3;
                        linkedHashSet5 = new LinkedHashSet();
                        c12133g = null;
                        int i152 = this.f32595g;
                        Category category2 = this.f32597h;
                        boolean z142 = m12384B0;
                        LinkedHashSet m2242U2 = AbstractC1130L.m2242U(AbstractC1130L.m2242U(AbstractC1130L.m2242U(AbstractC1130L.m2242U(this.f32572O, this.f32573P), this.f32574Q), linkedHashSet4), linkedHashSet5);
                        if (this.f32603k == null) {
                        }
                        c8289y8.f35794q = str2;
                        c8289y8.f35795r = sourceVariant2;
                        c8289y8.f35796s = episodesResult2;
                        c8289y8.f35797t = linkedHashSet4;
                        c8289y8.f35798u = linkedHashSet3;
                        c8289y8.f35799v = str3;
                        c8289y8.f35800w = linkedHashSet5;
                        c8289y8.f35801x = c12133g;
                        c8289y8.f35793p = d9;
                        c8289y8.f35802y = i10;
                        c8289y8.f35803z = i11;
                        z8 = z142;
                        c8289y8.f35789A = z8;
                        c8289y8.f35792D = 2;
                        double d102 = d9;
                        C8289y8 c8289y822 = c8289y8;
                        String str52 = str3;
                        String str62 = str2;
                        SourceVariant sourceVariant42 = sourceVariant2;
                        episodesResult3 = episodesResult2;
                        i12 = i10;
                        m19390P = C12221l1.m19390P(this.f32585b, i152, d102, str62, category2, sourceVariant42, episodesResult3, null, m2242U2, i12, r27, str52, c8289y822, 576);
                        enumC2975a2 = enumC2975a;
                        if (m19390P != enumC2975a2) {
                        }
                    } else {
                        str2 = str;
                        c8289y8.f35794q = str2;
                        sourceVariant2 = sourceVariant;
                        c8289y8.f35795r = sourceVariant2;
                        episodesResult2 = episodesResult;
                        c8289y8.f35796s = episodesResult2;
                        c8289y8.f35797t = linkedHashSet;
                        c8289y8.f35798u = linkedHashSet2;
                        c8289y8.f35793p = d9;
                        i10 = i8;
                        c8289y8.f35802y = i10;
                        c8289y8.f35792D = 1;
                        m15446c = c9285f7.m15446c(m13513O, c8289y8);
                        if (m15446c == enumC2975a3) {
                            return enumC2975a3;
                        }
                    }
                } else {
                    if (i9 != 1) {
                        if (i9 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        boolean z15 = c8289y8.f35789A;
                        int i16 = c8289y8.f35803z;
                        int i17 = c8289y8.f35802y;
                        double d11 = c8289y8.f35793p;
                        C12133G c12133g2 = c8289y8.f35801x;
                        LinkedHashSet linkedHashSet7 = c8289y8.f35800w;
                        String str7 = c8289y8.f35799v;
                        linkedHashSet3 = c8289y8.f35798u;
                        LinkedHashSet linkedHashSet8 = c8289y8.f35797t;
                        EpisodesResult episodesResult4 = c8289y8.f35796s;
                        SourceVariant sourceVariant5 = c8289y8.f35795r;
                        String str8 = c8289y8.f35794q;
                        AbstractC4759u.m7881Y(obj);
                        i12 = i17;
                        episodesResult3 = episodesResult4;
                        String str9 = str7;
                        z8 = z15;
                        linkedHashSet5 = linkedHashSet7;
                        c12133g = c12133g2;
                        i11 = i16;
                        enumC2975a2 = enumC2975a3;
                        C12133G c12133g3 = (C12133G) obj;
                        AbstractC1154w.m2361v0(linkedHashSet3, c12133g3.f51188b);
                        String str10 = str8;
                        C12130F c12130f = c12133g3.f51187a;
                        if (c12133g == null && c12130f == null) {
                            C3057n0 c3057n0 = C3057n0.f11008a;
                            C12130F c12130f2 = c12133g.f51187a;
                            AbstractC0165m.m381D("Watch no direct stream found; playing held embed provider=", c12130f2 != null ? c12130f2.f51170b : null, " episode=", m13486N(d11), c3057n0);
                            return C12133G.m19366a(c12133g, linkedHashSet3);
                        }
                        enumC2975a = enumC2975a2;
                        C8289y8 c8289y83 = c8289y8;
                        if (c12130f == null) {
                            LinkedHashSet linkedHashSet9 = this.f32562E;
                            str4 = str9;
                            LinkedHashSet linkedHashSet10 = this.f32564G;
                            z9 = z8;
                            SourcesResult sourcesResult = c12130f.f51169a;
                            sourceVariant3 = sourceVariant5;
                            String str11 = c12130f.f51170b;
                            StreamItem m13533e = AbstractC7913L8.m13533e(str11, sourcesResult, linkedHashSet9, linkedHashSet10);
                            if (m13533e != null && m13533e.isEmbed()) {
                                z10 = true;
                                SourceVariant sourceVariant6 = c12130f.f51171c;
                                C12120B1 c12120b1 = new C12120B1(str11, sourceVariant6);
                                z11 = i11 == 0;
                                boolean z16 = z10;
                                int size = linkedHashSet5.size();
                                if (!z11 && z9 && z16 && size < 2 && linkedHashSet5.add(c12120b1)) {
                                    if (c12133g == null) {
                                        c12133g = c12133g3;
                                    }
                                    C3057n0 c3057n02 = C3057n0.f11008a;
                                    String route = sourceVariant6.getRoute();
                                    String m13486N = m13486N(d11);
                                    int size2 = linkedHashSet5.size();
                                    StringBuilder m519t = AbstractC0203L.m519t("Watch holding embed for a direct stream provider=", str11, " variant=", route, " episode=");
                                    m519t.append(m13486N);
                                    m519t.append(" held=");
                                    m519t.append(size2);
                                    c3057n02.m5415e(m519t.toString());
                                    c8289y8 = c8289y83;
                                    str3 = str4;
                                    m12384B0 = z9;
                                    sourceVariant2 = sourceVariant3;
                                    linkedHashSet4 = linkedHashSet8;
                                    d9 = d11;
                                    episodesResult2 = episodesResult3;
                                    i10 = i12;
                                    str2 = str10;
                                    int i1522 = this.f32595g;
                                    Category category22 = this.f32597h;
                                    boolean z1422 = m12384B0;
                                    LinkedHashSet m2242U22 = AbstractC1130L.m2242U(AbstractC1130L.m2242U(AbstractC1130L.m2242U(AbstractC1130L.m2242U(this.f32572O, this.f32573P), this.f32574Q), linkedHashSet4), linkedHashSet5);
                                    boolean z17 = this.f32603k == null;
                                    c8289y8.f35794q = str2;
                                    c8289y8.f35795r = sourceVariant2;
                                    c8289y8.f35796s = episodesResult2;
                                    c8289y8.f35797t = linkedHashSet4;
                                    c8289y8.f35798u = linkedHashSet3;
                                    c8289y8.f35799v = str3;
                                    c8289y8.f35800w = linkedHashSet5;
                                    c8289y8.f35801x = c12133g;
                                    c8289y8.f35793p = d9;
                                    c8289y8.f35802y = i10;
                                    c8289y8.f35803z = i11;
                                    z8 = z1422;
                                    c8289y8.f35789A = z8;
                                    c8289y8.f35792D = 2;
                                    double d1022 = d9;
                                    C8289y8 c8289y8222 = c8289y8;
                                    String str522 = str3;
                                    String str622 = str2;
                                    SourceVariant sourceVariant422 = sourceVariant2;
                                    episodesResult3 = episodesResult2;
                                    i12 = i10;
                                    m19390P = C12221l1.m19390P(this.f32585b, i1522, d1022, str622, category22, sourceVariant422, episodesResult3, null, m2242U22, i12, z17, str522, c8289y8222, 576);
                                    enumC2975a2 = enumC2975a;
                                    if (m19390P != enumC2975a2) {
                                        return enumC2975a2;
                                    }
                                    linkedHashSet8 = linkedHashSet4;
                                    d11 = d1022;
                                    sourceVariant5 = sourceVariant422;
                                    str9 = str522;
                                    c8289y8 = c8289y8222;
                                    obj = m19390P;
                                    str8 = str622;
                                    C12133G c12133g32 = (C12133G) obj;
                                    AbstractC1154w.m2361v0(linkedHashSet3, c12133g32.f51188b);
                                    String str102 = str8;
                                    C12130F c12130f3 = c12133g32.f51187a;
                                    if (c12133g == null) {
                                    }
                                    enumC2975a = enumC2975a2;
                                    C8289y8 c8289y832 = c8289y8;
                                    if (c12130f3 == null) {
                                        str4 = str9;
                                        z9 = z8;
                                        sourceVariant3 = sourceVariant5;
                                    }
                                } else if (c12133g != null && z16 && i11 != 0 && z9) {
                                    C3057n0 c3057n03 = C3057n0.f11008a;
                                    C12130F c12130f4 = c12133g.f51187a;
                                    AbstractC0165m.m381D("Watch direct stream search exhausted; playing held embed provider=", c12130f4 == null ? c12130f4.f51170b : null, " episode=", m13486N(d11), c3057n03);
                                    return C12133G.m19366a(c12133g, linkedHashSet3);
                                }
                            }
                            z10 = false;
                            SourceVariant sourceVariant62 = c12130f3.f51171c;
                            C12120B1 c12120b12 = new C12120B1(str11, sourceVariant62);
                            if (i11 == 0) {
                            }
                            boolean z162 = z10;
                            int size3 = linkedHashSet5.size();
                            if (!z11) {
                            }
                            if (c12133g != null) {
                                C3057n0 c3057n032 = C3057n0.f11008a;
                                C12130F c12130f42 = c12133g.f51187a;
                                AbstractC0165m.m381D("Watch direct stream search exhausted; playing held embed provider=", c12130f42 == null ? c12130f42.f51170b : null, " episode=", m13486N(d11), c3057n032);
                                return C12133G.m19366a(c12133g, linkedHashSet3);
                            }
                        }
                        if (c12130f3 != null && this.f32601j) {
                            Set set = AbstractC7913L8.f32795a;
                            String str12 = c12130f3.f51170b;
                            AbstractC5444k.m9028h(str12, "provider");
                            SourcesResult sourcesResult2 = c12130f3.f51169a;
                            AbstractC5444k.m9028h(sourcesResult2, "sources");
                            StreamItem m13538j = AbstractC7913L8.m13538j(sourcesResult2, str12);
                            if (m13538j == null || m13538j.isEmbed()) {
                                C3057n0 c3057n04 = C3057n0.f11008a;
                                SourceVariant sourceVariant7 = c12130f3.f51171c;
                                String route2 = sourceVariant7.getRoute();
                                String m13486N2 = m13486N(d11);
                                StringBuilder m519t2 = AbstractC0203L.m519t("Watch external player skipped embed provider=", str12, " variant=", route2, " episode=");
                                m519t2.append(m13486N2);
                                c3057n04.m5415e(m519t2.toString());
                                if (!linkedHashSet8.add(new C12120B1(str12, sourceVariant7))) {
                                    return new C12133G(null, linkedHashSet3);
                                }
                                c8289y8 = c8289y832;
                                str3 = str4;
                                m12384B0 = z9;
                                sourceVariant2 = sourceVariant3;
                                linkedHashSet4 = linkedHashSet8;
                                d9 = d11;
                                episodesResult2 = episodesResult3;
                                i10 = i12;
                                str2 = str102;
                                int i15222 = this.f32595g;
                                Category category222 = this.f32597h;
                                boolean z14222 = m12384B0;
                                LinkedHashSet m2242U222 = AbstractC1130L.m2242U(AbstractC1130L.m2242U(AbstractC1130L.m2242U(AbstractC1130L.m2242U(this.f32572O, this.f32573P), this.f32574Q), linkedHashSet4), linkedHashSet5);
                                if (this.f32603k == null) {
                                }
                                c8289y8.f35794q = str2;
                                c8289y8.f35795r = sourceVariant2;
                                c8289y8.f35796s = episodesResult2;
                                c8289y8.f35797t = linkedHashSet4;
                                c8289y8.f35798u = linkedHashSet3;
                                c8289y8.f35799v = str3;
                                c8289y8.f35800w = linkedHashSet5;
                                c8289y8.f35801x = c12133g;
                                c8289y8.f35793p = d9;
                                c8289y8.f35802y = i10;
                                c8289y8.f35803z = i11;
                                z8 = z14222;
                                c8289y8.f35789A = z8;
                                c8289y8.f35792D = 2;
                                double d10222 = d9;
                                C8289y8 c8289y82222 = c8289y8;
                                String str5222 = str3;
                                String str6222 = str2;
                                SourceVariant sourceVariant4222 = sourceVariant2;
                                episodesResult3 = episodesResult2;
                                i12 = i10;
                                m19390P = C12221l1.m19390P(this.f32585b, i15222, d10222, str6222, category222, sourceVariant4222, episodesResult3, null, m2242U222, i12, z17, str5222, c8289y82222, 576);
                                enumC2975a2 = enumC2975a;
                                if (m19390P != enumC2975a2) {
                                }
                            }
                        }
                        return C12133G.m19366a(c12133g32, linkedHashSet3);
                    }
                    int i18 = c8289y8.f35802y;
                    double d12 = c8289y8.f35793p;
                    LinkedHashSet linkedHashSet11 = c8289y8.f35798u;
                    linkedHashSet = c8289y8.f35797t;
                    EpisodesResult episodesResult5 = c8289y8.f35796s;
                    sourceVariant2 = c8289y8.f35795r;
                    String str13 = c8289y8.f35794q;
                    AbstractC4759u.m7881Y(obj);
                    episodesResult2 = episodesResult5;
                    str2 = str13;
                    i10 = i18;
                    linkedHashSet2 = linkedHashSet11;
                    d9 = d12;
                    m15446c = obj;
                }
                str3 = (String) m15446c;
                if (!this.f32601j) {
                }
                i11 = 0;
                m12384B0 = AbstractC7056w.m12384B0(str2, "auto", true);
                LinkedHashSet linkedHashSet622 = linkedHashSet;
                linkedHashSet3 = linkedHashSet2;
                linkedHashSet4 = linkedHashSet622;
                enumC2975a = enumC2975a3;
                linkedHashSet5 = new LinkedHashSet();
                c12133g = null;
                int i152222 = this.f32595g;
                Category category2222 = this.f32597h;
                boolean z142222 = m12384B0;
                LinkedHashSet m2242U2222 = AbstractC1130L.m2242U(AbstractC1130L.m2242U(AbstractC1130L.m2242U(AbstractC1130L.m2242U(this.f32572O, this.f32573P), this.f32574Q), linkedHashSet4), linkedHashSet5);
                if (this.f32603k == null) {
                }
                c8289y8.f35794q = str2;
                c8289y8.f35795r = sourceVariant2;
                c8289y8.f35796s = episodesResult2;
                c8289y8.f35797t = linkedHashSet4;
                c8289y8.f35798u = linkedHashSet3;
                c8289y8.f35799v = str3;
                c8289y8.f35800w = linkedHashSet5;
                c8289y8.f35801x = c12133g;
                c8289y8.f35793p = d9;
                c8289y8.f35802y = i10;
                c8289y8.f35803z = i11;
                z8 = z142222;
                c8289y8.f35789A = z8;
                c8289y8.f35792D = 2;
                double d102222 = d9;
                C8289y8 c8289y822222 = c8289y8;
                String str52222 = str3;
                String str62222 = str2;
                SourceVariant sourceVariant42222 = sourceVariant2;
                episodesResult3 = episodesResult2;
                i12 = i10;
                m19390P = C12221l1.m19390P(this.f32585b, i152222, d102222, str62222, category2222, sourceVariant42222, episodesResult3, null, m2242U2222, i12, z17, str52222, c8289y822222, 576);
                enumC2975a2 = enumC2975a;
                if (m19390P != enumC2975a2) {
                }
            }
        }
        c8289y8 = new C8289y8(this, abstractC3097c);
        Object obj2 = c8289y8.f35790B;
        EnumC2975a enumC2975a32 = EnumC2975a.f10724m;
        i9 = c8289y8.f35792D;
        if (i9 != 0) {
        }
        str3 = (String) m15446c;
        if (!this.f32601j) {
        }
        i11 = 0;
        m12384B0 = AbstractC7056w.m12384B0(str2, "auto", true);
        LinkedHashSet linkedHashSet6222 = linkedHashSet;
        linkedHashSet3 = linkedHashSet2;
        linkedHashSet4 = linkedHashSet6222;
        enumC2975a = enumC2975a32;
        linkedHashSet5 = new LinkedHashSet();
        c12133g = null;
        int i1522222 = this.f32595g;
        Category category22222 = this.f32597h;
        boolean z1422222 = m12384B0;
        LinkedHashSet m2242U22222 = AbstractC1130L.m2242U(AbstractC1130L.m2242U(AbstractC1130L.m2242U(AbstractC1130L.m2242U(this.f32572O, this.f32573P), this.f32574Q), linkedHashSet4), linkedHashSet5);
        if (this.f32603k == null) {
        }
        c8289y8.f35794q = str2;
        c8289y8.f35795r = sourceVariant2;
        c8289y8.f35796s = episodesResult2;
        c8289y8.f35797t = linkedHashSet4;
        c8289y8.f35798u = linkedHashSet3;
        c8289y8.f35799v = str3;
        c8289y8.f35800w = linkedHashSet5;
        c8289y8.f35801x = c12133g;
        c8289y8.f35793p = d9;
        c8289y8.f35802y = i10;
        c8289y8.f35803z = i11;
        z8 = z1422222;
        c8289y8.f35789A = z8;
        c8289y8.f35792D = 2;
        double d1022222 = d9;
        C8289y8 c8289y8222222 = c8289y8;
        String str522222 = str3;
        String str622222 = str2;
        SourceVariant sourceVariant422222 = sourceVariant2;
        episodesResult3 = episodesResult2;
        i12 = i10;
        m19390P = C12221l1.m19390P(this.f32585b, i1522222, d1022222, str622222, category22222, sourceVariant422222, episodesResult3, null, m2242U22222, i12, z17, str522222, c8289y8222222, 576);
        enumC2975a2 = enumC2975a;
        if (m19390P != enumC2975a2) {
        }
    }

    /* renamed from: Z */
    public final void m13523Z(boolean z8) {
        C7851F6 c7851f6;
        this.f32592e0 = z8;
        C9528m0 c9528m0 = this.f32587c;
        Object value = c9528m0.getValue();
        C3531v c3531v = value instanceof C3531v ? (C3531v) value : null;
        if (c3531v == null || (c7851f6 = (C7851F6) c3531v.f12820a) == null || c7851f6.f32287y == z8) {
            return;
        }
        C3531v c3531v2 = new C3531v(C7851F6.m13456b(c7851f6, null, 0, null, null, null, null, null, 0L, null, 0, null, false, false, z8, null, null, 251658239));
        c9528m0.getClass();
        c9528m0.m15773k(null, c3531v2);
    }

    /* renamed from: a0 */
    public final ArrayList m13524a0(double d8) {
        List m13530b = AbstractC7913L8.m13530b(this.f32610n0, d8, (List) ((C9528m0) C2880c2.f10213a2.f40064m).getValue());
        ArrayList arrayList = new ArrayList();
        for (Object obj : m13530b) {
            C7994U7 c7994u7 = (C7994U7) obj;
            AbstractC5444k.m9028h(c7994u7, "it");
            if (!this.f32576S.contains(new C7997V1(d8, c7994u7.f33519a, c7994u7.f33523e))) {
                C12263z1 c12263z1 = C12263z1.f51811a;
                String str = c7994u7.f33519a;
                AbstractC5444k.m9028h(str, "provider");
                if (!C12263z1.f51824n.contains(str)) {
                    String str2 = c7994u7.f33519a;
                    AbstractC5444k.m9028h(str2, "provider");
                    if (!str2.equals("allanime") && C12263z1.m19482j(str2) != EnumC12257x1.f51789m && !C12263z1.f51820j.contains(str2) && C12263z1.m19473a(str2) == null) {
                    }
                }
            }
            arrayList.add(obj);
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList.size();
        int i8 = 0;
        int i9 = 0;
        while (i9 < size) {
            Object obj2 = arrayList.get(i9);
            i9++;
            C7994U7 c7994u72 = (C7994U7) obj2;
            AbstractC5444k.m9028h(c7994u72, "it");
            if (this.f32575R.contains(new C7997V1(d8, c7994u72.f33519a, c7994u72.f33523e))) {
                arrayList2.add(obj2);
            } else {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = new ArrayList(AbstractC1149r.m2354q0(arrayList2, 10));
        int size2 = arrayList2.size();
        while (i8 < size2) {
            Object obj3 = arrayList2.get(i8);
            i8++;
            C7994U7 c7994u73 = (C7994U7) obj3;
            String str3 = c7994u73.f33519a;
            AbstractC5444k.m9028h(str3, "provider");
            Category category = c7994u73.f33520b;
            SourceVariant sourceVariant = c7994u73.f33523e;
            AbstractC5444k.m9028h(sourceVariant, "variant");
            arrayList4.add(new C7994U7(str3, category, c7994u73.f33521c, c7994u73.f33522d, sourceVariant, true));
        }
        return AbstractC1147p.m2317c1(arrayList3, arrayList4);
    }

    /* renamed from: b0 */
    public final void m13525b0(String str, String str2) {
        double d8;
        EpisodeItem m13462g;
        SourceVariant fromRoute = SourceVariant.Companion.fromRoute(str2);
        Category category = fromRoute.getCategory();
        if (fromRoute == SourceVariant.GENERIC_SUB) {
            C12263z1 c12263z1 = C12263z1.f51811a;
            SourceVariant sourceVariant = (SourceVariant) AbstractC1147p.m2301M0(C12263z1.m19483k(str, category));
            if (sourceVariant != null) {
                fromRoute = sourceVariant;
            }
        }
        ProviderData provider = this.f32610n0.provider(str);
        if (provider == null) {
            return;
        }
        C12263z1 c12263z12 = C12263z1.f51811a;
        if (C12263z1.m19483k(str, category).contains(fromRoute)) {
            List<EpisodeItem> episodes = provider.episodes(C12263z1.m19474b(str, category));
            if (episodes.isEmpty()) {
                episodes = null;
            }
            if (episodes == null) {
                return;
            }
            C9528m0 c9528m0 = this.f32587c;
            Object value = c9528m0.getValue();
            C3531v c3531v = value instanceof C3531v ? (C3531v) value : null;
            C7851F6 c7851f6 = c3531v != null ? (C7851F6) c3531v.f12820a : null;
            double number = (c7851f6 == null || (m13462g = c7851f6.m13462g()) == null) ? this.f32561D : m13462g.getNumber();
            List<EpisodeItem> list = episodes;
            if ((list instanceof Collection) && list.isEmpty()) {
                return;
            }
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((EpisodeItem) it.next()).getNumber() == number) {
                    this.f32611o = str;
                    if (AbstractC5444k.m9023c(c7851f6 != null ? c7851f6.f32265c : null, str) && c7851f6.f32267e == fromRoute) {
                        return;
                    }
                    this.f32597h = category;
                    this.f32599i = fromRoute;
                    Integer num = this.f32628y;
                    if (!AbstractC5444k.m9023c(this.f32629z, "FINISHED")) {
                        num = null;
                    }
                    this.f32613p = m13527d0(AbstractC7913L8.m13532d(episodes, num, Double.valueOf(number)));
                    this.f32572O.clear();
                    this.f32573P.clear();
                    this.f32574Q.clear();
                    if (c7851f6 != null) {
                        d8 = number;
                        C3531v c3531v2 = new C3531v(C7851F6.m13456b(c7851f6, null, 0, null, null, null, null, null, 0L, null, 0, this.f32609n, false, false, false, null, c7851f6.f32261A, 199229439));
                        c9528m0.getClass();
                        c9528m0.m15773k(null, c3531v2);
                    } else {
                        d8 = number;
                    }
                    m13514P(d8, null);
                    return;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v3, types: [G6.d, java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.util.ArrayList] */
    /* renamed from: c0 */
    public final EnumC8193p2 m13526c0(C7851F6 c7851f6, String str, long j8, String str2, boolean z8) {
        Object obj;
        StreamItem streamItem;
        Object obj2;
        String str3;
        String m8442m;
        C12263z1 c12263z1 = C12263z1.f51811a;
        String m19477e = C12263z1.m19477e(c7851f6.f32265c);
        LinkedHashSet linkedHashSet = this.f32579V;
        if (!linkedHashSet.add(str)) {
            AbstractC10303E.m16442F(AbstractC0203L.m519t("Watch ignored duplicate ", m19477e, " stream ", str2, " host="), Uri.parse(str).getHost(), C3057n0.f11008a);
            return EnumC8193p2.f35005m;
        }
        Set set = AbstractC7913L8.f32795a;
        String str4 = c7851f6.f32265c;
        AbstractC5444k.m9028h(str4, "provider");
        SourcesResult sourcesResult = c7851f6.f32270h;
        AbstractC5444k.m9028h(str, "currentUrl");
        ?? m13541m = AbstractC7913L8.m13541m(sourcesResult, str4);
        if (m13541m.isEmpty()) {
            streamItem = null;
        } else {
            int i8 = 0;
            ListIterator listIterator = m13541m.listIterator(0);
            while (true) {
                C1325c c1325c = (C1325c) listIterator;
                if (!c1325c.hasNext()) {
                    i8 = -1;
                    break;
                }
                if (AbstractC5444k.m9023c(((StreamItem) c1325c.next()).getUrl(), str)) {
                    break;
                }
                i8++;
            }
            if (i8 >= 0) {
                m13541m = AbstractC1147p.m2317c1(AbstractC1147p.m2296H0(m13541m, i8 + 1), AbstractC1147p.m2326l1(m13541m, i8));
            }
            Iterator it = m13541m.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (!linkedHashSet.contains(((StreamItem) obj).getUrl())) {
                    break;
                }
            }
            streamItem = (StreamItem) obj;
        }
        if (streamItem == null) {
            C3057n0.f11008a.m5415e("Watch " + m19477e + " streams exhausted attempted=" + linkedHashSet.size() + "; trying another provider");
            return EnumC8193p2.f35006n;
        }
        if (!z8 && streamItem.isEmbed()) {
            C3057n0 c3057n0 = C3057n0.f11008a;
            String m13485L = m13485L(streamItem);
            int size = linkedHashSet.size();
            StringBuilder m519t = AbstractC0203L.m519t("Watch ", m19477e, " embed held back next=", m13485L, " attempted=");
            m519t.append(size);
            m519t.append("; a confirmed server goes first");
            c3057n0.m5415e(m519t.toString());
            return EnumC8193p2.f35007o;
        }
        Iterator it2 = sourcesResult.getStreams().iterator();
        while (true) {
            if (!it2.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = it2.next();
            if (AbstractC5444k.m9023c(((StreamItem) obj2).getUrl(), str)) {
                break;
            }
        }
        StreamItem streamItem2 = (StreamItem) obj2;
        long max = Math.max(c7851f6.f32280r, j8 >= 0 ? j8 : 0L);
        C3057n0 c3057n02 = C3057n0.f11008a;
        if (streamItem2 == null || (str3 = m13485L(streamItem2)) == null) {
            str3 = "unknown";
        }
        String m13485L2 = m13485L(streamItem);
        int size2 = linkedHashSet.size();
        StringBuilder m519t2 = AbstractC0203L.m519t("Watch ", m19477e, " internal fallback ", str2, "=");
        AbstractC0203L.m525z(m519t2, str3, " next=", m13485L2, " attempted=");
        m519t2.append(size2);
        m519t2.append(" resumeMs=");
        m519t2.append(max);
        c3057n02.m5415e(m519t2.toString());
        int i9 = c7851f6.f32283u + 1;
        if (streamItem2 == null || (m8442m = streamItem2.getLabel()) == null) {
            m8442m = AbstractC5147m.m8442m(m19477e, " source");
        }
        C3531v c3531v = new C3531v(C7851F6.m13456b(c7851f6, null, 0, null, null, streamItem, null, null, max, null, i9, null, false, false, false, null, m8442m + " " + str2 + ". Trying " + streamItem.getLabel() + "…", 200146687));
        C9528m0 c9528m0 = this.f32587c;
        c9528m0.getClass();
        c9528m0.m15773k(null, c3531v);
        return EnumC8193p2.f35005m;
    }

    @Override // androidx.lifecycle.AbstractC6201Y
    /* renamed from: d */
    public final void mo359d() {
        C0598L.f2128a.m1453e();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01dc A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01dd  */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.util.ArrayList] */
    /* renamed from: d0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List m13527d0(List list) {
        Iterable iterable;
        String str;
        EpisodeItem copy$default;
        if (list.isEmpty()) {
            return list;
        }
        EpisodesResult episodesResult = this.f32610n0;
        Set set = AbstractC4092M0.f15004a;
        AbstractC5444k.m9028h(episodesResult, "catalog");
        if (!list.isEmpty()) {
            List<EpisodeItem> list2 = list;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    String image = ((EpisodeItem) it.next()).getImage();
                    if (image == null || AbstractC7049p.m12354c1(image)) {
                        C1329g c1329g = new C1329g();
                        for (ProviderData providerData : episodesResult.getProviders()) {
                            C6899j c6899j = new C6899j(AbstractC6904o.m12212y0(AbstractC1147p.m2292D0(providerData.getSub()), AbstractC1147p.m2292D0(providerData.getDub())));
                            while (c6899j.hasNext()) {
                                EpisodeItem episodeItem = (EpisodeItem) c6899j.next();
                                String image2 = episodeItem.getImage();
                                if (image2 != null) {
                                    if (AbstractC7049p.m12354c1(image2)) {
                                        image2 = null;
                                    }
                                    if (image2 != null) {
                                        Map.EL.putIfAbsent(c1329g, Double.valueOf(episodeItem.getNumber()), image2);
                                    }
                                }
                            }
                        }
                        C1329g m2804c = c1329g.m2804c();
                        if (!m2804c.isEmpty()) {
                            iterable = new ArrayList(AbstractC1149r.m2354q0(list2, 10));
                            for (EpisodeItem episodeItem2 : list2) {
                                String image3 = episodeItem2.getImage();
                                if ((image3 == null || AbstractC7049p.m12354c1(image3)) && (str = (String) m2804c.get(Double.valueOf(episodeItem2.getNumber()))) != null && (copy$default = EpisodeItem.copy$default(episodeItem2, null, 0.0d, null, str, false, null, null, null, null, false, null, 2039, null)) != null) {
                                    episodeItem2 = copy$default;
                                }
                                iterable.add(episodeItem2);
                            }
                            EpisodesResult episodesResult2 = this.f32610n0;
                            AbstractC5444k.m9028h(episodesResult2, "catalog");
                            if (!iterable.isEmpty()) {
                                Iterable<EpisodeItem> iterable2 = iterable;
                                if (!(iterable2 instanceof Collection) || !((Collection) iterable2).isEmpty()) {
                                    Iterator it2 = iterable2.iterator();
                                    while (true) {
                                        if (!it2.hasNext()) {
                                            break;
                                        }
                                        if (!((EpisodeItem) it2.next()).getFiller()) {
                                            C6898i m12205r0 = AbstractC6904o.m12205r0(new C6900k(AbstractC1147p.m2292D0(episodesResult2.getProviders()), new C3906j3(5), C6908s.f27715u), new C3906j3(6));
                                            HashSet hashSet = new HashSet();
                                            C6897h c6897h = new C6897h(m12205r0);
                                            while (c6897h.hasNext()) {
                                                hashSet.add(Double.valueOf(((EpisodeItem) c6897h.next()).getNumber()));
                                            }
                                            if (!hashSet.isEmpty()) {
                                                iterable = new ArrayList(AbstractC1149r.m2354q0(iterable2, 10));
                                                for (EpisodeItem episodeItem3 : iterable2) {
                                                    if (!episodeItem3.getFiller() && hashSet.contains(Double.valueOf(episodeItem3.getNumber()))) {
                                                        episodeItem3 = EpisodeItem.copy$default(episodeItem3, null, 0.0d, null, null, true, null, null, null, null, false, null, 2031, null);
                                                    }
                                                    iterable.add(episodeItem3);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            return !this.f32580W.isEmpty() ? iterable : AbstractC4092M0.m7267f(this.f32595g, iterable, this.f32580W);
                        }
                    }
                }
            }
        }
        iterable = list;
        EpisodesResult episodesResult22 = this.f32610n0;
        AbstractC5444k.m9028h(episodesResult22, "catalog");
        if (!iterable.isEmpty()) {
        }
        if (!this.f32580W.isEmpty()) {
        }
    }
}
