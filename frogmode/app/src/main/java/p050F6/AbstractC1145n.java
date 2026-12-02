package p050F6;

import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;
import p008B.AbstractC0203L;
import p041E6.C0920s;
import p041E6.C0922u;
import p041E6.C0924w;
import p041E6.C0927z;
import p129P.AbstractC3489c;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p194W5.AbstractC5427e;
import p195W6.AbstractC5444k;
import p241b7.C6434f;
import p340m7.C10225w;
import p442z0.AbstractC12295c;

/* renamed from: F6.n */
/* loaded from: classes.dex */
public abstract class AbstractC1145n extends AbstractC12295c {
    /* renamed from: S */
    public static List m2259S(Object[] objArr) {
        AbstractC5444k.m9028h(objArr, "<this>");
        List asList = Arrays.asList(objArr);
        AbstractC5444k.m9027g(asList, "asList(...)");
        return asList;
    }

    /* renamed from: T */
    public static boolean m2260T(char[] cArr, char c6) {
        int length = cArr.length;
        int i8 = 0;
        while (true) {
            if (i8 >= length) {
                i8 = -1;
                break;
            }
            if (c6 == cArr[i8]) {
                break;
            }
            i8++;
        }
        return i8 >= 0;
    }

    /* renamed from: U */
    public static boolean m2261U(int[] iArr, int i8) {
        int length = iArr.length;
        int i9 = 0;
        while (true) {
            if (i9 >= length) {
                i9 = -1;
                break;
            }
            if (i8 == iArr[i9]) {
                break;
            }
            i9++;
        }
        return i9 >= 0;
    }

    /* renamed from: V */
    public static boolean m2262V(Object[] objArr, Object obj) {
        AbstractC5444k.m9028h(objArr, "<this>");
        return m2279m0(objArr, obj) >= 0;
    }

