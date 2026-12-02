package p134P5;

import android.accounts.Account;
import android.content.Intent;
import android.content.IntentSender;
import android.media.MediaDescription;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import android.support.v4.media.MediaBrowserCompat$MediaItem;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.RatingCompat;
import androidx.versionedparcelable.ParcelImpl;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import org.chromium.net.UrlRequest;
import p058G5.AbstractC1302e;
import p085J7.AbstractC1957d;
import p101L5.C2959a;
import p101L5.C2961c;
import p195W6.AbstractC5444k;
import p242c.BinderC6441c;
import p242c.C6439a;
import p242c.C6442d;
import p242c.InterfaceC6440b;
import p274f6.C7321b;
import p274f6.C7323d;
import p274f6.C7324e;
import p276g.C7330a;
import p276g.C7339j;
import p358p.C10407O;
import p395t2.C10992o;
import p395t2.C10993p;
import p395t2.C10994q;
import p403u3.C11262H;
import p403u3.C11263I;
import p403u3.C11269O;
import p403u3.C11270P;
import p403u3.C11271Q;
import p403u3.C11278Y;
import p403u3.C11279Z;
import p403u3.C11281a0;
import p403u3.C11283b0;
import p403u3.C11294m;
import p417w1.C11717h;
import p442z0.AbstractC12295c;
import p445z3.C12392n;

/* renamed from: P5.z */
/* loaded from: classes.dex */
public final class C3563z implements Parcelable.Creator {

    /* renamed from: a */
    public final /* synthetic */ int f12927a;

    public /* synthetic */ C3563z(int i8) {
        this.f12927a = i8;
    }

