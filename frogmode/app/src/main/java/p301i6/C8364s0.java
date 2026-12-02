package p301i6;

import java.util.Arrays;
import p003A2.C0047P;
import p129P.AbstractC3487a;
import p304j$.util.Objects;

/* renamed from: i6.s0 */
/* loaded from: classes3.dex */
public final class C8364s0 extends AbstractC8321U {

    /* renamed from: s */
    public static final C8364s0 f35999s = new C8364s0(0, null, new Object[0]);

    /* renamed from: p */
    public final transient Object f36000p;

    /* renamed from: q */
    public final transient Object[] f36001q;

    /* renamed from: r */
    public final transient int f36002r;

    public C8364s0(int i8, Object obj, Object[] objArr) {
        this.f36000p = obj;
        this.f36001q = objArr;
        this.f36002r = i8;
    }

    /* renamed from: j */
    public static C8364s0 m13965j(int i8, Object[] objArr, C0047P c0047p) {
        if (i8 == 0) {
            return f35999s;
        }
        if (i8 == 1) {
            Objects.requireNonNull(objArr[0]);
            Objects.requireNonNull(objArr[1]);
            return new C8364s0(1, null, objArr);
        }
        AbstractC3487a.m6353t(i8, objArr.length >> 1);
        Object m13967l = m13967l(objArr, i8, AbstractC8323W.m13940n(i8), 0);
        if (m13967l instanceof Object[]) {
            Object[] objArr2 = (Object[]) m13967l;
            C8320T c8320t = (C8320T) objArr2[2];
            if (c0047p == null) {
                throw c8320t.m13931a();
            }
            c0047p.f107p = c8320t;
            Object obj = objArr2[0];
            int intValue = ((Integer) objArr2[1]).intValue();
            objArr = Arrays.copyOf(objArr, intValue * 2);
            m13967l = obj;
            i8 = intValue;
        }
        return new C8364s0(i8, m13967l, objArr);
    }

    /* renamed from: k */
    public static C8364s0 m13966k(Object[] objArr) {
        return m13965j(1, objArr, null);
    }

    /* renamed from: l */
    public static Object m13967l(Object[] objArr, int i8, int i9, int i10) {
        C8320T c8320t = null;
        if (i8 == 1) {
            Objects.requireNonNull(objArr[i10]);
            Objects.requireNonNull(objArr[i10 ^ 1]);
            return null;
        }
        int i11 = i9 - 1;
        if (i9 <= 128) {
            byte[] bArr = new byte[i9];
            Arrays.fill(bArr, (byte) -1);
            int i12 = 0;
            for (int i13 = 0; i13 < i8; i13++) {
                int i14 = (i13 * 2) + i10;
                int i15 = (i12 * 2) + i10;
                Object obj = objArr[i14];
                Objects.requireNonNull(obj);
                Object obj2 = objArr[i14 ^ 1];
                Objects.requireNonNull(obj2);
                int m13997z = AbstractC8367u.m13997z(obj.hashCode());
                while (true) {
                    int i16 = m13997z & i11;
                    int i17 = bArr[i16] & 255;
                    if (i17 == 255) {
                        bArr[i16] = (byte) i15;
                        if (i12 < i13) {
                            objArr[i15] = obj;
                            objArr[i15 ^ 1] = obj2;
                        }
                        i12++;
                    } else {
                        if (obj.equals(objArr[i17])) {
                            int i18 = i17 ^ 1;
                            Object obj3 = objArr[i18];
                            Objects.requireNonNull(obj3);
                            c8320t = new C8320T(obj, obj2, obj3);
                            objArr[i18] = obj2;
                            break;
                        }
                        m13997z = i16 + 1;
                    }
                }
            }
            return i12 == i8 ? bArr : new Object[]{bArr, Integer.valueOf(i12), c8320t};
        }
        if (i9 <= 32768) {
            short[] sArr = new short[i9];
            Arrays.fill(sArr, (short) -1);
            int i19 = 0;
            for (int i20 = 0; i20 < i8; i20++) {
                int i21 = (i20 * 2) + i10;
                int i22 = (i19 * 2) + i10;
                Object obj4 = objArr[i21];
                Objects.requireNonNull(obj4);
                Object obj5 = objArr[i21 ^ 1];
                Objects.requireNonNull(obj5);
                int m13997z2 = AbstractC8367u.m13997z(obj4.hashCode());
                while (true) {
                    int i23 = m13997z2 & i11;
                    int i24 = sArr[i23] & 65535;
                    if (i24 == 65535) {
                        sArr[i23] = (short) i22;
                        if (i19 < i20) {
                            objArr[i22] = obj4;
                            objArr[i22 ^ 1] = obj5;
                        }
                        i19++;
                    } else {
                        if (obj4.equals(objArr[i24])) {
                            int i25 = i24 ^ 1;
                            Object obj6 = objArr[i25];
                            Objects.requireNonNull(obj6);
                            c8320t = new C8320T(obj4, obj5, obj6);
                            objArr[i25] = obj5;
                            break;
                        }
                        m13997z2 = i23 + 1;
                    }
                }
            }
            return i19 == i8 ? sArr : new Object[]{sArr, Integer.valueOf(i19), c8320t};
        }
        int[] iArr = new int[i9];
        Arrays.fill(iArr, -1);
        int i26 = 0;
        for (int i27 = 0; i27 < i8; i27++) {
            int i28 = (i27 * 2) + i10;
            int i29 = (i26 * 2) + i10;
            Object obj7 = objArr[i28];
            Objects.requireNonNull(obj7);
            Object obj8 = objArr[i28 ^ 1];
            Objects.requireNonNull(obj8);
            int m13997z3 = AbstractC8367u.m13997z(obj7.hashCode());
            while (true) {
                int i30 = m13997z3 & i11;
                int i31 = iArr[i30];
                if (i31 == -1) {
                    iArr[i30] = i29;
                    if (i26 < i27) {
                        objArr[i29] = obj7;
                        objArr[i29 ^ 1] = obj8;
                    }
                    i26++;
                } else {
                    if (obj7.equals(objArr[i31])) {
                        int i32 = i31 ^ 1;
                        Object obj9 = objArr[i32];
                        Objects.requireNonNull(obj9);
                        C8320T c8320t2 = new C8320T(obj7, obj8, obj9);
                        objArr[i32] = obj8;
                        c8320t = c8320t2;
                        break;
                    }
                    m13997z3 = i30 + 1;
                }
            }
        }
        return i26 == i8 ? iArr : new Object[]{iArr, Integer.valueOf(i26), c8320t};
    }

