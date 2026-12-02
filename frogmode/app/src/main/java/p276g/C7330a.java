package p276g;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import p134P5.C3563z;
import p195W6.AbstractC5444k;
import p244c1.AbstractC6456k;

/* renamed from: g.a */
/* loaded from: classes.dex */
public final class C7330a implements Parcelable {
    public static final Parcelable.Creator<C7330a> CREATOR = new C3563z(12);

    /* renamed from: m */
    public final int f30102m;

    /* renamed from: n */
    public final Intent f30103n;

    public C7330a(Intent intent, int i8) {
        this.f30102m = i8;
        this.f30103n = intent;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "ActivityResult{resultCode=" + AbstractC6456k.m11136s(this.f30102m) + ", data=" + this.f30103n + '}';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        AbstractC5444k.m9028h(parcel, "dest");
        parcel.writeInt(this.f30102m);
        Intent intent = this.f30103n;
        parcel.writeInt(intent == null ? 0 : 1);
        if (intent != null) {
            intent.writeToParcel(parcel, i8);
        }
    }
}
