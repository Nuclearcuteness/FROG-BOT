package p268f0;

import java.util.Map;
import p188W.InterfaceC5087H;
import p277g0.C7365r;
import p399u.C11191n;

/* renamed from: f0.g */
/* loaded from: classes.dex */
public final class C7065g implements InterfaceC5087H {

    /* renamed from: a */
    public final /* synthetic */ int f28419a = 0;

    /* renamed from: b */
    public final /* synthetic */ Object f28420b;

    /* renamed from: c */
    public final /* synthetic */ Object f28421c;

    /* renamed from: d */
    public final /* synthetic */ Object f28422d;

    public C7065g(C7064f c7064f, C7066h c7066h, Object obj) {
        this.f28421c = c7064f;
        this.f28422d = c7066h;
        this.f28420b = obj;
    }

    @Override // p188W.InterfaceC5087H
    /* renamed from: a */
    public final void mo353a() {
        switch (this.f28419a) {
            case 0:
                C7066h c7066h = (C7066h) this.f28422d;
                Map map = c7066h.f28424a;
                C7064f c7064f = (C7064f) this.f28421c;
                if (c7064f.f28417b) {
                    Map m12399b = c7064f.f28418c.m12399b();
                    boolean isEmpty = m12399b.isEmpty();
                    Object obj = c7064f.f28416a;
                    if (isEmpty) {
                        map.remove(obj);
                    } else {
                        map.put(obj, m12399b);
                    }
                }
                c7066h.f28425b.remove(this.f28420b);
                break;
            default:
                C7365r c7365r = (C7365r) this.f28421c;
                Object obj2 = this.f28420b;
                c7365r.remove(obj2);
                ((C11191n) this.f28422d).f47590d.m17468g(obj2);
                break;
        }
    }

    public C7065g(C7365r c7365r, Object obj, C11191n c11191n) {
        this.f28421c = c7365r;
        this.f28420b = obj;
        this.f28422d = c11191n;
    }
}
