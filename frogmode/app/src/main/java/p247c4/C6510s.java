package p247c4;

import androidx.work.OverwritingInputMerger;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import p008B.AbstractC0203L;
import p016B7.C0385a;
import p129P.AbstractC3489c;
import p166T3.C4503d;
import p166T3.C4508i;
import p166T3.C4521v;
import p166T3.EnumC4493I;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p407v.AbstractC11375i;

/* renamed from: c4.s */
/* loaded from: classes.dex */
public final class C6510s {

    /* renamed from: y */
    public static final String f26272y;

    /* renamed from: z */
    public static final C0385a f26273z;

    /* renamed from: a */
    public final String f26274a;

    /* renamed from: b */
    public EnumC4493I f26275b;

    /* renamed from: c */
    public final String f26276c;

    /* renamed from: d */
    public final String f26277d;

    /* renamed from: e */
    public C4508i f26278e;

    /* renamed from: f */
    public final C4508i f26279f;

    /* renamed from: g */
    public long f26280g;

    /* renamed from: h */
    public long f26281h;

    /* renamed from: i */
    public long f26282i;

    /* renamed from: j */
    public C4503d f26283j;

    /* renamed from: k */
    public final int f26284k;

    /* renamed from: l */
    public int f26285l;

    /* renamed from: m */
    public long f26286m;

    /* renamed from: n */
    public long f26287n;

    /* renamed from: o */
    public final long f26288o;

    /* renamed from: p */
    public final long f26289p;

    /* renamed from: q */
    public boolean f26290q;

    /* renamed from: r */
    public final int f26291r;

    /* renamed from: s */
    public final int f26292s;

    /* renamed from: t */
    public final int f26293t;

    /* renamed from: u */
    public long f26294u;

    /* renamed from: v */
    public int f26295v;

    /* renamed from: w */
    public final int f26296w;

    /* renamed from: x */
    public String f26297x;

    static {
        String m7576g = C4521v.m7576g("WorkSpec");
        AbstractC5444k.m9027g(m7576g, "tagWithPrefix(\"WorkSpec\")");
        f26272y = m7576g;
        f26273z = new C0385a(2);
    }

    public C6510s(String str, EnumC4493I enumC4493I, String str2, String str3, C4508i c4508i, C4508i c4508i2, long j8, long j9, long j10, C4503d c4503d, int i8, int i9, long j11, long j12, long j13, long j14, boolean z8, int i10, int i11, int i12, long j15, int i13, int i14, String str4) {
        AbstractC5444k.m9028h(str, "id");
        AbstractC5444k.m9028h(enumC4493I, "state");
        AbstractC5444k.m9028h(str2, "workerClassName");
        AbstractC5444k.m9028h(str3, "inputMergerClassName");
        AbstractC5444k.m9028h(c4508i, "input");
        AbstractC5444k.m9028h(c4508i2, "output");
        AbstractC5444k.m9028h(c4503d, "constraints");
        AbstractC5147m.m8455z(i9, "backoffPolicy");
        AbstractC5147m.m8455z(i10, "outOfQuotaPolicy");
        this.f26274a = str;
        this.f26275b = enumC4493I;
        this.f26276c = str2;
        this.f26277d = str3;
        this.f26278e = c4508i;
        this.f26279f = c4508i2;
        this.f26280g = j8;
        this.f26281h = j9;
        this.f26282i = j10;
        this.f26283j = c4503d;
        this.f26284k = i8;
        this.f26285l = i9;
        this.f26286m = j11;
        this.f26287n = j12;
        this.f26288o = j13;
        this.f26289p = j14;
        this.f26290q = z8;
        this.f26291r = i10;
        this.f26292s = i11;
        this.f26293t = i12;
        this.f26294u = j15;
        this.f26295v = i13;
        this.f26296w = i14;
        this.f26297x = str4;
    }

