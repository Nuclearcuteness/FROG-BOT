package p300i5;

import com.anilili.data.model.StreamItem;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5130d0;
import p188W.C5132e0;
import p188W.C5136g0;
import p195W6.AbstractC5444k;

/* renamed from: i5.X3 */
/* loaded from: classes3.dex */
public final class C8017X3 {

    /* renamed from: a */
    public boolean f33623a;

    /* renamed from: b */
    public final C5136g0 f33624b;

    /* renamed from: c */
    public final C5132e0 f33625c;

    /* renamed from: d */
    public final C5136g0 f33626d;

    /* renamed from: e */
    public final C5136g0 f33627e;

    /* renamed from: f */
    public final C5130d0 f33628f;

    /* renamed from: g */
    public final C5132e0 f33629g;

    /* renamed from: h */
    public final C5132e0 f33630h;

    /* renamed from: i */
    public final C5136g0 f33631i;

    /* renamed from: j */
    public final C5136g0 f33632j;

    /* renamed from: k */
    public final C5136g0 f33633k;

    /* renamed from: l */
    public final C5136g0 f33634l;

    public C8017X3(StreamItem streamItem, long j8) {
        AbstractC5444k.m9028h(streamItem, "stream");
        C5112U c5112u = C5112U.f20651r;
        this.f33624b = AbstractC5157r.m8564S(streamItem, c5112u);
        this.f33625c = AbstractC5157r.m8563R(j8);
        Boolean bool = Boolean.FALSE;
        this.f33626d = AbstractC5157r.m8564S(bool, c5112u);
        this.f33627e = AbstractC5157r.m8564S(null, c5112u);
        this.f33628f = AbstractC5157r.m8562Q(0);
        this.f33629g = AbstractC5157r.m8563R(Long.MIN_VALUE);
        this.f33630h = AbstractC5157r.m8563R(j8 < 0 ? 0L : j8);
        this.f33631i = AbstractC5157r.m8564S(bool, c5112u);
        this.f33632j = AbstractC5157r.m8564S(bool, c5112u);
        this.f33633k = AbstractC5157r.m8564S(bool, c5112u);
        this.f33634l = AbstractC5157r.m8564S(bool, c5112u);
    }

    /* renamed from: a */
    public final C5136g0 m13696a() {
        return this.f33624b;
    }

    /* renamed from: b */
    public final C5136g0 m13697b() {
        return this.f33626d;
    }

    /* renamed from: c */
    public final C5136g0 m13698c() {
        return this.f33634l;
    }

    /* renamed from: d */
    public final C5136g0 m13699d() {
        return this.f33633k;
    }

    /* renamed from: e */
    public final C5132e0 m13700e() {
        return this.f33629g;
    }

    /* renamed from: f */
    public final C5132e0 m13701f() {
        return this.f33630h;
    }

    /* renamed from: g */
    public final C5132e0 m13702g() {
        return this.f33625c;
    }

    /* renamed from: h */
    public final C5136g0 m13703h() {
        return this.f33627e;
    }

    /* renamed from: i */
    public final C5136g0 m13704i() {
        return this.f33632j;
    }

    /* renamed from: j */
    public final C5136g0 m13705j() {
        return this.f33631i;
    }

    /* renamed from: k */
    public final C5130d0 m13706k() {
        return this.f33628f;
    }
}
