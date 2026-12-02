package p443z1;

import java.io.File;
import java.util.LinkedHashSet;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p290h4.C7572c;

/* renamed from: z1.n */
/* loaded from: classes.dex */
public final class C12346n extends AbstractC5445l implements InterfaceC5040a {

    /* renamed from: n */
    public final /* synthetic */ int f52139n;

    /* renamed from: o */
    public final /* synthetic */ C12309L f52140o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C12346n(C12309L c12309l, int i8) {
        super(0);
        this.f52139n = i8;
        this.f52140o = c12309l;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f52139n) {
            case 0:
                return ((C12316T) this.f52140o.f52027v.getValue()).f52056b;
            default:
                C12313P c12313p = this.f52140o.f52018m;
                File canonicalFile = ((File) c12313p.f52041b.mo15a()).getCanonicalFile();
                synchronized (C12313P.f52039d) {
                    String absolutePath = canonicalFile.getAbsolutePath();
                    LinkedHashSet linkedHashSet = C12313P.f52038c;
                    if (linkedHashSet.contains(absolutePath)) {
                        throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                    }
                    AbstractC5444k.m9027g(absolutePath, "path");
                    linkedHashSet.add(absolutePath);
                }
                return new C12316T(canonicalFile, (C12332e0) c12313p.f52040a.mo350c(canonicalFile), new C7572c(7, canonicalFile));
        }
    }
}