    /* renamed from: b */
    public static C6510s m11392b(C6510s c6510s, String str, EnumC4493I enumC4493I, String str2, C4508i c4508i, int i8, long j8, int i9, int i10, long j9, int i11, int i12) {
        String str3 = (i12 & 1) != 0 ? c6510s.f26274a : str;
        EnumC4493I enumC4493I2 = (i12 & 2) != 0 ? c6510s.f26275b : enumC4493I;
        String str4 = (i12 & 4) != 0 ? c6510s.f26276c : str2;
        String str5 = c6510s.f26277d;
        C4508i c4508i2 = (i12 & 16) != 0 ? c6510s.f26278e : c4508i;
        C4508i c4508i3 = c6510s.f26279f;
        long j10 = c6510s.f26280g;
        long j11 = c6510s.f26281h;
        long j12 = c6510s.f26282i;
        C4503d c4503d = c6510s.f26283j;
        int i13 = (i12 & 1024) != 0 ? c6510s.f26284k : i8;
        int i14 = c6510s.f26285l;
        long j13 = c6510s.f26286m;
        long j14 = (i12 & 8192) != 0 ? c6510s.f26287n : j8;
        long j15 = c6510s.f26288o;
        long j16 = c6510s.f26289p;
        boolean z8 = c6510s.f26290q;
        int i15 = c6510s.f26291r;
        int i16 = (i12 & 262144) != 0 ? c6510s.f26292s : i9;
        int i17 = (i12 & 524288) != 0 ? c6510s.f26293t : i10;
        long j17 = (i12 & 1048576) != 0 ? c6510s.f26294u : j9;
        int i18 = (i12 & 2097152) != 0 ? c6510s.f26295v : i11;
        int i19 = c6510s.f26296w;
        String str6 = c6510s.f26297x;
        c6510s.getClass();
        AbstractC5444k.m9028h(str3, "id");
        AbstractC5444k.m9028h(enumC4493I2, "state");
        AbstractC5444k.m9028h(str4, "workerClassName");
        AbstractC5444k.m9028h(str5, "inputMergerClassName");
        AbstractC5444k.m9028h(c4508i2, "input");
        AbstractC5444k.m9028h(c4508i3, "output");
        AbstractC5444k.m9028h(c4503d, "constraints");
        AbstractC5147m.m8455z(i14, "backoffPolicy");
        AbstractC5147m.m8455z(i15, "outOfQuotaPolicy");
        return new C6510s(str3, enumC4493I2, str4, str5, c4508i2, c4508i3, j10, j11, j12, c4503d, i13, i14, j13, j14, j15, j16, z8, i15, i16, i17, j17, i18, i19, str6);
    }

    /* renamed from: a */
    public final long m11393a() {
        return AbstractC3489c.m6487x(this.f26275b == EnumC4493I.f17389m && this.f26284k > 0, this.f26284k, this.f26285l, this.f26286m, this.f26287n, this.f26292s, m11395d(), this.f26280g, this.f26282i, this.f26281h, this.f26294u);
    }

    /* renamed from: c */
    public final boolean m11394c() {
        return !AbstractC5444k.m9023c(C4503d.f17435j, this.f26283j);
    }

