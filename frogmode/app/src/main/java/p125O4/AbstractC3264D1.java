package p125O4;

import com.anilili.data.model.SourceVariant;

/* renamed from: O4.D1 */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC3264D1 {

    /* renamed from: a */
    public static final /* synthetic */ int[] f11784a;

    static {
        int[] iArr = new int[SourceVariant.values().length];
        try {
            iArr[SourceVariant.HARD_SUB.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[SourceVariant.SOFT_SUB.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[SourceVariant.DUB.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[SourceVariant.GENERIC_SUB.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f11784a = iArr;
    }
}
