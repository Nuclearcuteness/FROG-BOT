package p023C5;

import android.accounts.Account;
import android.app.PendingIntent;
import android.net.Uri;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.BinderWrapper;
import java.util.ArrayList;
import org.chromium.net.UrlRequest;
import p038E3.C0770c0;
import p038E3.C0772d0;
import p038E3.C0793v;
import p040E5.C0876d;
import p040E5.C0881i;
import p040E5.C0897y;
import p049F5.C1088D;
import p049F5.C1089E;
import p049F5.C1095c;
import p058G5.AbstractC1302e;
import p058G5.C1298a;
import p058G5.C1299b;
import p058G5.C1301d;
import p058G5.C1303f;
import p071I1.C1671I;
import p071I1.C1677O;
import p071I1.C1681T;
import p071I1.C1690b;
import p071I1.C1692c;
import p083J5.C1931c;
import p083J5.C1932d;
import p083J5.C1952x;
import p101L5.C2959a;
import p101L5.C2961c;
import p126O5.C3474a;
import p134P5.C3544g;
import p134P5.C3546i;
import p134P5.C3547j;
import p134P5.C3551n;
import p134P5.C3552o;
import p442z0.AbstractC12295c;

/* renamed from: C5.a */
/* loaded from: classes3.dex */
public final class C0463a implements Parcelable.Creator {

    /* renamed from: a */
    public final /* synthetic */ int f1623a;