    /* renamed from: W */
    public static boolean m2263W(Object[] objArr, Object[] objArr2) {
        if (objArr == objArr2) {
            return true;
        }
        if (objArr != null && objArr2 != null && objArr.length == objArr2.length) {
            int length = objArr.length;
            for (int i8 = 0; i8 < length; i8++) {
                Object obj = objArr[i8];
                Object obj2 = objArr2[i8];
                if (obj != obj2) {
                    if (obj != null && obj2 != null) {
                        if ((obj instanceof Object[]) && (obj2 instanceof Object[])) {
                            if (!m2263W((Object[]) obj, (Object[]) obj2)) {
                            }
                        } else if ((obj instanceof byte[]) && (obj2 instanceof byte[])) {
                            if (!Arrays.equals((byte[]) obj, (byte[]) obj2)) {
                            }
                        } else if ((obj instanceof short[]) && (obj2 instanceof short[])) {
                            if (!Arrays.equals((short[]) obj, (short[]) obj2)) {
                            }
                        } else if ((obj instanceof int[]) && (obj2 instanceof int[])) {
                            if (!Arrays.equals((int[]) obj, (int[]) obj2)) {
                            }
                        } else if ((obj instanceof long[]) && (obj2 instanceof long[])) {
                            if (!Arrays.equals((long[]) obj, (long[]) obj2)) {
                            }
                        } else if ((obj instanceof float[]) && (obj2 instanceof float[])) {
                            if (!Arrays.equals((float[]) obj, (float[]) obj2)) {
                            }
                        } else if ((obj instanceof double[]) && (obj2 instanceof double[])) {
                            if (!Arrays.equals((double[]) obj, (double[]) obj2)) {
                            }
                        } else if ((obj instanceof char[]) && (obj2 instanceof char[])) {
                            if (!Arrays.equals((char[]) obj, (char[]) obj2)) {
                            }
                        } else if ((obj instanceof boolean[]) && (obj2 instanceof boolean[])) {
                            if (!Arrays.equals((boolean[]) obj, (boolean[]) obj2)) {
                            }
                        } else if ((obj instanceof C0920s) && (obj2 instanceof C0920s)) {
                            if (!AbstractC5427e.m8928l(((C0920s) obj).f3285m, ((C0920s) obj2).f3285m)) {
                            }
                        } else if ((obj instanceof C0927z) && (obj2 instanceof C0927z)) {
                            if (!AbstractC5427e.m8926j(((C0927z) obj).f3292m, ((C0927z) obj2).f3292m)) {
                            }
                        } else if ((obj instanceof C0922u) && (obj2 instanceof C0922u)) {
                            if (!AbstractC5427e.m8927k(((C0922u) obj).f3287m, ((C0922u) obj2).f3287m)) {
                            }
                        } else if ((obj instanceof C0924w) && (obj2 instanceof C0924w)) {
                            if (!AbstractC5427e.m8929m(((C0924w) obj).f3289m, ((C0924w) obj2).f3289m)) {
                            }
                        } else if (!obj.equals(obj2)) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* renamed from: X */
    public static void m2264X(int i8, int i9, int i10, byte[] bArr, byte[] bArr2) {
        AbstractC5444k.m9028h(bArr, "<this>");
        AbstractC5444k.m9028h(bArr2, "destination");
        System.arraycopy(bArr, i9, bArr2, i8, i10 - i9);
    }

    /* renamed from: Y */
    public static void m2265Y(int i8, int i9, int i10, int[] iArr, int[] iArr2) {
        AbstractC5444k.m9028h(iArr, "<this>");
        AbstractC5444k.m9028h(iArr2, "destination");
        System.arraycopy(iArr, i9, iArr2, i8, i10 - i9);
    }

    /* renamed from: Z */
    public static void m2266Z(int i8, int i9, int i10, Object[] objArr, Object[] objArr2) {
        AbstractC5444k.m9028h(objArr, "<this>");
        AbstractC5444k.m9028h(objArr2, "destination");
        System.arraycopy(objArr, i9, objArr2, i8, i10 - i9);
    }

    /* renamed from: a0 */
    public static void m2267a0(char[] cArr, char[] cArr2, int i8, int i9, int i10) {
        AbstractC5444k.m9028h(cArr, "<this>");
        AbstractC5444k.m9028h(cArr2, "destination");
        System.arraycopy(cArr, i9, cArr2, i8, i10 - i9);
    }

    /* renamed from: b0 */
    public static /* synthetic */ void m2268b0(int i8, int i9, int i10, int[] iArr, int[] iArr2) {
        if ((i10 & 2) != 0) {
            i8 = 0;
        }
        if ((i10 & 8) != 0) {
            i9 = iArr.length;
        }
        m2265Y(i8, 0, i9, iArr, iArr2);
    }

    /* renamed from: c0 */
    public static /* synthetic */ void m2269c0(int i8, int i9, int i10, Object[] objArr, Object[] objArr2) {
        if ((i10 & 4) != 0) {
            i8 = 0;
        }
        if ((i10 & 8) != 0) {
            i9 = objArr.length;
        }
        m2266Z(0, i8, i9, objArr, objArr2);
    }

    /* renamed from: d0 */
    public static /* synthetic */ void m2270d0(byte[] bArr, byte[] bArr2, int i8, int i9, int i10, int i11) {
        if ((i11 & 2) != 0) {
            i8 = 0;
        }
        if ((i11 & 4) != 0) {
            i9 = 0;
        }
        if ((i11 & 8) != 0) {
            i10 = bArr.length;
        }
        m2264X(i8, i9, i10, bArr, bArr2);
    }

    /* renamed from: e0 */
    public static byte[] m2271e0(byte[] bArr, int i8, int i9) {
        AbstractC5444k.m9028h(bArr, "<this>");
        AbstractC12295c.m19538o(i9, bArr.length);
        byte[] copyOfRange = Arrays.copyOfRange(bArr, i8, i9);
        AbstractC5444k.m9027g(copyOfRange, "copyOfRange(...)");
        return copyOfRange;
    }

    /* renamed from: f0 */
    public static Object[] m2272f0(Object[] objArr, int i8, int i9) {
        AbstractC5444k.m9028h(objArr, "<this>");
        AbstractC12295c.m19538o(i9, objArr.length);
        Object[] copyOfRange = Arrays.copyOfRange(objArr, i8, i9);
        AbstractC5444k.m9027g(copyOfRange, "copyOfRange(...)");
        return copyOfRange;
    }

    /* renamed from: g0 */
    public static void m2273g0(Object[] objArr, C10225w c10225w, int i8, int i9) {
        AbstractC5444k.m9028h(objArr, "<this>");
        Arrays.fill(objArr, i8, i9, c10225w);
    }

    /* renamed from: h0 */
    public static void m2274h0(long[] jArr) {
        int length = jArr.length;
        AbstractC5444k.m9028h(jArr, "<this>");
        Arrays.fill(jArr, 0, length, -9187201950435737472L);
    }

    /* renamed from: j0 */
    public static ArrayList m2276j0(Object[] objArr) {
        AbstractC5444k.m9028h(objArr, "<this>");
        ArrayList arrayList = new ArrayList();
        for (Object obj : objArr) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: k0 */
    public static C6434f m2277k0(int[] iArr) {
        return new C6434f(0, iArr.length - 1, 1);
    }

    /* renamed from: l0 */
    public static int m2278l0(Object[] objArr) {
        AbstractC5444k.m9028h(objArr, "<this>");
        return objArr.length - 1;
    }

    /* renamed from: m0 */
    public static int m2279m0(Object[] objArr, Object obj) {
        AbstractC5444k.m9028h(objArr, "<this>");
        int i8 = 0;
        if (obj == null) {
            int length = objArr.length;
            while (i8 < length) {
                if (objArr[i8] == null) {
                    return i8;
                }
                i8++;
            }
            return -1;
        }
        int length2 = objArr.length;
        while (i8 < length2) {
            if (obj.equals(objArr[i8])) {
                return i8;
            }
            i8++;
        }
        return -1;
    }

    /* renamed from: n0 */
    public static String m2280n0(byte[] bArr, String str, InterfaceC5042c interfaceC5042c, int i8) {
        String str2 = (i8 & 2) != 0 ? "" : "[";
        String str3 = (i8 & 4) == 0 ? "]" : "";
        if ((i8 & 32) != 0) {
            interfaceC5042c = null;
        }
        AbstractC5444k.m9028h(bArr, "<this>");
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) str2);
        int i9 = 0;
        for (byte b8 : bArr) {
            i9++;
            if (i9 > 1) {
                sb.append((CharSequence) str);
            }
            if (interfaceC5042c != null) {
                sb.append((CharSequence) interfaceC5042c.mo350c(Byte.valueOf(b8)));
            } else {
                sb.append((CharSequence) String.valueOf((int) b8));
            }
        }
        sb.append((CharSequence) str3);
        return sb.toString();
    }

    /* renamed from: o0 */
    public static String m2281o0(Object[] objArr, String str, InterfaceC5042c interfaceC5042c, int i8) {
        if ((i8 & 1) != 0) {
            str = ", ";
        }
        if ((i8 & 32) != 0) {
            interfaceC5042c = null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int i9 = 0;
        for (Object obj : objArr) {
            i9++;
            if (i9 > 1) {
                sb.append((CharSequence) str);
            }
            AbstractC3489c.m6481s(sb, obj, interfaceC5042c);
        }
        sb.append((CharSequence) "");
        return sb.toString();
    }

    /* renamed from: p0 */
    public static byte[] m2282p0(byte[] bArr, byte[] bArr2) {
        AbstractC5444k.m9028h(bArr, "<this>");
        AbstractC5444k.m9028h(bArr2, "elements");
        int length = bArr.length;
        int length2 = bArr2.length;
        byte[] copyOf = Arrays.copyOf(bArr, length + length2);
        System.arraycopy(bArr2, 0, copyOf, length, length2);
        AbstractC5444k.m9025e(copyOf);
        return copyOf;
    }

    /* renamed from: q0 */
    public static void m2283q0(byte[] bArr) {
        int length = (bArr.length / 2) - 1;
        if (length < 0) {
            return;
        }
        int length2 = bArr.length - 1;
        if (length < 0) {
            return;
        }
        int i8 = 0;
        while (true) {
            byte b8 = bArr[i8];
            bArr[i8] = bArr[length2];
            bArr[length2] = b8;
            length2--;
            if (i8 == length) {
                return;
            } else {
                i8++;
            }
        }
    }

    /* renamed from: r0 */
    public static char m2284r0(char[] cArr) {
        int length = cArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return cArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    /* renamed from: s0 */
    public static List m2285s0(int i8, byte[] bArr) {
        if (i8 < 0) {
            throw new IllegalArgumentException(AbstractC0203L.m513n("Requested element count ", i8, " is less than zero.").toString());
        }
        if (i8 == 0) {
            return C1157z.f3959m;
        }
        if (i8 >= bArr.length) {
            return m2287u0(bArr);
        }
        if (i8 == 1) {
            return AbstractC4759u.m7871M(Byte.valueOf(bArr[0]));
        }
        ArrayList arrayList = new ArrayList(i8);
        int i9 = 0;
        for (byte b8 : bArr) {
            arrayList.add(Byte.valueOf(b8));
            i9++;
            if (i9 == i8) {
                break;
            }
        }
        return arrayList;
    }

    /* renamed from: t0 */
    public static final void m2286t0(Object[] objArr, AbstractSet abstractSet) {
        for (Object obj : objArr) {
            abstractSet.add(obj);
        }
    }

    /* renamed from: u0 */
    public static final List m2287u0(byte[] bArr) {
        int length = bArr.length;
        if (length == 0) {
            return C1157z.f3959m;
        }
        if (length == 1) {
            return AbstractC4759u.m7871M(Byte.valueOf(bArr[0]));
        }
        ArrayList arrayList = new ArrayList(bArr.length);
        for (byte b8 : bArr) {
            arrayList.add(Byte.valueOf(b8));
        }
        return arrayList;
    }

    /* renamed from: v0 */
    public static List m2288v0(Object[] objArr) {
        int length = objArr.length;
        return length != 0 ? length != 1 ? m2289w0(objArr) : AbstractC4759u.m7871M(objArr[0]) : C1157z.f3959m;
    }

    /* renamed from: w0 */
    public static ArrayList m2289w0(Object[] objArr) {
        return new ArrayList(new C1143l(objArr, false));
    }
}
