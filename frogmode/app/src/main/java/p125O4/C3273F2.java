package p125O4;

import java.util.Comparator;
import p093K6.C2715b;
import p264e5.C6976W;
import p379r2.InterfaceC10772x;

/* renamed from: O4.F2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3273F2 implements Comparator {

    /* renamed from: m */
    public final /* synthetic */ int f11805m;

    /* renamed from: n */
    public final /* synthetic */ Object f11806n;

    public /* synthetic */ C3273F2(int i8, Object obj) {
        this.f11805m = i8;
        this.f11806n = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f11805m) {
            case 0:
                return ((Number) ((C2715b) this.f11806n).mo3i(obj, obj2)).intValue();
            case 1:
                return ((Number) ((C6976W) this.f11806n).mo3i(obj, obj2)).intValue();
            default:
                InterfaceC10772x interfaceC10772x = (InterfaceC10772x) this.f11806n;
                return interfaceC10772x.mo17253a(obj2) - interfaceC10772x.mo17253a(obj);
        }
    }
}
