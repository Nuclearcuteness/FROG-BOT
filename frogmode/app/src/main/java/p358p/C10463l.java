package p358p;

import android.content.Intent;
import android.graphics.Bitmap;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.view.Surface;
import com.google.android.gms.internal.cast.AbstractC6577C;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executors;
import p029D2.C0581v;
import p029D2.C0584y;
import p029D2.InterfaceC0582w;
import p029D2.InterfaceC0583x;
import p037E2.InterfaceC0722d;
import p037E2.InterfaceC0736r;
import p101L5.C2967i;
import p118N5.ExecutorC3194n;
import p134P5.C3540c;
import p172U1.AbstractC4686f0;
import p181V1.AbstractC4881d;
import p199X1.AbstractC5617G;
import p247c4.AbstractC6513v;
import p301i6.C8354n0;
import p317k2.C8991t;
import p335m2.C10127h;
import p339m6.C10161A;
import p339m6.C10162B;
import p339m6.C10173M;
import p339m6.InterfaceFutureC10167G;
import p347n5.EnumC10297c;
import p349o.InterfaceC10328x;
import p349o.MenuC10317m;
import p361p2.C10571l;
import p361p2.C10574o;
import p361p2.C10577r;
import p361p2.InterfaceC10578s;
import p363p4.C10615c;
import p363p4.C10616d;
import p363p4.InterfaceC10622j;
import p372q4.InterfaceC10703e;
import p379r2.C10762n;
import p379r2.InterfaceC10758j;
import p379r2.InterfaceC10759k;
import p379r2.InterfaceC10771w;
import p395t2.AbstractC10980c;
import p396t3.C11102p0;
import p396t3.C11108r0;
import p396t3.C11112s1;
import p396t3.C11114t0;
import p396t3.C11120v0;
import p396t3.C11122w;
import p396t3.C11124w1;
import p396t3.InterfaceC11105q0;
import p396t3.InterfaceC11116u;
import p397t5.InterfaceC11135b;
import p402u2.C11227F;
import p402u2.C11228G;
import p402u2.InterfaceC11232d;
import p407v.AbstractC11393r;
import p407v.C11397t;
import p407v.InterfaceC11334F0;
import p429x5.C11891a;
import p429x5.C11892b;
import p429x5.EnumC11894d;

/* renamed from: p.l */
/* loaded from: classes3.dex */
public final class C10463l implements InterfaceC10328x, InterfaceC10578s, InterfaceC10622j, InterfaceC10703e, InterfaceC11135b, InterfaceC10771w, InterfaceC10758j, InterfaceC0582w, InterfaceC11116u, InterfaceC11105q0, InterfaceC11334F0 {

    /* renamed from: m */
    public final /* synthetic */ int f44508m;

    public /* synthetic */ C10463l(int i8) {
        this.f44508m = i8;
    }

    /* renamed from: I */
    public static final float[] m16759I() {
        float[] fArr = C11397t.f48349s;
        if (fArr != null) {
            return fArr;
        }
        float[] fArr2 = new float[91];
        C11397t.f48349s = fArr2;
        return fArr2;
    }

    /* renamed from: K */
    public static final boolean m16760K(double d8, double d9, double d10) {
        return d9 < d10 ? d9 <= d8 && d8 <= d10 : d9 <= d8 || d8 <= d10;
    }

    /* renamed from: N */
    public static MediaCodec m16761N(C3540c c3540c) {
        C10762n c10762n = (C10762n) c3540c.f12843m;
        StringBuilder sb = new StringBuilder("createCodec:");
        String str = c10762n.f45754a;
        sb.append(str);
        Trace.beginSection(sb.toString());
        MediaCodec createByCodecName = MediaCodec.createByCodecName(str);
        Trace.endSection();
        return createByCodecName;
    }

    @Override // p407v.InterfaceC11334F0
    /* renamed from: A */
    public int mo3193A() {
        return 0;
    }

    @Override // p407v.InterfaceC11332E0
    /* renamed from: B */
    public AbstractC11393r mo711B(AbstractC11393r abstractC11393r, AbstractC11393r abstractC11393r2, AbstractC11393r abstractC11393r3) {
        return abstractC11393r3;
    }

    @Override // p379r2.InterfaceC10771w
    /* renamed from: C */
    public boolean mo1225C(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return "secure-playback".equals(str) && "video/avc".equals(str2);
    }

    @Override // p361p2.InterfaceC10578s
    /* renamed from: D */
    public InterfaceC0736r mo13052D(C10574o c10574o, C10571l c10571l) {
        return new C10577r(c10574o, c10571l);
    }

    @Override // p396t3.InterfaceC11116u
    /* renamed from: E */
    public /* synthetic */ void mo16762E() {
    }

    @Override // p379r2.InterfaceC10771w
    /* renamed from: F */
    public boolean mo1226F() {
        return false;
    }

    @Override // p396t3.InterfaceC11105q0
    /* renamed from: G */
    public C10162B mo16763G(C11120v0 c11120v0, C11114t0 c11114t0, AbstractC4686f0 abstractC4686f0) {
        return AbstractC6577C.m11693F(new C11124w1(-6));
    }