    /* renamed from: d */
    public final boolean m11395d() {
        return this.f26281h != 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6510s)) {
            return false;
        }
        C6510s c6510s = (C6510s) obj;
        return AbstractC5444k.m9023c(this.f26274a, c6510s.f26274a) && this.f26275b == c6510s.f26275b && AbstractC5444k.m9023c(this.f26276c, c6510s.f26276c) && AbstractC5444k.m9023c(this.f26277d, c6510s.f26277d) && AbstractC5444k.m9023c(this.f26278e, c6510s.f26278e) && AbstractC5444k.m9023c(this.f26279f, c6510s.f26279f) && this.f26280g == c6510s.f26280g && this.f26281h == c6510s.f26281h && this.f26282i == c6510s.f26282i && AbstractC5444k.m9023c(this.f26283j, c6510s.f26283j) && this.f26284k == c6510s.f26284k && this.f26285l == c6510s.f26285l && this.f26286m == c6510s.f26286m && this.f26287n == c6510s.f26287n && this.f26288o == c6510s.f26288o && this.f26289p == c6510s.f26289p && this.f26290q == c6510s.f26290q && this.f26291r == c6510s.f26291r && this.f26292s == c6510s.f26292s && this.f26293t == c6510s.f26293t && this.f26294u == c6510s.f26294u && this.f26295v == c6510s.f26295v && this.f26296w == c6510s.f26296w && AbstractC5444k.m9023c(this.f26297x, c6510s.f26297x);
    }

    public final int hashCode() {
        int hashCode = (this.f26279f.hashCode() + ((this.f26278e.hashCode() + AbstractC0203L.m503d(AbstractC0203L.m503d((this.f26275b.hashCode() + (this.f26274a.hashCode() * 31)) * 31, 31, this.f26276c), 31, this.f26277d)) * 31)) * 31;
        long j8 = this.f26280g;
        int i8 = (hashCode + ((int) (j8 ^ (j8 >>> 32)))) * 31;
        long j9 = this.f26281h;
        int i9 = (i8 + ((int) (j9 ^ (j9 >>> 32)))) * 31;
        long j10 = this.f26282i;
        int m18602c = (AbstractC11375i.m18602c(this.f26285l) + ((((this.f26283j.hashCode() + ((i9 + ((int) (j10 ^ (j10 >>> 32)))) * 31)) * 31) + this.f26284k) * 31)) * 31;
        long j11 = this.f26286m;
        int i10 = (m18602c + ((int) (j11 ^ (j11 >>> 32)))) * 31;
        long j12 = this.f26287n;
        int i11 = (i10 + ((int) (j12 ^ (j12 >>> 32)))) * 31;
        long j13 = this.f26288o;
        int i12 = (i11 + ((int) (j13 ^ (j13 >>> 32)))) * 31;
        long j14 = this.f26289p;
        int m18602c2 = (((((AbstractC11375i.m18602c(this.f26291r) + ((((i12 + ((int) (j14 ^ (j14 >>> 32)))) * 31) + (this.f26290q ? 1231 : 1237)) * 31)) * 31) + this.f26292s) * 31) + this.f26293t) * 31;
        long j15 = this.f26294u;
        int i13 = (((((m18602c2 + ((int) ((j15 >>> 32) ^ j15))) * 31) + this.f26295v) * 31) + this.f26296w) * 31;
        String str = this.f26297x;
        return i13 + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return AbstractC5147m.m8447r(new StringBuilder("{WorkSpec: "), this.f26274a, '}');
    }

    public /* synthetic */ C6510s(String str, EnumC4493I enumC4493I, String str2, String str3, C4508i c4508i, C4508i c4508i2, long j8, long j9, long j10, C4503d c4503d, int i8, int i9, long j11, long j12, long j13, long j14, boolean z8, int i10, int i11, long j15, int i12, int i13, String str4, int i14) {
        this(str, (i14 & 2) != 0 ? EnumC4493I.f17389m : enumC4493I, str2, (i14 & 8) != 0 ? OverwritingInputMerger.class.getName() : str3, (i14 & 16) != 0 ? C4508i.f17452b : c4508i, (i14 & 32) != 0 ? C4508i.f17452b : c4508i2, (i14 & 64) != 0 ? 0L : j8, (i14 & 128) != 0 ? 0L : j9, (i14 & 256) != 0 ? 0L : j10, (i14 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) != 0 ? C4503d.f17435j : c4503d, (i14 & 1024) != 0 ? 0 : i8, (i14 & 2048) != 0 ? 1 : i9, (i14 & 4096) != 0 ? 30000L : j11, (i14 & 8192) != 0 ? -1L : j12, (i14 & 16384) != 0 ? 0L : j13, (32768 & i14) != 0 ? -1L : j14, (65536 & i14) != 0 ? false : z8, (131072 & i14) != 0 ? 1 : i10, (262144 & i14) != 0 ? 0 : i11, 0, (1048576 & i14) != 0 ? Long.MAX_VALUE : j15, (2097152 & i14) != 0 ? 0 : i12, (4194304 & i14) != 0 ? -256 : i13, (i14 & 8388608) != 0 ? null : str4);
    }
}
