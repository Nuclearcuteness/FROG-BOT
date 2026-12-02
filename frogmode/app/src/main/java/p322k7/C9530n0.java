package p322k7;

import java.util.concurrent.atomic.AtomicReference;
import p093K6.InterfaceC2717d;
import p331l7.AbstractC10070b;
import p331l7.AbstractC10071c;
import p331l7.AbstractC10072d;

/* renamed from: k7.n0 */
/* loaded from: classes.dex */
public final class C9530n0 extends AbstractC10072d {

    /* renamed from: a */
    public final AtomicReference f40150a = new AtomicReference(null);

    @Override // p331l7.AbstractC10072d
    /* renamed from: a */
    public final boolean mo15763a(AbstractC10070b abstractC10070b) {
        AtomicReference atomicReference = this.f40150a;
        if (atomicReference.get() != null) {
            return false;
        }
        atomicReference.set(AbstractC9502Z.f40085b);
        return true;
    }

    @Override // p331l7.AbstractC10072d
    /* renamed from: b */
    public final InterfaceC2717d[] mo15764b(AbstractC10070b abstractC10070b) {
        this.f40150a.set(null);
        return AbstractC10071c.f43195a;
    }
}