    @Override // p396t3.InterfaceC11116u
    /* renamed from: J */
    public /* synthetic */ void mo16764J() {
    }

    /* renamed from: L */
    public InterfaceC11232d m16765L(int i8) {
        switch (this.f44508m) {
            case 10:
                C11227F c11227f = new C11227F();
                c11227f.mo346w(AbstractC6513v.m11397B(i8 * 2));
                return c11227f;
            default:
                C11228G c11228g = new C11228G();
                C11228G c11228g2 = new C11228G();
                try {
                    c11228g.f47709m.mo346w(AbstractC6513v.m11397B(0));
                    int mo18442n = c11228g.mo18442n();
                    boolean z8 = mo18442n % 2 == 0;
                    c11228g2.f47709m.mo346w(AbstractC6513v.m11397B(z8 ? mo18442n + 1 : mo18442n - 1));
                    if (z8) {
                        c11228g.f47710n = c11228g2;
                        return c11228g;
                    }
                    c11228g2.f47710n = c11228g;
                    return c11228g2;
                } catch (IOException e3) {
                    AbstractC4881d.m8105i(c11228g);
                    AbstractC4881d.m8105i(c11228g2);
                    throw e3;
                }
        }
    }

    @Override // p396t3.InterfaceC11116u
    /* renamed from: M */
    public C10162B mo16766M(C11112s1 c11112s1) {
        return AbstractC6577C.m11693F(new C11124w1(-6));
    }

    @Override // p396t3.InterfaceC11116u
    /* renamed from: a */
    public /* synthetic */ void mo16767a() {
    }

    @Override // p407v.InterfaceC11332E0
    /* renamed from: b */
    public /* synthetic */ boolean mo726b() {
        return false;
    }

