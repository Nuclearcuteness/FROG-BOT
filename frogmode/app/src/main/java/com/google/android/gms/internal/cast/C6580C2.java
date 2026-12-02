package com.google.android.gms.internal.cast;

import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Logger;
import org.chromium.net.UrlRequest;
import p008B.AbstractC0203L;
import p159S4.AbstractC4069E1;
import p395t2.AbstractC10980c;
import p442z0.AbstractC12295c;
import sun.misc.Unsafe;

/* renamed from: com.google.android.gms.internal.cast.C2 */
/* loaded from: classes3.dex */
public final class C6580C2 implements InterfaceC6612K2 {

    /* renamed from: h */
    public static final int[] f26747h = new int[0];

    /* renamed from: i */
    public static final Unsafe f26748i = AbstractC6659W2.m11894h();

    /* renamed from: a */
    public final int[] f26749a;

    /* renamed from: b */
    public final Object[] f26750b;

    /* renamed from: c */
    public final AbstractC6662X1 f26751c;

    /* renamed from: d */
    public final int[] f26752d;

    /* renamed from: e */
    public final int f26753e;

    /* renamed from: f */
    public final AbstractC6756u2 f26754f;

    /* renamed from: g */
    public final C6628O2 f26755g;

    public C6580C2(int[] iArr, Object[] objArr, AbstractC6662X1 abstractC6662X1, int[] iArr2, int i8, AbstractC6756u2 abstractC6756u2, C6628O2 c6628o2, C6688d2 c6688d2) {
        this.f26749a = iArr;
        this.f26750b = objArr;
        this.f26752d = iArr2;
        this.f26753e = i8;
        this.f26754f = abstractC6756u2;
        this.f26755g = c6628o2;
        this.f26751c = abstractC6662X1;
    }

