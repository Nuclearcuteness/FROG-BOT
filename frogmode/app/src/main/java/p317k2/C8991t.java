package p317k2;

import android.content.Context;
import android.graphics.Insets;
import android.media.LoudnessCodecController;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Messenger;
import android.text.TextUtils;
import android.view.Surface;
import android.view.WindowInsetsAnimation;
import com.google.android.gms.internal.cast.AbstractC6581D;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.chromium.net.C10375b;
import org.chromium.net.UrlRequest;
import p003A2.C0086o0;
import p055G2.AbstractC1202I;
import p055G2.C1229n;
import p059G6.C1329g;
import p072I2.C1737i;
import p072I2.C1740l;
import p072I2.InterfaceC1718C;
import p072I2.InterfaceC1724I;
import p072I2.InterfaceC1738j;
import p072I2.InterfaceC1745q;
import p083J5.RunnableC1948t;
import p115N2.C3167a;
import p129P.AbstractC3489c;
import p172U1.C4665P;
import p172U1.C4670V;
import p188W.AbstractC5147m;
import p189W0.C5179E;
import p195W6.AbstractC5444k;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p199X1.AbstractC5624g;
import p199X1.C5615E;
import p199X1.C5642y;
import p199X1.InterfaceC5621d;
import p199X1.InterfaceC5627j;
import p225a2.C5885i;
import p244c1.AbstractC6463r;
import p262e2.C6935b;
import p271f3.AbstractC7166j;
import p271f3.C7168l;
import p271f3.InterfaceC7160d;
import p271f3.InterfaceC7169m;
import p288h2.C7541b;
import p301i6.AbstractC8312K;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8367u;
import p301i6.C8354n0;
import p320k5.C9142Q3;
import p320k5.C9352m4;
import p334m1.C10110b;
import p335m2.C10127h;
import p339m6.InterfaceFutureC10167G;
import p339m6.RunnableC10201z;
import p353o3.AbstractC10347h;
import p353o3.AbstractC10348i;
import p353o3.C10340a;
import p353o3.C10341b;
import p353o3.C10342c;
import p360p1.ExecutorC10553c;
import p362p3.C10610x;
import p369q1.C10682g;
import p379r2.C10750b;
import p379r2.InterfaceC10759k;
import p381r5.C10794d;
import p381r5.C10795e;
import p381r5.C10796f;
import p397t5.C11136c;
import p397t5.InterfaceC11135b;
import p402u2.C11222A;
import p402u2.C11225D;
import p402u2.C11231c;
import p402u2.C11240l;
import p402u2.C11241m;
import p402u2.C11244p;
import p402u2.C11245q;
import p402u2.C11247s;
import p402u2.C11248t;
import p402u2.RunnableC11242n;
import p411v3.C11490a;
import p411v3.C11495c0;
import p411v3.C11499e0;
import p411v3.C11534z;
import p411v3.InterfaceC11492b;
import p411v3.InterfaceC11494c;
import p411v3.InterfaceC11496d;
import p449z7.C12481b;
import p449z7.C12501v;

/* renamed from: k2.t */
/* loaded from: classes3.dex */
public class C8991t implements InterfaceC7169m, InterfaceC1738j, InterfaceC10759k, InterfaceC11135b, InterfaceC5621d, InterfaceC1745q, InterfaceC11492b {

    /* renamed from: m */
    public final /* synthetic */ int f37637m;

    /* renamed from: n */
    public final Object f37638n;

    /* renamed from: o */
    public Object f37639o;

    public /* synthetic */ C8991t(Object obj, int i8, Object obj2) {
        this.f37637m = i8;
        this.f37638n = obj;
        this.f37639o = obj2;
    }

    /* renamed from: H */
    public static C8991t m15086H(WindowInsetsAnimation.Bounds bounds) {
        return new C8991t(bounds);
    }

    /* renamed from: A */
    public void m15087A(String str, String str2) {
        AbstractC5444k.m9028h(str2, "value");
        ((ArrayList) this.f37638n).add(C12481b.m19747c(0, 0, 91, str, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false));
        ((ArrayList) this.f37639o).add(C12481b.m19747c(0, 0, 91, str2, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false));
    }

    @Override // p072I2.InterfaceC1745q
    /* renamed from: B */
    public InterfaceC1724I mo233B(int i8, int i9) {
        return (C0086o0) this.f37638n;
    }

    /* renamed from: C */
    public C12501v m15088C() {
        return new C12501v((ArrayList) this.f37638n, (ArrayList) this.f37639o);
    }

