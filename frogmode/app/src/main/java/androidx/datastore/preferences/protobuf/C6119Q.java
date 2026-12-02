package androidx.datastore.preferences.protobuf;

import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.chromium.net.UrlRequest;
import p010B1.C0316g;
import p188W.AbstractC5147m;
import p197X.C5579D;
import p247c4.C6491A;
import p407v.AbstractC11375i;
import p442z0.AbstractC12295c;
import sun.misc.Unsafe;

/* renamed from: androidx.datastore.preferences.protobuf.Q */
/* loaded from: classes.dex */
public final class C6119Q implements InterfaceC6129a0 {

    /* renamed from: n */
    public static final int[] f24638n = new int[0];

    /* renamed from: o */
    public static final Unsafe f24639o = AbstractC6157o0.m10535i();

    /* renamed from: a */
    public final int[] f24640a;

    /* renamed from: b */
    public final Object[] f24641b;

    /* renamed from: c */
    public final int f24642c;

    /* renamed from: d */
    public final int f24643d;

    /* renamed from: e */
    public final AbstractC6174x f24644e;

    /* renamed from: f */
    public final boolean f24645f;

    /* renamed from: g */
    public final int[] f24646g;

    /* renamed from: h */
    public final int f24647h;

    /* renamed from: i */
    public final int f24648i;

    /* renamed from: j */
    public final C6121T f24649j;

    /* renamed from: k */
    public final C6108F f24650k;

    /* renamed from: l */
    public final C6145i0 f24651l;

    /* renamed from: m */
    public final C6115M f24652m;

    public C6119Q(int[] iArr, Object[] objArr, int i8, int i9, AbstractC6174x abstractC6174x, int[] iArr2, int i10, int i11, C6121T c6121t, C6108F c6108f, C6145i0 c6145i0, C6158p c6158p, C6115M c6115m) {
        this.f24640a = iArr;
        this.f24641b = objArr;
        this.f24642c = i8;
        this.f24643d = i9;
        this.f24645f = AbstractC5147m.m8426E(abstractC6174x);
        this.f24646g = iArr2;
        this.f24647h = i10;
        this.f24648i = i11;
        this.f24649j = c6121t;
        this.f24650k = c6108f;
        this.f24651l = c6145i0;
        this.f24644e = abstractC6174x;
        this.f24652m = c6115m;
    }

    /* renamed from: A */
    public static long m10331A(long j8, Object obj) {
        return ((Long) AbstractC6157o0.f24731c.m10521h(j8, obj)).longValue();
    }

