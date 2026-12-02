package p243c0;

import java.util.Iterator;
import p050F6.AbstractC1142k;
import p214Z.InterfaceC5784e;
import p234b0.C6282c;
import p252d0.C6818b;

/* renamed from: c0.b */
/* loaded from: classes.dex */
public final class C6444b extends AbstractC1142k implements InterfaceC5784e {

    /* renamed from: p */
    public static final C6444b f25971p;

    /* renamed from: m */
    public final Object f25972m;

    /* renamed from: n */
    public final Object f25973n;

    /* renamed from: o */
    public final C6282c f25974o;

    static {
        C6818b c6818b = C6818b.f27295a;
        f25971p = new C6444b(c6818b, c6818b, C6282c.f25442o);
    }

    public C6444b(Object obj, Object obj2, C6282c c6282c) {
        this.f25972m = obj;
        this.f25973n = obj2;
        this.f25974o = c6282c;
    }

    @Override // p050F6.AbstractC1132a
    /* renamed from: a */
    public final int mo2237a() {
        C6282c c6282c = this.f25974o;
        c6282c.getClass();
        return c6282c.f25444n;
    }

    @Override // p050F6.AbstractC1132a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f25974o.containsKey(obj);
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new C6445c(this.f25972m, this.f25974o);
    }
}
