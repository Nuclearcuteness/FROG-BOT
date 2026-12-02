package p140Q3;

import android.os.Parcel;
import android.util.SparseIntArray;
import p188W.AbstractC5147m;
import p384s.C10825e;

/* renamed from: Q3.c */
/* loaded from: classes3.dex */
public final class C3658c extends AbstractC3657b {

    /* renamed from: d */
    public final SparseIntArray f13274d;

    /* renamed from: e */
    public final Parcel f13275e;

    /* renamed from: f */
    public final int f13276f;

    /* renamed from: g */
    public final int f13277g;

    /* renamed from: h */
    public final String f13278h;

    /* renamed from: i */
    public int f13279i;

    /* renamed from: j */
    public int f13280j;

    /* renamed from: k */
    public int f13281k;

    public C3658c(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new C10825e(0), new C10825e(0), new C10825e(0));
    }

    @Override // p140Q3.AbstractC3657b
    /* renamed from: a */
    public final C3658c mo6820a() {
        Parcel parcel = this.f13275e;
        int dataPosition = parcel.dataPosition();
        int i8 = this.f13280j;
        if (i8 == this.f13276f) {
            i8 = this.f13277g;
        }
        return new C3658c(parcel, dataPosition, i8, AbstractC5147m.m8448s(new StringBuilder(), this.f13278h, "  "), this.f13271a, this.f13272b, this.f13273c);
    }

    @Override // p140Q3.AbstractC3657b
    /* renamed from: e */
    public final boolean mo6824e(int i8) {
        while (this.f13280j < this.f13277g) {
            int i9 = this.f13281k;
            if (i9 == i8) {
                return true;
            }
            if (String.valueOf(i9).compareTo(String.valueOf(i8)) > 0) {
                return false;
            }
            int i10 = this.f13280j;
            Parcel parcel = this.f13275e;
            parcel.setDataPosition(i10);
            int readInt = parcel.readInt();
            this.f13281k = parcel.readInt();
            this.f13280j += readInt;
        }
        return this.f13281k == i8;
    }

    @Override // p140Q3.AbstractC3657b
    /* renamed from: i */
    public final void mo6828i(int i8) {
        int i9 = this.f13279i;
        SparseIntArray sparseIntArray = this.f13274d;
        Parcel parcel = this.f13275e;
        if (i9 >= 0) {
            int i10 = sparseIntArray.get(i9);
            int dataPosition = parcel.dataPosition();
            parcel.setDataPosition(i10);
            parcel.writeInt(dataPosition - i10);
            parcel.setDataPosition(dataPosition);
        }
        this.f13279i = i8;
        sparseIntArray.put(i8, parcel.dataPosition());
        parcel.writeInt(0);
        parcel.writeInt(i8);
    }

    public C3658c(Parcel parcel, int i8, int i9, String str, C10825e c10825e, C10825e c10825e2, C10825e c10825e3) {
        super(c10825e, c10825e2, c10825e3);
        this.f13274d = new SparseIntArray();
        this.f13279i = -1;
        this.f13281k = -1;
        this.f13275e = parcel;
        this.f13276f = i8;
        this.f13277g = i9;
        this.f13280j = i8;
        this.f13278h = str;
    }
}