    /* renamed from: a */
    public static void m6548a(C3542e c3542e, Parcel parcel, int i8) {
        int m4063X = AbstractC1957d.m4063X(parcel, 20293);
        AbstractC1957d.m4065Z(parcel, 1, 4);
        parcel.writeInt(c3542e.f12857m);
        AbstractC1957d.m4065Z(parcel, 2, 4);
        parcel.writeInt(c3542e.f12858n);
        AbstractC1957d.m4065Z(parcel, 3, 4);
        parcel.writeInt(c3542e.f12859o);
        AbstractC1957d.m4058S(parcel, 4, c3542e.f12860p);
        AbstractC1957d.m4054O(parcel, 5, c3542e.f12861q);
        AbstractC1957d.m4060U(parcel, 6, c3542e.f12862r, i8);
        AbstractC1957d.m4052M(parcel, 7, c3542e.f12863s);
        AbstractC1957d.m4057R(parcel, 8, c3542e.f12864t, i8);
        AbstractC1957d.m4060U(parcel, 10, c3542e.f12865u, i8);
        AbstractC1957d.m4060U(parcel, 11, c3542e.f12866v, i8);
        AbstractC1957d.m4065Z(parcel, 12, 4);
        parcel.writeInt(c3542e.f12867w ? 1 : 0);
        AbstractC1957d.m4065Z(parcel, 13, 4);
        parcel.writeInt(c3542e.f12868x);
        boolean z8 = c3542e.f12869y;
        AbstractC1957d.m4065Z(parcel, 14, 4);
        parcel.writeInt(z8 ? 1 : 0);
        AbstractC1957d.m4058S(parcel, 15, c3542e.f12870z);
        AbstractC1957d.m4064Y(parcel, m4063X);
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int i8 = 0;
        Bundle bundle = null;
        C2959a c2959a = null;
        ArrayList arrayList = null;
        InterfaceC6440b interfaceC6440b = null;
        switch (this.f12927a) {
            case 0:
                int m2723d0 = AbstractC1302e.m2723d0(parcel);
                C2961c[] c2961cArr = null;
                C3541d c3541d = null;
                while (parcel.dataPosition() < m2723d0) {
                    int readInt = parcel.readInt();
                    char c6 = (char) readInt;
                    if (c6 == 1) {
                        bundle = AbstractC1302e.m2734p(parcel, readInt);
                    } else if (c6 == 2) {
                        c2961cArr = (C2961c[]) AbstractC1302e.m2741w(parcel, readInt, C2961c.CREATOR);
                    } else if (c6 == 3) {
                        i8 = AbstractC1302e.m2712V(parcel, readInt);
                    } else if (c6 != 4) {
                        AbstractC1302e.m2718a0(parcel, readInt);
                    } else {
                        c3541d = (C3541d) AbstractC1302e.m2738t(parcel, readInt, C3541d.CREATOR);
                    }
                }
                AbstractC1302e.m2743y(parcel, m2723d0);
                C3562y c3562y = new C3562y();
                c3562y.f12923m = bundle;
                c3562y.f12924n = c2961cArr;
                c3562y.f12925o = i8;
                c3562y.f12926p = c3541d;
                return c3562y;
            case 1:
                int m2723d02 = AbstractC1302e.m2723d0(parcel);
                C3546i c3546i = null;
                int[] iArr = null;
                int[] iArr2 = null;
                boolean z8 = false;
                boolean z9 = false;
                int i9 = 0;
                while (parcel.dataPosition() < m2723d02) {
                    int readInt2 = parcel.readInt();
                    switch ((char) readInt2) {
                        case 1:
                            c3546i = (C3546i) AbstractC1302e.m2738t(parcel, readInt2, C3546i.CREATOR);
                            break;
                        case 2:
                            z8 = AbstractC1302e.m2708R(parcel, readInt2);
                            break;
                        case 3:
                            z9 = AbstractC1302e.m2708R(parcel, readInt2);
                            break;
                        case 4:
                            iArr = AbstractC1302e.m2736r(parcel, readInt2);
                            break;
                        case 5:
                            i9 = AbstractC1302e.m2712V(parcel, readInt2);
                            break;
                        case 6:
                            iArr2 = AbstractC1302e.m2736r(parcel, readInt2);
                            break;
                        default:
                            AbstractC1302e.m2718a0(parcel, readInt2);
                            break;
                    }
                }
                AbstractC1302e.m2743y(parcel, m2723d02);
                return new C3541d(c3546i, z8, z9, iArr, i9, iArr2);
            case 2:
                int m2723d03 = AbstractC1302e.m2723d0(parcel);
                Scope[] scopeArr = C3542e.f12855A;
                Bundle bundle2 = new Bundle();
                C2961c[] c2961cArr2 = C3542e.f12856B;
                C2961c[] c2961cArr3 = c2961cArr2;
                String str = null;
                IBinder iBinder = null;
                Account account = null;
                String str2 = null;
                int i10 = 0;
                int i11 = 0;
                int i12 = 0;
                boolean z10 = false;
                int i13 = 0;
                boolean z11 = false;
                while (parcel.dataPosition() < m2723d03) {
                    int readInt3 = parcel.readInt();
                    switch ((char) readInt3) {
                        case 1:
                            i10 = AbstractC1302e.m2712V(parcel, readInt3);
                            break;
                        case 2:
                            i11 = AbstractC1302e.m2712V(parcel, readInt3);
                            break;
                        case 3:
                            i12 = AbstractC1302e.m2712V(parcel, readInt3);
                            break;
                        case 4:
                            str = AbstractC1302e.m2739u(parcel, readInt3);
                            break;
                        case 5:
                            iBinder = AbstractC1302e.m2711U(parcel, readInt3);
                            break;
                        case 6:
                            scopeArr = (Scope[]) AbstractC1302e.m2741w(parcel, readInt3, Scope.CREATOR);
                            break;
                        case 7:
                            bundle2 = AbstractC1302e.m2734p(parcel, readInt3);
                            break;
                        case '\b':
                            account = (Account) AbstractC1302e.m2738t(parcel, readInt3, Account.CREATOR);
                            break;
                        case '\t':
                        default:
                            AbstractC1302e.m2718a0(parcel, readInt3);
                            break;
                        case '\n':
                            c2961cArr2 = (C2961c[]) AbstractC1302e.m2741w(parcel, readInt3, C2961c.CREATOR);
                            break;
                        case 11:
                            c2961cArr3 = (C2961c[]) AbstractC1302e.m2741w(parcel, readInt3, C2961c.CREATOR);
                            break;
                        case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                            z10 = AbstractC1302e.m2708R(parcel, readInt3);
                            break;
                        case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                            i13 = AbstractC1302e.m2712V(parcel, readInt3);
                            break;
                        case UrlRequest.Status.READING_RESPONSE /* 14 */:
                            z11 = AbstractC1302e.m2708R(parcel, readInt3);
                            break;
                        case AbstractC12295c.f51960e /* 15 */:
                            str2 = AbstractC1302e.m2739u(parcel, readInt3);
                            break;
                    }
                }
                AbstractC1302e.m2743y(parcel, m2723d03);
                return new C3542e(i10, i11, i12, str, iBinder, scopeArr, bundle2, account, c2961cArr2, c2961cArr3, z10, i13, z11, str2);
            case 3:
                return new ParcelImpl(parcel);
            case 4:
                return new MediaBrowserCompat$MediaItem(parcel);
            case 5:
                return MediaDescriptionCompat.m9889a(MediaDescription.CREATOR.createFromParcel(parcel));
            case 6:
                return new MediaMetadataCompat(parcel);
            case 7:
                return new RatingCompat(parcel.readInt(), parcel.readFloat());
            case 8:
                C6442d c6442d = new C6442d();
                IBinder readStrongBinder = parcel.readStrongBinder();
                int i14 = BinderC6441c.f25966f;
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface(InterfaceC6440b.f25965d);
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof InterfaceC6440b)) {
                        C6439a c6439a = new C6439a();
                        c6439a.f25964e = readStrongBinder;
                        interfaceC6440b = c6439a;
                    } else {
                        interfaceC6440b = (InterfaceC6440b) queryLocalInterface;
                    }
                }
                c6442d.f25968m = interfaceC6440b;
                return c6442d;
            case 9:
                int m2723d04 = AbstractC1302e.m2723d0(parcel);
                Intent intent = null;
                int i15 = 0;
                while (parcel.dataPosition() < m2723d04) {
                    int readInt4 = parcel.readInt();
                    char c8 = (char) readInt4;
                    if (c8 == 1) {
                        i8 = AbstractC1302e.m2712V(parcel, readInt4);
                    } else if (c8 == 2) {
                        i15 = AbstractC1302e.m2712V(parcel, readInt4);
                    } else if (c8 != 3) {
                        AbstractC1302e.m2718a0(parcel, readInt4);
                    } else {
                        intent = (Intent) AbstractC1302e.m2738t(parcel, readInt4, Intent.CREATOR);
                    }
                }
                AbstractC1302e.m2743y(parcel, m2723d04);
                return new C7321b(i8, i15, intent);
            case 10:
                int m2723d05 = AbstractC1302e.m2723d0(parcel);
                String str3 = null;
                while (parcel.dataPosition() < m2723d05) {
                    int readInt5 = parcel.readInt();
                    char c9 = (char) readInt5;
                    if (c9 == 1) {
                        arrayList = AbstractC1302e.m2740v(parcel, readInt5);
                    } else if (c9 != 2) {
                        AbstractC1302e.m2718a0(parcel, readInt5);
                    } else {
                        str3 = AbstractC1302e.m2739u(parcel, readInt5);
                    }
                }
                AbstractC1302e.m2743y(parcel, m2723d05);
                return new C7323d(str3, arrayList);
            case 11:
                int m2723d06 = AbstractC1302e.m2723d0(parcel);
                C3552o c3552o = null;
                while (parcel.dataPosition() < m2723d06) {
                    int readInt6 = parcel.readInt();
                    char c10 = (char) readInt6;
                    if (c10 == 1) {
                        i8 = AbstractC1302e.m2712V(parcel, readInt6);
                    } else if (c10 == 2) {
                        c2959a = (C2959a) AbstractC1302e.m2738t(parcel, readInt6, C2959a.CREATOR);
                    } else if (c10 != 3) {
                        AbstractC1302e.m2718a0(parcel, readInt6);
                    } else {
                        c3552o = (C3552o) AbstractC1302e.m2738t(parcel, readInt6, C3552o.CREATOR);
                    }
                }
                AbstractC1302e.m2743y(parcel, m2723d06);
                return new C7324e(i8, c2959a, c3552o);
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                AbstractC5444k.m9028h(parcel, "parcel");
                return new C7330a(parcel.readInt() != 0 ? (Intent) Intent.CREATOR.createFromParcel(parcel) : null, parcel.readInt());
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                AbstractC5444k.m9028h(parcel, "inParcel");
                Parcelable readParcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
                AbstractC5444k.m9025e(readParcelable);
                return new C7339j((IntentSender) readParcelable, (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                C10407O c10407o = new C10407O(parcel);
                c10407o.f44360m = parcel.readByte() != 0;
                return c10407o;
            case AbstractC12295c.f51960e /* 15 */:
                return new C10994q(parcel);
            case 16:
                return new C10992o(parcel);
            case 17:
                return new C10993p(parcel);
            case 18:
                return new C11294m(parcel);
            case 19:
                return C11262H.m18478a((MediaDescription) MediaDescription.CREATOR.createFromParcel(parcel));
            case 20:
                return new C11263I(parcel);
            case 21:
                return new C11269O(parcel);
            case 22:
                C11270P c11270p = new C11270P();
                c11270p.f47920m = (ResultReceiver) ResultReceiver.CREATOR.createFromParcel(parcel);
                return c11270p;
            case 23:
                MediaSession.Token token = (MediaSession.Token) parcel.readParcelable(null);
                token.getClass();
                return new C11271Q(token, null);
            case 24:
                C11278Y c11278y = new C11278Y();
                c11278y.f47939m = parcel.readInt();
                c11278y.f47941o = parcel.readInt();
                c11278y.f47942p = parcel.readInt();
                c11278y.f47943q = parcel.readInt();
                c11278y.f47940n = parcel.readInt();
                return c11278y;
            case 25:
                return new C11281a0(parcel);
            case 26:
                return new C11279Z(parcel);
            case 27:
                return new C11283b0(parcel.readInt(), parcel.readFloat());
            case 28:
                C11717h c11717h = new C11717h(parcel);
                c11717h.f49579m = parcel.readInt();
                return c11717h;
            default:
                AbstractC5444k.m9028h(parcel, "inParcel");
                return new C12392n(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i8) {
        switch (this.f12927a) {
            case 0:
                return new C3562y[i8];
            case 1:
                return new C3541d[i8];
            case 2:
                return new C3542e[i8];
            case 3:
                return new ParcelImpl[i8];
            case 4:
                return new MediaBrowserCompat$MediaItem[i8];
            case 5:
                return new MediaDescriptionCompat[i8];
            case 6:
                return new MediaMetadataCompat[i8];
            case 7:
                return new RatingCompat[i8];
            case 8:
                return new C6442d[i8];
            case 9:
                return new C7321b[i8];
            case 10:
                return new C7323d[i8];
            case 11:
                return new C7324e[i8];
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                return new C7330a[i8];
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                return new C7339j[i8];
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                return new C10407O[i8];
            case AbstractC12295c.f51960e /* 15 */:
                return new C10994q[i8];
            case 16:
                return new C10992o[i8];
            case 17:
                return new C10993p[i8];
            case 18:
                return new C11294m[i8];
            case 19:
                return new C11262H[i8];
            case 20:
                return new C11263I[i8];
            case 21:
                return new C11269O[i8];
            case 22:
                return new C11270P[i8];
            case 23:
                return new C11271Q[i8];
            case 24:
                return new C11278Y[i8];
            case 25:
                return new C11281a0[i8];
            case 26:
                return new C11279Z[i8];
            case 27:
                return new C11283b0[i8];
            case 28:
                return new C11717h[i8];
            default:
                return new C12392n[i8];
        }
    }
}