    /* renamed from: D */
    public void m15089D(C7541b c7541b) {
        C11231c c11231c;
        C11222A c11222a = C11222A.f47670c;
        String str = (String) ((C11225D) c7541b.f31040n).f47689a.get("range");
        C11240l c11240l = (C11240l) this.f37639o;
        if (str != null) {
            try {
                c11222a = C11222A.m18435a(str);
            } catch (C4670V e3) {
                c11240l.f47788m.m16621R("SDP format error.", e3);
                return;
            }
        }
        Uri uri = c11240l.f47795t;
        AbstractC8367u.m13979g(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i8 = 0;
        int i9 = 0;
        while (true) {
            C8354n0 c8354n0 = ((C11225D) c7541b.f31040n).f47690b;
            if (i8 < c8354n0.f35982p) {
                c11231c = (C11231c) c8354n0.get(i8);
                String m11774B = AbstractC6581D.m11774B(c11231c.f47733j.f47721b);
                m11774B.getClass();
                switch (m11774B) {
                    case "MPEG4-GENERIC":
                    case "L8":
                    case "AC3":
                    case "AMR":
                    case "L16":
                    case "VP8":
                    case "VP9":
                    case "H264":
                    case "H265":
                    case "OPUS":
                    case "PCMA":
                    case "PCMU":
                    case "MP4A-LATM":
                    case "AMR-WB":
                    case "MP4V-ES":
                    case "H263-1998":
                    case "H263-2000":
                        C11248t c11248t = new C11248t((C11241m) c7541b.f31039m, c11231c, uri);
                        int i10 = i9 + 1;
                        int m13903g = AbstractC8312K.m13903g(objArr.length, i10);
                        if (m13903g > objArr.length) {
                            objArr = Arrays.copyOf(objArr, m13903g);
                        }
                        objArr[i9] = c11248t;
                        i9 = i10;
                        break;
                }
                i8++;
            } else {
                C8354n0 m13920n = AbstractC8318Q.m13920n(i9, objArr);
                boolean isEmpty = m13920n.isEmpty();
                C10375b c10375b = c11240l.f47788m;
                if (isEmpty) {
                    c10375b.m16621R("No playable track.", null);
                    return;
                }
                c10375b.getClass();
                int i11 = 0;
                while (true) {
                    int i12 = m13920n.f35982p;
                    C11245q c11245q = (C11245q) c10375b.f44270n;
                    if (i11 >= i12) {
                        C10375b c10375b2 = c11245q.f47829s;
                        long j8 = c11222a.f47672a;
                        long j9 = c11222a.f47673b;
                        long m9277V = AbstractC5617G.m9277V(j9 - j8);
                        C11247s c11247s = (C11247s) c10375b2.f44270n;
                        c11247s.f47843x = m9277V;
                        c11247s.f47844y = !(j9 == -9223372036854775807L);
                        c11247s.f47845z = j9 == -9223372036854775807L;
                        c11247s.f47837A = false;
                        c11247s.m18461z();
                        c11240l.f47784B = true;
                        return;
                    }
                    C11244p c11244p = new C11244p(c11245q, (C11248t) m13920n.get(i11), i11, c11245q.f47830t);
                    c11245q.f47827q.add(c11244p);
                    c11244p.f47810b.m1599f(c11244p.f47809a.f47806b, c11245q.f47825o, 0);
                    i11++;
                }
            }
        }
    }

    /* renamed from: E */
    public void m15090E() {
        C11240l c11240l = (C11240l) this.f37639o;
        AbstractC3489c.m6426F(c11240l.f47783A == 2);
        c11240l.f47783A = 1;
        c11240l.f47786D = false;
        long j8 = c11240l.f47787E;
        if (j8 != -9223372036854775807L) {
            c11240l.m18451l(AbstractC5617G.m9307m0(j8));
        }
    }

    /* renamed from: F */
    public void m15091F(C10682g c10682g) {
        int i8 = c10682g.f45506b;
        ExecutorC10553c executorC10553c = (ExecutorC10553c) this.f37639o;
        C5179E c5179e = (C5179E) this.f37638n;
        if (i8 != 0) {
            executorC10553c.execute(new RunnableC1948t(c5179e, i8, 2));
        } else {
            executorC10553c.execute(new RunnableC10201z(c5179e, 18, c10682g.f45505a));
        }
    }

    /* renamed from: G */
    public WindowInsetsAnimation.Bounds m15092G() {
        AbstractC1202I.m2452B();
        return AbstractC1202I.m2464j(((C10110b) this.f37638n).m16173d(), ((C10110b) this.f37639o).m16173d());
    }

    @Override // p379r2.InterfaceC10759k
    /* renamed from: a */
    public void mo7301a() {
        C10127h c10127h = (C10127h) this.f37639o;
        MediaCodec mediaCodec = (MediaCodec) this.f37638n;
        try {
            int i8 = Build.VERSION.SDK_INT;
            if (i8 >= 30 && i8 < 33) {
                mediaCodec.stop();
            }
            if (i8 >= 35 && c10127h != null) {
                c10127h.m16224E(mediaCodec);
            }
            mediaCodec.release();
        } catch (Throwable th) {
            if (Build.VERSION.SDK_INT >= 35 && c10127h != null) {
                c10127h.m16224E(mediaCodec);
            }
            mediaCodec.release();
            throw th;
        }
    }

    @Override // p379r2.InterfaceC10759k
    /* renamed from: b */
    public void mo7302b(int i8, int i9, int i10, long j8) {
        ((MediaCodec) this.f37638n).queueInputBuffer(i8, 0, i9, j8, i10);
    }

    @Override // p271f3.InterfaceC7169m
    /* renamed from: c */
    public /* synthetic */ void mo207c() {
    }

    @Override // p379r2.InterfaceC10759k
    /* renamed from: d */
    public void mo7303d(Bundle bundle) {
        ((MediaCodec) this.f37638n).setParameters(bundle);
    }

    @Override // p379r2.InterfaceC10759k
    /* renamed from: e */
    public void mo7304e(int i8, C6935b c6935b, long j8, int i9) {
        ((MediaCodec) this.f37638n).queueSecureInputBuffer(i8, 0, c6935b.f27782i, j8, i9);
    }

    @Override // p379r2.InterfaceC10759k
    /* renamed from: f */
    public int mo7305f(MediaCodec.BufferInfo bufferInfo) {
        int dequeueOutputBuffer;
        do {
            dequeueOutputBuffer = ((MediaCodec) this.f37638n).dequeueOutputBuffer(bufferInfo, 0L);
        } while (dequeueOutputBuffer == -3);
        return dequeueOutputBuffer;
    }

    @Override // p379r2.InterfaceC10759k
    public void flush() {
        ((MediaCodec) this.f37638n).flush();
    }

    @Override // p379r2.InterfaceC10759k
    /* renamed from: g */
    public void mo7306g(int i8) {
        ((MediaCodec) this.f37638n).releaseOutputBuffer(i8, false);
    }

    @Override // p033D6.InterfaceC0639a
    public Object get() {
        return new C10796f((Context) ((C11136c) this.f37638n).f47413m, (C10794d) ((C10795e) this.f37639o).get());
    }

    @Override // p379r2.InterfaceC10759k
    /* renamed from: h */
    public void mo7307h(int i8) {
        ((MediaCodec) this.f37638n).setVideoScalingMode(i8);
    }

    @Override // p072I2.InterfaceC1745q
    /* renamed from: i */
    public void mo243i() {
        C11245q c11245q = (C11245q) this.f37639o;
        c11245q.f47824n.post(new RunnableC11242n(c11245q, 0));
    }

    @Override // p271f3.InterfaceC7169m
    /* renamed from: j */
    public /* synthetic */ InterfaceC7160d mo214j(byte[] bArr, int i8, int i9) {
        return AbstractC7166j.m12509c(this, bArr, i9);
    }

    @Override // p379r2.InterfaceC10759k
    /* renamed from: k */
    public MediaFormat mo7309k() {
        return ((MediaCodec) this.f37638n).getOutputFormat();
    }

    /* JADX WARN: Code restructure failed: missing block: B:194:0x03a0, code lost:
    
        r0.addAll(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x0114, code lost:
    
        if (")".equals(p353o3.C10340a.m16561b(r8, r11)) == false) goto L36;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v42 */
    /* JADX WARN: Type inference failed for: r3v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v8 */
    @Override // p271f3.InterfaceC7169m
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo216l(byte[] bArr, int i8, int i9, C7168l c7168l, InterfaceC5627j interfaceC5627j) {
        C10342c c10342c;
        String str;
        String str2;
        String sb;
        char c6;
        int i10;
        C8991t c8991t = this;
        int i11 = 2;
        boolean z8 = false;
        int i12 = -1;
        int i13 = 1;
        C5642y c5642y = (C5642y) c8991t.f37638n;
        c5642y.m9406L(i8 + i9, bArr);
        c5642y.m9408N(i8);
        ArrayList arrayList = new ArrayList();
        try {
            AbstractC10348i.m16575d(c5642y);
            while (!TextUtils.isEmpty(c5642y.m9421o(StandardCharsets.UTF_8))) {
            }
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                int i14 = -1;
                int i15 = 0;
                while (i14 == i12) {
                    i15 = c5642y.f22536b;
                    String m9421o = c5642y.m9421o(StandardCharsets.UTF_8);
                    i14 = m9421o == null ? 0 : "STYLE".equals(m9421o) ? 2 : m9421o.startsWith("NOTE") ? 1 : 3;
                }
                c5642y.m9408N(i15);
                if (i14 == 0) {
                    AbstractC6463r.m11177K(new C10127h(arrayList2), c7168l, interfaceC5627j);
                    return;
                }
                if (i14 == i13) {
                    while (!TextUtils.isEmpty(c5642y.m9421o(StandardCharsets.UTF_8))) {
                    }
                } else {
                    String str3 = null;
                    if (i14 == i11) {
                        if (!arrayList2.isEmpty()) {
                            throw new IllegalArgumentException("A style block was found after the first cue.");
                        }
                        c5642y.m9421o(StandardCharsets.UTF_8);
                        C10340a c10340a = (C10340a) c8991t.f37639o;
                        StringBuilder sb2 = c10340a.f44152b;
                        sb2.setLength(z8 ? 1 : 0);
                        int i16 = c5642y.f22536b;
                        while (!TextUtils.isEmpty(c5642y.m9421o(StandardCharsets.UTF_8))) {
                        }
                        byte[] bArr2 = c5642y.f22535a;
                        int i17 = c5642y.f22536b;
                        C5642y c5642y2 = c10340a.f44151a;
                        c5642y2.m9406L(i17, bArr2);
                        c5642y2.m9408N(i16);
                        ArrayList arrayList3 = new ArrayList();
                        ?? r3 = z8;
                        while (true) {
                            C10340a.m16562c(c5642y2);
                            if (c5642y2.m9410a() >= 5 && "::cue".equals(c5642y2.m9432z(5, StandardCharsets.UTF_8))) {
                                int i18 = c5642y2.f22536b;
                                String m16561b = C10340a.m16561b(c5642y2, sb2);
                                if (m16561b != null) {
                                    if ("{".equals(m16561b)) {
                                        c5642y2.m9408N(i18);
                                        str2 = "";
                                    } else {
                                        if ("(".equals(m16561b)) {
                                            int i19 = c5642y2.f22536b;
                                            int i20 = c5642y2.f22537c;
                                            boolean z9 = false;
                                            while (i19 < i20 && !z9) {
                                                int i21 = i19 + 1;
                                                z9 = ((char) c5642y2.f22535a[i19]) == ')';
                                                i19 = i21;
                                            }
                                            str = c5642y2.m9432z((i19 + i12) - c5642y2.f22536b, StandardCharsets.UTF_8).trim();
                                        } else {
                                            str = str3;
                                        }
                                        str2 = str;
                                    }
                                    if (str2 == 0 && "{".equals(C10340a.m16561b(c5642y2, sb2))) {
                                        C10341b c10341b = new C10341b();
                                        c10341b.f44153a = "";
                                        c10341b.f44154b = "";
                                        c10341b.f44155c = Collections.EMPTY_SET;
                                        c10341b.f44156d = "";
                                        c10341b.f44157e = str3;
                                        c10341b.f44159g = r3;
                                        c10341b.f44161i = r3;
                                        c10341b.f44162j = i12;
                                        c10341b.f44163k = i12;
                                        c10341b.f44164l = i12;
                                        c10341b.f44165m = i12;
                                        c10341b.f44166n = i12;
                                        c10341b.f44168p = i12;
                                        c10341b.f44169q = r3;
                                        if (!str2.isEmpty()) {
                                            int indexOf = str2.indexOf(91);
                                            String str4 = str2;
                                            if (indexOf != i12) {
                                                Matcher matcher = C10340a.f44149c.matcher(str2.substring(indexOf));
                                                if (matcher.matches()) {
                                                    String group = matcher.group(i13);
                                                    group.getClass();
                                                    c10341b.f44156d = group;
                                                }
                                                str4 = str2.substring(r3, indexOf);
                                            }
                                            String str5 = AbstractC5617G.f22445a;
                                            String[] split = str4.split("\\.", i12);
                                            String str6 = split[r3];
                                            int indexOf2 = str6.indexOf(35);
                                            if (indexOf2 != i12) {
                                                c10341b.f44154b = str6.substring(r3, indexOf2);
                                                c10341b.f44153a = str6.substring(indexOf2 + i13);
                                            } else {
                                                c10341b.f44154b = str6;
                                            }
                                            if (split.length > i13) {
                                                int length = split.length;
                                                AbstractC3489c.m6489z(length <= split.length);
                                                c10341b.f44155c = new HashSet(Arrays.asList((String[]) Arrays.copyOfRange(split, i13, length)));
                                            }
                                        }
                                        String str7 = str3;
                                        boolean z10 = false;
                                        while (!z10) {
                                            int i22 = c5642y2.f22536b;
                                            str7 = C10340a.m16561b(c5642y2, sb2);
                                            boolean z11 = str7 == null || "}".equals(str7);
                                            if (!z11) {
                                                c5642y2.m9408N(i22);
                                                C10340a.m16562c(c5642y2);
                                                String m16560a = C10340a.m16560a(c5642y2, sb2);
                                                if (!m16560a.isEmpty() && ":".equals(C10340a.m16561b(c5642y2, sb2))) {
                                                    C10340a.m16562c(c5642y2);
                                                    StringBuilder sb3 = new StringBuilder();
                                                    boolean z12 = false;
                                                    while (true) {
                                                        if (z12) {
                                                            sb = sb3.toString();
                                                        } else {
                                                            int i23 = c5642y2.f22536b;
                                                            String m16561b2 = C10340a.m16561b(c5642y2, sb2);
                                                            if (m16561b2 == null) {
                                                                sb = null;
                                                            } else if ("}".equals(m16561b2) || ";".equals(m16561b2)) {
                                                                c5642y2.m9408N(i23);
                                                                z12 = true;
                                                            } else {
                                                                sb3.append(m16561b2);
                                                            }
                                                        }
                                                    }
                                                    if (sb != null && !sb.isEmpty()) {
                                                        int i24 = c5642y2.f22536b;
                                                        String m16561b3 = C10340a.m16561b(c5642y2, sb2);
                                                        if (!";".equals(m16561b3)) {
                                                            if ("}".equals(m16561b3)) {
                                                                c5642y2.m9408N(i24);
                                                            }
                                                        }
                                                        if ("color".equals(m16560a)) {
                                                            c10341b.f44158f = AbstractC5624g.m9370a(sb, true);
                                                            c10341b.f44159g = true;
                                                        } else if ("background-color".equals(m16560a)) {
                                                            c10341b.f44160h = AbstractC5624g.m9370a(sb, true);
                                                            c10341b.f44161i = true;
                                                        } else {
                                                            if ("ruby-position".equals(m16560a)) {
                                                                if ("over".equals(sb)) {
                                                                    c10341b.f44168p = 1;
                                                                } else if ("under".equals(sb)) {
                                                                    c10341b.f44168p = 2;
                                                                }
                                                            } else if ("text-combine-upright".equals(m16560a)) {
                                                                c10341b.f44169q = "all".equals(sb) || sb.startsWith("digits");
                                                            } else if ("text-decoration".equals(m16560a)) {
                                                                if ("underline".equals(sb)) {
                                                                    c10341b.f44163k = 1;
                                                                }
                                                            } else if ("font-family".equals(m16560a)) {
                                                                c10341b.f44157e = AbstractC6581D.m11801z(sb);
                                                            } else if ("font-weight".equals(m16560a)) {
                                                                if ("bold".equals(sb)) {
                                                                    c10341b.f44164l = 1;
                                                                }
                                                            } else if ("font-style".equals(m16560a)) {
                                                                if ("italic".equals(sb)) {
                                                                    c10341b.f44165m = 1;
                                                                }
                                                            } else if ("font-size".equals(m16560a)) {
                                                                Matcher matcher2 = C10340a.f44150d.matcher(AbstractC6581D.m11801z(sb));
                                                                if (matcher2.matches()) {
                                                                    String group2 = matcher2.group(2);
                                                                    group2.getClass();
                                                                    switch (group2.hashCode()) {
                                                                        case 37:
                                                                            if (group2.equals("%")) {
                                                                                c6 = 0;
                                                                                break;
                                                                            }
                                                                            break;
                                                                        case 3240:
                                                                            if (group2.equals("em")) {
                                                                                c6 = 1;
                                                                                break;
                                                                            }
                                                                            break;
                                                                        case 3592:
                                                                            if (group2.equals("px")) {
                                                                                c6 = 2;
                                                                                break;
                                                                            }
                                                                            break;
                                                                    }
                                                                    c6 = 65535;
                                                                    switch (c6) {
                                                                        case 0:
                                                                            i10 = 1;
                                                                            c10341b.f44166n = 3;
                                                                            break;
                                                                        case 1:
                                                                            i10 = 1;
                                                                            c10341b.f44166n = 2;
                                                                            break;
                                                                        case 2:
                                                                            i10 = 1;
                                                                            c10341b.f44166n = 1;
                                                                            break;
                                                                        default:
                                                                            throw new IllegalStateException();
                                                                    }
                                                                    String group3 = matcher2.group(i10);
                                                                    group3.getClass();
                                                                    c10341b.f44167o = Float.parseFloat(group3);
                                                                } else {
                                                                    AbstractC5622e.m9364k("WebvttCssParser", "Invalid font-size: '" + sb + "'.");
                                                                }
                                                            }
                                                            z10 = z11;
                                                        }
                                                        z10 = z11;
                                                    }
                                                }
                                            }
                                            z10 = z11;
                                        }
                                        if ("}".equals(str7)) {
                                            arrayList3.add(c10341b);
                                        }
                                        r3 = 0;
                                        i12 = -1;
                                        i13 = 1;
                                        str3 = null;
                                    }
                                }
                            }
                            str2 = str3;
                            if (str2 == 0) {
                            }
                        }
                    } else if (i14 == 3) {
                        Pattern pattern = AbstractC10347h.f44193a;
                        Charset charset = StandardCharsets.UTF_8;
                        String m9421o2 = c5642y.m9421o(charset);
                        if (m9421o2 == null) {
                            c10342c = null;
                        } else {
                            Pattern pattern2 = AbstractC10347h.f44193a;
                            Matcher matcher3 = pattern2.matcher(m9421o2);
                            if (matcher3.matches()) {
                                c10342c = AbstractC10347h.m16568d(null, matcher3, c5642y, arrayList);
                            } else {
                                c10342c = null;
                                String m9421o3 = c5642y.m9421o(charset);
                                if (m9421o3 != null) {
                                    Matcher matcher4 = pattern2.matcher(m9421o3);
                                    if (matcher4.matches()) {
                                        c10342c = AbstractC10347h.m16568d(m9421o2.trim(), matcher4, c5642y, arrayList);
                                    }
                                }
                            }
                        }
                        if (c10342c != null) {
                            arrayList2.add(c10342c);
                        }
                    }
                    c8991t = this;
                    i11 = 2;
                    z8 = false;
                    i12 = -1;
                    i13 = 1;
                }
            }
        } catch (C4670V e3) {
            throw new IllegalArgumentException(e3);
        }
    }