    /* renamed from: G */
    public static Field m10332G(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            StringBuilder m8452w = AbstractC5147m.m8452w("Field ", str, " for ");
            m8452w.append(cls.getName());
            m8452w.append(" not found. Known fields are ");
            m8452w.append(Arrays.toString(declaredFields));
            throw new RuntimeException(m8452w.toString());
        }
    }

    /* renamed from: L */
    public static int m10333L(int i8) {
        return (i8 & 267386880) >>> 20;
    }

    /* renamed from: p */
    public static boolean m10334p(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof AbstractC6174x) {
            return ((AbstractC6174x) obj).m10552g();
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x026d  */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C6119Q m10335x(C6127Z c6127z, C6121T c6121t, C6108F c6108f, C6145i0 c6145i0, C6158p c6158p, C6115M c6115m) {
        int i8;
        int charAt;
        int i9;
        int i10;
        int i11;
        int[] iArr;
        int i12;
        int i13;
        int i14;
        int i15;
        char charAt2;
        int i16;
        char charAt3;
        int i17;
        char charAt4;
        int i18;
        char charAt5;
        int i19;
        char charAt6;
        int i20;
        char charAt7;
        int i21;
        char charAt8;
        int i22;
        char charAt9;
        int i23;
        int i24;
        int i25;
        int i26;
        int[] iArr2;
        int i27;
        int objectFieldOffset;
        String str;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        Field m10332G;
        char charAt10;
        int i34;
        int i35;
        Object obj;
        Field m10332G2;
        Object obj2;
        Field m10332G3;
        int i36;
        char charAt11;
        int i37;
        int i38;
        char charAt12;
        int i39;
        char charAt13;
        int i40;
        char charAt14;
        String str2 = c6127z.f24665b;
        int length = str2.length();
        char c6 = 55296;
        if (str2.charAt(0) >= 55296) {
            int i41 = 1;
            while (true) {
                i8 = i41 + 1;
                if (str2.charAt(i41) < 55296) {
                    break;
                }
                i41 = i8;
            }
        } else {
            i8 = 1;
        }
        int i42 = i8 + 1;
        int charAt15 = str2.charAt(i8);
        if (charAt15 >= 55296) {
            int i43 = charAt15 & 8191;
            int i44 = 13;
            while (true) {
                i40 = i42 + 1;
                charAt14 = str2.charAt(i42);
                if (charAt14 < 55296) {
                    break;
                }
                i43 |= (charAt14 & 8191) << i44;
                i44 += 13;
                i42 = i40;
            }
            charAt15 = i43 | (charAt14 << i44);
            i42 = i40;
        }
        if (charAt15 == 0) {
            iArr = f24638n;
            i11 = 0;
            i10 = 0;
            i13 = 0;
            charAt = 0;
            i9 = 0;
            i12 = 0;
            i14 = 0;
        } else {
            int i45 = i42 + 1;
            int charAt16 = str2.charAt(i42);
            if (charAt16 >= 55296) {
                int i46 = charAt16 & 8191;
                int i47 = 13;
                while (true) {
                    i22 = i45 + 1;
                    charAt9 = str2.charAt(i45);
                    if (charAt9 < 55296) {
                        break;
                    }
                    i46 |= (charAt9 & 8191) << i47;
                    i47 += 13;
                    i45 = i22;
                }
                charAt16 = i46 | (charAt9 << i47);
                i45 = i22;
            }
            int i48 = i45 + 1;
            int charAt17 = str2.charAt(i45);
            if (charAt17 >= 55296) {
                int i49 = charAt17 & 8191;
                int i50 = 13;
                while (true) {
                    i21 = i48 + 1;
                    charAt8 = str2.charAt(i48);
                    if (charAt8 < 55296) {
                        break;
                    }
                    i49 |= (charAt8 & 8191) << i50;
                    i50 += 13;
                    i48 = i21;
                }
                charAt17 = i49 | (charAt8 << i50);
                i48 = i21;
            }
            int i51 = i48 + 1;
            int charAt18 = str2.charAt(i48);
            if (charAt18 >= 55296) {
                int i52 = charAt18 & 8191;
                int i53 = 13;
                while (true) {
                    i20 = i51 + 1;
                    charAt7 = str2.charAt(i51);
                    if (charAt7 < 55296) {
                        break;
                    }
                    i52 |= (charAt7 & 8191) << i53;
                    i53 += 13;
                    i51 = i20;
                }
                charAt18 = i52 | (charAt7 << i53);
                i51 = i20;
            }
            int i54 = i51 + 1;
            int charAt19 = str2.charAt(i51);
            if (charAt19 >= 55296) {
                int i55 = charAt19 & 8191;
                int i56 = 13;
                while (true) {
                    i19 = i54 + 1;
                    charAt6 = str2.charAt(i54);
                    if (charAt6 < 55296) {
                        break;
                    }
                    i55 |= (charAt6 & 8191) << i56;
                    i56 += 13;
                    i54 = i19;
                }
                charAt19 = i55 | (charAt6 << i56);
                i54 = i19;
            }
            int i57 = i54 + 1;
            charAt = str2.charAt(i54);
            if (charAt >= 55296) {
                int i58 = charAt & 8191;
                int i59 = 13;
                while (true) {
                    i18 = i57 + 1;
                    charAt5 = str2.charAt(i57);
                    if (charAt5 < 55296) {
                        break;
                    }
                    i58 |= (charAt5 & 8191) << i59;
                    i59 += 13;
                    i57 = i18;
                }
                charAt = i58 | (charAt5 << i59);
                i57 = i18;
            }
            int i60 = i57 + 1;
            int charAt20 = str2.charAt(i57);
            if (charAt20 >= 55296) {
                int i61 = charAt20 & 8191;
                int i62 = 13;
                while (true) {
                    i17 = i60 + 1;
                    charAt4 = str2.charAt(i60);
                    if (charAt4 < 55296) {
                        break;
                    }
                    i61 |= (charAt4 & 8191) << i62;
                    i62 += 13;
                    i60 = i17;
                }
                charAt20 = i61 | (charAt4 << i62);
                i60 = i17;
            }
            int i63 = i60 + 1;
            int charAt21 = str2.charAt(i60);
            if (charAt21 >= 55296) {
                int i64 = charAt21 & 8191;
                int i65 = 13;
                while (true) {
                    i16 = i63 + 1;
                    charAt3 = str2.charAt(i63);
                    if (charAt3 < 55296) {
                        break;
                    }
                    i64 |= (charAt3 & 8191) << i65;
                    i65 += 13;
                    i63 = i16;
                }
                charAt21 = i64 | (charAt3 << i65);
                i63 = i16;
            }
            int i66 = i63 + 1;
            int charAt22 = str2.charAt(i63);
            if (charAt22 >= 55296) {
                int i67 = charAt22 & 8191;
                int i68 = 13;
                while (true) {
                    i15 = i66 + 1;
                    charAt2 = str2.charAt(i66);
                    if (charAt2 < 55296) {
                        break;
                    }
                    i67 |= (charAt2 & 8191) << i68;
                    i68 += 13;
                    i66 = i15;
                }
                charAt22 = i67 | (charAt2 << i68);
                i66 = i15;
            }
            int[] iArr3 = new int[charAt22 + charAt20 + charAt21];
            int i69 = (charAt16 * 2) + charAt17;
            int i70 = charAt20;
            i9 = charAt18;
            i10 = i70;
            i11 = charAt16;
            i42 = i66;
            iArr = iArr3;
            i12 = charAt19;
            i13 = i69;
            i14 = charAt22;
        }
        Unsafe unsafe = f24639o;
        Class<?> cls = c6127z.f24664a.getClass();
        int[] iArr4 = new int[charAt * 3];
        Object[] objArr = new Object[charAt * 2];
        int i71 = i14 + i10;
        int i72 = i71;
        int i73 = i14;
        int i74 = 0;
        int i75 = 0;
        while (i42 < length) {
            int i76 = i42 + 1;
            int charAt23 = str2.charAt(i42);
            if (charAt23 >= c6) {
                int i77 = charAt23 & 8191;
                int i78 = i76;
                int i79 = 13;
                while (true) {
                    i39 = i78 + 1;
                    charAt13 = str2.charAt(i78);
                    if (charAt13 < c6) {
                        break;
                    }
                    i77 |= (charAt13 & 8191) << i79;
                    i79 += 13;
                    i78 = i39;
                }
                charAt23 = i77 | (charAt13 << i79);
                i23 = i39;
            } else {
                i23 = i76;
            }
            int i80 = i23 + 1;
            int charAt24 = str2.charAt(i23);
            if (charAt24 >= c6) {
                int i81 = charAt24 & 8191;
                int i82 = i80;
                int i83 = 13;
                while (true) {
                    i38 = i82 + 1;
                    charAt12 = str2.charAt(i82);
                    i24 = length;
                    if (charAt12 < 55296) {
                        break;
                    }
                    i81 |= (charAt12 & 8191) << i83;
                    i83 += 13;
                    i82 = i38;
                    length = i24;
                }
                charAt24 = i81 | (charAt12 << i83);
                i25 = i38;
            } else {
                i24 = length;
                i25 = i80;
            }
            int i84 = charAt24 & 255;
            int i85 = charAt23;
            if ((charAt24 & 1024) != 0) {
                iArr[i74] = i75;
                i74++;
            }
            Object[] objArr2 = c6127z.f24666c;
            if (i84 >= 51) {
                int i86 = i25 + 1;
                int charAt25 = str2.charAt(i25);
                if (charAt25 >= 55296) {
                    int i87 = charAt25 & 8191;
                    int i88 = i86;
                    int i89 = 13;
                    while (true) {
                        i36 = i88 + 1;
                        charAt11 = str2.charAt(i88);
                        i37 = i87;
                        if (charAt11 < 55296) {
                            break;
                        }
                        i87 = i37 | ((charAt11 & 8191) << i89);
                        i89 += 13;
                        i88 = i36;
                    }
                    charAt25 = i37 | (charAt11 << i89);
                    i34 = i36;
                } else {
                    i34 = i86;
                }
                int i90 = charAt25;
                int i91 = i84 - 51;
                i30 = i34;
                if (i91 == 9 || i91 == 17) {
                    i35 = i13 + 1;
                    objArr[((i75 / 3) * 2) + 1] = objArr2[i13];
                } else {
                    if (i91 == 12 && (AbstractC11375i.m18601b(c6127z.m10376a(), 1) || (charAt24 & 2048) != 0)) {
                        i35 = i13 + 1;
                        objArr[((i75 / 3) * 2) + 1] = objArr2[i13];
                    }
                    int i92 = i90 * 2;
                    obj = objArr2[i92];
                    if (obj instanceof Field) {
                        m10332G2 = m10332G(cls, (String) obj);
                        objArr2[i92] = m10332G2;
                    } else {
                        m10332G2 = (Field) obj;
                    }
                    i26 = i11;
                    iArr2 = iArr4;
                    i31 = (int) unsafe.objectFieldOffset(m10332G2);
                    int i93 = i92 + 1;
                    obj2 = objArr2[i93];
                    if (obj2 instanceof Field) {
                        m10332G3 = m10332G(cls, (String) obj2);
                        objArr2[i93] = m10332G3;
                    } else {
                        m10332G3 = (Field) obj2;
                    }
                    i28 = (int) unsafe.objectFieldOffset(m10332G3);
                    str = str2;
                    i32 = 0;
                }
                i13 = i35;
                int i922 = i90 * 2;
                obj = objArr2[i922];
                if (obj instanceof Field) {
                }
                i26 = i11;
                iArr2 = iArr4;
                i31 = (int) unsafe.objectFieldOffset(m10332G2);
                int i932 = i922 + 1;
                obj2 = objArr2[i932];
                if (obj2 instanceof Field) {
                }
                i28 = (int) unsafe.objectFieldOffset(m10332G3);
                str = str2;
                i32 = 0;
            } else {
                i26 = i11;
                iArr2 = iArr4;
                int i94 = i13 + 1;
                Field m10332G4 = m10332G(cls, (String) objArr2[i13]);
                if (i84 == 9 || i84 == 17) {
                    i27 = i94;
                    objArr[((i75 / 3) * 2) + 1] = m10332G4.getType();
                } else {
                    if (i84 == 27 || i84 == 49) {
                        i13 += 2;
                        objArr[((i75 / 3) * 2) + 1] = objArr2[i94];
                    } else if (i84 == 12 || i84 == 30 || i84 == 44) {
                        i27 = i94;
                        if (c6127z.m10376a() == 1 || (charAt24 & 2048) != 0) {
                            i13 += 2;
                            objArr[((i75 / 3) * 2) + 1] = objArr2[i27];
                        }
                    } else if (i84 == 50) {
                        int i95 = i73 + 1;
                        iArr[i73] = i75;
                        int i96 = (i75 / 3) * 2;
                        int i97 = i13 + 2;
                        objArr[i96] = objArr2[i94];
                        if ((charAt24 & 2048) != 0) {
                            objArr[i96 + 1] = objArr2[i97];
                            i13 += 3;
                            i73 = i95;
                        } else {
                            i73 = i95;
                            i13 = i97;
                        }
                    } else {
                        i27 = i94;
                    }
                    objectFieldOffset = (int) unsafe.objectFieldOffset(m10332G4);
                    if ((charAt24 & 4096) != 0 || i84 > 17) {
                        str = str2;
                        i28 = 1048575;
                        i29 = 0;
                    } else {
                        int i98 = i25 + 1;
                        int charAt26 = str2.charAt(i25);
                        if (charAt26 >= 55296) {
                            int i99 = charAt26 & 8191;
                            int i100 = 13;
                            while (true) {
                                i33 = i98 + 1;
                                charAt10 = str2.charAt(i98);
                                if (charAt10 < 55296) {
                                    break;
                                }
                                i99 |= (charAt10 & 8191) << i100;
                                i100 += 13;
                                i98 = i33;
                            }
                            charAt26 = i99 | (charAt10 << i100);
                        } else {
                            i33 = i98;
                        }
                        int i101 = (charAt26 / 32) + (i26 * 2);
                        Object obj3 = objArr2[i101];
                        if (obj3 instanceof Field) {
                            m10332G = (Field) obj3;
                        } else {
                            m10332G = m10332G(cls, (String) obj3);
                            objArr2[i101] = m10332G;
                        }
                        str = str2;
                        i29 = charAt26 % 32;
                        i28 = (int) unsafe.objectFieldOffset(m10332G);
                        i25 = i33;
                    }
                    if (i84 >= 18 && i84 <= 49) {
                        iArr[i72] = objectFieldOffset;
                        i72++;
                    }
                    i30 = i25;
                    i31 = objectFieldOffset;
                    i32 = i29;
                }
                i13 = i27;
                objectFieldOffset = (int) unsafe.objectFieldOffset(m10332G4);
                if ((charAt24 & 4096) != 0) {
                }
                str = str2;
                i28 = 1048575;
                i29 = 0;
                if (i84 >= 18) {
                    iArr[i72] = objectFieldOffset;
                    i72++;
                }
                i30 = i25;
                i31 = objectFieldOffset;
                i32 = i29;
            }
            int i102 = i75 + 1;
            iArr2[i75] = i85;
            int i103 = i75 + 2;
            int i104 = i32;
            iArr2[i102] = ((charAt24 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) != 0 ? 536870912 : 0) | ((charAt24 & 256) != 0 ? 268435456 : 0) | ((charAt24 & 2048) != 0 ? Integer.MIN_VALUE : 0) | (i84 << 20) | i31;
            i75 += 3;
            iArr2[i103] = (i104 << 20) | i28;
            str2 = str;
            length = i24;
            i42 = i30;
            i11 = i26;
            iArr4 = iArr2;
            c6 = 55296;
        }
        return new C6119Q(iArr4, objArr, i9, i12, c6127z.f24664a, iArr, i14, i71, c6121t, c6108f, c6145i0, c6158p, c6115m);
    }

    /* renamed from: y */
    public static long m10336y(int i8) {
        return i8 & 1048575;
    }

    /* renamed from: z */
    public static int m10337z(long j8, Object obj) {
        return ((Integer) AbstractC6157o0.f24731c.m10521h(j8, obj)).intValue();
    }

    /* renamed from: B */
    public final int m10338B(int i8) {
        if (i8 >= this.f24642c && i8 <= this.f24643d) {
            int[] iArr = this.f24640a;
            int length = (iArr.length / 3) - 1;
            int i9 = 0;
            while (i9 <= length) {
                int i10 = (length + i9) >>> 1;
                int i11 = i10 * 3;
                int i12 = iArr[i11];
                if (i8 == i12) {
                    return i11;
                }
                if (i8 < i12) {
                    length = i10 - 1;
                } else {
                    i9 = i10 + 1;
                }
            }
        }
        return -1;
    }

    /* renamed from: C */
    public final void m10339C(Object obj, long j8, C5579D c5579d, InterfaceC6129a0 interfaceC6129a0, C6156o c6156o) {
        int mo10455u;
        this.f24650k.getClass();
        AbstractC6130b m10320a = C6108F.m10320a(j8, obj);
        int i8 = c5579d.f22373a;
        if ((i8 & 7) != 3) {
            throw C6105C.m10314b();
        }
        do {
            AbstractC6174x mo10357i = interfaceC6129a0.mo10357i();
            c5579d.m9200d(mo10357i, interfaceC6129a0, c6156o);
            interfaceC6129a0.mo10353e(mo10357i);
            ((C6126Y) m10320a).add(mo10357i);
            AbstractC6148k abstractC6148k = (AbstractC6148k) c5579d.f22376d;
            if (abstractC6148k.mo10437c() || c5579d.f22375c != 0) {
                return;
            } else {
                mo10455u = abstractC6148k.mo10455u();
            }
        } while (mo10455u == i8);
        c5579d.f22375c = mo10455u;
    }

    /* renamed from: D */
    public final void m10340D(Object obj, int i8, C5579D c5579d, InterfaceC6129a0 interfaceC6129a0, C6156o c6156o) {
        int mo10455u;
        this.f24650k.getClass();
        AbstractC6130b m10320a = C6108F.m10320a(i8 & 1048575, obj);
        int i9 = c5579d.f22373a;
        if ((i9 & 7) != 2) {
            throw C6105C.m10314b();
        }
        do {
            AbstractC6174x mo10357i = interfaceC6129a0.mo10357i();
            c5579d.m9201e(mo10357i, interfaceC6129a0, c6156o);
            interfaceC6129a0.mo10353e(mo10357i);
            ((C6126Y) m10320a).add(mo10357i);
            AbstractC6148k abstractC6148k = (AbstractC6148k) c5579d.f22376d;
            if (abstractC6148k.mo10437c() || c5579d.f22375c != 0) {
                return;
            } else {
                mo10455u = abstractC6148k.mo10455u();
            }
        } while (mo10455u == i9);
        c5579d.f22375c = mo10455u;
    }

    /* renamed from: E */
    public final void m10341E(int i8, C5579D c5579d, Object obj) {
        if ((536870912 & i8) != 0) {
            c5579d.m9221y(2);
            AbstractC6157o0.m10541o(i8 & 1048575, obj, ((AbstractC6148k) c5579d.f22376d).mo10454t());
        } else if (!this.f24645f) {
            AbstractC6157o0.m10541o(i8 & 1048575, obj, c5579d.m9203g());
        } else {
            c5579d.m9221y(2);
            AbstractC6157o0.m10541o(i8 & 1048575, obj, ((AbstractC6148k) c5579d.f22376d).mo10453s());
        }
    }

    /* renamed from: F */
    public final void m10342F(int i8, C5579D c5579d, Object obj) {
        boolean z8 = (536870912 & i8) != 0;
        C6108F c6108f = this.f24650k;
        if (z8) {
            c6108f.getClass();
            c5579d.m9217u(C6108F.m10320a(i8 & 1048575, obj), true);
        } else {
            c6108f.getClass();
            c5579d.m9217u(C6108F.m10320a(i8 & 1048575, obj), false);
        }
    }

    /* renamed from: H */
    public final void m10343H(int i8, Object obj) {
        int i9 = this.f24640a[i8 + 2];
        long j8 = 1048575 & i9;
        if (j8 == 1048575) {
            return;
        }
        AbstractC6157o0.m10539m(j8, obj, (1 << (i9 >>> 20)) | AbstractC6157o0.f24731c.m10519f(j8, obj));
    }

    /* renamed from: I */
    public final void m10344I(int i8, Object obj, int i9) {
        AbstractC6157o0.m10539m(this.f24640a[i9 + 2] & 1048575, obj, i8);
    }

    /* renamed from: J */
    public final void m10345J(Object obj, int i8, AbstractC6128a abstractC6128a) {
        f24639o.putObject(obj, m10347M(i8) & 1048575, abstractC6128a);
        m10343H(i8, obj);
    }

    /* renamed from: K */
    public final void m10346K(Object obj, int i8, int i9, AbstractC6128a abstractC6128a) {
        f24639o.putObject(obj, m10347M(i9) & 1048575, abstractC6128a);
        m10344I(i8, obj, i9);
    }

    /* renamed from: M */
    public final int m10347M(int i8) {
        return this.f24640a[i8 + 1];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:102:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x03d5  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0406  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0412  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x041e  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0429  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0434  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x043b  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x036c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x039e  */
    /* renamed from: N */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m10348N(Object obj, C6112J c6112j) {
        int i8;
        int i9;
        int i10;
        int[] iArr;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int m10489V;
        int mo10377a;
        int m10488U;
        C6169u0 c6169u0;
        int m10489V2;
        int mo10377a2;
        int m10488U2;
        C6119Q c6119q = this;
        int[] iArr2 = c6119q.f24640a;
        int length = iArr2.length;
        Unsafe unsafe = f24639o;
        int i17 = 1048575;
        int i18 = 0;
        int i19 = 1048575;
        int i20 = 0;
        while (i18 < length) {
            int m10347M = c6119q.m10347M(i18);
            int i21 = iArr2[i18];
            int m10333L = m10333L(m10347M);
            if (m10333L <= 17) {
                int i22 = iArr2[i18 + 2];
                i8 = 1;
                int i23 = i22 & i17;
                if (i23 != i19) {
                    i20 = i23 == i17 ? 0 : unsafe.getInt(obj, i23);
                    i19 = i23;
                }
                i9 = m10347M;
                i10 = 1 << (i22 >>> 20);
            } else {
                i8 = 1;
                i9 = m10347M;
                i10 = 0;
            }
            int i24 = 2;
            long j8 = i9 & i17;
            switch (m10333L) {
                case 0:
                    iArr = iArr2;
                    i11 = length;
                    if (c6119q.m10363o(obj, i18, i19, i20, i10)) {
                        double mo10477d = AbstractC6157o0.f24731c.mo10477d(j8, obj);
                        C6150l c6150l = (C6150l) c6112j.f24631a;
                        c6150l.getClass();
                        c6150l.m10504f0(i21, Double.doubleToRawLongBits(mo10477d));
                    }
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
                case 1:
                    iArr = iArr2;
                    i11 = length;
                    if (c6119q.m10363o(obj, i18, i19, i20, i10)) {
                        float mo10478e = AbstractC6157o0.f24731c.mo10478e(j8, obj);
                        C6150l c6150l2 = (C6150l) c6112j.f24631a;
                        c6150l2.getClass();
                        c6150l2.m10502d0(i21, Float.floatToRawIntBits(mo10478e));
                    }
                    c6119q = this;
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
                case 2:
                    iArr = iArr2;
                    i11 = length;
                    if (c6119q.m10363o(obj, i18, i19, i20, i10)) {
                        ((C6150l) c6112j.f24631a).m10514p0(i21, unsafe.getLong(obj, j8));
                    }
                    c6119q = this;
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
                case 3:
                    iArr = iArr2;
                    i11 = length;
                    if (c6119q.m10363o(obj, i18, i19, i20, i10)) {
                        ((C6150l) c6112j.f24631a).m10514p0(i21, unsafe.getLong(obj, j8));
                    }
                    c6119q = this;
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
                case 4:
                    iArr = iArr2;
                    i11 = length;
                    if (c6119q.m10363o(obj, i18, i19, i20, i10)) {
                        ((C6150l) c6112j.f24631a).m10506h0(i21, unsafe.getInt(obj, j8));
                    }
                    c6119q = this;
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
                case 5:
                    iArr = iArr2;
                    i11 = length;
                    if (c6119q.m10363o(obj, i18, i19, i20, i10)) {
                        ((C6150l) c6112j.f24631a).m10504f0(i21, unsafe.getLong(obj, j8));
                    }
                    c6119q = this;
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
                case 6:
                    iArr = iArr2;
                    i11 = length;
                    if (c6119q.m10363o(obj, i18, i19, i20, i10)) {
                        ((C6150l) c6112j.f24631a).m10502d0(i21, unsafe.getInt(obj, j8));
                    }
                    c6119q = this;
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
                case 7:
                    iArr = iArr2;
                    i11 = length;
                    if (c6119q.m10363o(obj, i18, i19, i20, i10)) {
                        ((C6150l) c6112j.f24631a).m10499a0(i21, AbstractC6157o0.f24731c.mo10476c(j8, obj));
                    }
                    c6119q = this;
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
                case 8:
                    iArr = iArr2;
                    i11 = length;
                    if (c6119q.m10363o(obj, i18, i19, i20, i10)) {
                        Object object = unsafe.getObject(obj, j8);
                        if (object instanceof String) {
                            ((C6150l) c6112j.f24631a).m10509k0(i21, (String) object);
                        } else {
                            ((C6150l) c6112j.f24631a).m10500b0(i21, (C6140g) object);
                        }
                    }
                    c6119q = this;
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
                case 9:
                    iArr = iArr2;
                    i11 = length;
                    if (c6119q.m10363o(obj, i18, i19, i20, i10)) {
                        ((C6150l) c6112j.f24631a).m10508j0(i21, (AbstractC6128a) unsafe.getObject(obj, j8), c6119q.m10361m(i18));
                    }
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
                case 10:
                    iArr = iArr2;
                    i11 = length;
                    if (c6119q.m10363o(obj, i18, i19, i20, i10)) {
                        ((C6150l) c6112j.f24631a).m10500b0(i21, (C6140g) unsafe.getObject(obj, j8));
                    }
                    c6119q = this;
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
                case 11:
                    iArr = iArr2;
                    i11 = length;
                    if (c6119q.m10363o(obj, i18, i19, i20, i10)) {
                        ((C6150l) c6112j.f24631a).m10512n0(i21, unsafe.getInt(obj, j8));
                    }
                    c6119q = this;
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
                case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                    iArr = iArr2;
                    i11 = length;
                    if (c6119q.m10363o(obj, i18, i19, i20, i10)) {
                        ((C6150l) c6112j.f24631a).m10506h0(i21, unsafe.getInt(obj, j8));
                    }
                    c6119q = this;
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
                case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                    iArr = iArr2;
                    i11 = length;
                    if (c6119q.m10363o(obj, i18, i19, i20, i10)) {
                        ((C6150l) c6112j.f24631a).m10502d0(i21, unsafe.getInt(obj, j8));
                    }
                    c6119q = this;
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
                case UrlRequest.Status.READING_RESPONSE /* 14 */:
                    iArr = iArr2;
                    i11 = length;
                    if (c6119q.m10363o(obj, i18, i19, i20, i10)) {
                        ((C6150l) c6112j.f24631a).m10504f0(i21, unsafe.getLong(obj, j8));
                    }
                    c6119q = this;
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
                case AbstractC12295c.f51960e /* 15 */:
                    iArr = iArr2;
                    i11 = length;
                    if (c6119q.m10363o(obj, i18, i19, i20, i10)) {
                        int i25 = unsafe.getInt(obj, j8);
                        ((C6150l) c6112j.f24631a).m10512n0(i21, (i25 >> 31) ^ (i25 << 1));
                        c6119q = this;
                        i18 += 3;
                        length = i11;
                        iArr2 = iArr;
                        i17 = 1048575;
                    }
                    c6119q = this;
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
                case 16:
                    iArr = iArr2;
                    i11 = length;
                    if (c6119q.m10363o(obj, i18, i19, i20, i10)) {
                        long j9 = unsafe.getLong(obj, j8);
                        ((C6150l) c6112j.f24631a).m10514p0(i21, (j9 >> 63) ^ (j9 << 1));
                    }
                    c6119q = this;
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
                case 17:
                    iArr = iArr2;
                    i11 = length;
                    if (c6119q.m10363o(obj, i18, i19, i20, i10)) {
                        c6112j.m10323a(i21, unsafe.getObject(obj, j8), c6119q.m10361m(i18));
                    }
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
                case 18:
                    i12 = i19;
                    i13 = i20;
                    iArr = iArr2;
                    i11 = length;
                    AbstractC6131b0.m10395n(iArr[i18], (List) unsafe.getObject(obj, j8), c6112j, false);
                    i19 = i12;
                    i20 = i13;
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
                case 19:
                    i12 = i19;
                    i13 = i20;
                    iArr = iArr2;
                    i11 = length;
                    AbstractC6131b0.m10399r(iArr[i18], (List) unsafe.getObject(obj, j8), c6112j, false);
                    i19 = i12;
                    i20 = i13;
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
                case 20:
                    i12 = i19;
                    i13 = i20;
                    iArr = iArr2;
                    i11 = length;
                    AbstractC6131b0.m10401t(iArr[i18], (List) unsafe.getObject(obj, j8), c6112j, false);
                    i19 = i12;
                    i20 = i13;
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
                case 21:
                    i12 = i19;
                    i13 = i20;
                    iArr = iArr2;
                    i11 = length;
                    AbstractC6131b0.m10407z(iArr[i18], (List) unsafe.getObject(obj, j8), c6112j, false);
                    i19 = i12;
                    i20 = i13;
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
                case 22:
                    i12 = i19;
                    i13 = i20;
                    iArr = iArr2;
                    i11 = length;
                    AbstractC6131b0.m10400s(iArr[i18], (List) unsafe.getObject(obj, j8), c6112j, false);
                    i19 = i12;
                    i20 = i13;
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
                case 23:
                    i12 = i19;
                    i13 = i20;
                    iArr = iArr2;
                    i11 = length;
                    AbstractC6131b0.m10398q(iArr[i18], (List) unsafe.getObject(obj, j8), c6112j, false);
                    i19 = i12;
                    i20 = i13;
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
                case 24:
                    i12 = i19;
                    i13 = i20;
                    iArr = iArr2;
                    i11 = length;
                    AbstractC6131b0.m10397p(iArr[i18], (List) unsafe.getObject(obj, j8), c6112j, false);
                    i19 = i12;
                    i20 = i13;
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
                case 25:
                    i12 = i19;
                    i13 = i20;
                    iArr = iArr2;
                    i11 = length;
                    AbstractC6131b0.m10394m(iArr[i18], (List) unsafe.getObject(obj, j8), c6112j, false);
                    i19 = i12;
                    i20 = i13;
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
                case 26:
                    i14 = i19;
                    i15 = i20;
                    iArr = iArr2;
                    i11 = length;
                    int i26 = iArr[i18];
                    List list = (List) unsafe.getObject(obj, j8);
                    Class cls = AbstractC6131b0.f24669a;
                    if (list != null && !list.isEmpty()) {
                        c6112j.getClass();
                        boolean z8 = list instanceof InterfaceC6107E;
                        C6150l c6150l3 = (C6150l) c6112j.f24631a;
                        if (z8) {
                            InterfaceC6107E interfaceC6107E = (InterfaceC6107E) list;
                            for (int i27 = 0; i27 < list.size(); i27++) {
                                Object m10318c = interfaceC6107E.m10318c();
                                if (m10318c instanceof String) {
                                    c6150l3.m10509k0(i26, (String) m10318c);
                                } else {
                                    c6150l3.m10500b0(i26, (C6140g) m10318c);
                                }
                            }
                        } else {
                            for (int i28 = 0; i28 < list.size(); i28++) {
                                c6150l3.m10509k0(i26, (String) list.get(i28));
                            }
                        }
                    }
                    i19 = i14;
                    i20 = i15;
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
                    break;
                case 27:
                    i14 = i19;
                    i15 = i20;
                    iArr = iArr2;
                    i11 = length;
                    int i29 = iArr[i18];
                    List list2 = (List) unsafe.getObject(obj, j8);
                    InterfaceC6129a0 m10361m = c6119q.m10361m(i18);
                    Class cls2 = AbstractC6131b0.f24669a;
                    if (list2 != null && !list2.isEmpty()) {
                        c6112j.getClass();
                        for (int i30 = 0; i30 < list2.size(); i30++) {
                            ((C6150l) c6112j.f24631a).m10508j0(i29, (AbstractC6128a) list2.get(i30), m10361m);
                        }
                    }
                    i19 = i14;
                    i20 = i15;
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
                    break;
                case 28:
                    i14 = i19;
                    i15 = i20;
                    iArr = iArr2;
                    i11 = length;
                    int i31 = iArr[i18];
                    List list3 = (List) unsafe.getObject(obj, j8);
                    Class cls3 = AbstractC6131b0.f24669a;
                    if (list3 != null && !list3.isEmpty()) {
                        c6112j.getClass();
                        for (int i32 = 0; i32 < list3.size(); i32++) {
                            ((C6150l) c6112j.f24631a).m10500b0(i31, (C6140g) list3.get(i32));
                        }
                    }
                    i19 = i14;
                    i20 = i15;
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
                    break;
                case 29:
                    i14 = i19;
                    i15 = i20;
                    iArr = iArr2;
                    i11 = length;
                    AbstractC6131b0.m10406y(iArr[i18], (List) unsafe.getObject(obj, j8), c6112j, false);
                    i19 = i14;
                    i20 = i15;
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
                case 30:
                    i14 = i19;
                    i15 = i20;
                    iArr = iArr2;
                    i11 = length;
                    AbstractC6131b0.m10396o(iArr[i18], (List) unsafe.getObject(obj, j8), c6112j, false);
                    i19 = i14;
                    i20 = i15;
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
                case 31:
                    i14 = i19;
                    i15 = i20;
                    iArr = iArr2;
                    i11 = length;
                    AbstractC6131b0.m10402u(iArr[i18], (List) unsafe.getObject(obj, j8), c6112j, false);
                    i19 = i14;
                    i20 = i15;
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
                case 32:
                    i14 = i19;
                    i15 = i20;
                    iArr = iArr2;
                    i11 = length;
                    AbstractC6131b0.m10403v(iArr[i18], (List) unsafe.getObject(obj, j8), c6112j, false);
                    i19 = i14;
                    i20 = i15;
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
                case 33:
                    i14 = i19;
                    i15 = i20;
                    iArr = iArr2;
                    i11 = length;
                    AbstractC6131b0.m10404w(iArr[i18], (List) unsafe.getObject(obj, j8), c6112j, false);
                    i19 = i14;
                    i20 = i15;
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
                case 34:
                    i14 = i19;
                    i15 = i20;
                    iArr = iArr2;
                    i11 = length;
                    AbstractC6131b0.m10405x(iArr[i18], (List) unsafe.getObject(obj, j8), c6112j, false);
                    i19 = i14;
                    i20 = i15;
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
                case 35:
                    i14 = i19;
                    i15 = i20;
                    iArr = iArr2;
                    i11 = length;
                    AbstractC6131b0.m10395n(iArr[i18], (List) unsafe.getObject(obj, j8), c6112j, true);
                    i19 = i14;
                    i20 = i15;
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
                case 36:
                    i14 = i19;
                    i15 = i20;
                    iArr = iArr2;
                    i11 = length;
                    AbstractC6131b0.m10399r(iArr[i18], (List) unsafe.getObject(obj, j8), c6112j, true);
                    i19 = i14;
                    i20 = i15;
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
                case 37:
                    i14 = i19;
                    i15 = i20;
                    iArr = iArr2;
                    i11 = length;
                    AbstractC6131b0.m10401t(iArr[i18], (List) unsafe.getObject(obj, j8), c6112j, true);
                    i19 = i14;
                    i20 = i15;
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
                case 38:
                    i14 = i19;
                    i15 = i20;
                    iArr = iArr2;
                    i11 = length;
                    AbstractC6131b0.m10407z(iArr[i18], (List) unsafe.getObject(obj, j8), c6112j, true);
                    i19 = i14;
                    i20 = i15;
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
                case 39:
                    i14 = i19;
                    i15 = i20;
                    iArr = iArr2;
                    i11 = length;
                    AbstractC6131b0.m10400s(iArr[i18], (List) unsafe.getObject(obj, j8), c6112j, true);
                    i19 = i14;
                    i20 = i15;
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
                case 40:
                    i14 = i19;
                    i15 = i20;
                    iArr = iArr2;
                    i11 = length;
                    AbstractC6131b0.m10398q(iArr[i18], (List) unsafe.getObject(obj, j8), c6112j, true);
                    i19 = i14;
                    i20 = i15;
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
                case 41:
                    i14 = i19;
                    i15 = i20;
                    iArr = iArr2;
                    i11 = length;
                    AbstractC6131b0.m10397p(iArr[i18], (List) unsafe.getObject(obj, j8), c6112j, true);
                    i19 = i14;
                    i20 = i15;
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
                case 42:
                    i14 = i19;
                    i15 = i20;
                    iArr = iArr2;
                    i11 = length;
                    AbstractC6131b0.m10394m(iArr[i18], (List) unsafe.getObject(obj, j8), c6112j, true);
                    i19 = i14;
                    i20 = i15;
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
                case 43:
                    i14 = i19;
                    i15 = i20;
                    iArr = iArr2;
                    i11 = length;
                    AbstractC6131b0.m10406y(iArr[i18], (List) unsafe.getObject(obj, j8), c6112j, true);
                    i19 = i14;
                    i20 = i15;
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
                case 44:
                    i14 = i19;
                    i15 = i20;
                    iArr = iArr2;
                    i11 = length;
                    AbstractC6131b0.m10396o(iArr[i18], (List) unsafe.getObject(obj, j8), c6112j, true);
                    i19 = i14;
                    i20 = i15;
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
                case 45:
                    i14 = i19;
                    i15 = i20;
                    iArr = iArr2;
                    i11 = length;
                    AbstractC6131b0.m10402u(iArr[i18], (List) unsafe.getObject(obj, j8), c6112j, true);
                    i19 = i14;
                    i20 = i15;
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
                case 46:
                    i14 = i19;
                    i15 = i20;
                    iArr = iArr2;
                    i11 = length;
                    AbstractC6131b0.m10403v(iArr[i18], (List) unsafe.getObject(obj, j8), c6112j, true);
                    i19 = i14;
                    i20 = i15;
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
                case 47:
                    i14 = i19;
                    i15 = i20;
                    iArr = iArr2;
                    i11 = length;
                    AbstractC6131b0.m10404w(iArr[i18], (List) unsafe.getObject(obj, j8), c6112j, true);
                    i19 = i14;
                    i20 = i15;
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
                case AbstractC12295c.f51961f /* 48 */:
                    i14 = i19;
                    i15 = i20;
                    iArr = iArr2;
                    i11 = length;
                    AbstractC6131b0.m10405x(iArr[i18], (List) unsafe.getObject(obj, j8), c6112j, true);
                    i19 = i14;
                    i20 = i15;
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
                case 49:
                    i14 = i19;
                    i15 = i20;
                    iArr = iArr2;
                    i11 = length;
                    int i33 = iArr[i18];
                    List list4 = (List) unsafe.getObject(obj, j8);
                    InterfaceC6129a0 m10361m2 = c6119q.m10361m(i18);
                    Class cls4 = AbstractC6131b0.f24669a;
                    if (list4 != null && !list4.isEmpty()) {
                        c6112j.getClass();
                        for (int i34 = 0; i34 < list4.size(); i34++) {
                            c6112j.m10323a(i33, list4.get(i34), m10361m2);
                        }
                    }
                    i19 = i14;
                    i20 = i15;
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
                    break;
                case 50:
                    Object object2 = unsafe.getObject(obj, j8);
                    if (object2 != null) {
                        Object obj2 = c6119q.f24641b[(i18 / 3) * 2];
                        c6119q.f24652m.getClass();
                        C6491A c6491a = ((C6113K) obj2).f24632a;
                        C6150l c6150l4 = (C6150l) c6112j.f24631a;
                        c6150l4.getClass();
                        Iterator it = ((C6114L) object2).entrySet().iterator();
                        while (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            c6150l4.m10511m0(i21, i24);
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            int i35 = C6162r.f24739c;
                            int m10487T = C6150l.m10487T(i8);
                            int i36 = i19;
                            C6167t0 c6167t0 = EnumC6173w0.f24753p;
                            int i37 = i20;
                            C6165s0 c6165s0 = (C6165s0) c6491a.f26214n;
                            if (c6165s0 == c6167t0) {
                                m10487T *= 2;
                            }
                            Iterator it2 = it;
                            int[] iArr3 = iArr2;
                            switch (c6165s0.ordinal()) {
                                case 0:
                                    i16 = length;
                                    ((Double) key).getClass();
                                    m10489V = 8;
                                    int i38 = m10489V + m10487T;
                                    int m10487T2 = C6150l.m10487T(2);
                                    c6169u0 = (C6169u0) c6491a.f26215o;
                                    if (c6169u0 == c6167t0) {
                                        m10487T2 *= 2;
                                    }
                                    switch (c6169u0.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            m10489V2 = 8;
                                            c6150l4.m10513o0(m10489V2 + m10487T2 + i38);
                                            Object key2 = entry.getKey();
                                            Object value2 = entry.getValue();
                                            C6162r.m10542b(c6150l4, c6165s0, 1, key2);
                                            i24 = 2;
                                            C6162r.m10542b(c6150l4, c6169u0, 2, value2);
                                            i19 = i36;
                                            i20 = i37;
                                            length = i16;
                                            it = it2;
                                            iArr2 = iArr3;
                                            i8 = 1;
                                        case 1:
                                            ((Float) value).getClass();
                                            m10489V2 = 4;
                                            c6150l4.m10513o0(m10489V2 + m10487T2 + i38);
                                            Object key22 = entry.getKey();
                                            Object value22 = entry.getValue();
                                            C6162r.m10542b(c6150l4, c6165s0, 1, key22);
                                            i24 = 2;
                                            C6162r.m10542b(c6150l4, c6169u0, 2, value22);
                                            i19 = i36;
                                            i20 = i37;
                                            length = i16;
                                            it = it2;
                                            iArr2 = iArr3;
                                            i8 = 1;
                                        case 2:
                                            m10489V2 = C6150l.m10489V(((Long) value).longValue());
                                            c6150l4.m10513o0(m10489V2 + m10487T2 + i38);
                                            Object key222 = entry.getKey();
                                            Object value222 = entry.getValue();
                                            C6162r.m10542b(c6150l4, c6165s0, 1, key222);
                                            i24 = 2;
                                            C6162r.m10542b(c6150l4, c6169u0, 2, value222);
                                            i19 = i36;
                                            i20 = i37;
                                            length = i16;
                                            it = it2;
                                            iArr2 = iArr3;
                                            i8 = 1;
                                        case 3:
                                            m10489V2 = C6150l.m10489V(((Long) value).longValue());
                                            c6150l4.m10513o0(m10489V2 + m10487T2 + i38);
                                            Object key2222 = entry.getKey();
                                            Object value2222 = entry.getValue();
                                            C6162r.m10542b(c6150l4, c6165s0, 1, key2222);
                                            i24 = 2;
                                            C6162r.m10542b(c6150l4, c6169u0, 2, value2222);
                                            i19 = i36;
                                            i20 = i37;
                                            length = i16;
                                            it = it2;
                                            iArr2 = iArr3;
                                            i8 = 1;
                                        case 4:
                                            m10489V2 = C6150l.m10489V(((Integer) value).intValue());
                                            c6150l4.m10513o0(m10489V2 + m10487T2 + i38);
                                            Object key22222 = entry.getKey();
                                            Object value22222 = entry.getValue();
                                            C6162r.m10542b(c6150l4, c6165s0, 1, key22222);
                                            i24 = 2;
                                            C6162r.m10542b(c6150l4, c6169u0, 2, value22222);
                                            i19 = i36;
                                            i20 = i37;
                                            length = i16;
                                            it = it2;
                                            iArr2 = iArr3;
                                            i8 = 1;
                                        case 5:
                                            ((Long) value).getClass();
                                            m10489V2 = 8;
                                            c6150l4.m10513o0(m10489V2 + m10487T2 + i38);
                                            Object key222222 = entry.getKey();
                                            Object value222222 = entry.getValue();
                                            C6162r.m10542b(c6150l4, c6165s0, 1, key222222);
                                            i24 = 2;
                                            C6162r.m10542b(c6150l4, c6169u0, 2, value222222);
                                            i19 = i36;
                                            i20 = i37;
                                            length = i16;
                                            it = it2;
                                            iArr2 = iArr3;
                                            i8 = 1;
                                        case 6:
                                            ((Integer) value).getClass();
                                            m10489V2 = 4;
                                            c6150l4.m10513o0(m10489V2 + m10487T2 + i38);
                                            Object key2222222 = entry.getKey();
                                            Object value2222222 = entry.getValue();
                                            C6162r.m10542b(c6150l4, c6165s0, 1, key2222222);
                                            i24 = 2;
                                            C6162r.m10542b(c6150l4, c6169u0, 2, value2222222);
                                            i19 = i36;
                                            i20 = i37;
                                            length = i16;
                                            it = it2;
                                            iArr2 = iArr3;
                                            i8 = 1;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            m10489V2 = 1;
                                            c6150l4.m10513o0(m10489V2 + m10487T2 + i38);
                                            Object key22222222 = entry.getKey();
                                            Object value22222222 = entry.getValue();
                                            C6162r.m10542b(c6150l4, c6165s0, 1, key22222222);
                                            i24 = 2;
                                            C6162r.m10542b(c6150l4, c6169u0, 2, value22222222);
                                            i19 = i36;
                                            i20 = i37;
                                            length = i16;
                                            it = it2;
                                            iArr2 = iArr3;
                                            i8 = 1;
                                        case 8:
                                            m10489V2 = value instanceof C6140g ? C6150l.m10485R((C6140g) value) : C6150l.m10486S((String) value);
                                            c6150l4.m10513o0(m10489V2 + m10487T2 + i38);
                                            Object key222222222 = entry.getKey();
                                            Object value222222222 = entry.getValue();
                                            C6162r.m10542b(c6150l4, c6165s0, 1, key222222222);
                                            i24 = 2;
                                            C6162r.m10542b(c6150l4, c6169u0, 2, value222222222);
                                            i19 = i36;
                                            i20 = i37;
                                            length = i16;
                                            it = it2;
                                            iArr2 = iArr3;
                                            i8 = 1;
                                        case 9:
                                            m10489V2 = ((AbstractC6174x) ((AbstractC6128a) value)).mo10377a(null);
                                            c6150l4.m10513o0(m10489V2 + m10487T2 + i38);
                                            Object key2222222222 = entry.getKey();
                                            Object value2222222222 = entry.getValue();
                                            C6162r.m10542b(c6150l4, c6165s0, 1, key2222222222);
                                            i24 = 2;
                                            C6162r.m10542b(c6150l4, c6169u0, 2, value2222222222);
                                            i19 = i36;
                                            i20 = i37;
                                            length = i16;
                                            it = it2;
                                            iArr2 = iArr3;
                                            i8 = 1;
                                        case 10:
                                            mo10377a2 = ((AbstractC6174x) ((AbstractC6128a) value)).mo10377a(null);
                                            m10488U2 = C6150l.m10488U(mo10377a2);
                                            m10489V2 = mo10377a2 + m10488U2;
                                            c6150l4.m10513o0(m10489V2 + m10487T2 + i38);
                                            Object key22222222222 = entry.getKey();
                                            Object value22222222222 = entry.getValue();
                                            C6162r.m10542b(c6150l4, c6165s0, 1, key22222222222);
                                            i24 = 2;
                                            C6162r.m10542b(c6150l4, c6169u0, 2, value22222222222);
                                            i19 = i36;
                                            i20 = i37;
                                            length = i16;
                                            it = it2;
                                            iArr2 = iArr3;
                                            i8 = 1;
                                        case 11:
                                            if (value instanceof C6140g) {
                                                m10489V2 = C6150l.m10485R((C6140g) value);
                                                c6150l4.m10513o0(m10489V2 + m10487T2 + i38);
                                                Object key222222222222 = entry.getKey();
                                                Object value222222222222 = entry.getValue();
                                                C6162r.m10542b(c6150l4, c6165s0, 1, key222222222222);
                                                i24 = 2;
                                                C6162r.m10542b(c6150l4, c6169u0, 2, value222222222222);
                                                i19 = i36;
                                                i20 = i37;
                                                length = i16;
                                                it = it2;
                                                iArr2 = iArr3;
                                                i8 = 1;
                                            } else {
                                                mo10377a2 = ((byte[]) value).length;
                                                m10488U2 = C6150l.m10488U(mo10377a2);
                                                m10489V2 = mo10377a2 + m10488U2;
                                                c6150l4.m10513o0(m10489V2 + m10487T2 + i38);
                                                Object key2222222222222 = entry.getKey();
                                                Object value2222222222222 = entry.getValue();
                                                C6162r.m10542b(c6150l4, c6165s0, 1, key2222222222222);
                                                i24 = 2;
                                                C6162r.m10542b(c6150l4, c6169u0, 2, value2222222222222);
                                                i19 = i36;
                                                i20 = i37;
                                                length = i16;
                                                it = it2;
                                                iArr2 = iArr3;
                                                i8 = 1;
                                            }
                                        case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                                            m10489V2 = C6150l.m10488U(((Integer) value).intValue());
                                            c6150l4.m10513o0(m10489V2 + m10487T2 + i38);
                                            Object key22222222222222 = entry.getKey();
                                            Object value22222222222222 = entry.getValue();
                                            C6162r.m10542b(c6150l4, c6165s0, 1, key22222222222222);
                                            i24 = 2;
                                            C6162r.m10542b(c6150l4, c6169u0, 2, value22222222222222);
                                            i19 = i36;
                                            i20 = i37;
                                            length = i16;
                                            it = it2;
                                            iArr2 = iArr3;
                                            i8 = 1;
                                        case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                                            m10489V2 = C6150l.m10489V(((Integer) value).intValue());
                                            c6150l4.m10513o0(m10489V2 + m10487T2 + i38);
                                            Object key222222222222222 = entry.getKey();
                                            Object value222222222222222 = entry.getValue();
                                            C6162r.m10542b(c6150l4, c6165s0, 1, key222222222222222);
                                            i24 = 2;
                                            C6162r.m10542b(c6150l4, c6169u0, 2, value222222222222222);
                                            i19 = i36;
                                            i20 = i37;
                                            length = i16;
                                            it = it2;
                                            iArr2 = iArr3;
                                            i8 = 1;
                                        case UrlRequest.Status.READING_RESPONSE /* 14 */:
                                            ((Integer) value).getClass();
                                            m10489V2 = 4;
                                            c6150l4.m10513o0(m10489V2 + m10487T2 + i38);
                                            Object key2222222222222222 = entry.getKey();
                                            Object value2222222222222222 = entry.getValue();
                                            C6162r.m10542b(c6150l4, c6165s0, 1, key2222222222222222);
                                            i24 = 2;
                                            C6162r.m10542b(c6150l4, c6169u0, 2, value2222222222222222);
                                            i19 = i36;
                                            i20 = i37;
                                            length = i16;
                                            it = it2;
                                            iArr2 = iArr3;
                                            i8 = 1;
                                        case AbstractC12295c.f51960e /* 15 */:
                                            ((Long) value).getClass();
                                            m10489V2 = 8;
                                            c6150l4.m10513o0(m10489V2 + m10487T2 + i38);
                                            Object key22222222222222222 = entry.getKey();
                                            Object value22222222222222222 = entry.getValue();
                                            C6162r.m10542b(c6150l4, c6165s0, 1, key22222222222222222);
                                            i24 = 2;
                                            C6162r.m10542b(c6150l4, c6169u0, 2, value22222222222222222);
                                            i19 = i36;
                                            i20 = i37;
                                            length = i16;
                                            it = it2;
                                            iArr2 = iArr3;
                                            i8 = 1;
                                        case 16:
                                            int intValue = ((Integer) value).intValue();
                                            m10489V2 = C6150l.m10488U((intValue >> 31) ^ (intValue << 1));
                                            c6150l4.m10513o0(m10489V2 + m10487T2 + i38);
                                            Object key222222222222222222 = entry.getKey();
                                            Object value222222222222222222 = entry.getValue();
                                            C6162r.m10542b(c6150l4, c6165s0, 1, key222222222222222222);
                                            i24 = 2;
                                            C6162r.m10542b(c6150l4, c6169u0, 2, value222222222222222222);
                                            i19 = i36;
                                            i20 = i37;
                                            length = i16;
                                            it = it2;
                                            iArr2 = iArr3;
                                            i8 = 1;
                                        case 17:
                                            long longValue = ((Long) value).longValue();
                                            m10489V2 = C6150l.m10489V((longValue << i8) ^ (longValue >> 63));
                                            c6150l4.m10513o0(m10489V2 + m10487T2 + i38);
                                            Object key2222222222222222222 = entry.getKey();
                                            Object value2222222222222222222 = entry.getValue();
                                            C6162r.m10542b(c6150l4, c6165s0, 1, key2222222222222222222);
                                            i24 = 2;
                                            C6162r.m10542b(c6150l4, c6169u0, 2, value2222222222222222222);
                                            i19 = i36;
                                            i20 = i37;
                                            length = i16;
                                            it = it2;
                                            iArr2 = iArr3;
                                            i8 = 1;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                case 1:
                                    i16 = length;
                                    ((Float) key).getClass();
                                    m10489V = 4;
                                    int i382 = m10489V + m10487T;
                                    int m10487T22 = C6150l.m10487T(2);
                                    c6169u0 = (C6169u0) c6491a.f26215o;
                                    if (c6169u0 == c6167t0) {
                                    }
                                    switch (c6169u0.ordinal()) {
                                    }
                                case 2:
                                    i16 = length;
                                    m10489V = C6150l.m10489V(((Long) key).longValue());
                                    int i3822 = m10489V + m10487T;
                                    int m10487T222 = C6150l.m10487T(2);
                                    c6169u0 = (C6169u0) c6491a.f26215o;
                                    if (c6169u0 == c6167t0) {
                                    }
                                    switch (c6169u0.ordinal()) {
                                    }
                                case 3:
                                    i16 = length;
                                    m10489V = C6150l.m10489V(((Long) key).longValue());
                                    int i38222 = m10489V + m10487T;
                                    int m10487T2222 = C6150l.m10487T(2);
                                    c6169u0 = (C6169u0) c6491a.f26215o;
                                    if (c6169u0 == c6167t0) {
                                    }
                                    switch (c6169u0.ordinal()) {
                                    }
                                case 4:
                                    i16 = length;
                                    m10489V = C6150l.m10489V(((Integer) key).intValue());
                                    int i382222 = m10489V + m10487T;
                                    int m10487T22222 = C6150l.m10487T(2);
                                    c6169u0 = (C6169u0) c6491a.f26215o;
                                    if (c6169u0 == c6167t0) {
                                    }
                                    switch (c6169u0.ordinal()) {
                                    }
                                case 5:
                                    i16 = length;
                                    ((Long) key).getClass();
                                    m10489V = 8;
                                    int i3822222 = m10489V + m10487T;
                                    int m10487T222222 = C6150l.m10487T(2);
                                    c6169u0 = (C6169u0) c6491a.f26215o;
                                    if (c6169u0 == c6167t0) {
                                    }
                                    switch (c6169u0.ordinal()) {
                                    }
                                case 6:
                                    i16 = length;
                                    ((Integer) key).getClass();
                                    m10489V = 4;
                                    int i38222222 = m10489V + m10487T;
                                    int m10487T2222222 = C6150l.m10487T(2);
                                    c6169u0 = (C6169u0) c6491a.f26215o;
                                    if (c6169u0 == c6167t0) {
                                    }
                                    switch (c6169u0.ordinal()) {
                                    }
                                case 7:
                                    i16 = length;
                                    ((Boolean) key).getClass();
                                    m10489V = 1;
                                    int i382222222 = m10489V + m10487T;
                                    int m10487T22222222 = C6150l.m10487T(2);
                                    c6169u0 = (C6169u0) c6491a.f26215o;
                                    if (c6169u0 == c6167t0) {
                                    }
                                    switch (c6169u0.ordinal()) {
                                    }
                                case 8:
                                    i16 = length;
                                    m10489V = key instanceof C6140g ? C6150l.m10485R((C6140g) key) : C6150l.m10486S((String) key);
                                    int i3822222222 = m10489V + m10487T;
                                    int m10487T222222222 = C6150l.m10487T(2);
                                    c6169u0 = (C6169u0) c6491a.f26215o;
                                    if (c6169u0 == c6167t0) {
                                    }
                                    switch (c6169u0.ordinal()) {
                                    }
                                case 9:
                                    i16 = length;
                                    mo10377a = ((AbstractC6174x) ((AbstractC6128a) key)).mo10377a(null);
                                    m10489V = mo10377a;
                                    int i38222222222 = m10489V + m10487T;
                                    int m10487T2222222222 = C6150l.m10487T(2);
                                    c6169u0 = (C6169u0) c6491a.f26215o;
                                    if (c6169u0 == c6167t0) {
                                    }
                                    switch (c6169u0.ordinal()) {
                                    }
                                case 10:
                                    i16 = length;
                                    int mo10377a3 = ((AbstractC6174x) ((AbstractC6128a) key)).mo10377a(null);
                                    mo10377a = mo10377a3 + C6150l.m10488U(mo10377a3);
                                    m10489V = mo10377a;
                                    int i382222222222 = m10489V + m10487T;
                                    int m10487T22222222222 = C6150l.m10487T(2);
                                    c6169u0 = (C6169u0) c6491a.f26215o;
                                    if (c6169u0 == c6167t0) {
                                    }
                                    switch (c6169u0.ordinal()) {
                                    }
                                case 11:
                                    i16 = length;
                                    if (key instanceof C6140g) {
                                        m10489V = C6150l.m10485R((C6140g) key);
                                    } else {
                                        int length2 = ((byte[]) key).length;
                                        m10489V = length2 + C6150l.m10488U(length2);
                                    }
                                    int i3822222222222 = m10489V + m10487T;
                                    int m10487T222222222222 = C6150l.m10487T(2);
                                    c6169u0 = (C6169u0) c6491a.f26215o;
                                    if (c6169u0 == c6167t0) {
                                    }
                                    switch (c6169u0.ordinal()) {
                                    }
                                case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                                    i16 = length;
                                    m10489V = C6150l.m10488U(((Integer) key).intValue());
                                    int i38222222222222 = m10489V + m10487T;
                                    int m10487T2222222222222 = C6150l.m10487T(2);
                                    c6169u0 = (C6169u0) c6491a.f26215o;
                                    if (c6169u0 == c6167t0) {
                                    }
                                    switch (c6169u0.ordinal()) {
                                    }
                                case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                                    i16 = length;
                                    m10489V = C6150l.m10489V(((Integer) key).intValue());
                                    int i382222222222222 = m10489V + m10487T;
                                    int m10487T22222222222222 = C6150l.m10487T(2);
                                    c6169u0 = (C6169u0) c6491a.f26215o;
                                    if (c6169u0 == c6167t0) {
                                    }
                                    switch (c6169u0.ordinal()) {
                                    }
                                case UrlRequest.Status.READING_RESPONSE /* 14 */:
                                    ((Integer) key).getClass();
                                    i16 = length;
                                    m10489V = 4;
                                    int i3822222222222222 = m10489V + m10487T;
                                    int m10487T222222222222222 = C6150l.m10487T(2);
                                    c6169u0 = (C6169u0) c6491a.f26215o;
                                    if (c6169u0 == c6167t0) {
                                    }
                                    switch (c6169u0.ordinal()) {
                                    }
                                case AbstractC12295c.f51960e /* 15 */:
                                    ((Long) key).getClass();
                                    i16 = length;
                                    m10489V = 8;
                                    int i38222222222222222 = m10489V + m10487T;
                                    int m10487T2222222222222222 = C6150l.m10487T(2);
                                    c6169u0 = (C6169u0) c6491a.f26215o;
                                    if (c6169u0 == c6167t0) {
                                    }
                                    switch (c6169u0.ordinal()) {
                                    }
                                case 16:
                                    int intValue2 = ((Integer) key).intValue();
                                    m10488U = C6150l.m10488U((intValue2 << 1) ^ (intValue2 >> 31));
                                    i16 = length;
                                    m10489V = m10488U;
                                    int i382222222222222222 = m10489V + m10487T;
                                    int m10487T22222222222222222 = C6150l.m10487T(2);
                                    c6169u0 = (C6169u0) c6491a.f26215o;
                                    if (c6169u0 == c6167t0) {
                                    }
                                    switch (c6169u0.ordinal()) {
                                    }
                                case 17:
                                    long longValue2 = ((Long) key).longValue();
                                    m10488U = C6150l.m10489V((longValue2 << i8) ^ (longValue2 >> 63));
                                    i16 = length;
                                    m10489V = m10488U;
                                    int i3822222222222222222 = m10489V + m10487T;
                                    int m10487T222222222222222222 = C6150l.m10487T(2);
                                    c6169u0 = (C6169u0) c6491a.f26215o;
                                    if (c6169u0 == c6167t0) {
                                    }
                                    switch (c6169u0.ordinal()) {
                                    }
                                default:
                                    throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                            }
                        }
                    }
                    i14 = i19;
                    i15 = i20;
                    iArr = iArr2;
                    i11 = length;
                    i19 = i14;
                    i20 = i15;
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
                case 51:
                    if (c6119q.m10364q(i21, obj, i18)) {
                        double doubleValue = ((Double) AbstractC6157o0.f24731c.m10521h(j8, obj)).doubleValue();
                        C6150l c6150l5 = (C6150l) c6112j.f24631a;
                        c6150l5.getClass();
                        c6150l5.m10504f0(i21, Double.doubleToRawLongBits(doubleValue));
                    }
                    iArr = iArr2;
                    i11 = length;
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
                case 52:
                    if (c6119q.m10364q(i21, obj, i18)) {
                        float floatValue = ((Float) AbstractC6157o0.f24731c.m10521h(j8, obj)).floatValue();
                        C6150l c6150l6 = (C6150l) c6112j.f24631a;
                        c6150l6.getClass();
                        c6150l6.m10502d0(i21, Float.floatToRawIntBits(floatValue));
                    }
                    iArr = iArr2;
                    i11 = length;
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
                case 53:
                    if (c6119q.m10364q(i21, obj, i18)) {
                        ((C6150l) c6112j.f24631a).m10514p0(i21, m10331A(j8, obj));
                    }
                    iArr = iArr2;
                    i11 = length;
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
                case 54:
                    if (c6119q.m10364q(i21, obj, i18)) {
                        ((C6150l) c6112j.f24631a).m10514p0(i21, m10331A(j8, obj));
                    }
                    iArr = iArr2;
                    i11 = length;
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
                case 55:
                    if (c6119q.m10364q(i21, obj, i18)) {
                        ((C6150l) c6112j.f24631a).m10506h0(i21, m10337z(j8, obj));
                    }
                    iArr = iArr2;
                    i11 = length;
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
                case 56:
                    if (c6119q.m10364q(i21, obj, i18)) {
                        ((C6150l) c6112j.f24631a).m10504f0(i21, m10331A(j8, obj));
                    }
                    iArr = iArr2;
                    i11 = length;
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
                case 57:
                    if (c6119q.m10364q(i21, obj, i18)) {
                        ((C6150l) c6112j.f24631a).m10502d0(i21, m10337z(j8, obj));
                    }
                    iArr = iArr2;
                    i11 = length;
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
                case 58:
                    if (c6119q.m10364q(i21, obj, i18)) {
                        ((C6150l) c6112j.f24631a).m10499a0(i21, ((Boolean) AbstractC6157o0.f24731c.m10521h(j8, obj)).booleanValue());
                    }
                    iArr = iArr2;
                    i11 = length;
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
                case 59:
                    if (c6119q.m10364q(i21, obj, i18)) {
                        Object object3 = unsafe.getObject(obj, j8);
                        if (object3 instanceof String) {
                            ((C6150l) c6112j.f24631a).m10509k0(i21, (String) object3);
                        } else {
                            ((C6150l) c6112j.f24631a).m10500b0(i21, (C6140g) object3);
                        }
                    }
                    iArr = iArr2;
                    i11 = length;
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
                case 60:
                    if (c6119q.m10364q(i21, obj, i18)) {
                        ((C6150l) c6112j.f24631a).m10508j0(i21, (AbstractC6128a) unsafe.getObject(obj, j8), c6119q.m10361m(i18));
                    }
                    iArr = iArr2;
                    i11 = length;
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
                case 61:
                    if (c6119q.m10364q(i21, obj, i18)) {
                        ((C6150l) c6112j.f24631a).m10500b0(i21, (C6140g) unsafe.getObject(obj, j8));
                    }
                    iArr = iArr2;
                    i11 = length;
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
                case 62:
                    if (c6119q.m10364q(i21, obj, i18)) {
                        ((C6150l) c6112j.f24631a).m10512n0(i21, m10337z(j8, obj));
                    }
                    iArr = iArr2;
                    i11 = length;
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
                case 63:
                    if (c6119q.m10364q(i21, obj, i18)) {
                        ((C6150l) c6112j.f24631a).m10506h0(i21, m10337z(j8, obj));
                    }
                    iArr = iArr2;
                    i11 = length;
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
                case 64:
                    if (c6119q.m10364q(i21, obj, i18)) {
                        ((C6150l) c6112j.f24631a).m10502d0(i21, m10337z(j8, obj));
                    }
                    iArr = iArr2;
                    i11 = length;
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
                case 65:
                    if (c6119q.m10364q(i21, obj, i18)) {
                        ((C6150l) c6112j.f24631a).m10504f0(i21, m10331A(j8, obj));
                    }
                    iArr = iArr2;
                    i11 = length;
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
                case 66:
                    if (c6119q.m10364q(i21, obj, i18)) {
                        int m10337z = m10337z(j8, obj);
                        ((C6150l) c6112j.f24631a).m10512n0(i21, (m10337z >> 31) ^ (m10337z << 1));
                    }
                    iArr = iArr2;
                    i11 = length;
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
                case 67:
                    if (c6119q.m10364q(i21, obj, i18)) {
                        long m10331A = m10331A(j8, obj);
                        ((C6150l) c6112j.f24631a).m10514p0(i21, (m10331A << i8) ^ (m10331A >> 63));
                    }
                    iArr = iArr2;
                    i11 = length;
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
                case 68:
                    if (c6119q.m10364q(i21, obj, i18)) {
                        c6112j.m10323a(i21, unsafe.getObject(obj, j8), c6119q.m10361m(i18));
                    }
                    iArr = iArr2;
                    i11 = length;
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
                default:
                    iArr = iArr2;
                    i11 = length;
                    i18 += 3;
                    length = i11;
                    iArr2 = iArr;
                    i17 = 1048575;
            }
        }
        c6119q.f24651l.getClass();
        ((AbstractC6174x) obj).unknownFields.m10428d(c6112j);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // androidx.datastore.preferences.protobuf.InterfaceC6129a0
    /* renamed from: a */
    public final void mo10349a(Object obj, Object obj2) {
        Object obj3;
        if (!m10334p(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: " + obj);
        }
        obj2.getClass();
        int i8 = 0;
        while (true) {
            int[] iArr = this.f24640a;
            if (i8 >= iArr.length) {
                AbstractC6131b0.m10392k(this.f24651l, obj, obj2);
                return;
            }
            int m10347M = m10347M(i8);
            long j8 = 1048575 & m10347M;
            int i9 = iArr[i8];
            switch (m10333L(m10347M)) {
                case 0:
                    if (m10362n(i8, obj2)) {
                        AbstractC6155n0 abstractC6155n0 = AbstractC6157o0.f24731c;
                        obj3 = obj;
                        abstractC6155n0.mo10481l(obj3, j8, abstractC6155n0.mo10477d(j8, obj2));
                        m10343H(i8, obj3);
                        break;
                    }
                    obj3 = obj;
                    break;
                case 1:
                    if (m10362n(i8, obj2)) {
                        AbstractC6155n0 abstractC6155n02 = AbstractC6157o0.f24731c;
                        abstractC6155n02.mo10482m(obj, j8, abstractC6155n02.mo10478e(j8, obj2));
                        m10343H(i8, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (m10362n(i8, obj2)) {
                        AbstractC6157o0.m10540n(obj, j8, AbstractC6157o0.f24731c.m10520g(j8, obj2));
                        m10343H(i8, obj);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (m10362n(i8, obj2)) {
                        AbstractC6157o0.m10540n(obj, j8, AbstractC6157o0.f24731c.m10520g(j8, obj2));
                        m10343H(i8, obj);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (m10362n(i8, obj2)) {
                        AbstractC6157o0.m10539m(j8, obj, AbstractC6157o0.f24731c.m10519f(j8, obj2));
                        m10343H(i8, obj);
                    }
                    obj3 = obj;
                    break;
                case 5:
                    if (m10362n(i8, obj2)) {
                        AbstractC6157o0.m10540n(obj, j8, AbstractC6157o0.f24731c.m10520g(j8, obj2));
                        m10343H(i8, obj);
                    }
                    obj3 = obj;
                    break;
                case 6:
                    if (m10362n(i8, obj2)) {
                        AbstractC6157o0.m10539m(j8, obj, AbstractC6157o0.f24731c.m10519f(j8, obj2));
                        m10343H(i8, obj);
                    }
                    obj3 = obj;
                    break;
                case 7:
                    if (m10362n(i8, obj2)) {
                        AbstractC6155n0 abstractC6155n03 = AbstractC6157o0.f24731c;
                        abstractC6155n03.mo10479j(obj, j8, abstractC6155n03.mo10476c(j8, obj2));
                        m10343H(i8, obj);
                    }
                    obj3 = obj;
                    break;
                case 8:
                    if (m10362n(i8, obj2)) {
                        AbstractC6157o0.m10541o(j8, obj, AbstractC6157o0.f24731c.m10521h(j8, obj2));
                        m10343H(i8, obj);
                    }
                    obj3 = obj;
                    break;
                case 9:
                    m10367t(obj, i8, obj2);
                    obj3 = obj;
                    break;
                case 10:
                    if (m10362n(i8, obj2)) {
                        AbstractC6157o0.m10541o(j8, obj, AbstractC6157o0.f24731c.m10521h(j8, obj2));
                        m10343H(i8, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (m10362n(i8, obj2)) {
                        AbstractC6157o0.m10539m(j8, obj, AbstractC6157o0.f24731c.m10519f(j8, obj2));
                        m10343H(i8, obj);
                    }
                    obj3 = obj;
                    break;
                case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                    if (m10362n(i8, obj2)) {
                        AbstractC6157o0.m10539m(j8, obj, AbstractC6157o0.f24731c.m10519f(j8, obj2));
                        m10343H(i8, obj);
                    }
                    obj3 = obj;
                    break;
                case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                    if (m10362n(i8, obj2)) {
                        AbstractC6157o0.m10539m(j8, obj, AbstractC6157o0.f24731c.m10519f(j8, obj2));
                        m10343H(i8, obj);
                    }
                    obj3 = obj;
                    break;
                case UrlRequest.Status.READING_RESPONSE /* 14 */:
                    if (m10362n(i8, obj2)) {
                        AbstractC6157o0.m10540n(obj, j8, AbstractC6157o0.f24731c.m10520g(j8, obj2));
                        m10343H(i8, obj);
                    }
                    obj3 = obj;
                    break;
                case AbstractC12295c.f51960e /* 15 */:
                    if (m10362n(i8, obj2)) {
                        AbstractC6157o0.m10539m(j8, obj, AbstractC6157o0.f24731c.m10519f(j8, obj2));
                        m10343H(i8, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (m10362n(i8, obj2)) {
                        AbstractC6157o0.m10540n(obj, j8, AbstractC6157o0.f24731c.m10520g(j8, obj2));
                        m10343H(i8, obj);
                    }
                    obj3 = obj;
                    break;
                case 17:
                    m10367t(obj, i8, obj2);
                    obj3 = obj;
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
                    this.f24650k.getClass();
                    AbstractC6155n0 abstractC6155n04 = AbstractC6157o0.f24731c;
                    InterfaceC6177z interfaceC6177z = (InterfaceC6177z) abstractC6155n04.m10521h(j8, obj);
                    InterfaceC6177z interfaceC6177z2 = (InterfaceC6177z) abstractC6155n04.m10521h(j8, obj2);
                    int size = interfaceC6177z.size();
                    int size2 = interfaceC6177z2.size();
                    if (size > 0 && size2 > 0) {
                        if (!((AbstractC6130b) interfaceC6177z).m10380b()) {
                            interfaceC6177z = ((C6126Y) interfaceC6177z).m10375l(size2 + size);
                        }
                        interfaceC6177z.addAll(interfaceC6177z2);
                    }
                    if (size > 0) {
                        interfaceC6177z2 = interfaceC6177z;
                    }
                    AbstractC6157o0.m10541o(j8, obj, interfaceC6177z2);
                    obj3 = obj;
                    break;
                case 50:
                    Class cls = AbstractC6131b0.f24669a;
                    AbstractC6155n0 abstractC6155n05 = AbstractC6157o0.f24731c;
                    Object m10521h = abstractC6155n05.m10521h(j8, obj);
                    Object m10521h2 = abstractC6155n05.m10521h(j8, obj2);
                    this.f24652m.getClass();
                    AbstractC6157o0.m10541o(j8, obj, C6115M.m10326a(m10521h, m10521h2));
                    obj3 = obj;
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
                    if (m10364q(i9, obj2, i8)) {
                        AbstractC6157o0.m10541o(j8, obj, AbstractC6157o0.f24731c.m10521h(j8, obj2));
                        m10344I(i9, obj, i8);
                    }
                    obj3 = obj;
                    break;
                case 60:
                    m10368u(obj, i8, obj2);
                    obj3 = obj;
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (m10364q(i9, obj2, i8)) {
                        AbstractC6157o0.m10541o(j8, obj, AbstractC6157o0.f24731c.m10521h(j8, obj2));
                        m10344I(i9, obj, i8);
                    }
                    obj3 = obj;
                    break;
                case 68:
                    m10368u(obj, i8, obj2);
                    obj3 = obj;
                    break;
                default:
                    obj3 = obj;
                    break;
            }
            i8 += 3;
            obj = obj3;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC6129a0
    /* renamed from: b */
    public final void mo10350b(Object obj, C6112J c6112j) {
        c6112j.getClass();
        m10348N(obj, c6112j);
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x0217, code lost:
    
        if (r4 != false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00df, code lost:
    
        if (r4 != false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00e1, code lost:
    
        r8 = 1231;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00e3, code lost:
    
        r3 = r8 + r3;
     */
    @Override // androidx.datastore.preferences.protobuf.InterfaceC6129a0
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int mo10351c(AbstractC6174x abstractC6174x) {
        int i8;
        int m10312b;
        int i9;
        int[] iArr = this.f24640a;
        int length = iArr.length;
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11 += 3) {
            int m10347M = m10347M(i11);
            int i12 = iArr[i11];
            long j8 = 1048575 & m10347M;
            int i13 = 1237;
            int i14 = 37;
            switch (m10333L(m10347M)) {
                case 0:
                    i8 = i10 * 53;
                    m10312b = AbstractC6103A.m10312b(Double.doubleToLongBits(AbstractC6157o0.f24731c.mo10477d(j8, abstractC6174x)));
                    i10 = m10312b + i8;
                    break;
                case 1:
                    i8 = i10 * 53;
                    m10312b = Float.floatToIntBits(AbstractC6157o0.f24731c.mo10478e(j8, abstractC6174x));
                    i10 = m10312b + i8;
                    break;
                case 2:
                    i8 = i10 * 53;
                    m10312b = AbstractC6103A.m10312b(AbstractC6157o0.f24731c.m10520g(j8, abstractC6174x));
                    i10 = m10312b + i8;
                    break;
                case 3:
                    i8 = i10 * 53;
                    m10312b = AbstractC6103A.m10312b(AbstractC6157o0.f24731c.m10520g(j8, abstractC6174x));
                    i10 = m10312b + i8;
                    break;
                case 4:
                    i8 = i10 * 53;
                    m10312b = AbstractC6157o0.f24731c.m10519f(j8, abstractC6174x);
                    i10 = m10312b + i8;
                    break;
                case 5:
                    i8 = i10 * 53;
                    m10312b = AbstractC6103A.m10312b(AbstractC6157o0.f24731c.m10520g(j8, abstractC6174x));
                    i10 = m10312b + i8;
                    break;
                case 6:
                    i8 = i10 * 53;
                    m10312b = AbstractC6157o0.f24731c.m10519f(j8, abstractC6174x);
                    i10 = m10312b + i8;
                    break;
                case 7:
                    i9 = i10 * 53;
                    boolean mo10476c = AbstractC6157o0.f24731c.mo10476c(j8, abstractC6174x);
                    Charset charset = AbstractC6103A.f24613a;
                    break;
                case 8:
                    i8 = i10 * 53;
                    m10312b = ((String) AbstractC6157o0.f24731c.m10521h(j8, abstractC6174x)).hashCode();
                    i10 = m10312b + i8;
                    break;
                case 9:
                    Object m10521h = AbstractC6157o0.f24731c.m10521h(j8, abstractC6174x);
                    if (m10521h != null) {
                        i14 = m10521h.hashCode();
                    }
                    i10 = (i10 * 53) + i14;
                    break;
                case 10:
                    i8 = i10 * 53;
                    m10312b = AbstractC6157o0.f24731c.m10521h(j8, abstractC6174x).hashCode();
                    i10 = m10312b + i8;
                    break;
                case 11:
                    i8 = i10 * 53;
                    m10312b = AbstractC6157o0.f24731c.m10519f(j8, abstractC6174x);
                    i10 = m10312b + i8;
                    break;
                case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                    i8 = i10 * 53;
                    m10312b = AbstractC6157o0.f24731c.m10519f(j8, abstractC6174x);
                    i10 = m10312b + i8;
                    break;
                case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                    i8 = i10 * 53;
                    m10312b = AbstractC6157o0.f24731c.m10519f(j8, abstractC6174x);
                    i10 = m10312b + i8;
                    break;
                case UrlRequest.Status.READING_RESPONSE /* 14 */:
                    i8 = i10 * 53;
                    m10312b = AbstractC6103A.m10312b(AbstractC6157o0.f24731c.m10520g(j8, abstractC6174x));
                    i10 = m10312b + i8;
                    break;
                case AbstractC12295c.f51960e /* 15 */:
                    i8 = i10 * 53;
                    m10312b = AbstractC6157o0.f24731c.m10519f(j8, abstractC6174x);
                    i10 = m10312b + i8;
                    break;
                case 16:
                    i8 = i10 * 53;
                    m10312b = AbstractC6103A.m10312b(AbstractC6157o0.f24731c.m10520g(j8, abstractC6174x));
                    i10 = m10312b + i8;
                    break;
                case 17:
                    Object m10521h2 = AbstractC6157o0.f24731c.m10521h(j8, abstractC6174x);
                    if (m10521h2 != null) {
                        i14 = m10521h2.hashCode();
                    }
                    i10 = (i10 * 53) + i14;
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
                    i8 = i10 * 53;
                    m10312b = AbstractC6157o0.f24731c.m10521h(j8, abstractC6174x).hashCode();
                    i10 = m10312b + i8;
                    break;
                case 50:
                    i8 = i10 * 53;
                    m10312b = AbstractC6157o0.f24731c.m10521h(j8, abstractC6174x).hashCode();
                    i10 = m10312b + i8;
                    break;
                case 51:
                    if (m10364q(i12, abstractC6174x, i11)) {
                        i8 = i10 * 53;
                        m10312b = AbstractC6103A.m10312b(Double.doubleToLongBits(((Double) AbstractC6157o0.f24731c.m10521h(j8, abstractC6174x)).doubleValue()));
                        i10 = m10312b + i8;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (m10364q(i12, abstractC6174x, i11)) {
                        i8 = i10 * 53;
                        m10312b = Float.floatToIntBits(((Float) AbstractC6157o0.f24731c.m10521h(j8, abstractC6174x)).floatValue());
                        i10 = m10312b + i8;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (m10364q(i12, abstractC6174x, i11)) {
                        i8 = i10 * 53;
                        m10312b = AbstractC6103A.m10312b(m10331A(j8, abstractC6174x));
                        i10 = m10312b + i8;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (m10364q(i12, abstractC6174x, i11)) {
                        i8 = i10 * 53;
                        m10312b = AbstractC6103A.m10312b(m10331A(j8, abstractC6174x));
                        i10 = m10312b + i8;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (m10364q(i12, abstractC6174x, i11)) {
                        i8 = i10 * 53;
                        m10312b = m10337z(j8, abstractC6174x);
                        i10 = m10312b + i8;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (m10364q(i12, abstractC6174x, i11)) {
                        i8 = i10 * 53;
                        m10312b = AbstractC6103A.m10312b(m10331A(j8, abstractC6174x));
                        i10 = m10312b + i8;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (m10364q(i12, abstractC6174x, i11)) {
                        i8 = i10 * 53;
                        m10312b = m10337z(j8, abstractC6174x);
                        i10 = m10312b + i8;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (m10364q(i12, abstractC6174x, i11)) {
                        i9 = i10 * 53;
                        boolean booleanValue = ((Boolean) AbstractC6157o0.f24731c.m10521h(j8, abstractC6174x)).booleanValue();
                        Charset charset2 = AbstractC6103A.f24613a;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (m10364q(i12, abstractC6174x, i11)) {
                        i8 = i10 * 53;
                        m10312b = ((String) AbstractC6157o0.f24731c.m10521h(j8, abstractC6174x)).hashCode();
                        i10 = m10312b + i8;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (m10364q(i12, abstractC6174x, i11)) {
                        i8 = i10 * 53;
                        m10312b = AbstractC6157o0.f24731c.m10521h(j8, abstractC6174x).hashCode();
                        i10 = m10312b + i8;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (m10364q(i12, abstractC6174x, i11)) {
                        i8 = i10 * 53;
                        m10312b = AbstractC6157o0.f24731c.m10521h(j8, abstractC6174x).hashCode();
                        i10 = m10312b + i8;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (m10364q(i12, abstractC6174x, i11)) {
                        i8 = i10 * 53;
                        m10312b = m10337z(j8, abstractC6174x);
                        i10 = m10312b + i8;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (m10364q(i12, abstractC6174x, i11)) {
                        i8 = i10 * 53;
                        m10312b = m10337z(j8, abstractC6174x);
                        i10 = m10312b + i8;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (m10364q(i12, abstractC6174x, i11)) {
                        i8 = i10 * 53;
                        m10312b = m10337z(j8, abstractC6174x);
                        i10 = m10312b + i8;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (m10364q(i12, abstractC6174x, i11)) {
                        i8 = i10 * 53;
                        m10312b = AbstractC6103A.m10312b(m10331A(j8, abstractC6174x));
                        i10 = m10312b + i8;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (m10364q(i12, abstractC6174x, i11)) {
                        i8 = i10 * 53;
                        m10312b = m10337z(j8, abstractC6174x);
                        i10 = m10312b + i8;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (m10364q(i12, abstractC6174x, i11)) {
                        i8 = i10 * 53;
                        m10312b = AbstractC6103A.m10312b(m10331A(j8, abstractC6174x));
                        i10 = m10312b + i8;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (m10364q(i12, abstractC6174x, i11)) {
                        i8 = i10 * 53;
                        m10312b = AbstractC6157o0.f24731c.m10521h(j8, abstractC6174x).hashCode();
                        i10 = m10312b + i8;
                        break;
                    } else {
                        break;
                    }
            }
        }
        this.f24651l.getClass();
        return abstractC6174x.unknownFields.hashCode() + (i10 * 53);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC6129a0
    /* renamed from: d */
    public final void mo10352d(Object obj, C5579D c5579d, C6156o c6156o) {
        c6156o.getClass();
        if (m10334p(obj)) {
            m10365r(this.f24651l, obj, c5579d, c6156o);
        } else {
            throw new IllegalArgumentException("Mutating immutable message: " + obj);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC6129a0
    /* renamed from: e */
    public final void mo10353e(Object obj) {
        if (m10334p(obj)) {
            if (obj instanceof AbstractC6174x) {
                AbstractC6174x abstractC6174x = (AbstractC6174x) obj;
                abstractC6174x.m10555k(Integer.MAX_VALUE);
                abstractC6174x.memoizedHashCode = 0;
                abstractC6174x.m10553h();
            }
            int[] iArr = this.f24640a;
            int length = iArr.length;
            for (int i8 = 0; i8 < length; i8 += 3) {
                int m10347M = m10347M(i8);
                long j8 = 1048575 & m10347M;
                int m10333L = m10333L(m10347M);
                if (m10333L != 9) {
                    if (m10333L != 60 && m10333L != 68) {
                        switch (m10333L) {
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
                                this.f24650k.getClass();
                                ((AbstractC6130b) ((InterfaceC6177z) AbstractC6157o0.f24731c.m10521h(j8, obj))).m10381h();
                                break;
                            case 50:
                                Unsafe unsafe = f24639o;
                                Object object = unsafe.getObject(obj, j8);
                                if (object != null) {
                                    this.f24652m.getClass();
                                    ((C6114L) object).f24634m = false;
                                    unsafe.putObject(obj, j8, object);
                                    break;
                                } else {
                                    break;
                                }
                        }
                    } else if (m10364q(iArr[i8], obj, i8)) {
                        m10361m(i8).mo10353e(f24639o.getObject(obj, j8));
                    }
                }
                if (m10362n(i8, obj)) {
                    m10361m(i8).mo10353e(f24639o.getObject(obj, j8));
                }
            }
            this.f24651l.getClass();
            C6143h0 c6143h0 = ((AbstractC6174x) obj).unknownFields;
            if (c6143h0.f24700e) {
                c6143h0.f24700e = false;
            }
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC6129a0
    /* renamed from: f */
    public final boolean mo10354f(Object obj) {
        int i8;
        int i9;
        int i10;
        int i11 = 1048575;
        int i12 = 0;
        int i13 = 0;
        while (i13 < this.f24647h) {
            int i14 = this.f24646g[i13];
            int[] iArr = this.f24640a;
            int i15 = iArr[i14];
            int m10347M = m10347M(i14);
            int i16 = iArr[i14 + 2];
            int i17 = i16 & 1048575;
            int i18 = 1 << (i16 >>> 20);
            if (i17 != i11) {
                if (i17 != 1048575) {
                    i12 = f24639o.getInt(obj, i17);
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
            if ((268435456 & m10347M) == 0 || m10363o(obj, i9, i8, i10, i18)) {
                int m10333L = m10333L(m10347M);
                if (m10333L == 9 || m10333L == 17) {
                    if (m10363o(obj, i9, i8, i10, i18)) {
                        if (!m10361m(i9).mo10354f(AbstractC6157o0.f24731c.m10521h(m10347M & 1048575, obj))) {
                        }
                    } else {
                        continue;
                    }
                    i13++;
                    i11 = i8;
                    i12 = i10;
                } else {
                    if (m10333L != 27) {
                        if (m10333L == 60 || m10333L == 68) {
                            if (m10364q(i15, obj, i9)) {
                                if (!m10361m(i9).mo10354f(AbstractC6157o0.f24731c.m10521h(m10347M & 1048575, obj))) {
                                }
                            } else {
                                continue;
                            }
                            i13++;
                            i11 = i8;
                            i12 = i10;
                        } else if (m10333L != 49) {
                            if (m10333L != 50) {
                                continue;
                            } else {
                                Object m10521h = AbstractC6157o0.f24731c.m10521h(m10347M & 1048575, obj);
                                this.f24652m.getClass();
                                C6114L c6114l = (C6114L) m10521h;
                                if (c6114l.isEmpty()) {
                                    continue;
                                } else {
                                    if (((C6169u0) ((C6113K) this.f24641b[(i9 / 3) * 2]).f24632a.f26215o).f24756m != EnumC6175x0.MESSAGE) {
                                        continue;
                                    } else {
                                        InterfaceC6129a0 interfaceC6129a0 = null;
                                        for (Object obj2 : c6114l.values()) {
                                            if (interfaceC6129a0 == null) {
                                                interfaceC6129a0 = C6125X.f24658c.m10372a(obj2.getClass());
                                            }
                                            if (!interfaceC6129a0.mo10354f(obj2)) {
                                            }
                                        }
                                    }
                                }
                            }
                            i13++;
                            i11 = i8;
                            i12 = i10;
                        }
                    }
                    List list = (List) AbstractC6157o0.f24731c.m10521h(m10347M & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        InterfaceC6129a0 m10361m = m10361m(i9);
                        for (int i20 = 0; i20 < list.size(); i20++) {
                            if (m10361m.mo10354f(list.get(i20))) {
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

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0074, code lost:
    
        if (androidx.datastore.preferences.protobuf.AbstractC6131b0.m10393l(r5.m10521h(r7, r12), r5.m10521h(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x008a, code lost:
    
        if (r5.m10520g(r7, r12) == r5.m10520g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x009e, code lost:
    
        if (r5.m10519f(r7, r12) == r5.m10519f(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00b4, code lost:
    
        if (r5.m10520g(r7, r12) == r5.m10520g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00c8, code lost:
    
        if (r5.m10519f(r7, r12) == r5.m10519f(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00dc, code lost:
    
        if (r5.m10519f(r7, r12) == r5.m10519f(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00f0, code lost:
    
        if (r5.m10519f(r7, r12) == r5.m10519f(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0108, code lost:
    
        if (androidx.datastore.preferences.protobuf.AbstractC6131b0.m10393l(r5.m10521h(r7, r12), r5.m10521h(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0120, code lost:
    
        if (androidx.datastore.preferences.protobuf.AbstractC6131b0.m10393l(r5.m10521h(r7, r12), r5.m10521h(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0138, code lost:
    
        if (androidx.datastore.preferences.protobuf.AbstractC6131b0.m10393l(r5.m10521h(r7, r12), r5.m10521h(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x014c, code lost:
    
        if (r5.mo10476c(r7, r12) == r5.mo10476c(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0160, code lost:
    
        if (r5.m10519f(r7, r12) == r5.m10519f(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0176, code lost:
    
        if (r5.m10520g(r7, r12) == r5.m10520g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x018a, code lost:
    
        if (r5.m10519f(r7, r12) == r5.m10519f(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x019f, code lost:
    
        if (r5.m10520g(r7, r12) == r5.m10520g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01b4, code lost:
    
        if (r5.m10520g(r7, r12) == r5.m10520g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01cf, code lost:
    
        if (java.lang.Float.floatToIntBits(r5.mo10478e(r7, r12)) == java.lang.Float.floatToIntBits(r5.mo10478e(r7, r13))) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01ec, code lost:
    
        if (java.lang.Double.doubleToLongBits(r5.mo10477d(r7, r12)) == java.lang.Double.doubleToLongBits(r5.mo10477d(r7, r13))) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0039, code lost:
    
        if (androidx.datastore.preferences.protobuf.AbstractC6131b0.m10393l(r9.m10521h(r7, r12), r9.m10521h(r7, r13)) != false) goto L105;
     */
    @Override // androidx.datastore.preferences.protobuf.InterfaceC6129a0
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean mo10355g(AbstractC6174x abstractC6174x, AbstractC6174x abstractC6174x2) {
        int[] iArr = this.f24640a;
        int length = iArr.length;
        int i8 = 0;
        while (true) {
            boolean z8 = true;
            if (i8 < length) {
                int m10347M = m10347M(i8);
                long j8 = m10347M & 1048575;
                switch (m10333L(m10347M)) {
                    case 0:
                        if (m10358j(abstractC6174x, abstractC6174x2, i8)) {
                            AbstractC6155n0 abstractC6155n0 = AbstractC6157o0.f24731c;
                            break;
                        }
                        z8 = false;
                        break;
                    case 1:
                        if (m10358j(abstractC6174x, abstractC6174x2, i8)) {
                            AbstractC6155n0 abstractC6155n02 = AbstractC6157o0.f24731c;
                            break;
                        }
                        z8 = false;
                        break;
                    case 2:
                        if (m10358j(abstractC6174x, abstractC6174x2, i8)) {
                            AbstractC6155n0 abstractC6155n03 = AbstractC6157o0.f24731c;
                            break;
                        }
                        z8 = false;
                        break;
                    case 3:
                        if (m10358j(abstractC6174x, abstractC6174x2, i8)) {
                            AbstractC6155n0 abstractC6155n04 = AbstractC6157o0.f24731c;
                            break;
                        }
                        z8 = false;
                        break;
                    case 4:
                        if (m10358j(abstractC6174x, abstractC6174x2, i8)) {
                            AbstractC6155n0 abstractC6155n05 = AbstractC6157o0.f24731c;
                            break;
                        }
                        z8 = false;
                        break;
                    case 5:
                        if (m10358j(abstractC6174x, abstractC6174x2, i8)) {
                            AbstractC6155n0 abstractC6155n06 = AbstractC6157o0.f24731c;
                            break;
                        }
                        z8 = false;
                        break;
                    case 6:
                        if (m10358j(abstractC6174x, abstractC6174x2, i8)) {
                            AbstractC6155n0 abstractC6155n07 = AbstractC6157o0.f24731c;
                            break;
                        }
                        z8 = false;
                        break;
                    case 7:
                        if (m10358j(abstractC6174x, abstractC6174x2, i8)) {
                            AbstractC6155n0 abstractC6155n08 = AbstractC6157o0.f24731c;
                            break;
                        }
                        z8 = false;
                        break;
                    case 8:
                        if (m10358j(abstractC6174x, abstractC6174x2, i8)) {
                            AbstractC6155n0 abstractC6155n09 = AbstractC6157o0.f24731c;
                            break;
                        }
                        z8 = false;
                        break;
                    case 9:
                        if (m10358j(abstractC6174x, abstractC6174x2, i8)) {
                            AbstractC6155n0 abstractC6155n010 = AbstractC6157o0.f24731c;
                            break;
                        }
                        z8 = false;
                        break;
                    case 10:
                        if (m10358j(abstractC6174x, abstractC6174x2, i8)) {
                            AbstractC6155n0 abstractC6155n011 = AbstractC6157o0.f24731c;
                            break;
                        }
                        z8 = false;
                        break;
                    case 11:
                        if (m10358j(abstractC6174x, abstractC6174x2, i8)) {
                            AbstractC6155n0 abstractC6155n012 = AbstractC6157o0.f24731c;
                            break;
                        }
                        z8 = false;
                        break;
                    case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                        if (m10358j(abstractC6174x, abstractC6174x2, i8)) {
                            AbstractC6155n0 abstractC6155n013 = AbstractC6157o0.f24731c;
                            break;
                        }
                        z8 = false;
                        break;
                    case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                        if (m10358j(abstractC6174x, abstractC6174x2, i8)) {
                            AbstractC6155n0 abstractC6155n014 = AbstractC6157o0.f24731c;
                            break;
                        }
                        z8 = false;
                        break;
                    case UrlRequest.Status.READING_RESPONSE /* 14 */:
                        if (m10358j(abstractC6174x, abstractC6174x2, i8)) {
                            AbstractC6155n0 abstractC6155n015 = AbstractC6157o0.f24731c;
                            break;
                        }
                        z8 = false;
                        break;
                    case AbstractC12295c.f51960e /* 15 */:
                        if (m10358j(abstractC6174x, abstractC6174x2, i8)) {
                            AbstractC6155n0 abstractC6155n016 = AbstractC6157o0.f24731c;
                            break;
                        }
                        z8 = false;
                        break;
                    case 16:
                        if (m10358j(abstractC6174x, abstractC6174x2, i8)) {
                            AbstractC6155n0 abstractC6155n017 = AbstractC6157o0.f24731c;
                            break;
                        }
                        z8 = false;
                        break;
                    case 17:
                        if (m10358j(abstractC6174x, abstractC6174x2, i8)) {
                            AbstractC6155n0 abstractC6155n018 = AbstractC6157o0.f24731c;
                            break;
                        }
                        z8 = false;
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
                        AbstractC6155n0 abstractC6155n019 = AbstractC6157o0.f24731c;
                        z8 = AbstractC6131b0.m10393l(abstractC6155n019.m10521h(j8, abstractC6174x), abstractC6155n019.m10521h(j8, abstractC6174x2));
                        break;
                    case 50:
                        AbstractC6155n0 abstractC6155n020 = AbstractC6157o0.f24731c;
                        z8 = AbstractC6131b0.m10393l(abstractC6155n020.m10521h(j8, abstractC6174x), abstractC6155n020.m10521h(j8, abstractC6174x2));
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
                        AbstractC6155n0 abstractC6155n021 = AbstractC6157o0.f24731c;
                        if (abstractC6155n021.m10519f(j9, abstractC6174x) == abstractC6155n021.m10519f(j9, abstractC6174x2)) {
                            break;
                        }
                        z8 = false;
                        break;
                }
                if (z8) {
                    i8 += 3;
                }
            } else {
                this.f24651l.getClass();
                if (abstractC6174x.unknownFields.equals(abstractC6174x2.unknownFields)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:101:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x03d8  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0326 A[SYNTHETIC] */
    @Override // androidx.datastore.preferences.protobuf.InterfaceC6129a0
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int mo10356h(AbstractC6174x abstractC6174x) {
        int i8;
        int m10487T;
        int m10487T2;
        int m10487T3;
        int m10489V;
        int m10487T4;
        int m10489V2;
        int m10487T5;
        int m10487T6;
        int m10484Q;
        int i9;
        int m10384c;
        int i10;
        int i11;
        int m10487T7;
        int size;
        int m10390i;
        int m10487T8;
        int m10487T9;
        int size2;
        int m10487T10;
        int m10488U;
        int i12;
        int i13;
        Iterator it;
        int m10489V3;
        C6169u0 c6169u0;
        int m10489V4;
        int mo10377a;
        int m10488U2;
        int m10487T11;
        int m10487T12;
        int m10487T13;
        int m10489V5;
        int m10487T14;
        int m10489V6;
        int m10487T15;
        int m10488U3;
        C6119Q c6119q = this;
        AbstractC6174x abstractC6174x2 = abstractC6174x;
        int i14 = 1;
        Unsafe unsafe = f24639o;
        int i15 = 1048575;
        int i16 = 0;
        int i17 = 1048575;
        int i18 = 0;
        int i19 = 0;
        while (true) {
            int[] iArr = c6119q.f24640a;
            if (i16 >= iArr.length) {
                c6119q.f24651l.getClass();
                return abstractC6174x2.unknownFields.m10426b() + i19;
            }
            int m10347M = c6119q.m10347M(i16);
            int m10333L = m10333L(m10347M);
            int i20 = iArr[i16];
            int i21 = iArr[i16 + 2];
            int i22 = i21 & i15;
            if (m10333L <= 17) {
                if (i22 != i17) {
                    i18 = i22 == i15 ? 0 : unsafe.getInt(abstractC6174x2, i22);
                    i17 = i22;
                }
                i8 = i14 << (i21 >>> 20);
            } else {
                i8 = 0;
            }
            long j8 = m10347M & i15;
            if (m10333L >= EnumC6164s.f24743n.f24747m) {
                int i23 = EnumC6164s.f24744o.f24747m;
            }
            switch (m10333L) {
                case 0:
                    if (c6119q.m10363o(abstractC6174x2, i16, i17, i18, i8)) {
                        m10487T = C6150l.m10487T(i20) + 8;
                        i19 += m10487T;
                        i16 += 3;
                        i14 = 1;
                        i15 = 1048575;
                    } else {
                        i16 += 3;
                        i14 = 1;
                        i15 = 1048575;
                    }
                case 1:
                    if (c6119q.m10363o(abstractC6174x2, i16, i17, i18, i8)) {
                        m10487T2 = C6150l.m10487T(i20);
                        m10487T6 = m10487T2 + 4;
                        i19 += m10487T6;
                    }
                    c6119q = this;
                    abstractC6174x2 = abstractC6174x;
                    i16 += 3;
                    i14 = 1;
                    i15 = 1048575;
                case 2:
                    if (c6119q.m10363o(abstractC6174x2, i16, i17, i18, i8)) {
                        long j9 = unsafe.getLong(abstractC6174x2, j8);
                        m10487T3 = C6150l.m10487T(i20);
                        m10489V = C6150l.m10489V(j9);
                        i19 += m10489V + m10487T3;
                    }
                    c6119q = this;
                    i16 += 3;
                    i14 = 1;
                    i15 = 1048575;
                case 3:
                    if (c6119q.m10363o(abstractC6174x2, i16, i17, i18, i8)) {
                        long j10 = unsafe.getLong(abstractC6174x2, j8);
                        m10487T3 = C6150l.m10487T(i20);
                        m10489V = C6150l.m10489V(j10);
                        i19 += m10489V + m10487T3;
                    }
                    c6119q = this;
                    i16 += 3;
                    i14 = 1;
                    i15 = 1048575;
                case 4:
                    if (c6119q.m10363o(abstractC6174x2, i16, i17, i18, i8)) {
                        int i24 = unsafe.getInt(abstractC6174x2, j8);
                        m10487T4 = C6150l.m10487T(i20);
                        m10489V2 = C6150l.m10489V(i24);
                        m10484Q = m10489V2 + m10487T4;
                        i19 += m10484Q;
                    }
                    c6119q = this;
                    i16 += 3;
                    i14 = 1;
                    i15 = 1048575;
                case 5:
                    if (c6119q.m10363o(abstractC6174x2, i16, i17, i18, i8)) {
                        m10487T5 = C6150l.m10487T(i20);
                        m10487T6 = m10487T5 + 8;
                        i19 += m10487T6;
                    }
                    c6119q = this;
                    abstractC6174x2 = abstractC6174x;
                    i16 += 3;
                    i14 = 1;
                    i15 = 1048575;
                case 6:
                    if (c6119q.m10363o(abstractC6174x2, i16, i17, i18, i8)) {
                        m10487T2 = C6150l.m10487T(i20);
                        m10487T6 = m10487T2 + 4;
                        i19 += m10487T6;
                    }
                    c6119q = this;
                    abstractC6174x2 = abstractC6174x;
                    i16 += 3;
                    i14 = 1;
                    i15 = 1048575;
                case 7:
                    if (c6119q.m10363o(abstractC6174x2, i16, i17, i18, i8)) {
                        m10487T6 = C6150l.m10487T(i20) + 1;
                        i19 += m10487T6;
                    }
                    c6119q = this;
                    abstractC6174x2 = abstractC6174x;
                    i16 += 3;
                    i14 = 1;
                    i15 = 1048575;
                case 8:
                    if (c6119q.m10363o(abstractC6174x2, i16, i17, i18, i8)) {
                        Object object = unsafe.getObject(abstractC6174x2, j8);
                        i19 = (object instanceof C6140g ? C6150l.m10484Q(i20, (C6140g) object) : C6150l.m10486S((String) object) + C6150l.m10487T(i20)) + i19;
                    }
                    c6119q = this;
                    i16 += 3;
                    i14 = 1;
                    i15 = 1048575;
                case 9:
                    if (c6119q.m10363o(abstractC6174x2, i16, i17, i18, i8)) {
                        Object object2 = unsafe.getObject(abstractC6174x2, j8);
                        InterfaceC6129a0 m10361m = c6119q.m10361m(i16);
                        Class cls = AbstractC6131b0.f24669a;
                        int m10487T16 = C6150l.m10487T(i20);
                        int mo10377a2 = ((AbstractC6128a) object2).mo10377a(m10361m);
                        i19 += C6150l.m10488U(mo10377a2) + mo10377a2 + m10487T16;
                    }
                    i16 += 3;
                    i14 = 1;
                    i15 = 1048575;
                case 10:
                    if (c6119q.m10363o(abstractC6174x2, i16, i17, i18, i8)) {
                        m10484Q = C6150l.m10484Q(i20, (C6140g) unsafe.getObject(abstractC6174x2, j8));
                        i19 += m10484Q;
                    }
                    c6119q = this;
                    i16 += 3;
                    i14 = 1;
                    i15 = 1048575;
                case 11:
                    if (c6119q.m10363o(abstractC6174x2, i16, i17, i18, i8)) {
                        int i25 = unsafe.getInt(abstractC6174x2, j8);
                        m10487T4 = C6150l.m10487T(i20);
                        m10489V2 = C6150l.m10488U(i25);
                        m10484Q = m10489V2 + m10487T4;
                        i19 += m10484Q;
                    }
                    c6119q = this;
                    i16 += 3;
                    i14 = 1;
                    i15 = 1048575;
                case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                    if (c6119q.m10363o(abstractC6174x2, i16, i17, i18, i8)) {
                        int i26 = unsafe.getInt(abstractC6174x2, j8);
                        m10487T4 = C6150l.m10487T(i20);
                        m10489V2 = C6150l.m10489V(i26);
                        m10484Q = m10489V2 + m10487T4;
                        i19 += m10484Q;
                    }
                    c6119q = this;
                    i16 += 3;
                    i14 = 1;
                    i15 = 1048575;
                case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                    if (c6119q.m10363o(abstractC6174x2, i16, i17, i18, i8)) {
                        m10487T2 = C6150l.m10487T(i20);
                        m10487T6 = m10487T2 + 4;
                        i19 += m10487T6;
                    }
                    c6119q = this;
                    abstractC6174x2 = abstractC6174x;
                    i16 += 3;
                    i14 = 1;
                    i15 = 1048575;
                case UrlRequest.Status.READING_RESPONSE /* 14 */:
                    if (c6119q.m10363o(abstractC6174x2, i16, i17, i18, i8)) {
                        m10487T5 = C6150l.m10487T(i20);
                        m10487T6 = m10487T5 + 8;
                        i19 += m10487T6;
                    }
                    c6119q = this;
                    abstractC6174x2 = abstractC6174x;
                    i16 += 3;
                    i14 = 1;
                    i15 = 1048575;
                case AbstractC12295c.f51960e /* 15 */:
                    if (c6119q.m10363o(abstractC6174x2, i16, i17, i18, i8)) {
                        int i27 = unsafe.getInt(abstractC6174x2, j8);
                        m10487T4 = C6150l.m10487T(i20);
                        m10489V2 = C6150l.m10488U((i27 >> 31) ^ (i27 << 1));
                        m10484Q = m10489V2 + m10487T4;
                        i19 += m10484Q;
                    }
                    c6119q = this;
                    i16 += 3;
                    i14 = 1;
                    i15 = 1048575;
                case 16:
                    if (c6119q.m10363o(abstractC6174x2, i16, i17, i18, i8)) {
                        long j11 = unsafe.getLong(abstractC6174x2, j8);
                        m10487T3 = C6150l.m10487T(i20);
                        m10489V = C6150l.m10489V((j11 >> 63) ^ (j11 << 1));
                        i19 += m10489V + m10487T3;
                    }
                    c6119q = this;
                    i16 += 3;
                    i14 = 1;
                    i15 = 1048575;
                case 17:
                    if (c6119q.m10363o(abstractC6174x2, i16, i17, i18, i8)) {
                        m10487T = ((AbstractC6128a) unsafe.getObject(abstractC6174x2, j8)).mo10377a(c6119q.m10361m(i16)) + (C6150l.m10487T(i20) * 2);
                        i19 += m10487T;
                        i16 += 3;
                        i14 = 1;
                        i15 = 1048575;
                    } else {
                        i16 += 3;
                        i14 = 1;
                        i15 = 1048575;
                    }
                case 18:
                    i9 = i17;
                    m10384c = AbstractC6131b0.m10384c(i20, (List) unsafe.getObject(abstractC6174x2, j8));
                    i19 += m10384c;
                    i17 = i9;
                    i16 += 3;
                    i14 = 1;
                    i15 = 1048575;
                case 19:
                    i9 = i17;
                    m10384c = AbstractC6131b0.m10383b(i20, (List) unsafe.getObject(abstractC6174x2, j8));
                    i19 += m10384c;
                    i17 = i9;
                    i16 += 3;
                    i14 = 1;
                    i15 = 1048575;
                case 20:
                    i10 = i17;
                    i11 = i18;
                    List list = (List) unsafe.getObject(abstractC6174x2, j8);
                    Class cls2 = AbstractC6131b0.f24669a;
                    if (list.size() != 0) {
                        m10487T7 = (C6150l.m10487T(i20) * list.size()) + AbstractC6131b0.m10386e(list);
                        i19 += m10487T7;
                        i17 = i10;
                        i18 = i11;
                        i16 += 3;
                        i14 = 1;
                        i15 = 1048575;
                    }
                    m10487T7 = 0;
                    i19 += m10487T7;
                    i17 = i10;
                    i18 = i11;
                    i16 += 3;
                    i14 = 1;
                    i15 = 1048575;
                case 21:
                    i10 = i17;
                    i11 = i18;
                    List list2 = (List) unsafe.getObject(abstractC6174x2, j8);
                    Class cls3 = AbstractC6131b0.f24669a;
                    size = list2.size();
                    if (size != 0) {
                        m10390i = AbstractC6131b0.m10390i(list2);
                        m10487T8 = C6150l.m10487T(i20);
                        m10487T7 = (m10487T8 * size) + m10390i;
                        i19 += m10487T7;
                        i17 = i10;
                        i18 = i11;
                        i16 += 3;
                        i14 = 1;
                        i15 = 1048575;
                    }
                    m10487T7 = 0;
                    i19 += m10487T7;
                    i17 = i10;
                    i18 = i11;
                    i16 += 3;
                    i14 = 1;
                    i15 = 1048575;
                case 22:
                    i10 = i17;
                    i11 = i18;
                    List list3 = (List) unsafe.getObject(abstractC6174x2, j8);
                    Class cls4 = AbstractC6131b0.f24669a;
                    size = list3.size();
                    if (size != 0) {
                        m10390i = AbstractC6131b0.m10385d(list3);
                        m10487T8 = C6150l.m10487T(i20);
                        m10487T7 = (m10487T8 * size) + m10390i;
                        i19 += m10487T7;
                        i17 = i10;
                        i18 = i11;
                        i16 += 3;
                        i14 = 1;
                        i15 = 1048575;
                    }
                    m10487T7 = 0;
                    i19 += m10487T7;
                    i17 = i10;
                    i18 = i11;
                    i16 += 3;
                    i14 = 1;
                    i15 = 1048575;
                case 23:
                    i9 = i17;
                    m10384c = AbstractC6131b0.m10384c(i20, (List) unsafe.getObject(abstractC6174x2, j8));
                    i19 += m10384c;
                    i17 = i9;
                    i16 += 3;
                    i14 = 1;
                    i15 = 1048575;
                case 24:
                    i9 = i17;
                    m10384c = AbstractC6131b0.m10383b(i20, (List) unsafe.getObject(abstractC6174x2, j8));
                    i19 += m10384c;
                    i17 = i9;
                    i16 += 3;
                    i14 = 1;
                    i15 = 1048575;
                case 25:
                    i10 = i17;
                    i11 = i18;
                    List list4 = (List) unsafe.getObject(abstractC6174x2, j8);
                    Class cls5 = AbstractC6131b0.f24669a;
                    int size3 = list4.size();
                    i19 += size3 == 0 ? 0 : (C6150l.m10487T(i20) + 1) * size3;
                    i17 = i10;
                    i18 = i11;
                    i16 += 3;
                    i14 = 1;
                    i15 = 1048575;
                case 26:
                    i10 = i17;
                    i11 = i18;
                    List list5 = (List) unsafe.getObject(abstractC6174x2, j8);
                    Class cls6 = AbstractC6131b0.f24669a;
                    int size4 = list5.size();
                    if (size4 != 0) {
                        m10487T7 = C6150l.m10487T(i20) * size4;
                        if (list5 instanceof InterfaceC6107E) {
                            InterfaceC6107E interfaceC6107E = (InterfaceC6107E) list5;
                            for (int i28 = 0; i28 < size4; i28++) {
                                Object m10318c = interfaceC6107E.m10318c();
                                m10487T7 = (m10318c instanceof C6140g ? C6150l.m10485R((C6140g) m10318c) : C6150l.m10486S((String) m10318c)) + m10487T7;
                            }
                        } else {
                            for (int i29 = 0; i29 < size4; i29++) {
                                Object obj = list5.get(i29);
                                m10487T7 = (obj instanceof C6140g ? C6150l.m10485R((C6140g) obj) : C6150l.m10486S((String) obj)) + m10487T7;
                            }
                        }
                        i19 += m10487T7;
                        i17 = i10;
                        i18 = i11;
                        i16 += 3;
                        i14 = 1;
                        i15 = 1048575;
                    }
                    m10487T7 = 0;
                    i19 += m10487T7;
                    i17 = i10;
                    i18 = i11;
                    i16 += 3;
                    i14 = 1;
                    i15 = 1048575;
                case 27:
                    i10 = i17;
                    i11 = i18;
                    List list6 = (List) unsafe.getObject(abstractC6174x2, j8);
                    InterfaceC6129a0 m10361m2 = c6119q.m10361m(i16);
                    Class cls7 = AbstractC6131b0.f24669a;
                    int size5 = list6.size();
                    if (size5 == 0) {
                        m10487T9 = 0;
                    } else {
                        m10487T9 = C6150l.m10487T(i20) * size5;
                        for (int i30 = 0; i30 < size5; i30++) {
                            int mo10377a3 = ((AbstractC6128a) list6.get(i30)).mo10377a(m10361m2);
                            m10487T9 += C6150l.m10488U(mo10377a3) + mo10377a3;
                        }
                    }
                    i19 += m10487T9;
                    i17 = i10;
                    i18 = i11;
                    i16 += 3;
                    i14 = 1;
                    i15 = 1048575;
                case 28:
                    i10 = i17;
                    i11 = i18;
                    List list7 = (List) unsafe.getObject(abstractC6174x2, j8);
                    Class cls8 = AbstractC6131b0.f24669a;
                    int size6 = list7.size();
                    if (size6 != 0) {
                        m10487T7 = C6150l.m10487T(i20) * size6;
                        for (int i31 = 0; i31 < list7.size(); i31++) {
                            m10487T7 += C6150l.m10485R((C6140g) list7.get(i31));
                        }
                        i19 += m10487T7;
                        i17 = i10;
                        i18 = i11;
                        i16 += 3;
                        i14 = 1;
                        i15 = 1048575;
                    }
                    m10487T7 = 0;
                    i19 += m10487T7;
                    i17 = i10;
                    i18 = i11;
                    i16 += 3;
                    i14 = 1;
                    i15 = 1048575;
                case 29:
                    i10 = i17;
                    i11 = i18;
                    List list8 = (List) unsafe.getObject(abstractC6174x2, j8);
                    Class cls9 = AbstractC6131b0.f24669a;
                    size = list8.size();
                    if (size != 0) {
                        m10390i = AbstractC6131b0.m10389h(list8);
                        m10487T8 = C6150l.m10487T(i20);
                        m10487T7 = (m10487T8 * size) + m10390i;
                        i19 += m10487T7;
                        i17 = i10;
                        i18 = i11;
                        i16 += 3;
                        i14 = 1;
                        i15 = 1048575;
                    }
                    m10487T7 = 0;
                    i19 += m10487T7;
                    i17 = i10;
                    i18 = i11;
                    i16 += 3;
                    i14 = 1;
                    i15 = 1048575;
                case 30:
                    i10 = i17;
                    i11 = i18;
                    List list9 = (List) unsafe.getObject(abstractC6174x2, j8);
                    Class cls10 = AbstractC6131b0.f24669a;
                    size = list9.size();
                    if (size != 0) {
                        m10390i = AbstractC6131b0.m10382a(list9);
                        m10487T8 = C6150l.m10487T(i20);
                        m10487T7 = (m10487T8 * size) + m10390i;
                        i19 += m10487T7;
                        i17 = i10;
                        i18 = i11;
                        i16 += 3;
                        i14 = 1;
                        i15 = 1048575;
                    }
                    m10487T7 = 0;
                    i19 += m10487T7;
                    i17 = i10;
                    i18 = i11;
                    i16 += 3;
                    i14 = 1;
                    i15 = 1048575;
                case 31:
                    i9 = i17;
                    m10384c = AbstractC6131b0.m10383b(i20, (List) unsafe.getObject(abstractC6174x2, j8));
                    i19 += m10384c;
                    i17 = i9;
                    i16 += 3;
                    i14 = 1;
                    i15 = 1048575;
                case 32:
                    i9 = i17;
                    m10384c = AbstractC6131b0.m10384c(i20, (List) unsafe.getObject(abstractC6174x2, j8));
                    i19 += m10384c;
                    i17 = i9;
                    i16 += 3;
                    i14 = 1;
                    i15 = 1048575;
                case 33:
                    i10 = i17;
                    i11 = i18;
                    List list10 = (List) unsafe.getObject(abstractC6174x2, j8);
                    Class cls11 = AbstractC6131b0.f24669a;
                    size = list10.size();
                    if (size != 0) {
                        m10390i = AbstractC6131b0.m10387f(list10);
                        m10487T8 = C6150l.m10487T(i20);
                        m10487T7 = (m10487T8 * size) + m10390i;
                        i19 += m10487T7;
                        i17 = i10;
                        i18 = i11;
                        i16 += 3;
                        i14 = 1;
                        i15 = 1048575;
                    }
                    m10487T7 = 0;
                    i19 += m10487T7;
                    i17 = i10;
                    i18 = i11;
                    i16 += 3;
                    i14 = 1;
                    i15 = 1048575;
                case 34:
                    i10 = i17;
                    i11 = i18;
                    List list11 = (List) unsafe.getObject(abstractC6174x2, j8);
                    Class cls12 = AbstractC6131b0.f24669a;
                    size = list11.size();
                    if (size != 0) {
                        m10390i = AbstractC6131b0.m10388g(list11);
                        m10487T8 = C6150l.m10487T(i20);
                        m10487T7 = (m10487T8 * size) + m10390i;
                        i19 += m10487T7;
                        i17 = i10;
                        i18 = i11;
                        i16 += 3;
                        i14 = 1;
                        i15 = 1048575;
                    }
                    m10487T7 = 0;
                    i19 += m10487T7;
                    i17 = i10;
                    i18 = i11;
                    i16 += 3;
                    i14 = 1;
                    i15 = 1048575;
                case 35:
                    i10 = i17;
                    i11 = i18;
                    List list12 = (List) unsafe.getObject(abstractC6174x2, j8);
                    Class cls13 = AbstractC6131b0.f24669a;
                    size2 = list12.size() * 8;
                    if (size2 > 0) {
                        m10487T10 = C6150l.m10487T(i20);
                        m10488U = C6150l.m10488U(size2);
                        i19 += m10488U + m10487T10 + size2;
                    }
                    i17 = i10;
                    i18 = i11;
                    i16 += 3;
                    i14 = 1;
                    i15 = 1048575;
                case 36:
                    i10 = i17;
                    i11 = i18;
                    List list13 = (List) unsafe.getObject(abstractC6174x2, j8);
                    Class cls14 = AbstractC6131b0.f24669a;
                    size2 = list13.size() * 4;
                    if (size2 > 0) {
                        m10487T10 = C6150l.m10487T(i20);
                        m10488U = C6150l.m10488U(size2);
                        i19 += m10488U + m10487T10 + size2;
                    }
                    i17 = i10;
                    i18 = i11;
                    i16 += 3;
                    i14 = 1;
                    i15 = 1048575;
                case 37:
                    i10 = i17;
                    i11 = i18;
                    size2 = AbstractC6131b0.m10386e((List) unsafe.getObject(abstractC6174x2, j8));
                    if (size2 > 0) {
                        m10487T10 = C6150l.m10487T(i20);
                        m10488U = C6150l.m10488U(size2);
                        i19 += m10488U + m10487T10 + size2;
                    }
                    i17 = i10;
                    i18 = i11;
                    i16 += 3;
                    i14 = 1;
                    i15 = 1048575;
                case 38:
                    i10 = i17;
                    i11 = i18;
                    size2 = AbstractC6131b0.m10390i((List) unsafe.getObject(abstractC6174x2, j8));
                    if (size2 > 0) {
                        m10487T10 = C6150l.m10487T(i20);
                        m10488U = C6150l.m10488U(size2);
                        i19 += m10488U + m10487T10 + size2;
                    }
                    i17 = i10;
                    i18 = i11;
                    i16 += 3;
                    i14 = 1;
                    i15 = 1048575;
                case 39:
                    i10 = i17;
                    i11 = i18;
                    size2 = AbstractC6131b0.m10385d((List) unsafe.getObject(abstractC6174x2, j8));
                    if (size2 > 0) {
                        m10487T10 = C6150l.m10487T(i20);
                        m10488U = C6150l.m10488U(size2);
                        i19 += m10488U + m10487T10 + size2;
                    }
                    i17 = i10;
                    i18 = i11;
                    i16 += 3;
                    i14 = 1;
                    i15 = 1048575;
                case 40:
                    i10 = i17;
                    i11 = i18;
                    List list14 = (List) unsafe.getObject(abstractC6174x2, j8);
                    Class cls15 = AbstractC6131b0.f24669a;
                    size2 = list14.size() * 8;
                    if (size2 > 0) {
                        m10487T10 = C6150l.m10487T(i20);
                        m10488U = C6150l.m10488U(size2);
                        i19 += m10488U + m10487T10 + size2;
                    }
                    i17 = i10;
                    i18 = i11;
                    i16 += 3;
                    i14 = 1;
                    i15 = 1048575;
                case 41:
                    i10 = i17;
                    i11 = i18;
                    List list15 = (List) unsafe.getObject(abstractC6174x2, j8);
                    Class cls16 = AbstractC6131b0.f24669a;
                    size2 = list15.size() * 4;
                    if (size2 > 0) {
                        m10487T10 = C6150l.m10487T(i20);
                        m10488U = C6150l.m10488U(size2);
                        i19 += m10488U + m10487T10 + size2;
                    }
                    i17 = i10;
                    i18 = i11;
                    i16 += 3;
                    i14 = 1;
                    i15 = 1048575;
                case 42:
                    i10 = i17;
                    i11 = i18;
                    List list16 = (List) unsafe.getObject(abstractC6174x2, j8);
                    Class cls17 = AbstractC6131b0.f24669a;
                    size2 = list16.size();
                    if (size2 > 0) {
                        m10487T10 = C6150l.m10487T(i20);
                        m10488U = C6150l.m10488U(size2);
                        i19 += m10488U + m10487T10 + size2;
                    }
                    i17 = i10;
                    i18 = i11;
                    i16 += 3;
                    i14 = 1;
                    i15 = 1048575;
                case 43:
                    i10 = i17;
                    i11 = i18;
                    size2 = AbstractC6131b0.m10389h((List) unsafe.getObject(abstractC6174x2, j8));
                    if (size2 > 0) {
                        m10487T10 = C6150l.m10487T(i20);
                        m10488U = C6150l.m10488U(size2);
                        i19 += m10488U + m10487T10 + size2;
                    }
                    i17 = i10;
                    i18 = i11;
                    i16 += 3;
                    i14 = 1;
                    i15 = 1048575;
                case 44:
                    i10 = i17;
                    i11 = i18;
                    size2 = AbstractC6131b0.m10382a((List) unsafe.getObject(abstractC6174x2, j8));
                    if (size2 > 0) {
                        m10487T10 = C6150l.m10487T(i20);
                        m10488U = C6150l.m10488U(size2);
                        i19 += m10488U + m10487T10 + size2;
                    }
                    i17 = i10;
                    i18 = i11;
                    i16 += 3;
                    i14 = 1;
                    i15 = 1048575;
                case 45:
                    i10 = i17;
                    i11 = i18;
                    List list17 = (List) unsafe.getObject(abstractC6174x2, j8);
                    Class cls18 = AbstractC6131b0.f24669a;
                    size2 = list17.size() * 4;
                    if (size2 > 0) {
                        m10487T10 = C6150l.m10487T(i20);
                        m10488U = C6150l.m10488U(size2);
                        i19 += m10488U + m10487T10 + size2;
                    }
                    i17 = i10;
                    i18 = i11;
                    i16 += 3;
                    i14 = 1;
                    i15 = 1048575;
                case 46:
                    i10 = i17;
                    i11 = i18;
                    List list18 = (List) unsafe.getObject(abstractC6174x2, j8);
                    Class cls19 = AbstractC6131b0.f24669a;
                    size2 = list18.size() * 8;
                    if (size2 > 0) {
                        m10487T10 = C6150l.m10487T(i20);
                        m10488U = C6150l.m10488U(size2);
                        i19 += m10488U + m10487T10 + size2;
                    }
                    i17 = i10;
                    i18 = i11;
                    i16 += 3;
                    i14 = 1;
                    i15 = 1048575;
                case 47:
                    i10 = i17;
                    i11 = i18;
                    size2 = AbstractC6131b0.m10387f((List) unsafe.getObject(abstractC6174x2, j8));
                    if (size2 > 0) {
                        m10487T10 = C6150l.m10487T(i20);
                        m10488U = C6150l.m10488U(size2);
                        i19 += m10488U + m10487T10 + size2;
                    }
                    i17 = i10;
                    i18 = i11;
                    i16 += 3;
                    i14 = 1;
                    i15 = 1048575;
                case AbstractC12295c.f51961f /* 48 */:
                    i10 = i17;
                    i11 = i18;
                    size2 = AbstractC6131b0.m10388g((List) unsafe.getObject(abstractC6174x2, j8));
                    if (size2 > 0) {
                        m10487T10 = C6150l.m10487T(i20);
                        m10488U = C6150l.m10488U(size2);
                        i19 += m10488U + m10487T10 + size2;
                    }
                    i17 = i10;
                    i18 = i11;
                    i16 += 3;
                    i14 = 1;
                    i15 = 1048575;
                case 49:
                    i10 = i17;
                    i11 = i18;
                    List list19 = (List) unsafe.getObject(abstractC6174x2, j8);
                    InterfaceC6129a0 m10361m3 = c6119q.m10361m(i16);
                    Class cls20 = AbstractC6131b0.f24669a;
                    int size7 = list19.size();
                    if (size7 == 0) {
                        i12 = 0;
                    } else {
                        i12 = 0;
                        for (int i32 = 0; i32 < size7; i32++) {
                            i12 += ((AbstractC6128a) list19.get(i32)).mo10377a(m10361m3) + (C6150l.m10487T(i20) * 2);
                        }
                    }
                    i19 += i12;
                    i17 = i10;
                    i18 = i11;
                    i16 += 3;
                    i14 = 1;
                    i15 = 1048575;
                case 50:
                    Object object3 = unsafe.getObject(abstractC6174x2, j8);
                    Object obj2 = c6119q.f24641b[(i16 / 3) * 2];
                    c6119q.f24652m.getClass();
                    C6114L c6114l = (C6114L) object3;
                    C6113K c6113k = (C6113K) obj2;
                    if (c6114l.isEmpty()) {
                        i13 = 0;
                    } else {
                        Iterator it2 = c6114l.entrySet().iterator();
                        i13 = 0;
                        while (it2.hasNext()) {
                            Map.Entry entry = (Map.Entry) it2.next();
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            c6113k.getClass();
                            int m10487T17 = C6150l.m10487T(i20);
                            C6491A c6491a = c6113k.f24632a;
                            int i33 = C6162r.f24739c;
                            int m10487T18 = C6150l.m10487T(1);
                            C6167t0 c6167t0 = EnumC6173w0.f24753p;
                            C6165s0 c6165s0 = (C6165s0) c6491a.f26214n;
                            if (c6165s0 == c6167t0) {
                                m10487T18 *= 2;
                            }
                            int i34 = i17;
                            int i35 = i18;
                            switch (c6165s0.ordinal()) {
                                case 0:
                                    it = it2;
                                    ((Double) key).getClass();
                                    m10489V3 = 8;
                                    int i36 = m10489V3 + m10487T18;
                                    int m10487T19 = C6150l.m10487T(2);
                                    c6169u0 = (C6169u0) c6491a.f26215o;
                                    if (c6169u0 == c6167t0) {
                                        m10487T19 *= 2;
                                    }
                                    switch (c6169u0.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            m10489V4 = 8;
                                            int i37 = m10489V4 + m10487T19 + i36;
                                            i13 += C6150l.m10488U(i37) + i37 + m10487T17;
                                            it2 = it;
                                            i17 = i34;
                                            i18 = i35;
                                        case 1:
                                            ((Float) value).getClass();
                                            m10489V4 = 4;
                                            int i372 = m10489V4 + m10487T19 + i36;
                                            i13 += C6150l.m10488U(i372) + i372 + m10487T17;
                                            it2 = it;
                                            i17 = i34;
                                            i18 = i35;
                                        case 2:
                                            m10489V4 = C6150l.m10489V(((Long) value).longValue());
                                            int i3722 = m10489V4 + m10487T19 + i36;
                                            i13 += C6150l.m10488U(i3722) + i3722 + m10487T17;
                                            it2 = it;
                                            i17 = i34;
                                            i18 = i35;
                                        case 3:
                                            m10489V4 = C6150l.m10489V(((Long) value).longValue());
                                            int i37222 = m10489V4 + m10487T19 + i36;
                                            i13 += C6150l.m10488U(i37222) + i37222 + m10487T17;
                                            it2 = it;
                                            i17 = i34;
                                            i18 = i35;
                                        case 4:
                                            m10489V4 = C6150l.m10489V(((Integer) value).intValue());
                                            int i372222 = m10489V4 + m10487T19 + i36;
                                            i13 += C6150l.m10488U(i372222) + i372222 + m10487T17;
                                            it2 = it;
                                            i17 = i34;
                                            i18 = i35;
                                        case 5:
                                            ((Long) value).getClass();
                                            m10489V4 = 8;
                                            int i3722222 = m10489V4 + m10487T19 + i36;
                                            i13 += C6150l.m10488U(i3722222) + i3722222 + m10487T17;
                                            it2 = it;
                                            i17 = i34;
                                            i18 = i35;
                                        case 6:
                                            ((Integer) value).getClass();
                                            m10489V4 = 4;
                                            int i37222222 = m10489V4 + m10487T19 + i36;
                                            i13 += C6150l.m10488U(i37222222) + i37222222 + m10487T17;
                                            it2 = it;
                                            i17 = i34;
                                            i18 = i35;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            m10489V4 = 1;
                                            int i372222222 = m10489V4 + m10487T19 + i36;
                                            i13 += C6150l.m10488U(i372222222) + i372222222 + m10487T17;
                                            it2 = it;
                                            i17 = i34;
                                            i18 = i35;
                                        case 8:
                                            m10489V4 = value instanceof C6140g ? C6150l.m10485R((C6140g) value) : C6150l.m10486S((String) value);
                                            int i3722222222 = m10489V4 + m10487T19 + i36;
                                            i13 += C6150l.m10488U(i3722222222) + i3722222222 + m10487T17;
                                            it2 = it;
                                            i17 = i34;
                                            i18 = i35;
                                        case 9:
                                            m10489V4 = ((AbstractC6174x) ((AbstractC6128a) value)).mo10377a(null);
                                            int i37222222222 = m10489V4 + m10487T19 + i36;
                                            i13 += C6150l.m10488U(i37222222222) + i37222222222 + m10487T17;
                                            it2 = it;
                                            i17 = i34;
                                            i18 = i35;
                                        case 10:
                                            mo10377a = ((AbstractC6174x) ((AbstractC6128a) value)).mo10377a(null);
                                            m10488U2 = C6150l.m10488U(mo10377a);
                                            m10489V4 = mo10377a + m10488U2;
                                            int i372222222222 = m10489V4 + m10487T19 + i36;
                                            i13 += C6150l.m10488U(i372222222222) + i372222222222 + m10487T17;
                                            it2 = it;
                                            i17 = i34;
                                            i18 = i35;
                                        case 11:
                                            if (value instanceof C6140g) {
                                                m10489V4 = C6150l.m10485R((C6140g) value);
                                                int i3722222222222 = m10489V4 + m10487T19 + i36;
                                                i13 += C6150l.m10488U(i3722222222222) + i3722222222222 + m10487T17;
                                                it2 = it;
                                                i17 = i34;
                                                i18 = i35;
                                            } else {
                                                mo10377a = ((byte[]) value).length;
                                                m10488U2 = C6150l.m10488U(mo10377a);
                                                m10489V4 = mo10377a + m10488U2;
                                                int i37222222222222 = m10489V4 + m10487T19 + i36;
                                                i13 += C6150l.m10488U(i37222222222222) + i37222222222222 + m10487T17;
                                                it2 = it;
                                                i17 = i34;
                                                i18 = i35;
                                            }
                                        case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                                            m10489V4 = C6150l.m10488U(((Integer) value).intValue());
                                            int i372222222222222 = m10489V4 + m10487T19 + i36;
                                            i13 += C6150l.m10488U(i372222222222222) + i372222222222222 + m10487T17;
                                            it2 = it;
                                            i17 = i34;
                                            i18 = i35;
                                        case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                                            m10489V4 = C6150l.m10489V(((Integer) value).intValue());
                                            int i3722222222222222 = m10489V4 + m10487T19 + i36;
                                            i13 += C6150l.m10488U(i3722222222222222) + i3722222222222222 + m10487T17;
                                            it2 = it;
                                            i17 = i34;
                                            i18 = i35;
                                        case UrlRequest.Status.READING_RESPONSE /* 14 */:
                                            ((Integer) value).getClass();
                                            m10489V4 = 4;
                                            int i37222222222222222 = m10489V4 + m10487T19 + i36;
                                            i13 += C6150l.m10488U(i37222222222222222) + i37222222222222222 + m10487T17;
                                            it2 = it;
                                            i17 = i34;
                                            i18 = i35;
                                        case AbstractC12295c.f51960e /* 15 */:
                                            ((Long) value).getClass();
                                            m10489V4 = 8;
                                            int i372222222222222222 = m10489V4 + m10487T19 + i36;
                                            i13 += C6150l.m10488U(i372222222222222222) + i372222222222222222 + m10487T17;
                                            it2 = it;
                                            i17 = i34;
                                            i18 = i35;
                                        case 16:
                                            int intValue = ((Integer) value).intValue();
                                            m10489V4 = C6150l.m10488U((intValue >> 31) ^ (intValue << 1));
                                            int i3722222222222222222 = m10489V4 + m10487T19 + i36;
                                            i13 += C6150l.m10488U(i3722222222222222222) + i3722222222222222222 + m10487T17;
                                            it2 = it;
                                            i17 = i34;
                                            i18 = i35;
                                        case 17:
                                            long longValue = ((Long) value).longValue();
                                            m10489V4 = C6150l.m10489V((longValue << 1) ^ (longValue >> 63));
                                            int i37222222222222222222 = m10489V4 + m10487T19 + i36;
                                            i13 += C6150l.m10488U(i37222222222222222222) + i37222222222222222222 + m10487T17;
                                            it2 = it;
                                            i17 = i34;
                                            i18 = i35;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                case 1:
                                    it = it2;
                                    ((Float) key).getClass();
                                    m10489V3 = 4;
                                    int i362 = m10489V3 + m10487T18;
                                    int m10487T192 = C6150l.m10487T(2);
                                    c6169u0 = (C6169u0) c6491a.f26215o;
                                    if (c6169u0 == c6167t0) {
                                    }
                                    switch (c6169u0.ordinal()) {
                                    }
                                case 2:
                                    it = it2;
                                    m10489V3 = C6150l.m10489V(((Long) key).longValue());
                                    int i3622 = m10489V3 + m10487T18;
                                    int m10487T1922 = C6150l.m10487T(2);
                                    c6169u0 = (C6169u0) c6491a.f26215o;
                                    if (c6169u0 == c6167t0) {
                                    }
                                    switch (c6169u0.ordinal()) {
                                    }
                                case 3:
                                    it = it2;
                                    m10489V3 = C6150l.m10489V(((Long) key).longValue());
                                    int i36222 = m10489V3 + m10487T18;
                                    int m10487T19222 = C6150l.m10487T(2);
                                    c6169u0 = (C6169u0) c6491a.f26215o;
                                    if (c6169u0 == c6167t0) {
                                    }
                                    switch (c6169u0.ordinal()) {
                                    }
                                case 4:
                                    it = it2;
                                    m10489V3 = C6150l.m10489V(((Integer) key).intValue());
                                    int i362222 = m10489V3 + m10487T18;
                                    int m10487T192222 = C6150l.m10487T(2);
                                    c6169u0 = (C6169u0) c6491a.f26215o;
                                    if (c6169u0 == c6167t0) {
                                    }
                                    switch (c6169u0.ordinal()) {
                                    }
                                case 5:
                                    it = it2;
                                    ((Long) key).getClass();
                                    m10489V3 = 8;
                                    int i3622222 = m10489V3 + m10487T18;
                                    int m10487T1922222 = C6150l.m10487T(2);
                                    c6169u0 = (C6169u0) c6491a.f26215o;
                                    if (c6169u0 == c6167t0) {
                                    }
                                    switch (c6169u0.ordinal()) {
                                    }
                                case 6:
                                    it = it2;
                                    ((Integer) key).getClass();
                                    m10489V3 = 4;
                                    int i36222222 = m10489V3 + m10487T18;
                                    int m10487T19222222 = C6150l.m10487T(2);
                                    c6169u0 = (C6169u0) c6491a.f26215o;
                                    if (c6169u0 == c6167t0) {
                                    }
                                    switch (c6169u0.ordinal()) {
                                    }
                                case 7:
                                    it = it2;
                                    ((Boolean) key).getClass();
                                    m10489V3 = 1;
                                    int i362222222 = m10489V3 + m10487T18;
                                    int m10487T192222222 = C6150l.m10487T(2);
                                    c6169u0 = (C6169u0) c6491a.f26215o;
                                    if (c6169u0 == c6167t0) {
                                    }
                                    switch (c6169u0.ordinal()) {
                                    }
                                case 8:
                                    it = it2;
                                    m10489V3 = key instanceof C6140g ? C6150l.m10485R((C6140g) key) : C6150l.m10486S((String) key);
                                    int i3622222222 = m10489V3 + m10487T18;
                                    int m10487T1922222222 = C6150l.m10487T(2);
                                    c6169u0 = (C6169u0) c6491a.f26215o;
                                    if (c6169u0 == c6167t0) {
                                    }
                                    switch (c6169u0.ordinal()) {
                                    }
                                case 9:
                                    it = it2;
                                    m10489V3 = ((AbstractC6174x) ((AbstractC6128a) key)).mo10377a(null);
                                    int i36222222222 = m10489V3 + m10487T18;
                                    int m10487T19222222222 = C6150l.m10487T(2);
                                    c6169u0 = (C6169u0) c6491a.f26215o;
                                    if (c6169u0 == c6167t0) {
                                    }
                                    switch (c6169u0.ordinal()) {
                                    }
                                case 10:
                                    it = it2;
                                    int mo10377a4 = ((AbstractC6174x) ((AbstractC6128a) key)).mo10377a(null);
                                    m10489V3 = C6150l.m10488U(mo10377a4) + mo10377a4;
                                    int i362222222222 = m10489V3 + m10487T18;
                                    int m10487T192222222222 = C6150l.m10487T(2);
                                    c6169u0 = (C6169u0) c6491a.f26215o;
                                    if (c6169u0 == c6167t0) {
                                    }
                                    switch (c6169u0.ordinal()) {
                                    }
                                case 11:
                                    it = it2;
                                    if (key instanceof C6140g) {
                                        m10489V3 = C6150l.m10485R((C6140g) key);
                                    } else {
                                        int length = ((byte[]) key).length;
                                        m10489V3 = C6150l.m10488U(length) + length;
                                    }
                                    int i3622222222222 = m10489V3 + m10487T18;
                                    int m10487T1922222222222 = C6150l.m10487T(2);
                                    c6169u0 = (C6169u0) c6491a.f26215o;
                                    if (c6169u0 == c6167t0) {
                                    }
                                    switch (c6169u0.ordinal()) {
                                    }
                                case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                                    it = it2;
                                    m10489V3 = C6150l.m10488U(((Integer) key).intValue());
                                    int i36222222222222 = m10489V3 + m10487T18;
                                    int m10487T19222222222222 = C6150l.m10487T(2);
                                    c6169u0 = (C6169u0) c6491a.f26215o;
                                    if (c6169u0 == c6167t0) {
                                    }
                                    switch (c6169u0.ordinal()) {
                                    }
                                case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                                    it = it2;
                                    m10489V3 = C6150l.m10489V(((Integer) key).intValue());
                                    int i362222222222222 = m10489V3 + m10487T18;
                                    int m10487T192222222222222 = C6150l.m10487T(2);
                                    c6169u0 = (C6169u0) c6491a.f26215o;
                                    if (c6169u0 == c6167t0) {
                                    }
                                    switch (c6169u0.ordinal()) {
                                    }
                                case UrlRequest.Status.READING_RESPONSE /* 14 */:
                                    ((Integer) key).getClass();
                                    it = it2;
                                    m10489V3 = 4;
                                    int i3622222222222222 = m10489V3 + m10487T18;
                                    int m10487T1922222222222222 = C6150l.m10487T(2);
                                    c6169u0 = (C6169u0) c6491a.f26215o;
                                    if (c6169u0 == c6167t0) {
                                    }
                                    switch (c6169u0.ordinal()) {
                                    }
                                case AbstractC12295c.f51960e /* 15 */:
                                    ((Long) key).getClass();
                                    it = it2;
                                    m10489V3 = 8;
                                    int i36222222222222222 = m10489V3 + m10487T18;
                                    int m10487T19222222222222222 = C6150l.m10487T(2);
                                    c6169u0 = (C6169u0) c6491a.f26215o;
                                    if (c6169u0 == c6167t0) {
                                    }
                                    switch (c6169u0.ordinal()) {
                                    }
                                case 16:
                                    int intValue2 = ((Integer) key).intValue();
                                    m10489V3 = C6150l.m10488U((intValue2 >> 31) ^ (intValue2 << 1));
                                    it = it2;
                                    int i362222222222222222 = m10489V3 + m10487T18;
                                    int m10487T192222222222222222 = C6150l.m10487T(2);
                                    c6169u0 = (C6169u0) c6491a.f26215o;
                                    if (c6169u0 == c6167t0) {
                                    }
                                    switch (c6169u0.ordinal()) {
                                    }
                                case 17:
                                    long longValue2 = ((Long) key).longValue();
                                    m10489V3 = C6150l.m10489V((longValue2 << 1) ^ (longValue2 >> 63));
                                    it = it2;
                                    int i3622222222222222222 = m10489V3 + m10487T18;
                                    int m10487T1922222222222222222 = C6150l.m10487T(2);
                                    c6169u0 = (C6169u0) c6491a.f26215o;
                                    if (c6169u0 == c6167t0) {
                                    }
                                    switch (c6169u0.ordinal()) {
                                    }
                                default:
                                    throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                            }
                        }
                    }
                    i10 = i17;
                    i11 = i18;
                    i19 += i13;
                    i17 = i10;
                    i18 = i11;
                    i16 += 3;
                    i14 = 1;
                    i15 = 1048575;
                case 51:
                    if (c6119q.m10364q(i20, abstractC6174x2, i16)) {
                        m10487T11 = C6150l.m10487T(i20);
                        m10487T15 = m10487T11 + 8;
                        i19 += m10487T15;
                    }
                    i16 += 3;
                    i14 = 1;
                    i15 = 1048575;
                case 52:
                    if (c6119q.m10364q(i20, abstractC6174x2, i16)) {
                        m10487T12 = C6150l.m10487T(i20);
                        m10487T15 = m10487T12 + 4;
                        i19 += m10487T15;
                    }
                    i16 += 3;
                    i14 = 1;
                    i15 = 1048575;
                case 53:
                    if (c6119q.m10364q(i20, abstractC6174x2, i16)) {
                        long m10331A = m10331A(j8, abstractC6174x2);
                        m10487T13 = C6150l.m10487T(i20);
                        m10489V5 = C6150l.m10489V(m10331A);
                        m10487T15 = m10489V5 + m10487T13;
                        i19 += m10487T15;
                    }
                    i16 += 3;
                    i14 = 1;
                    i15 = 1048575;
                case 54:
                    if (c6119q.m10364q(i20, abstractC6174x2, i16)) {
                        long m10331A2 = m10331A(j8, abstractC6174x2);
                        m10487T13 = C6150l.m10487T(i20);
                        m10489V5 = C6150l.m10489V(m10331A2);
                        m10487T15 = m10489V5 + m10487T13;
                        i19 += m10487T15;
                    }
                    i16 += 3;
                    i14 = 1;
                    i15 = 1048575;
                case 55:
                    if (c6119q.m10364q(i20, abstractC6174x2, i16)) {
                        int m10337z = m10337z(j8, abstractC6174x2);
                        m10487T14 = C6150l.m10487T(i20);
                        m10489V6 = C6150l.m10489V(m10337z);
                        m10487T15 = m10489V6 + m10487T14;
                        i19 += m10487T15;
                    }
                    i16 += 3;
                    i14 = 1;
                    i15 = 1048575;
                case 56:
                    if (c6119q.m10364q(i20, abstractC6174x2, i16)) {
                        m10487T11 = C6150l.m10487T(i20);
                        m10487T15 = m10487T11 + 8;
                        i19 += m10487T15;
                    }
                    i16 += 3;
                    i14 = 1;
                    i15 = 1048575;
                case 57:
                    if (c6119q.m10364q(i20, abstractC6174x2, i16)) {
                        m10487T12 = C6150l.m10487T(i20);
                        m10487T15 = m10487T12 + 4;
                        i19 += m10487T15;
                    }
                    i16 += 3;
                    i14 = 1;
                    i15 = 1048575;
                case 58:
                    if (c6119q.m10364q(i20, abstractC6174x2, i16)) {
                        m10487T15 = C6150l.m10487T(i20) + i14;
                        i19 += m10487T15;
                    }
                    i16 += 3;
                    i14 = 1;
                    i15 = 1048575;
                case 59:
                    if (c6119q.m10364q(i20, abstractC6174x2, i16)) {
                        Object object4 = unsafe.getObject(abstractC6174x2, j8);
                        i19 = (object4 instanceof C6140g ? C6150l.m10484Q(i20, (C6140g) object4) : C6150l.m10486S((String) object4) + C6150l.m10487T(i20)) + i19;
                    }
                    i16 += 3;
                    i14 = 1;
                    i15 = 1048575;
                case 60:
                    if (c6119q.m10364q(i20, abstractC6174x2, i16)) {
                        Object object5 = unsafe.getObject(abstractC6174x2, j8);
                        InterfaceC6129a0 m10361m4 = c6119q.m10361m(i16);
                        Class cls21 = AbstractC6131b0.f24669a;
                        int m10487T20 = C6150l.m10487T(i20);
                        int mo10377a5 = ((AbstractC6128a) object5).mo10377a(m10361m4);
                        m10488U3 = C6150l.m10488U(mo10377a5) + mo10377a5 + m10487T20;
                        i19 += m10488U3;
                    }
                    i16 += 3;
                    i14 = 1;
                    i15 = 1048575;
                case 61:
                    if (c6119q.m10364q(i20, abstractC6174x2, i16)) {
                        m10487T15 = C6150l.m10484Q(i20, (C6140g) unsafe.getObject(abstractC6174x2, j8));
                        i19 += m10487T15;
                    }
                    i16 += 3;
                    i14 = 1;
                    i15 = 1048575;
                case 62:
                    if (c6119q.m10364q(i20, abstractC6174x2, i16)) {
                        int m10337z2 = m10337z(j8, abstractC6174x2);
                        m10487T14 = C6150l.m10487T(i20);
                        m10489V6 = C6150l.m10488U(m10337z2);
                        m10487T15 = m10489V6 + m10487T14;
                        i19 += m10487T15;
                    }
                    i16 += 3;
                    i14 = 1;
                    i15 = 1048575;
                case 63:
                    if (c6119q.m10364q(i20, abstractC6174x2, i16)) {
                        int m10337z3 = m10337z(j8, abstractC6174x2);
                        m10487T14 = C6150l.m10487T(i20);
                        m10489V6 = C6150l.m10489V(m10337z3);
                        m10487T15 = m10489V6 + m10487T14;
                        i19 += m10487T15;
                    }
                    i16 += 3;
                    i14 = 1;
                    i15 = 1048575;
                case 64:
                    if (c6119q.m10364q(i20, abstractC6174x2, i16)) {
                        m10487T12 = C6150l.m10487T(i20);
                        m10487T15 = m10487T12 + 4;
                        i19 += m10487T15;
                    }
                    i16 += 3;
                    i14 = 1;
                    i15 = 1048575;
                case 65:
                    if (c6119q.m10364q(i20, abstractC6174x2, i16)) {
                        m10487T11 = C6150l.m10487T(i20);
                        m10487T15 = m10487T11 + 8;
                        i19 += m10487T15;
                    }
                    i16 += 3;
                    i14 = 1;
                    i15 = 1048575;
                case 66:
                    if (c6119q.m10364q(i20, abstractC6174x2, i16)) {
                        int m10337z4 = m10337z(j8, abstractC6174x2);
                        m10487T14 = C6150l.m10487T(i20);
                        m10489V6 = C6150l.m10488U((m10337z4 >> 31) ^ (m10337z4 << 1));
                        m10487T15 = m10489V6 + m10487T14;
                        i19 += m10487T15;
                    }
                    i16 += 3;
                    i14 = 1;
                    i15 = 1048575;
                case 67:
                    if (c6119q.m10364q(i20, abstractC6174x2, i16)) {
                        long m10331A3 = m10331A(j8, abstractC6174x2);
                        m10488U3 = C6150l.m10489V((m10331A3 >> 63) ^ (m10331A3 << i14)) + C6150l.m10487T(i20);
                        i19 += m10488U3;
                    }
                    i16 += 3;
                    i14 = 1;
                    i15 = 1048575;
                case 68:
                    if (c6119q.m10364q(i20, abstractC6174x2, i16)) {
                        AbstractC6128a abstractC6128a = (AbstractC6128a) unsafe.getObject(abstractC6174x2, j8);
                        InterfaceC6129a0 m10361m5 = c6119q.m10361m(i16);
                        m10487T13 = C6150l.m10487T(i20) * 2;
                        m10489V5 = abstractC6128a.mo10377a(m10361m5);
                        m10487T15 = m10489V5 + m10487T13;
                        i19 += m10487T15;
                    }
                    i16 += 3;
                    i14 = 1;
                    i15 = 1048575;
                default:
                    i16 += 3;
                    i14 = 1;
                    i15 = 1048575;
            }
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC6129a0
    /* renamed from: i */
    public final AbstractC6174x mo10357i() {
        this.f24649j.getClass();
        return this.f24644e.m10554i();
    }

    /* renamed from: j */
    public final boolean m10358j(AbstractC6174x abstractC6174x, AbstractC6174x abstractC6174x2, int i8) {
        return m10362n(i8, abstractC6174x) == m10362n(i8, abstractC6174x2);
    }

    /* renamed from: k */
    public final void m10359k(Object obj, int i8, Object obj2) {
        int i9 = this.f24640a[i8];
        if (AbstractC6157o0.f24731c.m10521h(m10347M(i8) & 1048575, obj) == null) {
            return;
        }
        m10360l(i8);
    }

    /* renamed from: l */
    public final void m10360l(int i8) {
        if (this.f24641b[((i8 / 3) * 2) + 1] != null) {
            throw new ClassCastException();
        }
    }

    /* renamed from: m */
    public final InterfaceC6129a0 m10361m(int i8) {
        int i9 = (i8 / 3) * 2;
        Object[] objArr = this.f24641b;
        InterfaceC6129a0 interfaceC6129a0 = (InterfaceC6129a0) objArr[i9];
        if (interfaceC6129a0 != null) {
            return interfaceC6129a0;
        }
        InterfaceC6129a0 m10372a = C6125X.f24658c.m10372a((Class) objArr[i9 + 1]);
        objArr[i9] = m10372a;
        return m10372a;
    }

    /* renamed from: n */
    public final boolean m10362n(int i8, Object obj) {
        int i9 = this.f24640a[i8 + 2];
        long j8 = i9 & 1048575;
        if (j8 == 1048575) {
            int m10347M = m10347M(i8);
            long j9 = m10347M & 1048575;
            switch (m10333L(m10347M)) {
                case 0:
                    if (Double.doubleToRawLongBits(AbstractC6157o0.f24731c.mo10477d(j9, obj)) == 0) {
                        return false;
                    }
                    break;
                case 1:
                    if (Float.floatToRawIntBits(AbstractC6157o0.f24731c.mo10478e(j9, obj)) == 0) {
                        return false;
                    }
                    break;
                case 2:
                    if (AbstractC6157o0.f24731c.m10520g(j9, obj) == 0) {
                        return false;
                    }
                    break;
                case 3:
                    if (AbstractC6157o0.f24731c.m10520g(j9, obj) == 0) {
                        return false;
                    }
                    break;
                case 4:
                    if (AbstractC6157o0.f24731c.m10519f(j9, obj) == 0) {
                        return false;
                    }
                    break;
                case 5:
                    if (AbstractC6157o0.f24731c.m10520g(j9, obj) == 0) {
                        return false;
                    }
                    break;
                case 6:
                    if (AbstractC6157o0.f24731c.m10519f(j9, obj) == 0) {
                        return false;
                    }
                    break;
                case 7:
                    return AbstractC6157o0.f24731c.mo10476c(j9, obj);
                case 8:
                    Object m10521h = AbstractC6157o0.f24731c.m10521h(j9, obj);
                    if (m10521h instanceof String) {
                        return !((String) m10521h).isEmpty();
                    }
                    if (m10521h instanceof C6140g) {
                        return !C6140g.f24691o.equals(m10521h);
                    }
                    throw new IllegalArgumentException();
                case 9:
                    if (AbstractC6157o0.f24731c.m10521h(j9, obj) == null) {
                        return false;
                    }
                    break;
                case 10:
                    return !C6140g.f24691o.equals(AbstractC6157o0.f24731c.m10521h(j9, obj));
                case 11:
                    if (AbstractC6157o0.f24731c.m10519f(j9, obj) == 0) {
                        return false;
                    }
                    break;
                case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                    if (AbstractC6157o0.f24731c.m10519f(j9, obj) == 0) {
                        return false;
                    }
                    break;
                case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                    if (AbstractC6157o0.f24731c.m10519f(j9, obj) == 0) {
                        return false;
                    }
                    break;
                case UrlRequest.Status.READING_RESPONSE /* 14 */:
                    if (AbstractC6157o0.f24731c.m10520g(j9, obj) == 0) {
                        return false;
                    }
                    break;
                case AbstractC12295c.f51960e /* 15 */:
                    if (AbstractC6157o0.f24731c.m10519f(j9, obj) == 0) {
                        return false;
                    }
                    break;
                case 16:
                    if (AbstractC6157o0.f24731c.m10520g(j9, obj) == 0) {
                        return false;
                    }
                    break;
                case 17:
                    if (AbstractC6157o0.f24731c.m10521h(j9, obj) == null) {
                        return false;
                    }
                    break;
                default:
                    throw new IllegalArgumentException();
            }
        } else if (((1 << (i9 >>> 20)) & AbstractC6157o0.f24731c.m10519f(j8, obj)) == 0) {
            return false;
        }
        return true;
    }

    /* renamed from: o */
    public final boolean m10363o(Object obj, int i8, int i9, int i10, int i11) {
        return i9 == 1048575 ? m10362n(i8, obj) : (i10 & i11) != 0;
    }

    /* renamed from: q */
    public final boolean m10364q(int i8, Object obj, int i9) {
        return AbstractC6157o0.f24731c.m10519f((long) (this.f24640a[i9 + 2] & 1048575), obj) == i8;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    /* renamed from: r */
    public final void m10365r(androidx.datastore.preferences.protobuf.C6145i0 r19, java.lang.Object r20, p197X.C5579D r21, androidx.datastore.preferences.protobuf.C6156o r22) {
        /*
            Method dump skipped, instructions count: 1802
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.C6119Q.m10365r(androidx.datastore.preferences.protobuf.i0, java.lang.Object, X.D, androidx.datastore.preferences.protobuf.o):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a1, code lost:
    
        r10.put(r2, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00a4, code lost:
    
        r0.mo10438d(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00a7, code lost:
    
        return;
     */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m10366s(Object obj, int i8, Object obj2, C6156o c6156o, C5579D c5579d) {
        long m10347M = m10347M(i8) & 1048575;
        Object m10521h = AbstractC6157o0.f24731c.m10521h(m10347M, obj);
        C6115M c6115m = this.f24652m;
        if (m10521h == null) {
            c6115m.getClass();
            m10521h = C6114L.f24633n.m10325c();
            AbstractC6157o0.m10541o(m10347M, obj, m10521h);
        } else {
            c6115m.getClass();
            if (!((C6114L) m10521h).f24634m) {
                C6114L m10325c = C6114L.f24633n.m10325c();
                C6115M.m10326a(m10325c, m10521h);
                AbstractC6157o0.m10541o(m10347M, obj, m10325c);
                m10521h = m10325c;
            }
        }
        c6115m.getClass();
        C6114L c6114l = (C6114L) m10521h;
        C6491A c6491a = ((C6113K) obj2).f24632a;
        c5579d.m9221y(2);
        AbstractC6148k abstractC6148k = (AbstractC6148k) c5579d.f22376d;
        int mo10439e = abstractC6148k.mo10439e(abstractC6148k.mo10456v());
        Object obj3 = "";
        C0316g c0316g = (C0316g) c6491a.f26216p;
        Object obj4 = c0316g;
        while (true) {
            try {
                int m9197a = c5579d.m9197a();
                if (m9197a == Integer.MAX_VALUE || abstractC6148k.mo10437c()) {
                    break;
                }
                if (m9197a == 1) {
                    obj3 = c5579d.m9207k((C6165s0) c6491a.f26214n, null, null);
                } else if (m9197a != 2) {
                    try {
                        if (!c5579d.m9222z()) {
                            throw new C6105C("Unable to parse map entry.");
                        }
                    } catch (C6104B unused) {
                        if (!c5579d.m9222z()) {
                            throw new C6105C("Unable to parse map entry.");
                        }
                    }
                } else {
                    obj4 = c5579d.m9207k((C6169u0) c6491a.f26215o, c0316g.getClass(), c6156o);
                }
            } catch (Throwable th) {
                abstractC6148k.mo10438d(mo10439e);
                throw th;
            }
        }
    }

    /* renamed from: t */
    public final void m10367t(Object obj, int i8, Object obj2) {
        if (m10362n(i8, obj2)) {
            long m10347M = m10347M(i8) & 1048575;
            Unsafe unsafe = f24639o;
            Object object = unsafe.getObject(obj2, m10347M);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f24640a[i8] + " is present but null: " + obj2);
            }
            InterfaceC6129a0 m10361m = m10361m(i8);
            if (!m10362n(i8, obj)) {
                if (m10334p(object)) {
                    AbstractC6174x mo10357i = m10361m.mo10357i();
                    m10361m.mo10349a(mo10357i, object);
                    unsafe.putObject(obj, m10347M, mo10357i);
                } else {
                    unsafe.putObject(obj, m10347M, object);
                }
                m10343H(i8, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, m10347M);
            if (!m10334p(object2)) {
                AbstractC6174x mo10357i2 = m10361m.mo10357i();
                m10361m.mo10349a(mo10357i2, object2);
                unsafe.putObject(obj, m10347M, mo10357i2);
                object2 = mo10357i2;
            }
            m10361m.mo10349a(object2, object);
        }
    }

    /* renamed from: u */
    public final void m10368u(Object obj, int i8, Object obj2) {
        int[] iArr = this.f24640a;
        int i9 = iArr[i8];
        if (m10364q(i9, obj2, i8)) {
            long m10347M = m10347M(i8) & 1048575;
            Unsafe unsafe = f24639o;
            Object object = unsafe.getObject(obj2, m10347M);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i8] + " is present but null: " + obj2);
            }
            InterfaceC6129a0 m10361m = m10361m(i8);
            if (!m10364q(i9, obj, i8)) {
                if (m10334p(object)) {
                    AbstractC6174x mo10357i = m10361m.mo10357i();
                    m10361m.mo10349a(mo10357i, object);
                    unsafe.putObject(obj, m10347M, mo10357i);
                } else {
                    unsafe.putObject(obj, m10347M, object);
                }
                m10344I(i9, obj, i8);
                return;
            }
            Object object2 = unsafe.getObject(obj, m10347M);
            if (!m10334p(object2)) {
                AbstractC6174x mo10357i2 = m10361m.mo10357i();
                m10361m.mo10349a(mo10357i2, object2);
                unsafe.putObject(obj, m10347M, mo10357i2);
                object2 = mo10357i2;
            }
            m10361m.mo10349a(object2, object);
        }
    }

    /* renamed from: v */
    public final Object m10369v(int i8, Object obj) {
        InterfaceC6129a0 m10361m = m10361m(i8);
        long m10347M = m10347M(i8) & 1048575;
        if (!m10362n(i8, obj)) {
            return m10361m.mo10357i();
        }
        Object object = f24639o.getObject(obj, m10347M);
        if (m10334p(object)) {
            return object;
        }
        AbstractC6174x mo10357i = m10361m.mo10357i();
        if (object != null) {
            m10361m.mo10349a(mo10357i, object);
        }
        return mo10357i;
    }

    /* renamed from: w */
    public final Object m10370w(int i8, Object obj, int i9) {
        InterfaceC6129a0 m10361m = m10361m(i9);
        if (!m10364q(i8, obj, i9)) {
            return m10361m.mo10357i();
        }
        Object object = f24639o.getObject(obj, m10347M(i9) & 1048575);
        if (m10334p(object)) {
            return object;
        }
        AbstractC6174x mo10357i = m10361m.mo10357i();
        if (object != null) {
            m10361m.mo10349a(mo10357i, object);
        }
        return mo10357i;
    }
}
