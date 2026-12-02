package p083J5;

import android.os.Bundle;
import android.os.Parcel;
import com.google.android.gms.internal.cast.AbstractC6753u;
import p229a6.AbstractBinderC6024a;
import p283g6.C7516d;

/* renamed from: J5.p */
/* loaded from: classes3.dex */
public final class BinderC1944p extends AbstractBinderC6024a implements InterfaceC1933e {

    /* renamed from: f */
    public final /* synthetic */ int f7015f;

    /* renamed from: g */
    public final /* synthetic */ C7516d f7016g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinderC1944p(int i8, C7516d c7516d) {
        super("com.google.android.gms.cast.internal.IBundleCallback", 1);
        this.f7015f = i8;
        this.f7016g = c7516d;
    }

    @Override // p229a6.AbstractBinderC6024a
    /* renamed from: P1 */
    public final boolean mo2177P1(int i8, Parcel parcel, Parcel parcel2) {
        if (i8 != 1) {
            return false;
        }
        Bundle bundle = (Bundle) AbstractC6753u.m12044a(parcel, Bundle.CREATOR);
        AbstractC6753u.m12045b(parcel);
        mo3980e0(bundle);
        return true;
    }

    @Override // p083J5.InterfaceC1933e
    /* renamed from: e0 */
    public final void mo3980e0(Bundle bundle) {
        switch (this.f7015f) {
            case 0:
                this.f7016g.m13036b(bundle);
                break;
            case 1:
                this.f7016g.m13036b(bundle);
                break;
            default:
                this.f7016g.m13036b(bundle);
                break;
        }
    }
}
