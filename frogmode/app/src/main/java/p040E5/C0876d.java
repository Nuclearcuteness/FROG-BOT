package p040E5;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import p008B.AbstractC0203L;
import p083J5.AbstractC1929a;
import p085J7.AbstractC1957d;
import p142Q5.AbstractC3703a;

/* renamed from: E5.d */
/* loaded from: classes3.dex */
public final class C0876d extends AbstractC3703a {
    public static final Parcelable.Creator<C0876d> CREATOR = new C0895w(17);

    /* renamed from: m */
    public final String f3127m;

    /* renamed from: n */
    public final String f3128n;

    /* renamed from: o */
    public final ArrayList f3129o;

    /* renamed from: p */
    public final String f3130p;

    /* renamed from: q */
    public final Uri f3131q;

    /* renamed from: r */
    public final String f3132r;

    /* renamed from: s */
    public final String f3133s;

    /* renamed from: t */
    public final Boolean f3134t;

    /* renamed from: u */
    public final Boolean f3135u;

    public C0876d(String str, String str2, ArrayList arrayList, String str3, Uri uri, String str4, String str5, Boolean bool, Boolean bool2) {
        this.f3127m = str;
        this.f3128n = str2;
        this.f3129o = arrayList;
        this.f3130p = str3;
        this.f3131q = uri;
        this.f3132r = str4;
        this.f3133s = str5;
        this.f3134t = bool;
        this.f3135u = bool2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0876d)) {
            return false;
        }
        C0876d c0876d = (C0876d) obj;
        return AbstractC1929a.m3974e(this.f3127m, c0876d.f3127m) && AbstractC1929a.m3974e(this.f3128n, c0876d.f3128n) && AbstractC1929a.m3974e(this.f3129o, c0876d.f3129o) && AbstractC1929a.m3974e(this.f3130p, c0876d.f3130p) && AbstractC1929a.m3974e(this.f3131q, c0876d.f3131q) && AbstractC1929a.m3974e(this.f3132r, c0876d.f3132r) && AbstractC1929a.m3974e(this.f3133s, c0876d.f3133s);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3127m, this.f3128n, this.f3129o, this.f3130p, this.f3131q, this.f3132r});
    }

    public final String toString() {
        ArrayList arrayList = this.f3129o;
        int size = arrayList == null ? 0 : arrayList.size();
        String valueOf = String.valueOf(this.f3131q);
        StringBuilder sb = new StringBuilder("applicationId: ");
        sb.append(this.f3127m);
        sb.append(", name: ");
        sb.append(this.f3128n);
        sb.append(", namespaces.count: ");
        sb.append(size);
        sb.append(", senderAppIdentifier: ");
        AbstractC0203L.m525z(sb, this.f3130p, ", senderAppLaunchUrl: ", valueOf, ", iconUrl: ");
        sb.append(this.f3132r);
        sb.append(", type: ");
        sb.append(this.f3133s);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int m4063X = AbstractC1957d.m4063X(parcel, 20293);
        AbstractC1957d.m4058S(parcel, 2, this.f3127m);
        AbstractC1957d.m4058S(parcel, 3, this.f3128n);
        AbstractC1957d.m4059T(parcel, 5, Collections.unmodifiableList(this.f3129o));
        AbstractC1957d.m4058S(parcel, 6, this.f3130p);
        AbstractC1957d.m4057R(parcel, 7, this.f3131q, i8);
        AbstractC1957d.m4058S(parcel, 8, this.f3132r);
        AbstractC1957d.m4058S(parcel, 9, this.f3133s);
        AbstractC1957d.m4051L(parcel, 10, this.f3134t);
        AbstractC1957d.m4051L(parcel, 11, this.f3135u);
        AbstractC1957d.m4064Y(parcel, m4063X);
    }
}
