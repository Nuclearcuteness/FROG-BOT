package p035E;

import java.util.Comparator;
import p442z0.AbstractC12295c;

/* renamed from: E.H */
/* loaded from: classes3.dex */
public final class C0651H implements Comparator {

    /* renamed from: m */
    public final /* synthetic */ int f2318m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC0660Q f2319n;

    public /* synthetic */ C0651H(InterfaceC0660Q interfaceC0660Q, int i8) {
        this.f2318m = i8;
        this.f2319n = interfaceC0660Q;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f2318m) {
            case 0:
                Object key = ((InterfaceC0664V) obj).getKey();
                InterfaceC0660Q interfaceC0660Q = this.f2319n;
                return AbstractC12295c.m19535l(Integer.valueOf(interfaceC0660Q.mo1532b(key)), Integer.valueOf(interfaceC0660Q.mo1532b(((InterfaceC0664V) obj2).getKey())));
            default:
                Object key2 = ((InterfaceC0664V) obj2).getKey();
                InterfaceC0660Q interfaceC0660Q2 = this.f2319n;
                return AbstractC12295c.m19535l(Integer.valueOf(interfaceC0660Q2.mo1532b(key2)), Integer.valueOf(interfaceC0660Q2.mo1532b(((InterfaceC0664V) obj).getKey())));
        }
    }
}
