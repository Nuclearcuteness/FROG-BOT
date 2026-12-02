package p335m2;

import android.content.ClipDescription;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.media.AudioAttributes;
import android.media.LoudnessCodecController;
import android.media.MediaCodec;
import android.media.metrics.LogSessionId;
import android.net.Uri;
import android.support.v4.media.session.C6057u;
import android.support.v4.media.session.C6062z;
import android.util.AttributeSet;
import android.util.TypedValue;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;
import org.chromium.net.C10375b;
import p003A2.AbstractC0057a;
import p003A2.C0061c;
import p003A2.C0064d0;
import p003A2.C0072h0;
import p003A2.C0097u;
import p007A7.C0178b;
import p029D2.C0562c;
import p029D2.C0572m;
import p029D2.C0575p;
import p033D6.InterfaceC0639a;
import p064H2.C1426f;
import p072I2.C1741m;
import p072I2.InterfaceC1724I;
import p072I2.InterfaceC1745q;
import p072I2.InterfaceC1746r;
import p101L5.C2967i;
import p125O4.C3424o0;
import p129P.AbstractC3489c;
import p172U1.AbstractC4668T;
import p172U1.AbstractC4687g;
import p172U1.C4650E;
import p172U1.C4656H;
import p172U1.C4662M;
import p172U1.C4709r;
import p172U1.C4711s;
import p181V1.C4883f;
import p189W0.C5179E;
import p190W1.C5213a;
import p190W1.C5214b;
import p194W5.C5429g;
import p199X1.AbstractC5617G;
import p199X1.C5615E;
import p199X1.C5642y;
import p225a2.C5891o;
import p241b7.AbstractC6437i;
import p248c5.AbstractC6537b;
import p271f3.InterfaceC7160d;
import p279g2.C7446l;
import p279g2.C7448m;
import p279g2.InterfaceC7465u0;
import p301i6.AbstractC8303B0;
import p325l1.AbstractC9563k;
import p339m6.EnumC10198w;
import p339m6.InterfaceFutureC10167G;
import p347n5.EnumC10297c;
import p353o3.C10342c;
import p356o6.C10353b;
import p356o6.InterfaceC10355d;
import p358p.C10450g1;
import p358p.C10463l;
import p358p.C10479t;
import p362p3.C10585F;
import p362p3.InterfaceC10580A;
import p373q5.C10712i;
import p373q5.C10717n;
import p374q6.C10718a;
import p379r2.C10756h;
import p379r2.C10757i;
import p382r6.C10802e;
import p395t2.C10983f;
import p396t3.C11060b0;
import p397t5.C11136c;
import p397t5.InterfaceC11135b;
import p403u3.C11290i;
import p405u5.C11314a;
import p409v1.InterfaceC11455h;
import p411v3.C11520p;
import p411v3.C11528t;
import p411v3.InterfaceC11510k;
import p421w5.InterfaceC11833b;
import p429x5.C11891a;
import p429x5.C11893c;
import p429x5.C11897g;
import p429x5.C11898h;
import p436y3.C12112x;
import p438y5.InterfaceC12267d;

/* renamed from: m2.h */
/* loaded from: classes3.dex */
public final class C10127h implements InterfaceC10136q, InterfaceC7160d, InterfaceC10580A, InterfaceC11135b, InterfaceC11455h, InterfaceC11510k {

    /* renamed from: m */
    public final /* synthetic */ int f43373m;

    /* renamed from: n */
    public Object f43374n;

    /* renamed from: o */
    public Object f43375o;

    /* renamed from: p */
    public Object f43376p;

    public /* synthetic */ C10127h(int i8, Object obj) {
        this.f43373m = i8;
        this.f43374n = obj;
    }

    /* renamed from: C */
    public static C10127h m16219C(Context context, AttributeSet attributeSet, int[] iArr, int i8) {
        return new C10127h(context, context.obtainStyledAttributes(attributeSet, iArr, i8, 0));
    }

