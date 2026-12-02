package p415w;

import android.content.Context;
import android.widget.EdgeEffect;
import com.google.android.gms.internal.cast.AbstractC6569A;
import p244c1.C6457l;

/* renamed from: w.I */
/* loaded from: classes.dex */
public final class C11639I {

    /* renamed from: a */
    public final Context f49322a;

    /* renamed from: b */
    public final int f49323b;

    /* renamed from: c */
    public long f49324c = 0;

    /* renamed from: d */
    public EdgeEffect f49325d;

    /* renamed from: e */
    public EdgeEffect f49326e;

    /* renamed from: f */
    public EdgeEffect f49327f;

    /* renamed from: g */
    public EdgeEffect f49328g;

    /* renamed from: h */
    public EdgeEffect f49329h;

    /* renamed from: i */
    public EdgeEffect f49330i;

    /* renamed from: j */
    public EdgeEffect f49331j;

    /* renamed from: k */
    public EdgeEffect f49332k;

    public C11639I(Context context, int i8) {
        this.f49322a = context;
        this.f49323b = i8;
    }

    /* renamed from: f */
    public static boolean m18873f(EdgeEffect edgeEffect) {
        if (edgeEffect == null) {
            return false;
        }
        return !edgeEffect.isFinished();
    }

    /* renamed from: g */
    public static boolean m18874g(EdgeEffect edgeEffect) {
        if (edgeEffect == null) {
            return false;
        }
        return !(AbstractC6569A.m11635N(edgeEffect) == 0.0f);
    }

    /* renamed from: a */
    public final EdgeEffect m18875a() {
        EdgeEffect m11631I = AbstractC6569A.m11631I(this.f49322a);
        m11631I.setColor(this.f49323b);
        if (!C6457l.m11147a(this.f49324c, 0L)) {
            long j8 = this.f49324c;
            m11631I.setSize((int) (j8 >> 32), (int) (j8 & 4294967295L));
        }
        return m11631I;
    }

    /* renamed from: b */
    public final EdgeEffect m18876b() {
        EdgeEffect edgeEffect = this.f49326e;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect m18875a = m18875a();
        this.f49326e = m18875a;
        return m18875a;
    }

    /* renamed from: c */
    public final EdgeEffect m18877c() {
        EdgeEffect edgeEffect = this.f49327f;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect m18875a = m18875a();
        this.f49327f = m18875a;
        return m18875a;
    }

    /* renamed from: d */
    public final EdgeEffect m18878d() {
        EdgeEffect edgeEffect = this.f49328g;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect m18875a = m18875a();
        this.f49328g = m18875a;
        return m18875a;
    }

    /* renamed from: e */
    public final EdgeEffect m18879e() {
        EdgeEffect edgeEffect = this.f49325d;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect m18875a = m18875a();
        this.f49325d = m18875a;
        return m18875a;
    }
}
