package p336m3;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import p008B.AbstractC0203L;
import p129P.AbstractC3489c;
import p190W1.C5214b;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p199X1.C5642y;
import p199X1.InterfaceC5627j;
import p271f3.AbstractC7166j;
import p271f3.C7157a;
import p271f3.C7168l;
import p271f3.InterfaceC7160d;
import p271f3.InterfaceC7169m;
import p301i6.AbstractC8318Q;
import p301i6.C8316O;
import p301i6.C8354n0;
import p349o.AbstractC10303E;

/* renamed from: m3.a */
/* loaded from: classes3.dex */
public final class C10146a implements InterfaceC7169m {

    /* renamed from: m */
    public final C5642y f43402m = new C5642y();

    /* renamed from: n */
    public final boolean f43403n;

    /* renamed from: o */
    public final int f43404o;

    /* renamed from: p */
    public final int f43405p;

    /* renamed from: q */
    public final String f43406q;

    /* renamed from: r */
    public final float f43407r;

    /* renamed from: s */
    public final int f43408s;

    public C10146a(List list) {
        if (list.size() != 1 || (((byte[]) list.get(0)).length != 48 && ((byte[]) list.get(0)).length != 53)) {
            this.f43404o = 0;
            this.f43405p = -1;
            this.f43406q = "sans-serif";
            this.f43403n = false;
            this.f43407r = 0.85f;
            this.f43408s = -1;
            return;
        }
        byte[] bArr = (byte[]) list.get(0);
        this.f43404o = bArr[24];
        this.f43405p = ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
        this.f43406q = "Serif".equals(new String(bArr, 43, bArr.length - 43, StandardCharsets.UTF_8)) ? "serif" : "sans-serif";
        int i8 = bArr[25] * 20;
        this.f43408s = i8;
        boolean z8 = (bArr[0] & 32) != 0;
        this.f43403n = z8;
        if (z8) {
            this.f43407r = AbstractC5617G.m9296h(((bArr[11] & 255) | ((bArr[10] & 255) << 8)) / i8, 0.0f, 0.95f);
        } else {
            this.f43407r = 0.85f;
        }
    }

