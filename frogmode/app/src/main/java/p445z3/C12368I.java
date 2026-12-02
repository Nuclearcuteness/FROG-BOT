package p445z3;

import android.os.Bundle;
import java.util.Arrays;
import p050F6.AbstractC1145n;
import p195W6.AbstractC5444k;
import p349o.AbstractC10303E;

/* renamed from: z3.I */
/* loaded from: classes.dex */
public final class C12368I extends AbstractC12375P {

    /* renamed from: l */
    public final /* synthetic */ int f52245l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C12368I(int i8, boolean z8) {
        super(z8);
        this.f52245l = i8;
    }

    /* renamed from: g */
    public static float[] m19604g(String str) {
        return new float[]{Float.valueOf(Float.parseFloat(str)).floatValue()};
    }

    /* renamed from: h */
    public static int[] m19605h(String str) {
        return new int[]{((Number) AbstractC12375P.f52252b.mo19611d(str)).intValue()};
    }

    /* renamed from: i */
    public static long[] m19606i(String str) {
        return new long[]{((Number) AbstractC12375P.f52254d.mo19611d(str)).longValue()};
    }

    /* renamed from: j */
    public static boolean[] m19607j(String str) {
        return new boolean[]{((Boolean) AbstractC12375P.f52258h.mo19611d(str)).booleanValue()};
    }

    @Override // p445z3.AbstractC12375P
    /* renamed from: a */
    public final Object mo19608a(String str, Bundle bundle) {
        switch (this.f52245l) {
            case 0:
                return (boolean[]) AbstractC10303E.m16466t(bundle, "bundle", str, "key", str);
            case 1:
                return (float[]) AbstractC10303E.m16466t(bundle, "bundle", str, "key", str);
            case 2:
                return (int[]) AbstractC10303E.m16466t(bundle, "bundle", str, "key", str);
            case 3:
                return (long[]) AbstractC10303E.m16466t(bundle, "bundle", str, "key", str);
            default:
                return (String[]) AbstractC10303E.m16466t(bundle, "bundle", str, "key", str);
        }
    }

    @Override // p445z3.AbstractC12375P
    /* renamed from: b */
    public final String mo19609b() {
        switch (this.f52245l) {
            case 0:
                return "boolean[]";
            case 1:
                return "float[]";
            case 2:
                return "integer[]";
            case 3:
                return "long[]";
            default:
                return "string[]";
        }
    }

    @Override // p445z3.AbstractC12375P
    /* renamed from: c */
    public final Object mo19610c(Object obj, String str) {
        switch (this.f52245l) {
            case 0:
                boolean[] zArr = (boolean[]) obj;
                if (zArr == null) {
                    return m19607j(str);
                }
                boolean[] m19607j = m19607j(str);
                int length = zArr.length;
                boolean[] copyOf = Arrays.copyOf(zArr, length + 1);
                System.arraycopy(m19607j, 0, copyOf, length, 1);
                AbstractC5444k.m9025e(copyOf);
                return copyOf;
            case 1:
                float[] fArr = (float[]) obj;
                if (fArr == null) {
                    return m19604g(str);
                }
                float[] m19604g = m19604g(str);
                int length2 = fArr.length;
                float[] copyOf2 = Arrays.copyOf(fArr, length2 + 1);
                System.arraycopy(m19604g, 0, copyOf2, length2, 1);
                AbstractC5444k.m9025e(copyOf2);
                return copyOf2;
            case 2:
                int[] iArr = (int[]) obj;
                if (iArr == null) {
                    return m19605h(str);
                }
                int[] m19605h = m19605h(str);
                int length3 = iArr.length;
                int[] copyOf3 = Arrays.copyOf(iArr, length3 + 1);
                System.arraycopy(m19605h, 0, copyOf3, length3, 1);
                AbstractC5444k.m9025e(copyOf3);
                return copyOf3;
            case 3:
                long[] jArr = (long[]) obj;
                if (jArr == null) {
                    return m19606i(str);
                }
                long[] m19606i = m19606i(str);
                int length4 = jArr.length;
                long[] copyOf4 = Arrays.copyOf(jArr, length4 + 1);
                System.arraycopy(m19606i, 0, copyOf4, length4, 1);
                AbstractC5444k.m9025e(copyOf4);
                return copyOf4;
            default:
                String[] strArr = (String[]) obj;
                if (strArr == null) {
                    return new String[]{str};
                }
                int length5 = strArr.length;
                Object[] copyOf5 = Arrays.copyOf(strArr, length5 + 1);
                System.arraycopy(new String[]{str}, 0, copyOf5, length5, 1);
                AbstractC5444k.m9025e(copyOf5);
                return (String[]) copyOf5;
        }
    }