    @Override // p379r2.InterfaceC10759k
    /* renamed from: m */
    public void mo7311m(C1229n c1229n, Handler handler) {
        ((MediaCodec) this.f37638n).setOnFrameRenderedListener(new C10750b(this, c1229n, 1), handler);
    }

    @Override // p379r2.InterfaceC10759k
    /* renamed from: n */
    public void mo7312n() {
        ((MediaCodec) this.f37638n).detachOutputSurface();
    }

    @Override // p379r2.InterfaceC10759k
    /* renamed from: o */
    public ByteBuffer mo7313o(int i8) {
        return ((MediaCodec) this.f37638n).getInputBuffer(i8);
    }

    @Override // p072I2.InterfaceC1738j
    /* renamed from: p */
    public C1737i mo118p(C1740l c1740l, long j8) {
        long j9 = c1740l.f6224p;
        int min = (int) Math.min(20000L, c1740l.f6223o - j9);
        C5642y c5642y = (C5642y) this.f37639o;
        c5642y.m9405K(min);
        c1740l.mo1735F(c5642y.f22535a, 0, min, false);
        int i8 = -1;
        long j10 = -9223372036854775807L;
        int i9 = -1;
        while (c5642y.m9410a() >= 4) {
            if (C3167a.m5543a(c5642y.f22536b, c5642y.f22535a) != 442) {
                c5642y.m9409O(1);
            } else {
                c5642y.m9409O(4);
                long m17131c = C10610x.m17131c(c5642y);
                if (m17131c != -9223372036854775807L) {
                    long m9249b = ((C5615E) this.f37638n).m9249b(m17131c);
                    if (m9249b > j8) {
                        return j10 == -9223372036854775807L ? new C1737i(-1, m9249b, j9) : new C1737i(0, -9223372036854775807L, j9 + i9);
                    }
                    if (m9249b + 100000 > j8) {
                        return new C1737i(0, -9223372036854775807L, j9 + c5642y.f22536b);
                    }
                    j10 = m9249b;
                    i9 = c5642y.f22536b;
                }
                int i10 = c5642y.f22537c;
                if (c5642y.m9410a() >= 10) {
                    c5642y.m9409O(9);
                    int m9396B = c5642y.m9396B() & 7;
                    if (c5642y.m9410a() >= m9396B) {
                        c5642y.m9409O(m9396B);
                        if (c5642y.m9410a() >= 4) {
                            if (C3167a.m5543a(c5642y.f22536b, c5642y.f22535a) == 443) {
                                c5642y.m9409O(4);
                                int m9402H = c5642y.m9402H();
                                if (c5642y.m9410a() < m9402H) {
                                    c5642y.m9408N(i10);
                                } else {
                                    c5642y.m9409O(m9402H);
                                }
                            }
                            while (true) {
                                if (c5642y.m9410a() < 4) {
                                    break;
                                }
                                int m5543a = C3167a.m5543a(c5642y.f22536b, c5642y.f22535a);
                                if (m5543a == 442 || m5543a == 441 || (m5543a >>> 8) != 1) {
                                    break;
                                }
                                c5642y.m9409O(4);
                                if (c5642y.m9410a() < 2) {
                                    c5642y.m9408N(i10);
                                    break;
                                }
                                c5642y.m9408N(Math.min(c5642y.f22537c, c5642y.f22536b + c5642y.m9402H()));
                            }
                        } else {
                            c5642y.m9408N(i10);
                        }
                    } else {
                        c5642y.m9408N(i10);
                    }
                } else {
                    c5642y.m9408N(i10);
                }
                i8 = c5642y.f22536b;
            }
        }
        return j10 != -9223372036854775807L ? new C1737i(-2, j10, j9 + i8) : C1737i.f6211d;
    }

