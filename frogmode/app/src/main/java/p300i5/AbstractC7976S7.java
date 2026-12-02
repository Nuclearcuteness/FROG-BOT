package p300i5;

import com.anilili.data.model.SourceVariant;

/* renamed from: i5.S7 */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC7976S7 {

    /* renamed from: a */
    public static final /* synthetic */ int[] f33342a;

    static {
        int[] iArr = new int[SourceVariant.values().length];
        try {
            iArr[SourceVariant.GENERIC_SUB.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[SourceVariant.HARD_SUB.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[SourceVariant.SOFT_SUB.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[SourceVariant.DUB.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f33342a = iArr;
    }
}
