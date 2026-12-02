package p278g1;

import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5445l;
import p195W6.C5456w;
import p244c1.C6455j;
import p244c1.EnumC6458m;

/* renamed from: g1.r */
/* loaded from: classes3.dex */
public final class C7391r extends AbstractC5445l implements InterfaceC5040a {

    /* renamed from: n */
    public final /* synthetic */ C5456w f30285n;

    /* renamed from: o */
    public final /* synthetic */ C7392s f30286o;

    /* renamed from: p */
    public final /* synthetic */ C6455j f30287p;

    /* renamed from: q */
    public final /* synthetic */ long f30288q;

    /* renamed from: r */
    public final /* synthetic */ long f30289r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7391r(C5456w c5456w, C7392s c7392s, C6455j c6455j, long j8, long j9) {
        super(0);
        this.f30285n = c5456w;
        this.f30286o = c7392s;
        this.f30287p = c6455j;
        this.f30288q = j8;
        this.f30289r = j9;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        C7392s c7392s = this.f30286o;
        InterfaceC7395v positionProvider = c7392s.getPositionProvider();
        EnumC6458m parentLayoutDirection = c7392s.getParentLayoutDirection();
        this.f30285n.f22112m = positionProvider.mo5528a(this.f30287p, this.f30288q, parentLayoutDirection, this.f30289r);
        return C0900B.f3255a;
    }
}
