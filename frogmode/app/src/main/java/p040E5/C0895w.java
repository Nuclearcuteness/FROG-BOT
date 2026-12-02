package p040E5;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.cast.MediaError;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.cast.MediaTrack;
import java.util.ArrayList;
import org.chromium.net.UrlRequest;
import p058G5.AbstractC1302e;
import p083J5.AbstractC1929a;
import p083J5.C1952x;
import p126O5.C3474a;
import p442z0.AbstractC12295c;

/* renamed from: E5.w */
/* loaded from: classes3.dex */
public final class C0895w implements Parcelable.Creator {

    /* renamed from: a */
    public final /* synthetic */ int f3244a;

    public /* synthetic */ C0895w(int i8) {
        this.f3244a = i8;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f3244a) {
            case 0:
                int m2723d0 = AbstractC1302e.m2723d0(parcel);
                String str = null;
                String str2 = null;
                String str3 = null;
                String str4 = null;
                String str5 = null;
                String str6 = null;
                String str7 = null;
                String str8 = null;
                String str9 = null;
                C0893u c0893u = null;
                long j8 = 0;
                long j9 = 0;
                while (parcel.dataPosition() < m2723d0) {
                    int readInt = parcel.readInt();
                    switch ((char) readInt) {
                        case 2:
                            str = AbstractC1302e.m2739u(parcel, readInt);
                            break;
                        case 3:
                            str2 = AbstractC1302e.m2739u(parcel, readInt);
                            break;
                        case 4:
                            j8 = AbstractC1302e.m2713W(parcel, readInt);
                            break;
                        case 5:
                            str3 = AbstractC1302e.m2739u(parcel, readInt);
                            break;
                        case 6:
                            str4 = AbstractC1302e.m2739u(parcel, readInt);
                            break;
                        case 7:
                            str5 = AbstractC1302e.m2739u(parcel, readInt);
                            break;
                        case '\b':
                            str6 = AbstractC1302e.m2739u(parcel, readInt);
                            break;
                        case '\t':
                            str7 = AbstractC1302e.m2739u(parcel, readInt);
                            break;
                        case '\n':
                            str8 = AbstractC1302e.m2739u(parcel, readInt);
                            break;
                        case 11:
                            j9 = AbstractC1302e.m2713W(parcel, readInt);
                            break;
                        case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                            str9 = AbstractC1302e.m2739u(parcel, readInt);
                            break;
                        case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                            c0893u = (C0893u) AbstractC1302e.m2738t(parcel, readInt, C0893u.CREATOR);
                            break;
                        default:
                            AbstractC1302e.m2718a0(parcel, readInt);
                            break;
                    }
                }
                AbstractC1302e.m2743y(parcel, m2723d0);
                return new C0873a(str, str2, j8, str3, str4, str5, str6, str7, str8, j9, str9, c0893u);
            case 1:
                int m2723d02 = AbstractC1302e.m2723d0(parcel);
                String str10 = null;
                String str11 = null;
                while (parcel.dataPosition() < m2723d02) {
                    int readInt2 = parcel.readInt();
                    char c6 = (char) readInt2;
                    if (c6 == 1) {
                        str10 = AbstractC1302e.m2739u(parcel, readInt2);
                    } else if (c6 != 2) {
                        AbstractC1302e.m2718a0(parcel, readInt2);
                    } else {
                        str11 = AbstractC1302e.m2739u(parcel, readInt2);
                    }
                }
                AbstractC1302e.m2743y(parcel, m2723d02);
                return new C0880h(str10, str11);
            case 2:
                int m2723d03 = AbstractC1302e.m2723d0(parcel);
                float f8 = 0.0f;
                float f9 = 0.0f;
                float f10 = 0.0f;
                while (parcel.dataPosition() < m2723d03) {
                    int readInt3 = parcel.readInt();
                    char c8 = (char) readInt3;
                    if (c8 == 2) {
                        AbstractC1302e.m2726f0(parcel, readInt3, 4);
                        f8 = parcel.readFloat();
                    } else if (c8 == 3) {
                        AbstractC1302e.m2726f0(parcel, readInt3, 4);
                        f9 = parcel.readFloat();
                    } else if (c8 != 4) {
                        AbstractC1302e.m2718a0(parcel, readInt3);
                    } else {
                        AbstractC1302e.m2726f0(parcel, readInt3, 4);
                        f10 = parcel.readFloat();
                    }
                }
                AbstractC1302e.m2743y(parcel, m2723d03);
                return new C0896x(f8, f9, f10);
            case 3:
                int m2723d04 = AbstractC1302e.m2723d0(parcel);
                C0896x c0896x = null;
                C0896x c0896x2 = null;
                while (parcel.dataPosition() < m2723d04) {
                    int readInt4 = parcel.readInt();
                    char c9 = (char) readInt4;
                    if (c9 == 2) {
                        c0896x = (C0896x) AbstractC1302e.m2738t(parcel, readInt4, C0896x.CREATOR);
                    } else if (c9 != 3) {
                        AbstractC1302e.m2718a0(parcel, readInt4);
                    } else {
                        c0896x2 = (C0896x) AbstractC1302e.m2738t(parcel, readInt4, C0896x.CREATOR);
                    }
                }
                AbstractC1302e.m2743y(parcel, m2723d04);
                return new C0897y(c0896x, c0896x2);
            case 4:
                int m2723d05 = AbstractC1302e.m2723d0(parcel);
                String str12 = null;
                String[] strArr = null;
                long j10 = 0;
                long j11 = 0;
                boolean z8 = false;
                boolean z9 = false;
                boolean z10 = false;
                while (parcel.dataPosition() < m2723d05) {
                    int readInt5 = parcel.readInt();
                    switch ((char) readInt5) {
                        case 2:
                            j10 = AbstractC1302e.m2713W(parcel, readInt5);
                            break;
                        case 3:
                            str12 = AbstractC1302e.m2739u(parcel, readInt5);
                            break;
                        case 4:
                            j11 = AbstractC1302e.m2713W(parcel, readInt5);
                            break;
                        case 5:
                            z8 = AbstractC1302e.m2708R(parcel, readInt5);
                            break;
                        case 6:
                            int m2714X = AbstractC1302e.m2714X(parcel, readInt5);
                            int dataPosition = parcel.dataPosition();
                            if (m2714X != 0) {
                                String[] createStringArray = parcel.createStringArray();
                                parcel.setDataPosition(dataPosition + m2714X);
                                strArr = createStringArray;
                                break;
                            } else {
                                strArr = null;
                                break;
                            }
                        case 7:
                            z9 = AbstractC1302e.m2708R(parcel, readInt5);
                            break;
                        case '\b':
                            z10 = AbstractC1302e.m2708R(parcel, readInt5);
                            break;
                        default:
                            AbstractC1302e.m2718a0(parcel, readInt5);
                            break;
                    }
                }
                AbstractC1302e.m2743y(parcel, m2723d05);
                return new C0874b(j10, str12, j11, z8, strArr, z9, z10);
            case 5:
                int m2723d06 = AbstractC1302e.m2723d0(parcel);
                String str13 = null;
                C0880h c0880h = null;
                boolean z11 = false;
                boolean z12 = false;
                while (parcel.dataPosition() < m2723d06) {
                    int readInt6 = parcel.readInt();
                    char c10 = (char) readInt6;
                    if (c10 == 2) {
                        z11 = AbstractC1302e.m2708R(parcel, readInt6);
                    } else if (c10 == 3) {
                        str13 = AbstractC1302e.m2739u(parcel, readInt6);
                    } else if (c10 == 4) {
                        z12 = AbstractC1302e.m2708R(parcel, readInt6);
                    } else if (c10 != 5) {
                        AbstractC1302e.m2718a0(parcel, readInt6);
                    } else {
                        c0880h = (C0880h) AbstractC1302e.m2738t(parcel, readInt6, C0880h.CREATOR);
                    }
                }
                AbstractC1302e.m2743y(parcel, m2723d06);
                return new C0881i(z11, str13, z12, c0880h);
            case 6:
                int m2723d07 = AbstractC1302e.m2723d0(parcel);
                String str14 = null;
                Integer num = null;
                String str15 = null;
                long j12 = 0;
                String str16 = null;
                while (parcel.dataPosition() < m2723d07) {
                    int readInt7 = parcel.readInt();
                    char c11 = (char) readInt7;
                    if (c11 == 2) {
                        str14 = AbstractC1302e.m2739u(parcel, readInt7);
                    } else if (c11 == 3) {
                        j12 = AbstractC1302e.m2713W(parcel, readInt7);
                    } else if (c11 == 4) {
                        int m2714X2 = AbstractC1302e.m2714X(parcel, readInt7);
                        if (m2714X2 == 0) {
                            num = null;
                        } else {
                            AbstractC1302e.m2724e0(parcel, m2714X2);
                            num = Integer.valueOf(parcel.readInt());
                        }
                    } else if (c11 == 5) {
                        str15 = AbstractC1302e.m2739u(parcel, readInt7);
                    } else if (c11 != 6) {
                        AbstractC1302e.m2718a0(parcel, readInt7);
                    } else {
                        str16 = AbstractC1302e.m2739u(parcel, readInt7);
                    }
                }
                AbstractC1302e.m2743y(parcel, m2723d07);
                return new MediaError(str14, j12, num, str15, AbstractC1929a.m3970a(str16));
            case 7:
                int m2723d08 = AbstractC1302e.m2723d0(parcel);
                String str17 = null;
                String str18 = null;
                C0884l c0884l = null;
                ArrayList arrayList = null;
                C0892t c0892t = null;
                String str19 = null;
                ArrayList arrayList2 = null;
                ArrayList arrayList3 = null;
                String str20 = null;
                C0893u c0893u2 = null;
                String str21 = null;
                String str22 = null;
                String str23 = null;
                String str24 = null;
                long j13 = 0;
                long j14 = 0;
                int i8 = 0;
                while (parcel.dataPosition() < m2723d08) {
                    int readInt8 = parcel.readInt();
                    switch ((char) readInt8) {
                        case 2:
                            str17 = AbstractC1302e.m2739u(parcel, readInt8);
                            break;
                        case 3:
                            i8 = AbstractC1302e.m2712V(parcel, readInt8);
                            break;
                        case 4:
                            str18 = AbstractC1302e.m2739u(parcel, readInt8);
                            break;
                        case 5:
                            c0884l = (C0884l) AbstractC1302e.m2738t(parcel, readInt8, C0884l.CREATOR);
                            break;
                        case 6:
                            j13 = AbstractC1302e.m2713W(parcel, readInt8);
                            break;
                        case 7:
                            arrayList = AbstractC1302e.m2742x(parcel, readInt8, MediaTrack.CREATOR);
                            break;
                        case '\b':
                            c0892t = (C0892t) AbstractC1302e.m2738t(parcel, readInt8, C0892t.CREATOR);
                            break;
                        case '\t':
                            str19 = AbstractC1302e.m2739u(parcel, readInt8);
                            break;
                        case '\n':
                            arrayList2 = AbstractC1302e.m2742x(parcel, readInt8, C0874b.CREATOR);
                            break;
                        case 11:
                            arrayList3 = AbstractC1302e.m2742x(parcel, readInt8, C0873a.CREATOR);
                            break;
                        case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                            str20 = AbstractC1302e.m2739u(parcel, readInt8);
                            break;
                        case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                            c0893u2 = (C0893u) AbstractC1302e.m2738t(parcel, readInt8, C0893u.CREATOR);
                            break;
                        case UrlRequest.Status.READING_RESPONSE /* 14 */:
                            j14 = AbstractC1302e.m2713W(parcel, readInt8);
                            break;
                        case AbstractC12295c.f51960e /* 15 */:
                            str21 = AbstractC1302e.m2739u(parcel, readInt8);
                            break;
                        case 16:
                            str22 = AbstractC1302e.m2739u(parcel, readInt8);
                            break;
                        case 17:
                            str23 = AbstractC1302e.m2739u(parcel, readInt8);
                            break;
                        case 18:
                            str24 = AbstractC1302e.m2739u(parcel, readInt8);
                            break;
                        default:
                            AbstractC1302e.m2718a0(parcel, readInt8);
                            break;
                    }
                }
                AbstractC1302e.m2743y(parcel, m2723d08);
                return new MediaInfo(str17, i8, str18, c0884l, j13, arrayList, c0892t, str19, arrayList2, arrayList3, str20, c0893u2, j14, str21, str22, str23, str24);
            case 8:
                int m2723d09 = AbstractC1302e.m2723d0(parcel);
                long j15 = 0;
                long j16 = 0;
                boolean z13 = false;
                boolean z14 = false;
                while (parcel.dataPosition() < m2723d09) {
                    int readInt9 = parcel.readInt();
                    char c12 = (char) readInt9;
                    if (c12 == 2) {
                        j15 = AbstractC1302e.m2713W(parcel, readInt9);
                    } else if (c12 == 3) {
                        j16 = AbstractC1302e.m2713W(parcel, readInt9);
                    } else if (c12 == 4) {
                        z13 = AbstractC1302e.m2708R(parcel, readInt9);
                    } else if (c12 != 5) {
                        AbstractC1302e.m2718a0(parcel, readInt9);
                    } else {
                        z14 = AbstractC1302e.m2708R(parcel, readInt9);
                    }
                }
                AbstractC1302e.m2743y(parcel, m2723d09);
                return new C0882j(j15, j16, z13, z14);
            case 9:
                int m2723d010 = AbstractC1302e.m2723d0(parcel);
                long j17 = 0;
                long j18 = 0;
                long j19 = 0;
                String str25 = null;
                String str26 = null;
                while (parcel.dataPosition() < m2723d010) {
                    int readInt10 = parcel.readInt();
                    char c13 = (char) readInt10;
                    if (c13 == 2) {
                        j17 = AbstractC1302e.m2713W(parcel, readInt10);
                    } else if (c13 == 3) {
                        j18 = AbstractC1302e.m2713W(parcel, readInt10);
                    } else if (c13 == 4) {
                        str25 = AbstractC1302e.m2739u(parcel, readInt10);
                    } else if (c13 == 5) {
                        str26 = AbstractC1302e.m2739u(parcel, readInt10);
                    } else if (c13 != 6) {
                        AbstractC1302e.m2718a0(parcel, readInt10);
                    } else {
                        j19 = AbstractC1302e.m2713W(parcel, readInt10);
                    }
                }
                AbstractC1302e.m2743y(parcel, m2723d010);
                return new C0875c(j17, j18, j19, str25, str26);
            case 10:
                int m2723d011 = AbstractC1302e.m2723d0(parcel);
                String str27 = null;
                long j20 = 0;
                long j21 = 0;
                MediaInfo mediaInfo = null;
                C0886n c0886n = null;
                Boolean bool = null;
                long[] jArr = null;
                String str28 = null;
                String str29 = null;
                String str30 = null;
                String str31 = null;
                double d8 = 0.0d;
                while (parcel.dataPosition() < m2723d011) {
                    int readInt11 = parcel.readInt();
                    switch ((char) readInt11) {
                        case 2:
                            mediaInfo = (MediaInfo) AbstractC1302e.m2738t(parcel, readInt11, MediaInfo.CREATOR);
                            break;
                        case 3:
                            c0886n = (C0886n) AbstractC1302e.m2738t(parcel, readInt11, C0886n.CREATOR);
                            break;
                        case 4:
                            bool = AbstractC1302e.m2709S(parcel, readInt11);
                            break;
                        case 5:
                            j20 = AbstractC1302e.m2713W(parcel, readInt11);
                            break;
                        case 6:
                            d8 = AbstractC1302e.m2710T(parcel, readInt11);
                            break;
                        case 7:
                            jArr = AbstractC1302e.m2737s(parcel, readInt11);
                            break;
                        case '\b':
                            str27 = AbstractC1302e.m2739u(parcel, readInt11);
                            break;
                        case '\t':
                            str28 = AbstractC1302e.m2739u(parcel, readInt11);
                            break;
                        case '\n':
                            str29 = AbstractC1302e.m2739u(parcel, readInt11);
                            break;
                        case 11:
                            str30 = AbstractC1302e.m2739u(parcel, readInt11);
                            break;
                        case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                            str31 = AbstractC1302e.m2739u(parcel, readInt11);
                            break;
                        case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                            j21 = AbstractC1302e.m2713W(parcel, readInt11);
                            break;
                        default:
                            AbstractC1302e.m2718a0(parcel, readInt11);
                            break;
                    }
                }
                AbstractC1302e.m2743y(parcel, m2723d011);
                return new C0883k(mediaInfo, c0886n, bool, j20, d8, jArr, AbstractC1929a.m3970a(str27), str28, str29, str30, str31, j21);
            case 11:
                int m2723d012 = AbstractC1302e.m2723d0(parcel);
                int i9 = 0;
                ArrayList arrayList4 = null;
                Bundle bundle = null;
                while (parcel.dataPosition() < m2723d012) {
                    int readInt12 = parcel.readInt();
                    char c14 = (char) readInt12;
                    if (c14 == 2) {
                        arrayList4 = AbstractC1302e.m2742x(parcel, readInt12, C3474a.CREATOR);
                    } else if (c14 == 3) {
                        bundle = AbstractC1302e.m2734p(parcel, readInt12);
                    } else if (c14 != 4) {
                        AbstractC1302e.m2718a0(parcel, readInt12);
                    } else {
                        i9 = AbstractC1302e.m2712V(parcel, readInt12);
                    }
                }
                AbstractC1302e.m2743y(parcel, m2723d012);
                return new C0884l(arrayList4, bundle, i9);
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                int m2723d013 = AbstractC1302e.m2723d0(parcel);
                double d9 = 0.0d;
                String str32 = null;
                ArrayList arrayList5 = null;
                ArrayList arrayList6 = null;
                int i10 = 0;
                while (parcel.dataPosition() < m2723d013) {
                    int readInt13 = parcel.readInt();
                    char c15 = (char) readInt13;
                    if (c15 == 2) {
                        i10 = AbstractC1302e.m2712V(parcel, readInt13);
                    } else if (c15 == 3) {
                        str32 = AbstractC1302e.m2739u(parcel, readInt13);
                    } else if (c15 == 4) {
                        arrayList5 = AbstractC1302e.m2742x(parcel, readInt13, C0884l.CREATOR);
                    } else if (c15 == 5) {
                        arrayList6 = AbstractC1302e.m2742x(parcel, readInt13, C3474a.CREATOR);
                    } else if (c15 != 6) {
                        AbstractC1302e.m2718a0(parcel, readInt13);
                    } else {
                        d9 = AbstractC1302e.m2710T(parcel, readInt13);
                    }
                }
                AbstractC1302e.m2743y(parcel, m2723d013);
                C0885m c0885m = new C0885m();
                c0885m.f3171m = i10;
                c0885m.f3172n = str32;
                c0885m.f3173o = arrayList5;
                c0885m.f3174p = arrayList6;
                c0885m.f3175q = d9;
                return c0885m;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                int m2723d014 = AbstractC1302e.m2723d0(parcel);
                int i11 = 0;
                long j22 = 0;
                String str33 = null;
                String str34 = null;
                String str35 = null;
                C0885m c0885m2 = null;
                ArrayList arrayList7 = null;
                int i12 = 0;
                int i13 = 0;
                boolean z15 = false;
                while (parcel.dataPosition() < m2723d014) {
                    int readInt14 = parcel.readInt();
                    switch ((char) readInt14) {
                        case 2:
                            str33 = AbstractC1302e.m2739u(parcel, readInt14);
                            break;
                        case 3:
                            str34 = AbstractC1302e.m2739u(parcel, readInt14);
                            break;
                        case 4:
                            i11 = AbstractC1302e.m2712V(parcel, readInt14);
                            break;
                        case 5:
                            str35 = AbstractC1302e.m2739u(parcel, readInt14);
                            break;
                        case 6:
                            c0885m2 = (C0885m) AbstractC1302e.m2738t(parcel, readInt14, C0885m.CREATOR);
                            break;
                        case 7:
                            i12 = AbstractC1302e.m2712V(parcel, readInt14);
                            break;
                        case '\b':
                            arrayList7 = AbstractC1302e.m2742x(parcel, readInt14, C0888p.CREATOR);
                            break;
                        case '\t':
                            i13 = AbstractC1302e.m2712V(parcel, readInt14);
                            break;
                        case '\n':
                            j22 = AbstractC1302e.m2713W(parcel, readInt14);
                            break;
                        case 11:
                            z15 = AbstractC1302e.m2708R(parcel, readInt14);
                            break;
                        default:
                            AbstractC1302e.m2718a0(parcel, readInt14);
                            break;
                    }
                }
                AbstractC1302e.m2743y(parcel, m2723d014);
                C0886n c0886n2 = new C0886n();
                c0886n2.f3176m = str33;
                c0886n2.f3177n = str34;
                c0886n2.f3178o = i11;
                c0886n2.f3179p = str35;
                c0886n2.f3180q = c0885m2;
                c0886n2.f3181r = i12;
                c0886n2.f3182s = arrayList7;
                c0886n2.f3183t = i13;
                c0886n2.f3184u = j22;
                c0886n2.f3185v = z15;
                return c0886n2;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                int m2723d015 = AbstractC1302e.m2723d0(parcel);
                MediaInfo mediaInfo2 = null;
                long[] jArr2 = null;
                String str36 = null;
                double d10 = 0.0d;
                double d11 = 0.0d;
                double d12 = 0.0d;
                int i14 = 0;
                boolean z16 = false;
                while (parcel.dataPosition() < m2723d015) {
                    int readInt15 = parcel.readInt();
                    switch ((char) readInt15) {
                        case 2:
                            mediaInfo2 = (MediaInfo) AbstractC1302e.m2738t(parcel, readInt15, MediaInfo.CREATOR);
                            break;
                        case 3:
                            i14 = AbstractC1302e.m2712V(parcel, readInt15);
                            break;
                        case 4:
                            z16 = AbstractC1302e.m2708R(parcel, readInt15);
                            break;
                        case 5:
                            d10 = AbstractC1302e.m2710T(parcel, readInt15);
                            break;
                        case 6:
                            d11 = AbstractC1302e.m2710T(parcel, readInt15);
                            break;
                        case 7:
                            d12 = AbstractC1302e.m2710T(parcel, readInt15);
                            break;
                        case '\b':
                            jArr2 = AbstractC1302e.m2737s(parcel, readInt15);
                            break;
                        case '\t':
                            str36 = AbstractC1302e.m2739u(parcel, readInt15);
                            break;
                        default:
                            AbstractC1302e.m2718a0(parcel, readInt15);
                            break;
                    }
                }
                AbstractC1302e.m2743y(parcel, m2723d015);
                return new C0888p(mediaInfo2, i14, z16, d10, d11, d12, jArr2, str36);
            case AbstractC12295c.f51960e /* 15 */:
                int m2723d016 = AbstractC1302e.m2723d0(parcel);
                MediaInfo mediaInfo3 = null;
                long[] jArr3 = null;
                String str37 = null;
                ArrayList arrayList8 = null;
                C0875c c0875c = null;
                C0894v c0894v = null;
                C0882j c0882j = null;
                C0886n c0886n3 = null;
                double d13 = 0.0d;
                double d14 = 0.0d;
                long j23 = 0;
                long j24 = 0;
                long j25 = 0;
                int i15 = 0;
                int i16 = 0;
                int i17 = 0;
                boolean z17 = false;
                int i18 = 0;
                int i19 = 0;
                int i20 = 0;
                boolean z18 = false;
                while (parcel.dataPosition() < m2723d016) {
                    int readInt16 = parcel.readInt();
                    switch ((char) readInt16) {
                        case 2:
                            mediaInfo3 = (MediaInfo) AbstractC1302e.m2738t(parcel, readInt16, MediaInfo.CREATOR);
                            break;
                        case 3:
                            j23 = AbstractC1302e.m2713W(parcel, readInt16);
                            break;
                        case 4:
                            i15 = AbstractC1302e.m2712V(parcel, readInt16);
                            break;
                        case 5:
                            d13 = AbstractC1302e.m2710T(parcel, readInt16);
                            break;
                        case 6:
                            i16 = AbstractC1302e.m2712V(parcel, readInt16);
                            break;
                        case 7:
                            i17 = AbstractC1302e.m2712V(parcel, readInt16);
                            break;
                        case '\b':
                            j24 = AbstractC1302e.m2713W(parcel, readInt16);
                            break;
                        case '\t':
                            j25 = AbstractC1302e.m2713W(parcel, readInt16);
                            break;
                        case '\n':
                            d14 = AbstractC1302e.m2710T(parcel, readInt16);
                            break;
                        case 11:
                            z17 = AbstractC1302e.m2708R(parcel, readInt16);
                            break;
                        case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                            jArr3 = AbstractC1302e.m2737s(parcel, readInt16);
                            break;
                        case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                            i18 = AbstractC1302e.m2712V(parcel, readInt16);
                            break;
                        case UrlRequest.Status.READING_RESPONSE /* 14 */:
                            i19 = AbstractC1302e.m2712V(parcel, readInt16);
                            break;
                        case AbstractC12295c.f51960e /* 15 */:
                            str37 = AbstractC1302e.m2739u(parcel, readInt16);
                            break;
                        case 16:
                            i20 = AbstractC1302e.m2712V(parcel, readInt16);
                            break;
                        case 17:
                            arrayList8 = AbstractC1302e.m2742x(parcel, readInt16, C0888p.CREATOR);
                            break;
                        case 18:
                            z18 = AbstractC1302e.m2708R(parcel, readInt16);
                            break;
                        case 19:
                            c0875c = (C0875c) AbstractC1302e.m2738t(parcel, readInt16, C0875c.CREATOR);
                            break;
                        case 20:
                            c0894v = (C0894v) AbstractC1302e.m2738t(parcel, readInt16, C0894v.CREATOR);
                            break;
                        case 21:
                            c0882j = (C0882j) AbstractC1302e.m2738t(parcel, readInt16, C0882j.CREATOR);
                            break;
                        case 22:
                            c0886n3 = (C0886n) AbstractC1302e.m2738t(parcel, readInt16, C0886n.CREATOR);
                            break;
                        default:
                            AbstractC1302e.m2718a0(parcel, readInt16);
                            break;
                    }
                }
                AbstractC1302e.m2743y(parcel, m2723d016);
                return new C0890r(mediaInfo3, j23, i15, d13, i16, i17, j24, j25, d14, z17, jArr3, i18, i19, str37, i20, arrayList8, z18, c0875c, c0894v, c0882j, c0886n3);
            case 16:
                int m2723d017 = AbstractC1302e.m2723d0(parcel);
                String str38 = null;
                String str39 = null;
                String str40 = null;
                String str41 = null;
                String str42 = null;
                ArrayList arrayList9 = null;
                long j26 = 0;
                int i21 = 0;
                int i22 = 0;
                while (parcel.dataPosition() < m2723d017) {
                    int readInt17 = parcel.readInt();
                    switch ((char) readInt17) {
                        case 2:
                            j26 = AbstractC1302e.m2713W(parcel, readInt17);
                            break;
                        case 3:
                            i21 = AbstractC1302e.m2712V(parcel, readInt17);
                            break;
                        case 4:
                            str39 = AbstractC1302e.m2739u(parcel, readInt17);
                            break;
                        case 5:
                            str40 = AbstractC1302e.m2739u(parcel, readInt17);
                            break;
                        case 6:
                            str41 = AbstractC1302e.m2739u(parcel, readInt17);
                            break;
                        case 7:
                            str42 = AbstractC1302e.m2739u(parcel, readInt17);
                            break;
                        case '\b':
                            i22 = AbstractC1302e.m2712V(parcel, readInt17);
                            break;
                        case '\t':
                            arrayList9 = AbstractC1302e.m2740v(parcel, readInt17);
                            break;
                        case '\n':
                            str38 = AbstractC1302e.m2739u(parcel, readInt17);
                            break;
                        default:
                            AbstractC1302e.m2718a0(parcel, readInt17);
                            break;
                    }
                }
                AbstractC1302e.m2743y(parcel, m2723d017);
                return new MediaTrack(j26, i21, str39, str40, str41, str42, i22, arrayList9, AbstractC1929a.m3970a(str38));
            case 17:
                int m2723d018 = AbstractC1302e.m2723d0(parcel);
                String str43 = null;
                String str44 = null;
                ArrayList arrayList10 = null;
                String str45 = null;
                Uri uri = null;
                String str46 = null;
                String str47 = null;
                Boolean bool2 = null;
                Boolean bool3 = null;
                while (parcel.dataPosition() < m2723d018) {
                    int readInt18 = parcel.readInt();
                    switch ((char) readInt18) {
                        case 2:
                            str43 = AbstractC1302e.m2739u(parcel, readInt18);
                            break;
                        case 3:
                            str44 = AbstractC1302e.m2739u(parcel, readInt18);
                            break;
                        case 4:
                            AbstractC1302e.m2742x(parcel, readInt18, C3474a.CREATOR);
                            break;
                        case 5:
                            arrayList10 = AbstractC1302e.m2740v(parcel, readInt18);
                            break;
                        case 6:
                            str45 = AbstractC1302e.m2739u(parcel, readInt18);
                            break;
                        case 7:
                            uri = (Uri) AbstractC1302e.m2738t(parcel, readInt18, Uri.CREATOR);
                            break;
                        case '\b':
                            str46 = AbstractC1302e.m2739u(parcel, readInt18);
                            break;
                        case '\t':
                            str47 = AbstractC1302e.m2739u(parcel, readInt18);
                            break;
                        case '\n':
                            bool2 = AbstractC1302e.m2709S(parcel, readInt18);
                            break;
                        case 11:
                            bool3 = AbstractC1302e.m2709S(parcel, readInt18);
                            break;
                        default:
                            AbstractC1302e.m2718a0(parcel, readInt18);
                            break;
                    }
                }
                AbstractC1302e.m2743y(parcel, m2723d018);
                return new C0876d(str43, str44, arrayList10, str45, uri, str46, str47, bool2, bool3);
            case 18:
                int m2723d019 = AbstractC1302e.m2723d0(parcel);
                C0883k c0883k = null;
                String str48 = null;
                while (parcel.dataPosition() < m2723d019) {
                    int readInt19 = parcel.readInt();
                    char c16 = (char) readInt19;
                    if (c16 == 2) {
                        c0883k = (C0883k) AbstractC1302e.m2738t(parcel, readInt19, C0883k.CREATOR);
                    } else if (c16 != 3) {
                        AbstractC1302e.m2718a0(parcel, readInt19);
                    } else {
                        str48 = AbstractC1302e.m2739u(parcel, readInt19);
                    }
                }
                AbstractC1302e.m2743y(parcel, m2723d019);
                return new C0891s(c0883k, AbstractC1929a.m3970a(str48));
            case 19:
                int m2723d020 = AbstractC1302e.m2723d0(parcel);
                String str49 = null;
                String str50 = null;
                float f11 = 0.0f;
                int i23 = 0;
                int i24 = 0;
                int i25 = 0;
                int i26 = 0;
                int i27 = 0;
                int i28 = 0;
                int i29 = 0;
                int i30 = 0;
                int i31 = 0;
                while (parcel.dataPosition() < m2723d020) {
                    int readInt20 = parcel.readInt();
                    switch ((char) readInt20) {
                        case 2:
                            AbstractC1302e.m2726f0(parcel, readInt20, 4);
                            f11 = parcel.readFloat();
                            break;
                        case 3:
                            i23 = AbstractC1302e.m2712V(parcel, readInt20);
                            break;
                        case 4:
                            i24 = AbstractC1302e.m2712V(parcel, readInt20);
                            break;
                        case 5:
                            i25 = AbstractC1302e.m2712V(parcel, readInt20);
                            break;
                        case 6:
                            i26 = AbstractC1302e.m2712V(parcel, readInt20);
                            break;
                        case 7:
                            i27 = AbstractC1302e.m2712V(parcel, readInt20);
                            break;
                        case '\b':
                            i28 = AbstractC1302e.m2712V(parcel, readInt20);
                            break;
                        case '\t':
                            i29 = AbstractC1302e.m2712V(parcel, readInt20);
                            break;
                        case '\n':
                            str49 = AbstractC1302e.m2739u(parcel, readInt20);
                            break;
                        case 11:
                            i30 = AbstractC1302e.m2712V(parcel, readInt20);
                            break;
                        case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                            i31 = AbstractC1302e.m2712V(parcel, readInt20);
                            break;
                        case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                            str50 = AbstractC1302e.m2739u(parcel, readInt20);
                            break;
                        default:
                            AbstractC1302e.m2718a0(parcel, readInt20);
                            break;
                    }
                }
                AbstractC1302e.m2743y(parcel, m2723d020);
                return new C0892t(f11, i23, i24, i25, i26, i27, i28, i29, str49, i30, i31, str50);
            case 20:
                int m2723d021 = AbstractC1302e.m2723d0(parcel);
                String str51 = null;
                String str52 = null;
                while (parcel.dataPosition() < m2723d021) {
                    int readInt21 = parcel.readInt();
                    char c17 = (char) readInt21;
                    if (c17 == 2) {
                        str51 = AbstractC1302e.m2739u(parcel, readInt21);
                    } else if (c17 != 3) {
                        AbstractC1302e.m2718a0(parcel, readInt21);
                    } else {
                        str52 = AbstractC1302e.m2739u(parcel, readInt21);
                    }
                }
                AbstractC1302e.m2743y(parcel, m2723d021);
                return new C0893u(str51, str52);
            case 21:
                int m2723d022 = AbstractC1302e.m2723d0(parcel);
                int i32 = 0;
                int i33 = 0;
                int i34 = 0;
                while (parcel.dataPosition() < m2723d022) {
                    int readInt22 = parcel.readInt();
                    char c18 = (char) readInt22;
                    if (c18 == 2) {
                        i32 = AbstractC1302e.m2712V(parcel, readInt22);
                    } else if (c18 == 3) {
                        i33 = AbstractC1302e.m2712V(parcel, readInt22);
                    } else if (c18 != 4) {
                        AbstractC1302e.m2718a0(parcel, readInt22);
                    } else {
                        i34 = AbstractC1302e.m2712V(parcel, readInt22);
                    }
                }
                AbstractC1302e.m2743y(parcel, m2723d022);
                return new C0894v(i32, i33, i34);
            default:
                int m2723d023 = AbstractC1302e.m2723d0(parcel);
                String str53 = null;
                String str54 = null;
                String str55 = null;
                String str56 = null;
                String str57 = null;
                ArrayList arrayList11 = null;
                String str58 = null;
                String str59 = null;
                String str60 = null;
                byte[] bArr = null;
                String str61 = null;
                C1952x c1952x = null;
                Integer num2 = null;
                int i35 = 0;
                int i36 = 0;
                int i37 = -1;
                int i38 = 0;
                boolean z19 = false;
                while (parcel.dataPosition() < m2723d023) {
                    int readInt23 = parcel.readInt();
                    switch ((char) readInt23) {
                        case 2:
                            str53 = AbstractC1302e.m2739u(parcel, readInt23);
                            break;
                        case 3:
                            str54 = AbstractC1302e.m2739u(parcel, readInt23);
                            break;
                        case 4:
                            str55 = AbstractC1302e.m2739u(parcel, readInt23);
                            break;
                        case 5:
                            str56 = AbstractC1302e.m2739u(parcel, readInt23);
                            break;
                        case 6:
                            str57 = AbstractC1302e.m2739u(parcel, readInt23);
                            break;
                        case 7:
                            i35 = AbstractC1302e.m2712V(parcel, readInt23);
                            break;
                        case '\b':
                            arrayList11 = AbstractC1302e.m2742x(parcel, readInt23, C3474a.CREATOR);
                            break;
                        case '\t':
                            i36 = AbstractC1302e.m2712V(parcel, readInt23);
                            break;
                        case '\n':
                            i37 = AbstractC1302e.m2712V(parcel, readInt23);
                            break;
                        case 11:
                            str58 = AbstractC1302e.m2739u(parcel, readInt23);
                            break;
                        case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                            str59 = AbstractC1302e.m2739u(parcel, readInt23);
                            break;
                        case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                            i38 = AbstractC1302e.m2712V(parcel, readInt23);
                            break;
                        case UrlRequest.Status.READING_RESPONSE /* 14 */:
                            str60 = AbstractC1302e.m2739u(parcel, readInt23);
                            break;
                        case AbstractC12295c.f51960e /* 15 */:
                            int m2714X3 = AbstractC1302e.m2714X(parcel, readInt23);
                            int dataPosition2 = parcel.dataPosition();
                            if (m2714X3 != 0) {
                                byte[] createByteArray = parcel.createByteArray();
                                parcel.setDataPosition(dataPosition2 + m2714X3);
                                bArr = createByteArray;
                                break;
                            } else {
                                bArr = null;
                                break;
                            }
                        case 16:
                            str61 = AbstractC1302e.m2739u(parcel, readInt23);
                            break;
                        case 17:
                            z19 = AbstractC1302e.m2708R(parcel, readInt23);
                            break;
                        case 18:
                            c1952x = (C1952x) AbstractC1302e.m2738t(parcel, readInt23, C1952x.CREATOR);
                            break;
                        case 19:
                            int m2714X4 = AbstractC1302e.m2714X(parcel, readInt23);
                            if (m2714X4 != 0) {
                                AbstractC1302e.m2724e0(parcel, m2714X4);
                                num2 = Integer.valueOf(parcel.readInt());
                                break;
                            } else {
                                num2 = null;
                                break;
                            }
                        default:
                            AbstractC1302e.m2718a0(parcel, readInt23);
                            break;
                    }
                }
                AbstractC1302e.m2743y(parcel, m2723d023);
                return new CastDevice(str53, str54, str55, str56, str57, i35, arrayList11, i36, i37, str58, str59, i38, str60, bArr, str61, z19, c1952x, num2);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i8) {
        switch (this.f3244a) {
            case 0:
                return new C0873a[i8];
            case 1:
                return new C0880h[i8];
            case 2:
                return new C0896x[i8];
            case 3:
                return new C0897y[i8];
            case 4:
                return new C0874b[i8];
            case 5:
                return new C0881i[i8];
            case 6:
                return new MediaError[i8];
            case 7:
                return new MediaInfo[i8];
            case 8:
                return new C0882j[i8];
            case 9:
                return new C0875c[i8];
            case 10:
                return new C0883k[i8];
            case 11:
                return new C0884l[i8];
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                return new C0885m[i8];
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                return new C0886n[i8];
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                return new C0888p[i8];
            case AbstractC12295c.f51960e /* 15 */:
                return new C0890r[i8];
            case 16:
                return new MediaTrack[i8];
            case 17:
                return new C0876d[i8];
            case 18:
                return new C0891s[i8];
            case 19:
                return new C0892t[i8];
            case 20:
                return new C0893u[i8];
            case 21:
                return new C0894v[i8];
            default:
                return new CastDevice[i8];
        }
    }
}
