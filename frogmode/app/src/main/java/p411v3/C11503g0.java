package p411v3;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder;
import p064H2.C1426f;
import p129P.AbstractC3489c;
import p172U1.AbstractC4668T;
import p172U1.C4693j;
import p176U5.C4803b;
import p199X1.AbstractC5617G;
import p199X1.C5612B;
import p199X1.C5637t;
import p270f2.C7154x;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8367u;
import p301i6.C8316O;
import p301i6.C8354n0;
import p388s3.InterfaceC10876a;

/* renamed from: v3.g0 */
/* loaded from: classes3.dex */
public final class C11503g0 {

    /* renamed from: q */
    public static final C8354n0 f48884q;

    /* renamed from: a */
    public final Context f48885a;

    /* renamed from: b */
    public C11501f0 f48886b;

    /* renamed from: c */
    public final C8354n0 f48887c;

    /* renamed from: d */
    public final boolean f48888d;

    /* renamed from: e */
    public final long f48889e;

    /* renamed from: f */
    public final int f48890f;

    /* renamed from: g */
    public C5637t f48891g;

    /* renamed from: h */
    public InterfaceC11492b f48892h;

    /* renamed from: i */
    public final C11498e f48893i;

    /* renamed from: j */
    public final C7154x f48894j;

    /* renamed from: k */
    public final C11528t f48895k;

    /* renamed from: l */
    public InterfaceC10876a f48896l;

    /* renamed from: m */
    public Looper f48897m;

    /* renamed from: n */
    public final C4693j f48898n;

    /* renamed from: o */
    public final C5612B f48899o;

    /* renamed from: p */
    public final C4803b f48900p;

    static {
        C8316O c8316o = AbstractC8318Q.f35904n;
        Object[] objArr = {0, 90, 180, 270};
        AbstractC8367u.m13977e(objArr);
        f48884q = AbstractC8318Q.m13920n(4, objArr);
    }

    public C11503g0(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f48885a = applicationContext;
        this.f48889e = C11507i0.f48920A;
        this.f48890f = -1;
        C8354n0 c8354n0 = C8354n0.f35980q;
        this.f48893i = new C11498e();
        DefaultVideoFrameProcessor$Factory$Builder defaultVideoFrameProcessor$Factory$Builder = new DefaultVideoFrameProcessor$Factory$Builder();
        defaultVideoFrameProcessor$Factory$Builder.f24912f = true;
        defaultVideoFrameProcessor$Factory$Builder.f24913g = true;
        defaultVideoFrameProcessor$Factory$Builder.f24914h = true;
        this.f48894j = defaultVideoFrameProcessor$Factory$Builder.build();
        this.f48895k = new C11528t(new C11528t(applicationContext));
        this.f48896l = new C11531w();
        Looper m9256A = AbstractC5617G.m9256A();
        this.f48897m = m9256A;
        this.f48898n = C4693j.f18364n;
        C5612B c5612b = C5612B.f22435a;
        this.f48899o = c5612b;
        this.f48891g = new C5637t(m9256A, c5612b, new C11472H());
        if (Build.VERSION.SDK_INT >= 35) {
            this.f48888d = true;
            this.f48900p = new C4803b(context);
        }
        this.f48887c = f48884q;
    }

    /* renamed from: a */
    public final C11507i0 m18757a() {
        C1426f m18753a;
        C11501f0 c11501f0 = this.f48886b;
        if (c11501f0 == null) {
            m18753a = new C1426f(7, (byte) 0);
            m18753a.f4955b = -1;
        } else {
            m18753a = c11501f0.m18753a();
        }
        C11501f0 m3110b = m18753a.m3110b();
        this.f48886b = m3110b;
        String str = m3110b.f48873b;
        if (str != null) {
            AbstractC3489c.m6425E("Unsupported sample MIME type ".concat(str), this.f48896l.mo5046b(AbstractC4668T.m7734i(str)).contains(str));
        }
        String str2 = this.f48886b.f48874c;
        if (str2 != null) {
            AbstractC3489c.m6425E("Unsupported sample MIME type ".concat(str2), this.f48896l.mo5046b(AbstractC4668T.m7734i(str2)).contains(str2));
        }
        String.format("Muxer.Factory %s does not support writing negative timestamps to an edit list.", this.f48896l);
        return new C11507i0(this.f48885a, this.f48886b, this.f48887c, this.f48888d, this.f48889e, this.f48890f, this.f48891g, this.f48892h, this.f48893i, this.f48894j, this.f48895k, this.f48896l, this.f48897m, this.f48898n, this.f48899o, this.f48900p);
    }
}
