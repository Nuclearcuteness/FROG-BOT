package p172U1;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.UUID;
import p008B.AbstractC0203L;
import p199X1.AbstractC5617G;
import p304j$.util.Objects;

/* renamed from: U1.m */
/* loaded from: classes3.dex */
public final class C4699m implements Parcelable {
    public static final Parcelable.Creator<C4699m> CREATOR = new C4697l(1);

    /* renamed from: m */
    public int f18385m;

    /* renamed from: n */
    public final UUID f18386n;

    /* renamed from: o */
    public final String f18387o;

    /* renamed from: p */
    public final String f18388p;

    /* renamed from: q */
    public final byte[] f18389q;

    public C4699m(UUID uuid, String str, String str2, byte[] bArr) {
        uuid.getClass();
        this.f18386n = uuid;
        this.f18387o = str;
        str2.getClass();
        this.f18388p = AbstractC4668T.m7742q(str2);
        this.f18389q = bArr;
    }

    /* renamed from: a */
    public final boolean m7778a(UUID uuid) {
        UUID uuid2 = AbstractC4687g.f18334a;
        UUID uuid3 = this.f18386n;
        return uuid2.equals(uuid3) || uuid.equals(uuid3);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C4699m)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        C4699m c4699m = (C4699m) obj;
        return Objects.equals(this.f18387o, c4699m.f18387o) && Objects.equals(this.f18388p, c4699m.f18388p) && Objects.equals(this.f18386n, c4699m.f18386n) && Arrays.equals(this.f18389q, c4699m.f18389q);
    }

    public final int hashCode() {
        if (this.f18385m == 0) {
            int hashCode = this.f18386n.hashCode() * 31;
            String str = this.f18387o;
            this.f18385m = Arrays.hashCode(this.f18389q) + AbstractC0203L.m503d((hashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.f18388p);
        }
        return this.f18385m;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        UUID uuid = this.f18386n;
        parcel.writeLong(uuid.getMostSignificantBits());
        parcel.writeLong(uuid.getLeastSignificantBits());
        parcel.writeString(this.f18387o);
        parcel.writeString(this.f18388p);
        parcel.writeByteArray(this.f18389q);
    }

    public C4699m(Parcel parcel) {
        this.f18386n = new UUID(parcel.readLong(), parcel.readLong());
        this.f18387o = parcel.readString();
        String readString = parcel.readString();
        String str = AbstractC5617G.f22445a;
        this.f18388p = readString;
        this.f18389q = parcel.createByteArray();
    }
}
