package p062H0;

import java.util.Comparator;
import p188W.C5099N;
import p195W6.AbstractC5444k;

/* renamed from: H0.B */
/* loaded from: classes.dex */
public final /* synthetic */ class C1346B implements Comparator {

    /* renamed from: m */
    public final /* synthetic */ int f4636m;

    public /* synthetic */ C1346B(int i8) {
        this.f4636m = i8;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f4636m) {
            case 0:
                C1351G c1351g = (C1351G) obj;
                C1351G c1351g2 = (C1351G) obj2;
                float f8 = c1351g.f4652K.f4757r.f4719L;
                float f9 = c1351g2.f4652K.f4757r.f4719L;
                return f8 == f9 ? AbstractC5444k.m9029i(c1351g.m2880t(), c1351g2.m2880t()) : Float.compare(f8, f9);
            case 1:
                return AbstractC5444k.m9029i(((C5099N) obj).f20604b, ((C5099N) obj2).f20604b);
            default:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (bArr.length != bArr2.length) {
                    return bArr.length - bArr2.length;
                }
                for (int i8 = 0; i8 < bArr.length; i8++) {
                    byte b8 = bArr[i8];
                    byte b9 = bArr2[i8];
                    if (b8 != b9) {
                        return b8 - b9;
                    }
                }
                return 0;
        }
    }
}