    @Override // p363p4.InterfaceC10622j
    /* renamed from: c */
    public C10616d mo2033c(C10615c c10615c) {
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004b  */
    @Override // p379r2.InterfaceC10758j
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InterfaceC10759k mo7958d(C3540c c3540c) {
        MediaCodec mediaCodec = null;
        try {
            mediaCodec = m16761N(c3540c);
            Trace.beginSection("configureCodec");
            Surface surface = (Surface) c3540c.f12846p;
            mediaCodec.configure((MediaFormat) c3540c.f12844n, surface, (MediaCrypto) c3540c.f12847q, (surface == null && ((C10762n) c3540c.f12843m).f45761h && Build.VERSION.SDK_INT >= 35) ? 8 : 0);
            Trace.endSection();
            Trace.beginSection("startCodec");
            mediaCodec.start();
            Trace.endSection();
            return new C8991t(mediaCodec, (C10127h) c3540c.f12848r);
        } catch (IOException e3) {
            e = e3;
            if (mediaCodec != null) {
                mediaCodec.release();
            }
            throw e;
        } catch (RuntimeException e8) {
            e = e8;
            if (mediaCodec != null) {
            }
            throw e;
        }
    }

    @Override // p033D6.InterfaceC0639a
    public Object get() {
        switch (this.f44508m) {
            case 4:
                return new ExecutorC3194n(2, Executors.newSingleThreadExecutor());
            default:
                C2967i c2967i = new C2967i(3);
                HashMap hashMap = new HashMap();
                EnumC10297c enumC10297c = EnumC10297c.f43957m;
                Set set = Collections.EMPTY_SET;
                if (set == null) {
                    throw new NullPointerException("Null flags");
                }
                hashMap.put(enumC10297c, new C11892b(30000L, 86400000L, set));
                EnumC10297c enumC10297c2 = EnumC10297c.f43959o;
                if (set == null) {
                    throw new NullPointerException("Null flags");
                }
                hashMap.put(enumC10297c2, new C11892b(1000L, 86400000L, set));
                EnumC10297c enumC10297c3 = EnumC10297c.f43958n;
                if (set == null) {
                    throw new NullPointerException("Null flags");
                }
                Set unmodifiableSet = Collections.unmodifiableSet(new HashSet(Arrays.asList(EnumC11894d.f50277m, EnumC11894d.f50278n)));
                if (unmodifiableSet == null) {
                    throw new NullPointerException("Null flags");
                }
                hashMap.put(enumC10297c3, new C11892b(86400000L, 86400000L, unmodifiableSet));
                if (hashMap.keySet().size() < EnumC10297c.values().length) {
                    throw new IllegalStateException("Not all priorities have been configured");
                }
                new HashMap();
                return new C11891a(c2967i, hashMap);
        }
    }

    @Override // p396t3.InterfaceC11105q0
    /* renamed from: h */
    public C10162B mo16768h(C11120v0 c11120v0, C11114t0 c11114t0, C11112s1 c11112s1, Bundle bundle) {
        return AbstractC6577C.m11693F(new C11124w1(-6));
    }

    @Override // p396t3.InterfaceC11105q0
    /* renamed from: j */
    public /* synthetic */ InterfaceFutureC10167G mo16769j(C11120v0 c11120v0, C11114t0 c11114t0, C8354n0 c8354n0) {
        return AbstractC10980c.m17921b(c8354n0);
    }

    @Override // p379r2.InterfaceC10771w
    /* renamed from: k */
    public MediaCodecInfo mo1241k(int i8) {
        return MediaCodecList.getCodecInfoAt(i8);
    }

    @Override // p029D2.InterfaceC0582w
    /* renamed from: l */
    public InterfaceC0583x[] mo1431l(C0581v[] c0581vArr, InterfaceC0722d interfaceC0722d) {
        InterfaceC0583x[] interfaceC0583xArr = new InterfaceC0583x[c0581vArr.length];
        for (int i8 = 0; i8 < c0581vArr.length; i8++) {
            C0581v c0581v = c0581vArr[i8];
            interfaceC0583xArr[i8] = c0581v == null ? null : new C0584y(1, c0581v.f2092a, c0581v.f2093b);
        }
        return interfaceC0583xArr;
    }

    @Override // p372q4.InterfaceC10703e
    /* renamed from: m */
    public boolean mo11299m() {
        return true;
    }

    @Override // p407v.InterfaceC11332E0
    /* renamed from: n */
    public AbstractC11393r mo736n(long j8, AbstractC11393r abstractC11393r, AbstractC11393r abstractC11393r2, AbstractC11393r abstractC11393r3) {
        return j8 < ((long) 0) * 1000000 ? abstractC11393r : abstractC11393r2;
    }

    @Override // p407v.InterfaceC11334F0
    /* renamed from: o */
    public int mo3194o() {
        return 0;
    }

    @Override // p396t3.InterfaceC11105q0
    /* renamed from: p */
    public C11108r0 mo16770p(C11120v0 c11120v0, C11114t0 c11114t0) {
        return new C11108r0(C11108r0.f47277e, C11108r0.f47278f, null, null);
    }

    @Override // p396t3.InterfaceC11105q0
    /* renamed from: q */
    public /* synthetic */ boolean mo16771q(C11120v0 c11120v0, C11114t0 c11114t0, Intent intent) {
        return false;
    }

    @Override // p396t3.InterfaceC11105q0
    /* renamed from: r */
    public C10173M mo16772r(C11120v0 c11120v0, C11114t0 c11114t0, C8354n0 c8354n0, int i8, long j8) {
        return AbstractC5617G.m9305l0(mo16769j(c11120v0, c11114t0, c8354n0), new C11102p0(i8, j8));
    }

    @Override // p379r2.InterfaceC10771w
    /* renamed from: s */
    public boolean mo1249s(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return false;
    }

    @Override // p396t3.InterfaceC11105q0
    /* renamed from: t */
    public C10161A mo16773t(C11120v0 c11120v0, C11114t0 c11114t0) {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException();
        C10161A c10161a = new C10161A();
        c10161a.m16291o(unsupportedOperationException);
        return c10161a;
    }

    @Override // p379r2.InterfaceC10771w
    /* renamed from: u */
    public int mo1251u() {
        return MediaCodecList.getCodecCount();
    }

    @Override // p349o.InterfaceC10328x
    /* renamed from: v */
    public boolean mo14705v(MenuC10317m menuC10317m) {
        return false;
    }

    @Override // p396t3.InterfaceC11116u
    /* renamed from: w */
    public C10162B mo16774w(C11122w c11122w, List list) {
        return AbstractC6577C.m11693F(new C11124w1(-6));
    }

    @Override // p396t3.InterfaceC11105q0
    /* renamed from: x */
    public C10162B mo16775x(C11120v0 c11120v0, C11114t0 c11114t0, String str, AbstractC4686f0 abstractC4686f0) {
        return AbstractC6577C.m11693F(new C11124w1(-6));
    }

    @Override // p407v.InterfaceC11332E0
    /* renamed from: y */
    public long mo746y(AbstractC11393r abstractC11393r, AbstractC11393r abstractC11393r2, AbstractC11393r abstractC11393r3) {
        return 0 * 1000000;
    }

    @Override // p361p2.InterfaceC10578s
    /* renamed from: z */
    public InterfaceC0736r mo13067z() {
        return new C10577r();
    }

    @Override // p363p4.InterfaceC10622j
    /* renamed from: g */
    public void mo2037g() {
    }

    @Override // p372q4.InterfaceC10703e
    public void shutdown() {
    }

    @Override // p363p4.InterfaceC10622j
    /* renamed from: f */
    public void mo2036f(int i8) {
    }

    @Override // p349o.InterfaceC10328x
    /* renamed from: e */
    public void mo14704e(MenuC10317m menuC10317m, boolean z8) {
    }

    @Override // p407v.InterfaceC11332E0
    /* renamed from: H */
    public AbstractC11393r mo716H(long j8, AbstractC11393r abstractC11393r, AbstractC11393r abstractC11393r2, AbstractC11393r abstractC11393r3) {
        return abstractC11393r3;
    }

    @Override // p363p4.InterfaceC10622j
    /* renamed from: i */
    public void mo2039i(C10615c c10615c, Bitmap bitmap, Map map, int i8) {
    }
}
