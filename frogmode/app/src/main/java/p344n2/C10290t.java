package p344n2;

import android.text.TextUtils;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p029D2.C0575p;
import p072I2.C1740l;
import p072I2.C1747s;
import p072I2.C1748t;
import p072I2.InterfaceC1724I;
import p072I2.InterfaceC1743o;
import p072I2.InterfaceC1744p;
import p072I2.InterfaceC1745q;
import p172U1.AbstractC4668T;
import p172U1.C4670V;
import p172U1.C4709r;
import p194W5.C5429g;
import p199X1.AbstractC5617G;
import p199X1.C5615E;
import p199X1.C5642y;
import p271f3.AbstractC7166j;
import p301i6.AbstractC8318Q;
import p301i6.C8316O;
import p301i6.C8354n0;
import p353o3.AbstractC10347h;
import p353o3.AbstractC10348i;

/* renamed from: n2.t */
/* loaded from: classes3.dex */
public final class C10290t implements InterfaceC1743o {

    /* renamed from: i */
    public static final Pattern f43933i = Pattern.compile("LOCAL:([^,]+)");

    /* renamed from: j */
    public static final Pattern f43934j = Pattern.compile("MPEGTS:(-?\\d+)");

    /* renamed from: a */
    public final String f43935a;

    /* renamed from: b */
    public final C5615E f43936b;

    /* renamed from: d */
    public final C5429g f43938d;

    /* renamed from: e */
    public final boolean f43939e;

    /* renamed from: f */
    public InterfaceC1745q f43940f;

    /* renamed from: h */
    public int f43942h;

    /* renamed from: c */
    public final C5642y f43937c = new C5642y();

    /* renamed from: g */
    public byte[] f43941g = new byte[1024];

    public C10290t(String str, C5615E c5615e, C5429g c5429g, boolean z8) {
        this.f43935a = str;
        this.f43936b = c5615e;
        this.f43938d = c5429g;
        this.f43939e = z8;
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: b */
    public final void mo328b(long j8, long j9) {
        throw new IllegalStateException();
    }

    /* renamed from: c */
    public final InterfaceC1724I m16416c(long j8) {
        InterfaceC1724I mo233B = this.f43940f.mo233B(0, 3);
        C4709r c4709r = new C4709r();
        c4709r.f18480m = AbstractC4668T.m7742q("text/vtt");
        c4709r.f18471d = this.f43935a;
        c4709r.f18485r = j8;
        AbstractC7166j.m12523q(c4709r, mo233B);
        this.f43940f.mo243i();
        return mo233B;
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: d */
    public final InterfaceC1743o mo329d() {
        return this;
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: f */
    public final List mo330f() {
        C8316O c8316o = AbstractC8318Q.f35904n;
        return C8354n0.f35980q;
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: h */
    public final boolean mo331h(InterfaceC1744p interfaceC1744p) {
        C1740l c1740l = (C1740l) interfaceC1744p;
        c1740l.mo1735F(this.f43941g, 0, 6, false);
        byte[] bArr = this.f43941g;
        C5642y c5642y = this.f43937c;
        c5642y.m9406L(6, bArr);
        if (AbstractC10348i.m16572a(c5642y)) {
            return true;
        }
        c1740l.mo1735F(this.f43941g, 6, 3, false);
        c5642y.m9406L(9, this.f43941g);
        return AbstractC10348i.m16572a(c5642y);
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: i */
    public final void mo332i(InterfaceC1745q interfaceC1745q) {
        if (this.f43939e) {
            interfaceC1745q = new C0575p(interfaceC1745q, this.f43938d);
        }
        this.f43940f = interfaceC1745q;
        interfaceC1745q.mo239K(new C1748t(-9223372036854775807L));
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: m */
    public final int mo333m(InterfaceC1744p interfaceC1744p, C1747s c1747s) {
        String m9421o;
        this.f43940f.getClass();
        int i8 = (int) ((C1740l) interfaceC1744p).f6223o;
        int i9 = this.f43942h;
        byte[] bArr = this.f43941g;
        if (i9 == bArr.length) {
            this.f43941g = Arrays.copyOf(bArr, ((i8 != -1 ? i8 : bArr.length) * 3) / 2);
        }
        byte[] bArr2 = this.f43941g;
        int i10 = this.f43942h;
        int mo343N = ((C1740l) interfaceC1744p).mo343N(bArr2, i10, bArr2.length - i10);
        if (mo343N != -1) {
            int i11 = this.f43942h + mo343N;
            this.f43942h = i11;
            if (i8 == -1 || i11 != i8) {
                return 0;
            }
        }
        C5642y c5642y = new C5642y(this.f43941g);
        AbstractC10348i.m16575d(c5642y);
        String m9421o2 = c5642y.m9421o(StandardCharsets.UTF_8);
        long j8 = 0;
        long j9 = 0;
        while (true) {
            Matcher matcher = null;
            if (TextUtils.isEmpty(m9421o2)) {
                while (true) {
                    String m9421o3 = c5642y.m9421o(StandardCharsets.UTF_8);
                    if (m9421o3 == null) {
                        break;
                    }
                    if (AbstractC10348i.f44197a.matcher(m9421o3).matches()) {
                        do {
                            m9421o = c5642y.m9421o(StandardCharsets.UTF_8);
                            if (m9421o != null) {
                            }
                        } while (!m9421o.isEmpty());
                    } else {
                        Matcher matcher2 = AbstractC10347h.f44193a.matcher(m9421o3);
                        if (matcher2.matches()) {
                            matcher = matcher2;
                            break;
                        }
                    }
                }
                if (matcher == null) {
                    m16416c(0L);
                    return -1;
                }
                String group = matcher.group(1);
                group.getClass();
                long m16574c = AbstractC10348i.m16574c(group);
                String str = AbstractC5617G.f22445a;
                long m9249b = this.f43936b.m9249b(AbstractC5617G.m9293f0((j8 + m16574c) - j9, 90000L, 1000000L, RoundingMode.DOWN) % 8589934592L);
                InterfaceC1724I m16416c = m16416c(m9249b - m16574c);
                byte[] bArr3 = this.f43941g;
                int i12 = this.f43942h;
                C5642y c5642y2 = this.f43937c;
                c5642y2.m9406L(i12, bArr3);
                m16416c.mo296d(this.f43942h, c5642y2);
                m16416c.mo294b(m9249b, 1, this.f43942h, 0, null);
                return -1;
            }
            if (m9421o2.startsWith("X-TIMESTAMP-MAP")) {
                Matcher matcher3 = f43933i.matcher(m9421o2);
                if (!matcher3.find()) {
                    throw C4670V.m7743a(null, "X-TIMESTAMP-MAP doesn't contain local timestamp: ".concat(m9421o2));
                }
                Matcher matcher4 = f43934j.matcher(m9421o2);
                if (!matcher4.find()) {
                    throw C4670V.m7743a(null, "X-TIMESTAMP-MAP doesn't contain media timestamp: ".concat(m9421o2));
                }
                String group2 = matcher3.group(1);
                group2.getClass();
                j9 = AbstractC10348i.m16574c(group2);
                String group3 = matcher4.group(1);
                group3.getClass();
                long parseLong = Long.parseLong(group3);
                String str2 = AbstractC5617G.f22445a;
                j8 = AbstractC5617G.m9293f0(parseLong, 1000000L, 90000L, RoundingMode.DOWN);
            }
            m9421o2 = c5642y.m9421o(StandardCharsets.UTF_8);
        }
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: a */
    public final void mo327a() {
    }
}
