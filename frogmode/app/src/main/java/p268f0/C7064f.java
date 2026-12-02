package p268f0;

import java.util.Map;
import p004A3.C0109A;
import p188W.C5115V0;

/* renamed from: f0.f */
/* loaded from: classes.dex */
public final class C7064f {

    /* renamed from: a */
    public final Object f28416a;

    /* renamed from: b */
    public boolean f28417b = true;

    /* renamed from: c */
    public final C7070l f28418c;

    public C7064f(C7066h c7066h, Object obj) {
        this.f28416a = obj;
        Map map = (Map) c7066h.f28424a.get(obj);
        C0109A c0109a = new C0109A(20, c7066h);
        C5115V0 c5115v0 = AbstractC7071m.f28433a;
        this.f28418c = new C7070l(map, c0109a);
    }
}
