package p071I1;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import p023C5.C0463a;

/* renamed from: I1.c */
/* loaded from: classes3.dex */
public final class C1692c implements Parcelable {
    public static final Parcelable.Creator<C1692c> CREATOR = new C0463a(12);

    /* renamed from: m */
    public final ArrayList f5988m;

    /* renamed from: n */
    public final ArrayList f5989n;

    public C1692c(Parcel parcel) {
        this.f5988m = parcel.createStringArrayList();
        this.f5989n = parcel.createTypedArrayList(C1690b.CREATOR);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        parcel.writeStringList(this.f5988m);
        parcel.writeTypedList(this.f5989n);
    }
}