    public /* synthetic */ C0463a(int i8) {
        this.f1623a = i8;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f1623a) {
            case 0:
                int m2723d0 = AbstractC1302e.m2723d0(parcel);
                String str = null;
                String str2 = null;
                String str3 = null;
                String str4 = null;
                Uri uri = null;
                String str5 = null;
                String str6 = null;
                ArrayList arrayList = null;
                String str7 = null;
                String str8 = null;
                long j8 = 0;
                int i8 = 0;
                while (parcel.dataPosition() < m2723d0) {
                    int readInt = parcel.readInt();
                    switch ((char) readInt) {
                        case 1:
                            i8 = AbstractC1302e.m2712V(parcel, readInt);
                            break;
                        case 2:
                            str = AbstractC1302e.m2739u(parcel, readInt);
                            break;
                        case 3:
                            str2 = AbstractC1302e.m2739u(parcel, readInt);
                            break;
                        case 4:
                            str3 = AbstractC1302e.m2739u(parcel, readInt);
                            break;
                        case 5:
                            str4 = AbstractC1302e.m2739u(parcel, readInt);
                            break;
                        case 6:
                            uri = (Uri) AbstractC1302e.m2738t(parcel, readInt, Uri.CREATOR);
                            break;
                        case 7:
                            str5 = AbstractC1302e.m2739u(parcel, readInt);
                            break;
                        case '\b':
                            j8 = AbstractC1302e.m2713W(parcel, readInt);
                            break;
                        case '\t':
                            str6 = AbstractC1302e.m2739u(parcel, readInt);
                            break;
                        case '\n':
                            arrayList = AbstractC1302e.m2742x(parcel, readInt, Scope.CREATOR);
                            break;
                        case 11:
                            str7 = AbstractC1302e.m2739u(parcel, readInt);
                            break;
                        case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                            str8 = AbstractC1302e.m2739u(parcel, readInt);
                            break;
                        default:
                            AbstractC1302e.m2718a0(parcel, readInt);
                            break;
                    }
                }
                AbstractC1302e.m2743y(parcel, m2723d0);
                return new GoogleSignInAccount(i8, str, str2, str3, str4, uri, str5, j8, str6, arrayList, str7, str8);
            case 1:
                C0793v c0793v = new C0793v();
                c0793v.f2850m = parcel.readInt();
                c0793v.f2851n = parcel.readInt();
                c0793v.f2852o = parcel.readInt() == 1;
                return c0793v;
            case 2:
                C0770c0 c0770c0 = new C0770c0();
                c0770c0.f2699m = parcel.readInt();
                c0770c0.f2700n = parcel.readInt();
                c0770c0.f2702p = parcel.readInt() == 1;
                int readInt2 = parcel.readInt();
                if (readInt2 > 0) {
                    int[] iArr = new int[readInt2];
                    c0770c0.f2701o = iArr;
                    parcel.readIntArray(iArr);
                }
                return c0770c0;
            case 3:
                C0772d0 c0772d0 = new C0772d0();
                c0772d0.f2708m = parcel.readInt();
                c0772d0.f2709n = parcel.readInt();
                int readInt3 = parcel.readInt();
                c0772d0.f2710o = readInt3;
                if (readInt3 > 0) {
                    int[] iArr2 = new int[readInt3];
                    c0772d0.f2711p = iArr2;
                    parcel.readIntArray(iArr2);
                }
                int readInt4 = parcel.readInt();
                c0772d0.f2712q = readInt4;
                if (readInt4 > 0) {
                    int[] iArr3 = new int[readInt4];
                    c0772d0.f2713r = iArr3;
                    parcel.readIntArray(iArr3);
                }
                c0772d0.f2715t = parcel.readInt() == 1;
                c0772d0.f2716u = parcel.readInt() == 1;
                c0772d0.f2717v = parcel.readInt() == 1;
                c0772d0.f2714s = parcel.readArrayList(C0770c0.class.getClassLoader());
                return c0772d0;
            case 4:
                int m2723d02 = AbstractC1302e.m2723d0(parcel);
                boolean z8 = false;
                while (parcel.dataPosition() < m2723d02) {
                    int readInt5 = parcel.readInt();
                    if (((char) readInt5) != 2) {
                        AbstractC1302e.m2718a0(parcel, readInt5);
                    } else {
                        z8 = AbstractC1302e.m2708R(parcel, readInt5);
                    }
                }
                AbstractC1302e.m2743y(parcel, m2723d02);
                return new C1088D(z8);
            case 5:
                int m2723d03 = AbstractC1302e.m2723d0(parcel);
                int i9 = 0;
                while (parcel.dataPosition() < m2723d03) {
                    int readInt6 = parcel.readInt();
                    if (((char) readInt6) != 2) {
                        AbstractC1302e.m2718a0(parcel, readInt6);
                    } else {
                        i9 = AbstractC1302e.m2712V(parcel, readInt6);
                    }
                }
                AbstractC1302e.m2743y(parcel, m2723d03);
                return new C1089E(i9);
            case 6:
                int m2723d04 = AbstractC1302e.m2723d0(parcel);
                String str9 = null;
                ArrayList arrayList2 = null;
                C0881i c0881i = null;
                C1298a c1298a = null;
                ArrayList arrayList3 = null;
                C1088D c1088d = null;
                C1089E c1089e = null;
                double d8 = 0.0d;
                boolean z9 = false;
                boolean z10 = false;
                boolean z11 = false;
                boolean z12 = false;
                boolean z13 = false;
                boolean z14 = false;
                boolean z15 = false;
                boolean z16 = false;
                while (parcel.dataPosition() < m2723d04) {
                    int readInt7 = parcel.readInt();
                    switch ((char) readInt7) {
                        case 2:
                            str9 = AbstractC1302e.m2739u(parcel, readInt7);
                            break;
                        case 3:
                            arrayList2 = AbstractC1302e.m2740v(parcel, readInt7);
                            break;
                        case 4:
                            z9 = AbstractC1302e.m2708R(parcel, readInt7);
                            break;
                        case 5:
                            c0881i = (C0881i) AbstractC1302e.m2738t(parcel, readInt7, C0881i.CREATOR);
                            break;
                        case 6:
                            z10 = AbstractC1302e.m2708R(parcel, readInt7);
                            break;
                        case 7:
                            c1298a = (C1298a) AbstractC1302e.m2738t(parcel, readInt7, C1298a.CREATOR);
                            break;
                        case '\b':
                            z11 = AbstractC1302e.m2708R(parcel, readInt7);
                            break;
                        case '\t':
                            d8 = AbstractC1302e.m2710T(parcel, readInt7);
                            break;
                        case '\n':
                            z12 = AbstractC1302e.m2708R(parcel, readInt7);
                            break;
                        case 11:
                            z13 = AbstractC1302e.m2708R(parcel, readInt7);
                            break;
                        case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                            z14 = AbstractC1302e.m2708R(parcel, readInt7);
                            break;
                        case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                            arrayList3 = AbstractC1302e.m2740v(parcel, readInt7);
                            break;
                        case UrlRequest.Status.READING_RESPONSE /* 14 */:
                            z15 = AbstractC1302e.m2708R(parcel, readInt7);
                            break;
                        case AbstractC12295c.f51960e /* 15 */:
                            AbstractC1302e.m2712V(parcel, readInt7);
                            break;
                        case 16:
                            z16 = AbstractC1302e.m2708R(parcel, readInt7);
                            break;
                        case 17:
                            c1088d = (C1088D) AbstractC1302e.m2738t(parcel, readInt7, C1088D.CREATOR);
                            break;
                        case 18:
                            c1089e = (C1089E) AbstractC1302e.m2738t(parcel, readInt7, C1089E.CREATOR);
                            break;
                        default:
                            AbstractC1302e.m2718a0(parcel, readInt7);
                            break;
                    }
                }
                AbstractC1302e.m2743y(parcel, m2723d04);
                return new C1095c(str9, arrayList2, z9, c0881i, z10, c1298a, z11, d8, z12, z13, z14, arrayList3, z15, z16, c1088d, c1089e);
            case 7:
                int m2723d05 = AbstractC1302e.m2723d0(parcel);
                String str10 = null;
                String str11 = null;
                IBinder iBinder = null;
                C1303f c1303f = null;
                boolean z17 = false;
                boolean z18 = false;
                while (parcel.dataPosition() < m2723d05) {
                    int readInt8 = parcel.readInt();
                    switch ((char) readInt8) {
                        case 2:
                            str10 = AbstractC1302e.m2739u(parcel, readInt8);
                            break;
                        case 3:
                            str11 = AbstractC1302e.m2739u(parcel, readInt8);
                            break;
                        case 4:
                            iBinder = AbstractC1302e.m2711U(parcel, readInt8);
                            break;
                        case 5:
                            c1303f = (C1303f) AbstractC1302e.m2738t(parcel, readInt8, C1303f.CREATOR);
                            break;
                        case 6:
                            z17 = AbstractC1302e.m2708R(parcel, readInt8);
                            break;
                        case 7:
                            z18 = AbstractC1302e.m2708R(parcel, readInt8);
                            break;
                        default:
                            AbstractC1302e.m2718a0(parcel, readInt8);
                            break;
                    }
                }
                AbstractC1302e.m2743y(parcel, m2723d05);
                return new C1298a(str10, str11, iBinder, c1303f, z17, z18);
            case 8:
                int m2723d06 = AbstractC1302e.m2723d0(parcel);
                ArrayList arrayList4 = null;
                int[] iArr4 = null;
                String str12 = null;
                IBinder iBinder2 = null;
                long j9 = 0;
                int i10 = 0;
                int i11 = 0;
                int i12 = 0;
                int i13 = 0;
                int i14 = 0;
                int i15 = 0;
                int i16 = 0;
                int i17 = 0;
                int i18 = 0;
                int i19 = 0;
                int i20 = 0;
                int i21 = 0;
                int i22 = 0;
                int i23 = 0;
                int i24 = 0;
                int i25 = 0;
                int i26 = 0;
                int i27 = 0;
                int i28 = 0;
                int i29 = 0;
                int i30 = 0;
                int i31 = 0;
                int i32 = 0;
                int i33 = 0;
                int i34 = 0;
                int i35 = 0;
                int i36 = 0;
                boolean z19 = false;
                boolean z20 = false;
                while (parcel.dataPosition() < m2723d06) {
                    int readInt9 = parcel.readInt();
                    switch ((char) readInt9) {
                        case 2:
                            arrayList4 = AbstractC1302e.m2740v(parcel, readInt9);
                            break;
                        case 3:
                            iArr4 = AbstractC1302e.m2736r(parcel, readInt9);
                            break;
                        case 4:
                            j9 = AbstractC1302e.m2713W(parcel, readInt9);
                            break;
                        case 5:
                            str12 = AbstractC1302e.m2739u(parcel, readInt9);
                            break;
                        case 6:
                            i10 = AbstractC1302e.m2712V(parcel, readInt9);
                            break;
                        case 7:
                            i11 = AbstractC1302e.m2712V(parcel, readInt9);
                            break;
                        case '\b':
                            i12 = AbstractC1302e.m2712V(parcel, readInt9);
                            break;
                        case '\t':
                            i13 = AbstractC1302e.m2712V(parcel, readInt9);
                            break;
                        case '\n':
                            i14 = AbstractC1302e.m2712V(parcel, readInt9);
                            break;
                        case 11:
                            i15 = AbstractC1302e.m2712V(parcel, readInt9);
                            break;
                        case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                            i16 = AbstractC1302e.m2712V(parcel, readInt9);
                            break;
                        case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                            i17 = AbstractC1302e.m2712V(parcel, readInt9);
                            break;
                        case UrlRequest.Status.READING_RESPONSE /* 14 */:
                            i18 = AbstractC1302e.m2712V(parcel, readInt9);
                            break;
                        case AbstractC12295c.f51960e /* 15 */:
                            i19 = AbstractC1302e.m2712V(parcel, readInt9);
                            break;
                        case 16:
                            i20 = AbstractC1302e.m2712V(parcel, readInt9);
                            break;
                        case 17:
                            i21 = AbstractC1302e.m2712V(parcel, readInt9);
                            break;
                        case 18:
                            i22 = AbstractC1302e.m2712V(parcel, readInt9);
                            break;
                        case 19:
                            i23 = AbstractC1302e.m2712V(parcel, readInt9);
                            break;
                        case 20:
                            i24 = AbstractC1302e.m2712V(parcel, readInt9);
                            break;
                        case 21:
                            i25 = AbstractC1302e.m2712V(parcel, readInt9);
                            break;
                        case 22:
                            i26 = AbstractC1302e.m2712V(parcel, readInt9);
                            break;
                        case 23:
                            i27 = AbstractC1302e.m2712V(parcel, readInt9);
                            break;
                        case 24:
                            i28 = AbstractC1302e.m2712V(parcel, readInt9);
                            break;
                        case 25:
                            i29 = AbstractC1302e.m2712V(parcel, readInt9);
                            break;
                        case 26:
                            i30 = AbstractC1302e.m2712V(parcel, readInt9);
                            break;
                        case 27:
                            i31 = AbstractC1302e.m2712V(parcel, readInt9);
                            break;
                        case 28:
                            i32 = AbstractC1302e.m2712V(parcel, readInt9);
                            break;
                        case 29:
                            i33 = AbstractC1302e.m2712V(parcel, readInt9);
                            break;
                        case 30:
                            i34 = AbstractC1302e.m2712V(parcel, readInt9);
                            break;
                        case 31:
                            i35 = AbstractC1302e.m2712V(parcel, readInt9);
                            break;
                        case ' ':
                            i36 = AbstractC1302e.m2712V(parcel, readInt9);
                            break;
                        case '!':
                            iBinder2 = AbstractC1302e.m2711U(parcel, readInt9);
                            break;
                        case '\"':
                            z19 = AbstractC1302e.m2708R(parcel, readInt9);
                            break;
                        case '#':
                            z20 = AbstractC1302e.m2708R(parcel, readInt9);
                            break;
                        default:
                            AbstractC1302e.m2718a0(parcel, readInt9);
                            break;
                    }
                }
                AbstractC1302e.m2743y(parcel, m2723d06);
                return new C1303f(arrayList4, iArr4, j9, str12, i10, i11, i12, i13, i14, i15, i16, i17, i18, i19, i20, i21, i22, i23, i24, i25, i26, i27, i28, i29, i30, i31, i32, i33, i34, i35, i36, iBinder2, z19, z20);
            case 9:
                int m2723d07 = AbstractC1302e.m2723d0(parcel);
                int i37 = 0;
                int i38 = 0;
                int i39 = 0;
                while (parcel.dataPosition() < m2723d07) {
                    int readInt10 = parcel.readInt();
                    char c6 = (char) readInt10;
                    if (c6 == 2) {
                        i37 = AbstractC1302e.m2712V(parcel, readInt10);
                    } else if (c6 == 3) {
                        i38 = AbstractC1302e.m2712V(parcel, readInt10);
                    } else if (c6 != 4) {
                        AbstractC1302e.m2718a0(parcel, readInt10);
                    } else {
                        i39 = AbstractC1302e.m2712V(parcel, readInt10);
                    }
                }
                AbstractC1302e.m2743y(parcel, m2723d07);
                return new C1299b(i37, i38, i39);
            case 10:
                int m2723d08 = AbstractC1302e.m2723d0(parcel);
                String str13 = null;
                String str14 = null;
                int i40 = 0;
                while (parcel.dataPosition() < m2723d08) {
                    int readInt11 = parcel.readInt();
                    char c8 = (char) readInt11;
                    if (c8 == 2) {
                        str13 = AbstractC1302e.m2739u(parcel, readInt11);
                    } else if (c8 == 3) {
                        i40 = AbstractC1302e.m2712V(parcel, readInt11);
                    } else if (c8 != 4) {
                        AbstractC1302e.m2718a0(parcel, readInt11);
                    } else {
                        str14 = AbstractC1302e.m2739u(parcel, readInt11);
                    }
                }
                AbstractC1302e.m2743y(parcel, m2723d08);
                return new C1301d(str13, i40, str14);
            case 11:
                return new C1690b(parcel);
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                return new C1692c(parcel);
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                C1671I c1671i = new C1671I();
                c1671i.f5850m = parcel.readString();
                c1671i.f5851n = parcel.readInt();
                return c1671i;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                C1677O c1677o = new C1677O();
                c1677o.f5901q = null;
                c1677o.f5902r = new ArrayList();
                c1677o.f5903s = new ArrayList();
                c1677o.f5897m = parcel.createStringArrayList();
                c1677o.f5898n = parcel.createStringArrayList();
                c1677o.f5899o = (C1690b[]) parcel.createTypedArray(C1690b.CREATOR);
                c1677o.f5900p = parcel.readInt();
                c1677o.f5901q = parcel.readString();
                c1677o.f5902r = parcel.createStringArrayList();
                c1677o.f5903s = parcel.createTypedArrayList(C1692c.CREATOR);
                c1677o.f5904t = parcel.createTypedArrayList(C1671I.CREATOR);
                return c1677o;
            case AbstractC12295c.f51960e /* 15 */:
                return new C1681T(parcel);
            case 16:
                int m2723d09 = AbstractC1302e.m2723d0(parcel);
                int i41 = 0;
                boolean z21 = false;
                boolean z22 = false;
                while (parcel.dataPosition() < m2723d09) {
                    int readInt12 = parcel.readInt();
                    char c9 = (char) readInt12;
                    if (c9 == 2) {
                        i41 = AbstractC1302e.m2712V(parcel, readInt12);
                    } else if (c9 == 3) {
                        z21 = AbstractC1302e.m2708R(parcel, readInt12);
                    } else if (c9 != 4) {
                        AbstractC1302e.m2718a0(parcel, readInt12);
                    } else {
                        z22 = AbstractC1302e.m2708R(parcel, readInt12);
                    }
                }
                AbstractC1302e.m2743y(parcel, m2723d09);
                return new C1952x(i41, z21, z22);
            case 17:
                int m2723d010 = AbstractC1302e.m2723d0(parcel);
                double d9 = 0.0d;
                C0876d c0876d = null;
                C0897y c0897y = null;
                boolean z23 = false;
                int i42 = 0;
                int i43 = 0;
                double d10 = 0.0d;
                while (parcel.dataPosition() < m2723d010) {
                    int readInt13 = parcel.readInt();
                    switch ((char) readInt13) {
                        case 2:
                            d9 = AbstractC1302e.m2710T(parcel, readInt13);
                            break;
                        case 3:
                            z23 = AbstractC1302e.m2708R(parcel, readInt13);
                            break;
                        case 4:
                            i42 = AbstractC1302e.m2712V(parcel, readInt13);
                            break;
                        case 5:
                            c0876d = (C0876d) AbstractC1302e.m2738t(parcel, readInt13, C0876d.CREATOR);
                            break;
                        case 6:
                            i43 = AbstractC1302e.m2712V(parcel, readInt13);
                            break;
                        case 7:
                            c0897y = (C0897y) AbstractC1302e.m2738t(parcel, readInt13, C0897y.CREATOR);
                            break;
                        case '\b':
                            d10 = AbstractC1302e.m2710T(parcel, readInt13);
                            break;
                        default:
                            AbstractC1302e.m2718a0(parcel, readInt13);
                            break;
                    }
                }
                AbstractC1302e.m2743y(parcel, m2723d010);
                C1932d c1932d = new C1932d();
                c1932d.f6971m = d9;
                c1932d.f6972n = z23;
                c1932d.f6973o = i42;
                c1932d.f6974p = c0876d;
                c1932d.f6975q = i43;
                c1932d.f6976r = c0897y;
                c1932d.f6977s = d10;
                return c1932d;
            case 18:
                int m2723d011 = AbstractC1302e.m2723d0(parcel);
                String str15 = null;
                while (parcel.dataPosition() < m2723d011) {
                    int readInt14 = parcel.readInt();
                    if (((char) readInt14) != 2) {
                        AbstractC1302e.m2718a0(parcel, readInt14);
                    } else {
                        str15 = AbstractC1302e.m2739u(parcel, readInt14);
                    }
                }
                AbstractC1302e.m2743y(parcel, m2723d011);
                return new C1931c(str15);
            case 19:
                int m2723d012 = AbstractC1302e.m2723d0(parcel);
                PendingIntent pendingIntent = null;
                String str16 = null;
                int i44 = 0;
                int i45 = 0;
                while (parcel.dataPosition() < m2723d012) {
                    int readInt15 = parcel.readInt();
                    char c10 = (char) readInt15;
                    if (c10 == 1) {
                        i44 = AbstractC1302e.m2712V(parcel, readInt15);
                    } else if (c10 == 2) {
                        i45 = AbstractC1302e.m2712V(parcel, readInt15);
                    } else if (c10 == 3) {
                        pendingIntent = (PendingIntent) AbstractC1302e.m2738t(parcel, readInt15, PendingIntent.CREATOR);
                    } else if (c10 != 4) {
                        AbstractC1302e.m2718a0(parcel, readInt15);
                    } else {
                        str16 = AbstractC1302e.m2739u(parcel, readInt15);
                    }
                }
                AbstractC1302e.m2743y(parcel, m2723d012);
                return new C2959a(i44, i45, pendingIntent, str16);
            case 20:
                int m2723d013 = AbstractC1302e.m2723d0(parcel);
                long j10 = -1;
                int i46 = 0;
                String str17 = null;
                while (parcel.dataPosition() < m2723d013) {
                    int readInt16 = parcel.readInt();
                    char c11 = (char) readInt16;
                    if (c11 == 1) {
                        str17 = AbstractC1302e.m2739u(parcel, readInt16);
                    } else if (c11 == 2) {
                        i46 = AbstractC1302e.m2712V(parcel, readInt16);
                    } else if (c11 != 3) {
                        AbstractC1302e.m2718a0(parcel, readInt16);
                    } else {
                        j10 = AbstractC1302e.m2713W(parcel, readInt16);
                    }
                }
                AbstractC1302e.m2743y(parcel, m2723d013);
                return new C2961c(str17, j10, i46);
            case 21:
                int m2723d014 = AbstractC1302e.m2723d0(parcel);
                String str18 = null;
                int i47 = 0;
                while (parcel.dataPosition() < m2723d014) {
                    int readInt17 = parcel.readInt();
                    char c12 = (char) readInt17;
                    if (c12 == 1) {
                        i47 = AbstractC1302e.m2712V(parcel, readInt17);
                    } else if (c12 != 2) {
                        AbstractC1302e.m2718a0(parcel, readInt17);
                    } else {
                        str18 = AbstractC1302e.m2739u(parcel, readInt17);
                    }
                }
                AbstractC1302e.m2743y(parcel, m2723d014);
                return new Scope(i47, str18);
            case 22:
                int m2723d015 = AbstractC1302e.m2723d0(parcel);
                String str19 = null;
                PendingIntent pendingIntent2 = null;
                C2959a c2959a = null;
                int i48 = 0;
                while (parcel.dataPosition() < m2723d015) {
                    int readInt18 = parcel.readInt();
                    char c13 = (char) readInt18;
                    if (c13 == 1) {
                        i48 = AbstractC1302e.m2712V(parcel, readInt18);
                    } else if (c13 == 2) {
                        str19 = AbstractC1302e.m2739u(parcel, readInt18);
                    } else if (c13 == 3) {
                        pendingIntent2 = (PendingIntent) AbstractC1302e.m2738t(parcel, readInt18, PendingIntent.CREATOR);
                    } else if (c13 != 4) {
                        AbstractC1302e.m2718a0(parcel, readInt18);
                    } else {
                        c2959a = (C2959a) AbstractC1302e.m2738t(parcel, readInt18, C2959a.CREATOR);
                    }
                }
                AbstractC1302e.m2743y(parcel, m2723d015);
                return new Status(i48, str19, pendingIntent2, c2959a);
            case 23:
                int m2723d016 = AbstractC1302e.m2723d0(parcel);
                int i49 = 0;
                Uri uri2 = null;
                int i50 = 0;
                int i51 = 0;
                while (parcel.dataPosition() < m2723d016) {
                    int readInt19 = parcel.readInt();
                    char c14 = (char) readInt19;
                    if (c14 == 1) {
                        i49 = AbstractC1302e.m2712V(parcel, readInt19);
                    } else if (c14 == 2) {
                        uri2 = (Uri) AbstractC1302e.m2738t(parcel, readInt19, Uri.CREATOR);
                    } else if (c14 == 3) {
                        i50 = AbstractC1302e.m2712V(parcel, readInt19);
                    } else if (c14 != 4) {
                        AbstractC1302e.m2718a0(parcel, readInt19);
                    } else {
                        i51 = AbstractC1302e.m2712V(parcel, readInt19);
                    }
                }
                AbstractC1302e.m2743y(parcel, m2723d016);
                return new C3474a(i49, uri2, i50, i51);
            case 24:
                int m2723d017 = AbstractC1302e.m2723d0(parcel);
                ArrayList arrayList5 = null;
                int i52 = 0;
                while (parcel.dataPosition() < m2723d017) {
                    int readInt20 = parcel.readInt();
                    char c15 = (char) readInt20;
                    if (c15 == 1) {
                        i52 = AbstractC1302e.m2712V(parcel, readInt20);
                    } else if (c15 != 2) {
                        AbstractC1302e.m2718a0(parcel, readInt20);
                    } else {
                        arrayList5 = AbstractC1302e.m2742x(parcel, readInt20, C3544g.CREATOR);
                    }
                }
                AbstractC1302e.m2743y(parcel, m2723d017);
                return new C3547j(i52, arrayList5);
            case 25:
                int m2723d018 = AbstractC1302e.m2723d0(parcel);
                String str20 = null;
                String str21 = null;
                long j11 = 0;
                long j12 = 0;
                int i53 = 0;
                int i54 = 0;
                int i55 = 0;
                int i56 = 0;
                int i57 = -1;
                while (parcel.dataPosition() < m2723d018) {
                    int readInt21 = parcel.readInt();
                    switch ((char) readInt21) {
                        case 1:
                            i53 = AbstractC1302e.m2712V(parcel, readInt21);
                            break;
                        case 2:
                            i54 = AbstractC1302e.m2712V(parcel, readInt21);
                            break;
                        case 3:
                            i55 = AbstractC1302e.m2712V(parcel, readInt21);
                            break;
                        case 4:
                            j11 = AbstractC1302e.m2713W(parcel, readInt21);
                            break;
                        case 5:
                            j12 = AbstractC1302e.m2713W(parcel, readInt21);
                            break;
                        case 6:
                            str20 = AbstractC1302e.m2739u(parcel, readInt21);
                            break;
                        case 7:
                            str21 = AbstractC1302e.m2739u(parcel, readInt21);
                            break;
                        case '\b':
                            i56 = AbstractC1302e.m2712V(parcel, readInt21);
                            break;
                        case '\t':
                            i57 = AbstractC1302e.m2712V(parcel, readInt21);
                            break;
                        default:
                            AbstractC1302e.m2718a0(parcel, readInt21);
                            break;
                    }
                }
                AbstractC1302e.m2743y(parcel, m2723d018);
                return new C3544g(i53, i54, i55, j11, j12, str20, str21, i56, i57);
            case 26:
                int m2723d019 = AbstractC1302e.m2723d0(parcel);
                Account account = null;
                GoogleSignInAccount googleSignInAccount = null;
                int i58 = 0;
                int i59 = 0;
                while (parcel.dataPosition() < m2723d019) {
                    int readInt22 = parcel.readInt();
                    char c16 = (char) readInt22;
                    if (c16 == 1) {
                        i58 = AbstractC1302e.m2712V(parcel, readInt22);
                    } else if (c16 == 2) {
                        account = (Account) AbstractC1302e.m2738t(parcel, readInt22, Account.CREATOR);
                    } else if (c16 == 3) {
                        i59 = AbstractC1302e.m2712V(parcel, readInt22);
                    } else if (c16 != 4) {
                        AbstractC1302e.m2718a0(parcel, readInt22);
                    } else {
                        googleSignInAccount = (GoogleSignInAccount) AbstractC1302e.m2738t(parcel, readInt22, GoogleSignInAccount.CREATOR);
                    }
                }
                AbstractC1302e.m2743y(parcel, m2723d019);
                return new C3551n(i58, account, i59, googleSignInAccount);
            case 27:
                int m2723d020 = AbstractC1302e.m2723d0(parcel);
                IBinder iBinder3 = null;
                C2959a c2959a2 = null;
                int i60 = 0;
                boolean z24 = false;
                boolean z25 = false;
                while (parcel.dataPosition() < m2723d020) {
                    int readInt23 = parcel.readInt();
                    char c17 = (char) readInt23;
                    if (c17 == 1) {
                        i60 = AbstractC1302e.m2712V(parcel, readInt23);
                    } else if (c17 == 2) {
                        iBinder3 = AbstractC1302e.m2711U(parcel, readInt23);
                    } else if (c17 == 3) {
                        c2959a2 = (C2959a) AbstractC1302e.m2738t(parcel, readInt23, C2959a.CREATOR);
                    } else if (c17 == 4) {
                        z24 = AbstractC1302e.m2708R(parcel, readInt23);
                    } else if (c17 != 5) {
                        AbstractC1302e.m2718a0(parcel, readInt23);
                    } else {
                        z25 = AbstractC1302e.m2708R(parcel, readInt23);
                    }
                }
                AbstractC1302e.m2743y(parcel, m2723d020);
                return new C3552o(i60, iBinder3, c2959a2, z24, z25);
            case 28:
                int m2723d021 = AbstractC1302e.m2723d0(parcel);
                int i61 = 0;
                int i62 = 0;
                int i63 = 0;
                boolean z26 = false;
                boolean z27 = false;
                while (parcel.dataPosition() < m2723d021) {
                    int readInt24 = parcel.readInt();
                    char c18 = (char) readInt24;
                    if (c18 == 1) {
                        i61 = AbstractC1302e.m2712V(parcel, readInt24);
                    } else if (c18 == 2) {
                        z26 = AbstractC1302e.m2708R(parcel, readInt24);
                    } else if (c18 == 3) {
                        z27 = AbstractC1302e.m2708R(parcel, readInt24);
                    } else if (c18 == 4) {
                        i62 = AbstractC1302e.m2712V(parcel, readInt24);
                    } else if (c18 != 5) {
                        AbstractC1302e.m2718a0(parcel, readInt24);
                    } else {
                        i63 = AbstractC1302e.m2712V(parcel, readInt24);
                    }
                }
                AbstractC1302e.m2743y(parcel, m2723d021);
                return new C3546i(i61, i62, i63, z26, z27);
            default:
                return new BinderWrapper(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i8) {
        switch (this.f1623a) {
            case 0:
                return new GoogleSignInAccount[i8];
            case 1:
                return new C0793v[i8];
            case 2:
                return new C0770c0[i8];
            case 3:
                return new C0772d0[i8];
            case 4:
                return new C1088D[i8];
            case 5:
                return new C1089E[i8];
            case 6:
                return new C1095c[i8];
            case 7:
                return new C1298a[i8];
            case 8:
                return new C1303f[i8];
            case 9:
                return new C1299b[i8];
            case 10:
                return new C1301d[i8];
            case 11:
                return new C1690b[i8];
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                return new C1692c[i8];
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                return new C1671I[i8];
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                return new C1677O[i8];
            case AbstractC12295c.f51960e /* 15 */:
                return new C1681T[i8];
            case 16:
                return new C1952x[i8];
            case 17:
                return new C1932d[i8];
            case 18:
                return new C1931c[i8];
            case 19:
                return new C2959a[i8];
            case 20:
                return new C2961c[i8];
            case 21:
                return new Scope[i8];
            case 22:
                return new Status[i8];
            case 23:
                return new C3474a[i8];
            case 24:
                return new C3547j[i8];
            case 25:
                return new C3544g[i8];
            case 26:
                return new C3551n[i8];
            case 27:
                return new C3552o[i8];
            case 28:
                return new C3546i[i8];
            default:
                return new BinderWrapper[i8];
        }
    }
}
