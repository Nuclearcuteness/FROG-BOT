package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import p023C5.C0463a;
import p085J7.AbstractC1957d;
import p134P5.AbstractC3556s;
import p142Q5.AbstractC3703a;

/* loaded from: classes3.dex */
public final class Scope extends AbstractC3703a implements ReflectedParcelable {
    public static final Parcelable.Creator<Scope> CREATOR = new C0463a(21);

    /* renamed from: m */
    public final int f26692m;

    /* renamed from: n */
    public final String f26693n;

    public Scope(int i8, String str) {
        AbstractC3556s.m6543d(str, "scopeUri must not be null or empty");
        this.f26692m = i8;
        this.f26693n = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Scope)) {
            return false;
        }
        return this.f26693n.equals(((Scope) obj).f26693n);
    }

    public final int hashCode() {
        return this.f26693n.hashCode();
    }

    public final String toString() {
        return this.f26693n;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int m4063X = AbstractC1957d.m4063X(parcel, 20293);
        AbstractC1957d.m4065Z(parcel, 1, 4);
        parcel.writeInt(this.f26692m);
        AbstractC1957d.m4058S(parcel, 2, this.f26693n);
        AbstractC1957d.m4064Y(parcel, m4063X);
    }
}