    /* renamed from: s */
    public static C10126g m16220s(C4650E c4650e) {
        C5891o c5891o = new C5891o(0);
        Uri uri = c4650e.f18039b;
        C0575p c0575p = new C0575p(uri == null ? null : uri.toString(), c4650e.f18043f, c5891o);
        AbstractC8303B0 it = c4650e.f18040c.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            str.getClass();
            str2.getClass();
            synchronized (((HashMap) c0575p.f2051p)) {
                ((HashMap) c0575p.f2051p).put(str, str2);
            }
        }
        HashMap hashMap = new HashMap();
        UUID uuid = AbstractC4687g.f18334a;
        C2967i c2967i = new C2967i(8);
        UUID uuid2 = c4650e.f18038a;
        uuid2.getClass();
        boolean z8 = c4650e.f18041d;
        boolean z9 = c4650e.f18042e;
        int[] m11026P = AbstractC6437i.m11026P(c4650e.f18044g);
        int length = m11026P.length;
        for (int i8 = 0; i8 < length; i8++) {
            int i9 = m11026P[i8];
            AbstractC3489c.m6489z(i9 == 2 || i9 == 1);
        }
        C10126g c10126g = new C10126g(uuid2, c0575p, hashMap, z8, (int[]) m11026P.clone(), z9, c2967i);
        byte[] bArr = c4650e.f18045h;
        byte[] copyOf = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
        AbstractC3489c.m6426F(c10126g.f43370x.isEmpty());
        c10126g.f43356G = copyOf;
        return c10126g;
    }

    /* renamed from: A */
    public boolean m16221A() {
        return ((ByteBuffer) this.f43375o).hasRemaining() || ((AtomicLong) this.f43376p).get() > 0;
    }

    /* renamed from: B */
    public String m16222B() {
        if (!m16247z()) {
            throw new NoSuchElementException();
        }
        String str = (String) this.f43376p;
        this.f43376p = null;
        return str;
    }

    /* renamed from: D */
    public void m16223D() {
        ((TypedArray) this.f43375o).recycle();
    }

    /* renamed from: E */
    public void m16224E(MediaCodec mediaCodec) {
        LoudnessCodecController loudnessCodecController;
        if (!((HashSet) this.f43374n).remove(mediaCodec) || (loudnessCodecController = (LoudnessCodecController) this.f43376p) == null) {
            return;
        }
        loudnessCodecController.removeMediaCodec(mediaCodec);
    }

    /* renamed from: F */
    public void m16225F(int i8) {
        LoudnessCodecController create;
        boolean addMediaCodec;
        LoudnessCodecController loudnessCodecController = (LoudnessCodecController) this.f43376p;
        if (loudnessCodecController != null) {
            loudnessCodecController.close();
            this.f43376p = null;
        }
        create = LoudnessCodecController.create(i8, EnumC10198w.f43564m, new C10756h(this));
        this.f43376p = create;
        Iterator it = ((HashSet) this.f43374n).iterator();
        while (it.hasNext()) {
            addMediaCodec = create.addMediaCodec((MediaCodec) it.next());
            if (!addMediaCodec) {
                it.remove();
            }
        }
    }

    /* renamed from: G */
    public void m16226G(String str) {
        if (str == null) {
            throw new NullPointerException("Null backendName");
        }
        this.f43374n = str;
    }

    /* renamed from: H */
    public void m16227H(C3424o0 c3424o0) {
        this.f43374n = c3424o0;
    }

    /* renamed from: I */
    public void m16228I(C7448m c7448m) {
        this.f43375o = c7448m;
    }

    @Override // p271f3.InterfaceC7160d
    /* renamed from: a */
    public int mo430a(long j8) {
        long[] jArr = (long[]) this.f43376p;
        int m9282a = AbstractC5617G.m9282a(jArr, j8, false);
        if (m9282a < jArr.length) {
            return m9282a;
        }
        return -1;
    }

    @Override // p362p3.InterfaceC10580A
    /* renamed from: b */
    public void mo4583b(C5615E c5615e, InterfaceC1745q interfaceC1745q, C10585F c10585f) {
        this.f43375o = c5615e;
        c10585f.m17104a();
        c10585f.m17105b();
        InterfaceC1724I mo233B = interfaceC1745q.mo233B(c10585f.f44976d, 5);
        this.f43376p = mo233B;
        mo233B.mo298f((C4711s) this.f43374n);
    }

    @Override // p362p3.InterfaceC10580A
    /* renamed from: c */
    public void mo4584c(C5642y c5642y) {
        long m9251d;
        AbstractC3489c.m6427G((C5615E) this.f43375o);
        String str = AbstractC5617G.f22445a;
        C5615E c5615e = (C5615E) this.f43375o;
        synchronized (c5615e) {
            try {
                long j8 = c5615e.f22441c;
                m9251d = j8 != -9223372036854775807L ? j8 + c5615e.f22440b : c5615e.m9251d();
            } finally {
            }
        }
        long m9252e = ((C5615E) this.f43375o).m9252e();
        if (m9251d == -9223372036854775807L || m9252e == -9223372036854775807L) {
            return;
        }
        C4711s c4711s = (C4711s) this.f43374n;
        if (m9252e != c4711s.f18569s) {
            C4709r m7810a = c4711s.m7810a();
            m7810a.f18485r = m9252e;
            C4711s c4711s2 = new C4711s(m7810a);
            this.f43374n = c4711s2;
            ((InterfaceC1724I) this.f43376p).mo298f(c4711s2);
        }
        int m9410a = c5642y.m9410a();
        ((InterfaceC1724I) this.f43376p).mo296d(m9410a, c5642y);
        ((InterfaceC1724I) this.f43376p).mo294b(m9251d, 1, m9410a, 0, null);
    }

    @Override // p411v3.InterfaceC11510k
    /* renamed from: d */
    public boolean mo16229d() {
        return ((C11528t) this.f43374n).mo16229d();
    }

    @Override // p271f3.InterfaceC7160d
    /* renamed from: e */
    public long mo434e(int i8) {
        AbstractC3489c.m6489z(i8 >= 0);
        long[] jArr = (long[]) this.f43376p;
        AbstractC3489c.m6489z(i8 < jArr.length);
        return jArr[i8];
    }

    @Override // p335m2.InterfaceC10136q
    /* renamed from: f */
    public InterfaceC10135p mo16230f(C4662M c4662m) {
        C10126g c10126g;
        c4662m.f18121b.getClass();
        C4650E c4650e = c4662m.f18121b.f18072c;
        if (c4650e == null) {
            return InterfaceC10135p.f43387k;
        }
        synchronized (this.f43374n) {
            try {
                if (!c4650e.equals((C4650E) this.f43375o)) {
                    this.f43375o = c4650e;
                    this.f43376p = m16220s(c4650e);
                }
                c10126g = (C10126g) this.f43376p;
                c10126g.getClass();
            } catch (Throwable th) {
                throw th;
            }
        }
        return c10126g;
    }

    @Override // p411v3.InterfaceC11510k
    /* renamed from: g */
    public boolean mo16231g() {
        return ((C11528t) this.f43374n).mo16231g();
    }

    @Override // p033D6.InterfaceC0639a
    public Object get() {
        switch (this.f43373m) {
            case 8:
                return new C10717n(new C2967i(3), new C2967i(2), (InterfaceC11833b) ((C0178b) this.f43374n).get(), (C11897g) ((C10450g1) this.f43375o).get(), (C11898h) ((C0064d0) this.f43376p).get());
            default:
                return new C11893c((Context) ((C11136c) this.f43374n).f47413m, (InterfaceC12267d) ((InterfaceC0639a) this.f43375o).get(), (C11891a) ((C10463l) this.f43376p).get());
        }
    }

    @Override // p409v1.InterfaceC11455h
    public ClipDescription getDescription() {
        return (ClipDescription) this.f43375o;
    }

    @Override // p409v1.InterfaceC11455h
    /* renamed from: h */
    public Object mo16232h() {
        return null;
    }

    @Override // p411v3.InterfaceC11510k
    /* renamed from: i */
    public C11520p mo16233i(C4711s c4711s, LogSessionId logSessionId) {
        C11520p mo16233i = ((C11528t) this.f43374n).mo16233i(c4711s, logSessionId);
        this.f43376p = mo16233i.m18794c();
        return mo16233i;
    }

    @Override // p409v1.InterfaceC11455h
    /* renamed from: j */
    public Uri mo16234j() {
        return (Uri) this.f43374n;
    }

    @Override // p409v1.InterfaceC11455h
    /* renamed from: l */
    public Uri mo16236l() {
        return (Uri) this.f43376p;
    }

    @Override // p271f3.InterfaceC7160d
    /* renamed from: m */
    public List mo442m(long j8) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i8 = 0;
        while (true) {
            List list = (List) this.f43374n;
            if (i8 >= list.size()) {
                break;
            }
            int i9 = i8 * 2;
            long[] jArr = (long[]) this.f43375o;
            if (jArr[i9] <= j8 && j8 < jArr[i9 + 1]) {
                C10342c c10342c = (C10342c) list.get(i8);
                C5214b c5214b = c10342c.f44170a;
                if (c5214b.f21005e == -3.4028235E38f) {
                    arrayList2.add(c10342c);
                } else {
                    arrayList.add(c5214b);
                }
            }
            i8++;
        }
        Collections.sort(arrayList2, new C0562c(18));
        for (int i10 = 0; i10 < arrayList2.size(); i10++) {
            C5213a m8697a = ((C10342c) arrayList2.get(i10)).f44170a.m8697a();
            m8697a.f20967e = (-1) - i10;
            m8697a.f20968f = 1;
            arrayList.add(m8697a.m8695a());
        }
        return arrayList;
    }

    @Override // p271f3.InterfaceC7160d
    /* renamed from: n */
    public int mo443n() {
        return ((long[]) this.f43376p).length;
    }

    @Override // p411v3.InterfaceC11510k
    /* renamed from: o */
    public C11520p mo16237o(C4711s c4711s, LogSessionId logSessionId) {
        C11520p mo16237o = ((C11528t) this.f43374n).mo16237o(c4711s, logSessionId);
        this.f43375o = mo16237o.m18794c();
        return mo16237o;
    }

    /* renamed from: p */
    public C10712i m16238p() {
        String str = ((String) this.f43374n) == null ? " backendName" : "";
        if (((EnumC10297c) this.f43376p) == null) {
            str = str.concat(" priority");
        }
        if (str.isEmpty()) {
            return new C10712i((String) this.f43374n, (byte[]) this.f43375o, (EnumC10297c) this.f43376p);
        }
        throw new IllegalStateException("Missing required properties:".concat(str));
    }

    /* renamed from: q */
    public void m16239q() {
        C6062z c6062z = (C6062z) this.f43374n;
        if (c6062z != null) {
            int i8 = ((C12112x) this.f43376p).f51091l.f20937e;
            C6057u c6057u = (C6057u) c6062z.f24121n;
            c6057u.getClass();
            AudioAttributes.Builder builder = new AudioAttributes.Builder();
            builder.setLegacyStreamType(i8);
            c6057u.f24108a.setPlaybackToLocal(builder.build());
            this.f43375o = null;
        }
    }

    /* renamed from: r */
    public C10983f m16240r(C4662M c4662m) {
        AbstractC0057a mo82h;
        int i8 = 0;
        C4656H c4656h = c4662m.f18121b;
        c4656h.getClass();
        C0572m c0572m = C10983f.f46656p;
        boolean z8 = true;
        boolean z9 = AbstractC5617G.m9268M(c4656h.f18070a, c4656h.f18071b) == 4;
        if (!z9 && ((C3424o0) this.f43374n) == null) {
            z8 = false;
        }
        AbstractC3489c.m6489z(z8);
        if (z9 && ((C3424o0) this.f43374n) == null) {
            mo82h = null;
        } else {
            C3424o0 c3424o0 = (C3424o0) this.f43374n;
            c4656h.getClass();
            mo82h = (AbstractC5617G.m9268M(c4656h.f18070a, c4656h.f18071b) == 4 ? new C0072h0(c3424o0, new C1741m()) : new C0097u(c3424o0, InterfaceC1746r.f6237f)).mo82h(c4662m);
        }
        C0572m c0572m2 = (C0572m) this.f43376p;
        C7448m c7448m = (C7448m) this.f43375o;
        return new C10983f(c4662m, mo82h, c0572m2, c7448m != null ? new C5179E(c7448m.mo12944a(AbstractC5617G.m9309o(null), new C5429g(17), new C5429g(18), new C0061c(29), new C7446l(i8))) : new C10375b(11, new InterfaceC7465u0[0]));
    }

    /* renamed from: t */
    public void m16241t(C11314a c11314a, ByteArrayOutputStream byteArrayOutputStream) {
        HashMap hashMap = (HashMap) this.f43375o;
        HashMap hashMap2 = (HashMap) this.f43374n;
        C10802e c10802e = new C10802e(byteArrayOutputStream, hashMap2, hashMap, (C10718a) this.f43376p);
        InterfaceC10355d interfaceC10355d = (InterfaceC10355d) hashMap2.get(C11314a.class);
        if (interfaceC10355d != null) {
            interfaceC10355d.mo16580a(c11314a, c10802e);
        } else {
            throw new C10353b("No encoder for " + C11314a.class);
        }
    }

    /* renamed from: u */
    public ByteBuffer m16242u() {
        AtomicLong atomicLong = (AtomicLong) this.f43376p;
        long j8 = atomicLong.get();
        ByteBuffer byteBuffer = (ByteBuffer) this.f43375o;
        if (!byteBuffer.hasRemaining()) {
            byteBuffer.clear();
            if (j8 < byteBuffer.capacity()) {
                byteBuffer.limit((int) j8);
            }
            atomicLong.addAndGet(-byteBuffer.remaining());
        }
        return byteBuffer;
    }

    /* renamed from: v */
    public ColorStateList m16243v(int i8) {
        int resourceId;
        ColorStateList m11484C;
        TypedArray typedArray = (TypedArray) this.f43375o;
        return (!typedArray.hasValue(i8) || (resourceId = typedArray.getResourceId(i8, 0)) == 0 || (m11484C = AbstractC6537b.m11484C((Context) this.f43374n, resourceId)) == null) ? typedArray.getColorStateList(i8) : m11484C;
    }

    /* renamed from: w */
    public Drawable m16244w(int i8) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.f43375o;
        return (!typedArray.hasValue(i8) || (resourceId = typedArray.getResourceId(i8, 0)) == 0) ? typedArray.getDrawable(i8) : AbstractC6537b.m11485D((Context) this.f43374n, resourceId);
    }

    /* renamed from: x */
    public Drawable m16245x(int i8) {
        int resourceId;
        Drawable m16684g;
        if (!((TypedArray) this.f43375o).hasValue(i8) || (resourceId = ((TypedArray) this.f43375o).getResourceId(i8, 0)) == 0) {
            return null;
        }
        C10479t m16790a = C10479t.m16790a();
        Context context = (Context) this.f43374n;
        synchronized (m16790a) {
            m16684g = m16790a.f44559a.m16684g(context, resourceId, true);
        }
        return m16684g;
    }

    /* renamed from: y */
    public Typeface m16246y(int i8, int i9, C1426f c1426f) {
        int resourceId = ((TypedArray) this.f43375o).getResourceId(i8, 0);
        if (resourceId == 0) {
            return null;
        }
        if (((TypedValue) this.f43376p) == null) {
            this.f43376p = new TypedValue();
        }
        TypedValue typedValue = (TypedValue) this.f43376p;
        ThreadLocal threadLocal = AbstractC9563k.f40295a;
        Context context = (Context) this.f43374n;
        if (context.isRestricted()) {
            return null;
        }
        return AbstractC9563k.m15862c(context, resourceId, typedValue, i9, c1426f, true);
    }

    /* renamed from: z */
    public boolean m16247z() {
        String trim;
        if (((String) this.f43376p) == null) {
            ArrayDeque arrayDeque = (ArrayDeque) this.f43375o;
            if (!arrayDeque.isEmpty()) {
                String str = (String) arrayDeque.poll();
                str.getClass();
                this.f43376p = str;
                return true;
            }
            do {
                String readLine = ((BufferedReader) this.f43374n).readLine();
                this.f43376p = readLine;
                if (readLine == null) {
                    return false;
                }
                trim = readLine.trim();
                this.f43376p = trim;
            } while (trim.isEmpty());
        }
        return true;
    }

    public /* synthetic */ C10127h(Object obj, Object obj2, Object obj3, int i8) {
        this.f43373m = i8;
        this.f43374n = obj;
        this.f43375o = obj2;
        this.f43376p = obj3;
    }

    public C10127h(C4883f c4883f) {
        this.f43373m = 17;
        this.f43374n = c4883f;
        ByteBuffer order = ByteBuffer.allocateDirect(c4883f.f19514d * 1024).order(ByteOrder.nativeOrder());
        this.f43375o = order;
        order.flip();
        this.f43376p = new AtomicLong();
    }

    public C10127h(ArrayList arrayList) {
        this.f43373m = 1;
        this.f43374n = Collections.unmodifiableList(new ArrayList(arrayList));
        this.f43375o = new long[arrayList.size() * 2];
        for (int i8 = 0; i8 < arrayList.size(); i8++) {
            C10342c c10342c = (C10342c) arrayList.get(i8);
            int i9 = i8 * 2;
            long[] jArr = (long[]) this.f43375o;
            jArr[i9] = c10342c.f44171b;
            jArr[i9 + 1] = c10342c.f44172c;
        }
        long[] jArr2 = (long[]) this.f43375o;
        long[] copyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.f43376p = copyOf;
        Arrays.sort(copyOf);
    }

    public C10127h(int i8) {
        this.f43373m = i8;
        switch (i8) {
            case 6:
                break;
            case 9:
                C10757i c10757i = C10757i.f45751a;
                this.f43374n = new HashSet();
                this.f43375o = c10757i;
                break;
            case 11:
                this.f43376p = C10983f.f46656p;
                break;
            default:
                this.f43374n = new Object();
                break;
        }
    }

    public C10127h(String str) {
        this.f43373m = 5;
        C4709r c4709r = new C4709r();
        c4709r.f18479l = AbstractC4668T.m7742q("video/mp2t");
        c4709r.f18480m = AbstractC4668T.m7742q(str);
        this.f43374n = new C4711s(c4709r);
    }

    @Override // p409v1.InterfaceC11455h
    /* renamed from: k */
    public void mo16235k() {
    }

    public C10127h(Context context, TypedArray typedArray) {
        this.f43373m = 3;
        this.f43374n = context;
        this.f43375o = typedArray;
    }

    public C10127h(byte[] bArr, InterfaceFutureC10167G interfaceFutureC10167G) {
        this.f43373m = 12;
        this.f43374n = bArr;
        this.f43375o = null;
        this.f43376p = interfaceFutureC10167G;
    }

    public C10127h(Uri uri, InterfaceFutureC10167G interfaceFutureC10167G) {
        this.f43373m = 12;
        this.f43374n = null;
        this.f43375o = uri;
        this.f43376p = interfaceFutureC10167G;
    }

    public C10127h(C11060b0 c11060b0) {
        this.f43373m = 13;
        this.f43376p = c11060b0;
        this.f43374n = new C11290i(this);
    }

    public C10127h(ArrayDeque arrayDeque, BufferedReader bufferedReader) {
        this.f43373m = 4;
        this.f43375o = arrayDeque;
        this.f43374n = bufferedReader;
    }

    public C10127h(C12112x c12112x, C6062z c6062z) {
        this.f43373m = 19;
        this.f43376p = c12112x;
        this.f43374n = c6062z;
    }
}