    /* renamed from: m */
    public static Object m13968m(Object obj, Object[] objArr, int i8, int i9, Object obj2) {
        if (obj2 == null) {
            return null;
        }
        if (i8 == 1) {
            Object obj3 = objArr[i9];
            Objects.requireNonNull(obj3);
            if (!obj3.equals(obj2)) {
                return null;
            }
            Object obj4 = objArr[i9 ^ 1];
            Objects.requireNonNull(obj4);
            return obj4;
        }
        if (obj == null) {
            return null;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            int length = bArr.length - 1;
            int m13997z = AbstractC8367u.m13997z(obj2.hashCode());
            while (true) {
                int i10 = m13997z & length;
                int i11 = bArr[i10] & 255;
                if (i11 == 255) {
                    return null;
                }
                if (obj2.equals(objArr[i11])) {
                    return objArr[i11 ^ 1];
                }
                m13997z = i10 + 1;
            }
        } else if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            int length2 = sArr.length - 1;
            int m13997z2 = AbstractC8367u.m13997z(obj2.hashCode());
            while (true) {
                int i12 = m13997z2 & length2;
                int i13 = sArr[i12] & 65535;
                if (i13 == 65535) {
                    return null;
                }
                if (obj2.equals(objArr[i13])) {
                    return objArr[i13 ^ 1];
                }
                m13997z2 = i12 + 1;
            }
        } else {
            int[] iArr = (int[]) obj;
            int length3 = iArr.length - 1;
            int m13997z3 = AbstractC8367u.m13997z(obj2.hashCode());
            while (true) {
                int i14 = m13997z3 & length3;
                int i15 = iArr[i14];
                if (i15 == -1) {
                    return null;
                }
                if (obj2.equals(objArr[i15])) {
                    return objArr[i15 ^ 1];
                }
                m13997z3 = i14 + 1;
            }
        }
    }

    @Override // p301i6.AbstractC8321U
    /* renamed from: c */
    public final AbstractC8323W mo13933c() {
        return new C8358p0(this, this.f36001q, 0, this.f36002r);
    }

    @Override // p301i6.AbstractC8321U
    /* renamed from: d */
    public final AbstractC8323W mo13934d() {
        return new C8360q0(this, new C8362r0(this.f36001q, 0, this.f36002r));
    }

    @Override // p301i6.AbstractC8321U
    /* renamed from: e */
    public final AbstractC8313L mo13901e() {
        return new C8362r0(this.f36001q, 1, this.f36002r);
    }

    @Override // p301i6.AbstractC8321U
    /* renamed from: g */
    public final boolean mo13936g() {
        return false;
    }

    @Override // p301i6.AbstractC8321U, java.util.Map
    public final Object get(Object obj) {
        Object m13968m = m13968m(this.f36000p, this.f36001q, this.f36002r, 0, obj);
        if (m13968m == null) {
            return null;
        }
        return m13968m;
    }

    @Override // java.util.Map
    public final int size() {
        return this.f36002r;
    }
}
