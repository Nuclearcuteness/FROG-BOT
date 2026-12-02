package p172U1;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.UUID;
import p199X1.AbstractC5617G;
import p304j$.util.Objects;

/* renamed from: U1.n */
/* loaded from: classes3.dex */
public final class C4701n implements Comparator, Parcelable {
    public static final Parcelable.Creator<C4701n> CREATOR = new C4697l(0);

    /* renamed from: m */
    public final C4699m[] f18402m;

    /* renamed from: n */
    public int f18403n;

    /* renamed from: o */
    public final String f18404o;

    /* renamed from: p */
    public final int f18405p;

    public C4701n(String str, ArrayList arrayList) {
        this(str, false, (C4699m[]) arrayList.toArray(new C4699m[0]));
    }

    /* renamed from: a */
    public final C4701n m7789a(String str) {
        return Objects.equals(this.f18404o, str) ? this : new C4701n(str, false, this.f18402m);
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        C4699m c4699m = (C4699m) obj;
        C4699m c4699m2 = (C4699m) obj2;
        UUID uuid = AbstractC4687g.f18334a;
        return uuid.equals(c4699m.f18386n) ? uuid.equals(c4699m2.f18386n) ? 0 : 1 : c4699m.f18386n.compareTo(c4699m2.f18386n);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C4701n.class == obj.getClass()) {
            C4701n c4701n = (C4701n) obj;
            if (Objects.equals(this.f18404o, c4701n.f18404o) && Arrays.equals(this.f18402m, c4701n.f18402m)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.f18403n == 0) {
            String str = this.f18404o;
            this.f18403n = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.f18402m);
        }
        return this.f18403n;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        parcel.writeString(this.f18404o);
        parcel.writeTypedArray(this.f18402m, 0);
    }

    public C4701n(C4699m... c4699mArr) {
        this(null, true, c4699mArr);
    }

    public C4701n(String str, boolean z8, C4699m... c4699mArr) {
        this.f18404o = str;
        c4699mArr = z8 ? (C4699m[]) c4699mArr.clone() : c4699mArr;
        this.f18402m = c4699mArr;
        this.f18405p = c4699mArr.length;
        Arrays.sort(c4699mArr, this);
    }

    public C4701n(Parcel parcel) {
        this.f18404o = parcel.readString();
        C4699m[] c4699mArr = (C4699m[]) parcel.createTypedArray(C4699m.CREATOR);
        String str = AbstractC5617G.f22445a;
        this.f18402m = c4699mArr;
        this.f18405p = c4699mArr.length;
    }
}
