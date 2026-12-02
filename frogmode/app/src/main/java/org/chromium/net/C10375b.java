package org.chromium.net;

import android.app.Notification;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ContentProviderClient;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.media.AudioAttributes;
import android.media.browse.MediaBrowser;
import android.media.session.MediaController;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import android.service.media.MediaBrowserService;
import android.support.v4.media.MediaBrowserCompat$MediaItem;
import android.util.Log;
import android.view.ContentInfo;
import android.view.MenuItem;
import androidx.appcompat.widget.ActionMenuView;
import java.io.IOException;
import java.net.BindException;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import p003A2.C0052V;
import p003A2.InterfaceC0084n0;
import p037E2.C0727i;
import p037E2.C0734p;
import p037E2.InterfaceC0728j;
import p037E2.InterfaceC0730l;
import p055G2.RunnableC1237v;
import p071I1.C1667E;
import p129P.AbstractC3489c;
import p172U1.AbstractC4668T;
import p172U1.C4689h;
import p172U1.C4709r;
import p172U1.C4711s;
import p188W.AbstractC5147m;
import p189W0.C5179E;
import p195W6.AbstractC5444k;
import p199X1.AbstractC5617G;
import p248c5.AbstractC6537b;
import p279g2.InterfaceC7465u0;
import p279g2.InterfaceC7467v0;
import p293h7.C7712v0;
import p293h7.C7714w0;
import p293h7.C7716x0;
import p301i6.AbstractC8312K;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8367u;
import p301i6.C8315N;
import p301i6.C8316O;
import p301i6.C8375y;
import p315k0.AbstractC8965a;
import p316k1.AbstractC8970b;
import p317k2.C8991t;
import p335m2.C10127h;
import p339m6.InterfaceC10200y;
import p349o.InterfaceC10315k;
import p349o.InterfaceC10328x;
import p349o.MenuC10317m;
import p349o.SubMenuC10304F;
import p358p.C10421V0;
import p358p.C10457j;
import p358p.InterfaceC10426Y;
import p358p.InterfaceC10467n;
import p362p3.C10592f;
import p363p4.C10615c;
import p363p4.C10616d;
import p363p4.InterfaceC10621i;
import p363p4.InterfaceC10622j;
import p369q1.InterfaceC10676a;
import p394t1.C10940f;
import p394t1.InterfaceC10934c;
import p394t1.InterfaceC10938e;
import p402u2.C11223B;
import p402u2.C11233e;
import p402u2.C11234f;
import p402u2.C11241m;
import p402u2.C11243o;
import p402u2.C11244p;
import p402u2.C11245q;
import p402u2.C11246r;
import p402u2.C11247s;
import p402u2.C11252x;
import p402u2.RunnableC11242n;
import p403u3.C11280a;
import p407v.C11397t;
import p408v0.AbstractC11423b;
import p408v0.C11411A;
import p408v0.C11412B;
import p408v0.C11431j;
import p408v0.C11432k;
import p408v0.C11433l;
import p408v0.C11434m;
import p408v0.C11435n;
import p408v0.C11436o;
import p408v0.C11437p;
import p408v0.C11438q;
import p408v0.C11439r;
import p408v0.C11440s;
import p408v0.C11441t;
import p408v0.C11442u;
import p408v0.C11443v;
import p408v0.C11444w;
import p408v0.C11445x;
import p408v0.C11446y;
import p408v0.C11447z;
import p409v1.C11454g;
import p411v3.C11478N;
import p411v3.C11484U;
import p411v3.C11507i0;
import p411v3.C11515m0;
import p411v3.C11534z;
import p442z0.AbstractC12295c;

/* renamed from: org.chromium.net.b */
/* loaded from: classes3.dex */
public class C10375b implements InterfaceC10377d, InterfaceC10328x, InterfaceC10315k, InterfaceC10426Y, InterfaceC10621i, InterfaceC10676a, InterfaceC10934c, InterfaceC10938e, InterfaceC7467v0, InterfaceC0728j, InterfaceC0084n0, InterfaceC10200y {

    /* renamed from: m */
    public final /* synthetic */ int f44269m;

    /* renamed from: n */
    public Object f44270n;

    public /* synthetic */ C10375b(int i8, Object obj) {
        this.f44269m = i8;
        this.f44270n = obj;
    }

    /* renamed from: N */
    private final /* synthetic */ void m16607N(InterfaceC0730l interfaceC0730l, long j8, long j9, int i8) {
    }

    /* renamed from: O */
    private final /* synthetic */ void m16608O(InterfaceC0730l interfaceC0730l, long j8, long j9, int i8) {
    }

