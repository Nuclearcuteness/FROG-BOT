package p125O4;

import java.util.Map;
import p050F6.AbstractC1125G;
import p050F6.C1119A;
import p225a2.C5891o;
import p225a2.InterfaceC5884h;
import p225a2.InterfaceC5898v;
import p225a2.InterfaceC5902z;

/* renamed from: O4.c3 */
/* loaded from: classes3.dex */
public final class C3367c3 implements InterfaceC5898v {

    /* renamed from: m */
    public volatile InterfaceC5898v f12138m;

    /* renamed from: n */
    public volatile Map f12139n = C1119A.f3913m;

    public C3367c3(C5891o c5891o) {
        this.f12138m = c5891o;
    }

    @Override // p225a2.InterfaceC5883g
    /* renamed from: d */
    public final InterfaceC5884h mo254d() {
        return this.f12138m.mo254d();
    }

    @Override // p225a2.InterfaceC5898v
    /* renamed from: i */
    public final InterfaceC5898v mo6016i(Map map) {
        this.f12139n = AbstractC1125G.m2233l0(map);
        this.f12138m.mo6016i(this.f12139n);
        return this;
    }

    @Override // p225a2.InterfaceC5898v, p225a2.InterfaceC5883g
    /* renamed from: d */
    public final InterfaceC5902z mo254d() {
        return this.f12138m.mo254d();
    }
}