    @Override // p379r2.InterfaceC10759k
    /* renamed from: q */
    public void mo7314q(Surface surface) {
        ((MediaCodec) this.f37638n).setOutputSurface(surface);
    }

    @Override // p199X1.InterfaceC5621d
    /* renamed from: r */
    public InterfaceFutureC10167G mo1248r(byte[] bArr) {
        byte[] bArr2;
        C10127h c10127h = (C10127h) this.f37639o;
        if (c10127h == null || (bArr2 = (byte[]) c10127h.f43374n) == null || !Arrays.equals(bArr2, bArr)) {
            InterfaceFutureC10167G mo1248r = ((C5885i) this.f37638n).mo1248r(bArr);
            this.f37639o = new C10127h(bArr, mo1248r);
            return mo1248r;
        }
        InterfaceFutureC10167G interfaceFutureC10167G = (InterfaceFutureC10167G) ((C10127h) this.f37639o).f43376p;
        AbstractC3489c.m6427G(interfaceFutureC10167G);
        return interfaceFutureC10167G;
    }

    @Override // p379r2.InterfaceC10759k
    /* renamed from: s */
    public /* synthetic */ boolean mo7316s(C10375b c10375b) {
        return false;
    }

    @Override // p379r2.InterfaceC10759k
    /* renamed from: t */
    public ByteBuffer mo7317t(int i8) {
        return ((MediaCodec) this.f37638n).getOutputBuffer(i8);
    }

