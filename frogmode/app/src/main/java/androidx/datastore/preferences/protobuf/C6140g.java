package androidx.datastore.preferences.protobuf;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;
import p008B.AbstractC0203L;
import p140Q3.AbstractC3656a;
import p187V7.C5050b;
import p188W.AbstractC5147m;
import p194W5.C5429g;
import p349o.AbstractC10303E;

/* renamed from: androidx.datastore.preferences.protobuf.g */
/* loaded from: classes.dex */
public class C6140g implements Iterable, Serializable {

    /* renamed from: o */
    public static final C6140g f24691o = new C6140g(AbstractC6103A.f24614b);

    /* renamed from: p */
    public static final InterfaceC6138f f24692p;

    /* renamed from: m */
    public int f24693m = 0;

    /* renamed from: n */
    public final byte[] f24694n;

    static {
        f24692p = AbstractC6132c.m10408a() ? new C6142h() : new C5429g(6);
    }

    public C6140g(byte[] bArr) {
        bArr.getClass();
        this.f24694n = bArr;
    }

    /* renamed from: b */
    public static int m10423b(int i8, int i9, int i10) {
        int i11 = i9 - i8;
        if ((i8 | i9 | i11 | (i10 - i9)) >= 0) {
            return i11;
        }
        if (i8 < 0) {
            throw new IndexOutOfBoundsException(AbstractC0203L.m513n("Beginning index: ", i8, " < 0"));
        }
        if (i9 < i8) {
            throw new IndexOutOfBoundsException(AbstractC0203L.m509j(i8, i9, "Beginning index larger than ending index: ", ", "));
        }
        throw new IndexOutOfBoundsException(AbstractC0203L.m509j(i9, i10, "End index: ", " >= "));
    }

    /* renamed from: h */
    public static C6140g m10424h(byte[] bArr, int i8, int i9) {
        m10423b(i8, i8 + i9, bArr.length);
        return new C6140g(f24692p.mo8980d(bArr, i8, i9));
    }

    /* renamed from: a */
    public byte mo10418a(int i8) {
        return this.f24694n[i8];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C6140g) || size() != ((C6140g) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (!(obj instanceof C6140g)) {
            return obj.equals(this);
        }
        C6140g c6140g = (C6140g) obj;
        int i8 = this.f24693m;
        int i9 = c6140g.f24693m;
        if (i8 != 0 && i9 != 0 && i8 != i9) {
            return false;
        }
        int size = size();
        if (size > c6140g.size()) {
            throw new IllegalArgumentException("Length too large: " + size + size());
        }
        if (size > c6140g.size()) {
            StringBuilder m16470x = AbstractC10303E.m16470x("Ran off end of other: 0, ", size, ", ");
            m16470x.append(c6140g.size());
            throw new IllegalArgumentException(m16470x.toString());
        }
        int mo10420k = mo10420k() + size;
        int mo10420k2 = mo10420k();
        int mo10420k3 = c6140g.mo10420k();
        while (mo10420k2 < mo10420k) {
            if (this.f24694n[mo10420k2] != c6140g.f24694n[mo10420k3]) {
                return false;
            }
            mo10420k2++;
            mo10420k3++;
        }
        return true;
    }

    public final int hashCode() {
        int i8 = this.f24693m;
        if (i8 != 0) {
            return i8;
        }
        int size = size();
        int mo10420k = mo10420k();
        int i9 = size;
        for (int i10 = mo10420k; i10 < mo10420k + size; i10++) {
            i9 = (i9 * 31) + this.f24694n[i10];
        }
        if (i9 == 0) {
            i9 = 1;
        }
        this.f24693m = i9;
        return i9;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C5050b(this);
    }

    /* renamed from: j */
    public void mo10419j(int i8, byte[] bArr) {
        System.arraycopy(this.f24694n, 0, bArr, 0, i8);
    }

    /* renamed from: k */
    public int mo10420k() {
        return 0;
    }

    /* renamed from: l */
    public byte mo10421l(int i8) {
        return this.f24694n[i8];
    }

    public int size() {
        return this.f24694n.length;
    }

    public final String toString() {
        C6140g c6136e;
        String sb;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            sb = AbstractC3656a.m6815v(this);
        } else {
            StringBuilder sb2 = new StringBuilder();
            int m10423b = m10423b(0, 47, size());
            if (m10423b == 0) {
                c6136e = f24691o;
            } else {
                c6136e = new C6136e(this.f24694n, mo10420k(), m10423b);
            }
            sb2.append(AbstractC3656a.m6815v(c6136e));
            sb2.append("...");
            sb = sb2.toString();
        }
        return AbstractC5147m.m8448s(AbstractC5147m.m8450u("<ByteString@", size, hexString, " size=", " contents=\""), sb, "\">");
    }
}
