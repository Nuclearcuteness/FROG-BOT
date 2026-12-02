package p274f6;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
import p085J7.AbstractC1957d;
import p110M5.InterfaceC3092k;
import p134P5.C3563z;
import p142Q5.AbstractC3703a;

/* renamed from: f6.d */
/* loaded from: classes3.dex */
public final class C7323d extends AbstractC3703a implements InterfaceC3092k {
    public static final Parcelable.Creator<C7323d> CREATOR = new C3563z(10);

    /* renamed from: m */
    public final ArrayList f30084m;

    /* renamed from: n */
    public final String f30085n;

    public C7323d(String str, ArrayList arrayList) {
        this.f30084m = arrayList;
        this.f30085n = str;
    }

    @Override // p110M5.InterfaceC3092k
    /* renamed from: a */
    public final Status mo2778a() {
        return this.f30085n != null ? Status.f26694q : Status.f26696s;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int m4063X = AbstractC1957d.m4063X(parcel, 20293);
        AbstractC1957d.m4059T(parcel, 1, this.f30084m);
        AbstractC1957d.m4058S(parcel, 2, this.f30085n);
        AbstractC1957d.m4064Y(parcel, m4063X);
    }
}