    public String toString() {
        switch (this.f37637m) {
            case 0:
                return ((String) this.f37638n) + ", " + ((String) this.f37639o);
            case 7:
                return "Bounds{lower=" + ((C10110b) this.f37638n) + " upper=" + ((C10110b) this.f37639o) + "}";
            default:
                return super.toString();
        }
    }

    @Override // p411v3.InterfaceC11492b
    /* renamed from: u */
    public InterfaceC11496d mo322u(C11534z c11534z, Looper looper, InterfaceC11494c interfaceC11494c, C11490a c11490a) {
        if (!C11534z.m18809c(c11534z.f49111a)) {
            return ((InterfaceC11492b) this.f37638n).mo322u(c11534z, looper, interfaceC11494c, c11490a);
        }
        return new C11495c0((C11499e0) this.f37639o, c11534z.f49114d);
    }

    @Override // p271f3.InterfaceC7169m
    /* renamed from: v */
    public int mo226v() {
        return 1;
    }

    @Override // p379r2.InterfaceC10759k
    /* renamed from: w */
    public void mo7319w(int i8, long j8) {
        ((MediaCodec) this.f37638n).releaseOutputBuffer(i8, j8);
    }

    @Override // p379r2.InterfaceC10759k
    /* renamed from: x */
    public int mo7320x() {
        return ((MediaCodec) this.f37638n).dequeueInputBuffer(0L);
    }

