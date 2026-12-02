package p407v;

import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p195W6.C5457x;

/* renamed from: v.k0 */
/* loaded from: classes.dex */
public final class C11380k0 extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ C5457x f48292n;

    /* renamed from: o */
    public final /* synthetic */ float f48293o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC11373h f48294p;

    /* renamed from: q */
    public final /* synthetic */ C11383m f48295q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5042c f48296r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11380k0(C5457x c5457x, float f8, InterfaceC11373h interfaceC11373h, C11383m c11383m, InterfaceC5042c interfaceC5042c) {
        super(1);
        this.f48292n = c5457x;
        this.f48293o = f8;
        this.f48294p = interfaceC11373h;
        this.f48295q = c11383m;
        this.f48296r = interfaceC5042c;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        long longValue = ((Number) obj).longValue();
        Object obj2 = this.f48292n.f22113m;
        AbstractC5444k.m9025e(obj2);
        AbstractC11365d.m18582m((C11379k) obj2, longValue, this.f48293o, this.f48294p, this.f48295q, this.f48296r);
        return C0900B.f3255a;
    }
}