    /* renamed from: a */
    public static void m16253a(SpannableStringBuilder spannableStringBuilder, int i8, int i9, int i10, int i11, int i12) {
        if (i8 != i9) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i8 >>> 8) | ((i8 & 255) << 24)), i10, i11, i12 | 33);
        }
    }

    /* renamed from: b */
    public static void m16254b(SpannableStringBuilder spannableStringBuilder, int i8, int i9, int i10, int i11, int i12) {
        if (i8 != i9) {
            int i13 = i12 | 33;
            boolean z8 = (i8 & 1) != 0;
            boolean z9 = (i8 & 2) != 0;
            if (z8) {
                if (z9) {
                    spannableStringBuilder.setSpan(new StyleSpan(3), i10, i11, i13);
                } else {
                    spannableStringBuilder.setSpan(new StyleSpan(1), i10, i11, i13);
                }
            } else if (z9) {
                spannableStringBuilder.setSpan(new StyleSpan(2), i10, i11, i13);
            }
            boolean z10 = (i8 & 4) != 0;
            if (z10) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i10, i11, i13);
            }
            if (z10 || z8 || z9) {
                return;
            }
            spannableStringBuilder.setSpan(new StyleSpan(0), i10, i11, i13);
        }
    }

    @Override // p271f3.InterfaceC7169m
    /* renamed from: c */
    public final /* synthetic */ void mo207c() {
    }

    @Override // p271f3.InterfaceC7169m
    /* renamed from: j */
    public final /* synthetic */ InterfaceC7160d mo214j(byte[] bArr, int i8, int i9) {
        return AbstractC7166j.m12509c(this, bArr, i9);
    }

    @Override // p271f3.InterfaceC7169m
    /* renamed from: l */
    public final void mo216l(byte[] bArr, int i8, int i9, C7168l c7168l, InterfaceC5627j interfaceC5627j) {
        String m9432z;
        int i10;
        int i11 = 1;
        C5642y c5642y = this.f43402m;
        c5642y.m9406L(i8 + i9, bArr);
        c5642y.m9408N(i8);
        int i12 = 2;
        AbstractC3489c.m6489z(c5642y.m9410a() >= 2);
        int m9402H = c5642y.m9402H();
        if (m9402H == 0) {
            m9432z = "";
        } else {
            int i13 = c5642y.f22536b;
            Charset m9404J = c5642y.m9404J();
            int i14 = m9402H - (c5642y.f22536b - i13);
            if (m9404J == null) {
                m9404J = StandardCharsets.UTF_8;
            }
            m9432z = c5642y.m9432z(i14, m9404J);
        }
        if (m9432z.isEmpty()) {
            C8316O c8316o = AbstractC8318Q.f35904n;
            interfaceC5627j.accept(new C7157a(-9223372036854775807L, -9223372036854775807L, C8354n0.f35980q));
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(m9432z);
        m16254b(spannableStringBuilder, this.f43404o, 0, 0, spannableStringBuilder.length(), 16711680);
        m16253a(spannableStringBuilder, this.f43405p, -1, 0, spannableStringBuilder.length(), 16711680);
        int length = spannableStringBuilder.length();
        String str = this.f43406q;
        if (str != "sans-serif") {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), 0, length, 16711713);
        }
        float f8 = this.f43407r;
        while (c5642y.m9410a() >= 8) {
            int i15 = c5642y.f22536b;
            int m9420n = c5642y.m9420n();
            int m9420n2 = c5642y.m9420n();
            if (m9420n2 == 1937013100) {
                AbstractC3489c.m6489z(c5642y.m9410a() >= i12);
                int m9402H2 = c5642y.m9402H();
                int i16 = 0;
                while (i16 < m9402H2) {
                    AbstractC3489c.m6489z(c5642y.m9410a() >= 12);
                    int m9402H3 = c5642y.m9402H();
                    int m9402H4 = c5642y.m9402H();
                    c5642y.m9409O(i12);
                    int i17 = i16;
                    int m9396B = c5642y.m9396B();
                    c5642y.m9409O(i11);
                    int m9420n3 = c5642y.m9420n();
                    if (m9402H4 > spannableStringBuilder.length()) {
                        StringBuilder m16470x = AbstractC10303E.m16470x("Truncating styl end (", m9402H4, ") to cueText.length() (");
                        m16470x.append(spannableStringBuilder.length());
                        m16470x.append(").");
                        AbstractC5622e.m9364k("Tx3gParser", m16470x.toString());
                        m9402H4 = spannableStringBuilder.length();
                    }
                    if (m9402H3 >= m9402H4) {
                        AbstractC5622e.m9364k("Tx3gParser", AbstractC0203L.m510k(m9402H3, m9402H4, "Ignoring styl with start (", ") >= end (", ")."));
                        i10 = i17;
                    } else {
                        i10 = i17;
                        int i18 = m9402H4;
                        m16254b(spannableStringBuilder, m9396B, this.f43404o, m9402H3, i18, 0);
                        m16253a(spannableStringBuilder, m9420n3, this.f43405p, m9402H3, i18, 0);
                    }
                    i16 = i10 + 1;
                    i11 = 1;
                    i12 = 2;
                }
            } else if (m9420n2 == 1952608120 && this.f43403n) {
                AbstractC3489c.m6489z(c5642y.m9410a() >= 2);
                f8 = AbstractC5617G.m9296h(c5642y.m9402H() / this.f43408s, 0.0f, 0.95f);
                c5642y.m9408N(i15 + m9420n);
                i11 = 1;
                i12 = 2;
            }
            c5642y.m9408N(i15 + m9420n);
            i11 = 1;
            i12 = 2;
        }
        interfaceC5627j.accept(new C7157a(-9223372036854775807L, -9223372036854775807L, AbstractC8318Q.m13924t(new C5214b(spannableStringBuilder, null, null, null, f8, 0, 0, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, 0.0f, 0))));
    }

    @Override // p271f3.InterfaceC7169m
    /* renamed from: v */
    public final int mo226v() {
        return 2;
    }
}
