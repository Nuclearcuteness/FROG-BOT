package p363p4;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Map;
import p050F6.C1119A;
import p195W6.AbstractC5444k;

/* renamed from: p4.c */
/* loaded from: classes.dex */
public final class C10615c implements Parcelable {

    @Deprecated
    public static final Parcelable.Creator<C10615c> CREATOR = new C10614b(0);

    /* renamed from: m */
    public final String f45286m;

    /* renamed from: n */
    public final Map f45287n;

    public C10615c(String str, Map map) {
        this.f45286m = str;
        this.f45287n = map;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10615c)) {
            return false;
        }
        C10615c c10615c = (C10615c) obj;
        return AbstractC5444k.m9023c(this.f45286m, c10615c.f45286m) && AbstractC5444k.m9023c(this.f45287n, c10615c.f45287n);
    }

    public final int hashCode() {
        return this.f45287n.hashCode() + (this.f45286m.hashCode() * 31);
    }

    public final String toString() {
        return "Key(key=" + this.f45286m + ", extras=" + this.f45287n + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        parcel.writeString(this.f45286m);
        Map map = this.f45287n;
        parcel.writeInt(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            parcel.writeString(str);
            parcel.writeString(str2);
        }
    }

    public /* synthetic */ C10615c(String str) {
        this(str, C1119A.f3913m);
    }
}
