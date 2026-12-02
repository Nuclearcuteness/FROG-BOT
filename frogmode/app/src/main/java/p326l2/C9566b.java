package p326l2;

import java.util.concurrent.Executor;
import p172U1.C4662M;
import p236b2.C6319e;
import p317k2.C8976e;
import p395t2.AbstractC10977C;
import p395t2.AbstractC11002y;

/* renamed from: l2.b */
/* loaded from: classes3.dex */
public final class C9566b extends AbstractC11002y {
    public C9566b(C6319e c6319e) {
        super(c6319e, new C8976e());
    }

    @Override // p395t2.AbstractC11002y
    /* renamed from: a */
    public final AbstractC10977C mo15863a(C4662M c4662m) {
        return new C9567c(c4662m, this.f46758b, this.f46757a, this.f46759c, this.f46760d, this.f46761e);
    }

    @Override // p395t2.AbstractC11002y
    /* renamed from: b */
    public final AbstractC11002y mo15864b(long j8) {
        this.f46761e = j8;
        return this;
    }

    @Override // p395t2.AbstractC11002y
    /* renamed from: c */
    public final AbstractC11002y mo15865c(Executor executor) {
        this.f46759c = executor;
        return this;
    }

    @Override // p395t2.AbstractC11002y
    /* renamed from: d */
    public final AbstractC11002y mo15866d(long j8) {
        this.f46760d = j8;
        return this;
    }
}