    /* renamed from: i */
    public static boolean m11750i(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof AbstractC6708i2) {
            return ((AbstractC6708i2) obj).m12008g();
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x023c  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C6580C2 m11751k(C6608J2 c6608j2, AbstractC6756u2 abstractC6756u2, C6628O2 c6628o2, C6688d2 c6688d2) {
        int i8;
        int charAt;
        int charAt2;
        int i9;
        int i10;
        int[] iArr;
        int i11;
        int i12;
        char charAt3;
        int i13;
        char charAt4;
        int i14;
        char charAt5;
        int i15;
        char charAt6;
        int i16;
        int i17;
        int i18;
        char charAt7;
        int i19;
        char charAt8;
        int i20;
        int i21;
        Object[] objArr;
        int i22;
        int i23;
        int i24;
        int objectFieldOffset;
        int i25;
        String str;
        int i26;
        int i27;
        int i28;
        int i29;
        Field m11755q;
        int i30;
        char charAt9;
        int i31;
        int i32;
        int i33;
        int i34;
        Object obj;
        Field m11755q2;
        Object obj2;
        Field m11755q3;
        int i35;
        char charAt10;
        int i36;
        char charAt11;
        int i37;
        char charAt12;
        int i38;
        char charAt13;
        if (!(c6608j2 instanceof C6608J2)) {
            c6608j2.getClass();
            throw new ClassCastException();
        }
        String str2 = c6608j2.f26838b;
        int length = str2.length();
        char c6 = 55296;
        if (str2.charAt(0) >= 55296) {
            int i39 = 1;
            while (true) {
                i8 = i39 + 1;
                if (str2.charAt(i39) < 55296) {
                    break;
                }
                i39 = i8;
            }
        } else {
            i8 = 1;
        }
        int i40 = i8 + 1;
        int charAt14 = str2.charAt(i8);
        if (charAt14 >= 55296) {
            int i41 = charAt14 & 8191;
            int i42 = 13;
            while (true) {
                i38 = i40 + 1;
                charAt13 = str2.charAt(i40);
                if (charAt13 < 55296) {
                    break;
                }
                i41 |= (charAt13 & 8191) << i42;
                i42 += 13;
                i40 = i38;
            }
            charAt14 = i41 | (charAt13 << i42);
            i40 = i38;
        }
        if (charAt14 == 0) {
            iArr = f26747h;
            i10 = 0;
            charAt = 0;
            charAt2 = 0;
            i9 = 0;
            i11 = 0;
        } else {
            int i43 = i40 + 1;
            int charAt15 = str2.charAt(i40);
            if (charAt15 >= 55296) {
                int i44 = charAt15 & 8191;
                int i45 = 13;
                while (true) {
                    i19 = i43 + 1;
                    charAt8 = str2.charAt(i43);
                    if (charAt8 < 55296) {
                        break;
                    }
                    i44 |= (charAt8 & 8191) << i45;
                    i45 += 13;
                    i43 = i19;
                }
                charAt15 = i44 | (charAt8 << i45);
                i43 = i19;
            }
            int i46 = i43 + 1;
            int charAt16 = str2.charAt(i43);
            if (charAt16 >= 55296) {
                int i47 = charAt16 & 8191;
                int i48 = 13;
                while (true) {
                    i18 = i46 + 1;
                    charAt7 = str2.charAt(i46);
                    if (charAt7 < 55296) {
                        break;
                    }
                    i47 |= (charAt7 & 8191) << i48;
                    i48 += 13;
                    i46 = i18;
                }
                charAt16 = i47 | (charAt7 << i48);
                i46 = i18;
            }
            int i49 = i46 + 1;
            if (str2.charAt(i46) >= 55296) {
                while (true) {
                    i17 = i49 + 1;
                    if (str2.charAt(i49) < 55296) {
                        break;
                    }
                    i49 = i17;
                }
                i49 = i17;
            }
            int i50 = i49 + 1;
            if (str2.charAt(i49) >= 55296) {
                while (true) {
                    i16 = i50 + 1;
                    if (str2.charAt(i50) < 55296) {
                        break;
                    }
                    i50 = i16;
                }
                i50 = i16;
            }
            int i51 = i50 + 1;
            charAt = str2.charAt(i50);
            if (charAt >= 55296) {
                int i52 = charAt & 8191;
                int i53 = 13;
                while (true) {
                    i15 = i51 + 1;
                    charAt6 = str2.charAt(i51);
                    if (charAt6 < 55296) {
                        break;
                    }
                    i52 |= (charAt6 & 8191) << i53;
                    i53 += 13;
                    i51 = i15;
                }
                charAt = i52 | (charAt6 << i53);
                i51 = i15;
            }
            int i54 = i51 + 1;
            charAt2 = str2.charAt(i51);
            if (charAt2 >= 55296) {
                int i55 = charAt2 & 8191;
                int i56 = 13;
                while (true) {
                    i14 = i54 + 1;
                    charAt5 = str2.charAt(i54);
                    if (charAt5 < 55296) {
                        break;
                    }
                    i55 |= (charAt5 & 8191) << i56;
                    i56 += 13;
                    i54 = i14;
                }
                charAt2 = i55 | (charAt5 << i56);
                i54 = i14;
            }
            int i57 = i54 + 1;
            int charAt17 = str2.charAt(i54);
            if (charAt17 >= 55296) {
                int i58 = charAt17 & 8191;
                int i59 = 13;
                while (true) {
                    i13 = i57 + 1;
                    charAt4 = str2.charAt(i57);
                    if (charAt4 < 55296) {
                        break;
                    }
                    i58 |= (charAt4 & 8191) << i59;
                    i59 += 13;
                    i57 = i13;
                }
                charAt17 = i58 | (charAt4 << i59);
                i57 = i13;
            }
            int i60 = i57 + 1;
            int charAt18 = str2.charAt(i57);
            if (charAt18 >= 55296) {
                int i61 = charAt18 & 8191;
                int i62 = 13;
                while (true) {
                    i12 = i60 + 1;
                    charAt3 = str2.charAt(i60);
                    if (charAt3 < 55296) {
                        break;
                    }
                    i61 |= (charAt3 & 8191) << i62;
                    i62 += 13;
                    i60 = i12;
                }
                charAt18 = i61 | (charAt3 << i62);
                i60 = i12;
            }
            int i63 = charAt18 + charAt2 + charAt17;
            i9 = charAt15 + charAt15 + charAt16;
            i10 = charAt15;
            i40 = i60;
            iArr = new int[i63];
            i11 = charAt18;
        }
        Unsafe unsafe = f26748i;
        Class<?> cls = c6608j2.f26837a.getClass();
        int i64 = charAt2 + i11;
        int i65 = charAt + charAt;
        int[] iArr2 = new int[charAt * 3];
        Object[] objArr2 = new Object[i65];
        int i66 = i11;
        int i67 = 0;
        int i68 = 0;
        while (i40 < length) {
            int i69 = i40 + 1;
            int charAt19 = str2.charAt(i40);
            if (charAt19 >= c6) {
                int i70 = charAt19 & 8191;
                int i71 = i69;
                int i72 = 13;
                while (true) {
                    i37 = i71 + 1;
                    charAt12 = str2.charAt(i71);
                    if (charAt12 < c6) {
                        break;
                    }
                    i70 |= (charAt12 & 8191) << i72;
                    i72 += 13;
                    i71 = i37;
                }
                charAt19 = i70 | (charAt12 << i72);
                i20 = i37;
            } else {
                i20 = i69;
            }
            int i73 = i20 + 1;
            int charAt20 = str2.charAt(i20);
            if (charAt20 >= c6) {
                int i74 = charAt20 & 8191;
                int i75 = i73;
                int i76 = 13;
                while (true) {
                    i36 = i75 + 1;
                    charAt11 = str2.charAt(i75);
                    if (charAt11 < c6) {
                        break;
                    }
                    i74 |= (charAt11 & 8191) << i76;
                    i76 += 13;
                    i75 = i36;
                }
                charAt20 = i74 | (charAt11 << i76);
                i21 = i36;
            } else {
                i21 = i73;
            }
            if ((charAt20 & 1024) != 0) {
                iArr[i67] = i68;
                i67++;
            }
            int i77 = charAt20 & 255;
            int i78 = length;
            int i79 = charAt20 & 2048;
            Object[] objArr3 = c6608j2.f26839c;
            if (i77 >= 51) {
                int i80 = i21 + 1;
                int charAt21 = str2.charAt(i21);
                char c8 = 55296;
                if (charAt21 >= 55296) {
                    int i81 = charAt21 & 8191;
                    int i82 = i80;
                    int i83 = 13;
                    while (true) {
                        i35 = i82 + 1;
                        charAt10 = str2.charAt(i82);
                        if (charAt10 < c8) {
                            break;
                        }
                        i81 |= (charAt10 & 8191) << i83;
                        i83 += 13;
                        i82 = i35;
                        c8 = 55296;
                    }
                    charAt21 = i81 | (charAt10 << i83);
                    i32 = i35;
                } else {
                    i32 = i80;
                }
                int i84 = i32;
                int i85 = i77 - 51;
                objArr = objArr2;
                if (i85 == 9 || i85 == 17) {
                    i33 = i9 + 1;
                    int i86 = i68 / 3;
                    objArr[i86 + i86 + 1] = objArr3[i9];
                } else {
                    if (i85 == 12) {
                        if (c6608j2.m11823a() == 1 || i79 != 0) {
                            i33 = i9 + 1;
                            int i87 = i68 / 3;
                            objArr[i87 + i87 + 1] = objArr3[i9];
                        } else {
                            i34 = 0;
                            int i88 = charAt21 + charAt21;
                            obj = objArr3[i88];
                            int i89 = i34;
                            if (obj instanceof Field) {
                                m11755q2 = (Field) obj;
                            } else {
                                m11755q2 = m11755q(cls, (String) obj);
                                objArr3[i88] = m11755q2;
                            }
                            int objectFieldOffset2 = (int) unsafe.objectFieldOffset(m11755q2);
                            int i90 = i88 + 1;
                            obj2 = objArr3[i90];
                            if (obj2 instanceof Field) {
                                m11755q3 = (Field) obj2;
                            } else {
                                m11755q3 = m11755q(cls, (String) obj2);
                                objArr3[i90] = m11755q3;
                            }
                            str = str2;
                            i25 = (int) unsafe.objectFieldOffset(m11755q3);
                            i29 = i89;
                            i27 = i84;
                            objectFieldOffset = objectFieldOffset2;
                            i22 = charAt19;
                            i28 = 0;
                        }
                    }
                    i34 = i79;
                    int i882 = charAt21 + charAt21;
                    obj = objArr3[i882];
                    int i892 = i34;
                    if (obj instanceof Field) {
                    }
                    int objectFieldOffset22 = (int) unsafe.objectFieldOffset(m11755q2);
                    int i902 = i882 + 1;
                    obj2 = objArr3[i902];
                    if (obj2 instanceof Field) {
                    }
                    str = str2;
                    i25 = (int) unsafe.objectFieldOffset(m11755q3);
                    i29 = i892;
                    i27 = i84;
                    objectFieldOffset = objectFieldOffset22;
                    i22 = charAt19;
                    i28 = 0;
                }
                i9 = i33;
                i34 = i79;
                int i8822 = charAt21 + charAt21;
                obj = objArr3[i8822];
                int i8922 = i34;
                if (obj instanceof Field) {
                }
                int objectFieldOffset222 = (int) unsafe.objectFieldOffset(m11755q2);
                int i9022 = i8822 + 1;
                obj2 = objArr3[i9022];
                if (obj2 instanceof Field) {
                }
                str = str2;
                i25 = (int) unsafe.objectFieldOffset(m11755q3);
                i29 = i8922;
                i27 = i84;
                objectFieldOffset = objectFieldOffset222;
                i22 = charAt19;
                i28 = 0;
            } else {
                objArr = objArr2;
                int i91 = i9 + 1;
                Field m11755q4 = m11755q(cls, (String) objArr3[i9]);
                if (i77 == 9 || i77 == 17) {
                    i22 = charAt19;
                    int i92 = i68 / 3;
                    objArr[i92 + i92 + 1] = m11755q4.getType();
                } else {
                    if (i77 == 27) {
                        i22 = charAt19;
                        i31 = 1;
                        i9 += 2;
                    } else if (i77 == 49) {
                        i9 += 2;
                        i22 = charAt19;
                        i31 = 1;
                    } else {
                        if (i77 == 12 || i77 == 30 || i77 == 44) {
                            i22 = charAt19;
                            if (c6608j2.m11823a() == 1 || i79 != 0) {
                                i9 += 2;
                                int i93 = i68 / 3;
                                objArr[i93 + i93 + 1] = objArr3[i91];
                                i23 = i21;
                                i24 = i79;
                            } else {
                                i23 = i21;
                                i9 = i91;
                                i24 = 0;
                            }
                        } else if (i77 == 50) {
                            int i94 = i9 + 2;
                            int i95 = i66 + 1;
                            iArr[i66] = i68;
                            int i96 = i68 / 3;
                            int i97 = i96 + i96;
                            objArr[i97] = objArr3[i91];
                            if (i79 != 0) {
                                i9 += 3;
                                objArr[i97 + 1] = objArr3[i94];
                                i23 = i21;
                                i24 = i79;
                                i66 = i95;
                            } else {
                                i9 = i94;
                                i23 = i21;
                                i66 = i95;
                                i24 = 0;
                            }
                            i22 = charAt19;
                        } else {
                            i22 = charAt19;
                        }
                        objectFieldOffset = (int) unsafe.objectFieldOffset(m11755q4);
                        i25 = 1048575;
                        if ((charAt20 & 4096) != 0 || i77 > 17) {
                            str = str2;
                            int i98 = i23;
                            i26 = i24;
                            i27 = i98;
                            i28 = 0;
                        } else {
                            int i99 = i23 + 1;
                            int charAt22 = str2.charAt(i23);
                            i26 = i24;
                            if (charAt22 >= 55296) {
                                int i100 = charAt22 & 8191;
                                int i101 = 13;
                                while (true) {
                                    i30 = i99 + 1;
                                    charAt9 = str2.charAt(i99);
                                    if (charAt9 < 55296) {
                                        break;
                                    }
                                    i100 |= (charAt9 & 8191) << i101;
                                    i101 += 13;
                                    i99 = i30;
                                }
                                charAt22 = i100 | (charAt9 << i101);
                                i99 = i30;
                            }
                            int i102 = (charAt22 / 32) + i10 + i10;
                            Object obj3 = objArr3[i102];
                            str = str2;
                            if (obj3 instanceof Field) {
                                m11755q = (Field) obj3;
                            } else {
                                m11755q = m11755q(cls, (String) obj3);
                                objArr3[i102] = m11755q;
                            }
                            i28 = charAt22 % 32;
                            i27 = i99;
                            i25 = (int) unsafe.objectFieldOffset(m11755q);
                        }
                        if (i77 >= 18 && i77 <= 49) {
                            iArr[i64] = objectFieldOffset;
                            i64++;
                        }
                        i29 = i26;
                    }
                    int i103 = i68 / 3;
                    objArr[i103 + i103 + i31] = objArr3[i91];
                    i23 = i21;
                    i24 = i79;
                    objectFieldOffset = (int) unsafe.objectFieldOffset(m11755q4);
                    i25 = 1048575;
                    if ((charAt20 & 4096) != 0) {
                    }
                    str = str2;
                    int i982 = i23;
                    i26 = i24;
                    i27 = i982;
                    i28 = 0;
                    if (i77 >= 18) {
                        iArr[i64] = objectFieldOffset;
                        i64++;
                    }
                    i29 = i26;
                }
                i23 = i21;
                i24 = i79;
                i9 = i91;
                objectFieldOffset = (int) unsafe.objectFieldOffset(m11755q4);
                i25 = 1048575;
                if ((charAt20 & 4096) != 0) {
                }
                str = str2;
                int i9822 = i23;
                i26 = i24;
                i27 = i9822;
                i28 = 0;
                if (i77 >= 18) {
                }
                i29 = i26;
            }
            int i104 = i68 + 1;
            iArr2[i68] = i22;
            int i105 = i68 + 2;
            int i106 = i27;
            iArr2[i104] = ((charAt20 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) != 0 ? 536870912 : 0) | ((charAt20 & 256) != 0 ? 268435456 : 0) | (i29 != 0 ? Integer.MIN_VALUE : 0) | (i77 << 20) | objectFieldOffset;
            i68 += 3;
            iArr2[i105] = (i28 << 20) | i25;
            length = i78;
            i40 = i106;
            str2 = str;
            objArr2 = objArr;
            c6 = 55296;
        }
        return new C6580C2(iArr2, objArr2, c6608j2.f26837a, iArr, i11, abstractC6756u2, c6628o2, c6688d2);
    }

    /* renamed from: l */
    public static int m11752l(long j8, Object obj) {
        return ((Integer) AbstractC6659W2.m11893g(j8, obj)).intValue();
    }

    /* renamed from: m */
    public static int m11753m(int i8) {
        return (i8 >>> 20) & 255;
    }

    /* renamed from: o */
    public static long m11754o(long j8, Object obj) {
        return ((Long) AbstractC6659W2.m11893g(j8, obj)).longValue();
    }

    /* renamed from: q */
    public static Field m11755q(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String arrays = Arrays.toString(declaredFields);
            StringBuilder m519t = AbstractC0203L.m519t("Field ", str, " for ", name, " not found. Known fields are ");
            m519t.append(arrays);
            throw new RuntimeException(m519t.toString());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:106:0x01eb, code lost:
    
        if (r2 != false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00d9, code lost:
    
        if (r2 != false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00db, code lost:
    
        r6 = 1231;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00dd, code lost:
    
        r1 = r6 + r1;
     */
    @Override // com.google.android.gms.internal.cast.InterfaceC6612K2
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int mo11756a(AbstractC6708i2 abstractC6708i2) {
        int i8;
        long doubleToLongBits;
        int i9;
        int floatToIntBits;
        int i10;
        int i11;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            int[] iArr = this.f26749a;
            if (i12 >= iArr.length) {
                this.f26755g.getClass();
                abstractC6708i2.zzc.getClass();
                return (i13 * 53) + 506991;
            }
            int m11765n = m11765n(i12);
            int i14 = 1048575 & m11765n;
            int m11753m = m11753m(m11765n);
            int i15 = iArr[i12];
            long j8 = i14;
            int i16 = 1237;
            int i17 = 37;
            switch (m11753m) {
                case 0:
                    i8 = i13 * 53;
                    doubleToLongBits = Double.doubleToLongBits(AbstractC6659W2.f26917c.mo11878a(j8, abstractC6708i2));
                    Charset charset = AbstractC6732o2.f27140a;
                    i13 = i8 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 1:
                    i9 = i13 * 53;
                    floatToIntBits = Float.floatToIntBits(AbstractC6659W2.f26917c.mo11879b(j8, abstractC6708i2));
                    i13 = floatToIntBits + i9;
                    break;
                case 2:
                    i8 = i13 * 53;
                    doubleToLongBits = AbstractC6659W2.m11891e(j8, abstractC6708i2);
                    Charset charset2 = AbstractC6732o2.f27140a;
                    i13 = i8 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 3:
                    i8 = i13 * 53;
                    doubleToLongBits = AbstractC6659W2.m11891e(j8, abstractC6708i2);
                    Charset charset3 = AbstractC6732o2.f27140a;
                    i13 = i8 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 4:
                    i9 = i13 * 53;
                    floatToIntBits = AbstractC6659W2.m11890d(j8, abstractC6708i2);
                    i13 = floatToIntBits + i9;
                    break;
                case 5:
                    i8 = i13 * 53;
                    doubleToLongBits = AbstractC6659W2.m11891e(j8, abstractC6708i2);
                    Charset charset4 = AbstractC6732o2.f27140a;
                    i13 = i8 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 6:
                    i9 = i13 * 53;
                    floatToIntBits = AbstractC6659W2.m11890d(j8, abstractC6708i2);
                    i13 = floatToIntBits + i9;
                    break;
                case 7:
                    i10 = i13 * 53;
                    boolean mo11884g = AbstractC6659W2.f26917c.mo11884g(j8, abstractC6708i2);
                    Charset charset5 = AbstractC6732o2.f27140a;
                    break;
                case 8:
                    i9 = i13 * 53;
                    floatToIntBits = ((String) AbstractC6659W2.m11893g(j8, abstractC6708i2)).hashCode();
                    i13 = floatToIntBits + i9;
                    break;
                case 9:
                    i11 = i13 * 53;
                    Object m11893g = AbstractC6659W2.m11893g(j8, abstractC6708i2);
                    if (m11893g != null) {
                        i17 = m11893g.hashCode();
                    }
                    i13 = i11 + i17;
                    break;
                case 10:
                    i9 = i13 * 53;
                    floatToIntBits = AbstractC6659W2.m11893g(j8, abstractC6708i2).hashCode();
                    i13 = floatToIntBits + i9;
                    break;
                case 11:
                    i9 = i13 * 53;
                    floatToIntBits = AbstractC6659W2.m11890d(j8, abstractC6708i2);
                    i13 = floatToIntBits + i9;
                    break;
                case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                    i9 = i13 * 53;
                    floatToIntBits = AbstractC6659W2.m11890d(j8, abstractC6708i2);
                    i13 = floatToIntBits + i9;
                    break;
                case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                    i9 = i13 * 53;
                    floatToIntBits = AbstractC6659W2.m11890d(j8, abstractC6708i2);
                    i13 = floatToIntBits + i9;
                    break;
                case UrlRequest.Status.READING_RESPONSE /* 14 */:
                    i8 = i13 * 53;
                    doubleToLongBits = AbstractC6659W2.m11891e(j8, abstractC6708i2);
                    Charset charset6 = AbstractC6732o2.f27140a;
                    i13 = i8 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case AbstractC12295c.f51960e /* 15 */:
                    i9 = i13 * 53;
                    floatToIntBits = AbstractC6659W2.m11890d(j8, abstractC6708i2);
                    i13 = floatToIntBits + i9;
                    break;
                case 16:
                    i8 = i13 * 53;
                    doubleToLongBits = AbstractC6659W2.m11891e(j8, abstractC6708i2);
                    Charset charset7 = AbstractC6732o2.f27140a;
                    i13 = i8 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 17:
                    i11 = i13 * 53;
                    Object m11893g2 = AbstractC6659W2.m11893g(j8, abstractC6708i2);
                    if (m11893g2 != null) {
                        i17 = m11893g2.hashCode();
                    }
                    i13 = i11 + i17;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case AbstractC12295c.f51961f /* 48 */:
                case 49:
                    i9 = i13 * 53;
                    floatToIntBits = AbstractC6659W2.m11893g(j8, abstractC6708i2).hashCode();
                    i13 = floatToIntBits + i9;
                    break;
                case 50:
                    i9 = i13 * 53;
                    floatToIntBits = AbstractC6659W2.m11893g(j8, abstractC6708i2).hashCode();
                    i13 = floatToIntBits + i9;
                    break;
                case 51:
                    if (!m11764j(i15, abstractC6708i2, i12)) {
                        break;
                    } else {
                        i8 = i13 * 53;
                        doubleToLongBits = Double.doubleToLongBits(((Double) AbstractC6659W2.m11893g(j8, abstractC6708i2)).doubleValue());
                        Charset charset8 = AbstractC6732o2.f27140a;
                        i13 = i8 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case 52:
                    if (!m11764j(i15, abstractC6708i2, i12)) {
                        break;
                    } else {
                        i9 = i13 * 53;
                        floatToIntBits = Float.floatToIntBits(((Float) AbstractC6659W2.m11893g(j8, abstractC6708i2)).floatValue());
                        i13 = floatToIntBits + i9;
                        break;
                    }
                case 53:
                    if (!m11764j(i15, abstractC6708i2, i12)) {
                        break;
                    } else {
                        i8 = i13 * 53;
                        doubleToLongBits = m11754o(j8, abstractC6708i2);
                        Charset charset9 = AbstractC6732o2.f27140a;
                        i13 = i8 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case 54:
                    if (!m11764j(i15, abstractC6708i2, i12)) {
                        break;
                    } else {
                        i8 = i13 * 53;
                        doubleToLongBits = m11754o(j8, abstractC6708i2);
                        Charset charset10 = AbstractC6732o2.f27140a;
                        i13 = i8 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case 55:
                    if (!m11764j(i15, abstractC6708i2, i12)) {
                        break;
                    } else {
                        i9 = i13 * 53;
                        floatToIntBits = m11752l(j8, abstractC6708i2);
                        i13 = floatToIntBits + i9;
                        break;
                    }
                case 56:
                    if (!m11764j(i15, abstractC6708i2, i12)) {
                        break;
                    } else {
                        i8 = i13 * 53;
                        doubleToLongBits = m11754o(j8, abstractC6708i2);
                        Charset charset11 = AbstractC6732o2.f27140a;
                        i13 = i8 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case 57:
                    if (!m11764j(i15, abstractC6708i2, i12)) {
                        break;
                    } else {
                        i9 = i13 * 53;
                        floatToIntBits = m11752l(j8, abstractC6708i2);
                        i13 = floatToIntBits + i9;
                        break;
                    }
                case 58:
                    if (!m11764j(i15, abstractC6708i2, i12)) {
                        break;
                    } else {
                        i10 = i13 * 53;
                        boolean booleanValue = ((Boolean) AbstractC6659W2.m11893g(j8, abstractC6708i2)).booleanValue();
                        Charset charset12 = AbstractC6732o2.f27140a;
                        break;
                    }
                case 59:
                    if (!m11764j(i15, abstractC6708i2, i12)) {
                        break;
                    } else {
                        i9 = i13 * 53;
                        floatToIntBits = ((String) AbstractC6659W2.m11893g(j8, abstractC6708i2)).hashCode();
                        i13 = floatToIntBits + i9;
                        break;
                    }
                case 60:
                    if (!m11764j(i15, abstractC6708i2, i12)) {
                        break;
                    } else {
                        i9 = i13 * 53;
                        floatToIntBits = AbstractC6659W2.m11893g(j8, abstractC6708i2).hashCode();
                        i13 = floatToIntBits + i9;
                        break;
                    }
                case 61:
                    if (!m11764j(i15, abstractC6708i2, i12)) {
                        break;
                    } else {
                        i9 = i13 * 53;
                        floatToIntBits = AbstractC6659W2.m11893g(j8, abstractC6708i2).hashCode();
                        i13 = floatToIntBits + i9;
                        break;
                    }
                case 62:
                    if (!m11764j(i15, abstractC6708i2, i12)) {
                        break;
                    } else {
                        i9 = i13 * 53;
                        floatToIntBits = m11752l(j8, abstractC6708i2);
                        i13 = floatToIntBits + i9;
                        break;
                    }
                case 63:
                    if (!m11764j(i15, abstractC6708i2, i12)) {
                        break;
                    } else {
                        i9 = i13 * 53;
                        floatToIntBits = m11752l(j8, abstractC6708i2);
                        i13 = floatToIntBits + i9;
                        break;
                    }
                case 64:
                    if (!m11764j(i15, abstractC6708i2, i12)) {
                        break;
                    } else {
                        i9 = i13 * 53;
                        floatToIntBits = m11752l(j8, abstractC6708i2);
                        i13 = floatToIntBits + i9;
                        break;
                    }
                case 65:
                    if (!m11764j(i15, abstractC6708i2, i12)) {
                        break;
                    } else {
                        i8 = i13 * 53;
                        doubleToLongBits = m11754o(j8, abstractC6708i2);
                        Charset charset13 = AbstractC6732o2.f27140a;
                        i13 = i8 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case 66:
                    if (!m11764j(i15, abstractC6708i2, i12)) {
                        break;
                    } else {
                        i9 = i13 * 53;
                        floatToIntBits = m11752l(j8, abstractC6708i2);
                        i13 = floatToIntBits + i9;
                        break;
                    }
                case 67:
                    if (!m11764j(i15, abstractC6708i2, i12)) {
                        break;
                    } else {
                        i8 = i13 * 53;
                        doubleToLongBits = m11754o(j8, abstractC6708i2);
                        Charset charset14 = AbstractC6732o2.f27140a;
                        i13 = i8 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case 68:
                    if (!m11764j(i15, abstractC6708i2, i12)) {
                        break;
                    } else {
                        i9 = i13 * 53;
                        floatToIntBits = AbstractC6659W2.m11893g(j8, abstractC6708i2).hashCode();
                        i13 = floatToIntBits + i9;
                        break;
                    }
            }
            i12 += 3;
        }
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC6612K2
    /* renamed from: b */
    public final boolean mo11757b(AbstractC6708i2 abstractC6708i2, AbstractC6708i2 abstractC6708i22) {
        boolean m11841e;
        int i8 = 0;
        while (true) {
            int[] iArr = this.f26749a;
            if (i8 < iArr.length) {
                int m11765n = m11765n(i8);
                long j8 = m11765n & 1048575;
                switch (m11753m(m11765n)) {
                    case 0:
                        if (!m11770u(abstractC6708i2, abstractC6708i22, i8)) {
                            break;
                        } else {
                            AbstractC6655V2 abstractC6655V2 = AbstractC6659W2.f26917c;
                            if (Double.doubleToLongBits(abstractC6655V2.mo11878a(j8, abstractC6708i2)) != Double.doubleToLongBits(abstractC6655V2.mo11878a(j8, abstractC6708i22))) {
                                break;
                            } else {
                                continue;
                                i8 += 3;
                            }
                        }
                    case 1:
                        if (!m11770u(abstractC6708i2, abstractC6708i22, i8)) {
                            break;
                        } else {
                            AbstractC6655V2 abstractC6655V22 = AbstractC6659W2.f26917c;
                            if (Float.floatToIntBits(abstractC6655V22.mo11879b(j8, abstractC6708i2)) != Float.floatToIntBits(abstractC6655V22.mo11879b(j8, abstractC6708i22))) {
                                break;
                            } else {
                                continue;
                                i8 += 3;
                            }
                        }
                    case 2:
                        if (m11770u(abstractC6708i2, abstractC6708i22, i8) && AbstractC6659W2.m11891e(j8, abstractC6708i2) == AbstractC6659W2.m11891e(j8, abstractC6708i22)) {
                            continue;
                            i8 += 3;
                        }
                        break;
                    case 3:
                        if (m11770u(abstractC6708i2, abstractC6708i22, i8) && AbstractC6659W2.m11891e(j8, abstractC6708i2) == AbstractC6659W2.m11891e(j8, abstractC6708i22)) {
                            continue;
                            i8 += 3;
                        }
                        break;
                    case 4:
                        if (m11770u(abstractC6708i2, abstractC6708i22, i8) && AbstractC6659W2.m11890d(j8, abstractC6708i2) == AbstractC6659W2.m11890d(j8, abstractC6708i22)) {
                            continue;
                            i8 += 3;
                        }
                        break;
                    case 5:
                        if (m11770u(abstractC6708i2, abstractC6708i22, i8) && AbstractC6659W2.m11891e(j8, abstractC6708i2) == AbstractC6659W2.m11891e(j8, abstractC6708i22)) {
                            continue;
                            i8 += 3;
                        }
                        break;
                    case 6:
                        if (m11770u(abstractC6708i2, abstractC6708i22, i8) && AbstractC6659W2.m11890d(j8, abstractC6708i2) == AbstractC6659W2.m11890d(j8, abstractC6708i22)) {
                            continue;
                            i8 += 3;
                        }
                        break;
                    case 7:
                        if (!m11770u(abstractC6708i2, abstractC6708i22, i8)) {
                            break;
                        } else {
                            AbstractC6655V2 abstractC6655V23 = AbstractC6659W2.f26917c;
                            if (abstractC6655V23.mo11884g(j8, abstractC6708i2) != abstractC6655V23.mo11884g(j8, abstractC6708i22)) {
                                break;
                            } else {
                                continue;
                                i8 += 3;
                            }
                        }
                    case 8:
                        if (m11770u(abstractC6708i2, abstractC6708i22, i8) && AbstractC6616L2.m11841e(AbstractC6659W2.m11893g(j8, abstractC6708i2), AbstractC6659W2.m11893g(j8, abstractC6708i22))) {
                            continue;
                            i8 += 3;
                        }
                        break;
                    case 9:
                        if (m11770u(abstractC6708i2, abstractC6708i22, i8) && AbstractC6616L2.m11841e(AbstractC6659W2.m11893g(j8, abstractC6708i2), AbstractC6659W2.m11893g(j8, abstractC6708i22))) {
                            continue;
                            i8 += 3;
                        }
                        break;
                    case 10:
                        if (m11770u(abstractC6708i2, abstractC6708i22, i8) && AbstractC6616L2.m11841e(AbstractC6659W2.m11893g(j8, abstractC6708i2), AbstractC6659W2.m11893g(j8, abstractC6708i22))) {
                            continue;
                            i8 += 3;
                        }
                        break;
                    case 11:
                        if (m11770u(abstractC6708i2, abstractC6708i22, i8) && AbstractC6659W2.m11890d(j8, abstractC6708i2) == AbstractC6659W2.m11890d(j8, abstractC6708i22)) {
                            continue;
                            i8 += 3;
                        }
                        break;
                    case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                        if (m11770u(abstractC6708i2, abstractC6708i22, i8) && AbstractC6659W2.m11890d(j8, abstractC6708i2) == AbstractC6659W2.m11890d(j8, abstractC6708i22)) {
                            continue;
                            i8 += 3;
                        }
                        break;
                    case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                        if (m11770u(abstractC6708i2, abstractC6708i22, i8) && AbstractC6659W2.m11890d(j8, abstractC6708i2) == AbstractC6659W2.m11890d(j8, abstractC6708i22)) {
                            continue;
                            i8 += 3;
                        }
                        break;
                    case UrlRequest.Status.READING_RESPONSE /* 14 */:
                        if (m11770u(abstractC6708i2, abstractC6708i22, i8) && AbstractC6659W2.m11891e(j8, abstractC6708i2) == AbstractC6659W2.m11891e(j8, abstractC6708i22)) {
                            continue;
                            i8 += 3;
                        }
                        break;
                    case AbstractC12295c.f51960e /* 15 */:
                        if (m11770u(abstractC6708i2, abstractC6708i22, i8) && AbstractC6659W2.m11890d(j8, abstractC6708i2) == AbstractC6659W2.m11890d(j8, abstractC6708i22)) {
                            continue;
                            i8 += 3;
                        }
                        break;
                    case 16:
                        if (m11770u(abstractC6708i2, abstractC6708i22, i8) && AbstractC6659W2.m11891e(j8, abstractC6708i2) == AbstractC6659W2.m11891e(j8, abstractC6708i22)) {
                            continue;
                            i8 += 3;
                        }
                        break;
                    case 17:
                        if (m11770u(abstractC6708i2, abstractC6708i22, i8) && AbstractC6616L2.m11841e(AbstractC6659W2.m11893g(j8, abstractC6708i2), AbstractC6659W2.m11893g(j8, abstractC6708i22))) {
                            continue;
                            i8 += 3;
                        }
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case 32:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                    case 41:
                    case 42:
                    case 43:
                    case 44:
                    case 45:
                    case 46:
                    case 47:
                    case AbstractC12295c.f51961f /* 48 */:
                    case 49:
                        m11841e = AbstractC6616L2.m11841e(AbstractC6659W2.m11893g(j8, abstractC6708i2), AbstractC6659W2.m11893g(j8, abstractC6708i22));
                        break;
                    case 50:
                        m11841e = AbstractC6616L2.m11841e(AbstractC6659W2.m11893g(j8, abstractC6708i2), AbstractC6659W2.m11893g(j8, abstractC6708i22));
                        break;
                    case 51:
                    case 52:
                    case 53:
                    case 54:
                    case 55:
                    case 56:
                    case 57:
                    case 58:
                    case 59:
                    case 60:
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                    case 68:
                        long j9 = iArr[i8 + 2] & 1048575;
                        if (AbstractC6659W2.m11890d(j9, abstractC6708i2) == AbstractC6659W2.m11890d(j9, abstractC6708i22) && AbstractC6616L2.m11841e(AbstractC6659W2.m11893g(j8, abstractC6708i2), AbstractC6659W2.m11893g(j8, abstractC6708i22))) {
                            continue;
                            i8 += 3;
                        }
                        break;
                    default:
                        i8 += 3;
                }
                if (m11841e) {
                    i8 += 3;
                }
            } else {
                this.f26755g.getClass();
                if (abstractC6708i2.zzc.equals(abstractC6708i22.zzc)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.android.gms.internal.cast.InterfaceC6612K2
    /* renamed from: c */
    public final void mo11758c(Object obj, C6768x2 c6768x2) {
        int i8;
        C6580C2 c6580c2 = this;
        Unsafe unsafe = f26748i;
        int i9 = 1048575;
        int i10 = 0;
        int i11 = 1048575;
        int i12 = 0;
        while (true) {
            int[] iArr = c6580c2.f26749a;
            if (i10 >= iArr.length) {
                c6580c2.f26755g.getClass();
                C6624N2 c6624n2 = ((AbstractC6708i2) obj).zzc;
                return;
            }
            int m11765n = c6580c2.m11765n(i10);
            int m11753m = m11753m(m11765n);
            int i13 = iArr[i10];
            if (m11753m <= 17) {
                int i14 = iArr[i10 + 2];
                int i15 = i14 & i9;
                if (i15 != i11) {
                    i12 = i15 == i9 ? 0 : unsafe.getInt(obj, i15);
                    i11 = i15;
                }
                i8 = 1 << (i14 >>> 20);
            } else {
                i8 = 0;
            }
            long j8 = m11765n & i9;
            switch (m11753m) {
                case 0:
                    if (c6580c2.m11772w(obj, i10, i11, i12, i8)) {
                        ((C6684c2) c6768x2.f27196m).m11922K(i13, Double.doubleToRawLongBits(AbstractC6659W2.f26917c.mo11878a(j8, obj)));
                    }
                    i10 += 3;
                    i9 = 1048575;
                case 1:
                    if (c6580c2.m11772w(obj, i10, i11, i12, i8)) {
                        ((C6684c2) c6768x2.f27196m).m11920I(i13, Float.floatToRawIntBits(AbstractC6659W2.f26917c.mo11879b(j8, obj)));
                    }
                    c6580c2 = this;
                    i10 += 3;
                    i9 = 1048575;
                case 2:
                    if (c6580c2.m11772w(obj, i10, i11, i12, i8)) {
                        ((C6684c2) c6768x2.f27196m).m11927P(i13, unsafe.getLong(obj, j8));
                    }
                    c6580c2 = this;
                    i10 += 3;
                    i9 = 1048575;
                case 3:
                    if (c6580c2.m11772w(obj, i10, i11, i12, i8)) {
                        ((C6684c2) c6768x2.f27196m).m11927P(i13, unsafe.getLong(obj, j8));
                    }
                    c6580c2 = this;
                    i10 += 3;
                    i9 = 1048575;
                case 4:
                    if (c6580c2.m11772w(obj, i10, i11, i12, i8)) {
                        int i16 = unsafe.getInt(obj, j8);
                        C6684c2 c6684c2 = (C6684c2) c6768x2.f27196m;
                        c6684c2.m11926O(i13 << 3);
                        if (i16 >= 0) {
                            c6684c2.m11926O(i16);
                        } else {
                            c6684c2.m11928Q(i16);
                        }
                    }
                    c6580c2 = this;
                    i10 += 3;
                    i9 = 1048575;
                case 5:
                    if (c6580c2.m11772w(obj, i10, i11, i12, i8)) {
                        ((C6684c2) c6768x2.f27196m).m11922K(i13, unsafe.getLong(obj, j8));
                    }
                    c6580c2 = this;
                    i10 += 3;
                    i9 = 1048575;
                case 6:
                    if (c6580c2.m11772w(obj, i10, i11, i12, i8)) {
                        ((C6684c2) c6768x2.f27196m).m11920I(i13, unsafe.getInt(obj, j8));
                    }
                    c6580c2 = this;
                    i10 += 3;
                    i9 = 1048575;
                case 7:
                    if (c6580c2.m11772w(obj, i10, i11, i12, i8)) {
                        boolean mo11884g = AbstractC6659W2.f26917c.mo11884g(j8, obj);
                        C6684c2 c6684c22 = (C6684c2) c6768x2.f27196m;
                        c6684c22.m11926O(i13 << 3);
                        c6684c22.m11917F(mo11884g ? (byte) 1 : (byte) 0);
                    }
                    c6580c2 = this;
                    i10 += 3;
                    i9 = 1048575;
                case 8:
                    if (c6580c2.m11772w(obj, i10, i11, i12, i8)) {
                        Object object = unsafe.getObject(obj, j8);
                        if (object instanceof String) {
                            ((C6684c2) c6768x2.f27196m).m11924M(i13, (String) object);
                        } else {
                            ((C6684c2) c6768x2.f27196m).m11919H(i13, (C6680b2) object);
                        }
                    }
                    c6580c2 = this;
                    i10 += 3;
                    i9 = 1048575;
                case 9:
                    if (c6580c2.m11772w(obj, i10, i11, i12, i8)) {
                        c6768x2.m12068c(i13, unsafe.getObject(obj, j8), c6580c2.m11766p(i10));
                    }
                    i10 += 3;
                    i9 = 1048575;
                case 10:
                    if (c6580c2.m11772w(obj, i10, i11, i12, i8)) {
                        ((C6684c2) c6768x2.f27196m).m11919H(i13, (C6680b2) unsafe.getObject(obj, j8));
                    }
                    c6580c2 = this;
                    i10 += 3;
                    i9 = 1048575;
                case 11:
                    if (c6580c2.m11772w(obj, i10, i11, i12, i8)) {
                        int i17 = unsafe.getInt(obj, j8);
                        C6684c2 c6684c23 = (C6684c2) c6768x2.f27196m;
                        c6684c23.m11926O(i13 << 3);
                        c6684c23.m11926O(i17);
                    }
                    c6580c2 = this;
                    i10 += 3;
                    i9 = 1048575;
                case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                    if (c6580c2.m11772w(obj, i10, i11, i12, i8)) {
                        int i18 = unsafe.getInt(obj, j8);
                        C6684c2 c6684c24 = (C6684c2) c6768x2.f27196m;
                        c6684c24.m11926O(i13 << 3);
                        if (i18 >= 0) {
                            c6684c24.m11926O(i18);
                        } else {
                            c6684c24.m11928Q(i18);
                        }
                    }
                    c6580c2 = this;
                    i10 += 3;
                    i9 = 1048575;
                case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                    if (c6580c2.m11772w(obj, i10, i11, i12, i8)) {
                        ((C6684c2) c6768x2.f27196m).m11920I(i13, unsafe.getInt(obj, j8));
                    }
                    c6580c2 = this;
                    i10 += 3;
                    i9 = 1048575;
                case UrlRequest.Status.READING_RESPONSE /* 14 */:
                    if (c6580c2.m11772w(obj, i10, i11, i12, i8)) {
                        ((C6684c2) c6768x2.f27196m).m11922K(i13, unsafe.getLong(obj, j8));
                    }
                    c6580c2 = this;
                    i10 += 3;
                    i9 = 1048575;
                case AbstractC12295c.f51960e /* 15 */:
                    if (c6580c2.m11772w(obj, i10, i11, i12, i8)) {
                        int i19 = unsafe.getInt(obj, j8);
                        C6684c2 c6684c25 = (C6684c2) c6768x2.f27196m;
                        c6684c25.m11926O(i13 << 3);
                        c6684c25.m11926O((i19 >> 31) ^ (i19 + i19));
                    }
                    c6580c2 = this;
                    i10 += 3;
                    i9 = 1048575;
                case 16:
                    if (c6580c2.m11772w(obj, i10, i11, i12, i8)) {
                        long j9 = unsafe.getLong(obj, j8);
                        ((C6684c2) c6768x2.f27196m).m11927P(i13, (j9 + j9) ^ (j9 >> 63));
                    }
                    c6580c2 = this;
                    i10 += 3;
                    i9 = 1048575;
                case 17:
                    if (c6580c2.m11772w(obj, i10, i11, i12, i8)) {
                        c6768x2.m12067b(i13, unsafe.getObject(obj, j8), c6580c2.m11766p(i10));
                    }
                    i10 += 3;
                    i9 = 1048575;
                case 18:
                    AbstractC6616L2.m11853q(iArr[i10], (List) unsafe.getObject(obj, j8), c6768x2, false);
                    i10 += 3;
                    i9 = 1048575;
                case 19:
                    AbstractC6616L2.m11857u(iArr[i10], (List) unsafe.getObject(obj, j8), c6768x2, false);
                    i10 += 3;
                    i9 = 1048575;
                case 20:
                    AbstractC6616L2.m11859w(iArr[i10], (List) unsafe.getObject(obj, j8), c6768x2, false);
                    i10 += 3;
                    i9 = 1048575;
                case 21:
                    AbstractC6616L2.m11840d(iArr[i10], (List) unsafe.getObject(obj, j8), c6768x2, false);
                    i10 += 3;
                    i9 = 1048575;
                case 22:
                    AbstractC6616L2.m11858v(iArr[i10], (List) unsafe.getObject(obj, j8), c6768x2, false);
                    i10 += 3;
                    i9 = 1048575;
                case 23:
                    AbstractC6616L2.m11856t(iArr[i10], (List) unsafe.getObject(obj, j8), c6768x2, false);
                    i10 += 3;
                    i9 = 1048575;
                case 24:
                    AbstractC6616L2.m11855s(iArr[i10], (List) unsafe.getObject(obj, j8), c6768x2, false);
                    i10 += 3;
                    i9 = 1048575;
                case 25:
                    AbstractC6616L2.m11852p(iArr[i10], (List) unsafe.getObject(obj, j8), c6768x2, false);
                    i10 += 3;
                    i9 = 1048575;
                case 26:
                    int i20 = iArr[i10];
                    List list = (List) unsafe.getObject(obj, j8);
                    Class cls = AbstractC6616L2.f26852a;
                    if (list != null && !list.isEmpty()) {
                        c6768x2.getClass();
                        boolean z8 = list instanceof InterfaceC6744r2;
                        C6684c2 c6684c26 = (C6684c2) c6768x2.f27196m;
                        if (z8) {
                            InterfaceC6744r2 interfaceC6744r2 = (InterfaceC6744r2) list;
                            for (int i21 = 0; i21 < list.size(); i21++) {
                                Object mo11875g = interfaceC6744r2.mo11875g(i21);
                                if (mo11875g instanceof String) {
                                    c6684c26.m11924M(i20, (String) mo11875g);
                                } else {
                                    c6684c26.m11919H(i20, (C6680b2) mo11875g);
                                }
                            }
                        } else {
                            for (int i22 = 0; i22 < list.size(); i22++) {
                                c6684c26.m11924M(i20, (String) list.get(i22));
                            }
                        }
                    }
                    i10 += 3;
                    i9 = 1048575;
                    break;
                case 27:
                    int i23 = iArr[i10];
                    List list2 = (List) unsafe.getObject(obj, j8);
                    InterfaceC6612K2 m11766p = c6580c2.m11766p(i10);
                    Class cls2 = AbstractC6616L2.f26852a;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i24 = 0; i24 < list2.size(); i24++) {
                            c6768x2.m12068c(i23, list2.get(i24), m11766p);
                        }
                    }
                    i10 += 3;
                    i9 = 1048575;
                    break;
                case 28:
                    int i25 = iArr[i10];
                    List list3 = (List) unsafe.getObject(obj, j8);
                    Class cls3 = AbstractC6616L2.f26852a;
                    if (list3 != null && !list3.isEmpty()) {
                        c6768x2.getClass();
                        for (int i26 = 0; i26 < list3.size(); i26++) {
                            ((C6684c2) c6768x2.f27196m).m11919H(i25, (C6680b2) list3.get(i26));
                        }
                    }
                    i10 += 3;
                    i9 = 1048575;
                    break;
                case 29:
                    AbstractC6616L2.m11839c(iArr[i10], (List) unsafe.getObject(obj, j8), c6768x2, false);
                    i10 += 3;
                    i9 = 1048575;
                case 30:
                    AbstractC6616L2.m11854r(iArr[i10], (List) unsafe.getObject(obj, j8), c6768x2, false);
                    i10 += 3;
                    i9 = 1048575;
                case 31:
                    AbstractC6616L2.m11860x(iArr[i10], (List) unsafe.getObject(obj, j8), c6768x2, false);
                    i10 += 3;
                    i9 = 1048575;
                case 32:
                    AbstractC6616L2.m11861y(iArr[i10], (List) unsafe.getObject(obj, j8), c6768x2, false);
                    i10 += 3;
                    i9 = 1048575;
                case 33:
                    AbstractC6616L2.m11837a(iArr[i10], (List) unsafe.getObject(obj, j8), c6768x2, false);
                    i10 += 3;
                    i9 = 1048575;
                case 34:
                    AbstractC6616L2.m11838b(iArr[i10], (List) unsafe.getObject(obj, j8), c6768x2, false);
                    i10 += 3;
                    i9 = 1048575;
                case 35:
                    AbstractC6616L2.m11853q(iArr[i10], (List) unsafe.getObject(obj, j8), c6768x2, true);
                    i10 += 3;
                    i9 = 1048575;
                case 36:
                    AbstractC6616L2.m11857u(iArr[i10], (List) unsafe.getObject(obj, j8), c6768x2, true);
                    i10 += 3;
                    i9 = 1048575;
                case 37:
                    AbstractC6616L2.m11859w(iArr[i10], (List) unsafe.getObject(obj, j8), c6768x2, true);
                    i10 += 3;
                    i9 = 1048575;
                case 38:
                    AbstractC6616L2.m11840d(iArr[i10], (List) unsafe.getObject(obj, j8), c6768x2, true);
                    i10 += 3;
                    i9 = 1048575;
                case 39:
                    AbstractC6616L2.m11858v(iArr[i10], (List) unsafe.getObject(obj, j8), c6768x2, true);
                    i10 += 3;
                    i9 = 1048575;
                case 40:
                    AbstractC6616L2.m11856t(iArr[i10], (List) unsafe.getObject(obj, j8), c6768x2, true);
                    i10 += 3;
                    i9 = 1048575;
                case 41:
                    AbstractC6616L2.m11855s(iArr[i10], (List) unsafe.getObject(obj, j8), c6768x2, true);
                    i10 += 3;
                    i9 = 1048575;
                case 42:
                    AbstractC6616L2.m11852p(iArr[i10], (List) unsafe.getObject(obj, j8), c6768x2, true);
                    i10 += 3;
                    i9 = 1048575;
                case 43:
                    AbstractC6616L2.m11839c(iArr[i10], (List) unsafe.getObject(obj, j8), c6768x2, true);
                    i10 += 3;
                    i9 = 1048575;
                case 44:
                    AbstractC6616L2.m11854r(iArr[i10], (List) unsafe.getObject(obj, j8), c6768x2, true);
                    i10 += 3;
                    i9 = 1048575;
                case 45:
                    AbstractC6616L2.m11860x(iArr[i10], (List) unsafe.getObject(obj, j8), c6768x2, true);
                    i10 += 3;
                    i9 = 1048575;
                case 46:
                    AbstractC6616L2.m11861y(iArr[i10], (List) unsafe.getObject(obj, j8), c6768x2, true);
                    i10 += 3;
                    i9 = 1048575;
                case 47:
                    AbstractC6616L2.m11837a(iArr[i10], (List) unsafe.getObject(obj, j8), c6768x2, true);
                    i10 += 3;
                    i9 = 1048575;
                case AbstractC12295c.f51961f /* 48 */:
                    AbstractC6616L2.m11838b(iArr[i10], (List) unsafe.getObject(obj, j8), c6768x2, true);
                    i10 += 3;
                    i9 = 1048575;
                case 49:
                    int i27 = iArr[i10];
                    List list4 = (List) unsafe.getObject(obj, j8);
                    InterfaceC6612K2 m11766p2 = c6580c2.m11766p(i10);
                    Class cls4 = AbstractC6616L2.f26852a;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i28 = 0; i28 < list4.size(); i28++) {
                            c6768x2.m12067b(i27, list4.get(i28), m11766p2);
                        }
                    }
                    i10 += 3;
                    i9 = 1048575;
                    break;
                case 50:
                    if (unsafe.getObject(obj, j8) != null) {
                        int i29 = i10 / 3;
                        throw AbstractC10980c.m17931m(c6580c2.f26750b[i29 + i29]);
                    }
                    i10 += 3;
                    i9 = 1048575;
                case 51:
                    if (c6580c2.m11764j(i13, obj, i10)) {
                        ((C6684c2) c6768x2.f27196m).m11922K(i13, Double.doubleToRawLongBits(((Double) AbstractC6659W2.m11893g(j8, obj)).doubleValue()));
                    }
                    i10 += 3;
                    i9 = 1048575;
                case 52:
                    if (c6580c2.m11764j(i13, obj, i10)) {
                        ((C6684c2) c6768x2.f27196m).m11920I(i13, Float.floatToRawIntBits(((Float) AbstractC6659W2.m11893g(j8, obj)).floatValue()));
                    }
                    i10 += 3;
                    i9 = 1048575;
                case 53:
                    if (c6580c2.m11764j(i13, obj, i10)) {
                        ((C6684c2) c6768x2.f27196m).m11927P(i13, m11754o(j8, obj));
                    }
                    i10 += 3;
                    i9 = 1048575;
                case 54:
                    if (c6580c2.m11764j(i13, obj, i10)) {
                        ((C6684c2) c6768x2.f27196m).m11927P(i13, m11754o(j8, obj));
                    }
                    i10 += 3;
                    i9 = 1048575;
                case 55:
                    if (c6580c2.m11764j(i13, obj, i10)) {
                        int m11752l = m11752l(j8, obj);
                        C6684c2 c6684c27 = (C6684c2) c6768x2.f27196m;
                        c6684c27.m11926O(i13 << 3);
                        if (m11752l >= 0) {
                            c6684c27.m11926O(m11752l);
                        } else {
                            c6684c27.m11928Q(m11752l);
                        }
                    }
                    i10 += 3;
                    i9 = 1048575;
                case 56:
                    if (c6580c2.m11764j(i13, obj, i10)) {
                        ((C6684c2) c6768x2.f27196m).m11922K(i13, m11754o(j8, obj));
                    }
                    i10 += 3;
                    i9 = 1048575;
                case 57:
                    if (c6580c2.m11764j(i13, obj, i10)) {
                        ((C6684c2) c6768x2.f27196m).m11920I(i13, m11752l(j8, obj));
                    }
                    i10 += 3;
                    i9 = 1048575;
                case 58:
                    if (c6580c2.m11764j(i13, obj, i10)) {
                        boolean booleanValue = ((Boolean) AbstractC6659W2.m11893g(j8, obj)).booleanValue();
                        C6684c2 c6684c28 = (C6684c2) c6768x2.f27196m;
                        c6684c28.m11926O(i13 << 3);
                        c6684c28.m11917F(booleanValue ? (byte) 1 : (byte) 0);
                    }
                    i10 += 3;
                    i9 = 1048575;
                case 59:
                    if (c6580c2.m11764j(i13, obj, i10)) {
                        Object object2 = unsafe.getObject(obj, j8);
                        if (object2 instanceof String) {
                            ((C6684c2) c6768x2.f27196m).m11924M(i13, (String) object2);
                        } else {
                            ((C6684c2) c6768x2.f27196m).m11919H(i13, (C6680b2) object2);
                        }
                    }
                    i10 += 3;
                    i9 = 1048575;
                case 60:
                    if (c6580c2.m11764j(i13, obj, i10)) {
                        c6768x2.m12068c(i13, unsafe.getObject(obj, j8), c6580c2.m11766p(i10));
                    }
                    i10 += 3;
                    i9 = 1048575;
                case 61:
                    if (c6580c2.m11764j(i13, obj, i10)) {
                        ((C6684c2) c6768x2.f27196m).m11919H(i13, (C6680b2) unsafe.getObject(obj, j8));
                    }
                    i10 += 3;
                    i9 = 1048575;
                case 62:
                    if (c6580c2.m11764j(i13, obj, i10)) {
                        int m11752l2 = m11752l(j8, obj);
                        C6684c2 c6684c29 = (C6684c2) c6768x2.f27196m;
                        c6684c29.m11926O(i13 << 3);
                        c6684c29.m11926O(m11752l2);
                    }
                    i10 += 3;
                    i9 = 1048575;
                case 63:
                    if (c6580c2.m11764j(i13, obj, i10)) {
                        int m11752l3 = m11752l(j8, obj);
                        C6684c2 c6684c210 = (C6684c2) c6768x2.f27196m;
                        c6684c210.m11926O(i13 << 3);
                        if (m11752l3 >= 0) {
                            c6684c210.m11926O(m11752l3);
                        } else {
                            c6684c210.m11928Q(m11752l3);
                        }
                    }
                    i10 += 3;
                    i9 = 1048575;
                case 64:
                    if (c6580c2.m11764j(i13, obj, i10)) {
                        ((C6684c2) c6768x2.f27196m).m11920I(i13, m11752l(j8, obj));
                    }
                    i10 += 3;
                    i9 = 1048575;
                case 65:
                    if (c6580c2.m11764j(i13, obj, i10)) {
                        ((C6684c2) c6768x2.f27196m).m11922K(i13, m11754o(j8, obj));
                    }
                    i10 += 3;
                    i9 = 1048575;
                case 66:
                    if (c6580c2.m11764j(i13, obj, i10)) {
                        int m11752l4 = m11752l(j8, obj);
                        C6684c2 c6684c211 = (C6684c2) c6768x2.f27196m;
                        c6684c211.m11926O(i13 << 3);
                        c6684c211.m11926O((m11752l4 >> 31) ^ (m11752l4 + m11752l4));
                    }
                    i10 += 3;
                    i9 = 1048575;
                case 67:
                    if (c6580c2.m11764j(i13, obj, i10)) {
                        long m11754o = m11754o(j8, obj);
                        ((C6684c2) c6768x2.f27196m).m11927P(i13, (m11754o + m11754o) ^ (m11754o >> 63));
                    }
                    i10 += 3;
                    i9 = 1048575;
                case 68:
                    if (c6580c2.m11764j(i13, obj, i10)) {
                        c6768x2.m12067b(i13, unsafe.getObject(obj, j8), c6580c2.m11766p(i10));
                    }
                    i10 += 3;
                    i9 = 1048575;
                default:
                    i10 += 3;
                    i9 = 1048575;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0079, code lost:
    
        continue;
     */
    @Override // com.google.android.gms.internal.cast.InterfaceC6612K2
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo11759d(Object obj) {
        if (!m11750i(obj)) {
            return;
        }
        if (obj instanceof AbstractC6708i2) {
            AbstractC6708i2 abstractC6708i2 = (AbstractC6708i2) obj;
            abstractC6708i2.m12007f();
            abstractC6708i2.zza = 0;
            abstractC6708i2.m12006d();
        }
        int i8 = 0;
        while (true) {
            int[] iArr = this.f26749a;
            if (i8 >= iArr.length) {
                this.f26755g.getClass();
                C6624N2 c6624n2 = ((AbstractC6708i2) obj).zzc;
                if (c6624n2.f26866d) {
                    c6624n2.f26866d = false;
                    return;
                }
                return;
            }
            int m11765n = m11765n(i8);
            int i9 = 1048575 & m11765n;
            int m11753m = m11753m(m11765n);
            long j8 = i9;
            if (m11753m != 9) {
                if (m11753m != 60 && m11753m != 68) {
                    switch (m11753m) {
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                        case 41:
                        case 42:
                        case 43:
                        case 44:
                        case 45:
                        case 46:
                        case 47:
                        case AbstractC12295c.f51961f /* 48 */:
                        case 49:
                            this.f26754f.mo12039a(j8, obj);
                            break;
                        case 50:
                            if (f26748i.getObject(obj, j8) != null) {
                                throw new ClassCastException();
                            }
                            break;
                    }
                } else if (m11764j(iArr[i8], obj, i8)) {
                    m11766p(i8).mo11759d(f26748i.getObject(obj, j8));
                }
                i8 += 3;
            }
            if (m11771v(i8, obj)) {
                m11766p(i8).mo11759d(f26748i.getObject(obj, j8));
            }
            i8 += 3;
        }
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC6612K2
    /* renamed from: e */
    public final boolean mo11760e(Object obj) {
        int i8;
        int i9;
        int i10;
        int i11 = 1048575;
        int i12 = 0;
        int i13 = 0;
        while (i13 < this.f26753e) {
            int i14 = this.f26752d[i13];
            int[] iArr = this.f26749a;
            int i15 = iArr[i14];
            int m11765n = m11765n(i14);
            int i16 = iArr[i14 + 2];
            int i17 = i16 & 1048575;
            int i18 = 1 << (i16 >>> 20);
            if (i17 != i11) {
                if (i17 != 1048575) {
                    i12 = f26748i.getInt(obj, i17);
                }
                i9 = i14;
                i10 = i12;
                i8 = i17;
            } else {
                int i19 = i12;
                i8 = i11;
                i9 = i14;
                i10 = i19;
            }
            if ((268435456 & m11765n) == 0 || m11772w(obj, i9, i8, i10, i18)) {
                int m11753m = m11753m(m11765n);
                if (m11753m == 9 || m11753m == 17) {
                    if (m11772w(obj, i9, i8, i10, i18) && !m11766p(i9).mo11760e(AbstractC6659W2.m11893g(m11765n & 1048575, obj))) {
                    }
                    i13++;
                    i11 = i8;
                    i12 = i10;
                } else {
                    if (m11753m != 27) {
                        if (m11753m == 60 || m11753m == 68) {
                            if (m11764j(i15, obj, i9) && !m11766p(i9).mo11760e(AbstractC6659W2.m11893g(m11765n & 1048575, obj))) {
                            }
                        } else if (m11753m != 49) {
                            if (m11753m == 50) {
                                AbstractC6659W2.m11893g(m11765n & 1048575, obj).getClass();
                                throw new ClassCastException();
                            }
                        }
                        i13++;
                        i11 = i8;
                        i12 = i10;
                    }
                    List list = (List) AbstractC6659W2.m11893g(m11765n & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        InterfaceC6612K2 m11766p = m11766p(i9);
                        for (int i20 = 0; i20 < list.size(); i20++) {
                            if (m11766p.mo11760e(list.get(i20))) {
                            }
                        }
                    }
                    i13++;
                    i11 = i8;
                    i12 = i10;
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.android.gms.internal.cast.InterfaceC6612K2
    /* renamed from: f */
    public final void mo11761f(Object obj, Object obj2) {
        Object obj3;
        if (!m11750i(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
        obj2.getClass();
        int i8 = 0;
        while (true) {
            int[] iArr = this.f26749a;
            if (i8 >= iArr.length) {
                AbstractC6616L2.m11851o(this.f26755g, obj, obj2);
                return;
            }
            int m11765n = m11765n(i8);
            int i9 = m11765n & 1048575;
            int m11753m = m11753m(m11765n);
            int i10 = iArr[i8];
            long j8 = i9;
            switch (m11753m) {
                case 0:
                    if (m11771v(i8, obj2)) {
                        AbstractC6655V2 abstractC6655V2 = AbstractC6659W2.f26917c;
                        obj3 = obj;
                        abstractC6655V2.mo11882e(obj3, j8, abstractC6655V2.mo11878a(j8, obj2));
                        m11769t(i8, obj3);
                        i8 += 3;
                        obj = obj3;
                    }
                    obj3 = obj;
                    i8 += 3;
                    obj = obj3;
                case 1:
                    if (m11771v(i8, obj2)) {
                        AbstractC6655V2 abstractC6655V22 = AbstractC6659W2.f26917c;
                        abstractC6655V22.mo11883f(obj, j8, abstractC6655V22.mo11879b(j8, obj2));
                        m11769t(i8, obj);
                    }
                    obj3 = obj;
                    i8 += 3;
                    obj = obj3;
                case 2:
                    if (m11771v(i8, obj2)) {
                        AbstractC6659W2.m11896j(obj, j8, AbstractC6659W2.m11891e(j8, obj2));
                        m11769t(i8, obj);
                    }
                    obj3 = obj;
                    i8 += 3;
                    obj = obj3;
                case 3:
                    if (m11771v(i8, obj2)) {
                        AbstractC6659W2.m11896j(obj, j8, AbstractC6659W2.m11891e(j8, obj2));
                        m11769t(i8, obj);
                    }
                    obj3 = obj;
                    i8 += 3;
                    obj = obj3;
                case 4:
                    if (m11771v(i8, obj2)) {
                        AbstractC6659W2.m11895i(j8, obj, AbstractC6659W2.m11890d(j8, obj2));
                        m11769t(i8, obj);
                    }
                    obj3 = obj;
                    i8 += 3;
                    obj = obj3;
                case 5:
                    if (m11771v(i8, obj2)) {
                        AbstractC6659W2.m11896j(obj, j8, AbstractC6659W2.m11891e(j8, obj2));
                        m11769t(i8, obj);
                    }
                    obj3 = obj;
                    i8 += 3;
                    obj = obj3;
                case 6:
                    if (m11771v(i8, obj2)) {
                        AbstractC6659W2.m11895i(j8, obj, AbstractC6659W2.m11890d(j8, obj2));
                        m11769t(i8, obj);
                    }
                    obj3 = obj;
                    i8 += 3;
                    obj = obj3;
                case 7:
                    if (m11771v(i8, obj2)) {
                        AbstractC6655V2 abstractC6655V23 = AbstractC6659W2.f26917c;
                        abstractC6655V23.mo11880c(obj, j8, abstractC6655V23.mo11884g(j8, obj2));
                        m11769t(i8, obj);
                    }
                    obj3 = obj;
                    i8 += 3;
                    obj = obj3;
                case 8:
                    if (m11771v(i8, obj2)) {
                        AbstractC6659W2.m11897k(j8, obj, AbstractC6659W2.m11893g(j8, obj2));
                        m11769t(i8, obj);
                    }
                    obj3 = obj;
                    i8 += 3;
                    obj = obj3;
                case 9:
                    m11767r(obj, i8, obj2);
                    obj3 = obj;
                    i8 += 3;
                    obj = obj3;
                case 10:
                    if (m11771v(i8, obj2)) {
                        AbstractC6659W2.m11897k(j8, obj, AbstractC6659W2.m11893g(j8, obj2));
                        m11769t(i8, obj);
                    }
                    obj3 = obj;
                    i8 += 3;
                    obj = obj3;
                case 11:
                    if (m11771v(i8, obj2)) {
                        AbstractC6659W2.m11895i(j8, obj, AbstractC6659W2.m11890d(j8, obj2));
                        m11769t(i8, obj);
                    }
                    obj3 = obj;
                    i8 += 3;
                    obj = obj3;
                case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                    if (m11771v(i8, obj2)) {
                        AbstractC6659W2.m11895i(j8, obj, AbstractC6659W2.m11890d(j8, obj2));
                        m11769t(i8, obj);
                    }
                    obj3 = obj;
                    i8 += 3;
                    obj = obj3;
                case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                    if (m11771v(i8, obj2)) {
                        AbstractC6659W2.m11895i(j8, obj, AbstractC6659W2.m11890d(j8, obj2));
                        m11769t(i8, obj);
                    }
                    obj3 = obj;
                    i8 += 3;
                    obj = obj3;
                case UrlRequest.Status.READING_RESPONSE /* 14 */:
                    if (m11771v(i8, obj2)) {
                        AbstractC6659W2.m11896j(obj, j8, AbstractC6659W2.m11891e(j8, obj2));
                        m11769t(i8, obj);
                    }
                    obj3 = obj;
                    i8 += 3;
                    obj = obj3;
                case AbstractC12295c.f51960e /* 15 */:
                    if (m11771v(i8, obj2)) {
                        AbstractC6659W2.m11895i(j8, obj, AbstractC6659W2.m11890d(j8, obj2));
                        m11769t(i8, obj);
                    }
                    obj3 = obj;
                    i8 += 3;
                    obj = obj3;
                case 16:
                    if (m11771v(i8, obj2)) {
                        AbstractC6659W2.m11896j(obj, j8, AbstractC6659W2.m11891e(j8, obj2));
                        m11769t(i8, obj);
                    }
                    obj3 = obj;
                    i8 += 3;
                    obj = obj3;
                case 17:
                    m11767r(obj, i8, obj2);
                    obj3 = obj;
                    i8 += 3;
                    obj = obj3;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case AbstractC12295c.f51961f /* 48 */:
                case 49:
                    this.f26754f.mo12040b(j8, obj, obj2);
                    obj3 = obj;
                    i8 += 3;
                    obj = obj3;
                case 50:
                    Class cls = AbstractC6616L2.f26852a;
                    Object m11893g = AbstractC6659W2.m11893g(j8, obj);
                    Object m11893g2 = AbstractC6659W2.m11893g(j8, obj2);
                    if (m11893g != null) {
                        throw new ClassCastException();
                    }
                    throw AbstractC10980c.m17931m(m11893g2);
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (m11764j(i10, obj2, i8)) {
                        AbstractC6659W2.m11897k(j8, obj, AbstractC6659W2.m11893g(j8, obj2));
                        AbstractC6659W2.m11895i(iArr[i8 + 2] & 1048575, obj, i10);
                    }
                    obj3 = obj;
                    i8 += 3;
                    obj = obj3;
                case 60:
                    m11768s(obj, i8, obj2);
                    obj3 = obj;
                    i8 += 3;
                    obj = obj3;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (m11764j(i10, obj2, i8)) {
                        AbstractC6659W2.m11897k(j8, obj, AbstractC6659W2.m11893g(j8, obj2));
                        AbstractC6659W2.m11895i(iArr[i8 + 2] & 1048575, obj, i10);
                    }
                    obj3 = obj;
                    i8 += 3;
                    obj = obj3;
                case 68:
                    m11768s(obj, i8, obj2);
                    obj3 = obj;
                    i8 += 3;
                    obj = obj3;
                default:
                    obj3 = obj;
                    i8 += 3;
                    obj = obj3;
            }
        }
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC6612K2
    /* renamed from: g */
    public final int mo11762g(AbstractC6708i2 abstractC6708i2) {
        int i8;
        int i9;
        int mo11902a;
        int m11915T;
        int m11844h;
        int m11915T2;
        int size;
        int m11850n;
        int m11915T3;
        int m11915T4;
        int m11915T5;
        int m11915T6;
        int m11915T7;
        int i10;
        int i11;
        C6580C2 c6580c2 = this;
        AbstractC6708i2 abstractC6708i22 = abstractC6708i2;
        Unsafe unsafe = f26748i;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 1048575;
        int i15 = 0;
        int i16 = 0;
        while (true) {
            int[] iArr = c6580c2.f26749a;
            if (i13 >= iArr.length) {
                c6580c2.f26755g.getClass();
                C6624N2 c6624n2 = abstractC6708i22.zzc;
                int i17 = c6624n2.f26865c;
                if (i17 == -1) {
                    c6624n2.f26865c = 0;
                    i8 = 0;
                } else {
                    i8 = i17;
                }
                return i8 + i16;
            }
            int m11765n = c6580c2.m11765n(i13);
            int m11753m = m11753m(m11765n);
            int i18 = iArr[i13];
            int i19 = iArr[i13 + 2];
            int i20 = i19 & i12;
            if (m11753m <= 17) {
                if (i20 != i14) {
                    i15 = i20 == i12 ? 0 : unsafe.getInt(abstractC6708i22, i20);
                    i14 = i20;
                }
                i9 = 1 << (i19 >>> 20);
            } else {
                i9 = 0;
            }
            int i21 = m11765n & i12;
            if (m11753m >= EnumC6696f2.f27026n.f27030m) {
                EnumC6696f2.f27027o.getClass();
            }
            long j8 = i21;
            switch (m11753m) {
                case 0:
                    if (c6580c2.m11772w(abstractC6708i22, i13, i14, i15, i9)) {
                        i16 = AbstractC4069E1.m7228n(i18 << 3, 8, i16);
                    }
                    i13 += 3;
                    i12 = 1048575;
                case 1:
                    if (c6580c2.m11772w(abstractC6708i22, i13, i14, i15, i9)) {
                        i16 = AbstractC4069E1.m7228n(i18 << 3, 4, i16);
                    }
                    c6580c2 = this;
                    abstractC6708i22 = abstractC6708i2;
                    i13 += 3;
                    i12 = 1048575;
                case 2:
                    if (c6580c2.m11772w(abstractC6708i22, i13, i14, i15, i9)) {
                        i16 = AbstractC4069E1.m7228n(i18 << 3, C6684c2.m11916U(unsafe.getLong(abstractC6708i22, j8)), i16);
                    }
                    c6580c2 = this;
                    i13 += 3;
                    i12 = 1048575;
                case 3:
                    if (c6580c2.m11772w(abstractC6708i22, i13, i14, i15, i9)) {
                        i16 = AbstractC4069E1.m7228n(i18 << 3, C6684c2.m11916U(unsafe.getLong(abstractC6708i22, j8)), i16);
                    }
                    c6580c2 = this;
                    i13 += 3;
                    i12 = 1048575;
                case 4:
                    if (c6580c2.m11772w(abstractC6708i22, i13, i14, i15, i9)) {
                        i16 = AbstractC4069E1.m7228n(i18 << 3, C6684c2.m11913R(unsafe.getInt(abstractC6708i22, j8)), i16);
                    }
                    c6580c2 = this;
                    i13 += 3;
                    i12 = 1048575;
                case 5:
                    if (c6580c2.m11772w(abstractC6708i22, i13, i14, i15, i9)) {
                        i16 = AbstractC4069E1.m7228n(i18 << 3, 8, i16);
                    }
                    c6580c2 = this;
                    abstractC6708i22 = abstractC6708i2;
                    i13 += 3;
                    i12 = 1048575;
                case 6:
                    if (c6580c2.m11772w(abstractC6708i22, i13, i14, i15, i9)) {
                        i16 = AbstractC4069E1.m7228n(i18 << 3, 4, i16);
                    }
                    c6580c2 = this;
                    abstractC6708i22 = abstractC6708i2;
                    i13 += 3;
                    i12 = 1048575;
                case 7:
                    if (c6580c2.m11772w(abstractC6708i22, i13, i14, i15, i9)) {
                        i16 = AbstractC4069E1.m7228n(i18 << 3, 1, i16);
                    }
                    c6580c2 = this;
                    abstractC6708i22 = abstractC6708i2;
                    i13 += 3;
                    i12 = 1048575;
                case 8:
                    if (c6580c2.m11772w(abstractC6708i22, i13, i14, i15, i9)) {
                        int i22 = i18 << 3;
                        Object object = unsafe.getObject(abstractC6708i22, j8);
                        if (object instanceof C6680b2) {
                            Logger logger = C6684c2.f26970f;
                            int mo11911h = ((C6680b2) object).mo11911h();
                            i16 = AbstractC4069E1.m7228n(i22, C6684c2.m11915T(mo11911h) + mo11911h, i16);
                        } else {
                            i16 = AbstractC4069E1.m7228n(i22, C6684c2.m11914S((String) object), i16);
                        }
                    }
                    c6580c2 = this;
                    i13 += 3;
                    i12 = 1048575;
                case 9:
                    if (c6580c2.m11772w(abstractC6708i22, i13, i14, i15, i9)) {
                        Object object2 = unsafe.getObject(abstractC6708i22, j8);
                        InterfaceC6612K2 m11766p = c6580c2.m11766p(i13);
                        Class cls = AbstractC6616L2.f26852a;
                        Logger logger2 = C6684c2.f26970f;
                        int mo11902a2 = ((AbstractC6662X1) object2).mo11902a(m11766p);
                        i16 = AbstractC4069E1.m7228n(i18 << 3, C6684c2.m11915T(mo11902a2) + mo11902a2, i16);
                    }
                    i13 += 3;
                    i12 = 1048575;
                case 10:
                    if (c6580c2.m11772w(abstractC6708i22, i13, i14, i15, i9)) {
                        C6680b2 c6680b2 = (C6680b2) unsafe.getObject(abstractC6708i22, j8);
                        Logger logger3 = C6684c2.f26970f;
                        int mo11911h2 = c6680b2.mo11911h();
                        i16 = AbstractC4069E1.m7228n(i18 << 3, C6684c2.m11915T(mo11911h2) + mo11911h2, i16);
                    }
                    c6580c2 = this;
                    i13 += 3;
                    i12 = 1048575;
                case 11:
                    if (c6580c2.m11772w(abstractC6708i22, i13, i14, i15, i9)) {
                        i16 = AbstractC4069E1.m7228n(i18 << 3, C6684c2.m11915T(unsafe.getInt(abstractC6708i22, j8)), i16);
                    }
                    c6580c2 = this;
                    i13 += 3;
                    i12 = 1048575;
                case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                    if (c6580c2.m11772w(abstractC6708i22, i13, i14, i15, i9)) {
                        i16 = AbstractC4069E1.m7228n(i18 << 3, C6684c2.m11913R(unsafe.getInt(abstractC6708i22, j8)), i16);
                    }
                    c6580c2 = this;
                    i13 += 3;
                    i12 = 1048575;
                case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                    if (c6580c2.m11772w(abstractC6708i22, i13, i14, i15, i9)) {
                        i16 = AbstractC4069E1.m7228n(i18 << 3, 4, i16);
                    }
                    c6580c2 = this;
                    abstractC6708i22 = abstractC6708i2;
                    i13 += 3;
                    i12 = 1048575;
                case UrlRequest.Status.READING_RESPONSE /* 14 */:
                    if (c6580c2.m11772w(abstractC6708i22, i13, i14, i15, i9)) {
                        i16 = AbstractC4069E1.m7228n(i18 << 3, 8, i16);
                    }
                    c6580c2 = this;
                    abstractC6708i22 = abstractC6708i2;
                    i13 += 3;
                    i12 = 1048575;
                case AbstractC12295c.f51960e /* 15 */:
                    if (c6580c2.m11772w(abstractC6708i22, i13, i14, i15, i9)) {
                        int i23 = unsafe.getInt(abstractC6708i22, j8);
                        i16 = AbstractC4069E1.m7228n((i23 >> 31) ^ (i23 + i23), C6684c2.m11915T(i18 << 3), i16);
                    }
                    c6580c2 = this;
                    i13 += 3;
                    i12 = 1048575;
                case 16:
                    if (c6580c2.m11772w(abstractC6708i22, i13, i14, i15, i9)) {
                        long j9 = unsafe.getLong(abstractC6708i22, j8);
                        i16 += C6684c2.m11916U((j9 >> 63) ^ (j9 + j9)) + C6684c2.m11915T(i18 << 3);
                    }
                    c6580c2 = this;
                    i13 += 3;
                    i12 = 1048575;
                case 17:
                    if (c6580c2.m11772w(abstractC6708i22, i13, i14, i15, i9)) {
                        AbstractC6662X1 abstractC6662X1 = (AbstractC6662X1) unsafe.getObject(abstractC6708i22, j8);
                        InterfaceC6612K2 m11766p2 = c6580c2.m11766p(i13);
                        Logger logger4 = C6684c2.f26970f;
                        mo11902a = abstractC6662X1.mo11902a(m11766p2);
                        m11915T = C6684c2.m11915T(i18 << 3);
                        i10 = m11915T + m11915T;
                        i16 += i10 + mo11902a;
                        i13 += 3;
                        i12 = 1048575;
                    } else {
                        i13 += 3;
                        i12 = 1048575;
                    }
                case 18:
                    m11844h = AbstractC6616L2.m11844h(i18, (List) unsafe.getObject(abstractC6708i22, j8));
                    i16 += m11844h;
                    i13 += 3;
                    i12 = 1048575;
                case 19:
                    m11844h = AbstractC6616L2.m11843g(i18, (List) unsafe.getObject(abstractC6708i22, j8));
                    i16 += m11844h;
                    i13 += 3;
                    i12 = 1048575;
                case 20:
                    List list = (List) unsafe.getObject(abstractC6708i22, j8);
                    Class cls2 = AbstractC6616L2.f26852a;
                    if (list.size() != 0) {
                        m11915T2 = (C6684c2.m11915T(i18 << 3) * list.size()) + AbstractC6616L2.m11846j(list);
                        i16 += m11915T2;
                        i13 += 3;
                        i12 = 1048575;
                    }
                    m11915T2 = 0;
                    i16 += m11915T2;
                    i13 += 3;
                    i12 = 1048575;
                case 21:
                    List list2 = (List) unsafe.getObject(abstractC6708i22, j8);
                    Class cls3 = AbstractC6616L2.f26852a;
                    size = list2.size();
                    if (size != 0) {
                        m11850n = AbstractC6616L2.m11850n(list2);
                        m11915T3 = C6684c2.m11915T(i18 << 3);
                        m11915T4 = (m11915T3 * size) + m11850n;
                        i16 += m11915T4;
                        i13 += 3;
                        i12 = 1048575;
                    }
                    m11915T4 = 0;
                    i16 += m11915T4;
                    i13 += 3;
                    i12 = 1048575;
                case 22:
                    List list3 = (List) unsafe.getObject(abstractC6708i22, j8);
                    Class cls4 = AbstractC6616L2.f26852a;
                    size = list3.size();
                    if (size != 0) {
                        m11850n = AbstractC6616L2.m11845i(list3);
                        m11915T3 = C6684c2.m11915T(i18 << 3);
                        m11915T4 = (m11915T3 * size) + m11850n;
                        i16 += m11915T4;
                        i13 += 3;
                        i12 = 1048575;
                    }
                    m11915T4 = 0;
                    i16 += m11915T4;
                    i13 += 3;
                    i12 = 1048575;
                case 23:
                    m11844h = AbstractC6616L2.m11844h(i18, (List) unsafe.getObject(abstractC6708i22, j8));
                    i16 += m11844h;
                    i13 += 3;
                    i12 = 1048575;
                case 24:
                    m11844h = AbstractC6616L2.m11843g(i18, (List) unsafe.getObject(abstractC6708i22, j8));
                    i16 += m11844h;
                    i13 += 3;
                    i12 = 1048575;
                case 25:
                    List list4 = (List) unsafe.getObject(abstractC6708i22, j8);
                    Class cls5 = AbstractC6616L2.f26852a;
                    int size2 = list4.size();
                    if (size2 != 0) {
                        m11915T2 = (C6684c2.m11915T(i18 << 3) + 1) * size2;
                        i16 += m11915T2;
                        i13 += 3;
                        i12 = 1048575;
                    }
                    m11915T2 = 0;
                    i16 += m11915T2;
                    i13 += 3;
                    i12 = 1048575;
                case 26:
                    List list5 = (List) unsafe.getObject(abstractC6708i22, j8);
                    Class cls6 = AbstractC6616L2.f26852a;
                    int size3 = list5.size();
                    if (size3 != 0) {
                        boolean z8 = list5 instanceof InterfaceC6744r2;
                        m11915T4 = C6684c2.m11915T(i18 << 3) * size3;
                        if (z8) {
                            InterfaceC6744r2 interfaceC6744r2 = (InterfaceC6744r2) list5;
                            for (int i24 = 0; i24 < size3; i24++) {
                                Object mo11875g = interfaceC6744r2.mo11875g(i24);
                                if (mo11875g instanceof C6680b2) {
                                    int mo11911h3 = ((C6680b2) mo11875g).mo11911h();
                                    m11915T4 = AbstractC4069E1.m7228n(mo11911h3, mo11911h3, m11915T4);
                                } else {
                                    m11915T4 = C6684c2.m11914S((String) mo11875g) + m11915T4;
                                }
                            }
                        } else {
                            for (int i25 = 0; i25 < size3; i25++) {
                                Object obj = list5.get(i25);
                                if (obj instanceof C6680b2) {
                                    int mo11911h4 = ((C6680b2) obj).mo11911h();
                                    m11915T4 = AbstractC4069E1.m7228n(mo11911h4, mo11911h4, m11915T4);
                                } else {
                                    m11915T4 = C6684c2.m11914S((String) obj) + m11915T4;
                                }
                            }
                        }
                        i16 += m11915T4;
                        i13 += 3;
                        i12 = 1048575;
                    }
                    m11915T4 = 0;
                    i16 += m11915T4;
                    i13 += 3;
                    i12 = 1048575;
                case 27:
                    List list6 = (List) unsafe.getObject(abstractC6708i22, j8);
                    InterfaceC6612K2 m11766p3 = c6580c2.m11766p(i13);
                    Class cls7 = AbstractC6616L2.f26852a;
                    int size4 = list6.size();
                    if (size4 == 0) {
                        m11915T5 = 0;
                    } else {
                        m11915T5 = C6684c2.m11915T(i18 << 3) * size4;
                        for (int i26 = 0; i26 < size4; i26++) {
                            int mo11902a3 = ((AbstractC6662X1) list6.get(i26)).mo11902a(m11766p3);
                            m11915T5 = AbstractC4069E1.m7228n(mo11902a3, mo11902a3, m11915T5);
                        }
                    }
                    i16 += m11915T5;
                    i13 += 3;
                    i12 = 1048575;
                case 28:
                    List list7 = (List) unsafe.getObject(abstractC6708i22, j8);
                    Class cls8 = AbstractC6616L2.f26852a;
                    int size5 = list7.size();
                    if (size5 != 0) {
                        m11915T4 = C6684c2.m11915T(i18 << 3) * size5;
                        for (int i27 = 0; i27 < list7.size(); i27++) {
                            int mo11911h5 = ((C6680b2) list7.get(i27)).mo11911h();
                            m11915T4 = AbstractC4069E1.m7228n(mo11911h5, mo11911h5, m11915T4);
                        }
                        i16 += m11915T4;
                        i13 += 3;
                        i12 = 1048575;
                    }
                    m11915T4 = 0;
                    i16 += m11915T4;
                    i13 += 3;
                    i12 = 1048575;
                case 29:
                    List list8 = (List) unsafe.getObject(abstractC6708i22, j8);
                    Class cls9 = AbstractC6616L2.f26852a;
                    size = list8.size();
                    if (size != 0) {
                        m11850n = AbstractC6616L2.m11849m(list8);
                        m11915T3 = C6684c2.m11915T(i18 << 3);
                        m11915T4 = (m11915T3 * size) + m11850n;
                        i16 += m11915T4;
                        i13 += 3;
                        i12 = 1048575;
                    }
                    m11915T4 = 0;
                    i16 += m11915T4;
                    i13 += 3;
                    i12 = 1048575;
                case 30:
                    List list9 = (List) unsafe.getObject(abstractC6708i22, j8);
                    Class cls10 = AbstractC6616L2.f26852a;
                    size = list9.size();
                    if (size != 0) {
                        m11850n = AbstractC6616L2.m11842f(list9);
                        m11915T3 = C6684c2.m11915T(i18 << 3);
                        m11915T4 = (m11915T3 * size) + m11850n;
                        i16 += m11915T4;
                        i13 += 3;
                        i12 = 1048575;
                    }
                    m11915T4 = 0;
                    i16 += m11915T4;
                    i13 += 3;
                    i12 = 1048575;
                case 31:
                    m11844h = AbstractC6616L2.m11843g(i18, (List) unsafe.getObject(abstractC6708i22, j8));
                    i16 += m11844h;
                    i13 += 3;
                    i12 = 1048575;
                case 32:
                    m11844h = AbstractC6616L2.m11844h(i18, (List) unsafe.getObject(abstractC6708i22, j8));
                    i16 += m11844h;
                    i13 += 3;
                    i12 = 1048575;
                case 33:
                    List list10 = (List) unsafe.getObject(abstractC6708i22, j8);
                    Class cls11 = AbstractC6616L2.f26852a;
                    size = list10.size();
                    if (size != 0) {
                        m11850n = AbstractC6616L2.m11847k(list10);
                        m11915T3 = C6684c2.m11915T(i18 << 3);
                        m11915T4 = (m11915T3 * size) + m11850n;
                        i16 += m11915T4;
                        i13 += 3;
                        i12 = 1048575;
                    }
                    m11915T4 = 0;
                    i16 += m11915T4;
                    i13 += 3;
                    i12 = 1048575;
                case 34:
                    List list11 = (List) unsafe.getObject(abstractC6708i22, j8);
                    Class cls12 = AbstractC6616L2.f26852a;
                    size = list11.size();
                    if (size != 0) {
                        m11850n = AbstractC6616L2.m11848l(list11);
                        m11915T3 = C6684c2.m11915T(i18 << 3);
                        m11915T4 = (m11915T3 * size) + m11850n;
                        i16 += m11915T4;
                        i13 += 3;
                        i12 = 1048575;
                    }
                    m11915T4 = 0;
                    i16 += m11915T4;
                    i13 += 3;
                    i12 = 1048575;
                case 35:
                    List list12 = (List) unsafe.getObject(abstractC6708i22, j8);
                    Class cls13 = AbstractC6616L2.f26852a;
                    mo11902a = list12.size() * 8;
                    if (mo11902a > 0) {
                        m11915T6 = C6684c2.m11915T(mo11902a);
                        m11915T7 = C6684c2.m11915T(i18 << 3);
                        i10 = m11915T7 + m11915T6;
                        i16 += i10 + mo11902a;
                        i13 += 3;
                        i12 = 1048575;
                    } else {
                        i13 += 3;
                        i12 = 1048575;
                    }
                case 36:
                    List list13 = (List) unsafe.getObject(abstractC6708i22, j8);
                    Class cls14 = AbstractC6616L2.f26852a;
                    mo11902a = list13.size() * 4;
                    if (mo11902a > 0) {
                        m11915T6 = C6684c2.m11915T(mo11902a);
                        m11915T7 = C6684c2.m11915T(i18 << 3);
                        i10 = m11915T7 + m11915T6;
                        i16 += i10 + mo11902a;
                        i13 += 3;
                        i12 = 1048575;
                    } else {
                        i13 += 3;
                        i12 = 1048575;
                    }
                case 37:
                    mo11902a = AbstractC6616L2.m11846j((List) unsafe.getObject(abstractC6708i22, j8));
                    if (mo11902a > 0) {
                        m11915T6 = C6684c2.m11915T(mo11902a);
                        m11915T7 = C6684c2.m11915T(i18 << 3);
                        i10 = m11915T7 + m11915T6;
                        i16 += i10 + mo11902a;
                        i13 += 3;
                        i12 = 1048575;
                    } else {
                        i13 += 3;
                        i12 = 1048575;
                    }
                case 38:
                    mo11902a = AbstractC6616L2.m11850n((List) unsafe.getObject(abstractC6708i22, j8));
                    if (mo11902a > 0) {
                        m11915T6 = C6684c2.m11915T(mo11902a);
                        m11915T7 = C6684c2.m11915T(i18 << 3);
                        i10 = m11915T7 + m11915T6;
                        i16 += i10 + mo11902a;
                        i13 += 3;
                        i12 = 1048575;
                    } else {
                        i13 += 3;
                        i12 = 1048575;
                    }
                case 39:
                    mo11902a = AbstractC6616L2.m11845i((List) unsafe.getObject(abstractC6708i22, j8));
                    if (mo11902a > 0) {
                        m11915T6 = C6684c2.m11915T(mo11902a);
                        m11915T7 = C6684c2.m11915T(i18 << 3);
                        i10 = m11915T7 + m11915T6;
                        i16 += i10 + mo11902a;
                        i13 += 3;
                        i12 = 1048575;
                    } else {
                        i13 += 3;
                        i12 = 1048575;
                    }
                case 40:
                    List list14 = (List) unsafe.getObject(abstractC6708i22, j8);
                    Class cls15 = AbstractC6616L2.f26852a;
                    mo11902a = list14.size() * 8;
                    if (mo11902a > 0) {
                        m11915T6 = C6684c2.m11915T(mo11902a);
                        m11915T7 = C6684c2.m11915T(i18 << 3);
                        i10 = m11915T7 + m11915T6;
                        i16 += i10 + mo11902a;
                        i13 += 3;
                        i12 = 1048575;
                    } else {
                        i13 += 3;
                        i12 = 1048575;
                    }
                case 41:
                    List list15 = (List) unsafe.getObject(abstractC6708i22, j8);
                    Class cls16 = AbstractC6616L2.f26852a;
                    mo11902a = list15.size() * 4;
                    if (mo11902a > 0) {
                        m11915T6 = C6684c2.m11915T(mo11902a);
                        m11915T7 = C6684c2.m11915T(i18 << 3);
                        i10 = m11915T7 + m11915T6;
                        i16 += i10 + mo11902a;
                        i13 += 3;
                        i12 = 1048575;
                    } else {
                        i13 += 3;
                        i12 = 1048575;
                    }
                case 42:
                    List list16 = (List) unsafe.getObject(abstractC6708i22, j8);
                    Class cls17 = AbstractC6616L2.f26852a;
                    mo11902a = list16.size();
                    if (mo11902a > 0) {
                        m11915T6 = C6684c2.m11915T(mo11902a);
                        m11915T7 = C6684c2.m11915T(i18 << 3);
                        i10 = m11915T7 + m11915T6;
                        i16 += i10 + mo11902a;
                        i13 += 3;
                        i12 = 1048575;
                    } else {
                        i13 += 3;
                        i12 = 1048575;
                    }
                case 43:
                    mo11902a = AbstractC6616L2.m11849m((List) unsafe.getObject(abstractC6708i22, j8));
                    if (mo11902a > 0) {
                        m11915T6 = C6684c2.m11915T(mo11902a);
                        m11915T7 = C6684c2.m11915T(i18 << 3);
                        i10 = m11915T7 + m11915T6;
                        i16 += i10 + mo11902a;
                        i13 += 3;
                        i12 = 1048575;
                    } else {
                        i13 += 3;
                        i12 = 1048575;
                    }
                case 44:
                    mo11902a = AbstractC6616L2.m11842f((List) unsafe.getObject(abstractC6708i22, j8));
                    if (mo11902a > 0) {
                        m11915T6 = C6684c2.m11915T(mo11902a);
                        m11915T7 = C6684c2.m11915T(i18 << 3);
                        i10 = m11915T7 + m11915T6;
                        i16 += i10 + mo11902a;
                        i13 += 3;
                        i12 = 1048575;
                    } else {
                        i13 += 3;
                        i12 = 1048575;
                    }
                case 45:
                    List list17 = (List) unsafe.getObject(abstractC6708i22, j8);
                    Class cls18 = AbstractC6616L2.f26852a;
                    mo11902a = list17.size() * 4;
                    if (mo11902a > 0) {
                        m11915T6 = C6684c2.m11915T(mo11902a);
                        m11915T7 = C6684c2.m11915T(i18 << 3);
                        i10 = m11915T7 + m11915T6;
                        i16 += i10 + mo11902a;
                        i13 += 3;
                        i12 = 1048575;
                    } else {
                        i13 += 3;
                        i12 = 1048575;
                    }
                case 46:
                    List list18 = (List) unsafe.getObject(abstractC6708i22, j8);
                    Class cls19 = AbstractC6616L2.f26852a;
                    mo11902a = list18.size() * 8;
                    if (mo11902a > 0) {
                        m11915T6 = C6684c2.m11915T(mo11902a);
                        m11915T7 = C6684c2.m11915T(i18 << 3);
                        i10 = m11915T7 + m11915T6;
                        i16 += i10 + mo11902a;
                        i13 += 3;
                        i12 = 1048575;
                    } else {
                        i13 += 3;
                        i12 = 1048575;
                    }
                case 47:
                    mo11902a = AbstractC6616L2.m11847k((List) unsafe.getObject(abstractC6708i22, j8));
                    if (mo11902a > 0) {
                        m11915T6 = C6684c2.m11915T(mo11902a);
                        m11915T7 = C6684c2.m11915T(i18 << 3);
                        i10 = m11915T7 + m11915T6;
                        i16 += i10 + mo11902a;
                        i13 += 3;
                        i12 = 1048575;
                    } else {
                        i13 += 3;
                        i12 = 1048575;
                    }
                case AbstractC12295c.f51961f /* 48 */:
                    mo11902a = AbstractC6616L2.m11848l((List) unsafe.getObject(abstractC6708i22, j8));
                    if (mo11902a > 0) {
                        m11915T6 = C6684c2.m11915T(mo11902a);
                        m11915T7 = C6684c2.m11915T(i18 << 3);
                        i10 = m11915T7 + m11915T6;
                        i16 += i10 + mo11902a;
                        i13 += 3;
                        i12 = 1048575;
                    } else {
                        i13 += 3;
                        i12 = 1048575;
                    }
                case 49:
                    List list19 = (List) unsafe.getObject(abstractC6708i22, j8);
                    InterfaceC6612K2 m11766p4 = c6580c2.m11766p(i13);
                    Class cls20 = AbstractC6616L2.f26852a;
                    int size6 = list19.size();
                    if (size6 == 0) {
                        i11 = 0;
                    } else {
                        i11 = 0;
                        for (int i28 = 0; i28 < size6; i28++) {
                            AbstractC6662X1 abstractC6662X12 = (AbstractC6662X1) list19.get(i28);
                            Logger logger5 = C6684c2.f26970f;
                            int mo11902a4 = abstractC6662X12.mo11902a(m11766p4);
                            int m11915T8 = C6684c2.m11915T(i18 << 3);
                            i11 = m11915T8 + m11915T8 + mo11902a4 + i11;
                        }
                    }
                    i16 += i11;
                    i13 += 3;
                    i12 = 1048575;
                case 50:
                    Object object3 = unsafe.getObject(abstractC6708i22, j8);
                    int i29 = i13 / 3;
                    Object obj2 = c6580c2.f26750b[i29 + i29];
                    if (object3 == null) {
                        throw AbstractC10980c.m17931m(obj2);
                    }
                    throw new ClassCastException();
                case 51:
                    if (c6580c2.m11764j(i18, abstractC6708i22, i13)) {
                        i16 = AbstractC4069E1.m7228n(i18 << 3, 8, i16);
                    }
                    i13 += 3;
                    i12 = 1048575;
                case 52:
                    if (c6580c2.m11764j(i18, abstractC6708i22, i13)) {
                        i16 = AbstractC4069E1.m7228n(i18 << 3, 4, i16);
                    }
                    i13 += 3;
                    i12 = 1048575;
                case 53:
                    if (c6580c2.m11764j(i18, abstractC6708i22, i13)) {
                        i16 = AbstractC4069E1.m7228n(i18 << 3, C6684c2.m11916U(m11754o(j8, abstractC6708i22)), i16);
                    }
                    i13 += 3;
                    i12 = 1048575;
                case 54:
                    if (c6580c2.m11764j(i18, abstractC6708i22, i13)) {
                        i16 = AbstractC4069E1.m7228n(i18 << 3, C6684c2.m11916U(m11754o(j8, abstractC6708i22)), i16);
                    }
                    i13 += 3;
                    i12 = 1048575;
                case 55:
                    if (c6580c2.m11764j(i18, abstractC6708i22, i13)) {
                        i16 = AbstractC4069E1.m7228n(i18 << 3, C6684c2.m11913R(m11752l(j8, abstractC6708i22)), i16);
                    }
                    i13 += 3;
                    i12 = 1048575;
                case 56:
                    if (c6580c2.m11764j(i18, abstractC6708i22, i13)) {
                        i16 = AbstractC4069E1.m7228n(i18 << 3, 8, i16);
                    }
                    i13 += 3;
                    i12 = 1048575;
                case 57:
                    if (c6580c2.m11764j(i18, abstractC6708i22, i13)) {
                        i16 = AbstractC4069E1.m7228n(i18 << 3, 4, i16);
                    }
                    i13 += 3;
                    i12 = 1048575;
                case 58:
                    if (c6580c2.m11764j(i18, abstractC6708i22, i13)) {
                        i16 = AbstractC4069E1.m7228n(i18 << 3, 1, i16);
                    }
                    i13 += 3;
                    i12 = 1048575;
                case 59:
                    if (c6580c2.m11764j(i18, abstractC6708i22, i13)) {
                        int i30 = i18 << 3;
                        Object object4 = unsafe.getObject(abstractC6708i22, j8);
                        if (object4 instanceof C6680b2) {
                            Logger logger6 = C6684c2.f26970f;
                            int mo11911h6 = ((C6680b2) object4).mo11911h();
                            i16 = AbstractC4069E1.m7228n(i30, C6684c2.m11915T(mo11911h6) + mo11911h6, i16);
                        } else {
                            i16 = AbstractC4069E1.m7228n(i30, C6684c2.m11914S((String) object4), i16);
                        }
                    }
                    i13 += 3;
                    i12 = 1048575;
                case 60:
                    if (c6580c2.m11764j(i18, abstractC6708i22, i13)) {
                        Object object5 = unsafe.getObject(abstractC6708i22, j8);
                        InterfaceC6612K2 m11766p5 = c6580c2.m11766p(i13);
                        Class cls21 = AbstractC6616L2.f26852a;
                        Logger logger7 = C6684c2.f26970f;
                        int mo11902a5 = ((AbstractC6662X1) object5).mo11902a(m11766p5);
                        i16 = AbstractC4069E1.m7228n(i18 << 3, C6684c2.m11915T(mo11902a5) + mo11902a5, i16);
                    }
                    i13 += 3;
                    i12 = 1048575;
                case 61:
                    if (c6580c2.m11764j(i18, abstractC6708i22, i13)) {
                        C6680b2 c6680b22 = (C6680b2) unsafe.getObject(abstractC6708i22, j8);
                        Logger logger8 = C6684c2.f26970f;
                        int mo11911h7 = c6680b22.mo11911h();
                        i16 = AbstractC4069E1.m7228n(i18 << 3, C6684c2.m11915T(mo11911h7) + mo11911h7, i16);
                    }
                    i13 += 3;
                    i12 = 1048575;
                case 62:
                    if (c6580c2.m11764j(i18, abstractC6708i22, i13)) {
                        i16 = AbstractC4069E1.m7228n(i18 << 3, C6684c2.m11915T(m11752l(j8, abstractC6708i22)), i16);
                    }
                    i13 += 3;
                    i12 = 1048575;
                case 63:
                    if (c6580c2.m11764j(i18, abstractC6708i22, i13)) {
                        i16 = AbstractC4069E1.m7228n(i18 << 3, C6684c2.m11913R(m11752l(j8, abstractC6708i22)), i16);
                    }
                    i13 += 3;
                    i12 = 1048575;
                case 64:
                    if (c6580c2.m11764j(i18, abstractC6708i22, i13)) {
                        i16 = AbstractC4069E1.m7228n(i18 << 3, 4, i16);
                    }
                    i13 += 3;
                    i12 = 1048575;
                case 65:
                    if (c6580c2.m11764j(i18, abstractC6708i22, i13)) {
                        i16 = AbstractC4069E1.m7228n(i18 << 3, 8, i16);
                    }
                    i13 += 3;
                    i12 = 1048575;
                case 66:
                    if (c6580c2.m11764j(i18, abstractC6708i22, i13)) {
                        int m11752l = m11752l(j8, abstractC6708i22);
                        i16 = AbstractC4069E1.m7228n((m11752l >> 31) ^ (m11752l + m11752l), C6684c2.m11915T(i18 << 3), i16);
                    }
                    i13 += 3;
                    i12 = 1048575;
                case 67:
                    if (c6580c2.m11764j(i18, abstractC6708i22, i13)) {
                        long m11754o = m11754o(j8, abstractC6708i22);
                        mo11902a = C6684c2.m11915T(i18 << 3);
                        i10 = C6684c2.m11916U((m11754o >> 63) ^ (m11754o + m11754o));
                        i16 += i10 + mo11902a;
                        i13 += 3;
                        i12 = 1048575;
                    } else {
                        i13 += 3;
                        i12 = 1048575;
                    }
                case 68:
                    if (c6580c2.m11764j(i18, abstractC6708i22, i13)) {
                        AbstractC6662X1 abstractC6662X13 = (AbstractC6662X1) unsafe.getObject(abstractC6708i22, j8);
                        InterfaceC6612K2 m11766p6 = c6580c2.m11766p(i13);
                        Logger logger9 = C6684c2.f26970f;
                        mo11902a = abstractC6662X13.mo11902a(m11766p6);
                        m11915T = C6684c2.m11915T(i18 << 3);
                        i10 = m11915T + m11915T;
                        i16 += i10 + mo11902a;
                        i13 += 3;
                        i12 = 1048575;
                    } else {
                        i13 += 3;
                        i12 = 1048575;
                    }
                default:
                    i13 += 3;
                    i12 = 1048575;
            }
        }
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC6612K2
    /* renamed from: h */
    public final AbstractC6708i2 mo11763h() {
        return (AbstractC6708i2) ((AbstractC6708i2) this.f26751c).mo11682h(4, null);
    }

    /* renamed from: j */
    public final boolean m11764j(int i8, Object obj, int i9) {
        return AbstractC6659W2.m11890d((long) (this.f26749a[i9 + 2] & 1048575), obj) == i8;
    }

    /* renamed from: n */
    public final int m11765n(int i8) {
        return this.f26749a[i8 + 1];
    }

    /* renamed from: p */
    public final InterfaceC6612K2 m11766p(int i8) {
        int i9 = i8 / 3;
        int i10 = i9 + i9;
        Object[] objArr = this.f26750b;
        InterfaceC6612K2 interfaceC6612K2 = (InterfaceC6612K2) objArr[i10];
        if (interfaceC6612K2 != null) {
            return interfaceC6612K2;
        }
        InterfaceC6612K2 m11818a = C6600H2.f26816c.m11818a((Class) objArr[i10 + 1]);
        objArr[i10] = m11818a;
        return m11818a;
    }

    /* renamed from: r */
    public final void m11767r(Object obj, int i8, Object obj2) {
        if (m11771v(i8, obj2)) {
            int m11765n = m11765n(i8) & 1048575;
            Unsafe unsafe = f26748i;
            long j8 = m11765n;
            Object object = unsafe.getObject(obj2, j8);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f26749a[i8] + " is present but null: " + obj2.toString());
            }
            InterfaceC6612K2 m11766p = m11766p(i8);
            if (!m11771v(i8, obj)) {
                if (m11750i(object)) {
                    AbstractC6708i2 mo11763h = m11766p.mo11763h();
                    m11766p.mo11761f(mo11763h, object);
                    unsafe.putObject(obj, j8, mo11763h);
                } else {
                    unsafe.putObject(obj, j8, object);
                }
                m11769t(i8, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, j8);
            if (!m11750i(object2)) {
                AbstractC6708i2 mo11763h2 = m11766p.mo11763h();
                m11766p.mo11761f(mo11763h2, object2);
                unsafe.putObject(obj, j8, mo11763h2);
                object2 = mo11763h2;
            }
            m11766p.mo11761f(object2, object);
        }
    }

    /* renamed from: s */
    public final void m11768s(Object obj, int i8, Object obj2) {
        int[] iArr = this.f26749a;
        int i9 = iArr[i8];
        if (m11764j(i9, obj2, i8)) {
            int m11765n = m11765n(i8) & 1048575;
            Unsafe unsafe = f26748i;
            long j8 = m11765n;
            Object object = unsafe.getObject(obj2, j8);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i8] + " is present but null: " + obj2.toString());
            }
            InterfaceC6612K2 m11766p = m11766p(i8);
            if (!m11764j(i9, obj, i8)) {
                if (m11750i(object)) {
                    AbstractC6708i2 mo11763h = m11766p.mo11763h();
                    m11766p.mo11761f(mo11763h, object);
                    unsafe.putObject(obj, j8, mo11763h);
                } else {
                    unsafe.putObject(obj, j8, object);
                }
                AbstractC6659W2.m11895i(iArr[i8 + 2] & 1048575, obj, i9);
                return;
            }
            Object object2 = unsafe.getObject(obj, j8);
            if (!m11750i(object2)) {
                AbstractC6708i2 mo11763h2 = m11766p.mo11763h();
                m11766p.mo11761f(mo11763h2, object2);
                unsafe.putObject(obj, j8, mo11763h2);
                object2 = mo11763h2;
            }
            m11766p.mo11761f(object2, object);
        }
    }

    /* renamed from: t */
    public final void m11769t(int i8, Object obj) {
        int i9 = this.f26749a[i8 + 2];
        long j8 = 1048575 & i9;
        if (j8 == 1048575) {
            return;
        }
        AbstractC6659W2.m11895i(j8, obj, (1 << (i9 >>> 20)) | AbstractC6659W2.m11890d(j8, obj));
    }

    /* renamed from: u */
    public final boolean m11770u(AbstractC6708i2 abstractC6708i2, AbstractC6708i2 abstractC6708i22, int i8) {
        return m11771v(i8, abstractC6708i2) == m11771v(i8, abstractC6708i22);
    }

    /* renamed from: v */
    public final boolean m11771v(int i8, Object obj) {
        int i9 = this.f26749a[i8 + 2];
        long j8 = i9 & 1048575;
        if (j8 == 1048575) {
            int m11765n = m11765n(i8);
            long j9 = m11765n & 1048575;
            switch (m11753m(m11765n)) {
                case 0:
                    if (Double.doubleToRawLongBits(AbstractC6659W2.f26917c.mo11878a(j9, obj)) == 0) {
                        return false;
                    }
                    break;
                case 1:
                    if (Float.floatToRawIntBits(AbstractC6659W2.f26917c.mo11879b(j9, obj)) == 0) {
                        return false;
                    }
                    break;
                case 2:
                    if (AbstractC6659W2.m11891e(j9, obj) == 0) {
                        return false;
                    }
                    break;
                case 3:
                    if (AbstractC6659W2.m11891e(j9, obj) == 0) {
                        return false;
                    }
                    break;
                case 4:
                    if (AbstractC6659W2.m11890d(j9, obj) == 0) {
                        return false;
                    }
                    break;
                case 5:
                    if (AbstractC6659W2.m11891e(j9, obj) == 0) {
                        return false;
                    }
                    break;
                case 6:
                    if (AbstractC6659W2.m11890d(j9, obj) == 0) {
                        return false;
                    }
                    break;
                case 7:
                    return AbstractC6659W2.f26917c.mo11884g(j9, obj);
                case 8:
                    Object m11893g = AbstractC6659W2.m11893g(j9, obj);
                    if (m11893g instanceof String) {
                        if (((String) m11893g).isEmpty()) {
                            return false;
                        }
                    } else {
                        if (!(m11893g instanceof C6680b2)) {
                            throw new IllegalArgumentException();
                        }
                        if (C6680b2.f26963o.equals(m11893g)) {
                            return false;
                        }
                    }
                    break;
                case 9:
                    if (AbstractC6659W2.m11893g(j9, obj) == null) {
                        return false;
                    }
                    break;
                case 10:
                    if (C6680b2.f26963o.equals(AbstractC6659W2.m11893g(j9, obj))) {
                        return false;
                    }
                    break;
                case 11:
                    if (AbstractC6659W2.m11890d(j9, obj) == 0) {
                        return false;
                    }
                    break;
                case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                    if (AbstractC6659W2.m11890d(j9, obj) == 0) {
                        return false;
                    }
                    break;
                case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                    if (AbstractC6659W2.m11890d(j9, obj) == 0) {
                        return false;
                    }
                    break;
                case UrlRequest.Status.READING_RESPONSE /* 14 */:
                    if (AbstractC6659W2.m11891e(j9, obj) == 0) {
                        return false;
                    }
                    break;
                case AbstractC12295c.f51960e /* 15 */:
                    if (AbstractC6659W2.m11890d(j9, obj) == 0) {
                        return false;
                    }
                    break;
                case 16:
                    if (AbstractC6659W2.m11891e(j9, obj) == 0) {
                        return false;
                    }
                    break;
                case 17:
                    if (AbstractC6659W2.m11893g(j9, obj) == null) {
                        return false;
                    }
                    break;
                default:
                    throw new IllegalArgumentException();
            }
        } else if (((1 << (i9 >>> 20)) & AbstractC6659W2.m11890d(j8, obj)) == 0) {
            return false;
        }
        return true;
    }

    /* renamed from: w */
    public final boolean m11772w(Object obj, int i8, int i9, int i10, int i11) {
        return i9 == 1048575 ? m11771v(i8, obj) : (i10 & i11) != 0;
    }
}
