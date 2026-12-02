package com.google.android.gms.internal.cast;

import java.util.Arrays;
import p003A2.C0047P;
import p244c1.AbstractC6453h;

/* renamed from: com.google.android.gms.internal.cast.W */
/* loaded from: classes3.dex */
public final class C6656W extends AbstractC6617M {

    /* renamed from: s */
    public static final C6656W f26905s = new C6656W(0, null, new Object[0]);

    /* renamed from: p */
    public final transient Object f26906p;

    /* renamed from: q */
    public final transient Object[] f26907q;

    /* renamed from: r */
    public final transient int f26908r;

    public C6656W(int i8, Object obj, Object[] objArr) {
        this.f26906p = obj;
        this.f26907q = objArr;
        this.f26908r = i8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0186  */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.lang.Object[]] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C6656W m11886e(int i8, Object[] objArr, C0047P c0047p) {
        char c6;
        char c8;
        short[] sArr;
        byte[] bArr;
        boolean z8;
        int i9 = i8;
        Object[] objArr2 = objArr;
        if (i9 == 0) {
            return f26905s;
        }
        int i10 = 1;
        Object obj = null;
        if (i9 == 1) {
            objArr2[0].getClass();
            objArr2[1].getClass();
            return new C6656W(1, null, objArr2);
        }
        AbstractC6577C.m11710W(i9, objArr2.length >> 1);
        int m11868k = AbstractC6621N.m11868k(i9);
        if (i9 == 1) {
            objArr2[0].getClass();
            objArr2[1].getClass();
            i9 = 1;
            c6 = 1;
        } else {
            int i11 = m11868k - 1;
            if (m11868k <= 128) {
                byte[] bArr2 = new byte[m11868k];
                Arrays.fill(bArr2, (byte) -1);
                int i12 = 0;
                int i13 = 0;
                while (i12 < i9) {
                    int i14 = i13 + i13;
                    int i15 = i12 + i12;
                    Object obj2 = objArr2[i15];
                    obj2.getClass();
                    Object obj3 = objArr2[i15 ^ i10];
                    obj3.getClass();
                    int m11080I = AbstractC6453h.m11080I(obj2.hashCode());
                    while (true) {
                        int i16 = m11080I & i11;
                        int i17 = bArr2[i16] & 255;
                        if (i17 == 255) {
                            bArr2[i16] = (byte) i14;
                            if (i13 < i12) {
                                objArr2[i14] = obj2;
                                objArr2[i14 ^ 1] = obj3;
                            }
                            i13++;
                        } else {
                            if (obj2.equals(objArr2[i17])) {
                                int i18 = i17 ^ 1;
                                Object obj4 = objArr2[i18];
                                obj4.getClass();
                                obj = new C6613L(obj2, obj3, obj4);
                                objArr2[i18] = obj3;
                                break;
                            }
                            m11080I = i16 + 1;
                        }
                    }
                    i12++;
                    i10 = 1;
                }
                c6 = 1;
                bArr = bArr2;
                if (i13 != i9) {
                    sArr = new Object[]{bArr2, Integer.valueOf(i13), obj};
                    obj = sArr;
                }
                obj = bArr;
            } else {
                c6 = 1;
                if (m11868k > 32768) {
                    int[] iArr = new int[m11868k];
                    Arrays.fill(iArr, -1);
                    int i19 = 0;
                    for (int i20 = 0; i20 < i9; i20++) {
                        int i21 = i19 + i19;
                        int i22 = i20 + i20;
                        Object obj5 = objArr2[i22];
                        obj5.getClass();
                        Object obj6 = objArr2[i22 ^ 1];
                        obj6.getClass();
                        int m11080I2 = AbstractC6453h.m11080I(obj5.hashCode());
                        while (true) {
                            int i23 = m11080I2 & i11;
                            int i24 = iArr[i23];
                            if (i24 == -1) {
                                iArr[i23] = i21;
                                if (i19 < i20) {
                                    objArr2[i21] = obj5;
                                    objArr2[i21 ^ 1] = obj6;
                                }
                                i19++;
                            } else {
                                if (obj5.equals(objArr2[i24])) {
                                    int i25 = i24 ^ 1;
                                    Object obj7 = objArr2[i25];
                                    obj7.getClass();
                                    C6613L c6613l = new C6613L(obj5, obj6, obj7);
                                    objArr2[i25] = obj6;
                                    obj = c6613l;
                                    break;
                                }
                                m11080I2 = i23 + 1;
                            }
                        }
                    }
                    c8 = 0;
                    obj = i19 == i9 ? iArr : new Object[]{iArr, Integer.valueOf(i19), obj};
                    z8 = obj instanceof Object[];
                    Object obj8 = obj;
                    if (z8) {
                        Object[] objArr3 = (Object[]) obj;
                        c0047p.f107p = (C6613L) objArr3[2];
                        Object obj9 = objArr3[c8];
                        int intValue = ((Integer) objArr3[c6]).intValue();
                        objArr2 = Arrays.copyOf(objArr2, intValue + intValue);
                        obj8 = obj9;
                        i9 = intValue;
                    }
                    return new C6656W(i9, obj8, objArr2);
                }
                sArr = new short[m11868k];
                Arrays.fill(sArr, (short) -1);
                int i26 = 0;
                for (int i27 = 0; i27 < i9; i27++) {
                    int i28 = i26 + i26;
                    int i29 = i27 + i27;
                    Object obj10 = objArr2[i29];
                    obj10.getClass();
                    Object obj11 = objArr2[i29 ^ 1];
                    obj11.getClass();
                    int m11080I3 = AbstractC6453h.m11080I(obj10.hashCode());
                    while (true) {
                        int i30 = m11080I3 & i11;
                        char c9 = (char) sArr[i30];
                        if (c9 == 65535) {
                            sArr[i30] = (short) i28;
                            if (i26 < i27) {
                                objArr2[i28] = obj10;
                                objArr2[i28 ^ 1] = obj11;
                            }
                            i26++;
                        } else {
                            if (obj10.equals(objArr2[c9])) {
                                int i31 = c9 ^ 1;
                                Object obj12 = objArr2[i31];
                                obj12.getClass();
                                C6613L c6613l2 = new C6613L(obj10, obj11, obj12);
                                objArr2[i31] = obj11;
                                obj = c6613l2;
                                break;
                            }
                            m11080I3 = i30 + 1;
                        }
                    }
                }
                if (i26 != i9) {
                    bArr = new Object[]{sArr, Integer.valueOf(i26), obj};
                    obj = bArr;
                }
                obj = sArr;
            }
        }
        c8 = 0;
        z8 = obj instanceof Object[];
        Object obj82 = obj;
        if (z8) {
        }
        return new C6656W(i9, obj82, objArr2);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6617M
    /* renamed from: a */
    public final C6652V mo11862a() {
        return new C6652V(this.f26907q, 1, this.f26908r);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6617M
    /* renamed from: c */
    public final C6640S mo11863c() {
        return new C6640S(this, this.f26907q, this.f26908r);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6617M
    /* renamed from: d */
    public final C6648U mo11864d() {
        return new C6648U(this, new C6652V(this.f26907q, 0, this.f26908r));
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x009e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x009f A[RETURN] */
    @Override // com.google.android.gms.internal.cast.AbstractC6617M, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object get(Object obj) {
        Object obj2;
        if (obj != null) {
            int i8 = this.f26908r;
            Object[] objArr = this.f26907q;
            if (i8 == 1) {
                Object obj3 = objArr[0];
                obj3.getClass();
                if (obj3.equals(obj)) {
                    obj2 = objArr[1];
                    obj2.getClass();
                }
            } else {
                Object obj4 = this.f26906p;
                if (obj4 != null) {
                    if (obj4 instanceof byte[]) {
                        byte[] bArr = (byte[]) obj4;
                        int length = bArr.length - 1;
                        int m11080I = AbstractC6453h.m11080I(obj.hashCode());
                        while (true) {
                            int i9 = m11080I & length;
                            int i10 = bArr[i9] & 255;
                            if (i10 == 255) {
                                break;
                            }
                            if (obj.equals(objArr[i10])) {
                                obj2 = objArr[i10 ^ 1];
                                break;
                            }
                            m11080I = i9 + 1;
                        }
                    } else if (obj4 instanceof short[]) {
                        short[] sArr = (short[]) obj4;
                        int length2 = sArr.length - 1;
                        int m11080I2 = AbstractC6453h.m11080I(obj.hashCode());
                        while (true) {
                            int i11 = m11080I2 & length2;
                            char c6 = (char) sArr[i11];
                            if (c6 == 65535) {
                                break;
                            }
                            if (obj.equals(objArr[c6])) {
                                obj2 = objArr[c6 ^ 1];
                                break;
                            }
                            m11080I2 = i11 + 1;
                        }
                    } else {
                        int[] iArr = (int[]) obj4;
                        int length3 = iArr.length - 1;
                        int m11080I3 = AbstractC6453h.m11080I(obj.hashCode());
                        while (true) {
                            int i12 = m11080I3 & length3;
                            int i13 = iArr[i12];
                            if (i13 == -1) {
                                break;
                            }
                            if (obj.equals(objArr[i13])) {
                                obj2 = objArr[i13 ^ 1];
                                break;
                            }
                            m11080I3 = i12 + 1;
                        }
                    }
                }
            }
            if (obj2 != null) {
                return null;
            }
            return obj2;
        }
        obj2 = null;
        if (obj2 != null) {
        }
    }

    @Override // java.util.Map
    public final int size() {
        return this.f26908r;
    }
}
