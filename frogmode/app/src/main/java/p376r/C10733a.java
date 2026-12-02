package p376r;

import java.util.HashMap;

/* renamed from: r.a */
/* loaded from: classes.dex */
public final class C10733a extends C10738f {

    /* renamed from: q */
    public final HashMap f45681q = new HashMap();

    @Override // p376r.C10738f
    /* renamed from: a */
    public final C10735c mo17206a(Object obj) {
        return (C10735c) this.f45681q.get(obj);
    }

    @Override // p376r.C10738f
    /* renamed from: b */
    public final Object mo17207b(Object obj) {
        Object mo17207b = super.mo17207b(obj);
        this.f45681q.remove(obj);
        return mo17207b;
    }
}