    @Override // p445z3.AbstractC12375P
    /* renamed from: d */
    public final Object mo19611d(String str) {
        switch (this.f52245l) {
            case 0:
                return m19607j(str);
            case 1:
                return m19604g(str);
            case 2:
                return m19605h(str);
            case 3:
                return m19606i(str);
            default:
                return new String[]{str};
        }
    }

    @Override // p445z3.AbstractC12375P
    /* renamed from: e */
    public final void mo19612e(Bundle bundle, String str, Object obj) {
        switch (this.f52245l) {
            case 0:
                AbstractC5444k.m9028h(str, "key");
                bundle.putBooleanArray(str, (boolean[]) obj);
                break;
            case 1:
                AbstractC5444k.m9028h(str, "key");
                bundle.putFloatArray(str, (float[]) obj);
                break;
            case 2:
                AbstractC5444k.m9028h(str, "key");
                bundle.putIntArray(str, (int[]) obj);
                break;
            case 3:
                AbstractC5444k.m9028h(str, "key");
                bundle.putLongArray(str, (long[]) obj);
                break;
            default:
                AbstractC5444k.m9028h(str, "key");
                bundle.putStringArray(str, (String[]) obj);
                break;
        }
    }

    @Override // p445z3.AbstractC12375P
    /* renamed from: f */
    public final boolean mo19613f(Object obj, Object obj2) {
        Boolean[] boolArr;
        Float[] fArr;
        Integer[] numArr;
        Long[] lArr;
        switch (this.f52245l) {
            case 0:
                boolean[] zArr = (boolean[]) obj;
                boolean[] zArr2 = (boolean[]) obj2;
                Boolean[] boolArr2 = null;
                if (zArr != null) {
                    boolArr = new Boolean[zArr.length];
                    int length = zArr.length;
                    for (int i8 = 0; i8 < length; i8++) {
                        boolArr[i8] = Boolean.valueOf(zArr[i8]);
                    }
                } else {
                    boolArr = null;
                }
                if (zArr2 != null) {
                    boolArr2 = new Boolean[zArr2.length];
                    int length2 = zArr2.length;
                    for (int i9 = 0; i9 < length2; i9++) {
                        boolArr2[i9] = Boolean.valueOf(zArr2[i9]);
                    }
                }
                return AbstractC1145n.m2263W(boolArr, boolArr2);
            case 1:
                float[] fArr2 = (float[]) obj;
                float[] fArr3 = (float[]) obj2;
                Float[] fArr4 = null;
                if (fArr2 != null) {
                    fArr = new Float[fArr2.length];
                    int length3 = fArr2.length;
                    for (int i10 = 0; i10 < length3; i10++) {
                        fArr[i10] = Float.valueOf(fArr2[i10]);
                    }
                } else {
                    fArr = null;
                }
                if (fArr3 != null) {
                    fArr4 = new Float[fArr3.length];
                    int length4 = fArr3.length;
                    for (int i11 = 0; i11 < length4; i11++) {
                        fArr4[i11] = Float.valueOf(fArr3[i11]);
                    }
                }
                return AbstractC1145n.m2263W(fArr, fArr4);
            case 2:
                int[] iArr = (int[]) obj;
                int[] iArr2 = (int[]) obj2;
                Integer[] numArr2 = null;
                if (iArr != null) {
                    numArr = new Integer[iArr.length];
                    int length5 = iArr.length;
                    for (int i12 = 0; i12 < length5; i12++) {
                        numArr[i12] = Integer.valueOf(iArr[i12]);
                    }
                } else {
                    numArr = null;
                }
                if (iArr2 != null) {
                    numArr2 = new Integer[iArr2.length];
                    int length6 = iArr2.length;
                    for (int i13 = 0; i13 < length6; i13++) {
                        numArr2[i13] = Integer.valueOf(iArr2[i13]);
                    }
                }
                return AbstractC1145n.m2263W(numArr, numArr2);
            case 3:
                long[] jArr = (long[]) obj;
                long[] jArr2 = (long[]) obj2;
                Long[] lArr2 = null;
                if (jArr != null) {
                    lArr = new Long[jArr.length];
                    int length7 = jArr.length;
                    for (int i14 = 0; i14 < length7; i14++) {
                        lArr[i14] = Long.valueOf(jArr[i14]);
                    }
                } else {
                    lArr = null;
                }
                if (jArr2 != null) {
                    lArr2 = new Long[jArr2.length];
                    int length8 = jArr2.length;
                    for (int i15 = 0; i15 < length8; i15++) {
                        lArr2[i15] = Long.valueOf(jArr2[i15]);
                    }
                }
                return AbstractC1145n.m2263W(lArr, lArr2);
            default:
                return AbstractC1145n.m2263W((String[]) obj, (String[]) obj2);
        }
    }
}
