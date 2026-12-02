package p363p4;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.LinkedHashMap;
import p195W6.AbstractC5444k;
import p418w2.C11723c;

/* renamed from: p4.b */
/* loaded from: classes.dex */
public final class C10614b implements Parcelable.Creator {

    /* renamed from: a */
    public final /* synthetic */ int f45285a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f45285a) {
            case 0:
                String readString = parcel.readString();
                AbstractC5444k.m9025e(readString);
                int readInt = parcel.readInt();
                LinkedHashMap linkedHashMap = new LinkedHashMap(readInt);
                for (int i8 = 0; i8 < readInt; i8++) {
                    String readString2 = parcel.readString();
                    AbstractC5444k.m9025e(readString2);
                    String readString3 = parcel.readString();
                    AbstractC5444k.m9025e(readString3);
                    linkedHashMap.put(readString2, readString3);
                }
                return new C10615c(readString, linkedHashMap);
            default:
                return new C11723c(parcel.readInt());
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i8) {
        switch (this.f45285a) {
            case 0:
                return new C10615c[i8];
            default:
                return new C11723c[i8];
        }
    }
}
