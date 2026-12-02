package p395t2;

import java.util.concurrent.Executor;
import p037E2.InterfaceC0736r;
import p172U1.C4662M;
import p236b2.C6319e;
import p367q.ExecutorC10653a;

/* renamed from: t2.y */
/* loaded from: classes3.dex */
public abstract class AbstractC11002y {

    /* renamed from: a */
    public final C6319e f46757a;

    /* renamed from: b */
    public final InterfaceC0736r f46758b;

    /* renamed from: d */
    public long f46760d;

    /* renamed from: c */
    public Executor f46759c = new ExecutorC10653a(1);

    /* renamed from: e */
    public long f46761e = -9223372036854775807L;

    public AbstractC11002y(C6319e c6319e, InterfaceC0736r interfaceC0736r) {
        this.f46757a = c6319e;
        this.f46758b = interfaceC0736r;
    }

    /* renamed from: a */
    public abstract AbstractC10977C mo15863a(C4662M c4662m);

    /* renamed from: b */
    public abstract AbstractC11002y mo15864b(long j8);

    /* renamed from: c */
    public abstract AbstractC11002y mo15865c(Executor executor);

    /* renamed from: d */
    public abstract AbstractC11002y mo15866d(long j8);
}