    /* JADX WARN: Code restructure failed: missing block: B:404:0x0170, code lost:
    
        r8 = 0;
     */
    /* JADX WARN: Removed duplicated region for block: B:336:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x02e0  */
    /* renamed from: S */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList m16609S(C10375b c10375b, String str) {
        int i8;
        int i9;
        char charAt;
        char c6;
        int i10;
        char c8;
        long j8;
        char c9;
        int i11;
        int i12;
        char c10;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        long j9;
        long j10;
        boolean z8;
        long j11;
        int floatToRawIntBits;
        int i19;
        int i20;
        int i21;
        long j12;
        char c11;
        long j13;
        ArrayList arrayList = new ArrayList();
        int length = str.length();
        int i22 = 0;
        while (true) {
            i8 = 32;
            if (i22 >= length || AbstractC5444k.m9029i(str.charAt(i22), 32) > 0) {
                break;
            }
            i22++;
        }
        while (length > i22 && AbstractC5444k.m9029i(str.charAt(length - 1), 32) <= 0) {
            length--;
        }
        int i23 = 0;
        while (i22 < length) {
            while (true) {
                i9 = i22 + 1;
                charAt = str.charAt(i22);
                int i24 = charAt | ' ';
                if ((i24 - 122) * (i24 - 97) <= 0 && i24 != 101) {
                    break;
                }
                if (i9 >= length) {
                    charAt = 0;
                    break;
                }
                i22 = i9;
            }
            if (charAt != 0) {
                if ((charAt | ' ') != 122) {
                    i23 = 0;
                    while (true) {
                        if (i9 >= length || AbstractC5444k.m9029i(str.charAt(i9), i8) > 0) {
                            if (i9 == length) {
                                i10 = i23;
                                c8 = ' ';
                                j13 = (i9 << 32) | (Float.floatToRawIntBits(Float.NaN) & 4294967295L);
                                j8 = 4294967295L;
                                c6 = 1;
                            } else {
                                i10 = i23;
                                c8 = ' ';
                                char charAt2 = str.charAt(i9);
                                boolean z9 = charAt2 == '-';
                                c6 = 1;
                                if (z9) {
                                    i11 = i9 + 1;
                                    if (i11 == length) {
                                        j13 = (i11 << 32) | (Float.floatToRawIntBits(Float.NaN) & 4294967295L);
                                        j8 = 4294967295L;
                                    } else {
                                        j8 = 4294967295L;
                                        c9 = str.charAt(i11);
                                        if (((char) (c9 - '0')) >= '\n' && c9 != '.') {
                                            j11 = i11 << 32;
                                            j12 = Float.floatToRawIntBits(Float.NaN);
                                            j13 = j11 | (j12 & j8);
                                        }
                                    }
                                } else {
                                    j8 = 4294967295L;
                                    c9 = charAt2;
                                    i11 = i9;
                                }
                                int length2 = str.length();
                                int i25 = i11;
                                long j14 = 0;
                                while (i25 != length) {
                                    int i26 = c9 - '0';
                                    if (((char) i26) >= '\n') {
                                        break;
                                    }
                                    int i27 = i9;
                                    j14 = (j14 * 10) + i26;
                                    i25++;
                                    c9 = i25 < length2 ? str.charAt(i25) : (char) 0;
                                    i9 = i27;
                                }
                                int i28 = i9;
                                int i29 = i25 - i11;
                                if (i25 == length || c9 != '.') {
                                    i12 = i25;
                                    c10 = 16;
                                    i13 = i12;
                                    i14 = i13;
                                    i15 = 0;
                                } else {
                                    int i30 = i25 + 1;
                                    i14 = i30;
                                    c10 = 16;
                                    while (true) {
                                        if (length - i14 < 4) {
                                            i12 = i25;
                                            break;
                                        }
                                        i12 = i25;
                                        long charAt3 = str.charAt(i14) | (str.charAt(i14 + 1) << 16) | (str.charAt(i14 + 2) << 32) | (str.charAt(i14 + 3) << 48);
                                        long j15 = charAt3 - 13511005043687472L;
                                        int i31 = (((charAt3 + 19703549022044230L) | j15) & (-35747867511423104L)) != 0 ? -1 : (int) ((j15 * 281475406208040961L) >>> 48);
                                        if (i31 < 0) {
                                            break;
                                        }
                                        j14 = (j14 * 10000) + i31;
                                        i14 += 4;
                                        i25 = i12;
                                    }
                                    if (i14 < length2) {
                                        c11 = str.charAt(i14);
                                        while (i14 != length) {
                                            int i32 = c11 - '0';
                                            if (((char) i32) >= '\n') {
                                                break;
                                            }
                                            j14 = (j14 * 10) + i32;
                                            i14++;
                                            if (i14 < length2) {
                                                c11 = str.charAt(i14);
                                            }
                                        }
                                        i15 = i30 - i14;
                                        i29 -= i15;
                                        c9 = c11;
                                        i13 = i30;
                                    }
                                    c11 = 0;
                                }
                                if (i29 == 0) {
                                    j11 = i14 << 32;
                                    floatToRawIntBits = Float.floatToRawIntBits(Float.NaN);
                                } else {
                                    if ((c9 | ' ') == 101) {
                                        i17 = i14 + 1;
                                        char charAt4 = i17 < length2 ? str.charAt(i17) : (char) 0;
                                        boolean z10 = charAt4 == '-';
                                        if (z10 || charAt4 == '+') {
                                            i17 = i14 + 2;
                                        }
                                        char charAt5 = str.charAt(i17);
                                        i18 = 0;
                                        while (true) {
                                            if (i17 == length) {
                                                i16 = i28;
                                                i21 = i15;
                                                break;
                                            }
                                            int i33 = charAt5 - '0';
                                            i16 = i28;
                                            i21 = i15;
                                            if (((char) i33) >= '\n') {
                                                break;
                                            }
                                            if (i18 < 1024) {
                                                i18 = (i18 * 10) + i33;
                                            }
                                            i17++;
                                            charAt5 = i17 < length2 ? str.charAt(i17) : (char) 0;
                                            i28 = i16;
                                            i15 = i21;
                                        }
                                        if (z10) {
                                            i18 = -i18;
                                        }
                                        i15 = i21 + i18;
                                    } else {
                                        i16 = i28;
                                        i17 = i14;
                                        i18 = 0;
                                    }
                                    int i34 = 19;
                                    if (i29 > 19) {
                                        int i35 = i11;
                                        char charAt6 = str.charAt(i11);
                                        j9 = Long.MIN_VALUE;
                                        while (true) {
                                            if (i17 == length) {
                                                break;
                                            }
                                            if (charAt6 != '0' && charAt6 != '.') {
                                                i34 = 19;
                                                break;
                                            }
                                            if (charAt6 == '0') {
                                                i29--;
                                            }
                                            i35++;
                                            charAt6 = i35 < length2 ? str.charAt(i35) : (char) 0;
                                            i34 = 19;
                                        }
                                        if (i29 > i34) {
                                            char charAt7 = str.charAt(i11);
                                            long j16 = 0;
                                            while (true) {
                                                i19 = i11;
                                                if (i11 == i12 || Long.compare(j16 ^ Long.MIN_VALUE, -8223372036854775808L) >= 0) {
                                                    break;
                                                }
                                                j16 = (j16 * 10) + (charAt7 - '0');
                                                i11 = i19 + 1;
                                                charAt7 = i11 < length2 ? str.charAt(i11) : (char) 0;
                                            }
                                            if (Long.compare(j16 ^ Long.MIN_VALUE, -8223372036854775808L) >= 0) {
                                                i15 = (i12 - i19) + i18;
                                            } else {
                                                char charAt8 = str.charAt(i13);
                                                int i36 = i13;
                                                while (true) {
                                                    i20 = i36;
                                                    if (i36 == i14 || Long.compare(j16 ^ Long.MIN_VALUE, -8223372036854775808L) >= 0) {
                                                        break;
                                                    }
                                                    j16 = (j16 * 10) + (charAt8 - '0');
                                                    i36 = i20 + 1;
                                                    charAt8 = i36 < length2 ? str.charAt(i36) : (char) 0;
                                                }
                                                i15 = (i13 - i20) + i18;
                                            }
                                            j10 = j16;
                                            z8 = true;
                                            if (-10 > i15 && i15 < 11 && !z8 && Long.compare(j10 ^ j9, -9223372036837998592L) <= 0) {
                                                float f8 = j10;
                                                float[] fArr = AbstractC11423b.f48487a;
                                                float f9 = i15 < 0 ? f8 / fArr[-i15] : f8 * fArr[i15];
                                                if (z9) {
                                                    f9 = -f9;
                                                }
                                                j11 = i17 << 32;
                                                floatToRawIntBits = Float.floatToRawIntBits(f9);
                                            } else if (j10 != 0) {
                                                j11 = i17 << 32;
                                                floatToRawIntBits = Float.floatToRawIntBits(z9 ? -0.0f : 0.0f);
                                            } else if (-126 > i15 || i15 >= 128) {
                                                String substring = str.substring(i16, i17);
                                                AbstractC5444k.m9027g(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                                                j11 = i17 << 32;
                                                floatToRawIntBits = Float.floatToRawIntBits(Float.parseFloat(substring));
                                            } else {
                                                long j17 = AbstractC11423b.f48488b[i15 + 325];
                                                int numberOfLeadingZeros = Long.numberOfLeadingZeros(j10);
                                                long j18 = j10 << numberOfLeadingZeros;
                                                long j19 = j18 & j8;
                                                long j20 = j18 >>> 32;
                                                long j21 = j17 & j8;
                                                long j22 = j17 >>> 32;
                                                long j23 = j20 * j22;
                                                long j24 = j22 * j19;
                                                long j25 = j23 + ((((j20 * j21) + ((j19 * j21) >>> 32)) + (j24 & j8)) >>> 32) + (j24 >>> 32);
                                                int i37 = (int) (j25 >>> 63);
                                                long j26 = j25 >>> (i37 + 9);
                                                int i38 = numberOfLeadingZeros + (i37 ^ 1);
                                                long j27 = j25 & 511;
                                                if (j27 == 511 || (j27 == 0 && (j26 & 3) == 1)) {
                                                    String substring2 = str.substring(i16, i17);
                                                    AbstractC5444k.m9027g(substring2, "this as java.lang.String…ing(startIndex, endIndex)");
                                                    j11 = i17 << 32;
                                                    floatToRawIntBits = Float.floatToRawIntBits(Float.parseFloat(substring2));
                                                } else {
                                                    long j28 = (j26 + 1) >>> 1;
                                                    if (j28 >= 9007199254740992L) {
                                                        i38--;
                                                        j28 = 4503599627370496L;
                                                    }
                                                    long j29 = j28 & (-4503599627370497L);
                                                    long j30 = ((((i15 * 217706) >> c10) + 1024) + 63) - i38;
                                                    if (j30 < 1 || j30 > 2046) {
                                                        String substring3 = str.substring(i16, i17);
                                                        AbstractC5444k.m9027g(substring3, "this as java.lang.String…ing(startIndex, endIndex)");
                                                        j11 = i17 << 32;
                                                        floatToRawIntBits = Float.floatToRawIntBits(Float.parseFloat(substring3));
                                                    } else {
                                                        j11 = i17 << 32;
                                                        floatToRawIntBits = Float.floatToRawIntBits((float) Double.longBitsToDouble(j29 | (j30 << 52) | (z9 ? j9 : 0L)));
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        j9 = Long.MIN_VALUE;
                                    }
                                    j10 = j14;
                                    z8 = false;
                                    if (-10 > i15) {
                                    }
                                    if (j10 != 0) {
                                    }
                                }
                                j12 = floatToRawIntBits;
                                j13 = j11 | (j12 & j8);
                            }
                            int i39 = (int) (j13 >>> c8);
                            float intBitsToFloat = Float.intBitsToFloat((int) (j13 & j8));
                            if (Float.isNaN(intBitsToFloat)) {
                                i9 = i39;
                                i23 = i10;
                            } else {
                                float[] fArr2 = (float[]) c10375b.f44270n;
                                int i40 = i10 + 1;
                                fArr2[i10] = intBitsToFloat;
                                if (i40 >= fArr2.length) {
                                    float[] fArr3 = new float[i40 * 2];
                                    c10375b.f44270n = fArr3;
                                    System.arraycopy(fArr2, 0, fArr3, 0, fArr2.length);
                                }
                                i23 = i40;
                                i9 = i39;
                            }
                            while (i9 < length && str.charAt(i9) == ',') {
                                i9++;
                            }
                            if (i9 >= length || Float.isNaN(intBitsToFloat)) {
                                break;
                            }
                            i8 = 32;
                        } else {
                            i9++;
                        }
                    }
                } else {
                    c6 = 1;
                }
                float[] fArr4 = (float[]) c10375b.f44270n;
                if (charAt == 'z' || charAt == 'Z') {
                    arrayList.add(C11432k.f48571c);
                } else {
                    int i41 = 2;
                    if (charAt == 'm') {
                        int i42 = i23 - 2;
                        if (i42 >= 0) {
                            arrayList.add(new C11444w(fArr4[0], fArr4[c6]));
                            while (i41 <= i42) {
                                arrayList.add(new C11443v(fArr4[i41], fArr4[i41 + 1]));
                                i41 += 2;
                            }
                        }
                    } else {
                        if (charAt == 'M') {
                            int i43 = i23 - 2;
                            if (i43 >= 0) {
                                arrayList.add(new C11436o(fArr4[0], fArr4[c6]));
                                while (i41 <= i43) {
                                    arrayList.add(new C11435n(fArr4[i41], fArr4[i41 + 1]));
                                    i41 += 2;
                                }
                            }
                        } else if (charAt == 'l') {
                            int i44 = i23 - 2;
                            for (int i45 = 0; i45 <= i44; i45 += 2) {
                                arrayList.add(new C11443v(fArr4[i45], fArr4[i45 + 1]));
                            }
                        } else if (charAt == 'L') {
                            int i46 = i23 - 2;
                            for (int i47 = 0; i47 <= i46; i47 += 2) {
                                arrayList.add(new C11435n(fArr4[i47], fArr4[i47 + 1]));
                            }
                        } else if (charAt == 'h') {
                            int i48 = i23 - 1;
                            for (int i49 = 0; i49 <= i48; i49++) {
                                arrayList.add(new C11442u(fArr4[i49]));
                            }
                        } else if (charAt == 'H') {
                            int i50 = i23 - 1;
                            for (int i51 = 0; i51 <= i50; i51++) {
                                arrayList.add(new C11434m(fArr4[i51]));
                            }
                        } else if (charAt == 'v') {
                            int i52 = i23 - 1;
                            for (int i53 = 0; i53 <= i52; i53++) {
                                arrayList.add(new C11411A(fArr4[i53]));
                            }
                        } else if (charAt == 'V') {
                            int i54 = i23 - 1;
                            for (int i55 = 0; i55 <= i54; i55++) {
                                arrayList.add(new C11412B(fArr4[i55]));
                            }
                        } else if (charAt == 'c') {
                            int i56 = i23 - 6;
                            for (int i57 = 0; i57 <= i56; i57 += 6) {
                                arrayList.add(new C11441t(fArr4[i57], fArr4[i57 + 1], fArr4[i57 + 2], fArr4[i57 + 3], fArr4[i57 + 4], fArr4[i57 + 5]));
                            }
                        } else if (charAt == 'C') {
                            int i58 = i23 - 6;
                            for (int i59 = 0; i59 <= i58; i59 += 6) {
                                arrayList.add(new C11433l(fArr4[i59], fArr4[i59 + 1], fArr4[i59 + 2], fArr4[i59 + 3], fArr4[i59 + 4], fArr4[i59 + 5]));
                            }
                        } else if (charAt == 's') {
                            int i60 = i23 - 4;
                            for (int i61 = 0; i61 <= i60; i61 += 4) {
                                arrayList.add(new C11446y(fArr4[i61], fArr4[i61 + 1], fArr4[i61 + 2], fArr4[i61 + 3]));
                            }
                        } else if (charAt == 'S') {
                            int i62 = i23 - 4;
                            for (int i63 = 0; i63 <= i62; i63 += 4) {
                                arrayList.add(new C11438q(fArr4[i63], fArr4[i63 + 1], fArr4[i63 + 2], fArr4[i63 + 3]));
                            }
                        } else if (charAt == 'q') {
                            int i64 = i23 - 4;
                            for (int i65 = 0; i65 <= i64; i65 += 4) {
                                arrayList.add(new C11445x(fArr4[i65], fArr4[i65 + 1], fArr4[i65 + 2], fArr4[i65 + 3]));
                            }
                        } else if (charAt == 'Q') {
                            int i66 = i23 - 4;
                            for (int i67 = 0; i67 <= i66; i67 += 4) {
                                arrayList.add(new C11437p(fArr4[i67], fArr4[i67 + 1], fArr4[i67 + 2], fArr4[i67 + 3]));
                            }
                        } else if (charAt == 't') {
                            int i68 = i23 - 2;
                            for (int i69 = 0; i69 <= i68; i69 += 2) {
                                arrayList.add(new C11447z(fArr4[i69], fArr4[i69 + 1]));
                            }
                        } else if (charAt == 'T') {
                            int i70 = i23 - 2;
                            for (int i71 = 0; i71 <= i70; i71 += 2) {
                                arrayList.add(new C11439r(fArr4[i71], fArr4[i71 + 1]));
                            }
                        } else if (charAt == 'a') {
                            int i72 = i23 - 7;
                            for (int i73 = 0; i73 <= i72; i73 += 7) {
                                arrayList.add(new C11440s(fArr4[i73], fArr4[i73 + 1], fArr4[i73 + 2], Float.compare(fArr4[i73 + 3], 0.0f) != 0, Float.compare(fArr4[i73 + 4], 0.0f) != 0, fArr4[i73 + 5], fArr4[i73 + 6]));
                            }
                        } else {
                            if (charAt != 'A') {
                                throw new IllegalArgumentException("Unknown command for: " + charAt);
                            }
                            int i74 = i23 - 7;
                            for (int i75 = 0; i75 <= i74; i75 += 7) {
                                arrayList.add(new C11431j(fArr4[i75], fArr4[i75 + 1], fArr4[i75 + 2], Float.compare(fArr4[i75 + 3], 0.0f) != 0, Float.compare(fArr4[i75 + 4], 0.0f) != 0, fArr4[i75 + 5], fArr4[i75 + 6]));
                            }
                        }
                        i22 = i9;
                        i8 = 32;
                    }
                }
                i22 = i9;
                i8 = 32;
            } else {
                i22 = i9;
            }
        }
        return arrayList;
    }

    @Override // p279g2.InterfaceC7467v0
    /* renamed from: A */
    public InterfaceC7465u0[] mo8654A() {
        return (InterfaceC7465u0[]) this.f44270n;
    }

    @Override // org.chromium.net.InterfaceC10377d
    /* renamed from: B */
    public FileChannel mo8655B() {
        ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) this.f44270n;
        if (parcelFileDescriptor.getStatSize() != -1) {
            return new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor).getChannel();
        }
        parcelFileDescriptor.close();
        throw new IllegalArgumentException("Not a file: " + parcelFileDescriptor);
    }

    @Override // p363p4.InterfaceC10621i
    /* renamed from: C */
    public int mo11333C() {
        return 0;
    }

    @Override // p349o.InterfaceC10315k
    /* renamed from: E */
    public void mo14676E(MenuC10317m menuC10317m) {
        C10421V0 c10421v0 = ((ActionMenuView) this.f44270n).f24221G;
        if (c10421v0 != null) {
            c10421v0.mo14676E(menuC10317m);
        }
    }

    @Override // p394t1.InterfaceC10934c
    /* renamed from: F */
    public void mo16611F(int i8) {
        ((ContentInfo.Builder) this.f44270n).setFlags(i8);
    }

    /* renamed from: G */
    public void m16612G(String str, String str2) {
        String m18452a = C11241m.m18452a(str.trim());
        String trim = str2.trim();
        C5179E c5179e = (C5179E) this.f44270n;
        c5179e.getClass();
        AbstractC8367u.m13978f(m18452a, trim);
        C8375y c8375y = (C8375y) c5179e.f20878n;
        if (c8375y == null) {
            c8375y = C8375y.m13999a();
            c5179e.f20878n = c8375y;
        }
        AbstractC8312K abstractC8312K = (AbstractC8312K) c8375y.get(m18452a);
        if (abstractC8312K == null) {
            C8316O c8316o = AbstractC8318Q.f35904n;
            AbstractC8367u.m13979g(4, "expectedSize");
            abstractC8312K = new C8315N(4);
            C8375y c8375y2 = (C8375y) c5179e.f20878n;
            if (c8375y2 == null) {
                c8375y2 = C8375y.m13999a();
                c5179e.f20878n = c8375y2;
            }
            c8375y2.put(m18452a, abstractC8312K);
        }
        abstractC8312K.mo13906c(trim);
    }

    /* renamed from: H */
    public void m16613H(List list) {
        for (int i8 = 0; i8 < list.size(); i8++) {
            String str = (String) list.get(i8);
            String str2 = AbstractC5617G.f22445a;
            String[] split = str.split(":\\s?", 2);
            if (split.length == 2) {
                m16612G(split[0], split[1]);
            }
        }
    }

    /* renamed from: I */
    public C11280a mo16614I() {
        return new C11280a(((AudioAttributes.Builder) this.f44270n).build());
    }

    /* renamed from: J */
    public void m16615J(float f8, float[] fArr) {
        int i8;
        C11397t[][] c11397tArr = (C11397t[][]) this.f44270n;
        int i9 = 0;
        float f9 = c11397tArr[0][0].f48350a;
        if (f8 >= f9 && f8 <= c11397tArr[c11397tArr.length - 1][0].f48351b) {
            int length = c11397tArr.length;
            boolean z8 = false;
            for (int i10 = 0; i10 < length; i10++) {
                int i11 = 0;
                int i12 = 0;
                while (i11 < fArr.length) {
                    C11397t c11397t = c11397tArr[i10][i12];
                    if (f8 <= c11397t.f48351b) {
                        if (c11397t.f48367r) {
                            float f10 = c11397t.f48350a;
                            float f11 = c11397t.f48360k;
                            float f12 = c11397t.f48354e;
                            float f13 = c11397t.f48352c;
                            fArr[i11] = ((f12 - f13) * (f8 - f10) * f11) + f13;
                            float f14 = (f8 - f10) * f11;
                            float f15 = c11397t.f48355f;
                            float f16 = c11397t.f48353d;
                            fArr[i11 + 1] = ((f15 - f16) * f14) + f16;
                        } else {
                            c11397t.m18624c(f8);
                            C11397t c11397t2 = c11397tArr[i10][i12];
                            fArr[i11] = (c11397t2.f48361l * c11397t2.f48357h) + c11397t2.f48363n;
                            fArr[i11 + 1] = (c11397t2.f48362m * c11397t2.f48358i) + c11397t2.f48364o;
                        }
                        z8 = true;
                    }
                    i11 += 2;
                    i12++;
                }
                if (z8) {
                    return;
                }
            }
            return;
        }
        if (f8 > c11397tArr[c11397tArr.length - 1][0].f48351b) {
            int length2 = c11397tArr.length - 1;
            i8 = length2;
            f9 = c11397tArr[c11397tArr.length - 1][0].f48351b;
        } else {
            i8 = 0;
        }
        float f17 = f8 - f9;
        int i13 = 0;
        while (i9 < fArr.length) {
            C11397t c11397t3 = c11397tArr[i8][i13];
            if (c11397t3.f48367r) {
                float f18 = c11397t3.f48350a;
                float f19 = c11397t3.f48360k;
                float f20 = c11397t3.f48354e;
                float f21 = c11397t3.f48352c;
                fArr[i9] = (c11397t3.f48363n * f17) + ((f20 - f21) * (f9 - f18) * f19) + f21;
                float f22 = (f9 - f18) * f19;
                float f23 = c11397t3.f48355f;
                float f24 = c11397t3.f48353d;
                fArr[i9 + 1] = (c11397t3.f48364o * f17) + ((f23 - f24) * f22) + f24;
            } else {
                c11397t3.m18624c(f9);
                C11397t c11397t4 = c11397tArr[i8][i13];
                fArr[i9] = (c11397t4.m18622a() * f17) + (c11397t4.f48361l * c11397t4.f48357h) + c11397t4.f48363n;
                C11397t c11397t5 = c11397tArr[i8][i13];
                fArr[i9 + 1] = (c11397t5.m18623b() * f17) + (c11397t5.f48362m * c11397t5.f48358i) + c11397t5.f48364o;
            }
            i9 += 2;
            i13++;
        }
    }

    /* renamed from: K */
    public void m16616K(float f8, float[] fArr) {
        C11397t[][] c11397tArr = (C11397t[][]) this.f44270n;
        float f9 = c11397tArr[0][0].f48350a;
        if (f8 < f9) {
            f8 = f9;
        } else if (f8 > c11397tArr[c11397tArr.length - 1][0].f48351b) {
            f8 = c11397tArr[c11397tArr.length - 1][0].f48351b;
        }
        int length = c11397tArr.length;
        boolean z8 = false;
        for (int i8 = 0; i8 < length; i8++) {
            int i9 = 0;
            int i10 = 0;
            while (i9 < fArr.length) {
                C11397t c11397t = c11397tArr[i8][i10];
                if (f8 <= c11397t.f48351b) {
                    if (c11397t.f48367r) {
                        fArr[i9] = c11397t.f48363n;
                        fArr[i9 + 1] = c11397t.f48364o;
                    } else {
                        c11397t.m18624c(f8);
                        fArr[i9] = c11397tArr[i8][i10].m18622a();
                        fArr[i9 + 1] = c11397tArr[i8][i10].m18623b();
                    }
                    z8 = true;
                }
                i9 += 2;
                i10++;
            }
            if (z8) {
                return;
            }
        }
    }

    /* renamed from: L */
    public void m16617L(long j8, long j9) {
        C11507i0 c11507i0 = (C11507i0) this.f44270n;
        C10592f c10592f = c11507i0.f48938r;
        c10592f.getClass();
        boolean z8 = true;
        AbstractC3489c.m6489z(j8 >= 0 || j8 == -9223372036854775807L);
        c10592f.f45032a = j8;
        if (j9 <= 0 && j9 != -1) {
            z8 = false;
        }
        AbstractC3489c.m6488y("Invalid file size = " + j9, z8);
        c10592f.f45033b = j9;
        C11515m0 c11515m0 = c11507i0.f48940t;
        c11515m0.getClass();
        c11515m0.m18782g();
        c11515m0.f48991j.m9244d(null, 4, 0, 0).m9239b();
    }

    /* renamed from: M */
    public void m16618M(String str, List list, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putString("data_media_item_id", str);
        bundle2.putBundle("data_options", bundle);
        bundle2.putBundle("data_notify_children_changed_options", null);
        if (list != null) {
            bundle2.putParcelableArrayList("data_media_item_list", AbstractC6537b.m11517v(list, MediaBrowserCompat$MediaItem.CREATOR));
        }
        Message obtain = Message.obtain();
        obtain.what = 3;
        obtain.arg1 = 2;
        obtain.setData(bundle2);
        ((Messenger) this.f44270n).send(obtain);
    }

    /* renamed from: P */
    public void m16619P(C0052V c0052v) {
        boolean z8 = c0052v instanceof C11246r;
        C11245q c11245q = (C11245q) this.f44270n;
        if (!z8 || c11245q.f47822H) {
            c11245q.f47834x = c0052v;
        } else {
            C11245q.m18457e(c11245q);
        }
    }

    /* renamed from: Q */
    public void m16620Q(long j8, AbstractC8318Q abstractC8318Q) {
        C11233e c11233e;
        ArrayList arrayList = new ArrayList(abstractC8318Q.size());
        for (int i8 = 0; i8 < abstractC8318Q.size(); i8++) {
            String path = ((C11223B) abstractC8318Q.get(i8)).f47676c.getPath();
            path.getClass();
            arrayList.add(path);
        }
        for (int i9 = 0; i9 < ((C11245q) this.f44270n).f47828r.size(); i9++) {
            if (!arrayList.contains(((C11243o) ((C11245q) this.f44270n).f47828r.get(i9)).f47806b.f47735n.f47847b.getPath())) {
                C11247s c11247s = (C11247s) ((C11245q) this.f44270n).f47829s.f44270n;
                c11247s.f47844y = false;
                c11247s.m18461z();
                if (((C11245q) this.f44270n).m18458i()) {
                    C11245q c11245q = (C11245q) this.f44270n;
                    c11245q.f47817C = true;
                    c11245q.f47836z = -9223372036854775807L;
                    c11245q.f47835y = -9223372036854775807L;
                    c11245q.f47815A = -9223372036854775807L;
                }
            }
        }
        for (int i10 = 0; i10 < abstractC8318Q.size(); i10++) {
            C11223B c11223b = (C11223B) abstractC8318Q.get(i10);
            C11245q c11245q2 = (C11245q) this.f44270n;
            Uri uri = c11223b.f47676c;
            int i11 = 0;
            while (true) {
                ArrayList arrayList2 = c11245q2.f47827q;
                if (i11 >= arrayList2.size()) {
                    c11233e = null;
                    break;
                }
                if (!((C11244p) arrayList2.get(i11)).f47812d) {
                    C11243o c11243o = ((C11244p) arrayList2.get(i11)).f47809a;
                    if (c11243o.f47806b.f47735n.f47847b.equals(uri)) {
                        c11233e = c11243o.f47806b;
                        break;
                    }
                }
                i11++;
            }
            if (c11233e != null) {
                long j9 = c11223b.f47674a;
                if (j9 != -9223372036854775807L) {
                    C11234f c11234f = c11233e.f47741t;
                    c11234f.getClass();
                    if (!c11234f.f47753h) {
                        c11233e.f47741t.f47754i = j9;
                    }
                }
                int i12 = c11223b.f47675b;
                C11234f c11234f2 = c11233e.f47741t;
                c11234f2.getClass();
                if (!c11234f2.f47753h) {
                    c11233e.f47741t.f47755j = i12;
                }
                if (((C11245q) this.f44270n).m18458i()) {
                    C11245q c11245q3 = (C11245q) this.f44270n;
                    if (c11245q3.f47836z == c11245q3.f47835y) {
                        long j10 = c11223b.f47674a;
                        c11233e.f47744w = j8;
                        c11233e.f47745x = j10;
                    }
                }
            }
        }
        if (!((C11245q) this.f44270n).m18458i()) {
            C11245q c11245q4 = (C11245q) this.f44270n;
            long j11 = c11245q4.f47815A;
            if (j11 == -9223372036854775807L || !c11245q4.f47822H) {
                return;
            }
            c11245q4.mo77t(j11);
            ((C11245q) this.f44270n).f47815A = -9223372036854775807L;
            return;
        }
        C11245q c11245q5 = (C11245q) this.f44270n;
        long j12 = c11245q5.f47836z;
        long j13 = c11245q5.f47835y;
        if (j12 == j13) {
            c11245q5.f47836z = -9223372036854775807L;
            c11245q5.f47835y = -9223372036854775807L;
        } else {
            c11245q5.f47836z = -9223372036854775807L;
            c11245q5.mo77t(j13);
        }
    }

    /* renamed from: R */
    public void m16621R(String str, IOException iOException) {
        ((C11245q) this.f44270n).f47833w = iOException == null ? new IOException(str) : new IOException(str, iOException);
    }

    /* renamed from: T */
    public void mo16622T(Uri uri, Bundle bundle) {
        if (Uri.EMPTY.equals(uri)) {
            throw new IllegalArgumentException("You must specify a non-empty Uri for playFromUri.");
        }
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable("android.support.v4.media.session.action.ARGUMENT_URI", uri);
        bundle2.putBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS", bundle);
        m16627Y("android.support.v4.media.session.action.PLAY_FROM_URI", bundle2);
    }

    /* renamed from: U */
    public void mo16623U() {
        m16627Y("android.support.v4.media.session.action.PREPARE", null);
    }

    /* renamed from: V */
    public void mo16624V(String str, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putString("android.support.v4.media.session.action.ARGUMENT_MEDIA_ID", str);
        bundle2.putBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS", bundle);
        m16627Y("android.support.v4.media.session.action.PREPARE_FROM_MEDIA_ID", bundle2);
    }

    /* renamed from: W */
    public void mo16625W(String str, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putString("android.support.v4.media.session.action.ARGUMENT_QUERY", str);
        bundle2.putBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS", bundle);
        m16627Y("android.support.v4.media.session.action.PREPARE_FROM_SEARCH", bundle2);
    }

    /* renamed from: X */
    public void mo16626X(Uri uri, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable("android.support.v4.media.session.action.ARGUMENT_URI", uri);
        bundle2.putBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS", bundle);
        m16627Y("android.support.v4.media.session.action.PREPARE_FROM_URI", bundle2);
    }

    /* renamed from: Y */
    public void m16627Y(String str, Bundle bundle) {
        if (str != null && ((str.equals("android.support.v4.media.session.action.FOLLOW") || str.equals("android.support.v4.media.session.action.UNFOLLOW")) && (bundle == null || !bundle.containsKey("android.support.v4.media.session.ARGUMENT_MEDIA_ATTRIBUTE")))) {
            throw new IllegalArgumentException(AbstractC5147m.m8443n("An extra field android.support.v4.media.session.ARGUMENT_MEDIA_ATTRIBUTE is required for this action ", str, "."));
        }
        ((MediaController.TransportControls) this.f44270n).sendCustomAction(str, bundle);
    }

    /* renamed from: Z */
    public void m16628Z(Object obj) {
        boolean z8 = obj instanceof List;
        ArrayList arrayList = null;
        MediaBrowserService.Result result = (MediaBrowserService.Result) this.f44270n;
        if (!z8) {
            if (!(obj instanceof Parcel)) {
                result.sendResult(null);
                return;
            }
            Parcel parcel = (Parcel) obj;
            parcel.setDataPosition(0);
            result.sendResult(MediaBrowser.MediaItem.CREATOR.createFromParcel(parcel));
            parcel.recycle();
            return;
        }
        List<Parcel> list = (List) obj;
        if (list != null) {
            arrayList = new ArrayList(list.size());
            for (Parcel parcel2 : list) {
                parcel2.setDataPosition(0);
                arrayList.add((MediaBrowser.MediaItem) MediaBrowser.MediaItem.CREATOR.createFromParcel(parcel2));
                parcel2.recycle();
            }
        }
        result.sendResult(arrayList);
    }

    /* renamed from: a0 */
    public void mo16629a0(float f8) {
        if (f8 == 0.0f) {
            throw new IllegalArgumentException("speed must not be zero");
        }
        Bundle bundle = new Bundle();
        bundle.putFloat("android.support.v4.media.session.action.ARGUMENT_PLAYBACK_SPEED", f8);
        m16627Y("android.support.v4.media.session.action.SET_PLAYBACK_SPEED", bundle);
    }

    @Override // p394t1.InterfaceC10934c
    /* renamed from: b */
    public C10940f mo16630b() {
        ContentInfo build;
        build = ((ContentInfo.Builder) this.f44270n).build();
        return new C10940f(new C10375b(build));
    }

    /* renamed from: b0 */
    public C10375b mo16631b0(int i8) {
        if (i8 == 16) {
            i8 = 12;
        }
        ((AudioAttributes.Builder) this.f44270n).setUsage(i8);
        return this;
    }

    @Override // p363p4.InterfaceC10621i
    /* renamed from: c */
    public C10616d mo11334c(C10615c c10615c) {
        return null;
    }

    /* renamed from: c0 */
    public /* bridge */ void mo16632c0(int i8) {
        mo16631b0(i8);
    }

    @Override // p369q1.InterfaceC10676a
    public void close() {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.f44270n;
        if (contentProviderClient != null) {
            contentProviderClient.release();
        }
    }

    @Override // p339m6.InterfaceC10200y
    /* renamed from: d */
    public void mo107d(Object obj) {
        C4711s c4711s;
        boolean hasGainmap;
        Bitmap bitmap = (Bitmap) obj;
        ((C11484U) this.f44270n).f48796u = 50;
        C4709r c4709r = new C4709r();
        c4709r.f18488u = bitmap.getHeight();
        c4709r.f18487t = bitmap.getWidth();
        c4709r.f18480m = AbstractC4668T.m7742q("image/raw");
        c4709r.f18456C = C4689h.f18340i;
        C4711s c4711s2 = new C4711s(c4709r);
        try {
            if (((C11484U) this.f44270n).f48792q && Build.VERSION.SDK_INT >= 34) {
                hasGainmap = bitmap.hasGainmap();
                if (hasGainmap) {
                    C4709r m7810a = c4711s2.m7810a();
                    m7810a.f18480m = AbstractC4668T.m7742q("image/jpeg_r");
                    c4711s = new C4711s(m7810a);
                    ((C11484U) this.f44270n).f48791p.mo10091b(2, c4711s2);
                    ((C11484U) this.f44270n).f48793r.submit(new RunnableC1237v(this, bitmap, c4711s, 18));
                    return;
                }
            }
            ((C11484U) this.f44270n).f48791p.mo10091b(2, c4711s2);
            ((C11484U) this.f44270n).f48793r.submit(new RunnableC1237v(this, bitmap, c4711s, 18));
            return;
        } catch (RuntimeException e3) {
            ((C11484U) this.f44270n).f48791p.mo10100i(C11478N.m18732a(1000, e3));
            return;
        }
        c4711s = c4711s2;
    }

    @Override // p349o.InterfaceC10328x
    /* renamed from: e */
    public void mo14704e(MenuC10317m menuC10317m, boolean z8) {
        if (menuC10317m instanceof SubMenuC10304F) {
            ((SubMenuC10304F) menuC10317m).f43982z.mo16477k().m16499c(false);
        }
        InterfaceC10328x interfaceC10328x = ((C10457j) this.f44270n).f44495q;
        if (interfaceC10328x != null) {
            interfaceC10328x.mo14704e(menuC10317m, z8);
        }
    }

    @Override // p363p4.InterfaceC10621i
    /* renamed from: h */
    public int mo11337h() {
        return 0;
    }

    @Override // p394t1.InterfaceC10938e
    /* renamed from: i */
    public ClipData mo16633i() {
        ClipData clip;
        clip = ((ContentInfo) this.f44270n).getClip();
        return clip;
    }

    @Override // p369q1.InterfaceC10676a
    /* renamed from: j */
    public Cursor mo732j(Uri uri, String[] strArr, String[] strArr2) {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.f44270n;
        if (contentProviderClient == null) {
            return null;
        }
        try {
            return contentProviderClient.query(uri, strArr, "query = ?", strArr2, null, null);
        } catch (RemoteException e3) {
            Log.w("FontsProvider", "Unable to query the content provider", e3);
            return null;
        }
    }

    @Override // p037E2.InterfaceC0728j
    /* renamed from: k */
    public C0727i mo244k(InterfaceC0730l interfaceC0730l, long j8, long j9, IOException iOException, int i8) {
        switch (this.f44269m) {
            case AbstractC12295c.f51960e /* 15 */:
                C11233e c11233e = (C11233e) interfaceC0730l;
                C11245q c11245q = (C11245q) this.f44270n;
                if (!c11245q.f47819E) {
                    c11245q.f47833w = iOException;
                } else if (iOException.getCause() instanceof BindException) {
                    int i9 = c11245q.f47821G;
                    c11245q.f47821G = i9 + 1;
                    if (i9 < 3) {
                        break;
                    }
                } else {
                    c11245q.f47834x = new C0052V(c11233e.f47735n.f47847b.toString(), iOException);
                }
                break;
            default:
                if (!((C11252x) this.f44270n).f47864r) {
                    C8991t c8991t = ((C11252x) this.f44270n).f47859m;
                }
                break;
        }
        return C0734p.f2567q;
    }

    @Override // p394t1.InterfaceC10934c
    /* renamed from: m */
    public void mo16635m(Bundle bundle) {
        ((ContentInfo.Builder) this.f44270n).setExtras(bundle);
    }

    @Override // p037E2.InterfaceC0728j
    /* renamed from: n */
    public void mo245n(InterfaceC0730l interfaceC0730l, long j8, long j9) {
        switch (this.f44269m) {
            case AbstractC12295c.f51960e /* 15 */:
                C11233e c11233e = (C11233e) interfaceC0730l;
                C11245q c11245q = (C11245q) this.f44270n;
                if (c11245q.mo159p() != 0) {
                    int i8 = 0;
                    while (true) {
                        ArrayList arrayList = c11245q.f47827q;
                        if (i8 < arrayList.size()) {
                            C11244p c11244p = (C11244p) arrayList.get(i8);
                            if (c11244p.f47809a.f47806b == c11233e) {
                                c11244p.m18454a();
                            } else {
                                i8++;
                            }
                        }
                    }
                    c11245q.f47826p.f47783A = 1;
                    break;
                } else if (!c11245q.f47822H) {
                    C11245q.m18457e(c11245q);
                    break;
                }
                break;
            default:
                break;
        }
    }

    @Override // p339m6.InterfaceC10200y
    /* renamed from: o */
    public void mo117o(Throwable th) {
        ((C11484U) this.f44270n).f48791p.mo10100i(C11478N.m18732a(2000, th));
    }

    @Override // p394t1.InterfaceC10938e
    /* renamed from: p */
    public int mo16636p() {
        int flags;
        flags = ((ContentInfo) this.f44270n).getFlags();
        return flags;
    }

    @Override // p037E2.InterfaceC0728j
    /* renamed from: q */
    public /* synthetic */ void mo246q(InterfaceC0730l interfaceC0730l, long j8, long j9, int i8) {
        int i9 = this.f44269m;
    }

    @Override // p349o.InterfaceC10315k
    /* renamed from: r */
    public boolean mo14691r(MenuC10317m menuC10317m, MenuItem menuItem) {
        InterfaceC10467n interfaceC10467n = ((ActionMenuView) this.f44270n).f24226L;
        if (interfaceC10467n == null) {
            return false;
        }
        Iterator it = ((CopyOnWriteArrayList) ((C10421V0) interfaceC10467n).f44388m.f24260S.f26215o).iterator();
        while (it.hasNext()) {
            if (((C1667E) it.next()).f5845a.m3655p()) {
                return true;
            }
        }
        return false;
    }

    @Override // p394t1.InterfaceC10938e
    /* renamed from: s */
    public ContentInfo mo16637s() {
        return (ContentInfo) this.f44270n;
    }

    @Override // p279g2.InterfaceC7467v0
    public int size() {
        return ((InterfaceC7465u0[]) this.f44270n).length;
    }

    public String toString() {
        switch (this.f44269m) {
            case 10:
                return "ContentInfoCompat{" + ((ContentInfo) this.f44270n) + "}";
            default:
                return super.toString();
        }
    }

    @Override // p394t1.InterfaceC10934c
    /* renamed from: u */
    public void mo16639u(Uri uri) {
        ((ContentInfo.Builder) this.f44270n).setLinkUri(uri);
    }

    @Override // p349o.InterfaceC10328x
    /* renamed from: v */
    public boolean mo14705v(MenuC10317m menuC10317m) {
        C10457j c10457j = (C10457j) this.f44270n;
        if (menuC10317m == c10457j.f44493o) {
            return false;
        }
        ((SubMenuC10304F) menuC10317m).f43981A.getClass();
        c10457j.getClass();
        InterfaceC10328x interfaceC10328x = c10457j.f44495q;
        if (interfaceC10328x != null) {
            return interfaceC10328x.mo14705v(menuC10317m);
        }
        return false;
    }

    @Override // p003A2.InterfaceC0084n0
    /* renamed from: w */
    public void mo248w() {
        C11245q c11245q = (C11245q) this.f44270n;
        c11245q.f47824n.post(new RunnableC11242n(c11245q, 1));
    }

    @Override // p394t1.InterfaceC10938e
    /* renamed from: x */
    public int mo16640x() {
        int source;
        source = ((ContentInfo) this.f44270n).getSource();
        return source;
    }

    @Override // p037E2.InterfaceC0728j
    /* renamed from: y */
    public /* bridge */ /* synthetic */ void mo250y(InterfaceC0730l interfaceC0730l, long j8, long j9, boolean z8) {
        switch (this.f44269m) {
            case AbstractC12295c.f51960e /* 15 */:
                break;
            default:
                break;
        }
    }

    @Override // p363p4.InterfaceC10621i
    /* renamed from: z */
    public void mo11345z(C10615c c10615c, Bitmap bitmap, Map map) {
        ((InterfaceC10622j) this.f44270n).mo2039i(c10615c, bitmap, map, AbstractC8970b.m15036u(bitmap));
    }

    public C10375b(int[] iArr, float[] fArr, float[][] fArr2) {
        int i8;
        this.f44269m = 23;
        int length = fArr.length - 1;
        C11397t[][] c11397tArr = new C11397t[length][];
        int i9 = 0;
        int i10 = 1;
        int i11 = 1;
        while (i9 < length) {
            int i12 = iArr[i9];
            if (i12 == 0) {
                i8 = 3;
            } else if (i12 == 1) {
                i10 = 1;
                i8 = 1;
            } else if (i12 == 2) {
                i10 = 2;
                i8 = 2;
            } else if (i12 != 3) {
                i8 = i12 != 4 ? i12 != 5 ? i11 : 5 : 4;
            } else {
                i10 = i10 == 1 ? 2 : 1;
                i8 = i10;
            }
            float[] fArr3 = fArr2[i9];
            int length2 = (fArr3.length % 2) + (fArr3.length / 2);
            C11397t[] c11397tArr2 = new C11397t[length2];
            for (int i13 = 0; i13 < length2; i13++) {
                int i14 = i13 * 2;
                float f8 = fArr[i9];
                int i15 = i9 + 1;
                float f9 = fArr[i15];
                float[] fArr4 = fArr2[i9];
                float f10 = fArr4[i14];
                int i16 = i14 + 1;
                float f11 = fArr4[i16];
                float[] fArr5 = fArr2[i15];
                c11397tArr2[i13] = new C11397t(i8, f8, f9, f10, f11, fArr5[i14], fArr5[i16]);
            }
            c11397tArr[i9] = c11397tArr2;
            i9++;
            i11 = i8;
        }
        this.f44270n = c11397tArr;
    }

    public C10375b(C11534z[] c11534zArr) {
        this.f44269m = 26;
        C8315N c8315n = new C8315N(4);
        c8315n.m13905b(c11534zArr);
        this.f44270n = c8315n;
    }

    public C10375b(ArrayList arrayList) {
        this.f44269m = 26;
        C8315N c8315n = new C8315N(4);
        c8315n.m13908e(arrayList);
        this.f44270n = c8315n;
    }

    public C10375b(int i8) {
        this.f44269m = i8;
        switch (i8) {
            case 18:
                this.f44270n = new AudioAttributes.Builder();
                break;
            case 24:
                break;
            default:
                this.f44270n = new C5179E(17, false);
                break;
        }
    }

    @Override // p279g2.InterfaceC7467v0
    /* renamed from: a */
    public void mo8656a() {
    }

    @Override // p363p4.InterfaceC10621i
    /* renamed from: g */
    public void mo11336g() {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C10375b(String str, int i8, String str2) {
        this(14);
        this.f44269m = 14;
        m16612G("User-Agent", str);
        m16612G("CSeq", String.valueOf(i8));
        if (str2 != null) {
            m16612G("Session", str2);
        }
    }

    public C10375b(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.f44269m = 25;
        if (Build.VERSION.SDK_INT >= 25) {
            this.f44270n = new C11454g(uri, clipDescription, uri2);
        } else {
            this.f44270n = new C10127h(uri, clipDescription, uri2, 14);
        }
    }

    @Override // p363p4.InterfaceC10621i
    /* renamed from: f */
    public void mo11335f(int i8) {
    }

    @Override // p358p.InterfaceC10426Y
    /* renamed from: l */
    public void mo16634l(int i8) {
    }

    @Override // p358p.InterfaceC10426Y
    /* renamed from: t */
    public void mo16638t(int i8) {
    }

    @Override // p358p.InterfaceC10426Y
    /* renamed from: D */
    public void mo16610D(int i8, float f8) {
    }

    public C10375b(C7716x0 c7716x0) {
        this.f44269m = 5;
        C7712v0 c7712v0 = C7712v0.f31556u;
        C7714w0 c7714w0 = C7714w0.f31558u;
        this.f44270n = c7716x0;
    }

    public C10375b(Notification notification) {
        this.f44269m = 12;
        notification.getClass();
        this.f44270n = notification;
    }

    public C10375b(Context context, Uri uri) {
        this.f44269m = 6;
        this.f44270n = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    public C10375b(ContentInfo contentInfo) {
        this.f44269m = 10;
        contentInfo.getClass();
        this.f44270n = AbstractC8965a.m14975m(contentInfo);
    }

    public C10375b(ClipData clipData, int i8) {
        this.f44269m = 9;
        this.f44270n = AbstractC8965a.m14973k(clipData, i8);
    }
}
