package p395t2;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p058G5.C1300c;
import p129P.AbstractC3489c;
import p134P5.C3563z;
import p172U1.C4662M;
import p172U1.C4692i0;
import p199X1.AbstractC5617G;
import p304j$.util.Objects;

/* renamed from: t2.q */
/* loaded from: classes3.dex */
public final class C10994q implements Parcelable {
    public static final Parcelable.Creator<C10994q> CREATOR = new C3563z(15);

    /* renamed from: m */
    public final String f46720m;

    /* renamed from: n */
    public final Uri f46721n;

    /* renamed from: o */
    public final String f46722o;

    /* renamed from: p */
    public final List f46723p;

    /* renamed from: q */
    public final byte[] f46724q;

    /* renamed from: r */
    public final String f46725r;

    /* renamed from: s */
    public final byte[] f46726s;

    /* renamed from: t */
    public final C10992o f46727t;

    /* renamed from: u */
    public final C10993p f46728u;

    public C10994q(String str, Uri uri, String str2, List list, byte[] bArr, String str3, byte[] bArr2, C10992o c10992o, C10993p c10993p) {
        int m9268M = AbstractC5617G.m9268M(uri, str2);
        if (m9268M == 0 || m9268M == 2 || m9268M == 1) {
            AbstractC3489c.m6488y("customCacheKey must be null for type: " + m9268M, str3 == null);
            this.f46727t = null;
            this.f46728u = c10993p;
        } else {
            this.f46727t = c10992o;
            this.f46728u = null;
        }
        this.f46720m = str;
        this.f46721n = uri;
        this.f46722o = str2;
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList);
        this.f46723p = Collections.unmodifiableList(arrayList);
        this.f46724q = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
        this.f46725r = str3;
        this.f46726s = bArr2 != null ? Arrays.copyOf(bArr2, bArr2.length) : AbstractC5617G.f22446b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.ArrayList] */
    /* renamed from: a */
    public final C10994q m17971a(C10994q c10994q) {
        List list;
        AbstractC3489c.m6489z(this.f46720m.equals(c10994q.f46720m));
        List list2 = this.f46723p;
        if (!list2.isEmpty()) {
            List list3 = c10994q.f46723p;
            if (!list3.isEmpty()) {
                list = new ArrayList(list2);
                for (int i8 = 0; i8 < list3.size(); i8++) {
                    C4692i0 c4692i0 = (C4692i0) list3.get(i8);
                    if (!list.contains(c4692i0)) {
                        list.add(c4692i0);
                    }
                }
                return new C10994q(this.f46720m, c10994q.f46721n, c10994q.f46722o, list, c10994q.f46724q, c10994q.f46725r, c10994q.f46726s, c10994q.f46727t, c10994q.f46728u);
            }
        }
        list = Collections.EMPTY_LIST;
        return new C10994q(this.f46720m, c10994q.f46721n, c10994q.f46722o, list, c10994q.f46724q, c10994q.f46725r, c10994q.f46726s, c10994q.f46727t, c10994q.f46728u);
    }

    /* renamed from: b */
    public final C4662M m17972b(C1300c c1300c) {
        String str = this.f46720m;
        str.getClass();
        c1300c.f4445b = str;
        c1300c.f4446c = this.f46721n;
        c1300c.f4451h = this.f46725r;
        c1300c.f4447d = this.f46722o;
        c1300c.m2684e(this.f46723p);
        return c1300c.m2680a();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C10994q)) {
            return false;
        }
        C10994q c10994q = (C10994q) obj;
        return this.f46720m.equals(c10994q.f46720m) && this.f46721n.equals(c10994q.f46721n) && Objects.equals(this.f46722o, c10994q.f46722o) && this.f46723p.equals(c10994q.f46723p) && Arrays.equals(this.f46724q, c10994q.f46724q) && Objects.equals(this.f46725r, c10994q.f46725r) && Arrays.equals(this.f46726s, c10994q.f46726s) && Objects.equals(this.f46727t, c10994q.f46727t) && Objects.equals(this.f46728u, c10994q.f46728u);
    }

    public final int hashCode() {
        int hashCode = (this.f46721n.hashCode() + (this.f46720m.hashCode() * 961)) * 31;
        String str = this.f46722o;
        int hashCode2 = (Arrays.hashCode(this.f46724q) + ((this.f46723p.hashCode() + ((hashCode + (str != null ? str.hashCode() : 0)) * 31)) * 31)) * 31;
        String str2 = this.f46725r;
        int hashCode3 = (Arrays.hashCode(this.f46726s) + ((hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31)) * 31;
        C10992o c10992o = this.f46727t;
        int hashCode4 = (hashCode3 + (c10992o != null ? c10992o.hashCode() : 0)) * 31;
        C10993p c10993p = this.f46728u;
        return hashCode4 + (c10993p != null ? c10993p.hashCode() : 0);
    }

    public final String toString() {
        return this.f46722o + ":" + this.f46720m;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        parcel.writeString(this.f46720m);
        parcel.writeString(this.f46721n.toString());
        parcel.writeString(this.f46722o);
        List list = this.f46723p;
        parcel.writeInt(list.size());
        for (int i9 = 0; i9 < list.size(); i9++) {
            parcel.writeParcelable((Parcelable) list.get(i9), 0);
        }
        parcel.writeByteArray(this.f46724q);
        parcel.writeString(this.f46725r);
        parcel.writeByteArray(this.f46726s);
        parcel.writeParcelable(this.f46727t, 0);
        parcel.writeParcelable(this.f46728u, 0);
    }

    public C10994q(Parcel parcel) {
        String readString = parcel.readString();
        String str = AbstractC5617G.f22445a;
        this.f46720m = readString;
        this.f46721n = Uri.parse(parcel.readString());
        this.f46722o = parcel.readString();
        int readInt = parcel.readInt();
        ArrayList arrayList = new ArrayList(readInt);
        for (int i8 = 0; i8 < readInt; i8++) {
            arrayList.add((C4692i0) parcel.readParcelable(C4692i0.class.getClassLoader()));
        }
        this.f46723p = Collections.unmodifiableList(arrayList);
        this.f46724q = parcel.createByteArray();
        this.f46725r = parcel.readString();
        this.f46726s = parcel.createByteArray();
        this.f46727t = (C10992o) parcel.readParcelable(C10992o.class.getClassLoader());
        this.f46728u = (C10993p) parcel.readParcelable(C10993p.class.getClassLoader());
    }
}
