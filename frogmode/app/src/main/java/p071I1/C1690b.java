package p071I1;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.lifecycle.EnumC6223p;
import java.util.ArrayList;
import p023C5.C0463a;

/* renamed from: I1.b */
/* loaded from: classes3.dex */
public final class C1690b implements Parcelable {
    public static final Parcelable.Creator<C1690b> CREATOR = new C0463a(11);

    /* renamed from: m */
    public final int[] f5974m;

    /* renamed from: n */
    public final ArrayList f5975n;

    /* renamed from: o */
    public final int[] f5976o;

    /* renamed from: p */
    public final int[] f5977p;

    /* renamed from: q */
    public final int f5978q;

    /* renamed from: r */
    public final String f5979r;

    /* renamed from: s */
    public final int f5980s;

    /* renamed from: t */
    public final int f5981t;

    /* renamed from: u */
    public final CharSequence f5982u;

    /* renamed from: v */
    public final int f5983v;

    /* renamed from: w */
    public final CharSequence f5984w;

    /* renamed from: x */
    public final ArrayList f5985x;

    /* renamed from: y */
    public final ArrayList f5986y;

    /* renamed from: z */
    public final boolean f5987z;

    public C1690b(C1688a c1688a) {
        int size = c1688a.f5954a.size();
        this.f5974m = new int[size * 6];
        if (!c1688a.f5960g) {
            throw new IllegalStateException("Not on back stack");
        }
        this.f5975n = new ArrayList(size);
        this.f5976o = new int[size];
        this.f5977p = new int[size];
        int i8 = 0;
        for (int i9 = 0; i9 < size; i9++) {
            C1683V c1683v = (C1683V) c1688a.f5954a.get(i9);
            int i10 = i8 + 1;
            this.f5974m[i8] = c1683v.f5934a;
            ArrayList arrayList = this.f5975n;
            AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u = c1683v.f5935b;
            arrayList.add(abstractComponentCallbacksC1710u != null ? abstractComponentCallbacksC1710u.f6078q : null);
            int[] iArr = this.f5974m;
            iArr[i10] = c1683v.f5936c ? 1 : 0;
            iArr[i8 + 2] = c1683v.f5937d;
            iArr[i8 + 3] = c1683v.f5938e;
            int i11 = i8 + 5;
            iArr[i8 + 4] = c1683v.f5939f;
            i8 += 6;
            iArr[i11] = c1683v.f5940g;
            this.f5976o[i9] = c1683v.f5941h.ordinal();
            this.f5977p[i9] = c1683v.f5942i.ordinal();
        }
        this.f5978q = c1688a.f5959f;
        this.f5979r = c1688a.f5961h;
        this.f5980s = c1688a.f5972s;
        this.f5981t = c1688a.f5962i;
        this.f5982u = c1688a.f5963j;
        this.f5983v = c1688a.f5964k;
        this.f5984w = c1688a.f5965l;
        this.f5985x = c1688a.f5966m;
        this.f5986y = c1688a.f5967n;
        this.f5987z = c1688a.f5968o;
    }

    /* renamed from: a */
    public final C1688a m3712a(AbstractC1675M abstractC1675M) {
        C1688a c1688a = new C1688a(abstractC1675M);
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        while (true) {
            int[] iArr = this.f5974m;
            boolean z8 = true;
            if (i9 >= iArr.length) {
                break;
            }
            C1683V c1683v = new C1683V();
            int i11 = i9 + 1;
            c1683v.f5934a = iArr[i9];
            if (AbstractC1675M.m3610J(2)) {
                Log.v("FragmentManager", "Instantiate " + c1688a + " op #" + i10 + " base fragment #" + iArr[i11]);
            }
            c1683v.f5941h = EnumC6223p.values()[this.f5976o[i10]];
            c1683v.f5942i = EnumC6223p.values()[this.f5977p[i10]];
            int i12 = i9 + 2;
            if (iArr[i11] == 0) {
                z8 = false;
            }
            c1683v.f5936c = z8;
            int i13 = iArr[i12];
            c1683v.f5937d = i13;
            int i14 = iArr[i9 + 3];
            c1683v.f5938e = i14;
            int i15 = i9 + 5;
            int i16 = iArr[i9 + 4];
            c1683v.f5939f = i16;
            i9 += 6;
            int i17 = iArr[i15];
            c1683v.f5940g = i17;
            c1688a.f5955b = i13;
            c1688a.f5956c = i14;
            c1688a.f5957d = i16;
            c1688a.f5958e = i17;
            c1688a.m3706b(c1683v);
            i10++;
        }
        c1688a.f5959f = this.f5978q;
        c1688a.f5961h = this.f5979r;
        c1688a.f5960g = true;
        c1688a.f5962i = this.f5981t;
        c1688a.f5963j = this.f5982u;
        c1688a.f5964k = this.f5983v;
        c1688a.f5965l = this.f5984w;
        c1688a.f5966m = this.f5985x;
        c1688a.f5967n = this.f5986y;
        c1688a.f5968o = this.f5987z;
        c1688a.f5972s = this.f5980s;
        while (true) {
            ArrayList arrayList = this.f5975n;
            if (i8 >= arrayList.size()) {
                c1688a.m3707c(1);
                return c1688a;
            }
            String str = (String) arrayList.get(i8);
            if (str != null) {
                ((C1683V) c1688a.f5954a.get(i8)).f5935b = abstractC1675M.f5873c.m11377i(str);
            }
            i8++;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        parcel.writeIntArray(this.f5974m);
        parcel.writeStringList(this.f5975n);
        parcel.writeIntArray(this.f5976o);
        parcel.writeIntArray(this.f5977p);
        parcel.writeInt(this.f5978q);
        parcel.writeString(this.f5979r);
        parcel.writeInt(this.f5980s);
        parcel.writeInt(this.f5981t);
        TextUtils.writeToParcel(this.f5982u, parcel, 0);
        parcel.writeInt(this.f5983v);
        TextUtils.writeToParcel(this.f5984w, parcel, 0);
        parcel.writeStringList(this.f5985x);
        parcel.writeStringList(this.f5986y);
        parcel.writeInt(this.f5987z ? 1 : 0);
    }

    public C1690b(Parcel parcel) {
        this.f5974m = parcel.createIntArray();
        this.f5975n = parcel.createStringArrayList();
        this.f5976o = parcel.createIntArray();
        this.f5977p = parcel.createIntArray();
        this.f5978q = parcel.readInt();
        this.f5979r = parcel.readString();
        this.f5980s = parcel.readInt();
        this.f5981t = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.f5982u = (CharSequence) creator.createFromParcel(parcel);
        this.f5983v = parcel.readInt();
        this.f5984w = (CharSequence) creator.createFromParcel(parcel);
        this.f5985x = parcel.createStringArrayList();
        this.f5986y = parcel.createStringArrayList();
        this.f5987z = parcel.readInt() != 0;
    }
}
