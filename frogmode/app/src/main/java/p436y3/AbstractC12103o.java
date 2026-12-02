package p436y3;

import android.content.ComponentName;
import android.content.Context;
import android.support.v4.media.session.HandlerC6053q;
import p011B2.C0320d;
import p304j$.util.Objects;
import p419w3.C11728C;

/* renamed from: y3.o */
/* loaded from: classes3.dex */
public abstract class AbstractC12103o {

    /* renamed from: m */
    public final Context f51051m;

    /* renamed from: n */
    public final C11728C f51052n;

    /* renamed from: o */
    public final HandlerC6053q f51053o = new HandlerC6053q(11, this);

    /* renamed from: p */
    public C12108t f51054p;

    /* renamed from: q */
    public C12098j f51055q;

    /* renamed from: r */
    public boolean f51056r;

    /* renamed from: s */
    public C0320d f51057s;

    /* renamed from: t */
    public boolean f51058t;

    public AbstractC12103o(Context context, C11728C c11728c) {
        if (context == null) {
            throw new IllegalArgumentException("context must not be null");
        }
        this.f51051m = context;
        if (c11728c != null) {
            this.f51052n = c11728c;
        } else {
            this.f51052n = new C11728C(3, new ComponentName(context, getClass()));
        }
    }

    /* renamed from: c */
    public AbstractC12101m mo19276c(String str) {
        if (str != null) {
            return null;
        }
        throw new IllegalArgumentException("initialMemberRouteId cannot be null.");
    }

    /* renamed from: d */
    public abstract AbstractC12102n mo19277d(String str);

    /* renamed from: e */
    public AbstractC12102n mo19278e(String str, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("routeId cannot be null");
        }
        if (str2 != null) {
            return mo19277d(str);
        }
        throw new IllegalArgumentException("routeGroupId cannot be null");
    }

    /* renamed from: f */
    public abstract void mo19279f(C12098j c12098j);

    /* renamed from: g */
    public final void m19327g(C0320d c0320d) {
        C12068C.m19243b();
        if (this.f51057s != c0320d) {
            this.f51057s = c0320d;
            if (this.f51058t) {
                return;
            }
            this.f51058t = true;
            this.f51053o.sendEmptyMessage(1);
        }
    }

    /* renamed from: h */
    public final void m19328h(C12098j c12098j) {
        C12068C.m19243b();
        if (Objects.equals(this.f51055q, c12098j)) {
            return;
        }
        this.f51055q = c12098j;
        if (this.f51056r) {
            return;
        }
        this.f51056r = true;
        this.f51053o.sendEmptyMessage(2);
    }
}
