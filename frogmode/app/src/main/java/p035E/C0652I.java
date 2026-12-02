package p035E;

import java.util.Comparator;
import p442z0.AbstractC12295c;

/* renamed from: E.I */
/* loaded from: classes3.dex */
public final class C0652I implements Comparator {

    /* renamed from: m */
    public final /* synthetic */ int f2320m;

    /* renamed from: n */
    public final /* synthetic */ C0698o0 f2321n;

    public /* synthetic */ C0652I(C0698o0 c0698o0, int i8) {
        this.f2320m = i8;
        this.f2321n = c0698o0;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f2320m) {
            case 0:
                Object key = ((InterfaceC0664V) obj).getKey();
                C0698o0 c0698o0 = this.f2321n;
                return AbstractC12295c.m19535l(Integer.valueOf(c0698o0.mo1532b(key)), Integer.valueOf(c0698o0.mo1532b(((InterfaceC0664V) obj2).getKey())));
            default:
                Object key2 = ((InterfaceC0664V) obj2).getKey();
                C0698o0 c0698o02 = this.f2321n;
                return AbstractC12295c.m19535l(Integer.valueOf(c0698o02.mo1532b(key2)), Integer.valueOf(c0698o02.mo1532b(((InterfaceC0664V) obj).getKey())));
        }
    }
}
