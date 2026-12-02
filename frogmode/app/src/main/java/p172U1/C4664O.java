package p172U1;

import android.net.Uri;
import android.os.Bundle;
import p129P.AbstractC3489c;
import p301i6.AbstractC8318Q;
import p301i6.C8316O;
import p301i6.C8354n0;
import p304j$.util.Objects;

/* renamed from: U1.O */
/* loaded from: classes3.dex */
public final class C4664O {

    /* renamed from: A */
    public CharSequence f18128A;

    /* renamed from: B */
    public Integer f18129B;

    /* renamed from: C */
    public Integer f18130C;

    /* renamed from: D */
    public CharSequence f18131D;

    /* renamed from: E */
    public CharSequence f18132E;

    /* renamed from: F */
    public CharSequence f18133F;

    /* renamed from: G */
    public Integer f18134G;

    /* renamed from: H */
    public Bundle f18135H;

    /* renamed from: I */
    public AbstractC8318Q f18136I;

    /* renamed from: a */
    public CharSequence f18137a;

    /* renamed from: b */
    public CharSequence f18138b;

    /* renamed from: c */
    public CharSequence f18139c;

    /* renamed from: d */
    public CharSequence f18140d;

    /* renamed from: e */
    public CharSequence f18141e;

    /* renamed from: f */
    public CharSequence f18142f;

    /* renamed from: g */
    public CharSequence f18143g;

    /* renamed from: h */
    public Long f18144h;

    /* renamed from: i */
    public AbstractC4686f0 f18145i;

    /* renamed from: j */
    public AbstractC4686f0 f18146j;

    /* renamed from: k */
    public byte[] f18147k;

    /* renamed from: l */
    public Integer f18148l;

    /* renamed from: m */
    public Uri f18149m;

    /* renamed from: n */
    public Integer f18150n;

    /* renamed from: o */
    public Integer f18151o;

    /* renamed from: p */
    public Integer f18152p;

    /* renamed from: q */
    public Boolean f18153q;

    /* renamed from: r */
    public Boolean f18154r;

    /* renamed from: s */
    public Integer f18155s;

    /* renamed from: t */
    public Integer f18156t;

    /* renamed from: u */
    public Integer f18157u;

    /* renamed from: v */
    public Integer f18158v;

    /* renamed from: w */
    public Integer f18159w;

    /* renamed from: x */
    public Integer f18160x;

    /* renamed from: y */
    public CharSequence f18161y;

    /* renamed from: z */
    public CharSequence f18162z;

    public C4664O() {
        C8316O c8316o = AbstractC8318Q.f35904n;
        this.f18136I = C8354n0.f35980q;
    }

    /* renamed from: a */
    public final void m7718a(int i8, byte[] bArr) {
        if (this.f18147k == null || i8 == 3 || !Objects.equals(this.f18148l, 3)) {
            this.f18147k = (byte[]) bArr.clone();
            this.f18148l = Integer.valueOf(i8);
        }
    }

    /* renamed from: b */
    public final void m7719b(byte[] bArr, Integer num) {
        this.f18147k = bArr == null ? null : (byte[]) bArr.clone();
        this.f18148l = num;
    }

    /* renamed from: c */
    public final void m7720c(Long l8) {
        AbstractC3489c.m6489z(l8 == null || l8.longValue() >= 0);
        this.f18144h = l8;
    }
}