    @Override // p072I2.InterfaceC1738j
    /* renamed from: y */
    public void mo127y() {
        byte[] bArr = AbstractC5617G.f22446b;
        C5642y c5642y = (C5642y) this.f37639o;
        c5642y.getClass();
        c5642y.m9406L(bArr.length, bArr);
    }

    @Override // p199X1.InterfaceC5621d
    /* renamed from: z */
    public InterfaceFutureC10167G mo1253z(C4665P c4665p) {
        Uri uri;
        byte[] bArr = c4665p.f18219k;
        if (bArr != null) {
            return mo1248r(bArr);
        }
        Uri uri2 = c4665p.f18221m;
        if (uri2 == null) {
            return null;
        }
        C10127h c10127h = (C10127h) this.f37639o;
        if (c10127h == null || (uri = (Uri) c10127h.f43375o) == null || !uri.equals(uri2)) {
            InterfaceFutureC10167G m9746a = ((C5885i) this.f37638n).m9746a(uri2);
            this.f37639o = new C10127h(uri2, m9746a);
            return m9746a;
        }
        InterfaceFutureC10167G interfaceFutureC10167G = (InterfaceFutureC10167G) ((C10127h) this.f37639o).f43376p;
        AbstractC3489c.m6427G(interfaceFutureC10167G);
        return interfaceFutureC10167G;
    }

