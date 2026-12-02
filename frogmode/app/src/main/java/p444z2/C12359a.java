package p444z2;

import android.net.Uri;
import java.util.concurrent.Executor;
import java.util.regex.Matcher;
import p058G5.C1300c;
import p172U1.C4656H;
import p172U1.C4662M;
import p199X1.AbstractC5617G;
import p236b2.C6319e;
import p352o2.C10339b;
import p395t2.AbstractC10977C;
import p395t2.AbstractC11002y;
import p419w3.C11728C;

/* renamed from: z2.a */
/* loaded from: classes3.dex */
public final class C12359a extends AbstractC11002y {
    public C12359a(C6319e c6319e) {
        super(c6319e, new C11728C(2));
    }

    @Override // p395t2.AbstractC11002y
    /* renamed from: a */
    public final AbstractC10977C mo15863a(C4662M c4662m) {
        C1300c m7714a = c4662m.m7714a();
        C4656H c4656h = c4662m.f18121b;
        c4656h.getClass();
        Uri uri = c4656h.f18070a;
        String path = uri.getPath();
        if (path != null) {
            Matcher matcher = AbstractC5617G.f22451g.matcher(path);
            if (matcher.matches() && matcher.group(1) == null) {
                uri = Uri.withAppendedPath(uri, "Manifest");
            }
        }
        m7714a.f4446c = uri;
        return new C10339b(m7714a.m2680a(), this.f46758b, this.f46757a, this.f46759c, this.f46760d, this.f46761e, 1);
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
