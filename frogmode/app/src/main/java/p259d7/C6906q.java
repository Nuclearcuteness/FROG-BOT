package p259d7;

import java.util.Iterator;
import p041E6.C0919r;
import p204X6.InterfaceC5668a;
import p266e7.C7035b;
import p266e7.C7036c;
import p414v7.C11620u;

/* renamed from: d7.q */
/* loaded from: classes3.dex */
public final class C6906q implements Iterable, InterfaceC5668a {

    /* renamed from: m */
    public final /* synthetic */ int f27712m;

    /* renamed from: n */
    public final /* synthetic */ Object f27713n;

    public /* synthetic */ C6906q(int i8, Object obj) {
        this.f27712m = i8;
        this.f27713n = obj;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f27712m) {
            case 0:
                return new C7035b((C7036c) this.f27713n);
            default:
                return new C0919r((C11620u) this.f27713n);
        }
    }
}