    public /* synthetic */ C8991t(Object obj, boolean z8, Object obj2, int i8) {
        this.f37637m = i8;
        this.f37639o = obj;
        this.f37638n = obj2;
    }

    public C8991t(C5885i c5885i) {
        this.f37637m = 8;
        this.f37638n = c5885i;
    }

    public C8991t(int i8) {
        this.f37637m = i8;
        switch (i8) {
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                this.f37638n = new ArrayList();
                this.f37639o = new ArrayList();
                break;
            default:
                this.f37638n = new C5642y();
                this.f37639o = new C10340a();
                break;
        }
    }

    public C8991t(C5615E c5615e) {
        this.f37637m = 3;
        this.f37638n = c5615e;
        this.f37639o = new C5642y();
    }

    public C8991t(List list) {
        this.f37637m = 1;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            C9352m4 c9352m4 = C9352m4.f39410a;
            String m15557c = C9352m4.m15557c(((C9142Q3) obj).f38409c);
            Object obj2 = linkedHashMap.get(m15557c);
            if (obj2 == null) {
                obj2 = AbstractC5147m.m8453x(m15557c, linkedHashMap);
            }
            ((List) obj2).add(obj);
        }
        this.f37638n = linkedHashMap;
        C1329g c1329g = new C1329g();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C9142Q3 c9142q3 = (C9142Q3) it.next();
            for (String str : c9142q3.f38416j) {
                Object obj3 = c1329g.get(str);
                if (obj3 == null) {
                    obj3 = new ArrayList();
                    c1329g.put(str, obj3);
                }
                ((List) obj3).add(c9142q3);
            }
        }
        this.f37639o = c1329g.m2804c();
    }

    @Override // p072I2.InterfaceC1745q
    /* renamed from: K */
    public void mo239K(InterfaceC1718C interfaceC1718C) {
    }

    public C8991t(MediaCodec mediaCodec, C10127h c10127h) {
        boolean addMediaCodec;
        this.f37637m = 5;
        this.f37638n = mediaCodec;
        this.f37639o = c10127h;
        if (Build.VERSION.SDK_INT < 35 || c10127h == null) {
            return;
        }
        LoudnessCodecController loudnessCodecController = (LoudnessCodecController) c10127h.f43376p;
        if (loudnessCodecController != null) {
            addMediaCodec = loudnessCodecController.addMediaCodec(mediaCodec);
            if (!addMediaCodec) {
                return;
            }
        }
        AbstractC3489c.m6426F(((HashSet) c10127h.f43374n).add(mediaCodec));
    }

    public C8991t(WindowInsetsAnimation.Bounds bounds) {
        Insets lowerBound;
        Insets upperBound;
        this.f37637m = 7;
        lowerBound = bounds.getLowerBound();
        this.f37638n = C10110b.m16172c(lowerBound);
        upperBound = bounds.getUpperBound();
        this.f37639o = C10110b.m16172c(upperBound);
    }

    public C8991t(C11240l c11240l) {
        this.f37637m = 9;
        this.f37639o = c11240l;
        this.f37638n = AbstractC5617G.m9308n(null);
    }

    public C8991t(IBinder iBinder, Bundle bundle) {
        this.f37637m = 11;
        this.f37638n = new Messenger(iBinder);
        this.f37639o = bundle;
    }
}
